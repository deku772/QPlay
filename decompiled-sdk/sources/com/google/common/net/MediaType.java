package com.google.common.net;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MediaType {

    @com.google.errorprone.annotations.concurrent.LazyInit
    private int hashCode;
    private final com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> parameters;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private com.google.common.base.Optional<java.nio.charset.Charset> parsedCharset;
    private final java.lang.String subtype;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private java.lang.String toString;
    private final java.lang.String type;
    private static final java.lang.String CHARSET_ATTRIBUTE = "charset";
    private static final com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> UTF_8_CONSTANT_PARAMETERS = com.google.common.collect.ImmutableListMultimap.of(CHARSET_ATTRIBUTE, com.google.common.base.Ascii.toLowerCase(com.google.common.base.Charsets.UTF_8.name()));
    private static final com.google.common.base.CharMatcher TOKEN_MATCHER = com.google.common.base.CharMatcher.ascii().and(com.google.common.base.CharMatcher.javaIsoControl().negate()).and(com.google.common.base.CharMatcher.isNot(' ')).and(com.google.common.base.CharMatcher.noneOf("()<>@,;:\\\"/[]?="));
    private static final com.google.common.base.CharMatcher QUOTED_TEXT_MATCHER = com.google.common.base.CharMatcher.ascii().and(com.google.common.base.CharMatcher.noneOf("\"\\\r"));
    private static final com.google.common.base.CharMatcher LINEAR_WHITE_SPACE = com.google.common.base.CharMatcher.anyOf(" \t\r\n");
    private static final java.util.Map<com.google.common.net.MediaType, com.google.common.net.MediaType> KNOWN_TYPES = com.google.common.collect.Maps.newHashMap();
    private static final java.lang.String WILDCARD = "*";
    public static final com.google.common.net.MediaType ANY_TYPE = createConstant(WILDCARD, WILDCARD);
    private static final java.lang.String TEXT_TYPE = "text";
    public static final com.google.common.net.MediaType ANY_TEXT_TYPE = createConstant(TEXT_TYPE, WILDCARD);
    private static final java.lang.String IMAGE_TYPE = "image";
    public static final com.google.common.net.MediaType ANY_IMAGE_TYPE = createConstant(IMAGE_TYPE, WILDCARD);
    private static final java.lang.String AUDIO_TYPE = "audio";
    public static final com.google.common.net.MediaType ANY_AUDIO_TYPE = createConstant(AUDIO_TYPE, WILDCARD);
    private static final java.lang.String VIDEO_TYPE = "video";
    public static final com.google.common.net.MediaType ANY_VIDEO_TYPE = createConstant(VIDEO_TYPE, WILDCARD);
    private static final java.lang.String APPLICATION_TYPE = "application";
    public static final com.google.common.net.MediaType ANY_APPLICATION_TYPE = createConstant(APPLICATION_TYPE, WILDCARD);
    private static final java.lang.String FONT_TYPE = "font";
    public static final com.google.common.net.MediaType ANY_FONT_TYPE = createConstant(FONT_TYPE, WILDCARD);
    public static final com.google.common.net.MediaType CACHE_MANIFEST_UTF_8 = createConstantUtf8(TEXT_TYPE, "cache-manifest");
    public static final com.google.common.net.MediaType CSS_UTF_8 = createConstantUtf8(TEXT_TYPE, "css");
    public static final com.google.common.net.MediaType CSV_UTF_8 = createConstantUtf8(TEXT_TYPE, "csv");
    public static final com.google.common.net.MediaType HTML_UTF_8 = createConstantUtf8(TEXT_TYPE, "html");
    public static final com.google.common.net.MediaType I_CALENDAR_UTF_8 = createConstantUtf8(TEXT_TYPE, "calendar");
    public static final com.google.common.net.MediaType PLAIN_TEXT_UTF_8 = createConstantUtf8(TEXT_TYPE, "plain");
    public static final com.google.common.net.MediaType TEXT_JAVASCRIPT_UTF_8 = createConstantUtf8(TEXT_TYPE, "javascript");
    public static final com.google.common.net.MediaType TSV_UTF_8 = createConstantUtf8(TEXT_TYPE, "tab-separated-values");
    public static final com.google.common.net.MediaType VCARD_UTF_8 = createConstantUtf8(TEXT_TYPE, "vcard");
    public static final com.google.common.net.MediaType WML_UTF_8 = createConstantUtf8(TEXT_TYPE, "vnd.wap.wml");
    public static final com.google.common.net.MediaType XML_UTF_8 = createConstantUtf8(TEXT_TYPE, "xml");
    public static final com.google.common.net.MediaType VTT_UTF_8 = createConstantUtf8(TEXT_TYPE, "vtt");
    public static final com.google.common.net.MediaType BMP = createConstant(IMAGE_TYPE, "bmp");
    public static final com.google.common.net.MediaType CRW = createConstant(IMAGE_TYPE, "x-canon-crw");
    public static final com.google.common.net.MediaType GIF = createConstant(IMAGE_TYPE, "gif");
    public static final com.google.common.net.MediaType ICO = createConstant(IMAGE_TYPE, "vnd.microsoft.icon");
    public static final com.google.common.net.MediaType JPEG = createConstant(IMAGE_TYPE, "jpeg");
    public static final com.google.common.net.MediaType PNG = createConstant(IMAGE_TYPE, "png");
    public static final com.google.common.net.MediaType PSD = createConstant(IMAGE_TYPE, "vnd.adobe.photoshop");
    public static final com.google.common.net.MediaType SVG_UTF_8 = createConstantUtf8(IMAGE_TYPE, "svg+xml");
    public static final com.google.common.net.MediaType TIFF = createConstant(IMAGE_TYPE, "tiff");
    public static final com.google.common.net.MediaType WEBP = createConstant(IMAGE_TYPE, "webp");
    public static final com.google.common.net.MediaType HEIF = createConstant(IMAGE_TYPE, "heif");
    public static final com.google.common.net.MediaType JP2K = createConstant(IMAGE_TYPE, "jp2");
    public static final com.google.common.net.MediaType MP4_AUDIO = createConstant(AUDIO_TYPE, "mp4");
    public static final com.google.common.net.MediaType MPEG_AUDIO = createConstant(AUDIO_TYPE, "mpeg");
    public static final com.google.common.net.MediaType OGG_AUDIO = createConstant(AUDIO_TYPE, "ogg");
    public static final com.google.common.net.MediaType WEBM_AUDIO = createConstant(AUDIO_TYPE, "webm");
    public static final com.google.common.net.MediaType L16_AUDIO = createConstant(AUDIO_TYPE, "l16");
    public static final com.google.common.net.MediaType L24_AUDIO = createConstant(AUDIO_TYPE, "l24");
    public static final com.google.common.net.MediaType BASIC_AUDIO = createConstant(AUDIO_TYPE, "basic");
    public static final com.google.common.net.MediaType AAC_AUDIO = createConstant(AUDIO_TYPE, "aac");
    public static final com.google.common.net.MediaType VORBIS_AUDIO = createConstant(AUDIO_TYPE, "vorbis");
    public static final com.google.common.net.MediaType WMA_AUDIO = createConstant(AUDIO_TYPE, "x-ms-wma");
    public static final com.google.common.net.MediaType WAX_AUDIO = createConstant(AUDIO_TYPE, "x-ms-wax");
    public static final com.google.common.net.MediaType VND_REAL_AUDIO = createConstant(AUDIO_TYPE, "vnd.rn-realaudio");
    public static final com.google.common.net.MediaType VND_WAVE_AUDIO = createConstant(AUDIO_TYPE, "vnd.wave");
    public static final com.google.common.net.MediaType MP4_VIDEO = createConstant(VIDEO_TYPE, "mp4");
    public static final com.google.common.net.MediaType MPEG_VIDEO = createConstant(VIDEO_TYPE, "mpeg");
    public static final com.google.common.net.MediaType OGG_VIDEO = createConstant(VIDEO_TYPE, "ogg");
    public static final com.google.common.net.MediaType QUICKTIME = createConstant(VIDEO_TYPE, "quicktime");
    public static final com.google.common.net.MediaType WEBM_VIDEO = createConstant(VIDEO_TYPE, "webm");
    public static final com.google.common.net.MediaType WMV = createConstant(VIDEO_TYPE, "x-ms-wmv");
    public static final com.google.common.net.MediaType FLV_VIDEO = createConstant(VIDEO_TYPE, "x-flv");
    public static final com.google.common.net.MediaType THREE_GPP_VIDEO = createConstant(VIDEO_TYPE, "3gpp");
    public static final com.google.common.net.MediaType THREE_GPP2_VIDEO = createConstant(VIDEO_TYPE, "3gpp2");
    public static final com.google.common.net.MediaType APPLICATION_XML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "xml");
    public static final com.google.common.net.MediaType ATOM_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "atom+xml");
    public static final com.google.common.net.MediaType BZIP2 = createConstant(APPLICATION_TYPE, "x-bzip2");
    public static final com.google.common.net.MediaType DART_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "dart");
    public static final com.google.common.net.MediaType APPLE_PASSBOOK = createConstant(APPLICATION_TYPE, "vnd.apple.pkpass");
    public static final com.google.common.net.MediaType EOT = createConstant(APPLICATION_TYPE, "vnd.ms-fontobject");
    public static final com.google.common.net.MediaType EPUB = createConstant(APPLICATION_TYPE, "epub+zip");
    public static final com.google.common.net.MediaType FORM_DATA = createConstant(APPLICATION_TYPE, "x-www-form-urlencoded");
    public static final com.google.common.net.MediaType KEY_ARCHIVE = createConstant(APPLICATION_TYPE, "pkcs12");
    public static final com.google.common.net.MediaType APPLICATION_BINARY = createConstant(APPLICATION_TYPE, "binary");
    public static final com.google.common.net.MediaType GEO_JSON = createConstant(APPLICATION_TYPE, "geo+json");
    public static final com.google.common.net.MediaType GZIP = createConstant(APPLICATION_TYPE, "x-gzip");
    public static final com.google.common.net.MediaType HAL_JSON = createConstant(APPLICATION_TYPE, "hal+json");
    public static final com.google.common.net.MediaType JAVASCRIPT_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "javascript");
    public static final com.google.common.net.MediaType JOSE = createConstant(APPLICATION_TYPE, "jose");
    public static final com.google.common.net.MediaType JOSE_JSON = createConstant(APPLICATION_TYPE, "jose+json");
    public static final com.google.common.net.MediaType JSON_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "json");
    public static final com.google.common.net.MediaType MANIFEST_JSON_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "manifest+json");
    public static final com.google.common.net.MediaType KML = createConstant(APPLICATION_TYPE, "vnd.google-earth.kml+xml");
    public static final com.google.common.net.MediaType KMZ = createConstant(APPLICATION_TYPE, "vnd.google-earth.kmz");
    public static final com.google.common.net.MediaType MBOX = createConstant(APPLICATION_TYPE, "mbox");
    public static final com.google.common.net.MediaType APPLE_MOBILE_CONFIG = createConstant(APPLICATION_TYPE, "x-apple-aspen-config");
    public static final com.google.common.net.MediaType MICROSOFT_EXCEL = createConstant(APPLICATION_TYPE, "vnd.ms-excel");
    public static final com.google.common.net.MediaType MICROSOFT_OUTLOOK = createConstant(APPLICATION_TYPE, "vnd.ms-outlook");
    public static final com.google.common.net.MediaType MICROSOFT_POWERPOINT = createConstant(APPLICATION_TYPE, "vnd.ms-powerpoint");
    public static final com.google.common.net.MediaType MICROSOFT_WORD = createConstant(APPLICATION_TYPE, "msword");
    public static final com.google.common.net.MediaType MEDIA_PRESENTATION_DESCRIPTION = createConstant(APPLICATION_TYPE, "dash+xml");
    public static final com.google.common.net.MediaType WASM_APPLICATION = createConstant(APPLICATION_TYPE, "wasm");
    public static final com.google.common.net.MediaType NACL_APPLICATION = createConstant(APPLICATION_TYPE, "x-nacl");
    public static final com.google.common.net.MediaType NACL_PORTABLE_APPLICATION = createConstant(APPLICATION_TYPE, "x-pnacl");
    public static final com.google.common.net.MediaType OCTET_STREAM = createConstant(APPLICATION_TYPE, "octet-stream");
    public static final com.google.common.net.MediaType OGG_CONTAINER = createConstant(APPLICATION_TYPE, "ogg");
    public static final com.google.common.net.MediaType OOXML_DOCUMENT = createConstant(APPLICATION_TYPE, "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final com.google.common.net.MediaType OOXML_PRESENTATION = createConstant(APPLICATION_TYPE, "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final com.google.common.net.MediaType OOXML_SHEET = createConstant(APPLICATION_TYPE, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final com.google.common.net.MediaType OPENDOCUMENT_GRAPHICS = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.graphics");
    public static final com.google.common.net.MediaType OPENDOCUMENT_PRESENTATION = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.presentation");
    public static final com.google.common.net.MediaType OPENDOCUMENT_SPREADSHEET = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.spreadsheet");
    public static final com.google.common.net.MediaType OPENDOCUMENT_TEXT = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.text");
    public static final com.google.common.net.MediaType OPENSEARCH_DESCRIPTION_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "opensearchdescription+xml");
    public static final com.google.common.net.MediaType PDF = createConstant(APPLICATION_TYPE, "pdf");
    public static final com.google.common.net.MediaType POSTSCRIPT = createConstant(APPLICATION_TYPE, "postscript");
    public static final com.google.common.net.MediaType PROTOBUF = createConstant(APPLICATION_TYPE, "protobuf");
    public static final com.google.common.net.MediaType RDF_XML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "rdf+xml");
    public static final com.google.common.net.MediaType RTF_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "rtf");
    public static final com.google.common.net.MediaType SFNT = createConstant(APPLICATION_TYPE, "font-sfnt");
    public static final com.google.common.net.MediaType SHOCKWAVE_FLASH = createConstant(APPLICATION_TYPE, "x-shockwave-flash");
    public static final com.google.common.net.MediaType SKETCHUP = createConstant(APPLICATION_TYPE, "vnd.sketchup.skp");
    public static final com.google.common.net.MediaType SOAP_XML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "soap+xml");
    public static final com.google.common.net.MediaType TAR = createConstant(APPLICATION_TYPE, "x-tar");
    public static final com.google.common.net.MediaType WOFF = createConstant(APPLICATION_TYPE, "font-woff");
    public static final com.google.common.net.MediaType WOFF2 = createConstant(APPLICATION_TYPE, "font-woff2");
    public static final com.google.common.net.MediaType XHTML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "xhtml+xml");
    public static final com.google.common.net.MediaType XRD_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "xrd+xml");
    public static final com.google.common.net.MediaType ZIP = createConstant(APPLICATION_TYPE, "zip");
    public static final com.google.common.net.MediaType FONT_COLLECTION = createConstant(FONT_TYPE, "collection");
    public static final com.google.common.net.MediaType FONT_OTF = createConstant(FONT_TYPE, "otf");
    public static final com.google.common.net.MediaType FONT_SFNT = createConstant(FONT_TYPE, "sfnt");
    public static final com.google.common.net.MediaType FONT_TTF = createConstant(FONT_TYPE, "ttf");
    public static final com.google.common.net.MediaType FONT_WOFF = createConstant(FONT_TYPE, "woff");
    public static final com.google.common.net.MediaType FONT_WOFF2 = createConstant(FONT_TYPE, "woff2");
    private static final com.google.common.base.Joiner.MapJoiner PARAMETER_JOINER = com.google.common.base.Joiner.on("; ").withKeyValueSeparator("=");

    private static com.google.common.net.MediaType createConstant(java.lang.String type, java.lang.String subtype) {
        com.google.common.net.MediaType mediaType = addKnownType(new com.google.common.net.MediaType(type, subtype, com.google.common.collect.ImmutableListMultimap.of()));
        mediaType.parsedCharset = com.google.common.base.Optional.absent();
        return mediaType;
    }

    private static com.google.common.net.MediaType createConstantUtf8(java.lang.String type, java.lang.String subtype) {
        com.google.common.net.MediaType mediaType = addKnownType(new com.google.common.net.MediaType(type, subtype, UTF_8_CONSTANT_PARAMETERS));
        mediaType.parsedCharset = com.google.common.base.Optional.of(com.google.common.base.Charsets.UTF_8);
        return mediaType;
    }

    private static com.google.common.net.MediaType addKnownType(com.google.common.net.MediaType mediaType) {
        KNOWN_TYPES.put(mediaType, mediaType);
        return mediaType;
    }

    private MediaType(java.lang.String type, java.lang.String subtype, com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> parameters) {
        this.type = type;
        this.subtype = subtype;
        this.parameters = parameters;
    }

    public java.lang.String type() {
        return this.type;
    }

    public java.lang.String subtype() {
        return this.subtype;
    }

    public com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> parameters() {
        return this.parameters;
    }

    private java.util.Map<java.lang.String, com.google.common.collect.ImmutableMultiset<java.lang.String>> parametersAsMap() {
        return com.google.common.collect.Maps.transformValues(this.parameters.asMap(), new com.google.common.base.Function<java.util.Collection<java.lang.String>, com.google.common.collect.ImmutableMultiset<java.lang.String>>(this) { // from class: com.google.common.net.MediaType.1
            @Override // com.google.common.base.Function
            public com.google.common.collect.ImmutableMultiset<java.lang.String> apply(java.util.Collection<java.lang.String> input) {
                return com.google.common.collect.ImmutableMultiset.copyOf(input);
            }
        });
    }

    public com.google.common.base.Optional<java.nio.charset.Charset> charset() {
        com.google.common.base.Optional<java.nio.charset.Charset> local = this.parsedCharset;
        if (local == null) {
            java.lang.String value = null;
            local = com.google.common.base.Optional.absent();
            com.google.common.collect.UnmodifiableIterator<java.lang.String> it = this.parameters.get((com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String>) CHARSET_ATTRIBUTE).iterator();
            while (it.hasNext()) {
                java.lang.String currentValue = it.next();
                if (value == null) {
                    value = currentValue;
                    local = com.google.common.base.Optional.of(java.nio.charset.Charset.forName(value));
                } else if (!value.equals(currentValue)) {
                    throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(value).length() + 35 + java.lang.String.valueOf(currentValue).length()).append("Multiple charset values defined: ").append(value).append(", ").append(currentValue).toString());
                }
            }
            this.parsedCharset = local;
        }
        return local;
    }

    public com.google.common.net.MediaType withoutParameters() {
        return this.parameters.isEmpty() ? this : create(this.type, this.subtype);
    }

    public com.google.common.net.MediaType withParameters(com.google.common.collect.Multimap<java.lang.String, java.lang.String> parameters) {
        return create(this.type, this.subtype, parameters);
    }

    public com.google.common.net.MediaType withParameters(java.lang.String attribute, java.lang.Iterable<java.lang.String> values) {
        com.google.common.base.Preconditions.checkNotNull(attribute);
        com.google.common.base.Preconditions.checkNotNull(values);
        java.lang.String normalizedAttribute = normalizeToken(attribute);
        com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String> builder = com.google.common.collect.ImmutableListMultimap.builder();
        com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<java.lang.String, java.lang.String>> it = this.parameters.entries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<java.lang.String, java.lang.String> entry = it.next();
            java.lang.String key = entry.getKey();
            if (!normalizedAttribute.equals(key)) {
                builder.put((com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String>) key, entry.getValue());
            }
        }
        for (java.lang.String value : values) {
            builder.put((com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String>) normalizedAttribute, normalizeParameterValue(normalizedAttribute, value));
        }
        com.google.common.net.MediaType mediaType = new com.google.common.net.MediaType(this.type, this.subtype, builder.build());
        if (!normalizedAttribute.equals(CHARSET_ATTRIBUTE)) {
            mediaType.parsedCharset = this.parsedCharset;
        }
        return (com.google.common.net.MediaType) com.google.common.base.MoreObjects.firstNonNull(KNOWN_TYPES.get(mediaType), mediaType);
    }

    public com.google.common.net.MediaType withParameter(java.lang.String attribute, java.lang.String value) {
        return withParameters(attribute, com.google.common.collect.ImmutableSet.of(value));
    }

    public com.google.common.net.MediaType withCharset(java.nio.charset.Charset charset) {
        com.google.common.base.Preconditions.checkNotNull(charset);
        com.google.common.net.MediaType withCharset = withParameter(CHARSET_ATTRIBUTE, charset.name());
        withCharset.parsedCharset = com.google.common.base.Optional.of(charset);
        return withCharset;
    }

    public boolean hasWildcard() {
        return WILDCARD.equals(this.type) || WILDCARD.equals(this.subtype);
    }

    public boolean is(com.google.common.net.MediaType mediaTypeRange) {
        return (mediaTypeRange.type.equals(WILDCARD) || mediaTypeRange.type.equals(this.type)) && (mediaTypeRange.subtype.equals(WILDCARD) || mediaTypeRange.subtype.equals(this.subtype)) && this.parameters.entries().containsAll(mediaTypeRange.parameters.entries());
    }

    public static com.google.common.net.MediaType create(java.lang.String type, java.lang.String subtype) {
        com.google.common.net.MediaType mediaType = create(type, subtype, com.google.common.collect.ImmutableListMultimap.of());
        mediaType.parsedCharset = com.google.common.base.Optional.absent();
        return mediaType;
    }

    private static com.google.common.net.MediaType create(java.lang.String type, java.lang.String subtype, com.google.common.collect.Multimap<java.lang.String, java.lang.String> parameters) {
        com.google.common.base.Preconditions.checkNotNull(type);
        com.google.common.base.Preconditions.checkNotNull(subtype);
        com.google.common.base.Preconditions.checkNotNull(parameters);
        java.lang.String normalizedType = normalizeToken(type);
        java.lang.String normalizedSubtype = normalizeToken(subtype);
        com.google.common.base.Preconditions.checkArgument(!WILDCARD.equals(normalizedType) || WILDCARD.equals(normalizedSubtype), "A wildcard type cannot be used with a non-wildcard subtype");
        com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String> builder = com.google.common.collect.ImmutableListMultimap.builder();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : parameters.entries()) {
            java.lang.String attribute = normalizeToken(entry.getKey());
            builder.put((com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String>) attribute, normalizeParameterValue(attribute, entry.getValue()));
        }
        com.google.common.net.MediaType mediaType = new com.google.common.net.MediaType(normalizedType, normalizedSubtype, builder.build());
        return (com.google.common.net.MediaType) com.google.common.base.MoreObjects.firstNonNull(KNOWN_TYPES.get(mediaType), mediaType);
    }

    static com.google.common.net.MediaType createApplicationType(java.lang.String subtype) {
        return create(APPLICATION_TYPE, subtype);
    }

    static com.google.common.net.MediaType createAudioType(java.lang.String subtype) {
        return create(AUDIO_TYPE, subtype);
    }

    static com.google.common.net.MediaType createFontType(java.lang.String subtype) {
        return create(FONT_TYPE, subtype);
    }

    static com.google.common.net.MediaType createImageType(java.lang.String subtype) {
        return create(IMAGE_TYPE, subtype);
    }

    static com.google.common.net.MediaType createTextType(java.lang.String subtype) {
        return create(TEXT_TYPE, subtype);
    }

    static com.google.common.net.MediaType createVideoType(java.lang.String subtype) {
        return create(VIDEO_TYPE, subtype);
    }

    private static java.lang.String normalizeToken(java.lang.String token) {
        com.google.common.base.Preconditions.checkArgument(TOKEN_MATCHER.matchesAllOf(token));
        com.google.common.base.Preconditions.checkArgument(!token.isEmpty());
        return com.google.common.base.Ascii.toLowerCase(token);
    }

    private static java.lang.String normalizeParameterValue(java.lang.String attribute, java.lang.String value) {
        com.google.common.base.Preconditions.checkNotNull(value);
        com.google.common.base.Preconditions.checkArgument(com.google.common.base.CharMatcher.ascii().matchesAllOf(value), "parameter values must be ASCII: %s", value);
        return CHARSET_ATTRIBUTE.equals(attribute) ? com.google.common.base.Ascii.toLowerCase(value) : value;
    }

    public static com.google.common.net.MediaType parse(java.lang.String input) {
        java.lang.String value;
        com.google.common.base.Preconditions.checkNotNull(input);
        com.google.common.net.MediaType.Tokenizer tokenizer = new com.google.common.net.MediaType.Tokenizer(input);
        try {
            com.google.common.base.CharMatcher charMatcher = TOKEN_MATCHER;
            java.lang.String type = tokenizer.consumeToken(charMatcher);
            tokenizer.consumeCharacter('/');
            java.lang.String subtype = tokenizer.consumeToken(charMatcher);
            com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String> parameters = com.google.common.collect.ImmutableListMultimap.builder();
            while (tokenizer.hasMore()) {
                com.google.common.base.CharMatcher charMatcher2 = LINEAR_WHITE_SPACE;
                tokenizer.consumeTokenIfPresent(charMatcher2);
                tokenizer.consumeCharacter(';');
                tokenizer.consumeTokenIfPresent(charMatcher2);
                com.google.common.base.CharMatcher charMatcher3 = TOKEN_MATCHER;
                java.lang.String attribute = tokenizer.consumeToken(charMatcher3);
                tokenizer.consumeCharacter('=');
                if ('\"' == tokenizer.previewChar()) {
                    tokenizer.consumeCharacter('\"');
                    java.lang.StringBuilder valueBuilder = new java.lang.StringBuilder();
                    while ('\"' != tokenizer.previewChar()) {
                        if ('\\' == tokenizer.previewChar()) {
                            tokenizer.consumeCharacter('\\');
                            valueBuilder.append(tokenizer.consumeCharacter(com.google.common.base.CharMatcher.ascii()));
                        } else {
                            valueBuilder.append(tokenizer.consumeToken(QUOTED_TEXT_MATCHER));
                        }
                    }
                    value = valueBuilder.toString();
                    tokenizer.consumeCharacter('\"');
                } else {
                    value = tokenizer.consumeToken(charMatcher3);
                }
                parameters.put((com.google.common.collect.ImmutableListMultimap.Builder<java.lang.String, java.lang.String>) attribute, value);
            }
            return create(type, subtype, parameters.build());
        } catch (java.lang.IllegalStateException e) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(input).length() + 18).append("Could not parse '").append(input).append("'").toString(), e);
        }
    }

    private static final class Tokenizer {
        final java.lang.String input;
        int position = 0;

        Tokenizer(java.lang.String input) {
            this.input = input;
        }

        java.lang.String consumeTokenIfPresent(com.google.common.base.CharMatcher matcher) {
            com.google.common.base.Preconditions.checkState(hasMore());
            int startPosition = this.position;
            this.position = matcher.negate().indexIn(this.input, startPosition);
            return hasMore() ? this.input.substring(startPosition, this.position) : this.input.substring(startPosition);
        }

        java.lang.String consumeToken(com.google.common.base.CharMatcher matcher) {
            int startPosition = this.position;
            java.lang.String token = consumeTokenIfPresent(matcher);
            com.google.common.base.Preconditions.checkState(this.position != startPosition);
            return token;
        }

        char consumeCharacter(com.google.common.base.CharMatcher matcher) {
            com.google.common.base.Preconditions.checkState(hasMore());
            char c = previewChar();
            com.google.common.base.Preconditions.checkState(matcher.matches(c));
            this.position++;
            return c;
        }

        char consumeCharacter(char c) {
            com.google.common.base.Preconditions.checkState(hasMore());
            com.google.common.base.Preconditions.checkState(previewChar() == c);
            this.position++;
            return c;
        }

        char previewChar() {
            com.google.common.base.Preconditions.checkState(hasMore());
            return this.input.charAt(this.position);
        }

        boolean hasMore() {
            int i = this.position;
            return i >= 0 && i < this.input.length();
        }
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.net.MediaType)) {
            return false;
        }
        com.google.common.net.MediaType that = (com.google.common.net.MediaType) obj;
        return this.type.equals(that.type) && this.subtype.equals(that.subtype) && parametersAsMap().equals(that.parametersAsMap());
    }

    public int hashCode() {
        int h = this.hashCode;
        if (h == 0) {
            int h2 = com.google.common.base.Objects.hashCode(this.type, this.subtype, parametersAsMap());
            this.hashCode = h2;
            return h2;
        }
        return h;
    }

    public java.lang.String toString() {
        java.lang.String result = this.toString;
        if (result == null) {
            java.lang.String result2 = computeToString();
            this.toString = result2;
            return result2;
        }
        return result;
    }

    private java.lang.String computeToString() {
        java.lang.StringBuilder builder = new java.lang.StringBuilder().append(this.type).append('/').append(this.subtype);
        if (!this.parameters.isEmpty()) {
            builder.append("; ");
            com.google.common.collect.Multimap<java.lang.String, java.lang.String> quotedParameters = com.google.common.collect.Multimaps.transformValues((com.google.common.collect.ListMultimap) this.parameters, (com.google.common.base.Function) new com.google.common.base.Function<java.lang.String, java.lang.String>(this) { // from class: com.google.common.net.MediaType.2
                @Override // com.google.common.base.Function
                public java.lang.String apply(java.lang.String value) {
                    if (!com.google.common.net.MediaType.TOKEN_MATCHER.matchesAllOf(value) || value.isEmpty()) {
                        return com.google.common.net.MediaType.escapeAndQuote(value);
                    }
                    return value;
                }
            });
            PARAMETER_JOINER.appendTo(builder, (java.lang.Iterable<? extends java.util.Map.Entry<?, ?>>) quotedParameters.entries());
        }
        return builder.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String escapeAndQuote(java.lang.String value) {
        java.lang.StringBuilder escaped = new java.lang.StringBuilder(value.length() + 16).append('\"');
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '\r' || ch == '\\' || ch == '\"') {
                escaped.append('\\');
            }
            escaped.append(ch);
        }
        return escaped.append('\"').toString();
    }
}
