package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DateTypeAdapter extends com.google.gson.TypeAdapter<java.util.Date> {
    public static final com.google.gson.TypeAdapterFactory FACTORY = new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
            if (typeToken.getRawType() == java.util.Date.class) {
                return new com.google.gson.internal.bind.DateTypeAdapter();
            }
            return null;
        }
    };
    private final java.util.List<java.text.DateFormat> dateFormats;

    public DateTypeAdapter() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.dateFormats = arrayList;
        arrayList.add(java.text.DateFormat.getDateTimeInstance(2, 2, java.util.Locale.US));
        if (!java.util.Locale.getDefault().equals(java.util.Locale.US)) {
            arrayList.add(java.text.DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.internal.JavaVersion.isJava9OrLater()) {
            arrayList.add(com.google.gson.internal.PreJava9DateFormatProvider.getUSDateTimeFormat(2, 2));
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Date read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
        if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        return deserializeToDate(in.nextString());
    }

    private synchronized java.util.Date deserializeToDate(java.lang.String json) {
        java.util.Iterator<java.text.DateFormat> it = this.dateFormats.iterator();
        while (it.hasNext()) {
            java.text.DateFormat dateFormat = it.next();
            try {
                return dateFormat.parse(json);
            } catch (java.text.ParseException e) {
            }
        }
        try {
            return com.google.gson.internal.bind.util.ISO8601Utils.parse(json, new java.text.ParsePosition(0));
        } catch (java.text.ParseException e2) {
            throw new com.google.gson.JsonSyntaxException(json, e2);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public synchronized void write(com.google.gson.stream.JsonWriter out, java.util.Date value) throws java.io.IOException {
        if (value == null) {
            out.nullValue();
        } else {
            java.lang.String dateFormatAsString = this.dateFormats.get(0).format(value);
            out.value(dateFormatAsString);
        }
    }
}
