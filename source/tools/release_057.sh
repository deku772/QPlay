#!/usr/bin/env bash
# 发布 QPlay 0.5.7：GitHub + Gitee Release 并上传正式 APK（幂等，可重复运行）。
set -euo pipefail
cd "$(dirname "$0")/../.."
mkdir -p .release-tmp

APK="source/app/build/outputs/apk/github/release/QPlay-0.5.7.apk"
[ -f "$APK" ] || { echo "APK 不存在: $APK"; exit 1; }

GH_TOKEN=$(grep -m1 '@github.com' "$HOME/.git-credentials" | sed -E 's#https://([^:]+):([^@]+)@.*#\2#')
GITEE_TOKEN=$(grep -m1 '@gitee.com' "$HOME/.git-credentials" | sed -E 's#https://([^:]+):([^@]+)@.*#\2#')
[ -n "$GH_TOKEN" ] || { echo "缺少 GitHub token"; exit 1; }
[ -n "$GITEE_TOKEN" ] || { echo "缺少 Gitee token"; exit 1; }

cat > .release-tmp/body.md <<'EOF'
## QPlay 0.5.7（iCAR03 fork）

### HiCar：第三种连接方式
- 有线：USB → 授权 → 连接码 → HiSight 投屏/触控/音频；插线自动进入 HiCar 页。
- 无线：车机热点 / 车机自带热点，BLE 发现 + 二维码/连接码认证。
- 首页 CarLink / CarPlay / HiCar 三 Tab；二维码、连接码、状态内嵌 HiCar 面板，只投屏时进全屏页。

### HiCar 设置独立成页
- 设置 → HiCar 连接：无线/有线、车机自带热点、热点频段、车机蓝牙地址，全部持久化。
- 默认车机自带热点；频段默认 2.4G，可切 5G。

### 投屏方向
- 方向以会话协商画布为准：竖屏画布不会再落进横屏页面；转屏时重建会话让手机原生重编码。

### 修复
- 返回时动态接收器泄漏导致进程被杀；首页 Tab 不记忆（回首页总跳 CarPlay）；赞赏二维码去掉附带文字与公众号名。
EOF

node -e 'const fs=require("fs");fs.writeFileSync(".release-tmp/gh.json",JSON.stringify({tag_name:"v0.5.7",name:"QPlay 0.5.7",body:fs.readFileSync(".release-tmp/body.md","utf8"),draft:false,prerelease:false}))'

echo "== GitHub release"
GH_ID=$(curl -sS -H "Authorization: Bearer $GH_TOKEN" \
  https://api.github.com/repos/deku772/QPlay/releases/tags/v0.5.7 \
  | grep -o '"id": *[0-9]*' | head -1 | grep -o '[0-9]*')
if [ -z "$GH_ID" ]; then
  GH_RESP=$(curl -sS -X POST https://api.github.com/repos/deku772/QPlay/releases \
    -H "Authorization: Bearer $GH_TOKEN" \
    -H "Accept: application/vnd.github+json" \
    -H "Content-Type: application/json" \
    --data-binary @.release-tmp/gh.json)
  GH_ID=$(printf '%s' "$GH_RESP" | grep -o '"id": *[0-9]*' | head -1 | grep -o '[0-9]*')
fi
[ -n "$GH_ID" ] || { echo "GitHub release 创建失败"; exit 1; }
echo "GitHub release id=$GH_ID"

HAS_ASSET=$(curl -sS -H "Authorization: Bearer $GH_TOKEN" \
  "https://api.github.com/repos/deku772/QPlay/releases/$GH_ID/assets" \
  | grep -c 'QPlay-0.5.7.apk' || true)
if [ "$HAS_ASSET" -eq 0 ]; then
  curl -sS -X POST "https://uploads.github.com/repos/deku772/QPlay/releases/$GH_ID/assets?name=QPlay-0.5.7.apk" \
    -H "Authorization: Bearer $GH_TOKEN" \
    -H "Content-Type: application/octet-stream" \
    --data-binary @"$APK" -o .release-tmp/gh_asset.json
  grep -o '"state": *"[^"]*"' .release-tmp/gh_asset.json | head -1
else
  echo "GitHub 资产已存在，跳过上传"
fi

echo "== Gitee release"
GITEE_ID=$(curl -sS "https://gitee.com/api/v5/repos/deku772/QPlay/releases/tags/v0.5.7?access_token=$GITEE_TOKEN" \
  | grep -o '"id": *[0-9]*' | head -1 | grep -o '[0-9]*')
if [ -z "$GITEE_ID" ]; then
  GITEE_RESP=$(curl -sS -X POST https://gitee.com/api/v5/repos/deku772/QPlay/releases \
    -d "access_token=$GITEE_TOKEN" \
    --data-urlencode "tag_name=v0.5.7" \
    --data-urlencode "name=QPlay 0.5.7" \
    --data-urlencode "body@.release-tmp/body.md" \
    --data-urlencode "target_commitish=master")
  GITEE_ID=$(printf '%s' "$GITEE_RESP" | grep -o '"id": *[0-9]*' | head -1 | grep -o '[0-9]*')
fi
[ -n "$GITEE_ID" ] || { echo "Gitee release 创建失败"; exit 1; }
echo "Gitee release id=$GITEE_ID"

GITEE_ASSETS=$(curl -sS "https://gitee.com/api/v5/repos/deku772/QPlay/releases/$GITEE_ID?access_token=$GITEE_TOKEN" | grep -c 'QPlay-0.5.7.apk' || true)
if [ "$GITEE_ASSETS" -eq 0 ]; then
  curl -sS -X POST "https://gitee.com/api/v5/repos/deku772/QPlay/releases/$GITEE_ID/attach_files" \
    -F "access_token=$GITEE_TOKEN" \
    -F "file=@$APK" -o .release-tmp/gitee_asset.json
  grep -o '"size":[0-9]*' .release-tmp/gitee_asset.json | head -1
else
  echo "Gitee 附件已存在，跳过上传"
fi

echo "DONE"
