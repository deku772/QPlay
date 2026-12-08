// 生成 Release JSON payload。供 release.sh 调用，避免内联 node -e 被 eval 二次拆参。
// 用法: node release-json.js <github|gitee> <tag> <version> <notesFile>
const fs = require("fs");
const [kind, tag, version, notesFile] = process.argv.slice(2);
if (!["github", "gitee"].includes(kind) || !tag || !version || !notesFile) {
  console.error("usage: node release-json.js <github|gitee> <tag> <version> <notesFile>");
  process.exit(2);
}
// 低安卓车机版（low-version 分支，minSdk 15 / Android 4.0.3+）单独维护，
// 每次发版都把它的下载入口附在 release notes 末尾，两端 Release 都列，
// 免得 GitHub 用户看不到 Gitee 上才有 low 包这件事。
const LOW_END_SECTION = [

  "---",

  "## 低安卓车机版（Android 4.0.3+ / minSdk 15）",
  "",
  "老车机（Android 4.x~7.x / 32 位）请用 low-version 分支的 **QPlay-0.5.8-low.apk**：",
  "",
  "- Gitee 下载：https://gitee.com/deku772/QPlay/releases/download/v0.5.8/QPlay-0.5.8-low.apk",
  "- 分支源码：https://gitee.com/deku772/QPlay/tree/low-version",
  "- 校准版 SHA-256 见 https://gitee.com/deku772/QPlay/raw/low-version/releases/QPlay-0.5.8-low.apk.sha256",
  "",
  "low 分支只做老系统兼容（放宽 minSdk、补 contract library 覆写），不含本版的新功能。",
  "",
].join("\n");

const notes = fs.readFileSync(notesFile, "utf8");
const body = notes.includes("低安卓车机版") ? notes : notes.replace(/\s+$/, "") + "\n\n" + LOW_END_SECTION;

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
