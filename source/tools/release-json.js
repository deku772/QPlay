// 生成 Release JSON payload。供 release.sh 调用，避免内联 node -e 被 eval 二次拆参。
// 用法: node release-json.js <github|gitee> <tag> <version> <notesFile>
const fs = require("fs");
const [kind, tag, version, notesFile] = process.argv.slice(2);
if (!["github", "gitee"].includes(kind) || !tag || !version || !notesFile) {
  console.error("usage: node release-json.js <github|gitee> <tag> <version> <notesFile>");
  process.exit(2);
}
// 变体下载入口：每次发版的 tag 由 GitHub Actions（.github/workflows/variants.yml）
// 在同一个 commit 上编译 low 与 floating 两个变体并挂到该 tag 的 Release，
// 因此变体一定带本版全部最新特性，不会像旧 low-version 分支那样落后。
const tagName = tag;
const base = "https://github.com/deku772/QPlay/releases/download/" + tagName;
const VARIANTS_SECTION = [

  "---",

  "## 其它构建变体",
  "",
  "以下变体由 GitHub Actions 在本版 tag 的同一份源码上自动编译，包含本版全部特性：",
  "",
  "- **低安卓车机版**（Android 4.0.3+ / minSdk 15）：`" + base + "/QPlay-" + version + "-low.apk`",
  "- **悬浮窗版**（resizeableActivity）：`" + base + "/QPlay-" + version + "_floating.apk`",
  "- 各自的 `.sha256` 校验文件与 APK 同目录同名，一并上传。",
  "- 编译配置：`-Plow=true` / `-Pfloating=true`，见 `.github/workflows/variants.yml`。",
  "",
].join("\n");

const notes = fs.readFileSync(notesFile, "utf8");
const body = notes.includes("其它构建变体") ? notes : notes.replace(/\s+$/, "") + "\n\n" + VARIANTS_SECTION;

const payload = {
  tag_name: tag,
  name: "QPlay " + version,
  body,
  target_commitish: "master",
  prerelease: false,
};
if (kind === "github") payload.draft = false;
fs.writeFileSync(kind === "github" ? ".gh-release.json" : ".gitee-release.json", JSON.stringify(payload));
console.log(kind + " release json ok, body bytes=" + Buffer.byteLength(payload.body));
