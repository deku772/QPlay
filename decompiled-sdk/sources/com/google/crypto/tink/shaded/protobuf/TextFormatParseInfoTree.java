package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TextFormatParseInfoTree {
    private java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation>> locationsFromField;
    java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree>> subtreesFromField;

    private TextFormatParseInfoTree(java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation>> locationsFromField, java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder>> subtreeBuildersFromField) {
        java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation>> locs = new java.util.HashMap<>();
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation>> kv : locationsFromField.entrySet()) {
            locs.put(kv.getKey(), java.util.Collections.unmodifiableList(kv.getValue()));
        }
        this.locationsFromField = java.util.Collections.unmodifiableMap(locs);
        java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree>> subs = new java.util.HashMap<>();
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder>> kv2 : subtreeBuildersFromField.entrySet()) {
            java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree> submessagesOfField = new java.util.ArrayList<>();
            for (com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder subBuilder : kv2.getValue()) {
                submessagesOfField.add(subBuilder.build());
            }
            subs.put(kv2.getKey(), java.util.Collections.unmodifiableList(submessagesOfField));
        }
        this.subtreesFromField = java.util.Collections.unmodifiableMap(subs);
    }

    public java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation> getLocations(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
        java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation> result = this.locationsFromField.get(fieldDescriptor);
        return result == null ? java.util.Collections.emptyList() : result;
    }

    public com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation getLocation(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor, int index) {
        return (com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation) getFromList(getLocations(fieldDescriptor), index, fieldDescriptor);
    }

    public java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree> getNestedTrees(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
        java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree> result = this.subtreesFromField.get(fieldDescriptor);
        return result == null ? java.util.Collections.emptyList() : result;
    }

    public com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree getNestedTree(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor, int index) {
        return (com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree) getFromList(getNestedTrees(fieldDescriptor), index, fieldDescriptor);
    }

    public static com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder builder() {
        return new com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder();
    }

    private static <T> T getFromList(java.util.List<T> list, int index, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
        if (index >= list.size() || index < 0) {
            java.lang.Object[] objArr = new java.lang.Object[2];
            objArr[0] = fieldDescriptor == null ? "<null>" : fieldDescriptor.getName();
            objArr[1] = java.lang.Integer.valueOf(index);
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Illegal index field: %s, index %d", objArr));
        }
        return list.get(index);
    }

    public static class Builder {
        private java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation>> locationsFromField;
        private java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder>> subtreeBuildersFromField;

        private Builder() {
            this.locationsFromField = new java.util.HashMap();
            this.subtreeBuildersFromField = new java.util.HashMap();
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder setLocation(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor, com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation location) {
            java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation> fieldLocations = this.locationsFromField.get(fieldDescriptor);
            if (fieldLocations == null) {
                fieldLocations = new java.util.ArrayList();
                this.locationsFromField.put(fieldDescriptor, fieldLocations);
            }
            fieldLocations.add(location);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder getBuilderForSubMessageField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
            java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder> submessageBuilders = this.subtreeBuildersFromField.get(fieldDescriptor);
            if (submessageBuilders == null) {
                submessageBuilders = new java.util.ArrayList();
                this.subtreeBuildersFromField.put(fieldDescriptor, submessageBuilders);
            }
            com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder subtreeBuilder = new com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder();
            submessageBuilders.add(subtreeBuilder);
            return subtreeBuilder;
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree build() {
            return new com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree(this.locationsFromField, this.subtreeBuildersFromField);
        }
    }
}
