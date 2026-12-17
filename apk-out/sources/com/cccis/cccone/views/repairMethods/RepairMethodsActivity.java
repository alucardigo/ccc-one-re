package com.cccis.cccone.views.repairMethods;

import android.os.Build;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.environment.RepairMethodsConfig;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.accompanist.systemuicontroller.SystemUiController;
import com.google.accompanist.systemuicontroller.SystemUiControllerKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;

/* JADX INFO: compiled from: RepairMethodsActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "repairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "getRepairMethodsService", "()Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "setRepairMethodsService", "(Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "repairMethodsCache", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "getRepairMethodsCache", "()Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "setRepairMethodsCache", "(Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsActivity extends BaseRFActivity {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public NetworkConnectivityService networkConnectivityService;

    @Inject
    public RepairMethodsCache repairMethodsCache;

    @Inject
    public IRepairMethodsService repairMethodsService;

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final IRepairMethodsService getRepairMethodsService() {
        IRepairMethodsService iRepairMethodsService = this.repairMethodsService;
        if (iRepairMethodsService != null) {
            return iRepairMethodsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repairMethodsService");
        return null;
    }

    public final void setRepairMethodsService(IRepairMethodsService iRepairMethodsService) {
        Intrinsics.checkNotNullParameter(iRepairMethodsService, "<set-?>");
        this.repairMethodsService = iRepairMethodsService;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.networkConnectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkConnectivityService");
        return null;
    }

    public final void setNetworkConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkConnectivityService = networkConnectivityService;
    }

    public final RepairMethodsCache getRepairMethodsCache() {
        RepairMethodsCache repairMethodsCache = this.repairMethodsCache;
        if (repairMethodsCache != null) {
            return repairMethodsCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repairMethodsCache");
        return null;
    }

    public final void setRepairMethodsCache(RepairMethodsCache repairMethodsCache) {
        Intrinsics.checkNotNullParameter(repairMethodsCache, "<set-?>");
        this.repairMethodsCache = repairMethodsCache;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Object parcelableExtra;
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableExtra = getIntent().getParcelableExtra("EXTRA_REPAIR_METHODS_PARCEL", RepairMethodsArgumentsParcel.class);
        } else {
            parcelableExtra = getIntent().getParcelableExtra("EXTRA_REPAIR_METHODS_PARCEL");
        }
        if (parcelableExtra == null || this.repairMethodsService == null) {
            finish();
            return;
        }
        IEnvironmentSettingsService iEnvironmentSettingsService = (IEnvironmentSettingsService) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null);
        IRepairMethodsService repairMethodsService = getRepairMethodsService();
        RepairMethodsCache repairMethodsCache = getRepairMethodsCache();
        RepairMethodsConfig repairMethodsConfig = iEnvironmentSettingsService.getSelectedEnvironment().getRepairMethodsConfig();
        AppViewModel appViewModel = getAppViewModel();
        IAnalyticsService analyticsService = getAnalyticsService();
        NetworkConnectivityService networkConnectivityService = getNetworkConnectivityService();
        Vehicle vehicle = new Vehicle();
        RepairMethodsArgumentsParcel repairMethodsArgumentsParcel = (RepairMethodsArgumentsParcel) parcelableExtra;
        vehicle.cccRefID = repairMethodsArgumentsParcel.getCccRefId();
        vehicle.vin = repairMethodsArgumentsParcel.getVin();
        vehicle.makeCode = repairMethodsArgumentsParcel.getMakeCode();
        vehicle.modelName = repairMethodsArgumentsParcel.getModelName();
        vehicle.engineName = repairMethodsArgumentsParcel.getEngineName();
        vehicle.year = Integer.valueOf(repairMethodsArgumentsParcel.getYear());
        Unit unit = Unit.INSTANCE;
        final RepairMethodsViewModel repairMethodsViewModel = new RepairMethodsViewModel(repairMethodsService, repairMethodsCache, repairMethodsConfig, appViewModel, analyticsService, networkConnectivityService, vehicle, repairMethodsArgumentsParcel.getWorkfileId(), repairMethodsArgumentsParcel.getSearchTerm());
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1050291782, true, new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RepairMethodsActivity.onCreate$lambda$1(repairMethodsViewModel, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$1(RepairMethodsViewModel repairMethodsViewModel, final RepairMethodsActivity repairMethodsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2476L28,70@2687L27,70@2716L62,67@2586L192:RepairMethodsActivity.kt#bj9xpk");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050291782, i, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsActivity.onCreate.<anonymous> (RepairMethodsActivity.kt:64)");
            }
            SystemUiController.m11583setStatusBarColorek8zF_U$default(SystemUiControllerKt.rememberSystemUiController(composer, 0), Color.INSTANCE.m6624getWhite0d7_KjU(), true, null, 4, null);
            ApplicationDialog appDialog = repairMethodsActivity.getAppDialog();
            ComposerKt.sourceInformationMarkerStart(composer, 13095969, "CC(remember):RepairMethodsActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(repairMethodsActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RepairMethodsActivity.onCreate$lambda$1$0$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 13096932, "CC(remember):RepairMethodsActivity.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(repairMethodsActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RepairMethodsActivity.onCreate$lambda$1$1$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RepairMethodsViewKt.RepairMethodsView(repairMethodsViewModel, appDialog, function0, (Function0) objRememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$0(RepairMethodsActivity repairMethodsActivity) {
        repairMethodsActivity.finishAfterTransition();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$1$0(RepairMethodsActivity repairMethodsActivity) {
        repairMethodsActivity.getKeyboardManager().hideKeyboard();
        return Unit.INSTANCE;
    }
}
