#!/usr/bin/env bash
# 车机端（Android 9 等）一键抓日志 —— 专治「App 能装能开，但手机不弹连接框」。
#
# 用法（在本工作区根目录，Git Bash 里跑）：
#   bash MiAuto/tools/car_log_capture.sh                 # 只有一台设备连着时直接用
#   bash MiAuto/tools/car_log_capture.sh <serial>        # 多台设备时指定（adb devices 里的序列号或 ip:5555）
#   WAIT=60 bash MiAuto/tools/car_log_capture.sh         # 自定义抓取时长（秒，默认 45）
#
# 抓完会：① 存全量日志到 MiAuto/logs/car-<时间戳>.log  ② 把「结论行」直接打到屏幕上。
#
# 车机没开 adb 怎么办：车机上打开 MiAuto → 设置 → 「导出日志 / Export Logs」，
#   日志会存到车机的 下载/OpenHeadunitLogs/ 目录，用文件管理器或 U 盘拷出来即可。

set -u

ADB="${ADB:-E:/android-sdk/platform-tools/adb.exe}"
[ -x "$ADB" ] || ADB="adb"

WAIT="${WAIT:-45}"
SERIAL="${1:-}"
OUT_DIR="$(cd "$(dirname "$0")/.." && pwd)/logs"
mkdir -p "$OUT_DIR"
STAMP="$(date +%Y%m%d-%H%M%S)"
OUT="$OUT_DIR/car-$STAMP.log"

# 有 serial 时给所有 adb 命令加 -s
adb() {
  if [ -n "$SERIAL" ]; then
    MSYS_NO_PATHCONV=1 "$ADB" -s "$SERIAL" "$@"
  else
    MSYS_NO_PATHCONV=1 "$ADB" "$@"
  fi
}

echo "==> 设备"
adb devices -l || exit 1

echo "==> 清空日志缓冲"
adb logcat -c

echo "==> 开始抓取（${WAIT}s）"
adb logcat -v time > "$OUT" 2>&1 &
LOGPID=$!

sleep 3
echo "==> 启动 MiAuto（注意：请在车机上确认它已打开，若停在权限页请点允许）"
adb shell "monkey -p com.miauto.app -c android.intent.category.LAUNCHER 1" >/dev/null 2>&1 \
  || adb shell "am start -n com.miauto.app/.main.MainActivity" >/dev/null 2>&1

sleep "$WAIT"
kill "$LOGPID" 2>/dev/null
wait "$LOGPID" 2>/dev/null

echo
echo "================ 关键结论（原样发给开发者就能定位）================"
grep -E "MiAuto/|OPENHU|UCar_|BluetoothLeAdvertiser" "$OUT" \
  | grep -vE "OPENHU .*\[1\] ICCOA: \[兜底广播\]" \
  | tail -n 120
echo "================================================================"
echo
echo "全量日志：$OUT"
echo "只看自检那几行："
grep -nE "启动（ICCOA|环境：Android|原生库自检|缺 libovmsink|建链方式|onInitSuccess|onInitFailed|init\(\) 抛异常|startAdvertise|启动兜底广播自救|兜底广播已启动|兜底广播启动失败|兜底广播跳过|车机名 =" "$OUT"
