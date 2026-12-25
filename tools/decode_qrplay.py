# -*- coding: utf-8 -*-
"""解码诊断页离线二维码扫出来的整段文字（QRPLAY:<base64(gzip(报告))>）。

用法：
    python decode_qrplay.py "QRPLAY:H4sI..."
或把扫到的文字存进文件：
    python decode_qrplay.py scanned.txt

输出还原后的设备信息报告正文（UTF-8）。
"""
import base64
import gzip
import sys


def decode(text: str) -> str:
    text = text.strip()
    if not text.startswith("QRPLAY:"):
        raise SystemExit("不是 QRPLAY 离线码（应以 QRPLAY: 开头）")
    raw = base64.b64decode(text[len("QRPLAY:"):] + "=" * (-len(text[len("QRPLAY:"):]) % 4))
    try:
        return gzip.decompress(raw).decode("utf-8", errors="replace")
    except OSError:
        # 压缩失败时退回原文（极端报告过大场景，encode 端直接放弃了压缩）。
        return raw.decode("utf-8", errors="replace")


if __name__ == "__main__":
    if len(sys.argv) < 2:
        raise SystemExit(__doc__)
    arg = sys.argv[1]
    try:
        import os
        payload = open(arg, encoding="utf-8", errors="replace").read() if os.path.isfile(arg) else arg
    except Exception:
        payload = arg
    sys.stdout.reconfigure(encoding="utf-8")
    print(decode(payload))