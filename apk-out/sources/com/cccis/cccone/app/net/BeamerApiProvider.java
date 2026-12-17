package com.cccis.cccone.app.net;

import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.app.net.interceptors.BeamerApiHeadersInterceptor;
import com.cccis.cccone.app.net.interceptors.NetworkOfflineInterceptor;
import com.cccis.cccone.app.net.interceptors.TimeoutHeaderInterceptor;
import com.cccis.cccone.services.beamer.BeamerAPI;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import j$.time.Duration;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: BeamerApiProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/app/net/BeamerApiProvider;", "", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/google/gson/Gson;)V", "okhttp3Client", "Lokhttp3/OkHttpClient;", "retrofit", "Lretrofit2/Retrofit;", "kotlin.jvm.PlatformType", "buildOkhttp3Client", "beamerApiHeadersInterceptor", "Lcom/cccis/cccone/app/net/interceptors/BeamerApiHeadersInterceptor;", "provideBeamerApi", "Lcom/cccis/cccone/services/beamer/BeamerAPI;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BeamerApiProvider {
    public static final int $stable = 8;
    private final OkHttpClient okhttp3Client;
    private final Retrofit retrofit;

    @Inject
    public BeamerApiProvider(NetworkConnectivityService networkConnectivityService, Gson gson) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        OkHttpClient okHttpClientBuildOkhttp3Client = buildOkhttp3Client(new BeamerApiHeadersInterceptor(), networkConnectivityService);
        this.okhttp3Client = okHttpClientBuildOkhttp3Client;
        this.retrofit = new Retrofit.Builder().baseUrl("https://api.getbeamer.com").client(okHttpClientBuildOkhttp3Client).addConverterFactory(GsonConverterFactory.create(gson)).build();
    }

    static /* synthetic */ OkHttpClient buildOkhttp3Client$default(BeamerApiProvider beamerApiProvider, BeamerApiHeadersInterceptor beamerApiHeadersInterceptor, NetworkConnectivityService networkConnectivityService, int i, Object obj) {
        if ((i & 2) != 0) {
            networkConnectivityService = null;
        }
        return beamerApiProvider.buildOkhttp3Client(beamerApiHeadersInterceptor, networkConnectivityService);
    }

    private final OkHttpClient buildOkhttp3Client(BeamerApiHeadersInterceptor beamerApiHeadersInterceptor, NetworkConnectivityService networkConnectivityService) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Duration durationOfSeconds = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
        OkHttpClient.Builder builderConnectTimeout = builder.connectTimeout(durationOfSeconds);
        Duration durationOfSeconds2 = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds2, "ofSeconds(...)");
        OkHttpClient.Builder timeout = builderConnectTimeout.readTimeout(durationOfSeconds2);
        Duration durationOfSeconds3 = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds3, "ofSeconds(...)");
        OkHttpClient.Builder builderWriteTimeout = timeout.writeTimeout(durationOfSeconds3);
        builderWriteTimeout.addInterceptor(beamerApiHeadersInterceptor).addInterceptor(new TimeoutHeaderInterceptor());
        if (networkConnectivityService != null) {
            builderWriteTimeout.addInterceptor(new NetworkOfflineInterceptor(networkConnectivityService));
        }
        return builderWriteTimeout.build();
    }

    public final BeamerAPI provideBeamerApi() {
        Object objCreate = this.retrofit.create(BeamerAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (BeamerAPI) objCreate;
    }
}
