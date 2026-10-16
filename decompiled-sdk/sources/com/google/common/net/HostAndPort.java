package com.google.common.net;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HostAndPort implements java.io.Serializable {
    private static final int NO_PORT = -1;
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final java.lang.String host;
    private final int port;

    private HostAndPort(java.lang.String host, int port, boolean hasBracketlessColons) {
        this.host = host;
        this.port = port;
        this.hasBracketlessColons = hasBracketlessColons;
    }

    public java.lang.String getHost() {
        return this.host;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    public int getPort() {
        com.google.common.base.Preconditions.checkState(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int defaultPort) {
        return hasPort() ? this.port : defaultPort;
    }

    public static com.google.common.net.HostAndPort fromParts(java.lang.String host, int port) throws java.lang.NumberFormatException {
        com.google.common.base.Preconditions.checkArgument(isValidPort(port), "Port out of range: %s", port);
        com.google.common.net.HostAndPort parsedHost = fromString(host);
        com.google.common.base.Preconditions.checkArgument(!parsedHost.hasPort(), "Host has a port: %s", host);
        return new com.google.common.net.HostAndPort(parsedHost.host, port, parsedHost.hasBracketlessColons);
    }

    public static com.google.common.net.HostAndPort fromHost(java.lang.String host) throws java.lang.NumberFormatException {
        com.google.common.net.HostAndPort parsedHost = fromString(host);
        com.google.common.base.Preconditions.checkArgument(!parsedHost.hasPort(), "Host has a port: %s", host);
        return parsedHost;
    }

    public static com.google.common.net.HostAndPort fromString(java.lang.String hostPortString) throws java.lang.NumberFormatException {
        java.lang.String host;
        com.google.common.base.Preconditions.checkNotNull(hostPortString);
        java.lang.String portString = null;
        boolean hasBracketlessColons = false;
        if (hostPortString.startsWith("[")) {
            java.lang.String[] hostAndPort = getHostAndPortFromBracketedHost(hostPortString);
            host = hostAndPort[0];
            portString = hostAndPort[1];
        } else {
            int colonPos = hostPortString.indexOf(58);
            if (colonPos >= 0 && hostPortString.indexOf(58, colonPos + 1) == -1) {
                host = hostPortString.substring(0, colonPos);
                portString = hostPortString.substring(colonPos + 1);
            } else {
                hasBracketlessColons = colonPos >= 0;
                host = hostPortString;
            }
        }
        int port = -1;
        if (!com.google.common.base.Strings.isNullOrEmpty(portString)) {
            com.google.common.base.Preconditions.checkArgument(true ^ portString.startsWith("+"), "Unparseable port number: %s", hostPortString);
            try {
                port = java.lang.Integer.parseInt(portString);
                com.google.common.base.Preconditions.checkArgument(isValidPort(port), "Port number out of range: %s", hostPortString);
            } catch (java.lang.NumberFormatException e) {
                java.lang.String strValueOf = java.lang.String.valueOf(hostPortString);
                throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Unparseable port number: ".concat(strValueOf) : new java.lang.String("Unparseable port number: "));
            }
        }
        return new com.google.common.net.HostAndPort(host, port, hasBracketlessColons);
    }

    private static java.lang.String[] getHostAndPortFromBracketedHost(java.lang.String hostPortString) {
        com.google.common.base.Preconditions.checkArgument(hostPortString.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", hostPortString);
        int colonIndex = hostPortString.indexOf(58);
        int closeBracketIndex = hostPortString.lastIndexOf(93);
        com.google.common.base.Preconditions.checkArgument(colonIndex > -1 && closeBracketIndex > colonIndex, "Invalid bracketed host/port: %s", hostPortString);
        java.lang.String host = hostPortString.substring(1, closeBracketIndex);
        if (closeBracketIndex + 1 == hostPortString.length()) {
            return new java.lang.String[]{host, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE};
        }
        com.google.common.base.Preconditions.checkArgument(hostPortString.charAt(closeBracketIndex + 1) == ':', "Only a colon may follow a close bracket: %s", hostPortString);
        for (int i = closeBracketIndex + 2; i < hostPortString.length(); i++) {
            com.google.common.base.Preconditions.checkArgument(java.lang.Character.isDigit(hostPortString.charAt(i)), "Port must be numeric: %s", hostPortString);
        }
        return new java.lang.String[]{host, hostPortString.substring(closeBracketIndex + 2)};
    }

    public com.google.common.net.HostAndPort withDefaultPort(int defaultPort) {
        com.google.common.base.Preconditions.checkArgument(isValidPort(defaultPort));
        if (hasPort()) {
            return this;
        }
        return new com.google.common.net.HostAndPort(this.host, defaultPort, this.hasBracketlessColons);
    }

    public com.google.common.net.HostAndPort requireBracketsForIPv6() {
        com.google.common.base.Preconditions.checkArgument(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.google.common.net.HostAndPort)) {
            return false;
        }
        com.google.common.net.HostAndPort that = (com.google.common.net.HostAndPort) other;
        return com.google.common.base.Objects.equal(this.host, that.host) && this.port == that.port;
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(this.host, java.lang.Integer.valueOf(this.port));
    }

    public java.lang.String toString() {
        java.lang.StringBuilder builder = new java.lang.StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            builder.append('[').append(this.host).append(']');
        } else {
            builder.append(this.host);
        }
        if (hasPort()) {
            builder.append(':').append(this.port);
        }
        return builder.toString();
    }

    private static boolean isValidPort(int port) {
        return port >= 0 && port <= 65535;
    }
}
