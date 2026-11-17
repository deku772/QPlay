#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""回读 Gitee Release v0.2.8 的两个 APK，校验下载后的 SHA256 与本地一致。"""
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

base = "https://gitee.com/api/v5/repos/deku772/MiAuto/releases/tags/v0.2.8?access_token=" + token
with urllib.request.urlopen(base, timeout=60) as r:
    rel = json.loads(r.read().decode("utf-8"))

expected = {
    "MiAuto-0.2.8.apk": "1443052e5d60644a9ecb8675bca702d5bd6689c00622dce9785a42de9d7ba614",
    "MiAuto-0.2.8-floating.apk": "f59fc94a00d7e12c3ef16614439e033148d741b4b5c5fc9e7e5850d45aa52089",
}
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
    ok = ok and match and size == 9879202
sys.exit(0 if ok else 1)
