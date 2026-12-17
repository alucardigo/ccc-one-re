package com.cccis.cccone.views.myPay.dashboard;

import android.app.Activity;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.GravityCompat;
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
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivity;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivityKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import com.cccis.cccone.p002domainobjects.payroll.GetMyPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayrollResponse;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.payroll.CorePayrollManagementService;
import com.cccis.cccone.services.payroll.HRPayrollManagementService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardContext;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardDelegate;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewKt;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayTrackingType;
import com.cccis.cccone.views.myPay.paySheet.NavPaths;
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivity;
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivityKt;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.cccone.views.navigationHub.NavigationHubComponent;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.IViewController;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.widget.IDrawerController;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: MyPayDashboardViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005Bm\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0016J\u0018\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0016J\n\u0010\u0088\u0001\u001a\u00030\u0081\u0001H\u0014J\n\u0010\u0089\u0001\u001a\u00030\u0081\u0001H\u0002J\u0014\u0010\u008a\u0001\u001a\u00030\u0081\u00012\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0016J\u001e\u0010\u008d\u0001\u001a\u00030\u0081\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0016J\n\u0010\u0091\u0001\u001a\u00030\u0081\u0001H\u0014J\u0012\u0010\u0092\u0001\u001a\u00030\u0081\u00012\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\n\u0010\u0093\u0001\u001a\u00030\u0081\u0001H\u0002J\u0013\u0010\u0094\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0095\u0001\u001a\u00020\u0010H\u0016J\n\u0010\u0096\u0001\u001a\u00030\u0081\u0001H\u0016J\u0007\u0010\u0097\u0001\u001a\u00020{R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u0006\u0012\u0002\b\u00030?8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010N\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010T\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001e\u0010Z\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001e\u0010`\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001e\u0010f\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001e\u0010l\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u000e\u0010r\u001a\u00020sX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010t\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bv\u0010wR\u001a\u0010z\u001a\u00020{X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007f¨\u0006\u0098\u0001"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/MyPayDashboardViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "restoreState", "Landroid/os/Bundle;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "hrPayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "corePayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "exceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/main/navigation/RootNavigator;Lkotlin/coroutines/CoroutineContext;Landroid/os/Bundle;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;Ljava/util/List;)V", "getRootNavigator", "()Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "connectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "payrollApiProvider", "Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "getPayrollApiProvider", "()Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "setPayrollApiProvider", "(Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;)V", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "getFsCache", "()Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "setFsCache", "(Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;)V", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "getPermissionUtil", "()Lcom/cccis/cccone/permissions/PermissionUtil;", "setPermissionUtil", "(Lcom/cccis/cccone/permissions/PermissionUtil;)V", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "getCorePayrollMgmtApiProvider", "()Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "setCorePayrollMgmtApiProvider", "(Lcom/cccis/cccone/app/net/OneCoreApiProvider;)V", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "getWorkfileService", "()Lcom/cccis/cccone/services/workfile/IWorkfileService;", "setWorkfileService", "(Lcom/cccis/cccone/services/workfile/IWorkfileService;)V", "paysheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "getPaysheetCache", "()Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "setPaysheetCache", "(Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;)V", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "setPendoService", "(Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "navHostController", "Landroidx/navigation/NavHostController;", "viewModelFactory", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel$Factory;", "getViewModelFactory", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel$Factory;", "viewModelFactory$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;)V", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "run", "setupDashboardView", "launchPaysheetDetail", "ctx", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "launchPDFViewer", "payStubId", "", "fileName", "onActivated", "onActivityResumed", "setupStatusBar", "onSaveInstanceState", "outBundle", "onSideMenuButtonClicked", "createViewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPayDashboardViewController extends ActivityViewController<Activity, View> implements CoroutineScope, MyPayDashboardDelegate {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public NetworkConnectivityService connectivityService;

    @Inject
    public OneCoreApiProvider corePayrollMgmtApiProvider;
    private final GetMyPayResponse corePayrollResponse;
    private final CoroutineContext coroutineContext;
    private final List<EmployeeOnboardStatus> exceptions;

    @Inject
    public SecureFileSystemCache<?> fsCache;
    private final HREmployeePayrollResponse hrPayrollResponse;
    private NavHostController navHostController;

    @Inject
    public HRPayrollManagementApiProvider payrollApiProvider;

    @Inject
    public PaysheetCache paysheetCache;

    @Inject
    public IAndroidPendoService pendoService;

    @Inject
    public PermissionUtil permissionUtil;
    private Bundle restoreState;
    private final RootNavigator rootNavigator;

    @Inject
    public UserSettingsService settingsService;

    @Inject
    public SharedStateManager sharedStateManager;

    @Inject
    public UINavigator uiNavigator;
    public MyPayDashboardViewModel viewModel;

    /* JADX INFO: renamed from: viewModelFactory$delegate, reason: from kotlin metadata */
    private final Lazy viewModelFactory;

    @Inject
    public IWorkfileService workfileService;

    public final RootNavigator getRootNavigator() {
        return this.rootNavigator;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPayDashboardViewController(BaseActivity activity, INavigationController navigator, ActivityViewController<?, ?> parent, RootNavigator rootNavigator, CoroutineContext coroutineContext, Bundle bundle, final AppViewModel appViewModel, HREmployeePayrollResponse hREmployeePayrollResponse, GetMyPayResponse getMyPayResponse, List<EmployeeOnboardStatus> list) {
        super(activity, R.layout.base_compose, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.rootNavigator = rootNavigator;
        this.coroutineContext = coroutineContext;
        this.restoreState = bundle;
        this.hrPayrollResponse = hREmployeePayrollResponse;
        this.corePayrollResponse = getMyPayResponse;
        this.exceptions = list;
        this.viewModelFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MyPayDashboardViewController.viewModelFactory_delegate$lambda$0(appViewModel, this);
            }
        });
    }

    public final NetworkConnectivityService getConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.connectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityService");
        return null;
    }

    public final void setConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.connectivityService = networkConnectivityService;
    }

    public final AuthenticationResponseProvider getAuthenticationResponseProvider() {
        AuthenticationResponseProvider authenticationResponseProvider = this.authenticationResponseProvider;
        if (authenticationResponseProvider != null) {
            return authenticationResponseProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationResponseProvider");
        return null;
    }

    public final void setAuthenticationResponseProvider(AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "<set-?>");
        this.authenticationResponseProvider = authenticationResponseProvider;
    }

    public final SharedStateManager getSharedStateManager() {
        SharedStateManager sharedStateManager = this.sharedStateManager;
        if (sharedStateManager != null) {
            return sharedStateManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStateManager");
        return null;
    }

    public final void setSharedStateManager(SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(sharedStateManager, "<set-?>");
        this.sharedStateManager = sharedStateManager;
    }

    public final UINavigator getUiNavigator() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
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

    public final PermissionUtil getPermissionUtil() {
        PermissionUtil permissionUtil = this.permissionUtil;
        if (permissionUtil != null) {
            return permissionUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionUtil");
        return null;
    }

    public final void setPermissionUtil(PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(permissionUtil, "<set-?>");
        this.permissionUtil = permissionUtil;
    }

    public final OneCoreApiProvider getCorePayrollMgmtApiProvider() {
        OneCoreApiProvider oneCoreApiProvider = this.corePayrollMgmtApiProvider;
        if (oneCoreApiProvider != null) {
            return oneCoreApiProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("corePayrollMgmtApiProvider");
        return null;
    }

    public final void setCorePayrollMgmtApiProvider(OneCoreApiProvider oneCoreApiProvider) {
        Intrinsics.checkNotNullParameter(oneCoreApiProvider, "<set-?>");
        this.corePayrollMgmtApiProvider = oneCoreApiProvider;
    }

    public final IWorkfileService getWorkfileService() {
        IWorkfileService iWorkfileService = this.workfileService;
        if (iWorkfileService != null) {
            return iWorkfileService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileService");
        return null;
    }

    public final void setWorkfileService(IWorkfileService iWorkfileService) {
        Intrinsics.checkNotNullParameter(iWorkfileService, "<set-?>");
        this.workfileService = iWorkfileService;
    }

    public final PaysheetCache getPaysheetCache() {
        PaysheetCache paysheetCache = this.paysheetCache;
        if (paysheetCache != null) {
            return paysheetCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paysheetCache");
        return null;
    }

    public final void setPaysheetCache(PaysheetCache paysheetCache) {
        Intrinsics.checkNotNullParameter(paysheetCache, "<set-?>");
        this.paysheetCache = paysheetCache;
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

    public final IAndroidPendoService getPendoService() {
        IAndroidPendoService iAndroidPendoService = this.pendoService;
        if (iAndroidPendoService != null) {
            return iAndroidPendoService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pendoService");
        return null;
    }

    public final void setPendoService(IAndroidPendoService iAndroidPendoService) {
        Intrinsics.checkNotNullParameter(iAndroidPendoService, "<set-?>");
        this.pendoService = iAndroidPendoService;
    }

    private final MyPayDashboardViewModel.Factory getViewModelFactory() {
        return (MyPayDashboardViewModel.Factory) this.viewModelFactory.getValue();
    }

    static final MyPayDashboardViewModel.Factory viewModelFactory_delegate$lambda$0(AppViewModel appViewModel, MyPayDashboardViewController myPayDashboardViewController) {
        HRPayrollManagementApiProvider payrollApiProvider = myPayDashboardViewController.getPayrollApiProvider();
        int i = appViewModel.getRepairer().id;
        int workerId = appViewModel.getWorkerId();
        IAnalyticsService analyticsService = myPayDashboardViewController.analyticsService;
        Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
        HRPayrollManagementService hRPayrollManagementService = new HRPayrollManagementService(payrollApiProvider, i, workerId, analyticsService, myPayDashboardViewController.getSettingsService(), myPayDashboardViewController.getAssetManager());
        CorePayrollManagementService corePayrollManagementService = new CorePayrollManagementService(myPayDashboardViewController.getCorePayrollMgmtApiProvider());
        SecureFileSystemCache<?> fsCache = myPayDashboardViewController.getFsCache();
        ApplicationDialog appDialog = myPayDashboardViewController.appDialog;
        Intrinsics.checkNotNullExpressionValue(appDialog, "appDialog");
        IAnalyticsService analyticsService2 = myPayDashboardViewController.analyticsService;
        Intrinsics.checkNotNullExpressionValue(analyticsService2, "analyticsService");
        return new MyPayDashboardViewModel.Factory(appViewModel, hRPayrollManagementService, corePayrollManagementService, fsCache, appDialog, analyticsService2, myPayDashboardViewController.getPendoService(), myPayDashboardViewController.getWorkfileService(), myPayDashboardViewController.getPaysheetCache());
    }

    public final MyPayDashboardViewModel getViewModel() {
        MyPayDashboardViewModel myPayDashboardViewModel = this.viewModel;
        if (myPayDashboardViewModel != null) {
            return myPayDashboardViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(MyPayDashboardViewModel myPayDashboardViewModel) {
        Intrinsics.checkNotNullParameter(myPayDashboardViewModel, "<set-?>");
        this.viewModel = myPayDashboardViewModel;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof NavigationHubComponent) {
            NavigationHubComponent.INSTANCE.inject(instance, (NavigationHubComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            return ((AuthenticatedViewControllerComponent) parentComponent).getNavHubComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setupStatusBar();
        setScreenName(ScreenNames.SCREEN_NAME_MYPAY);
        setViewModel(createViewModel());
        setupDashboardView();
    }

    private final void setupDashboardView() {
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(-510345479, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyPayDashboardViewController.setupDashboardView$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit setupDashboardView$lambda$0(final MyPayDashboardViewController myPayDashboardViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@6625L771,142@6613L783:MyPayDashboardViewController.kt#3hjznp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-510345479, i, -1, "com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController.setupDashboardView.<anonymous> (MyPayDashboardViewController.kt:142)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1978936595, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayDashboardViewController.setupDashboardView$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDashboardView$lambda$0$0(final MyPayDashboardViewController myPayDashboardViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C143@6663L23,146@6804L224,146@6776L252,154@7066L316,154@7046L336:MyPayDashboardViewController.kt#3hjznp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1978936595, i, -1, "com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController.setupDashboardView.<anonymous>.<anonymous> (MyPayDashboardViewController.kt:143)");
            }
            NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            myPayDashboardViewController.navHostController = navHostControllerRememberNavController;
            if (navHostControllerRememberNavController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostControllerRememberNavController = null;
            }
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, -912438381, "CC(remember):MyPayDashboardViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myPayDashboardViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayDashboardViewController.setupDashboardView$lambda$0$0$0$0(this.f$0, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-384168711, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayDashboardViewController.setupDashboardView$lambda$0$0$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult setupDashboardView$lambda$0$0$0$0(MyPayDashboardViewController myPayDashboardViewController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        NavHostController navHostController = myPayDashboardViewController.navHostController;
        if (navHostController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            navHostController = null;
        }
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$setupDashboardView$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDashboardView$lambda$0$0$1(final MyPayDashboardViewController myPayDashboardViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C155@7160L204,155@7088L276:MyPayDashboardViewController.kt#3hjznp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-384168711, i, -1, "com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController.setupDashboardView.<anonymous>.<anonymous>.<anonymous> (MyPayDashboardViewController.kt:155)");
            }
            NavHostController navHostController = myPayDashboardViewController.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 181059397, "CC(remember):MyPayDashboardViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myPayDashboardViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayDashboardViewController.setupDashboardView$lambda$0$0$1$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, NavPaths.MyPayDashboard, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDashboardView$lambda$0$0$1$0$0(final MyPayDashboardViewController myPayDashboardViewController, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, NavPaths.MyPayDashboard, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-1529278692, true, new Function4() { // from class: com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyPayDashboardViewController.setupDashboardView$lambda$0$0$1$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupDashboardView$lambda$0$0$1$0$0$0(MyPayDashboardViewController myPayDashboardViewController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)157@7252L64:MyPayDashboardViewController.kt#3hjznp");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1529278692, i, -1, "com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController.setupDashboardView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyPayDashboardViewController.kt:157)");
        }
        MyPayDashboardViewKt.MyPayDashboardView(myPayDashboardViewController.getViewModel(), myPayDashboardViewController, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardDelegate
    public void launchPaysheetDetail(MyPayDashboardContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TActivity tactivity = this.activity;
        Intent intent = new Intent(this.context, (Class<?>) PaysheetActivity.class);
        intent.putExtra(PaysheetActivityKt.dashboardContextExtraKey, ctx);
        tactivity.startActivity(intent);
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardDelegate
    public void launchPDFViewer(String payStubId, String fileName) {
        Intrinsics.checkNotNullParameter(payStubId, "payStubId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        TActivity tactivity = this.activity;
        Intent intent = new Intent(this.context, (Class<?>) PDFViewerActivity.class);
        intent.putExtra(PDFViewerActivityKt.PDFViewerSaveFileNameKey, fileName);
        intent.putExtra(PDFViewerActivityKt.PDFViewerFileCacheKey, payStubId);
        tactivity.startActivity(intent);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.view.setVisibility(0);
        setupStatusBar();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            IViewController iViewController = this.parentViewController;
            MainLayoutViewController mainLayoutViewController = iViewController instanceof MainLayoutViewController ? (MainLayoutViewController) iViewController : null;
            if (mainLayoutViewController == null || !mainLayoutViewController.isActiveAsCenter(this)) {
                return;
            }
            this.view.setVisibility(0);
            setupStatusBar();
            getViewModel().refreshExceptions();
        }
    }

    private final void setupStatusBar() {
        EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        EdgeToEdgeUtil.configureSystemBarsColor$default(edgeToEdgeUtil, activity, R.color.white, false, 4, null);
        AndroidUtilKt androidUtilKt = AndroidUtilKt.INSTANCE;
        Activity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        androidUtilKt.setSystemBarTheme(activity2, false);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean(MainLayoutViewController.MY_PAY_KEY, true);
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardDelegate
    public void onSideMenuButtonClicked() {
        IDrawerController drawerNavigator = getDrawerNavigator();
        if (drawerNavigator != null) {
            drawerNavigator.openDrawer(GravityCompat.START);
            IAnalyticsService iAnalyticsService = this.analyticsService;
            Activity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            iAnalyticsService.mo11322trackScreen(ScreenNames.SCREEN_NAME_NAVIGATION_MENU, activity);
        }
    }

    public final MyPayDashboardViewModel createViewModel() {
        return getViewModelFactory().create(this.hrPayrollResponse, this.corePayrollResponse, this.exceptions, getAppViewModel().getUser().hasPermission(PermissionCodes.viewPendingPaysheetDetail) ? PayTrackingType.RealTime : PayTrackingType.Limited, getPermissionUtil().isHRPayAvailable(), getPermissionUtil().isPayWFAvailable(), false, this);
    }
}
