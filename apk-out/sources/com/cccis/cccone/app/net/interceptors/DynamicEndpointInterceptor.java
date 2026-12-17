package com.cccis.cccone.app.net.interceptors;

import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: DynamicEndpointInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/DynamicEndpointInterceptor;", "Lokhttp3/Interceptor;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DynamicEndpointInterceptor implements Interceptor {
    public static final int $stable = 8;
    private IEnvironmentSettingsService environmentSettingsService;

    public DynamicEndpointInterceptor(IEnvironmentSettingsService environmentSettingsService) {
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.environmentSettingsService = environmentSettingsService;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String host = new URL(this.environmentSettingsService.getSelectedEnvironment().getUrl()).getHost();
        if (host != null) {
            request = request.newBuilder().url(request.url().newBuilder().host(host).build()).build();
        }
        return chain.proceed(request);
    }
}
