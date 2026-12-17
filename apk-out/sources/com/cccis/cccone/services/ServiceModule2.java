package com.cccis.cccone.services;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.app.net.interceptors.ApiHeadersInterceptor;
import com.cccis.cccone.app.net.interceptors.ApiResultInterceptor;
import com.cccis.cccone.app.net.interceptors.DynamicEndpointInterceptor;
import com.cccis.cccone.app.net.interceptors.NetworkOfflineInterceptor;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: ServiceModule2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/ServiceModule2;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface ServiceModule2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ServiceModule2.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/services/ServiceModule2$Companion;", "", "<init>", "()V", "provideApiHeadersInterceptor", "Lcom/cccis/cccone/app/net/interceptors/ApiHeadersInterceptor;", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "eventBus", "Lcom/squareup/otto/Bus;", "provideRetrofit", "Lretrofit2/Retrofit;", "gson", "Lcom/google/gson/Gson;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "okHttpClient", "Lokhttp3/OkHttpClient;", "provideOkHttp3Client", "apiHeadersInterceptor", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private static final boolean provideOkHttp3Client$lambda$0(String str, SSLSession sSLSession) {
            return true;
        }

        private Companion() {
        }

        @Provides
        @Singleton
        public final ApiHeadersInterceptor provideApiHeadersInterceptor(IAppViewModelProvider appViewModelProvider, Bus eventBus) {
            Intrinsics.checkNotNullParameter(appViewModelProvider, "appViewModelProvider");
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            AppViewModel appViewModel = appViewModelProvider.getAppViewModel();
            if (appViewModel == null) {
                return new ApiHeadersInterceptor(eventBus, 0L, "");
            }
            long userId = appViewModel.getUserId();
            String sessionKey = appViewModel.getSessionKey();
            Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
            return new ApiHeadersInterceptor(eventBus, userId, sessionKey);
        }

        @Provides
        @Singleton
        public final Retrofit provideRetrofit(Gson gson, IEnvironmentSettingsService environmentSettingsService, OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(environmentSettingsService.getSelectedEnvironment().getUrl()).client(okHttpClient).addConverterFactory(GsonConverterFactory.create(gson)).build();
            Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
            return retrofitBuild;
        }

        @Provides
        @Singleton
        public final OkHttpClient provideOkHttp3Client(ApiHeadersInterceptor apiHeadersInterceptor, IEnvironmentSettingsService environmentSettingsService, NetworkConnectivityService networkConnectivityService) {
            Intrinsics.checkNotNullParameter(apiHeadersInterceptor, "apiHeadersInterceptor");
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            return new OkHttpClient.Builder().addInterceptor(new DynamicEndpointInterceptor(environmentSettingsService)).addInterceptor(new NetworkOfflineInterceptor(networkConnectivityService)).addInterceptor(apiHeadersInterceptor).addInterceptor(new ApiResultInterceptor()).build();
        }
    }
}
