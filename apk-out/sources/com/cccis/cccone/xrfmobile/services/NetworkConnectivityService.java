package com.cccis.cccone.xrfmobile.services;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.cccis.cccone.xrfmobile.core.networking.INetworkConnectivityService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkConnectivityService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/NetworkConnectivityService;", "Lcom/cccis/cccone/xrfmobile/core/networking/INetworkConnectivityService;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isOffline", "", "()Z", "setOffline", "(Z)V", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "connectivityManager", "Landroid/net/ConnectivityManager;", "registerListener", "", "unregisterListener", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkConnectivityService implements INetworkConnectivityService {
    public static final int $stable = 8;
    private final ConnectivityManager connectivityManager;
    private boolean isOffline;
    private ConnectivityManager.NetworkCallback networkCallback;

    public NetworkConnectivityService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isOffline = true;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        registerListener();
    }

    @Override // com.cccis.cccone.xrfmobile.core.networking.INetworkConnectivityService
    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public boolean getIsOffline() {
        return this.isOffline;
    }

    public void setOffline(boolean z) {
        this.isOffline = z;
    }

    private final void registerListener() {
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.cccis.cccone.xrfmobile.services.NetworkConnectivityService.registerListener.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                NetworkConnectivityService.this.setOffline(false);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                NetworkConnectivityService.this.setOffline(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                NetworkConnectivityService.this.setOffline(true);
            }
        };
        this.networkCallback = networkCallback;
        this.connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }

    private final void unregisterListener() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback != null) {
            this.connectivityManager.unregisterNetworkCallback(networkCallback);
        }
    }
}
