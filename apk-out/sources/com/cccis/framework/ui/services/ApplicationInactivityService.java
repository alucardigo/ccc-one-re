package com.cccis.framework.ui.services;

/* JADX INFO: loaded from: classes7.dex */
public interface ApplicationInactivityService {

    public interface Listener {
        void onApplicationInactive();
    }

    boolean didUserTimeout();

    void disable();

    void enable();

    void handleTimeout();

    void onUserInteraction();

    void registerInactivityListener(Listener listener);

    void setInactiveTimeout(long j);

    void unregisterInactivityListener(Listener listener);
}
