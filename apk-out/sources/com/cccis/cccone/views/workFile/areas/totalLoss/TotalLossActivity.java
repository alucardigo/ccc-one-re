package com.cccis.cccone.views.workFile.areas.totalLoss;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.clientFeature.ClientFeatureService;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.AcquireWorkfileViewModelEvent;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidationMessage;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidator;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidatorKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivityKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.POIDialogResult;
import com.cccis.cccone.views.workFile.areas.totalLoss.navigation.TotalLossNavPathKt;
import com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt;
import com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: TotalLossActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\u0014\u0010H\u001a\u0004\u0018\u00010G2\b\u0010I\u001a\u0004\u0018\u00010GH\u0016J\u0012\u0010J\u001a\u00020C2\b\u0010K\u001a\u0004\u0018\u00010LH\u0014JD\u0010M\u001a\u00020C2\b\b\u0002\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020O2\b\b\u0002\u0010Q\u001a\u00020O2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010S2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010SH\u0082@¢\u0006\u0002\u0010UJ\u000e\u0010V\u001a\u00020OH\u0082@¢\u0006\u0002\u0010WJ\"\u0010X\u001a\u00020C2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020Z2\b\u0010\\\u001a\u0004\u0018\u00010]H\u0014J\b\u0010^\u001a\u00020CH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u001a\u00106\u001a\u000207X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010<\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b>\u0010?¨\u0006_"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "<init>", "()V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "sharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;)V", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "getClaimOfficeImpactPoints", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "setClaimOfficeImpactPoints", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "poiDialog", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpStartPOIDialog;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "eaaSSessionAlertViewController", "Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "getEaaSSessionAlertViewController", "()Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "setEaaSSessionAlertViewController", "(Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;)V", "validator", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidator;", "getValidator", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidator;", "validator$delegate", "Lkotlin/Lazy;", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "dismissTotalLoss", "dismissOnly", "", "isEstimateReady", "isUnsupported", "errorTitle", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "(ZZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateForJumpstart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalLossActivity extends WorkfileActivityBase {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public ClaimOfficeImpactPointRepository claimOfficeImpactPoints;

    @Inject
    public ClientFeatureService clientFeatureService;
    public EaaSSessionAlertViewController eaaSSessionAlertViewController;

    @Inject
    public Bus eventBus;

    @Inject
    public NetworkConnectivityService networkConnectivityService;
    private JumpStartPOIDialog poiDialog;

    @Inject
    public IRFSharedPreferences sharedPreferences;

    @Inject
    public UserSettingsService userSettingsService;

    /* JADX INFO: renamed from: validator$delegate, reason: from kotlin metadata */
    private final Lazy validator = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossActivity.validator_delegate$lambda$0(this.f$0);
        }
    });
    private TotalLossViewModel viewModel;
    private IWorkfileBusinessLogic workfileBusinessLogic;
    private WorkfileViewModel workfileViewModel;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$validateForJumpstart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TotalLossActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity", f = "TotalLossActivity.kt", i = {0}, l = {192}, m = "validateForJumpstart", n = {"validationError"}, nl = {193}, s = {"L$0"}, v = 2)
    static final class C11881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11881(Continuation<? super C11881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TotalLossActivity.this.validateForJumpstart(this);
        }
    }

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

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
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

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    public final IRFSharedPreferences getSharedPreferences() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPreferences;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final void setSharedPreferences(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPreferences = iRFSharedPreferences;
    }

    public final ClientFeatureService getClientFeatureService() {
        ClientFeatureService clientFeatureService = this.clientFeatureService;
        if (clientFeatureService != null) {
            return clientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(ClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(clientFeatureService, "<set-?>");
        this.clientFeatureService = clientFeatureService;
    }

    public final ClaimOfficeImpactPointRepository getClaimOfficeImpactPoints() {
        ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository = this.claimOfficeImpactPoints;
        if (claimOfficeImpactPointRepository != null) {
            return claimOfficeImpactPointRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("claimOfficeImpactPoints");
        return null;
    }

    public final void setClaimOfficeImpactPoints(ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository) {
        Intrinsics.checkNotNullParameter(claimOfficeImpactPointRepository, "<set-?>");
        this.claimOfficeImpactPoints = claimOfficeImpactPointRepository;
    }

    public final EaaSSessionAlertViewController getEaaSSessionAlertViewController() {
        EaaSSessionAlertViewController eaaSSessionAlertViewController = this.eaaSSessionAlertViewController;
        if (eaaSSessionAlertViewController != null) {
            return eaaSSessionAlertViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eaaSSessionAlertViewController");
        return null;
    }

    public final void setEaaSSessionAlertViewController(EaaSSessionAlertViewController eaaSSessionAlertViewController) {
        Intrinsics.checkNotNullParameter(eaaSSessionAlertViewController, "<set-?>");
        this.eaaSSessionAlertViewController = eaaSSessionAlertViewController;
    }

    private final JumpStartValidator getValidator() {
        return (JumpStartValidator) this.validator.getValue();
    }

    static final JumpStartValidator validator_delegate$lambda$0(TotalLossActivity totalLossActivity) {
        IWorkfileBusinessLogic iWorkfileBusinessLogic = totalLossActivity.workfileBusinessLogic;
        if (iWorkfileBusinessLogic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
            iWorkfileBusinessLogic = null;
        }
        return new JumpStartValidator(iWorkfileBusinessLogic, totalLossActivity.getAnalyticsService(), totalLossActivity.getClaimOfficeImpactPoints());
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof TotalLossComponent) {
            TotalLossComponent totalLossComponent = (TotalLossComponent) component;
            TotalLossComponent.INSTANCE.inject(instance, totalLossComponent);
            this.workfileViewModel = totalLossComponent.getWorkfileViewModel();
            this.workfileBusinessLogic = totalLossComponent.getWorkfileBusinessLogic();
            setEaaSSessionAlertViewController(totalLossComponent.getEaaSSessionAlertViewController());
            Activity activity = getActivity();
            WorkfileViewModel workfileViewModel = this.workfileViewModel;
            if (workfileViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
                workfileViewModel = null;
            }
            this.poiDialog = new JumpStartPOIDialog(activity, workfileViewModel, getNetworkConnectivityService(), getAnalyticsService(), getAppDialog());
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if ((parentComponent instanceof AuthenticatedActivityComponent) && getWorkfile() != null) {
            WorkFile workfile = getWorkfile();
            Intrinsics.checkNotNull(workfile);
            TotalLossComponent totalLossComponentCreate = ((AuthenticatedActivityComponent) parentComponent).getTotalLossComponentFactory().create(this, workfile);
            AcquireWorkfileViewModelEvent acquireWorkfileViewModelEvent = new AcquireWorkfileViewModelEvent();
            getEventBus().post(acquireWorkfileViewModelEvent);
            WorkfileViewModel currentState = acquireWorkfileViewModelEvent.getCurrentState();
            if (currentState != null) {
                totalLossComponentCreate.getWorkfileController().setViewModel(currentState);
            }
            this.viewModel = new TotalLossViewModel(totalLossComponentCreate.getWorkfileController().getViewModel());
            return totalLossComponentCreate;
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        TotalLossViewModel totalLossViewModel = null;
        try {
            Bundle extras = getIntent().getExtras();
            boolean z = extras != null ? extras.getBoolean(TotalLossActivityKt.EXTRA_JUMPSTART_AVAILABLE) : false;
            TotalLossViewModel totalLossViewModel2 = this.viewModel;
            if (totalLossViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                totalLossViewModel2 = null;
            }
            totalLossViewModel2.setJumpstartAvailable(z);
            TotalLossViewModel totalLossViewModel3 = this.viewModel;
            if (totalLossViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                totalLossViewModel3 = null;
            }
            if (totalLossViewModel3.getResultViewModel() != null) {
                ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(672467591, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TotalLossActivity.onCreate$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }), 1, null);
                EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, null, 12, null);
                return;
            }
            Tracer tracerX = TracerKt.getTracerX();
            TotalLossViewModel totalLossViewModel4 = this.viewModel;
            if (totalLossViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                totalLossViewModel4 = null;
            }
            tracerX.traceWarning("Workfile# " + totalLossViewModel4.getWorkfileId() + " - TotalLossResultViewModel is null.");
            finish();
        } catch (IllegalArgumentException e) {
            Tracer tracerX2 = TracerKt.getTracerX();
            TotalLossViewModel totalLossViewModel5 = this.viewModel;
            if (totalLossViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                totalLossViewModel = totalLossViewModel5;
            }
            tracerX2.traceError("TotalLossActivity#onCreate - Failed to load PTL result from workfile# " + totalLossViewModel.getWorkfileId(), e);
            finish();
        }
    }

    static final Unit onCreate$lambda$0(final TotalLossActivity totalLossActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@6207L1615,120@6195L1627:TotalLossActivity.kt#h48v7p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(672467591, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity.onCreate.<anonymous> (TotalLossActivity.kt:120)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1080065325, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossActivity.onCreate$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(final TotalLossActivity totalLossActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C121@6245L23,124@6382L220,124@6354L248,132@6640L1168,132@6620L1188:TotalLossActivity.kt#h48v7p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1080065325, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity.onCreate.<anonymous>.<anonymous> (TotalLossActivity.kt:121)");
            }
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, -1439302487, "CC(remember):TotalLossActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TotalLossActivity.onCreate$lambda$0$0$0$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-137233273, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossActivity.onCreate$lambda$0$0$1(navHostControllerRememberNavController, totalLossActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult onCreate$lambda$0$0$0$0(NavHostController navHostController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$onCreate$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1(NavHostController navHostController, final TotalLossActivity totalLossActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@6716L1074,133@6662L1128:TotalLossActivity.kt#h48v7p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-137233273, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TotalLossActivity.kt:133)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1262814329, "CC(remember):TotalLossActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(totalLossActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TotalLossActivity.onCreate$lambda$0$0$1$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, TotalLossNavPathKt.ViewResult, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0(final TotalLossActivity totalLossActivity, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, TotalLossNavPathKt.ViewResult, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(627393540, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TotalLossActivity.onCreate$lambda$0$0$1$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0(final TotalLossActivity totalLossActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)136@6814L24,145@7301L321,140@7059L189,138@6868L874:TotalLossActivity.kt#h48v7p");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(627393540, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TotalLossActivity.kt:136)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        TotalLossViewModel totalLossViewModel = totalLossActivity.viewModel;
        WorkfileViewModel workfileViewModel = null;
        if (totalLossViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            totalLossViewModel = null;
        }
        TotalLossResultViewModel resultViewModel = totalLossViewModel.getResultViewModel();
        if (resultViewModel == null) {
            throw new IllegalArgumentException("TotalLossResult-VM null at ViewResult".toString());
        }
        WorkfileViewModel workfileViewModel2 = totalLossActivity.workfileViewModel;
        if (workfileViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        } else {
            workfileViewModel = workfileViewModel2;
        }
        boolean z = workfileViewModel.getWorkfile().linesExist;
        ComposerKt.sourceInformationMarkerStart(composer, 1629787941, "CC(remember):TotalLossActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(totalLossActivity);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TotalLossActivity.onCreate$lambda$0$0$1$0$0$0$1$0(coroutineScope, totalLossActivity);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function0 = (Function0) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1629780065, "CC(remember):TotalLossActivity.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(totalLossActivity);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TotalLossActivity.onCreate$lambda$0$0$1$0$0$0$2$0(coroutineScope, totalLossActivity);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TotalLossResultViewKt.TotalLossResultView(resultViewModel, function0, (Function0) objRememberedValue3, z, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$2$0(CoroutineScope coroutineScope, TotalLossActivity totalLossActivity) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TotalLossActivity$onCreate$1$1$2$1$1$1$3$1$1(totalLossActivity, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$1$0(CoroutineScope coroutineScope, TotalLossActivity totalLossActivity) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TotalLossActivity$onCreate$1$1$2$1$1$1$2$1$1(totalLossActivity, null), 3, null);
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object dismissTotalLoss$default(TotalLossActivity totalLossActivity, boolean z, boolean z2, boolean z3, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        return totalLossActivity.dismissTotalLoss(z, z2, z3, str, (i & 16) != 0 ? null : str2, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$dismissTotalLoss$2, reason: invalid class name */
    /* JADX INFO: compiled from: TotalLossActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$dismissTotalLoss$2", f = "TotalLossActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $dismissOnly;
        final /* synthetic */ String $errorMessage;
        final /* synthetic */ String $errorTitle;
        final /* synthetic */ boolean $isEstimateReady;
        final /* synthetic */ boolean $isUnsupported;
        int label;
        final /* synthetic */ TotalLossActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, TotalLossActivity totalLossActivity, boolean z2, boolean z3, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dismissOnly = z;
            this.this$0 = totalLossActivity;
            this.$isEstimateReady = z2;
            this.$isUnsupported = z3;
            this.$errorTitle = str;
            this.$errorMessage = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$dismissOnly, this.this$0, this.$isEstimateReady, this.$isUnsupported, this.$errorTitle, this.$errorMessage, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = this.$dismissOnly;
            TotalLossActivity totalLossActivity = this.this$0;
            if (z) {
                totalLossActivity.finish();
            } else {
                totalLossActivity.setResult(-1, new Intent().putExtra(JumpstartActivityKt.JUMPSTART_IS_ESTIMATE_READY_EXTRA_KEY, this.$isEstimateReady).putExtra(JumpstartActivityKt.JUMPSTART_IS_UNSUPPORTED_EXTRA_KEY, this.$isUnsupported).putExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_TITLE_EXTRA_KEY, this.$errorTitle).putExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_MESSAGE_EXTRA_KEY, this.$errorMessage));
                this.this$0.finishActivity(TotalLossActivityKt.TOTAL_LOSS_REQUEST_CODE);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dismissTotalLoss(boolean z, boolean z2, boolean z3, String str, String str2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(z, this, z2, z3, str, str2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object validateForJumpstart(Continuation<? super Boolean> continuation) {
        C11881 c11881;
        if (continuation instanceof C11881) {
            c11881 = (C11881) continuation;
            if ((c11881.label & Integer.MIN_VALUE) != 0) {
                c11881.label -= Integer.MIN_VALUE;
            } else {
                c11881 = new C11881(continuation);
            }
        } else {
            c11881 = new C11881(continuation);
        }
        Object objShow = c11881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11881.label;
        WorkfileViewModel workfileViewModel = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objShow);
            JumpStartValidationMessage jumpStartValidationMessageValidate = getValidator().validate();
            if (jumpStartValidationMessageValidate != null) {
                if (Intrinsics.areEqual(jumpStartValidationMessageValidate.getTitle(), JumpStartValidatorKt.PRIMARY_IMPACT_REQUIRED)) {
                    JumpStartPOIDialog jumpStartPOIDialog = this.poiDialog;
                    if (jumpStartPOIDialog == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("poiDialog");
                        jumpStartPOIDialog = null;
                    }
                    c11881.L$0 = SpillingKt.nullOutSpilledVariable(jumpStartValidationMessageValidate);
                    c11881.label = 1;
                    objShow = jumpStartPOIDialog.show(jumpStartValidationMessageValidate, c11881);
                    if (objShow == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    getAppDialog().displayOkAlert(jumpStartValidationMessageValidate.getMessage(), jumpStartValidationMessageValidate.getTitle(), (DialogInterface.OnClickListener) null);
                    return Boxing.boxBoolean(false);
                }
            } else {
                return Boxing.boxBoolean(true);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objShow);
        }
        POIDialogResult pOIDialogResult = (POIDialogResult) objShow;
        if (pOIDialogResult instanceof POIDialogResult.PrimaryPOISelected) {
            WorkfileViewModel workfileViewModel2 = this.workfileViewModel;
            if (workfileViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
            } else {
                workfileViewModel = workfileViewModel2;
            }
            workfileViewModel.getVehicleViewModel().onChangePoi(((POIDialogResult.PrimaryPOISelected) pOIDialogResult).getPrimaryPOI(), PointOfImpactOrdinal.Primary);
            return Boxing.boxBoolean(true);
        }
        if (!(pOIDialogResult instanceof POIDialogResult.Cancelled)) {
            throw new NoWhenBranchMatchedException();
        }
        return Boxing.boxBoolean(false);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 9001 && resultCode == -1) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(data != null ? Boolean.valueOf(data.getBooleanExtra(JumpstartActivityKt.JUMPSTART_IS_ESTIMATE_READY_EXTRA_KEY, false)) : null, data != null ? Boolean.valueOf(data.getBooleanExtra(JumpstartActivityKt.JUMPSTART_IS_UNSUPPORTED_EXTRA_KEY, false)) : null, data != null ? data.getStringExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_TITLE_EXTRA_KEY) : null, data != null ? data.getStringExtra(JumpstartActivityKt.JUMPSTART_VALIDATION_ERROR_MESSAGE_EXTRA_KEY) : null, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$onActivityResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: TotalLossActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity$onActivityResult$1", f = "TotalLossActivity.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, nl = {236}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Boolean $isEstimateReady;
        final /* synthetic */ Boolean $isUnsupported;
        final /* synthetic */ String $validationErrorMessage;
        final /* synthetic */ String $validationErrorTitle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Boolean bool, Boolean bool2, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isEstimateReady = bool;
            this.$isUnsupported = bool2;
            this.$validationErrorTitle = str;
            this.$validationErrorMessage = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TotalLossActivity.this.new AnonymousClass1(this.$isEstimateReady, this.$isUnsupported, this.$validationErrorTitle, this.$validationErrorMessage, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TotalLossActivity totalLossActivity = TotalLossActivity.this;
                Boolean bool = this.$isEstimateReady;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                Boolean bool2 = this.$isUnsupported;
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                this.label = 1;
                if (totalLossActivity.dismissTotalLoss(false, zBooleanValue, zBooleanValue2, this.$validationErrorTitle, this.$validationErrorMessage, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        IDaggerComponent daggerComponent = getDaggerComponent();
        Intrinsics.checkNotNull(daggerComponent, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent");
        ((TotalLossComponent) daggerComponent).getWorkfileViewModel().dispose();
        super.onDestroy();
    }
}
