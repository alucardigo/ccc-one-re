package com.cccis.cccone.services;

import com.cccis.cccone.app.net.interceptors.ApiResultInterceptor;
import com.cccis.cccone.app.net.interceptors.DynamicEndpointInterceptor;
import com.cccis.cccone.app.net.interceptors.NetworkOfflineInterceptor;
import com.cccis.cccone.app.net.interceptors.SSOApiHeadersInterceptor;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: SSOServiceModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/SSOServiceModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface SSOServiceModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: SSOServiceModule.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/services/SSOServiceModule$Companion;", "", "<init>", "()V", "provideSSOApiHeadersInterceptor", "Lcom/cccis/cccone/app/net/interceptors/SSOApiHeadersInterceptor;", "eventBus", "Lcom/squareup/otto/Bus;", "provideRetrofitForSSO", "Lretrofit2/Retrofit;", "gson", "Lcom/google/gson/Gson;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "okHttpClient", "Lokhttp3/OkHttpClient;", "provideOkHttp3ClientForSSO", "apiHeadersInterceptor", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private static final boolean provideOkHttp3ClientForSSO$lambda$0(String str, SSLSession sSLSession) {
            return true;
        }

        private Companion() {
        }

        @Provides
        @Singleton
        public final SSOApiHeadersInterceptor provideSSOApiHeadersInterceptor(Bus eventBus) {
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            return new SSOApiHeadersInterceptor(eventBus);
        }

        @Provides
        @Singleton
        @Named("RetrofitForSSO")
        public final Retrofit provideRetrofitForSSO(Gson gson, IEnvironmentSettingsService environmentSettingsService, @Named("OkHttp3ClientForSSO") OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(environmentSettingsService.getSelectedEnvironment().getUrl()).client(okHttpClient).addConverterFactory(GsonConverterFactory.create(gson)).build();
            Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
            return retrofitBuild;
        }

        @Provides
        @Singleton
        @Named("OkHttp3ClientForSSO")
        public final OkHttpClient provideOkHttp3ClientForSSO(SSOApiHeadersInterceptor apiHeadersInterceptor, NetworkConnectivityService networkConnectivityService, IEnvironmentSettingsService environmentSettingsService) {
            Intrinsics.checkNotNullParameter(apiHeadersInterceptor, "apiHeadersInterceptor");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            return new OkHttpClient.Builder().addInterceptor(new DynamicEndpointInterceptor(environmentSettingsService)).addInterceptor(new NetworkOfflineInterceptor(networkConnectivityService)).addInterceptor(apiHeadersInterceptor).addInterceptor(new ApiResultInterceptor()).build();
        }
    }
}
