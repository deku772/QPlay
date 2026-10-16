package com.google.common.net;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HostSpecifier {
    private final java.lang.String canonicalForm;

    private HostSpecifier(java.lang.String canonicalForm) {
        this.canonicalForm = canonicalForm;
    }

    public static com.google.common.net.HostSpecifier fromValid(java.lang.String specifier) throws java.lang.NumberFormatException {
        com.google.common.net.HostAndPort parsedHost = com.google.common.net.HostAndPort.fromString(specifier);
        com.google.common.base.Preconditions.checkArgument(!parsedHost.hasPort());
        java.lang.String host = parsedHost.getHost();
        java.net.InetAddress addr = null;
        try {
            addr = com.google.common.net.InetAddresses.forString(host);
        } catch (java.lang.IllegalArgumentException e) {
        }
        if (addr != null) {
            return new com.google.common.net.HostSpecifier(com.google.common.net.InetAddresses.toUriString(addr));
        }
        com.google.common.net.InternetDomainName domain = com.google.common.net.InternetDomainName.from(host);
        if (domain.hasPublicSuffix()) {
            return new com.google.common.net.HostSpecifier(domain.toString());
        }
        java.lang.String strValueOf = java.lang.String.valueOf(host);
        throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Domain name does not have a recognized public suffix: ".concat(strValueOf) : new java.lang.String("Domain name does not have a recognized public suffix: "));
    }

    public static com.google.common.net.HostSpecifier from(java.lang.String specifier) throws java.text.ParseException {
        try {
            return fromValid(specifier);
        } catch (java.lang.IllegalArgumentException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(specifier);
            java.text.ParseException parseException = new java.text.ParseException(strValueOf.length() != 0 ? "Invalid host specifier: ".concat(strValueOf) : new java.lang.String("Invalid host specifier: "), 0);
            parseException.initCause(e);
            throw parseException;
        }
    }

    public static boolean isValid(java.lang.String specifier) {
        try {
            fromValid(specifier);
            return true;
        } catch (java.lang.IllegalArgumentException e) {
            return false;
        }
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof com.google.common.net.HostSpecifier) {
            com.google.common.net.HostSpecifier that = (com.google.common.net.HostSpecifier) other;
            return this.canonicalForm.equals(that.canonicalForm);
        }
        return false;
    }

    public int hashCode() {
        return this.canonicalForm.hashCode();
    }

    public java.lang.String toString() {
        return this.canonicalForm;
    }
}
