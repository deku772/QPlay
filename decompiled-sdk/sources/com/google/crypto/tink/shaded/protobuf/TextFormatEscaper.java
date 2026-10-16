package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class TextFormatEscaper {

    private interface ByteSequence {
        byte byteAt(int offset);

        int size();
    }

    private TextFormatEscaper() {
    }

    static java.lang.String escapeBytes(final com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence input) {
        java.lang.StringBuilder builder = new java.lang.StringBuilder(input.size());
        for (int i = 0; i < input.size(); i++) {
            byte b = input.byteAt(i);
            if (b == 34) {
                builder.append("\\\"");
            } else if (b == 39) {
                builder.append("\\'");
            } else if (b != 92) {
                switch (b) {
                    case 7:
                        builder.append("\\a");
                        break;
                    case 8:
                        builder.append("\\b");
                        break;
                    case 9:
                        builder.append("\\t");
                        break;
                    case 10:
                        builder.append("\\n");
                        break;
                    case 11:
                        builder.append("\\v");
                        break;
                    case 12:
                        builder.append("\\f");
                        break;
                    case 13:
                        builder.append("\\r");
                        break;
                    default:
                        if (b >= 32 && b <= 126) {
                            builder.append((char) b);
                            break;
                        } else {
                            builder.append('\\');
                            builder.append((char) (((b >>> 6) & 3) + 48));
                            builder.append((char) (((b >>> 3) & 7) + 48));
                            builder.append((char) ((b & 7) + 48));
                            break;
                        }
                }
            } else {
                builder.append("\\\\");
            }
        }
        return builder.toString();
    }

    static java.lang.String escapeBytes(final com.google.crypto.tink.shaded.protobuf.ByteString input) {
        return escapeBytes(new com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence() { // from class: com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.1
            @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence
            public int size() {
                return input.size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence
            public byte byteAt(int offset) {
                return input.byteAt(offset);
            }
        });
    }

    static java.lang.String escapeBytes(final byte[] input) {
        return escapeBytes(new com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence() { // from class: com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.2
            @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence
            public int size() {
                return input.length;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence
            public byte byteAt(int offset) {
                return input[offset];
            }
        });
    }

    static java.lang.String escapeText(final java.lang.String input) {
        return escapeBytes(com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(input));
    }

    static java.lang.String escapeDoubleQuotesAndBackslashes(final java.lang.String input) {
        return input.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
