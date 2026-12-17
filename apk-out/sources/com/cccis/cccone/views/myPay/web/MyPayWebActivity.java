package com.cccis.cccone.views.myPay.web;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.TextView;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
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
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.ui.compose.NavController_ExtKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.payroll.PayStatementsResponse;
import com.cccis.cccone.services.payroll.HRPayrollManagementService;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt;
import com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel;
import com.cccis.cccone.views.myPay.shared.MyPayCheckComponentType;
import com.cccis.cccone.views.myPay.util.NavPathKt;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckIntroViewKt;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate;
import com.cccis.cccone.views.myPay.web.checkIntro.ContinueCheckIntro;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.io.IOUtil;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: MyPayWebActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 b2\u00020\u00012\u00020\u0002:\u0001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0014J \u0010N\u001a\u00020K2\n\u0010O\u001a\u00060Pj\u0002`Q2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010IH\u0002J\b\u0010S\u001a\u00020KH\u0016J\b\u0010T\u001a\u00020KH\u0016J\"\u0010U\u001a\u00020K2\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u00062\b\u0010X\u001a\u0004\u0018\u00010YH\u0014J\u0018\u0010]\u001a\u0004\u0018\u00010\\2\u0006\u0010^\u001a\u00020IH\u0096@¢\u0006\u0002\u0010_J\b\u0010`\u001a\u00020IH\u0002J\b\u0010a\u001a\u00020KH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010+\u001a\u0006\u0012\u0002\b\u00030,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\n\"\u0004\b3\u0010\fR\u001b\u00104\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b6\u00107R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010>\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\b@\u0010AR\u001b\u0010C\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u00109\u001a\u0004\bE\u0010FR\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\\\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/MyPayWebActivity;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/myPay/web/checkIntro/CheckWebViewDelegate;", "<init>", "()V", "SAVE_FILE_REQUEST_CODE", "", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "payrollApiProvider", "Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "getPayrollApiProvider", "()Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "setPayrollApiProvider", "(Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "getFsCache", "()Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "setFsCache", "(Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;)V", "settingsService", "getSettingsService", "setSettingsService", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "getPayrollService", "()Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "payrollService$delegate", "Lkotlin/Lazy;", "componentType", "Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "contractorStatementResponse", "Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "viewModel", "Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "viewModel$delegate", "contractorHistoryVM", "Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayHistoryViewModel;", "getContractorHistoryVM", "()Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayHistoryViewModel;", "contractorHistoryVM$delegate", LinkHeader.Parameters.Title, "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onWebViewError", NotificationCompat.CATEGORY_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "onClosed", "onInfoClicked", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "promptFolderContinuation", "Lkotlinx/coroutines/CancellableContinuation;", "Landroid/net/Uri;", "onPromptForFolder", "proposedFileName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBlobDownloadScript", "navigateToMyAccount", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPayWebActivity extends BaseActivity implements CheckWebViewDelegate {
    public static final String ContractorPaymentsResponse = "CONTRACTOR_PAYMENTS_RESPONSE";
    public static final String MyPayCheckCompponentTypeKey = "MY_PAY_COMPONENT_TYPE_KEY";
    public static final String MyPayTitleKey = "MY_PAY_TITLE_KEY";

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;
    private MyPayCheckComponentType componentType;
    private PayStatementsResponse contractorStatementResponse;

    @Inject
    public Bus eventBus;

    @Inject
    public SecureFileSystemCache<?> fsCache;

    @Inject
    public NetworkConnectivityService networkConnectivityService;

    @Inject
    public HRPayrollManagementApiProvider payrollApiProvider;
    private CancellableContinuation<? super Uri> promptFolderContinuation;

    @Inject
    public UserSettingsService settingsService;
    private String title;

    @Inject
    public UserSettingsService userSettingsService;
    public static final int $stable = 8;
    private final int SAVE_FILE_REQUEST_CODE = 1301;

    /* JADX INFO: renamed from: payrollService$delegate, reason: from kotlin metadata */
    private final Lazy payrollService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MyPayWebActivity.payrollService_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MyPayWebActivity.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: contractorHistoryVM$delegate, reason: from kotlin metadata */
    private final Lazy contractorHistoryVM = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MyPayWebActivity.contractorHistoryVM_delegate$lambda$0(this.f$0);
        }
    });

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

    public final HRPayrollManagementApiProvider getPayrollApiProvider() {
        HRPayrollManagementApiProvider hRPayrollManagementApiProvider = this.payrollApiProvider;
        if (hRPayrollManagementApiProvider != null) {
            return hRPayrollManagementApiProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payrollApiProvider");
        return null;
    }

    public final void setPayrollApiProvider(HRPayrollManagementApiProvider hRPayrollManagementApiProvider) {
        Intrinsics.checkNotNullParameter(hRPayrollManagementApiProvider, "<set-?>");
        this.payrollApiProvider = hRPayrollManagementApiProvider;
    }

    public final AssetManager getAssetManager() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public final void setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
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

    public final SecureFileSystemCache<?> getFsCache() {
        SecureFileSystemCache<?> secureFileSystemCache = this.fsCache;
        if (secureFileSystemCache != null) {
            return secureFileSystemCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fsCache");
        return null;
    }

    public final void setFsCache(SecureFileSystemCache<?> secureFileSystemCache) {
        Intrinsics.checkNotNullParameter(secureFileSystemCache, "<set-?>");
        this.fsCache = secureFileSystemCache;
    }

    public final UserSettingsService getSettingsService() {
        UserSettingsService userSettingsService = this.settingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settingsService");
        return null;
    }

    public final void setSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.settingsService = userSettingsService;
    }

    private final IHRPayrollManagementService getPayrollService() {
        return (IHRPayrollManagementService) this.payrollService.getValue();
    }

    static final HRPayrollManagementService payrollService_delegate$lambda$0(MyPayWebActivity myPayWebActivity) {
        return new HRPayrollManagementService(myPayWebActivity.getPayrollApiProvider(), myPayWebActivity.getAppViewModel().getRepairer().id, myPayWebActivity.getAppViewModel().getWorkerId(), myPayWebActivity.getAnalyticsService(), myPayWebActivity.getSettingsService(), myPayWebActivity.getAssetManager());
    }

    private final MyPayCheckViewModel getViewModel() {
        return (MyPayCheckViewModel) this.viewModel.getValue();
    }

    static final MyPayCheckViewModel viewModel_delegate$lambda$0(MyPayWebActivity myPayWebActivity) {
        MyPayCheckComponentType myPayCheckComponentType = myPayWebActivity.componentType;
        if (myPayCheckComponentType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentType");
            myPayCheckComponentType = null;
        }
        return new MyPayCheckViewModel(myPayCheckComponentType, myPayWebActivity.getUserSettingsService(), myPayWebActivity.getNetworkConnectivityService(), myPayWebActivity.getPayrollService(), myPayWebActivity.getFsCache(), myPayWebActivity.getAppViewModel());
    }

    private final ContractorPayHistoryViewModel getContractorHistoryVM() {
        return (ContractorPayHistoryViewModel) this.contractorHistoryVM.getValue();
    }

    static final ContractorPayHistoryViewModel contractorHistoryVM_delegate$lambda$0(MyPayWebActivity myPayWebActivity) {
        PayStatementsResponse payStatementsResponse = myPayWebActivity.contractorStatementResponse;
        Intrinsics.checkNotNull(payStatementsResponse);
        return new ContractorPayHistoryViewModel(payStatementsResponse, myPayWebActivity.getAppViewModel(), myPayWebActivity.getPayrollService(), myPayWebActivity.getAppDialog(), myPayWebActivity.getFsCache(), myPayWebActivity.getAnalyticsService());
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.title = getIntent().getStringExtra(MyPayTitleKey);
        String stringExtra = getIntent().getStringExtra(MyPayCheckCompponentTypeKey);
        Intrinsics.checkNotNull(stringExtra);
        this.componentType = MyPayCheckComponentType.valueOf(stringExtra);
        this.contractorStatementResponse = (PayStatementsResponse) getIntent().getSerializableExtra(ContractorPaymentsResponse);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1225870877, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyPayWebActivity.onCreate$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, null, 12, null);
    }

    static final Unit onCreate$lambda$0(final MyPayWebActivity myPayWebActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@5619L3076,127@5607L3088:MyPayWebActivity.kt#qsc663");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1225870877, i, -1, "com.cccis.cccone.views.myPay.web.MyPayWebActivity.onCreate.<anonymous> (MyPayWebActivity.kt:127)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(542270135, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayWebActivity.onCreate$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(final MyPayWebActivity myPayWebActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@5657L23,133@5891L220,133@5863L248,141@6149L2532,141@6129L2552:MyPayWebActivity.kt#qsc663");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(542270135, i, -1, "com.cccis.cccone.views.myPay.web.MyPayWebActivity.onCreate.<anonymous>.<anonymous> (MyPayWebActivity.kt:128)");
            }
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Object setting = myPayWebActivity.getUserSettingsService().getSetting(SettingKeys.User.DoNotShowCheckIntro, false);
            Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
            final boolean zBooleanValue = ((Boolean) setting).booleanValue();
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, 1430565843, "CC(remember):MyPayWebActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayWebActivity.onCreate$lambda$0$0$0$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-1270211555, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayWebActivity.onCreate$lambda$0$0$1(navHostControllerRememberNavController, zBooleanValue, myPayWebActivity, (Composer) obj, ((Integer) obj2).intValue());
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
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$onCreate$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1(final NavHostController navHostController, boolean z, final MyPayWebActivity myPayWebActivity, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C142@6206L10,142@6217L17,150@6582L2081,144@6278L2385:MyPayWebActivity.kt#qsc663");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1270211555, i, -1, "com.cccis.cccone.views.myPay.web.MyPayWebActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MyPayWebActivity.kt:142)");
            }
            final float top = androidx.compose.foundation.layout.WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composer, 6), composer, 0).getTop();
            if (z) {
                str = myPayWebActivity.contractorStatementResponse != null ? NavPathKt.ContractorPayHistory : NavPathKt.MyPayWeb;
            } else {
                str = NavPathKt.Intro;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -902576354, "CC(remember):MyPayWebActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myPayWebActivity) | composer.changedInstance(navHostController) | composer.changed(top);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayWebActivity.onCreate$lambda$0$0$1$0$0(this.f$0, navHostController, top, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, str, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 0, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.cccis.cccone.views.myPay.web.MyPayWebActivity$onCreate$1$1$2$1$1$contineCheckIntroDelegate$1] */
    public static final Unit onCreate$lambda$0$0$1$0$0(final MyPayWebActivity myPayWebActivity, final NavHostController navHostController, final float f, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        final ?? r2 = new ContinueCheckIntro() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$onCreate$1$1$2$1$1$contineCheckIntroDelegate$1
            @Override // com.cccis.cccone.views.myPay.web.checkIntro.ContinueCheckIntro
            public void checkIntroAndContinue(boolean dontShowAgain) {
                this.this$0.getUserSettingsService().setSetting(SettingKeys.User.DoNotShowCheckIntro, Boolean.valueOf(dontShowAgain));
                navHostController.popBackStack();
                PayStatementsResponse payStatementsResponse = this.this$0.contractorStatementResponse;
                NavHostController navHostController2 = navHostController;
                if (payStatementsResponse != null) {
                    NavController_ExtKt.navigateOnce(navHostController2, NavPathKt.ContractorPayHistory);
                } else {
                    NavController_ExtKt.navigateOnce(navHostController2, NavPathKt.MyPayWeb);
                }
            }
        };
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.Intro, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-315255040, true, new Function4() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyPayWebActivity.onCreate$lambda$0$0$1$0$0$0(this.f$0, f, r2, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.MyPayWeb, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-350742217, true, new Function4() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyPayWebActivity.onCreate$lambda$0$0$1$0$0$1(this.f$0, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default(NavHost, NavPathKt.ContractorPayHistory, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1740787320, true, new Function4() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyPayWebActivity.onCreate$lambda$0$0$1$0$0$2(this.f$0, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0(MyPayWebActivity myPayWebActivity, float f, MyPayWebActivity$onCreate$1$1$2$1$1$contineCheckIntroDelegate$1 myPayWebActivity$onCreate$1$1$2$1$1$contineCheckIntroDelegate$1, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)165@7317L346:MyPayWebActivity.kt#qsc663");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-315255040, i, -1, "com.cccis.cccone.views.myPay.web.MyPayWebActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyPayWebActivity.kt:165)");
        }
        CheckIntroViewKt.m11168CheckIntroViewWHejsw(myPayWebActivity.getViewModel(), myPayWebActivity, NavPathKt.Intro, null, f, myPayWebActivity$onCreate$1$1$2$1$1$contineCheckIntroDelegate$1, composer, 384, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$1(final MyPayWebActivity myPayWebActivity, float f, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) throws IOException {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)182@8096L100,175@7766L430:MyPayWebActivity.kt#qsc663");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-350742217, i, -1, "com.cccis.cccone.views.myPay.web.MyPayWebActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyPayWebActivity.kt:175)");
        }
        MyPayCheckViewModel viewModel = myPayWebActivity.getViewModel();
        MyPayWebActivity myPayWebActivity2 = myPayWebActivity;
        String str = myPayWebActivity.title;
        String blobDownloadScript = myPayWebActivity.getBlobDownloadScript();
        ComposerKt.sourceInformationMarkerStart(composer, -2055809829, "CC(remember):MyPayWebActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(myPayWebActivity);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function2() { // from class: com.cccis.cccone.views.myPay.web.MyPayWebActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayWebActivity.onCreate$lambda$0$0$1$0$0$1$0$0(this.f$0, (Exception) obj, (String) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        MyPayCheckViewKt.m11173MyPayCheckViewiHT50w(viewModel, myPayWebActivity2, NavPathKt.MyPayWeb, str, f, blobDownloadScript, (Function2) objRememberedValue, composer, 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$1$0$0(MyPayWebActivity myPayWebActivity, Exception err, String str) {
        Intrinsics.checkNotNullParameter(err, "err");
        myPayWebActivity.onWebViewError(err, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$2(MyPayWebActivity myPayWebActivity, float f, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)188@8311L304:MyPayWebActivity.kt#qsc663");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1740787320, i, -1, "com.cccis.cccone.views.myPay.web.MyPayWebActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyPayWebActivity.kt:188)");
        }
        ContractorPayHistoryViewKt.m11130ContractorPayHistoryViewFJfuzF0(myPayWebActivity.getContractorHistoryVM(), myPayWebActivity, NavPathKt.ContractorPayHistory, myPayWebActivity.title, f, composer, 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.MyPayWebActivity$onWebViewError$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyPayWebActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.MyPayWebActivity$onWebViewError$1", f = "MyPayWebActivity.kt", i = {}, l = {209, 215, 220}, m = "invokeSuspend", n = {}, nl = {214, 220, 226}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $err;
        final /* synthetic */ String $message;
        int label;
        final /* synthetic */ MyPayWebActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Exception exc, MyPayWebActivity myPayWebActivity, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$err = exc;
            this.this$0 = myPayWebActivity;
            this.$message = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$err, this.this$0, this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r5.this$0.getAppDialog(), r5.$err, "Please try again.", com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType.InternetConnection.toString(), r5) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayAlertBarAsync(r1.getAppDialog(), "The request timed out.", com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType.InternetConnection.toString(), r5) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r6, r1, r3, "Error occurred", r5) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L98
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Exception r6 = r5.$err
                boolean r1 = r6 instanceof com.cccis.cccone.views.repairMethods.WebViewNetworkError
                if (r1 == 0) goto L30
                com.cccis.cccone.views.repairMethods.WebViewNetworkError r6 = (com.cccis.cccone.views.repairMethods.WebViewNetworkError) r6
                boolean r6 = r6.getIsOffline()
                if (r6 != 0) goto L3c
            L30:
                com.cccis.framework.core.common.tools.ExceptionUtilExtensions r6 = com.cccis.framework.core.common.tools.ExceptionUtilExtensions.INSTANCE
                java.lang.Exception r1 = r5.$err
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                boolean r6 = r6.isDeviceOfflineNetworkError(r1)
                if (r6 == 0) goto L5a
            L3c:
                com.cccis.cccone.views.myPay.web.MyPayWebActivity r6 = r5.this$0
                com.cccis.framework.ui.android.ApplicationDialog r6 = r6.getAppDialog()
                java.lang.Exception r1 = r5.$err
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType r2 = com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType.InternetConnection
                java.lang.String r2 = r2.toString()
                r3 = r5
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r5.label = r4
                java.lang.String r5 = "Please try again."
                java.lang.Object r5 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r6, r1, r5, r2, r3)
                if (r5 != r0) goto L98
                goto L97
            L5a:
                java.lang.Exception r6 = r5.$err
                boolean r6 = com.cccis.cccone.app.error.Exception_ExtKt.isTimeout(r6)
                com.cccis.cccone.views.myPay.web.MyPayWebActivity r1 = r5.this$0
                if (r6 == 0) goto L7c
                com.cccis.framework.ui.android.ApplicationDialog r6 = r1.getAppDialog()
                com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType r1 = com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType.InternetConnection
                java.lang.String r1 = r1.toString()
                r2 = r5
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r5.label = r3
                java.lang.String r5 = "The request timed out."
                java.lang.Object r5 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayAlertBarAsync(r6, r5, r1, r2)
                if (r5 != r0) goto L98
                goto L97
            L7c:
                com.cccis.framework.ui.android.ApplicationDialog r6 = r1.getAppDialog()
                java.lang.Exception r1 = r5.$err
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.String r3 = r5.$message
                if (r3 != 0) goto L8a
                java.lang.String r3 = "Unable to load web page"
            L8a:
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r2
                java.lang.String r5 = "Error occurred"
                java.lang.Object r5 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r6, r1, r3, r5, r4)
                if (r5 != r0) goto L98
            L97:
                return r0
            L98:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myPay.web.MyPayWebActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static /* synthetic */ void onWebViewError$default(MyPayWebActivity myPayWebActivity, Exception exc, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        myPayWebActivity.onWebViewError(exc, str);
    }

    private final void onWebViewError(Exception err, String message) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(err, this, message, null), 3, null);
    }

    @Override // com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate
    public void onClosed() {
        finish();
    }

    @Override // com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate
    public void onInfoClicked() {
        SpannableString spannableString = new SpannableString(getViewModel().getCheckComponentLinkViewModel().getPrivacyPolicyText());
        SpannableString spannableString2 = spannableString;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, "Privacy Policy.", 0, false, 6, (Object) null);
        spannableString.setSpan(new URLSpan("https://www.checkhq.com/privacy"), iIndexOf$default, iIndexOf$default + 15, 33);
        TextView textView = (TextView) new MaterialAlertDialogBuilder(this, R.style.AppTheme_MaterialDialog).setCancelable(false).setTitle((CharSequence) "Privacy Notice").setMessage((CharSequence) spannableString2).setPositiveButton(com.cccis.framework.ui.R.string.ok, (DialogInterface.OnClickListener) null).show().findViewById(android.R.id.message);
        if (textView != null) {
            textView.setLinksClickable(true);
        }
        if (textView != null) {
            textView.setClickable(true);
        }
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        CancellableContinuation<? super Uri> cancellableContinuation;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.SAVE_FILE_REQUEST_CODE) {
            if (resultCode != -1) {
                CancellableContinuation<? super Uri> cancellableContinuation2 = this.promptFolderContinuation;
                if (cancellableContinuation2 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m12054constructorimpl(null));
                    return;
                }
                return;
            }
            if (data == null || (data2 = data.getData()) == null || (cancellableContinuation = this.promptFolderContinuation) == null) {
                return;
            }
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m12054constructorimpl(data2));
        }
    }

    private final String getBlobDownloadScript() throws IOException {
        InputStream inputStreamOpen = getAssetManager().open("blobDownload.js");
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            if (str.length() > 0) {
                CloseableKt.closeFinally(inputStreamOpen, null);
                return str;
            }
            throw new CCCException("Unable to read blob download javascript", null, 2, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    @Override // com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate
    public void navigateToMyAccount() {
        finish();
        getEventBus().post(NavigateToMyAccountEvent.INSTANCE);
    }

    @Override // com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate
    public Object onPromptForFolder(String str, Continuation<? super Uri> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.promptFolderContinuation = cancellableContinuationImpl;
        try {
            Intent type = new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("application/pdf");
            Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
            type.putExtra("android.intent.extra.TITLE", str);
            startActivityForResult(type, this.SAVE_FILE_REQUEST_CODE);
        } catch (Exception e) {
            Exception exc = e;
            getAppDialog().displayError(exc, "Failed to save");
            CancellableContinuation cancellableContinuation = this.promptFolderContinuation;
            if (cancellableContinuation != null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(exc)));
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
