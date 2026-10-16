package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonPrimitive extends com.google.gson.JsonElement {
    private final java.lang.Object value;

    public JsonPrimitive(java.lang.Boolean bool) {
        this.value = com.google.gson.internal.C$Gson$Preconditions.checkNotNull(bool);
    }

    public JsonPrimitive(java.lang.Number number) {
        this.value = com.google.gson.internal.C$Gson$Preconditions.checkNotNull(number);
    }

    public JsonPrimitive(java.lang.String string) {
        this.value = com.google.gson.internal.C$Gson$Preconditions.checkNotNull(string);
    }

    public JsonPrimitive(java.lang.Character c) {
        this.value = ((java.lang.Character) com.google.gson.internal.C$Gson$Preconditions.checkNotNull(c)).toString();
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonPrimitive deepCopy() {
        return this;
    }

    public boolean isBoolean() {
        return this.value instanceof java.lang.Boolean;
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        if (isBoolean()) {
            return ((java.lang.Boolean) this.value).booleanValue();
        }
        return java.lang.Boolean.parseBoolean(getAsString());
    }

    public boolean isNumber() {
        return this.value instanceof java.lang.Number;
    }

    @Override // com.google.gson.JsonElement
    public java.lang.Number getAsNumber() {
        java.lang.Object obj = this.value;
        return obj instanceof java.lang.String ? new com.google.gson.internal.LazilyParsedNumber((java.lang.String) this.value) : (java.lang.Number) obj;
    }

    public boolean isString() {
        return this.value instanceof java.lang.String;
    }

    @Override // com.google.gson.JsonElement
    public java.lang.String getAsString() {
        if (isNumber()) {
            return getAsNumber().toString();
        }
        if (isBoolean()) {
            return ((java.lang.Boolean) this.value).toString();
        }
        return (java.lang.String) this.value;
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        return isNumber() ? getAsNumber().doubleValue() : java.lang.Double.parseDouble(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigDecimal getAsBigDecimal() {
        java.lang.Object obj = this.value;
        return obj instanceof java.math.BigDecimal ? (java.math.BigDecimal) obj : new java.math.BigDecimal(this.value.toString());
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigInteger getAsBigInteger() {
        java.lang.Object obj = this.value;
        return obj instanceof java.math.BigInteger ? (java.math.BigInteger) obj : new java.math.BigInteger(this.value.toString());
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        return isNumber() ? getAsNumber().floatValue() : java.lang.Float.parseFloat(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        return isNumber() ? getAsNumber().longValue() : java.lang.Long.parseLong(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        return isNumber() ? getAsNumber().shortValue() : java.lang.Short.parseShort(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        return isNumber() ? getAsNumber().intValue() : java.lang.Integer.parseInt(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        return isNumber() ? getAsNumber().byteValue() : java.lang.Byte.parseByte(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public char getAsCharacter() {
        return getAsString().charAt(0);
    }

    public int hashCode() {
        if (this.value == null) {
            return 31;
        }
        if (isIntegral(this)) {
            long value = getAsNumber().longValue();
            return (int) ((value >>> 32) ^ value);
        }
        java.lang.Object obj = this.value;
        if (obj instanceof java.lang.Number) {
            long value2 = java.lang.Double.doubleToLongBits(getAsNumber().doubleValue());
            return (int) ((value2 >>> 32) ^ value2);
        }
        return obj.hashCode();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.google.gson.JsonPrimitive other = (com.google.gson.JsonPrimitive) obj;
        if (this.value == null) {
            if (other.value == null) {
                return true;
            }
            return false;
        }
        if (isIntegral(this) && isIntegral(other)) {
            if (getAsNumber().longValue() == other.getAsNumber().longValue()) {
                return true;
            }
            return false;
        }
        java.lang.Object obj2 = this.value;
        if ((obj2 instanceof java.lang.Number) && (other.value instanceof java.lang.Number)) {
            double a = getAsNumber().doubleValue();
            double b = other.getAsNumber().doubleValue();
            if (a == b) {
                return true;
            }
            if (java.lang.Double.isNaN(a) && java.lang.Double.isNaN(b)) {
                return true;
            }
            return false;
        }
        return obj2.equals(other.value);
    }

    private static boolean isIntegral(com.google.gson.JsonPrimitive primitive) {
        java.lang.Object obj = primitive.value;
        if (!(obj instanceof java.lang.Number)) {
            return false;
        }
        java.lang.Number number = (java.lang.Number) obj;
        return (number instanceof java.math.BigInteger) || (number instanceof java.lang.Long) || (number instanceof java.lang.Integer) || (number instanceof java.lang.Short) || (number instanceof java.lang.Byte);
    }
}
