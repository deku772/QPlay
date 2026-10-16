package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KmsClients {
    private static java.util.List<com.google.crypto.tink.KmsClient> autoClients;
    private static final java.util.concurrent.CopyOnWriteArrayList<com.google.crypto.tink.KmsClient> clients = new java.util.concurrent.CopyOnWriteArrayList<>();

    public static void add(com.google.crypto.tink.KmsClient client) {
        clients.add(client);
    }

    public static com.google.crypto.tink.KmsClient get(java.lang.String keyUri) throws java.security.GeneralSecurityException {
        java.util.Iterator<com.google.crypto.tink.KmsClient> it = clients.iterator();
        while (it.hasNext()) {
            com.google.crypto.tink.KmsClient client = it.next();
            if (client.doesSupport(keyUri)) {
                return client;
            }
        }
        throw new java.security.GeneralSecurityException("No KMS client does support: " + keyUri);
    }

    public static synchronized com.google.crypto.tink.KmsClient getAutoLoaded(java.lang.String keyUri) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KmsClient client;
        if (autoClients == null) {
            autoClients = loadAutoKmsClients();
        }
        java.util.Iterator<com.google.crypto.tink.KmsClient> it = autoClients.iterator();
        while (it.hasNext()) {
            client = it.next();
            if (client.doesSupport(keyUri)) {
            }
        }
        throw new java.security.GeneralSecurityException("No KMS client does support: " + keyUri);
        return client;
    }

    private static java.util.List<com.google.crypto.tink.KmsClient> loadAutoKmsClients() {
        java.util.List<com.google.crypto.tink.KmsClient> clients2 = new java.util.ArrayList<>();
        java.util.ServiceLoader<com.google.crypto.tink.KmsClient> clientLoader = java.util.ServiceLoader.load(com.google.crypto.tink.KmsClient.class);
        java.util.Iterator<com.google.crypto.tink.KmsClient> i = clientLoader.iterator();
        while (i.hasNext()) {
            clients2.add(i.next());
        }
        return java.util.Collections.unmodifiableList(clients2);
    }
}
