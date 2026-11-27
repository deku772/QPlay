#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""回读 Gitee Release v0.2.9.1 的两个 APK，校验下载后的 SHA256 与本地一致。"""
import hashlib
import json
import os
import subprocess
import sys
import urllib.request

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(os.path.dirname(ROOT), "release-output")

cred = subprocess.run(["git", "credential", "fill"],
                      input="protocol=https\nhost=gitee.com\n\n",
                      capture_output=True, text=True, cwd=ROOT)
fields = dict(line.split("=", 1) for line in cred.stdout.splitlines() if "=" in line)
token = fields.get("password", "").strip()
if not token:
    print("✗ 未取得 token")
    sys.exit(1)

base = "https://gitee.com/api/v5/repos/deku772/MiAuto/releases/tags/v0.2.9.1?access_token=" + token
with urllib.request.urlopen(base, timeout=60) as r:
    rel = json.loads(r.read().decode("utf-8"))

expected = {
    "MiAuto-0.2.9.1.apk": None,
    "MiAuto-0.2.9.1-floating.apk": None,
}
for name, path in (("MiAuto-0.2.9.1.apk", os.path.join(OUT, "MiAuto-0.2.9.1.apk.sha256")),
                   ("MiAuto-0.2.9.1-floating.apk", os.path.join(OUT, "MiAuto-0.2.9.1-floating.apk.sha256"))):
    sha_file = os.path.join(ROOT, "releases", "MiAuto-0.2.9.1%s.sha256"
                            % ("-floating" if "floating" in name else ".apk"))
    try:
        import re
        text = open(sha_file, encoding="utf-8").read()
        expected[name] = re.search(r"\b([0-9a-f]{64})\b", text).group(1)
    except OSError:
        print("✗ 缺少校验值文件:", sha_file)
        sys.exit(1)

assets = {a["name"]: a for a in rel.get("assets", [])}
print("Release:", rel.get("name"), "| id:", rel.get("id"), "| assets:", list(assets))
ok = True
for name, want in expected.items():
    if name not in assets:
        print("✗ 缺少附件:", name)
        ok = False
        continue
    url = assets[name]["browser_download_url"]
    req = urllib.request.Request(url, headers={"User-Agent": "MiAuto-release-verify"})
    with urllib.request.urlopen(req, timeout=300) as r:
        data = r.read()
    got = hashlib.sha256(data).hexdigest()
    size = len(data)
    match = got == want
    print("%s  %s  %d B  sha256=%s  %s"
          % ("✓" if match else "✗", name, size, got[:16] + "...", "一致" if match else "不一致"))
    ok = ok and match
sys.exit(0 if ok else 1)