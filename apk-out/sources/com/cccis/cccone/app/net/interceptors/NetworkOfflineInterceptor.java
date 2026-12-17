package com.cccis.cccone.app.net.interceptors;

import com.cccis.framework.core.android.net.CCCNetworkException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: NetworkOfflineInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/NetworkOfflineInterceptor;", "Lokhttp3/Interceptor;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "<init>", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkOfflineInterceptor implements Interceptor {
    public static final int $stable = 8;
    private final NetworkConnectivityService networkConnectivityService;

    public NetworkOfflineInterceptor(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        this.networkConnectivityService = networkConnectivityService;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws CCCNetworkException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!this.networkConnectivityService.isDeviceOnline()) {
            throw CCCNetworkException.INSTANCE.createDeviceOfflineException();
        }
        return chain.proceed(chain.request());
    }
}
