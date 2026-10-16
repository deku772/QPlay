#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""在 Gitee 上创建 MiAuto 的 Release 并上传 APK 附件。

用法：
    GITEE_TOKEN=xxxxxxxx python tools/create_release.py

令牌需具备 projects 权限（仓库读写）。令牌只从环境变量读取，不落盘。
"""
import os
import sys

import requests

OWNER = 'Johnny_Guo'
REPO = 'MiAuto'
TAG = 'v0.1.7'
BASE = f'https://gitee.com/api/v5/repos/{OWNER}/{REPO}'
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))

ATTACHMENTS = [
    os.path.join(ROOT, 'releases', 'MiAuto-0.1.7.apk'),
    os.path.join(ROOT, 'releases', 'MiAuto-0.1.7-lowend-debug.apk'),
]
# 版本说明按标签存放在 docs/releases/<tag>.md，纳入仓库便于追溯
NOTES = os.path.join(ROOT, 'docs', 'releases', f'{TAG}.md')


def main():
    token = os.environ.get('GITEE_TOKEN', '').strip()
    if not token:
        print('缺少 GITEE_TOKEN 环境变量')
        return 2

    for p in ATTACHMENTS + [NOTES]:
        if not os.path.isfile(p):
            print(f'文件不存在: {p}')
            return 2

    body = open(NOTES, encoding='utf-8').read()

    # 1) 若已存在同名 release，先取出来复用
    #    注意：Gitee 对「不存在」的 tag 返回 200 + body 为 null，需判空
    rel = None
    r = requests.get(f'{BASE}/releases/tags/{TAG}', params={'access_token': token}, timeout=30)
    if r.status_code == 200:
        try:
            rel = r.json()
        except ValueError:
            rel = None
    if rel:
        print(f'已存在 Release: id={rel["id"]}，将在其上追加附件')
    else:
        print('未找到现有 Release，将新建')

    # 2) 创建 Release（tag 不存在时 Gitee 会按 target_commitish 自动创建）
    if rel is None:
        r = requests.post(f'{BASE}/releases', data={
            'access_token': token,
            'tag_name': TAG,
            'target_commitish': 'master',
            'name': f'MiAuto {TAG} 低端车机适配版',
            'body': body,
            'prerelease': 'false',
        }, timeout=60)
        print('创建 Release ->', r.status_code)
        if r.status_code not in (200, 201):
            print(r.text[:800])
            return 1
        rel = r.json()

    rid = rel['id']
    print(f'Release id = {rid}')
    print(f'Release URL = {rel.get("html_url") or rel.get("url")}')

    # 3) 上传附件（先查已有附件，避免重复）
    r = requests.get(f'{BASE}/releases/{rid}/attach_files', params={'access_token': token}, timeout=30)
    existing = set()
    if r.status_code == 200:
        try:
            data = r.json() or []
            if isinstance(data, list):
                existing = {a.get('title') or a.get('name') for a in data if isinstance(a, dict)}
        except ValueError:
            pass

    for path in ATTACHMENTS:
        name = os.path.basename(path)
        tgt = f"{TAG}-{name}"
        if name in existing or tgt in existing:
            print(f'跳过（已存在）: {name}')
            continue
        with open(path, 'rb') as f:
            r = requests.post(
                f'{BASE}/releases/{rid}/attach_files',
                data={'access_token': token},
                files={'file': (name, f, 'application/vnd.android.package-archive')},
                timeout=600,
            )
        ok = r.status_code in (200, 201)
        print(f'上传 {name} -> {r.status_code} {"OK" if ok else r.text[:300]}')
        if ok:
            try:
                info = r.json()
                print('   服务器侧文件名:', info.get('title') or info.get('name'),
                      '| 大小:', info.get('filesize'))
            except Exception:
                print('   返回:', r.text[:200])
        if not ok:
            return 1

    print('\n完成。')
    return 0


if __name__ == '__main__':
    sys.exit(main())
