// 生成 Release JSON payload。供 release.sh 调用，避免内联 node -e 被 eval 二次拆参。
// 用法: node release-json.js <github|gitee> <tag> <version> <notesFile>
const fs = require("fs");
const [kind, tag, version, notesFile] = process.argv.slice(2);
if (!["github", "gitee"].includes(kind) || !tag || !version || !notesFile) {
  console.error("usage: node release-json.js <github|gitee> <tag> <version> <notesFile>");
  process.exit(2);
}
const payload = {
  tag_name: tag,
  name: "QPlay " + version,
  body: fs.readFileSync(notesFile, "utf8"),
  target_commitish: "master",
  prerelease: false,
};
if (kind === "github") payload.draft = false;
fs.writeFileSync(kind === "github" ? ".gh-release.json" : ".gitee-release.json", JSON.stringify(payload));
console.log(kind + " release json ok, body bytes=" + Buffer.byteLength(payload.body));
