package com.cccis.cccone.views.main;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.startup.AppStartupActivity;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.viewControllers.SlideMenuController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.ActivityMainLayoutBinding;
import com.cccis.cccone.events.CloseDrawerEvent;
import com.cccis.cccone.events.LogoutEvent;
import com.cccis.cccone.events.OpenDrawerEvent;
import com.cccis.cccone.events.UserLoggedOutEvent;
import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import com.cccis.cccone.p002domainobjects.payroll.GetMyPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayrollResponse;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.payroll.CorePayrollManagementService;
import com.cccis.cccone.services.payroll.HRPayrollManagementService;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.diagnostic.history.DiagnosticView;
import com.cccis.cccone.views.diagnostic.history.DiagnosticViewController;
import com.cccis.cccone.views.fastId.FastIdViewController;
import com.cccis.cccone.views.feedback.FeedbackExtensionsKt;
import com.cccis.cccone.views.home.HomeView;
import com.cccis.cccone.views.home.HomeViewController;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewKt;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.kpi.KpiActivity;
import com.cccis.cccone.views.kpi.PermissionsErrorText;
import com.cccis.cccone.views.legal.LegalActivity;
import com.cccis.cccone.views.logs.RFLogsActivity;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.cccone.views.myAccount.MyAccountViewController;
import com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel;
import com.cccis.cccone.views.myPay.web.NavigateToMyAccountEvent;
import com.cccis.cccone.views.navigationHub.NavigationHubView;
import com.cccis.cccone.views.navigationHub.NavigationHubViewController;
import com.cccis.cccone.views.navigationHub.NavigationHubViewModel;
import com.cccis.cccone.views.parts.invoicing.InvoicesViewController;
import com.cccis.cccone.views.settings.SettingsActivity;
import com.cccis.cccone.views.vinScan.VinScannerActivity;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.android.ViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: MainLayoutViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002¢\u0001\b\u0007\u0018\u0000 Ó\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0002Ó\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010m\u001a\u00020nH\u0016J\n\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0014J\u0014\u0010\u008d\u0001\u001a\u00030\u008c\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\n\u0010\u0090\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u0091\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u0092\u0001\u001a\u00030\u008c\u0001H\u0002J\u0007\u0010\u0093\u0001\u001a\u00020nJ\n\u0010\u0094\u0001\u001a\u00030\u008c\u0001H\u0002J\u0016\u0010\u0095\u0001\u001a\u00030\u008c\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\u0014\u0010\u0098\u0001\u001a\u00030\u008c\u00012\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0007J\u0016\u0010\u009b\u0001\u001a\u00030\u008c\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\u0016\u0010\u009c\u0001\u001a\u00030\u008c\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\n\u0010\u009d\u0001\u001a\u00030\u008c\u0001H\u0002J!\u0010\u009e\u0001\u001a\u00030\u008c\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\t\b\u0002\u0010\u009f\u0001\u001a\u00020nH\u0002J\n\u0010 \u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010¤\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010¥\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010¦\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010§\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010¨\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010©\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010ª\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010«\u0001\u001a\u00030\u008c\u0001H\u0002J\t\u0010¬\u0001\u001a\u00020nH\u0002J\u0013\u0010\u00ad\u0001\u001a\u00030\u008c\u00012\u0007\u0010®\u0001\u001a\u00020\u0003H\u0016J\u0013\u0010¯\u0001\u001a\u00030\u008c\u00012\u0007\u0010®\u0001\u001a\u00020\u0003H\u0016J\n\u0010°\u0001\u001a\u00030\u008c\u0001H\u0002J\u0014\u0010±\u0001\u001a\u00030\u008c\u00012\b\u0010²\u0001\u001a\u00030\u0097\u0001H\u0016J\u0014\u0010³\u0001\u001a\u00030\u008c\u00012\b\u0010²\u0001\u001a\u00030\u0097\u0001H\u0002J\u0016\u0010´\u0001\u001a\u00030\u008c\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0016J*\u0010¶\u0001\u001a\u00030\u008c\u00012\b\u0010·\u0001\u001a\u00030¸\u00012\b\u0010¹\u0001\u001a\u00030¸\u00012\n\u0010º\u0001\u001a\u0005\u0018\u00010»\u0001H\u0016J\u0015\u0010¼\u0001\u001a\u00020n2\f\u0010½\u0001\u001a\u0007\u0012\u0002\b\u00030¾\u0001J\u0014\u0010¿\u0001\u001a\u00030\u008c\u00012\b\u0010\u0099\u0001\u001a\u00030À\u0001H\u0007J\u0013\u0010Á\u0001\u001a\u00030\u008c\u00012\u0007\u0010Â\u0001\u001a\u00020nH\u0002J\u001a\u0010Ã\u0001\u001a\u00030\u008c\u00012\u0007\u0010Â\u0001\u001a\u00020nH\u0082@¢\u0006\u0003\u0010Ä\u0001J\u0011\u0010Å\u0001\u001a\u00030\u008c\u0001H\u0082@¢\u0006\u0003\u0010Æ\u0001J\u0013\u0010Ç\u0001\u001a\u00030\u008c\u00012\u0007\u0010Â\u0001\u001a\u00020nH\u0002JH\u0010È\u0001\u001a\u00020}2\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\n\u0010É\u0001\u001a\u0005\u0018\u00010Ê\u00012\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u00012\u0011\u0010Í\u0001\u001a\f\u0012\u0005\u0012\u00030Ï\u0001\u0018\u00010Î\u00012\u0006\u00107\u001a\u000208H\u0002J\t\u0010Ð\u0001\u001a\u00020{H\u0002J\u0015\u0010Ñ\u0001\u001a\u00020y2\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\u0015\u0010Ò\u0001\u001a\u00020w2\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010C\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001e\u0010I\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001e\u0010O\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001e\u0010U\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001e\u0010[\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001e\u0010a\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001b\u0010g\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bi\u0010jR\u001b\u0010o\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010l\u001a\u0004\bq\u0010rR\u0012\u0010t\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010uR\u0010\u0010v\u001a\u0004\u0018\u00010wX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010x\u001a\u0004\u0018\u00010yX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010z\u001a\u0004\u0018\u00010{X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010|\u001a\u0004\u0018\u00010}X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010~\u001a\u00020\u007f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010l\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0083\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010l\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0010\u0010\u0088\u0001\u001a\u00030\u0089\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010¡\u0001\u001a\u00030¢\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010£\u0001¨\u0006Ô\u0001"}, d2 = {"Lcom/cccis/cccone/views/main/MainLayoutViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/SlideMenuController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "activity", "Lcom/cccis/cccone/views/main/MainActivity;", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/cccone/views/main/MainActivity;Landroid/view/View;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "binding", "Lcom/cccis/cccone/databinding/ActivityMainLayoutBinding;", "rootLayout", "Landroid/widget/LinearLayout;", "getRootLayout", "()Landroid/widget/LinearLayout;", "drawerLayout", "Landroidx/drawerlayout/widget/DrawerLayout;", "getDrawerLayout", "()Landroidx/drawerlayout/widget/DrawerLayout;", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "getPasscodeService", "()Lcom/cccis/cccone/services/passcode/PasscodeService;", "setPasscodeService", "(Lcom/cccis/cccone/services/passcode/PasscodeService;)V", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "getAuthenticationService", "()Lcom/cccis/cccone/services/authentication/AuthenticationService;", "setAuthenticationService", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;)V", "navigationHubViewModel", "Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;", "getNavigationHubViewModel", "()Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;", "setNavigationHubViewModel", "(Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "getOktaService", "()Lcom/cccis/cccone/services/sso/IOktaService;", "setOktaService", "(Lcom/cccis/cccone/services/sso/IOktaService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "payrollApiProvider", "Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "getPayrollApiProvider", "()Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "setPayrollApiProvider", "(Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;)V", "corePayrollApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "getCorePayrollApiProvider", "()Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "setCorePayrollApiProvider", "(Lcom/cccis/cccone/app/net/OneCoreApiProvider;)V", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "getPermissionUtil", "()Lcom/cccis/cccone/permissions/PermissionUtil;", "setPermissionUtil", "(Lcom/cccis/cccone/permissions/PermissionUtil;)V", "kpiPermissionsHelper", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "getKpiPermissionsHelper", "()Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "setKpiPermissionsHelper", "(Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "hrPayrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "getHrPayrollService", "()Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "hrPayrollService$delegate", "Lkotlin/Lazy;", "onBackPressed", "", "corePayrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "getCorePayrollService", "()Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "corePayrollService$delegate", "isDeviceOnline", "Ljava/lang/Boolean;", "diagnosticViewController", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticViewController;", "myAccountViewController", "Lcom/cccis/cccone/views/myAccount/MyAccountViewController;", "invoicesViewController", "Lcom/cccis/cccone/views/parts/invoicing/InvoicesViewController;", "myPayDashboardViewController", "Lcom/cccis/cccone/views/myPay/dashboard/MyPayDashboardViewController;", "navigationHubViewController", "Lcom/cccis/cccone/views/navigationHub/NavigationHubViewController;", "getNavigationHubViewController", "()Lcom/cccis/cccone/views/navigationHub/NavigationHubViewController;", "navigationHubViewController$delegate", "homeViewController", "Lcom/cccis/cccone/views/home/HomeViewController;", "getHomeViewController", "()Lcom/cccis/cccone/views/home/HomeViewController;", "homeViewController$delegate", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "isLoggingOut", "run", "", "navTo", "navigationTarget", "Lcom/cccis/cccone/app/ui/NavigationTarget;", "showFastIdActivity", "showScanActivity", "showKpiActivity", "checkKpiPermissionsValid", "navToHome", "navToDiagnostics", "savedState", "Landroid/os/Bundle;", "navigateToMyExternal", "event", "Lcom/cccis/cccone/views/myPay/web/NavigateToMyAccountEvent;", "navToAccount", "navToMyPay", "navToInvoices", "loadMyPayDashboard", "retry", "showQuickNavEditBottomSheet", "saveSettingsDelegate", "com/cccis/cccone/views/main/MainLayoutViewController$saveSettingsDelegate$1", "Lcom/cccis/cccone/views/main/MainLayoutViewController$saveSettingsDelegate$1;", "reloadHomeQuickNav", "showSettingsActivity", "showSubmitFeedbackActivity", "showLegalActivity", "showCarwise", "showHelp", "showErrorLog", "initDrawers", "tryCloseNavDrawer", "onDrawerClosed", "drawerView", "onDrawerOpened", "showOfflinePrompt", "onSaveInstanceState", "outBundle", "refreshOutBundle", "onRestoreInstanceState", "savedInstanceState", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "isActiveAsCenter", "vc", "Lcom/cccis/framework/ui/android/ViewController;", "onForcedLogout", "Lcom/cccis/cccone/events/LogoutEvent;", EventNames.EVENT_NAME_LOGOUT, "isForced", "logoutAsync", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remoteLogoutAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localLogout", "createMyPayViewController", "hrPayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "corePayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "exceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "createInvoicesViewController", "createMyAccountViewController", "createDiagnosticViewController", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainLayoutViewController extends SlideMenuController<BaseActivity, View> implements CoroutineScope, RootNavigator {
    public static final long DEFAULT_DRAWER_WAIT_DELAY_MS = 300;
    public static final String DIAGNOSTIC_KEY = "DIAGNOSTIC_KEY";
    public static final String FAILED_TO_LOGOUT_MESSAGE = "Failed to logout";
    public static final String LEFT_DRAWER_STATE_KEY = "LEFT_DRAWER_STATE_KEY";
    public static final String MY_ACCOUNT_KEY = "MY_ACCOUNT_KEY";
    public static final String MY_PAY_KEY = "MY_PAY_KEY";

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;

    @Inject
    public AuthenticationService authenticationService;
    private final ActivityMainLayoutBinding binding;

    @Inject
    public OneCoreApiProvider corePayrollApiProvider;

    /* JADX INFO: renamed from: corePayrollService$delegate, reason: from kotlin metadata */
    private final Lazy corePayrollService;
    private final CoroutineContext coroutineContext;
    private DiagnosticViewController diagnosticViewController;

    /* JADX INFO: renamed from: homeViewController$delegate, reason: from kotlin metadata */
    private final Lazy homeViewController;

    /* JADX INFO: renamed from: hrPayrollService$delegate, reason: from kotlin metadata */
    private final Lazy hrPayrollService;
    private InvoicesViewController invoicesViewController;
    private Boolean isDeviceOnline;
    private boolean isLoggingOut;

    @Inject
    public IKPIPermissionsHelper kpiPermissionsHelper;
    private final LoadingViewController loadingVC;
    private MyAccountViewController myAccountViewController;
    private MyPayDashboardViewController myPayDashboardViewController;

    /* JADX INFO: renamed from: navigationHubViewController$delegate, reason: from kotlin metadata */
    private final Lazy navigationHubViewController;

    @Inject
    public NavigationHubViewModel navigationHubViewModel;

    @Inject
    public NetworkConnectivityService networkConnectivityService;

    @Inject
    public IOktaService oktaService;

    @Inject
    public PasscodeService passcodeService;

    @Inject
    public HRPayrollManagementApiProvider payrollApiProvider;

    @Inject
    public PermissionUtil permissionUtil;
    private final MainLayoutViewController$saveSettingsDelegate$1 saveSettingsDelegate;

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public UserSettingsService userSettingsService;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationTarget.values().length];
            try {
                iArr[NavigationTarget.KPIs.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationTarget.FAST_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NavigationTarget.VIN_SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NavigationTarget.SETTINGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NavigationTarget.HOME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NavigationTarget.DIAGNOSTICS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NavigationTarget.CARWISE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NavigationTarget.ACCOUNT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NavigationTarget.PAY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NavigationTarget.INVOICES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NavigationTarget.EDIT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NavigationTarget.HELP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NavigationTarget.FEEDBACK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NavigationTarget.LEGAL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NavigationTarget.LOGOUT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[NavigationTarget.ERROR_LOG.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$remoteLogoutAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController", f = "MainLayoutViewController.kt", i = {0, 1, 1, 2, 3, 4, 5}, l = {638, 644, 666, 666, 666, 666}, m = "remoteLogoutAsync", n = {"busyIndicator", "busyIndicator", "response", "busyIndicator", "busyIndicator", "busyIndicator", "busyIndicator"}, nl = {640, 646, 667, 667, 667, 668}, s = {"L$0", "L$0", "L$1", "L$0", "L$0", "L$0", "L$0"}, v = 2)
    static final class C10871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10871(Continuation<? super C10871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainLayoutViewController.this.remoteLogoutAsync(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainLayoutViewController(final MainActivity activity, View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        ActivityMainLayoutBinding activityMainLayoutBindingBind = ActivityMainLayoutBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(activityMainLayoutBindingBind, "bind(...)");
        this.binding = activityMainLayoutBindingBind;
        this.hrPayrollService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainLayoutViewController.hrPayrollService_delegate$lambda$0(this.f$0);
            }
        });
        this.corePayrollService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainLayoutViewController.corePayrollService_delegate$lambda$0(this.f$0);
            }
        });
        this.navigationHubViewController = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainLayoutViewController.navigationHubViewController_delegate$lambda$0(activity, this);
            }
        });
        this.homeViewController = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainLayoutViewController.homeViewController_delegate$lambda$0(activity, this);
            }
        });
        this.loadingVC = LoadingViewController.INSTANCE.create(activity, MyAccountViewController.loadingTitle);
        this.saveSettingsDelegate = new MainLayoutViewController$saveSettingsDelegate$1(this);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final LinearLayout getRootLayout() {
        LinearLayout rootLayout = this.binding.rootLayout;
        Intrinsics.checkNotNullExpressionValue(rootLayout, "rootLayout");
        return rootLayout;
    }

    private final DrawerLayout getDrawerLayout() {
        DrawerLayout drawer = this.binding.drawer;
        Intrinsics.checkNotNullExpressionValue(drawer, "drawer");
        return drawer;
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

    public final PasscodeService getPasscodeService() {
        PasscodeService passcodeService = this.passcodeService;
        if (passcodeService != null) {
            return passcodeService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("passcodeService");
        return null;
    }

    public final void setPasscodeService(PasscodeService passcodeService) {
        Intrinsics.checkNotNullParameter(passcodeService, "<set-?>");
        this.passcodeService = passcodeService;
    }

    public final AuthenticationService getAuthenticationService() {
        AuthenticationService authenticationService = this.authenticationService;
        if (authenticationService != null) {
            return authenticationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationService");
        return null;
    }

    public final void setAuthenticationService(AuthenticationService authenticationService) {
        Intrinsics.checkNotNullParameter(authenticationService, "<set-?>");
        this.authenticationService = authenticationService;
    }

    public final NavigationHubViewModel getNavigationHubViewModel() {
        NavigationHubViewModel navigationHubViewModel = this.navigationHubViewModel;
        if (navigationHubViewModel != null) {
            return navigationHubViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationHubViewModel");
        return null;
    }

    public final void setNavigationHubViewModel(NavigationHubViewModel navigationHubViewModel) {
        Intrinsics.checkNotNullParameter(navigationHubViewModel, "<set-?>");
        this.navigationHubViewModel = navigationHubViewModel;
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

    public final IOktaService getOktaService() {
        IOktaService iOktaService = this.oktaService;
        if (iOktaService != null) {
            return iOktaService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oktaService");
        return null;
    }

    public final void setOktaService(IOktaService iOktaService) {
        Intrinsics.checkNotNullParameter(iOktaService, "<set-?>");
        this.oktaService = iOktaService;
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

    public final OneCoreApiProvider getCorePayrollApiProvider() {
        OneCoreApiProvider oneCoreApiProvider = this.corePayrollApiProvider;
        if (oneCoreApiProvider != null) {
            return oneCoreApiProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("corePayrollApiProvider");
        return null;
    }

    public final void setCorePayrollApiProvider(OneCoreApiProvider oneCoreApiProvider) {
        Intrinsics.checkNotNullParameter(oneCoreApiProvider, "<set-?>");
        this.corePayrollApiProvider = oneCoreApiProvider;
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

    public final IKPIPermissionsHelper getKpiPermissionsHelper() {
        IKPIPermissionsHelper iKPIPermissionsHelper = this.kpiPermissionsHelper;
        if (iKPIPermissionsHelper != null) {
            return iKPIPermissionsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("kpiPermissionsHelper");
        return null;
    }

    public final void setKpiPermissionsHelper(IKPIPermissionsHelper iKPIPermissionsHelper) {
        Intrinsics.checkNotNullParameter(iKPIPermissionsHelper, "<set-?>");
        this.kpiPermissionsHelper = iKPIPermissionsHelper;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final IHRPayrollManagementService getHrPayrollService() {
        return (IHRPayrollManagementService) this.hrPayrollService.getValue();
    }

    static final HRPayrollManagementService hrPayrollService_delegate$lambda$0(MainLayoutViewController mainLayoutViewController) {
        HRPayrollManagementApiProvider payrollApiProvider = mainLayoutViewController.getPayrollApiProvider();
        int i = mainLayoutViewController.getAppViewModel().getRepairer().id;
        int workerId = mainLayoutViewController.getAppViewModel().getWorkerId();
        IAnalyticsService analyticsService = mainLayoutViewController.analyticsService;
        Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
        return new HRPayrollManagementService(payrollApiProvider, i, workerId, analyticsService, mainLayoutViewController.getUserSettingsService(), mainLayoutViewController.getAssetManager());
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onBackPressed() {
        if (!getDrawerLayout().isDrawerVisible(3)) {
            ViewController<?> viewController = this.centerViewController;
            ActivityViewController activityViewController = viewController instanceof ActivityViewController ? (ActivityViewController) viewController : null;
            if (activityViewController != null) {
                return activityViewController.onBackPressed();
            }
            return false;
        }
        return super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ICorePayrollManagementService getCorePayrollService() {
        return (ICorePayrollManagementService) this.corePayrollService.getValue();
    }

    static final CorePayrollManagementService corePayrollService_delegate$lambda$0(MainLayoutViewController mainLayoutViewController) {
        return new CorePayrollManagementService(mainLayoutViewController.getCorePayrollApiProvider());
    }

    private final NavigationHubViewController getNavigationHubViewController() {
        return (NavigationHubViewController) this.navigationHubViewController.getValue();
    }

    static final NavigationHubViewController navigationHubViewController_delegate$lambda$0(MainActivity mainActivity, MainLayoutViewController mainLayoutViewController) {
        NavigationHubViewController navigationHubViewController = new NavigationHubViewController(mainActivity, new NavigationHubView(mainActivity, null, 0, 6, null), mainLayoutViewController, mainLayoutViewController, mainLayoutViewController);
        mainLayoutViewController.addViewController(navigationHubViewController);
        return navigationHubViewController;
    }

    private final HomeViewController getHomeViewController() {
        return (HomeViewController) this.homeViewController.getValue();
    }

    static final HomeViewController homeViewController_delegate$lambda$0(MainActivity mainActivity, MainLayoutViewController mainLayoutViewController) {
        HomeView homeView = new HomeView(mainActivity, null, 0, 6, null);
        INavigationController iNavigationControllerRequireNavigator = mainLayoutViewController.requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        HomeViewController homeViewController = new HomeViewController(mainActivity, homeView, iNavigationControllerRequireNavigator, mainLayoutViewController, mainLayoutViewController, mainLayoutViewController.getCoroutineContext());
        mainLayoutViewController.addViewController(homeViewController);
        return homeViewController;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlideMenuController, com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.framework.ui.android.ViewController
    protected void run() throws IOException {
        super.run();
        initDrawers();
        addViewController(this.loadingVC);
    }

    @Override // com.cccis.cccone.views.main.navigation.RootNavigator
    public void navTo(NavigationTarget navigationTarget) {
        Intrinsics.checkNotNullParameter(navigationTarget, "navigationTarget");
        switch (WhenMappings.$EnumSwitchMapping$0[navigationTarget.ordinal()]) {
            case 1:
                showKpiActivity();
                return;
            case 2:
                showFastIdActivity();
                return;
            case 3:
                showScanActivity();
                return;
            case 4:
                showSettingsActivity();
                return;
            case 5:
                navToHome();
                return;
            case 6:
                navToDiagnostics(null);
                return;
            case 7:
                showCarwise();
                return;
            case 8:
                navToAccount(null);
                return;
            case 9:
                navToMyPay(null);
                return;
            case 10:
                navToInvoices();
                return;
            case 11:
                showQuickNavEditBottomSheet();
                return;
            case 12:
                showHelp();
                return;
            case 13:
                showSubmitFeedbackActivity();
                return;
            case 14:
                showLegalActivity();
                return;
            case 15:
                logout(false);
                return;
            case 16:
                showErrorLog();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void showFastIdActivity() {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        FastIdViewController fastIdViewController = new FastIdViewController((BaseActivity) activity);
        fastIdViewController.execute();
        fastIdViewController.dispose();
    }

    private final void showScanActivity() {
        UINavigator subsequentTransitions = getUiNavigator().setNextUI(VinScannerActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_bottom).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom);
        Bundle bundle = new Bundle();
        bundle.putInt(VinScannerActivity.modeKey, VinScannerMode.CheckIn.ordinal());
        subsequentTransitions.showNextUI(bundle);
    }

    private final void showKpiActivity() {
        tryCloseNavDrawer();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10891(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$showKpiActivity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$showKpiActivity$1", f = "MainLayoutViewController.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, nl = {253}, s = {}, v = 2)
    static final class C10891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10891(Continuation<? super C10891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new C10891(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (MainLayoutViewController.this.checkKpiPermissionsValid()) {
                MainLayoutViewController.this.getUiNavigator().setNextUI(KpiActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_bottom).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom).showNextUI();
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean checkKpiPermissionsValid() {
        PermissionsErrorText permissionsErrorTextNoPermissionsMessage = getKpiPermissionsHelper().noPermissionsMessage();
        if (permissionsErrorTextNoPermissionsMessage == null) {
            return true;
        }
        this.appDialog.displayOkAlert(permissionsErrorTextNoPermissionsMessage.getMessage(), permissionsErrorTextNoPermissionsMessage.getTitle(), (DialogInterface.OnClickListener) null);
        return false;
    }

    private final void navToHome() {
        if (!(this.centerViewController instanceof HomeViewController)) {
            replaceCenterViewController(getHomeViewController());
        }
        tryCloseNavDrawer();
    }

    private final void navToDiagnostics(Bundle savedState) {
        if (getNetworkConnectivityService().isDeviceOnline()) {
            this.isDeviceOnline = true;
            if (!(this.centerViewController instanceof DiagnosticViewController)) {
                if (this.diagnosticViewController == null) {
                    DiagnosticViewController diagnosticViewControllerCreateDiagnosticViewController = createDiagnosticViewController(savedState);
                    this.diagnosticViewController = diagnosticViewControllerCreateDiagnosticViewController;
                    Intrinsics.checkNotNull(diagnosticViewControllerCreateDiagnosticViewController);
                    addViewController(diagnosticViewControllerCreateDiagnosticViewController);
                }
                DiagnosticViewController diagnosticViewController = this.diagnosticViewController;
                Intrinsics.checkNotNull(diagnosticViewController);
                replaceCenterViewController(diagnosticViewController);
            }
        }
        tryCloseNavDrawer();
        showOfflinePrompt();
    }

    @Subscribe
    public final void navigateToMyExternal(NavigateToMyAccountEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        navToAccount(null);
    }

    private final void navToAccount(Bundle savedState) {
        if (getNetworkConnectivityService().isDeviceOnline()) {
            this.isDeviceOnline = true;
            if (!(this.centerViewController instanceof MyAccountViewController)) {
                if (this.myAccountViewController == null) {
                    MyAccountViewController myAccountViewControllerCreateMyAccountViewController = createMyAccountViewController(savedState);
                    this.myAccountViewController = myAccountViewControllerCreateMyAccountViewController;
                    Intrinsics.checkNotNull(myAccountViewControllerCreateMyAccountViewController);
                    addViewController(myAccountViewControllerCreateMyAccountViewController);
                }
                MyAccountViewController myAccountViewController = this.myAccountViewController;
                Intrinsics.checkNotNull(myAccountViewController);
                replaceCenterViewController(myAccountViewController);
                MyAccountViewController myAccountViewController2 = this.myAccountViewController;
                Intrinsics.checkNotNull(myAccountViewController2);
                MyAccountViewController.launchMyAccount$default(myAccountViewController2, false, false, 3, null);
            }
        }
        tryCloseNavDrawer();
        showOfflinePrompt();
    }

    private final void navToMyPay(Bundle savedState) {
        if (getNetworkConnectivityService().isDeviceOnline()) {
            this.isDeviceOnline = true;
            loadMyPayDashboard$default(this, savedState, false, 2, null);
        }
        tryCloseNavDrawer();
        showOfflinePrompt();
    }

    private final void navToInvoices() {
        if (!(this.centerViewController instanceof InvoicesViewController)) {
            if (this.invoicesViewController == null) {
                InvoicesViewController invoicesViewControllerCreateInvoicesViewController = createInvoicesViewController();
                this.invoicesViewController = invoicesViewControllerCreateInvoicesViewController;
                Intrinsics.checkNotNull(invoicesViewControllerCreateInvoicesViewController);
                addViewController(invoicesViewControllerCreateInvoicesViewController);
            }
            InvoicesViewController invoicesViewController = this.invoicesViewController;
            Intrinsics.checkNotNull(invoicesViewController);
            replaceCenterViewController(invoicesViewController);
        }
        tryCloseNavDrawer();
    }

    static /* synthetic */ void loadMyPayDashboard$default(MainLayoutViewController mainLayoutViewController, Bundle bundle, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        mainLayoutViewController.loadMyPayDashboard(bundle, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadMyPayDashboard(Bundle savedState, boolean retry) {
        this.loadingVC.show();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "paywf";
        if (getPermissionUtil().isPayWFAvailable() && getPermissionUtil().isHRPayAvailable()) {
            objectRef.element = "both";
        } else if (getPermissionUtil().isHRPayAvailable()) {
            objectRef.element = "hrpay";
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(savedState, objectRef, retry, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$loadMyPayDashboard$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$loadMyPayDashboard$1", f = "MainLayoutViewController.kt", i = {1, 2, 2, 3, 3, 3, 3, 3}, l = {362, 369, 373, 390}, m = "invokeSuspend", n = {"corePayrollResponse", "corePayrollResponse", "hrPayrollResponse", "corePayrollResponse", "hrPayrollResponse", "exceptions", "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-MainLayoutViewController$loadMyPayDashboard$1$1"}, nl = {368, 373, 376, 391}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$5", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $analyticLabel;
        final /* synthetic */ boolean $retry;
        final /* synthetic */ Bundle $savedState;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Bundle bundle, Ref.ObjectRef<String> objectRef, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$savedState = bundle;
            this.$analyticLabel = objectRef;
            this.$retry = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new AnonymousClass1(this.$savedState, this.$analyticLabel, this.$retry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[Catch: all -> 0x0189, Exception -> 0x018b, Merged into TryCatch #1 {all -> 0x0189, Exception -> 0x018b, blocks: (B:9:0x0032, B:48:0x016d, B:53:0x018c, B:14:0x0047, B:37:0x00fb, B:39:0x0104, B:41:0x010e, B:43:0x0116, B:44:0x0133, B:17:0x0052, B:33:0x00d1, B:18:0x0059, B:26:0x0096, B:28:0x009a, B:30:0x00a6, B:21:0x0062, B:23:0x006e), top: B:59:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d1 A[Catch: all -> 0x0189, Exception -> 0x018b, Merged into TryCatch #1 {all -> 0x0189, Exception -> 0x018b, blocks: (B:9:0x0032, B:48:0x016d, B:53:0x018c, B:14:0x0047, B:37:0x00fb, B:39:0x0104, B:41:0x010e, B:43:0x0116, B:44:0x0133, B:17:0x0052, B:33:0x00d1, B:18:0x0059, B:26:0x0096, B:28:0x009a, B:30:0x00a6, B:21:0x0062, B:23:0x006e), top: B:59:0x0010 }, PHI: r2 r5
  0x00d1: PHI (r2v15 com.cccis.cccone.domainobjects.payroll.GetMyPayResponse) = 
  (r2v12 com.cccis.cccone.domainobjects.payroll.GetMyPayResponse)
  (r2v33 com.cccis.cccone.domainobjects.payroll.GetMyPayResponse)
 binds: [B:31:0x00cd, B:17:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00d1: PHI (r5v6 java.lang.Object) = (r5v5 java.lang.Object), (r5v13 java.lang.Object) binds: [B:31:0x00cd, B:17:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:38:0x0101  */
        /* JADX WARN: Code duplicated, block: B:41:0x010e A[Catch: all -> 0x0189, Exception -> 0x018b, Merged into TryCatch #1 {all -> 0x0189, Exception -> 0x018b, blocks: (B:9:0x0032, B:48:0x016d, B:53:0x018c, B:14:0x0047, B:37:0x00fb, B:39:0x0104, B:41:0x010e, B:43:0x0116, B:44:0x0133, B:17:0x0052, B:33:0x00d1, B:18:0x0059, B:26:0x0096, B:28:0x009a, B:30:0x00a6, B:21:0x0062, B:23:0x006e), top: B:59:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x0116 A[Catch: all -> 0x0189, Exception -> 0x018b, Merged into TryCatch #1 {all -> 0x0189, Exception -> 0x018b, blocks: (B:9:0x0032, B:48:0x016d, B:53:0x018c, B:14:0x0047, B:37:0x00fb, B:39:0x0104, B:41:0x010e, B:43:0x0116, B:44:0x0133, B:17:0x0052, B:33:0x00d1, B:18:0x0059, B:26:0x0096, B:28:0x009a, B:30:0x00a6, B:21:0x0062, B:23:0x006e), top: B:59:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x016a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GetMyPayResponse getMyPayResponse;
            Object employeePayrollInfo;
            GetMyPayResponse getMyPayResponse2;
            HREmployeePayrollResponse hREmployeePayrollResponse;
            List list;
            Object employeePayrollInfo2;
            HREmployeePayrollResponse hREmployeePayrollResponse2;
            Object employeeExceptions;
            GetMyPayResponse getMyPayResponse3;
            HREmployeePayrollResponse hREmployeePayrollResponse3;
            MyPayDashboardViewController myPayDashboardViewController;
            MainLayoutViewController mainLayoutViewController;
            Ref.ObjectRef<String> objectRef;
            MyPayDashboardViewModel viewModel;
            MyPayDashboardViewController myPayDashboardViewController2;
            MainLayoutViewController mainLayoutViewController2;
            Ref.ObjectRef<String> objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (MainLayoutViewController.this.getPermissionUtil().isPayWFAvailable()) {
                        this.label = 1;
                        employeePayrollInfo = MainLayoutViewController.this.getCorePayrollService().getEmployeePayrollInfo(MainLayoutViewController.this.getAppViewModel().getWorkerId(), (int) MainLayoutViewController.this.getAppViewModel().getUserId(), this);
                        if (employeePayrollInfo == coroutine_suspended) {
                        }
                    } else {
                        getMyPayResponse = null;
                        if (MainLayoutViewController.this.getPermissionUtil().isHRPayAvailable()) {
                            getMyPayResponse2 = getMyPayResponse;
                            hREmployeePayrollResponse = null;
                            list = null;
                            if (!(MainLayoutViewController.this.centerViewController instanceof MyPayDashboardViewController)) {
                                if (MainLayoutViewController.this.myPayDashboardViewController == null) {
                                    MainLayoutViewController mainLayoutViewController3 = MainLayoutViewController.this;
                                    mainLayoutViewController3.myPayDashboardViewController = mainLayoutViewController3.createMyPayViewController(this.$savedState, hREmployeePayrollResponse, getMyPayResponse2, list, mainLayoutViewController3.getAppViewModel());
                                    MainLayoutViewController mainLayoutViewController4 = MainLayoutViewController.this;
                                    MyPayDashboardViewController myPayDashboardViewController3 = mainLayoutViewController4.myPayDashboardViewController;
                                    Intrinsics.checkNotNull(myPayDashboardViewController3);
                                    mainLayoutViewController4.addViewController(myPayDashboardViewController3);
                                }
                                myPayDashboardViewController = MainLayoutViewController.this.myPayDashboardViewController;
                                Intrinsics.checkNotNull(myPayDashboardViewController);
                                mainLayoutViewController = MainLayoutViewController.this;
                                objectRef = this.$analyticLabel;
                                myPayDashboardViewController.execute();
                                viewModel = myPayDashboardViewController.getViewModel();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(getMyPayResponse2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(hREmployeePayrollResponse);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$3 = mainLayoutViewController;
                                this.L$4 = objectRef;
                                this.L$5 = myPayDashboardViewController;
                                this.I$0 = 0;
                                this.label = 4;
                                if (viewModel.initialize(this) != coroutine_suspended) {
                                    myPayDashboardViewController2 = myPayDashboardViewController;
                                    mainLayoutViewController2 = mainLayoutViewController;
                                    objectRef2 = objectRef;
                                    mainLayoutViewController2.replaceCenterViewController(myPayDashboardViewController2);
                                    mainLayoutViewController2.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_LOADED, objectRef2.element);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        this.L$0 = getMyPayResponse;
                        this.label = 2;
                        employeePayrollInfo2 = MainLayoutViewController.this.getHrPayrollService().getEmployeePayrollInfo(MainLayoutViewController.this.getAppViewModel().getWorkerId(), MainLayoutViewController.this.getAppViewModel().getRepairer().id, this);
                        if (employeePayrollInfo2 == coroutine_suspended) {
                            hREmployeePayrollResponse2 = (HREmployeePayrollResponse) employeePayrollInfo2;
                            this.L$0 = getMyPayResponse;
                            this.L$1 = hREmployeePayrollResponse2;
                            this.label = 3;
                            employeeExceptions = MainLayoutViewController.this.getHrPayrollService().getEmployeeExceptions(MainLayoutViewController.this.getAppViewModel().getRepairer().id, this);
                            if (employeeExceptions != coroutine_suspended) {
                                getMyPayResponse3 = getMyPayResponse;
                                hREmployeePayrollResponse3 = hREmployeePayrollResponse2;
                                hREmployeePayrollResponse = hREmployeePayrollResponse3;
                                getMyPayResponse2 = getMyPayResponse3;
                                list = (List) employeeExceptions;
                                if (!(MainLayoutViewController.this.centerViewController instanceof MyPayDashboardViewController)) {
                                    if (MainLayoutViewController.this.myPayDashboardViewController == null) {
                                        MainLayoutViewController mainLayoutViewController5 = MainLayoutViewController.this;
                                        mainLayoutViewController5.myPayDashboardViewController = mainLayoutViewController5.createMyPayViewController(this.$savedState, hREmployeePayrollResponse, getMyPayResponse2, list, mainLayoutViewController5.getAppViewModel());
                                        MainLayoutViewController mainLayoutViewController6 = MainLayoutViewController.this;
                                        MyPayDashboardViewController myPayDashboardViewController4 = mainLayoutViewController6.myPayDashboardViewController;
                                        Intrinsics.checkNotNull(myPayDashboardViewController4);
                                        mainLayoutViewController6.addViewController(myPayDashboardViewController4);
                                    }
                                    myPayDashboardViewController = MainLayoutViewController.this.myPayDashboardViewController;
                                    Intrinsics.checkNotNull(myPayDashboardViewController);
                                    mainLayoutViewController = MainLayoutViewController.this;
                                    objectRef = this.$analyticLabel;
                                    myPayDashboardViewController.execute();
                                    viewModel = myPayDashboardViewController.getViewModel();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(getMyPayResponse2);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(hREmployeePayrollResponse);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$3 = mainLayoutViewController;
                                    this.L$4 = objectRef;
                                    this.L$5 = myPayDashboardViewController;
                                    this.I$0 = 0;
                                    this.label = 4;
                                    if (viewModel.initialize(this) != coroutine_suspended) {
                                        myPayDashboardViewController2 = myPayDashboardViewController;
                                        mainLayoutViewController2 = mainLayoutViewController;
                                        objectRef2 = objectRef;
                                        mainLayoutViewController2.replaceCenterViewController(myPayDashboardViewController2);
                                        mainLayoutViewController2.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_LOADED, objectRef2.element);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    employeePayrollInfo = obj;
                } else {
                    if (i == 2) {
                        getMyPayResponse = (GetMyPayResponse) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        employeePayrollInfo2 = obj;
                        hREmployeePayrollResponse2 = (HREmployeePayrollResponse) employeePayrollInfo2;
                        this.L$0 = getMyPayResponse;
                        this.L$1 = hREmployeePayrollResponse2;
                        this.label = 3;
                        employeeExceptions = MainLayoutViewController.this.getHrPayrollService().getEmployeeExceptions(MainLayoutViewController.this.getAppViewModel().getRepairer().id, this);
                        if (employeeExceptions != coroutine_suspended) {
                            getMyPayResponse3 = getMyPayResponse;
                            hREmployeePayrollResponse3 = hREmployeePayrollResponse2;
                            hREmployeePayrollResponse = hREmployeePayrollResponse3;
                            getMyPayResponse2 = getMyPayResponse3;
                            list = (List) employeeExceptions;
                            if (!(MainLayoutViewController.this.centerViewController instanceof MyPayDashboardViewController)) {
                                if (MainLayoutViewController.this.myPayDashboardViewController == null) {
                                    MainLayoutViewController mainLayoutViewController7 = MainLayoutViewController.this;
                                    mainLayoutViewController7.myPayDashboardViewController = mainLayoutViewController7.createMyPayViewController(this.$savedState, hREmployeePayrollResponse, getMyPayResponse2, list, mainLayoutViewController7.getAppViewModel());
                                    MainLayoutViewController mainLayoutViewController8 = MainLayoutViewController.this;
                                    MyPayDashboardViewController myPayDashboardViewController5 = mainLayoutViewController8.myPayDashboardViewController;
                                    Intrinsics.checkNotNull(myPayDashboardViewController5);
                                    mainLayoutViewController8.addViewController(myPayDashboardViewController5);
                                }
                                myPayDashboardViewController = MainLayoutViewController.this.myPayDashboardViewController;
                                Intrinsics.checkNotNull(myPayDashboardViewController);
                                mainLayoutViewController = MainLayoutViewController.this;
                                objectRef = this.$analyticLabel;
                                myPayDashboardViewController.execute();
                                viewModel = myPayDashboardViewController.getViewModel();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(getMyPayResponse2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(hREmployeePayrollResponse);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$3 = mainLayoutViewController;
                                this.L$4 = objectRef;
                                this.L$5 = myPayDashboardViewController;
                                this.I$0 = 0;
                                this.label = 4;
                                if (viewModel.initialize(this) != coroutine_suspended) {
                                    myPayDashboardViewController2 = myPayDashboardViewController;
                                    mainLayoutViewController2 = mainLayoutViewController;
                                    objectRef2 = objectRef;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                    if (i == 3) {
                        hREmployeePayrollResponse3 = (HREmployeePayrollResponse) this.L$1;
                        getMyPayResponse3 = (GetMyPayResponse) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        employeeExceptions = obj;
                        hREmployeePayrollResponse = hREmployeePayrollResponse3;
                        getMyPayResponse2 = getMyPayResponse3;
                        list = (List) employeeExceptions;
                        if (!(MainLayoutViewController.this.centerViewController instanceof MyPayDashboardViewController)) {
                            if (MainLayoutViewController.this.myPayDashboardViewController == null) {
                                MainLayoutViewController mainLayoutViewController9 = MainLayoutViewController.this;
                                mainLayoutViewController9.myPayDashboardViewController = mainLayoutViewController9.createMyPayViewController(this.$savedState, hREmployeePayrollResponse, getMyPayResponse2, list, mainLayoutViewController9.getAppViewModel());
                                MainLayoutViewController mainLayoutViewController10 = MainLayoutViewController.this;
                                MyPayDashboardViewController myPayDashboardViewController6 = mainLayoutViewController10.myPayDashboardViewController;
                                Intrinsics.checkNotNull(myPayDashboardViewController6);
                                mainLayoutViewController10.addViewController(myPayDashboardViewController6);
                            }
                            myPayDashboardViewController = MainLayoutViewController.this.myPayDashboardViewController;
                            Intrinsics.checkNotNull(myPayDashboardViewController);
                            mainLayoutViewController = MainLayoutViewController.this;
                            objectRef = this.$analyticLabel;
                            myPayDashboardViewController.execute();
                            viewModel = myPayDashboardViewController.getViewModel();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(getMyPayResponse2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(hREmployeePayrollResponse);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$3 = mainLayoutViewController;
                            this.L$4 = objectRef;
                            this.L$5 = myPayDashboardViewController;
                            this.I$0 = 0;
                            this.label = 4;
                            if (viewModel.initialize(this) != coroutine_suspended) {
                                myPayDashboardViewController2 = myPayDashboardViewController;
                                mainLayoutViewController2 = mainLayoutViewController;
                                objectRef2 = objectRef;
                            }
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    myPayDashboardViewController2 = (MyPayDashboardViewController) this.L$5;
                    objectRef2 = (Ref.ObjectRef) this.L$4;
                    mainLayoutViewController2 = (MainLayoutViewController) this.L$3;
                    ResultKt.throwOnFailure(obj);
                }
                mainLayoutViewController2.replaceCenterViewController(myPayDashboardViewController2);
                mainLayoutViewController2.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_LOADED, objectRef2.element);
                return Unit.INSTANCE;
                getMyPayResponse = (GetMyPayResponse) employeePayrollInfo;
                if (MainLayoutViewController.this.getPermissionUtil().isHRPayAvailable()) {
                    getMyPayResponse2 = getMyPayResponse;
                    hREmployeePayrollResponse = null;
                    list = null;
                    if (!(MainLayoutViewController.this.centerViewController instanceof MyPayDashboardViewController)) {
                        if (MainLayoutViewController.this.myPayDashboardViewController == null) {
                            MainLayoutViewController mainLayoutViewController11 = MainLayoutViewController.this;
                            mainLayoutViewController11.myPayDashboardViewController = mainLayoutViewController11.createMyPayViewController(this.$savedState, hREmployeePayrollResponse, getMyPayResponse2, list, mainLayoutViewController11.getAppViewModel());
                            MainLayoutViewController mainLayoutViewController12 = MainLayoutViewController.this;
                            MyPayDashboardViewController myPayDashboardViewController7 = mainLayoutViewController12.myPayDashboardViewController;
                            Intrinsics.checkNotNull(myPayDashboardViewController7);
                            mainLayoutViewController12.addViewController(myPayDashboardViewController7);
                        }
                        myPayDashboardViewController = MainLayoutViewController.this.myPayDashboardViewController;
                        Intrinsics.checkNotNull(myPayDashboardViewController);
                        mainLayoutViewController = MainLayoutViewController.this;
                        objectRef = this.$analyticLabel;
                        myPayDashboardViewController.execute();
                        viewModel = myPayDashboardViewController.getViewModel();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(getMyPayResponse2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(hREmployeePayrollResponse);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$3 = mainLayoutViewController;
                        this.L$4 = objectRef;
                        this.L$5 = myPayDashboardViewController;
                        this.I$0 = 0;
                        this.label = 4;
                        if (viewModel.initialize(this) != coroutine_suspended) {
                            myPayDashboardViewController2 = myPayDashboardViewController;
                            mainLayoutViewController2 = mainLayoutViewController;
                            objectRef2 = objectRef;
                            mainLayoutViewController2.replaceCenterViewController(myPayDashboardViewController2);
                            mainLayoutViewController2.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_LOADED, objectRef2.element);
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.L$0 = getMyPayResponse;
                this.label = 2;
                employeePayrollInfo2 = MainLayoutViewController.this.getHrPayrollService().getEmployeePayrollInfo(MainLayoutViewController.this.getAppViewModel().getWorkerId(), MainLayoutViewController.this.getAppViewModel().getRepairer().id, this);
                if (employeePayrollInfo2 == coroutine_suspended) {
                    hREmployeePayrollResponse2 = (HREmployeePayrollResponse) employeePayrollInfo2;
                    this.L$0 = getMyPayResponse;
                    this.L$1 = hREmployeePayrollResponse2;
                    this.label = 3;
                    employeeExceptions = MainLayoutViewController.this.getHrPayrollService().getEmployeeExceptions(MainLayoutViewController.this.getAppViewModel().getRepairer().id, this);
                    if (employeeExceptions != coroutine_suspended) {
                        getMyPayResponse3 = getMyPayResponse;
                        hREmployeePayrollResponse3 = hREmployeePayrollResponse2;
                        hREmployeePayrollResponse = hREmployeePayrollResponse3;
                        getMyPayResponse2 = getMyPayResponse3;
                        list = (List) employeeExceptions;
                        if (!(MainLayoutViewController.this.centerViewController instanceof MyPayDashboardViewController)) {
                            if (MainLayoutViewController.this.myPayDashboardViewController == null) {
                                MainLayoutViewController mainLayoutViewController13 = MainLayoutViewController.this;
                                mainLayoutViewController13.myPayDashboardViewController = mainLayoutViewController13.createMyPayViewController(this.$savedState, hREmployeePayrollResponse, getMyPayResponse2, list, mainLayoutViewController13.getAppViewModel());
                                MainLayoutViewController mainLayoutViewController14 = MainLayoutViewController.this;
                                MyPayDashboardViewController myPayDashboardViewController8 = mainLayoutViewController14.myPayDashboardViewController;
                                Intrinsics.checkNotNull(myPayDashboardViewController8);
                                mainLayoutViewController14.addViewController(myPayDashboardViewController8);
                            }
                            myPayDashboardViewController = MainLayoutViewController.this.myPayDashboardViewController;
                            Intrinsics.checkNotNull(myPayDashboardViewController);
                            mainLayoutViewController = MainLayoutViewController.this;
                            objectRef = this.$analyticLabel;
                            myPayDashboardViewController.execute();
                            viewModel = myPayDashboardViewController.getViewModel();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(getMyPayResponse2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(hREmployeePayrollResponse);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$3 = mainLayoutViewController;
                            this.L$4 = objectRef;
                            this.L$5 = myPayDashboardViewController;
                            this.I$0 = 0;
                            this.label = 4;
                            if (viewModel.initialize(this) != coroutine_suspended) {
                                myPayDashboardViewController2 = myPayDashboardViewController;
                                mainLayoutViewController2 = mainLayoutViewController;
                                objectRef2 = objectRef;
                                mainLayoutViewController2.replaceCenterViewController(myPayDashboardViewController2);
                                mainLayoutViewController2.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_LOADED, objectRef2.element);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (Exception e) {
                MainLayoutViewController.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_PAY, this.$analyticLabel.element);
                final boolean z = this.$retry;
                final MainLayoutViewController mainLayoutViewController15 = MainLayoutViewController.this;
                final Bundle bundle = this.$savedState;
                MainLayoutViewController.this.appDialog.displayError(e, "Failed to load data", "My Pay error", new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$loadMyPayDashboard$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        MainLayoutViewController.AnonymousClass1.invokeSuspend$lambda$1(e, z, mainLayoutViewController15, bundle, dialogInterface);
                    }
                });
            } finally {
                LoadingViewController.hide$default(MainLayoutViewController.this.loadingVC, false, null, 3, null);
            }
        }

        static final void invokeSuspend$lambda$1(Exception exc, boolean z, MainLayoutViewController mainLayoutViewController, Bundle bundle, DialogInterface dialogInterface) {
            if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc) && z) {
                mainLayoutViewController.loadMyPayDashboard(bundle, false);
            }
        }
    }

    private final void showQuickNavEditBottomSheet() {
        TActivity tactivity = this.activity;
        Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type com.cccis.cccone.views.main.MainActivity");
        final ComposeView composeView = new ComposeView((MainActivity) tactivity, null, 0, 6, null);
        final QuickNavEditViewModel quickNavEditViewModelCreate = QuickNavEditViewModel.INSTANCE.create(getUserSettingsService(), getPermissionUtil());
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(987728949, true, new Function2() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainLayoutViewController.showQuickNavEditBottomSheet$lambda$0(quickNavEditViewModelCreate, this, composeView, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        ViewGroup viewGroup = (ViewGroup) ((BaseActivity) this.activity).findViewById(android.R.id.content);
        if (viewGroup != null) {
            viewGroup.addView(composeView);
        }
    }

    static final Unit showQuickNavEditBottomSheet$lambda$0(final QuickNavEditViewModel quickNavEditViewModel, final MainLayoutViewController mainLayoutViewController, final ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C414@15840L226,414@15808L258:MainLayoutViewController.kt#14ecru");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(987728949, i, -1, "com.cccis.cccone.views.main.MainLayoutViewController.showQuickNavEditBottomSheet.<anonymous> (MainLayoutViewController.kt:414)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 19749079, "CC(remember):MainLayoutViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(mainLayoutViewController) | composer.changedInstance(composeView) | composer.changedInstance(quickNavEditViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.main.MainLayoutViewController$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainLayoutViewController.showQuickNavEditBottomSheet$lambda$0$0$0(this.f$0, quickNavEditViewModel, composeView);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            QuickNavEditViewKt.QuickNavEditView(quickNavEditViewModel, (Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showQuickNavEditBottomSheet$lambda$0$0$0(MainLayoutViewController mainLayoutViewController, QuickNavEditViewModel quickNavEditViewModel, ComposeView composeView) {
        ViewGroup viewGroup = (ViewGroup) ((BaseActivity) mainLayoutViewController.activity).findViewById(android.R.id.content);
        if (viewGroup != null) {
            viewGroup.removeView(composeView);
        }
        mainLayoutViewController.saveSettingsDelegate.onItemsUpdated(quickNavEditViewModel.getSettings());
        mainLayoutViewController.reloadHomeQuickNav();
        return Unit.INSTANCE;
    }

    private final void reloadHomeQuickNav() {
        getHomeViewController().refreshQuickNavView();
    }

    private final void showSettingsActivity() {
        tryCloseNavDrawer();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10911(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$showSettingsActivity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$showSettingsActivity$1", f = "MainLayoutViewController.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, nl = {446}, s = {}, v = 2)
    static final class C10911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10911(Continuation<? super C10911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new C10911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MainLayoutViewController.this.getUiNavigator().setNextUI(SettingsActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_right).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_right).showNextUI();
            return Unit.INSTANCE;
        }
    }

    private final void showSubmitFeedbackActivity() {
        tryCloseNavDrawer();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10921(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$showSubmitFeedbackActivity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$showSubmitFeedbackActivity$1", f = "MainLayoutViewController.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, nl = {459}, s = {}, v = 2)
    static final class C10921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10921(Continuation<? super C10921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new C10921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FeedbackExtensionsKt.startSubmitFeedbackActivity(MainLayoutViewController.this.getUiNavigator());
            return Unit.INSTANCE;
        }
    }

    private final void showLegalActivity() {
        tryCloseNavDrawer();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10901(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$showLegalActivity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$showLegalActivity$1", f = "MainLayoutViewController.kt", i = {}, l = {467}, m = "invokeSuspend", n = {}, nl = {469}, s = {}, v = 2)
    static final class C10901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10901(Continuation<? super C10901> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new C10901(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MainLayoutViewController.this.getUiNavigator().setNextUI(LegalActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_bottom).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom).showNextUI();
            return Unit.INSTANCE;
        }
    }

    private final void showCarwise() {
        tryCloseNavDrawer();
        BaseActivity baseActivity = (BaseActivity) this.activity;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(getNavigationHubViewModel().getCarwiseUrl()));
        baseActivity.startActivity(intent);
    }

    private final void showHelp() {
        tryCloseNavDrawer();
        BaseActivity baseActivity = (BaseActivity) this.activity;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(((BaseActivity) this.activity).getResources().getString(com.cccis.cccone.R.string.zendesk_url)));
        baseActivity.startActivity(intent);
    }

    private final void showErrorLog() {
        tryCloseNavDrawer();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10881(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$showErrorLog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$showErrorLog$1", f = "MainLayoutViewController.kt", i = {}, l = {TypedValues.PositionType.TYPE_TRANSITION_EASING}, m = "invokeSuspend", n = {}, nl = {TypedValues.PositionType.TYPE_PERCENT_WIDTH}, s = {}, v = 2)
    static final class C10881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10881(Continuation<? super C10881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new C10881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MainLayoutViewController.this.getUiNavigator().setNextUI(RFLogsActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_right).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_right).showNextUI();
            return Unit.INSTANCE;
        }
    }

    private final void initDrawers() {
        pushDrawerViewController(getNavigationHubViewController(), getHomeViewController(), null);
        getDrawerLayout().setDrawerLockMode(1);
    }

    private final boolean tryCloseNavDrawer() {
        if (!getDrawerLayout().isDrawerOpen(GravityCompat.START)) {
            return false;
        }
        closeDrawer(GravityCompat.START);
        return true;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlideMenuController, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerClosed(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        this.keyboardManager.hideKeyboard();
        getNavigationHubViewController().onDrawerLayoutClosed();
        super.onDrawerClosed(drawerView);
        lockDrawers();
        this.eventBus.post(new CloseDrawerEvent(GravityCompat.START));
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlideMenuController, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerOpened(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        this.keyboardManager.hideKeyboard();
        super.onDrawerOpened(drawerView);
        unlockDrawers();
        this.eventBus.post(new OpenDrawerEvent(drawerView, GravityCompat.START));
    }

    private final void showOfflinePrompt() {
        ApplicationDialog applicationDialog;
        if (!Intrinsics.areEqual((Object) this.isDeviceOnline, (Object) true) && (applicationDialog = this.appDialog) != null) {
            applicationDialog.displayError(new DeviceOfflineException(), "Device offline");
        }
        this.isDeviceOnline = null;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean(LEFT_DRAWER_STATE_KEY, getDrawerLayout().isDrawerOpen(GravityCompat.START));
        refreshOutBundle(outBundle);
        ViewController<?> viewController = this.centerViewController;
        DiagnosticViewController diagnosticViewController = viewController instanceof DiagnosticViewController ? (DiagnosticViewController) viewController : null;
        if (diagnosticViewController != null) {
            diagnosticViewController.onSaveInstanceState(outBundle);
        }
        ViewController<?> viewController2 = this.centerViewController;
        MyPayDashboardViewController myPayDashboardViewController = viewController2 instanceof MyPayDashboardViewController ? (MyPayDashboardViewController) viewController2 : null;
        if (myPayDashboardViewController != null) {
            myPayDashboardViewController.onSaveInstanceState(outBundle);
        }
        ViewController<?> viewController3 = this.centerViewController;
        MyAccountViewController myAccountViewController = viewController3 instanceof MyAccountViewController ? (MyAccountViewController) viewController3 : null;
        if (myAccountViewController != null) {
            myAccountViewController.onSaveInstanceState(outBundle);
        }
    }

    private final void refreshOutBundle(Bundle outBundle) {
        outBundle.putBoolean(DIAGNOSTIC_KEY, false);
        outBundle.putBoolean(MY_PAY_KEY, false);
        outBundle.putBoolean(MY_ACCOUNT_KEY, false);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            if (savedInstanceState.getBoolean(DIAGNOSTIC_KEY, false)) {
                navToDiagnostics(savedInstanceState);
            } else if (savedInstanceState.getBoolean(MY_PAY_KEY, false)) {
                navToMyPay(savedInstanceState);
            } else if (savedInstanceState.getBoolean(MY_ACCOUNT_KEY, false)) {
                navToAccount(savedInstanceState);
            }
            if (savedInstanceState.getBoolean(LEFT_DRAWER_STATE_KEY, false)) {
                getDrawerLayout().openDrawer(GravityCompat.START);
            }
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlideMenuController, com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (!getDrawerLayout().isDrawerVisible(3)) {
            ViewController<?> viewController = this.centerViewController;
            ActivityViewController activityViewController = viewController instanceof ActivityViewController ? (ActivityViewController) viewController : null;
            if (activityViewController != null) {
                activityViewController.onActivityResult(requestCode, resultCode, data);
                return;
            }
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    public final boolean isActiveAsCenter(ViewController<?> vc) {
        Intrinsics.checkNotNullParameter(vc, "vc");
        return this.centerViewController == vc;
    }

    @Subscribe
    public final void onForcedLogout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        logout(true);
    }

    private final void logout(boolean isForced) {
        if (!this.isLoggingOut) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10861(isForced, null), 3, null);
        } else {
            Tracer.traceWarning("Logout already in process, not attempting another logout.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$logout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$logout$1", f = "MainLayoutViewController.kt", i = {}, l = {616}, m = "invokeSuspend", n = {}, nl = {617}, s = {}, v = 2)
    static final class C10861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isForced;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10861(boolean z, Continuation<? super C10861> continuation) {
            super(2, continuation);
            this.$isForced = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainLayoutViewController.this.new C10861(this.$isForced, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (MainLayoutViewController.this.logoutAsync(this.$isForced, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.MainLayoutViewController$logoutAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.MainLayoutViewController$logoutAsync$2", f = "MainLayoutViewController.kt", i = {}, l = {622}, m = "invokeSuspend", n = {}, nl = {625}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isForced;
        int label;
        final /* synthetic */ MainLayoutViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, MainLayoutViewController mainLayoutViewController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isForced = z;
            this.this$0 = mainLayoutViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$isForced, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$isForced) {
                    this.label = 1;
                    if (this.this$0.remoteLogoutAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.localLogout(this.$isForced);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object logoutAsync(boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass2(z, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0097 A[Catch: all -> 0x00ef, Exception -> 0x00f1, SSOError -> 0x0118, TryCatch #3 {SSOError -> 0x0118, Exception -> 0x00f1, blocks: (B:15:0x0054, B:30:0x00bc, B:34:0x00c9, B:18:0x005c, B:24:0x008f, B:26:0x0097, B:27:0x009e, B:21:0x007c), top: B:60:0x002b, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bc A[Catch: all -> 0x00ef, Exception -> 0x00f1, SSOError -> 0x0118, PHI: r2 r14
  0x00bc: PHI (r2v10 ??) = (r2v15 ??), (r2v16 ??) binds: [B:28:0x00b8, B:15:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x00bc: PHI (r14v17 java.lang.Object) = (r14v16 java.lang.Object), (r14v1 java.lang.Object) binds: [B:28:0x00b8, B:15:0x0054] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {SSOError -> 0x0118, Exception -> 0x00f1, blocks: (B:15:0x0054, B:30:0x00bc, B:34:0x00c9, B:18:0x005c, B:24:0x008f, B:26:0x0097, B:27:0x009e, B:21:0x007c), top: B:60:0x002b, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00eb, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(300, r0) == r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0115, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(300, r0) == r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x014c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(300, r0) == r1) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remoteLogoutAsync(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.main.MainLayoutViewController.remoteLogoutAsync(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void localLogout(boolean isForced) {
        getPasscodeService().pinLogout(isForced);
        if (!isForced) {
            this.eventBus.post(UserLoggedOutEvent.INSTANCE);
        }
        BaseActivity baseActivity = (BaseActivity) this.activity;
        Intent intent = new Intent(this.activity, (Class<?>) AppStartupActivity.class);
        intent.putExtra(EventNames.EVENT_NAME_LOGOUT, true);
        intent.addFlags(335577088);
        baseActivity.startActivity(intent);
        ((BaseActivity) this.activity).overridePendingTransition(0, R.anim.hold);
        ((BaseActivity) this.activity).finishAfterTransition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyPayDashboardViewController createMyPayViewController(Bundle savedState, HREmployeePayrollResponse hrPayrollResponse, GetMyPayResponse corePayrollResponse, List<EmployeeOnboardStatus> exceptions, AppViewModel appViewModel) {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        INavigationController iNavigationControllerRequireNavigator = requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        return new MyPayDashboardViewController((BaseActivity) activity, iNavigationControllerRequireNavigator, this, this, getCoroutineContext(), savedState, appViewModel, hrPayrollResponse, corePayrollResponse, exceptions);
    }

    private final InvoicesViewController createInvoicesViewController() {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        INavigationController iNavigationControllerRequireNavigator = requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        return new InvoicesViewController((BaseActivity) activity, iNavigationControllerRequireNavigator, this, this);
    }

    private final MyAccountViewController createMyAccountViewController(Bundle savedState) {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        INavigationController iNavigationControllerRequireNavigator = requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        return new MyAccountViewController((BaseActivity) activity, iNavigationControllerRequireNavigator, this, this, getCoroutineContext(), savedState);
    }

    private final DiagnosticViewController createDiagnosticViewController(Bundle savedState) {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DiagnosticView diagnosticView = new DiagnosticView(context, null, 0, 6, null);
        INavigationController iNavigationControllerRequireNavigator = requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        return new DiagnosticViewController((BaseActivity) activity, diagnosticView, iNavigationControllerRequireNavigator, this, getCoroutineContext(), savedState);
    }
}
