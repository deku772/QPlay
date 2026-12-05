#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""创建 / 复用 Gitee Release 并上传发布包（纯标准库，无第三方依赖）。

用法：
    GITEE_TOKEN=<私人令牌> python tools/create_release.py --version 0.1.8.1
    GITEE_TOKEN=<私人令牌> python tools/create_release.py --version 0.1.8.1 --dry-run

本仓库的发布规则（脚本按此约定取文件，不猜路径）：
    发布包    <仓库同级>/release-output/MiAuto-<v>.apk（若有 MiAuto-<v>-debug.apk 一并上传）
    校验值    releases/MiAuto-<v>.apk.sha256（裸 SHA-256；与发布包不一致直接中止）
    版本说明  docs/releases/v<v>.md（同时作为 Release 正文）
    tag       v<v>，指向当前 HEAD（可用 --target 指定分支 / 提交）

注意 `release-output/` 在**仓库之外**（与仓库目录同级），是工作区级的发布件目录；
APK 不随仓库分发，仓库内 `releases/` 只保留 `.sha256`。

`--version` 缺省时从 source/app/build.gradle.kts 的 versionName 解析，避免手抄错。
令牌只从环境变量读取，不落盘、不进命令行参数（不会出现在 shell 历史与进程列表里）。
"""
import argparse
import hashlib
import json
import os
import re
import subprocess
import sys
import urllib.error
import urllib.parse
import urllib.request
import uuid

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
GRADLE = os.path.join(ROOT, "source", "app", "build.gradle.kts")

DEFAULT_REPO = "guo-zhc/MiAuto"
# 0.1.8 起 APK 只走 Gitee Releases 附件，仓库内 releases/ 只留 .sha256
SHA_DIR = os.path.join(ROOT, "releases")
# 发布件目录在仓库之外（与仓库同级），见模块说明
OUT_DIR = os.environ.get("MIAUTO_OUT_DIR") or os.path.join(os.path.dirname(ROOT), "release-output")
NOTES_DIR = os.path.join(ROOT, "docs", "releases")


def die(msg):
    print("✗ " + msg)
    return 1


def http(url, data=None, method=None, headers=None):
    """返回 (status, json 或 文本)。HTTP 错误也返回，不抛。"""
    req = urllib.request.Request(url, data=data, method=method, headers=headers or {})
    try:
        with urllib.request.urlopen(req, timeout=600) as resp:
            raw = resp.read()
            if not raw:
                return resp.status, None
            text = raw.decode("utf-8", "replace")
            try:
                return resp.status, json.loads(text)
            except ValueError:
                return resp.status, text
    except urllib.error.HTTPError as e:
        return e.code, e.read().decode("utf-8", "replace")


def read_version():
    try:
        text = open(GRADLE, encoding="utf-8").read()
    except OSError:
        return None
    m = re.search(r'versionName\s*=\s*"([^"]+)"', text)
    return m.group(1) if m else None


def sha256_of(path):
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def recorded_sha(version):
    path = os.path.join(SHA_DIR, "MiAuto-%s.apk.sha256" % version)
    try:
        text = open(path, encoding="utf-8").read()
    except OSError:
        return None
    m = re.search(r"\b([0-9a-fA-F]{64})\b", text)
    return m.group(1).lower() if m else None


def head_sha():
    try:
        return subprocess.run(["git", "rev-parse", "HEAD"], cwd=ROOT, check=True,
                              capture_output=True, text=True).stdout.strip()
    except (OSError, subprocess.CalledProcessError):
        return None


def absolutize_links(md, owner, repo):
    """把正文里的相对 .md 链接改成仓库绝对地址 —— Release 页面不认相对路径（会 404）。

    只处理同一目录下的 `xxx.md`；带斜杠或已是绝对地址的链接原样保留。
    """
    def repl(m):
        target = m.group(1)
        if "/" in target or target.startswith(("http://", "https://", "#", "mailto:")):
            return m.group(0)
        return "](https://gitee.com/%s/%s/blob/master/docs/releases/%s)" % (owner, repo, target)

    return re.sub(r"\]\(([^)\s]+\.md)\)", repl, md)


def build_multipart(fields, file_path, mime):
    boundary = uuid.uuid4().hex
    chunks = []
    for name, value in fields.items():
        chunks.append(("--%s\r\n" % boundary).encode("utf-8"))
        chunks.append(('Content-Disposition: form-data; name="%s"\r\n\r\n' % name).encode("utf-8"))
        chunks.append(("%s\r\n" % value).encode("utf-8"))
    chunks.append(("--%s\r\n" % boundary).encode("utf-8"))
    chunks.append(('Content-Disposition: form-data; name="file"; filename="%s"\r\n'
                   % os.path.basename(file_path)).encode("utf-8"))
    chunks.append(("Content-Type: %s\r\n\r\n" % mime).encode("utf-8"))
    with open(file_path, "rb") as f:
        chunks.append(f.read())
    chunks.append(("\r\n--%s--\r\n" % boundary).encode("utf-8"))
    return b"".join(chunks), boundary


def main():
    ap = argparse.ArgumentParser(description="创建 / 复用 Gitee Release 并上传 MiAuto 发布包")
    ap.add_argument("--version", help="versionName，例如 0.1.8.1（缺省读 build.gradle.kts）")
    ap.add_argument("--repo", default=DEFAULT_REPO, help="owner/repo，默认 %s" % DEFAULT_REPO)
    ap.add_argument("--apk-prefix", default="MiAuto", help="发布包文件名前缀（QPlay 仓库传 QPlay）")
    ap.add_argument("--target", help="tag 指向的分支或提交，默认当前 HEAD")
    ap.add_argument("--name", help="Release 标题，默认纯版本号 tag（如 v0.1.11.1），不加任何后缀")
    ap.add_argument("--dry-run", action="store_true", help="只校验本地文件与远端状态，不写任何东西")
    args = ap.parse_args()

    version = (args.version or read_version() or "").strip()
    if not version:
        return die("拿不到 versionName，请用 --version 指定")
    tag = "v" + version
    owner, _, repo = args.repo.partition("/")
    if not owner or not repo:
        return die("--repo 需要 owner/repo 形式")

    apk = os.path.join(OUT_DIR, "%s-%s.apk" % (args.apk_prefix, version))
    debug_apk = os.path.join(OUT_DIR, "%s-%s-debug.apk" % (args.apk_prefix, version))
    floating_apk = os.path.join(OUT_DIR, "%s-%s-floating.apk" % (args.apk_prefix, version))
    notes = os.path.join(NOTES_DIR, "%s.md" % tag)

    # ---- 本地校验：缺文件或校验值对不上就不发，避免把错的包传上去 ----
    for path in (apk, notes):
        if not os.path.isfile(path):
            return die("缺少文件：%s" % os.path.relpath(path, ROOT))
    actual = sha256_of(apk)
    recorded = recorded_sha("%s-%s.apk" % (args.apk_prefix, version))
    if recorded is None:
        return die("缺少校验值文件：releases/%s-%s.apk.sha256" % (args.apk_prefix, version))
    if actual != recorded:
        return die("发布包与校验值不一致\n  包  ：%s\n  记录：%s\n"
                   "  重新出包后请同步更新 releases/%s-%s.apk.sha256" % (args.apk_prefix, version)
                   % (actual, recorded, version))

    print("版本      %s（tag %s）" % (version, tag))
    print("发布包    %s  %d B  sha256=%s"
          % (os.path.relpath(apk, ROOT), os.path.getsize(apk), actual))
    if os.path.isfile(debug_apk):
        print("debug 包  %s  %d B"
              % (os.path.relpath(debug_apk, ROOT), os.path.getsize(debug_apk)))
    if os.path.isfile(floating_apk):
        print("浮窗包    %s  %d B"
              % (os.path.relpath(floating_apk, ROOT), os.path.getsize(floating_apk)))
    print("版本说明  %s" % os.path.relpath(notes, ROOT))

    token = os.environ.get("GITEE_TOKEN", "").strip()
    if not token:
        return die("缺少 GITEE_TOKEN 环境变量（需 projects 权限）")

    base = "https://gitee.com/api/v5/repos/%s/%s" % (owner, repo)
    body = absolutize_links(open(notes, encoding="utf-8").read(), owner, repo)
    # Release 标题用纯版本号 tag：0.1.10.1 起惯例（v0.1.10.1 的 name 即 v0.1.10.1），
    # 「· 低端车机适配版」是 0.1.8 lowend 时代残留，versionName 自 0.1.8 起已不带 -lowend。
    title = args.name or tag

    # ---- 复用已有 Release：Gitee 对不存在的 tag 返回 200 + body 为 null ----
    status, rel = http("%s/releases/tags/%s?%s"
                       % (base, tag, urllib.parse.urlencode({"access_token": token})))
    existing = isinstance(rel, dict) and rel.get("id")
    if existing:
        print("Release   已存在 id=%s，复用它" % rel["id"])
    elif status not in (200, 404):
        return die("查询 Release 失败：HTTP %s %s" % (status, rel))

    if args.dry_run:
        print("\n[dry-run] 未做任何修改。")
        if not existing:
            print("[dry-run] 将创建 Release %s（target=%s）" % (tag, args.target or "HEAD"))
        return 0

    if not existing:
        target = args.target or head_sha()
        if not target:
            return die("拿不到当前 HEAD，请用 --target 指定")
        payload = {"tag_name": tag, "target_commitish": target, "name": title,
                   "body": body, "prerelease": False}
        status, rel = http("%s/releases?%s" % (base, urllib.parse.urlencode({"access_token": token})),
                           data=json.dumps(payload, ensure_ascii=False).encode("utf-8"),
                           method="POST",
                           headers={"Content-Type": "application/json; charset=utf-8"})
        if status not in (200, 201) or not isinstance(rel, dict):
            return die("创建 Release 失败：HTTP %s %s" % (status, rel))
        print("创建 Release id=%s（target=%s）" % (rel["id"], target[:8]))

    rid = rel["id"]
    have = {a.get("name") for a in (rel.get("assets") or [])}
    for path in [p for p in (apk, debug_apk, floating_apk) if os.path.isfile(p)]:
        name = os.path.basename(path)
        if name in have:
            print("跳过（附件已存在）  %s" % name)
            continue
        data, boundary = build_multipart({"access_token": token}, path,
                                        "application/vnd.android.package-archive")
        status, info = http("%s/releases/%s/attach_files" % (base, rid), data=data, method="POST",
                            headers={"Content-Type": "multipart/form-data; boundary=%s" % boundary})
        if status not in (200, 201):
            return die("上传 %s 失败：HTTP %s %s" % (name, status, str(info)[:400]))
        print("已上传            %s  %s B"
              % (name, (info or {}).get("size", os.path.getsize(path))))

    print("\n完成：https://gitee.com/%s/%s/releases/tag/%s" % (owner, repo, tag))
    return 0


if __name__ == "__main__":
    sys.exit(main())
