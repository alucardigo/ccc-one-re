package com.cccis.cccone.app.net;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.app.net.interceptors.EstimatingApiHeadersInterceptor;
import com.cccis.cccone.app.net.interceptors.NetworkOfflineInterceptor;
import com.cccis.cccone.app.net.interceptors.TimeoutHeaderInterceptor;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.services.payroll.HRPayrollManagementAPI;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import j$.time.Duration;
import javax.inject.Inject;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: HRPayrollManagementApiProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020 H\u0016J\u001c\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0006\u0010%\u001a\u00020&R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "rfSharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;Lcom/google/gson/Gson;)V", "getEnvironmentSettingsService", "()Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "getSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getGson", "()Lcom/google/gson/Gson;", "okhttp3Client", "Lokhttp3/OkHttpClient;", "getOkhttp3Client", "()Lokhttp3/OkHttpClient;", "baseUrl", "", "findBaseUrl", "retrofit", "Lretrofit2/Retrofit;", "createRetrofit", "buildOkhttp3Client", "estimatingApiHeadersInterceptor", "Lcom/cccis/cccone/app/net/interceptors/EstimatingApiHeadersInterceptor;", "provideHRPayrollApi", "Lcom/cccis/cccone/services/payroll/HRPayrollManagementAPI;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class HRPayrollManagementApiProvider {
    public static final int $stable = 8;
    private String baseUrl;
    private final IEnvironmentSettingsService environmentSettingsService;
    private final Gson gson;
    private final OkHttpClient okhttp3Client;
    private Retrofit retrofit;
    private final IRFSharedPreferences rfSharedPreferences;
    private final UserSettingsService settingsService;

    private static final boolean buildOkhttp3Client$lambda$0(String str, SSLSession sSLSession) {
        return true;
    }

    @Inject
    public HRPayrollManagementApiProvider(AppViewModel appViewModel, Bus eventBus, IEnvironmentSettingsService environmentSettingsService, NetworkConnectivityService networkConnectivityService, UserSettingsService settingsService, IRFSharedPreferences rfSharedPreferences, Gson gson) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(settingsService, "settingsService");
        Intrinsics.checkNotNullParameter(rfSharedPreferences, "rfSharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.environmentSettingsService = environmentSettingsService;
        this.settingsService = settingsService;
        this.rfSharedPreferences = rfSharedPreferences;
        this.gson = gson;
        String username = appViewModel.getUsername();
        Intrinsics.checkNotNullExpressionValue(username, "getUsername(...)");
        String sessionKey = appViewModel.getSessionKey();
        Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
        this.okhttp3Client = buildOkhttp3Client(new EstimatingApiHeadersInterceptor(eventBus, username, sessionKey, String.valueOf(appViewModel.isUserTechnician())), networkConnectivityService);
    }

    public final IEnvironmentSettingsService getEnvironmentSettingsService() {
        return this.environmentSettingsService;
    }

    public final UserSettingsService getSettingsService() {
        return this.settingsService;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final OkHttpClient getOkhttp3Client() {
        return this.okhttp3Client;
    }

    public String findBaseUrl() {
        String str = this.baseUrl;
        return str != null ? str : this.environmentSettingsService.getSelectedEnvironment().getCloudServicesConfig().getBaseUrl();
    }

    public Retrofit createRetrofit() {
        Retrofit retrofit = this.retrofit;
        if (retrofit != null) {
            return retrofit;
        }
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(findBaseUrl()).client(this.okhttp3Client).addConverterFactory(GsonConverterFactory.create(this.gson)).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    static /* synthetic */ OkHttpClient buildOkhttp3Client$default(HRPayrollManagementApiProvider hRPayrollManagementApiProvider, EstimatingApiHeadersInterceptor estimatingApiHeadersInterceptor, NetworkConnectivityService networkConnectivityService, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildOkhttp3Client");
        }
        if ((i & 2) != 0) {
            networkConnectivityService = null;
        }
        return hRPayrollManagementApiProvider.buildOkhttp3Client(estimatingApiHeadersInterceptor, networkConnectivityService);
    }

    private final OkHttpClient buildOkhttp3Client(EstimatingApiHeadersInterceptor estimatingApiHeadersInterceptor, NetworkConnectivityService networkConnectivityService) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Duration durationOfSeconds = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
        OkHttpClient.Builder builderConnectTimeout = builder.connectTimeout(durationOfSeconds);
        Duration durationOfSeconds2 = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds2, "ofSeconds(...)");
        OkHttpClient.Builder timeout = builderConnectTimeout.readTimeout(durationOfSeconds2);
        Duration durationOfSeconds3 = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds3, "ofSeconds(...)");
        OkHttpClient.Builder builderAddInterceptor = timeout.writeTimeout(durationOfSeconds3).addInterceptor(estimatingApiHeadersInterceptor).addInterceptor(new TimeoutHeaderInterceptor());
        if (networkConnectivityService != null) {
            builderAddInterceptor.addInterceptor(new NetworkOfflineInterceptor(networkConnectivityService));
        }
        return builderAddInterceptor.build();
    }

    public final HRPayrollManagementAPI provideHRPayrollApi() {
        Object objCreate = createRetrofit().create(HRPayrollManagementAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (HRPayrollManagementAPI) objCreate;
    }
}
