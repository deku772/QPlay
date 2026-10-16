package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class ShareObservers {
    private static final java.lang.String TAG = "ShareObservers";
    private final java.util.List<com.share.connect.ShareLinkObserver> mObservers = new java.util.ArrayList();

    ShareObservers() {
    }

    synchronized void add(com.share.connect.ShareLinkObserver observer) {
        if (!this.mObservers.contains(observer)) {
            this.mObservers.add(observer);
        }
    }

    synchronized void remove(com.share.connect.ShareLinkObserver observer) {
        this.mObservers.remove(observer);
    }

    synchronized void clear() {
        this.mObservers.clear();
    }

    synchronized void notifyOpenResult(boolean isSuccess) {
        com.easy.logger.EasyLog.i(TAG, "notifyOpenResult: " + isSuccess);
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onOpenResult(isSuccess);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onOpenResult(" + isSuccess + ") invoke failed.", e);
            }
        }
    }

    synchronized void notifyDeviceMatch(com.share.connect.Device device) {
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onDeviceDiscover(true, device);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onDeviceDiscover(true, " + device.getVin() + "...) invoke failed.", e);
            }
        }
    }

    synchronized void notifyDeviceLost(com.share.connect.Device device) {
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onDeviceDiscover(false, device);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onDeviceDiscover(false, " + device.getVin() + "...) invoke failed.", e);
            }
        }
    }

    synchronized void notifyClientInfo(java.lang.String deviceId, java.lang.String model, java.lang.String manufacturers) {
        com.easy.logger.EasyLog.i(TAG, "notifyClientInfo: " + deviceId + " " + model + " " + manufacturers);
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.receivedClientInfo(deviceId, model, manufacturers);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.receivedClientInfo()", e);
            }
        }
    }

    synchronized void notifyConnected() {
        com.easy.logger.EasyLog.i(TAG, "notifyConnected: ");
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onConnected();
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onConnected() invoke failed.", e);
            }
        }
    }

    synchronized void notifyClientAddress(java.lang.String clientAddress, int selectedWorkMode) {
        com.easy.logger.EasyLog.i(TAG, "notifyClientAddress: " + clientAddress + " " + selectedWorkMode);
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.receivedClientAddress(clientAddress, selectedWorkMode);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.receivedClientAddress(" + clientAddress + ", " + selectedWorkMode + ") invoke failed.", e);
            }
        }
    }

    synchronized void notifyAuthenticationOk() {
        com.easy.logger.EasyLog.i(TAG, "notifyAuthSucceeded");
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onAuthenticationOk();
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onAuthenticationOk() invoke failed.", e);
            }
        }
    }

    synchronized void notifyReconfigureWifi(com.share.connect.WifiOwnerConfig config) {
        com.easy.logger.EasyLog.i(TAG, "onReconfigureWifi");
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onReconfigureWifi(config);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onApCreated() invoke failed.", e);
            }
        }
    }

    synchronized void notifyClientHello(java.lang.String clientId, java.lang.String clientName, java.lang.String connectionType, java.lang.String productName, int protocolVersion) {
        com.easy.logger.EasyLog.i(TAG, "notifyClientHello: " + clientId + " " + clientName + " " + productName + " " + protocolVersion);
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.receivedClientHello(clientId, clientName, connectionType, productName, protocolVersion);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.receiveClientHello(" + clientId + ", " + clientName + ", " + productName + ", " + protocolVersion + ") invoke failed.", e);
            }
        }
    }

    synchronized void notifyProgress(int step) {
        com.easy.logger.EasyLog.i(TAG, "notifyProgress: " + step);
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onProgress(step);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onProgress(" + step + ") invoke failed.", e);
            }
        }
    }

    synchronized void notifyNeedUserIntervention(boolean isTimeout) {
        com.easy.logger.EasyLog.i(TAG, "notifyNeedUserIntervention");
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onUserInterventionNeeded(isTimeout);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onUserInterventionNeeded() invoke failed.", e);
            }
        }
    }

    synchronized void notifyDisconnected(boolean isUserCloseWifi) {
        com.easy.logger.EasyLog.i(TAG, "notifyDisconnected");
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onDisconnected(isUserCloseWifi);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onDisconnected() invoke failed.", e);
            }
        }
    }

    synchronized void notifyConnectFailed(int reason) {
        com.easy.logger.EasyLog.i(TAG, "notifyConnectFailed: " + reason);
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                observer.onConnectFailed(reason);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.onConnectFailed(" + reason + ") invoke failed.", e);
            }
        }
    }

    synchronized int notifySelectWorkMode(int supportedWorkModes) {
        int workMode;
        com.easy.logger.EasyLog.i(TAG, "notifySelectWorkMode: " + supportedWorkModes);
        workMode = 0;
        for (com.share.connect.ShareLinkObserver observer : this.mObservers) {
            try {
                workMode |= observer.onSelectWorkMode(supportedWorkModes);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Observer.notifySelectWorkMode(" + supportedWorkModes + ") invoke failed.", e);
            }
        }
        return workMode;
    }
}
