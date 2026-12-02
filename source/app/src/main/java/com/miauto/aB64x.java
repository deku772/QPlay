package com.miauto;

/**
 * Android API &lt; 26 的 java.util.Base64 兼容实现。
 *
 * <p>类名刻意取 6 字节，使描述符与 SDK dex 里的原引用**逐字节等长**：
 * <pre>
 *   Ljava/util/Base64;         -&gt; Lcom/miauto/aB64x;          (18 B)
 *   Ljava/util/Base64$Encoder; -&gt; Lcom/miauto/aB64x$Encoder;  (26 B)
 *   Ljava/util/Base64$Decoder; -&gt; Lcom/miauto/aB64x$Decoder;  (26 B)
 * </pre>
 * injectIccoaDex 构建时对 SDK dex 做等长字符串替换；DEX 偏移/校验和不变。
 *
 * <p>ICCOA SDK 的 CarVerificationData.build() 调用 getEncoder()/getDecoder()，
 * 这两个 API 是 Android 8.0 / API 26 才加入 boot classpath。老车机
 * （alps MT8665_65_P / Android 7.0 API 24）实测 NoClassDefFoundError 直接崩溃。
 *
 * <p>只暴露 SDK 实际用到的 3 个方法，委托给 API 8+ 就存在的 android.util.Base64。
 * R8 keep 规则见 proguard-project.txt。
 */
public final class aB64x {

    private aB64x() {
    }

    public static Encoder getEncoder() {
        return new Encoder();
    }

    public static Decoder getDecoder() {
        return new Decoder();
    }

    public static final class Encoder {
        public String encodeToString(byte[] src) {
            return android.util.Base64.encodeToString(src, android.util.Base64.NO_WRAP);
        }
    }

    public static final class Decoder {
        public byte[] decode(String src) {
            return android.util.Base64.decode(src, android.util.Base64.DEFAULT);
        }
    }
}
