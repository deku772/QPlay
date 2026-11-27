#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""v0.2.9.1 发布包装：从 git credential 取 token，注入环境变量后调用 create_release.py。

token 不回显、不落盘、不进命令行参数。用法：python .workflow/publish_0291.py [--dry-run]
"""
import os
import subprocess
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))

cred = subprocess.run(
    ["git", "credential", "fill"],
    input="protocol=https\nhost=gitee.com\n\n",
    capture_output=True, text=True, cwd=ROOT,
)
fields = {}
for line in cred.stdout.splitlines():
    if "=" in line:
        k, v = line.split("=", 1)
        fields[k] = v
token = fields.get("password", "").strip()
if not token:
    print("✗ 未能从 git credential 取得 gitee.com token")
    sys.exit(1)

env = os.environ.copy()
env["GITEE_TOKEN"] = token
cmd = [sys.executable, os.path.join(ROOT, "tools", "create_release.py"),
       "--version", "0.2.9.1", "--repo", "deku772/MiAuto"]
if "--dry-run" in sys.argv:
    cmd.append("--dry-run")
if "--name" in sys.argv:
    cmd += ["--name", "v0.2.9.1"]

print("→ 调用 create_release.py（token 已注入环境变量，不回显）")
rc = subprocess.call(cmd, cwd=ROOT, env=env)
sys.exit(rc)