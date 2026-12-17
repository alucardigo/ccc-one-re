package com.cccis.cccone.app.net;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.app.net.interceptors.EstimatingApiHeadersInterceptor;
import com.cccis.cccone.app.net.interceptors.NetworkOfflineInterceptor;
import com.cccis.cccone.app.net.interceptors.TimeoutHeaderInterceptor;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.services.estimating.BuildSheetApi;
import com.cccis.cccone.services.estimating.EstimatingApi;
import com.cccis.cccone.services.jumpstart.JumpStartApi;
import com.cccis.cccone.services.vehicle.VehicleApi;
import com.cccis.cccone.services.vehicleOption.VehicleOptionsApi;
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

/* JADX INFO: compiled from: EstimatingApiProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "rfSharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;Lcom/google/gson/Gson;)V", "getSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "baseUrl", "", "okhttp3Client", "Lokhttp3/OkHttpClient;", "retrofit", "Lretrofit2/Retrofit;", "kotlin.jvm.PlatformType", "buildOkhttp3Client", "apiHeadersInterceptor", "Lcom/cccis/cccone/app/net/interceptors/EstimatingApiHeadersInterceptor;", "provideEstimatingApi", "Lcom/cccis/cccone/services/estimating/EstimatingApi;", "provideVehicleOptionApi", "Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsApi;", "provideVehicleApi", "Lcom/cccis/cccone/services/vehicle/VehicleApi;", "provideJumpStartApi", "Lcom/cccis/cccone/services/jumpstart/JumpStartApi;", "provideBuildSheetApi", "Lcom/cccis/cccone/services/estimating/BuildSheetApi;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimatingApiProvider {
    public static final int $stable = 8;
    private String baseUrl;
    private final OkHttpClient okhttp3Client;
    private final Retrofit retrofit;
    private final IRFSharedPreferences rfSharedPreferences;
    private final UserSettingsService settingsService;

    private static final boolean buildOkhttp3Client$lambda$0(String str, SSLSession sSLSession) {
        return true;
    }

    @Inject
    public EstimatingApiProvider(AppViewModel appViewModel, Bus eventBus, IEnvironmentSettingsService environmentSettingsService, NetworkConnectivityService networkConnectivityService, UserSettingsService settingsService, IRFSharedPreferences rfSharedPreferences, Gson gson) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(settingsService, "settingsService");
        Intrinsics.checkNotNullParameter(rfSharedPreferences, "rfSharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.settingsService = settingsService;
        this.rfSharedPreferences = rfSharedPreferences;
        this.baseUrl = environmentSettingsService.getSelectedEnvironment().getEaasConfig().getBaseUrl();
        String username = appViewModel.getUsername();
        Intrinsics.checkNotNullExpressionValue(username, "getUsername(...)");
        String sessionKey = appViewModel.getSessionKey();
        Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
        OkHttpClient okHttpClientBuildOkhttp3Client = buildOkhttp3Client(new EstimatingApiHeadersInterceptor(eventBus, username, sessionKey, String.valueOf(appViewModel.isUserTechnician())), networkConnectivityService);
        this.okhttp3Client = okHttpClientBuildOkhttp3Client;
        this.retrofit = new Retrofit.Builder().baseUrl(this.baseUrl).client(okHttpClientBuildOkhttp3Client).addConverterFactory(GsonConverterFactory.create(gson)).build();
    }

    public final UserSettingsService getSettingsService() {
        return this.settingsService;
    }

    static /* synthetic */ OkHttpClient buildOkhttp3Client$default(EstimatingApiProvider estimatingApiProvider, EstimatingApiHeadersInterceptor estimatingApiHeadersInterceptor, NetworkConnectivityService networkConnectivityService, int i, Object obj) {
        if ((i & 2) != 0) {
            networkConnectivityService = null;
        }
        return estimatingApiProvider.buildOkhttp3Client(estimatingApiHeadersInterceptor, networkConnectivityService);
    }

    private final OkHttpClient buildOkhttp3Client(EstimatingApiHeadersInterceptor apiHeadersInterceptor, NetworkConnectivityService networkConnectivityService) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Duration durationOfSeconds = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
        OkHttpClient.Builder builderConnectTimeout = builder.connectTimeout(durationOfSeconds);
        Duration durationOfSeconds2 = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds2, "ofSeconds(...)");
        OkHttpClient.Builder timeout = builderConnectTimeout.readTimeout(durationOfSeconds2);
        Duration durationOfSeconds3 = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds3, "ofSeconds(...)");
        OkHttpClient.Builder builderAddInterceptor = timeout.writeTimeout(durationOfSeconds3).addInterceptor(apiHeadersInterceptor).addInterceptor(new TimeoutHeaderInterceptor());
        if (networkConnectivityService != null) {
            builderAddInterceptor.addInterceptor(new NetworkOfflineInterceptor(networkConnectivityService));
        }
        return builderAddInterceptor.build();
    }

    public final EstimatingApi provideEstimatingApi() {
        Object objCreate = this.retrofit.create(EstimatingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (EstimatingApi) objCreate;
    }

    public final VehicleOptionsApi provideVehicleOptionApi() {
        Object objCreate = this.retrofit.create(VehicleOptionsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (VehicleOptionsApi) objCreate;
    }

    public final VehicleApi provideVehicleApi() {
        Object objCreate = this.retrofit.create(VehicleApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (VehicleApi) objCreate;
    }

    public final JumpStartApi provideJumpStartApi() {
        Object objCreate = this.retrofit.create(JumpStartApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (JumpStartApi) objCreate;
    }

    public final BuildSheetApi provideBuildSheetApi() {
        Object objCreate = this.retrofit.create(BuildSheetApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (BuildSheetApi) objCreate;
    }
}
