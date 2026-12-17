package com.cccis.cccone.app.net;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.services.accounts.CoreLaborAccountsAPI;
import com.cccis.cccone.services.payroll.CorePayrollManagementAPI;
import com.cccis.cccone.services.repairerSettings.CoreRepairerSettingsAPI;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: OneCoreApiProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "rfSharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;Lcom/google/gson/Gson;)V", "baseUrl", "", "findBaseUrl", "retrofit", "Lretrofit2/Retrofit;", "createRetrofit", "provideCorePayrollApi", "Lcom/cccis/cccone/services/payroll/CorePayrollManagementAPI;", "provideCoreRepairerSettingApi", "Lcom/cccis/cccone/services/repairerSettings/CoreRepairerSettingsAPI;", "provideCoreLaborAccountsApi", "Lcom/cccis/cccone/services/accounts/CoreLaborAccountsAPI;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OneCoreApiProvider extends HRPayrollManagementApiProvider {
    public static final int $stable = 8;
    private String baseUrl;
    private Retrofit retrofit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OneCoreApiProvider(AppViewModel appViewModel, Bus eventBus, IEnvironmentSettingsService environmentSettingsService, NetworkConnectivityService networkConnectivityService, UserSettingsService settingsService, IRFSharedPreferences rfSharedPreferences, Gson gson) {
        super(appViewModel, eventBus, environmentSettingsService, networkConnectivityService, settingsService, rfSharedPreferences, gson);
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(settingsService, "settingsService");
        Intrinsics.checkNotNullParameter(rfSharedPreferences, "rfSharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
    }

    @Override // com.cccis.cccone.app.net.HRPayrollManagementApiProvider
    public String findBaseUrl() {
        String str = this.baseUrl;
        return str != null ? str : getEnvironmentSettingsService().getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
    }

    @Override // com.cccis.cccone.app.net.HRPayrollManagementApiProvider
    public Retrofit createRetrofit() {
        Retrofit retrofit = this.retrofit;
        if (retrofit != null) {
            return retrofit;
        }
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(findBaseUrl()).client(getOkhttp3Client()).addConverterFactory(GsonConverterFactory.create(getGson())).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final CorePayrollManagementAPI provideCorePayrollApi() {
        Object objCreate = createRetrofit().create(CorePayrollManagementAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CorePayrollManagementAPI) objCreate;
    }

    public final CoreRepairerSettingsAPI provideCoreRepairerSettingApi() {
        Object objCreate = createRetrofit().create(CoreRepairerSettingsAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CoreRepairerSettingsAPI) objCreate;
    }

    public final CoreLaborAccountsAPI provideCoreLaborAccountsApi() {
        Object objCreate = createRetrofit().create(CoreLaborAccountsAPI.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CoreLaborAccountsAPI) objCreate;
    }
}
