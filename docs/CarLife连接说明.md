# CarLife 连接说明（MiAuto test 分支）

> 车机端 MiAuto 作为 **CarLife 接收端**（百度 CarLife / CarLife+ 协议），手机端是发送端。
> 与 CarLink 不同，**CarLife 不会在手机上自动弹窗**，必须在手机里手动进入「Car+ 车连」发起连接。

## 一、无线连接（当前默认，usb-link-preferred=false）

### 0. 前置条件
1. 车机与手机在**同一局域网**（同一路由器 / 车机热点 / 手机热点均可，能互相 ping 通即可）。
2. 手机与车机**先完成蓝牙配对**（手机「设置 → 蓝牙」配到车机；车机侧保持蓝牙可发现）。
   蓝牙不承载投屏数据，但 CarLife+/Car+ 用它识别「车机」这个配件，配对过才愿意把车机列为可投屏目标。
3. 手机装 **CarLife+ 车载组件**（OPPO/一加机型是「Car+ 车连」，包名 `com.oplus.ocar` 或 `com.baidu.carlife`；
   实测该包**没有桌面图标/LAUNCHER activity**，要在手机「设置 → 连接与共享 → Car+ 车连」里进入）。

### 1. 车机侧
1. 打开 MiAuto → 首页「选择投屏模式」选 **CarLife**。
2. 「连接方式」选 **无线**。
3. 点 **打开投屏**（进入 `CarLifeProjectionActivity`）。
   车机开始监听 TCP `7240/8240/9240/9241/9242/9340` 与 UDP `7999`（CarLife+ 通道），
   同时每 8 秒扫一遍 /24 网段的 7240 端口找手机。
4. 状态文字显示「等待手机连入本机端口…」即表示车机已就绪。

### 2. 手机侧（必须手动操作）
1. 手机「设置 → 连接与共享 → **Car+ 车连**」（或打开 CarLife+ 车载组件 App）。
2. 选择要连接的车辆（就是刚刚蓝牙配对的那台车机）→ 点「连接」。
3. 约 3–6 秒内车机日志出现六条通道建立，随后出画面：
   - `CarLife+: Listening on CMD/VIDEO/... ports`
   - `Encoder size for 0x18007: ... -> 886x1920`
   - `DEC: ★ First frame rendered on screen`
   - `Audio/MEDIA: INIT: sampleRate=... / payload mode decided: ...`

### 3. 常见问题
| 现象 | 原因 | 处理 |
|---|---|---|
| 车机一直「等待手机连入本机端口…」 | 手机端 CarLife/Car+ 进程没在运行，或停在别的 App 后面被系统冻结 | 手机上手动进入 **Car+ 车连** 并点连接；确认手机前台不是别的应用 |
| 手机显示已连接但车机黑屏 | 车机侧未起投屏页 / 会话未建完 | 车机返回首页重点「打开投屏」，看日志是否有 `Listening ... (round 1)` |
| 换模式后连不上，提示「USB 配件会话仍被占用」 | 上一次有线 AOA 会话残留在手机端（AOA 协议没有主机侧退出命令） | **拔插一次数据线**，或等手机重启 USB 后重试 |
| 画面一顿一顿、音频偶尔「呲」 | 已修：`ee802c8`（音频 0.5s 缓冲 + 会话内投票定载荷模式）；若仍出现请看日志 `underruns=`/`DEC: stats` | 抓 `logcat -s CarOne` 反馈 |

## 二、有线连接（USB AOA，usb-link-preferred=true）
1. 车机首页 CarLife 档 + 「连接方式」选 **USB 有线**。
2. 手机用**数据线**插车机 USB；手机需支持 AOA 配件模式（Android 5+ 均可）。
3. 车机侧会下发 AOA identity（Baidu / CarLife / 1.0.0）并切换配件模式，然后在本机起
   `127.0.0.1:7200` 等六条 socket 与手机 bulk 端点对接。
4. 有线 **与 CarLink 共用同一个 AOA 配件会话**：谁先连上，手机端配件身份就是谁写的。
   所以有线 CarLife ↔ CarLink 不能同时用；切换前先在车机「断开连接」，残留时拔插一次数据线。

## 三、三模式互斥
- 车机首页三选一：**CarLink / CarLife / CarPlay**，同一时刻只允许一个模式占用会话。
- 切换时会先停旧链路再起新链路（`ProjectionArbiter`）；若目标模式被占用，会提示
  「<模式> 会话占用中，先断开再切换」。CarLife 有线与 CarLink 共用 AOA 会话，尤其要注意。
- 启动页：左半边「打开投屏」、右半边「断开连接」（无连接时置灰）。

## 四、已知限制（2026-12-03）
- CarLife+ **无线**才是当前主用路径；有线 AOA 在 OPPO/一加机型上受手机端配件会话状态影响较大。
- 手机端 CarLife/Car+ 无 LAUNCHER activity，只能从系统设置入口进入，因此「免手动拉起」尚未实现。
