package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class DefaultDateTypeAdapter extends com.google.gson.TypeAdapter<java.util.Date> {
    private static final java.lang.String SIMPLE_NAME = "DefaultDateTypeAdapter";
    private final java.util.List<java.text.DateFormat> dateFormats;
    private final java.lang.Class<? extends java.util.Date> dateType;

    DefaultDateTypeAdapter(java.lang.Class<? extends java.util.Date> dateType) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        this.dateType = verifyDateType(dateType);
        arrayList.add(java.text.DateFormat.getDateTimeInstance(2, 2, java.util.Locale.US));
        if (!java.util.Locale.getDefault().equals(java.util.Locale.US)) {
            arrayList.add(java.text.DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.internal.JavaVersion.isJava9OrLater()) {
            arrayList.add(com.google.gson.internal.PreJava9DateFormatProvider.getUSDateTimeFormat(2, 2));
        }
    }

    DefaultDateTypeAdapter(java.lang.Class<? extends java.util.Date> dateType, java.lang.String datePattern) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        this.dateType = verifyDateType(dateType);
        arrayList.add(new java.text.SimpleDateFormat(datePattern, java.util.Locale.US));
        if (!java.util.Locale.getDefault().equals(java.util.Locale.US)) {
            arrayList.add(new java.text.SimpleDateFormat(datePattern));
        }
    }

    DefaultDateTypeAdapter(java.lang.Class<? extends java.util.Date> dateType, int style) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        this.dateType = verifyDateType(dateType);
        arrayList.add(java.text.DateFormat.getDateInstance(style, java.util.Locale.US));
        if (!java.util.Locale.getDefault().equals(java.util.Locale.US)) {
            arrayList.add(java.text.DateFormat.getDateInstance(style));
        }
        if (com.google.gson.internal.JavaVersion.isJava9OrLater()) {
            arrayList.add(com.google.gson.internal.PreJava9DateFormatProvider.getUSDateFormat(style));
        }
    }

    public DefaultDateTypeAdapter(int dateStyle, int timeStyle) {
        this(java.util.Date.class, dateStyle, timeStyle);
    }

    public DefaultDateTypeAdapter(java.lang.Class<? extends java.util.Date> dateType, int dateStyle, int timeStyle) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        this.dateType = verifyDateType(dateType);
        arrayList.add(java.text.DateFormat.getDateTimeInstance(dateStyle, timeStyle, java.util.Locale.US));
        if (!java.util.Locale.getDefault().equals(java.util.Locale.US)) {
            arrayList.add(java.text.DateFormat.getDateTimeInstance(dateStyle, timeStyle));
        }
        if (com.google.gson.internal.JavaVersion.isJava9OrLater()) {
            arrayList.add(com.google.gson.internal.PreJava9DateFormatProvider.getUSDateTimeFormat(dateStyle, timeStyle));
        }
    }

    private static java.lang.Class<? extends java.util.Date> verifyDateType(java.lang.Class<? extends java.util.Date> dateType) {
        if (dateType != java.util.Date.class && dateType != java.sql.Date.class && dateType != java.sql.Timestamp.class) {
            throw new java.lang.IllegalArgumentException("Date type must be one of " + java.util.Date.class + ", " + java.sql.Timestamp.class + ", or " + java.sql.Date.class + " but was " + dateType);
        }
        return dateType;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.JsonWriter out, java.util.Date value) throws java.io.IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        synchronized (this.dateFormats) {
            java.lang.String dateFormatAsString = this.dateFormats.get(0).format(value);
            out.value(dateFormatAsString);
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Date read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
        if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        java.util.Date date = deserializeToDate(in.nextString());
        java.lang.Class<? extends java.util.Date> cls = this.dateType;
        if (cls == java.util.Date.class) {
            return date;
        }
        if (cls == java.sql.Timestamp.class) {
            return new java.sql.Timestamp(date.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(date.getTime());
        }
        throw new java.lang.AssertionError();
    }

    private java.util.Date deserializeToDate(java.lang.String s) {
        synchronized (this.dateFormats) {
            java.util.Iterator<java.text.DateFormat> it = this.dateFormats.iterator();
            while (it.hasNext()) {
                java.text.DateFormat dateFormat = it.next();
                try {
                    return dateFormat.parse(s);
                } catch (java.text.ParseException e) {
                }
            }
            try {
                return com.google.gson.internal.bind.util.ISO8601Utils.parse(s, new java.text.ParsePosition(0));
            } catch (java.text.ParseException e2) {
                throw new com.google.gson.JsonSyntaxException(s, e2);
            }
        }
    }

    public java.lang.String toString() {
        java.text.DateFormat defaultFormat = this.dateFormats.get(0);
        if (defaultFormat instanceof java.text.SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((java.text.SimpleDateFormat) defaultFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + defaultFormat.getClass().getSimpleName() + ')';
    }
}
