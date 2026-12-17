package com.cccis.cccone.views.myPay.paySheet;

import android.R;
import android.content.DialogInterface;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.content.ContextCompat;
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
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.compose.NavController_ExtKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.payroll.CorePayrollManagementService;
import com.cccis.cccone.services.payroll.HRPayrollManagementService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.tools.BundleTooLargeHelper;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardContext;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayTrackingType;
import com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetAssignmentViewModel;
import com.cccis.cccone.views.myPay.paySheet.assignments.ViewPaysheetAssignmentActivityKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDropDownFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldType;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestLaborTypeViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ROSearchViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.RoSearchViewKt;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewKt;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetPayRequestsDto;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewKt;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModelKt;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewKt;
import com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: PaysheetActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010m\u001a\u00020bJ\u001a\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\u0014\u0010t\u001a\u0004\u0018\u00010s2\b\u0010u\u001a\u0004\u0018\u00010sH\u0016J\u0012\u0010v\u001a\u00020o2\b\u0010w\u001a\u0004\u0018\u00010xH\u0014J\u0010\u0010y\u001a\u00020o2\u0006\u0010z\u001a\u00020{H\u0002J\u0010\u0010|\u001a\u00020o2\u0006\u0010}\u001a\u00020~H\u0016J\u0016\u0010\u007f\u001a\u00020o2\f\b\u0002\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002J9\u0010\u0082\u0001\u001a\u00020o2\u000f\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00012\n\b\u0001\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u008a\u0001\u001a\u00020jH\u0002J%\u0010\u008b\u0001\u001a\u00030\u0087\u00012\u000f\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00012\b\u0010\u008c\u0001\u001a\u00030\u0089\u0001H\u0002J\u0013\u0010\u008d\u0001\u001a\u00020o2\b\u0010\u008e\u0001\u001a\u00030\u0085\u0001H\u0016J9\u0010\u008f\u0001\u001a\u00020o2\u000f\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00012\n\b\u0001\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u008a\u0001\u001a\u00020jH\u0016J7\u0010\u0090\u0001\u001a\u00020o2\u000f\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00012\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u008a\u0001\u001a\u00020jH\u0016J \u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0081\u00012\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0016J\t\u0010\u0096\u0001\u001a\u00020oH\u0014J\u0012\u0010\u0098\u0001\u001a\u00020o2\u0007\u0010\u0099\u0001\u001a\u00020xH\u0014J\u0011\u0010\u009a\u0001\u001a\u00020o2\u0006\u0010w\u001a\u00020xH\u0014R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010N\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010V\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR\u001b\u0010\\\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\b^\u0010_R\u000e\u0010a\u001a\u00020bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020dX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010hX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010i\u001a\u0004\u0018\u00010jX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0097\u0001\u001a\u00030\u0089\u0001X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u009b\u0001"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/PaysheetActivity;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerListener;", "<init>", "()V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "getFsCache", "()Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "setFsCache", "(Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;)V", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "getWorkfileService", "()Lcom/cccis/cccone/services/workfile/IWorkfileService;", "setWorkfileService", "(Lcom/cccis/cccone/services/workfile/IWorkfileService;)V", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "getCorePayrollMgmtApiProvider", "()Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "setCorePayrollMgmtApiProvider", "(Lcom/cccis/cccone/app/net/OneCoreApiProvider;)V", "payrollApiProvider", "Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "getPayrollApiProvider", "()Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "setPayrollApiProvider", "(Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;)V", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "getPermissionUtil", "()Lcom/cccis/cccone/permissions/PermissionUtil;", "setPermissionUtil", "(Lcom/cccis/cccone/permissions/PermissionUtil;)V", "paysheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "getPaysheetCache", "()Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "setPaysheetCache", "(Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;)V", "searchViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "getSearchViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "setSearchViewModel", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;)V", "quickSearchViewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "getQuickSearchViewModel", "()Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "setQuickSearchViewModel", "(Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "setPendoService", "(Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "paysheetContext", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetContext;", "createRequestLoadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "getCreateRequestLoadingView", "()Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "createRequestLoadingView$delegate", "Lkotlin/Lazy;", "viewModelFactory", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel$Factory;", "getViewModelFactory", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel$Factory;", "viewModelFactory$delegate", "dashboardViewModel", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "navHostController", "Landroidx/navigation/NavHostController;", "dashboardContext", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "bottomDialog", "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "currentFieldType", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", "savedPayRequests", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetPayRequestsDto;", "createViewModel", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "viewAssignment", "paysheetAssignmentViewModel", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "onNewPayRequestAdded", "newPayRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "viewPayRequest", "flatRateRowViewModel", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;", "showBottomSheet", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", LinkHeader.Parameters.Title, "", "value", "", "fieldType", "getSelectedIndex", "theText", "bottomSheetPickerItemSelected", "item", "onRequestTypeClicked", "onLaborTypeClicked", "getLaborAssignment", "roId", "", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "onDestroy", "paysheetRequestsSaveRestoreKey", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetActivity extends BaseActivity implements PayChangeRequestDelegate, BottomSheetPickerListener {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;

    @Inject
    public AttachmentService attachmentService;
    private CCCBottomSheetDialog bottomDialog;

    @Inject
    public OneCoreApiProvider corePayrollMgmtApiProvider;
    private PayChangeRequestFieldType currentFieldType;
    private MyPayDashboardContext dashboardContext;
    private MyPayDashboardViewModel dashboardViewModel;

    @Inject
    public SecureFileSystemCache<?> fsCache;
    private NavHostController navHostController;

    @Inject
    public HRPayrollManagementApiProvider payrollApiProvider;

    @Inject
    public PaysheetCache paysheetCache;

    @Inject
    public IAndroidPendoService pendoService;

    @Inject
    public PermissionUtil permissionUtil;

    @Inject
    public QuickSearchViewModel quickSearchViewModel;
    private PaysheetPayRequestsDto savedPayRequests;

    @Inject
    public WorkfileSearchViewModel searchViewModel;

    @Inject
    public UserSettingsService settingsService;

    @Inject
    public IWorkfileService workfileService;
    private final PaysheetContext paysheetContext = new PaysheetContext(null, null, null, new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PaysheetActivity.paysheetContext$lambda$0(this.f$0, (PaysheetAssignmentViewModel) obj);
        }
    }, new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PaysheetActivity.paysheetContext$lambda$1(this.f$0, (PaysheetFlatRateRowViewModel) obj);
        }
    }, 7, null);

    /* JADX INFO: renamed from: createRequestLoadingView$delegate, reason: from kotlin metadata */
    private final Lazy createRequestLoadingView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LoadingViewController.INSTANCE.create(this.f$0, "Creating Pay Request...");
        }
    });

    /* JADX INFO: renamed from: viewModelFactory$delegate, reason: from kotlin metadata */
    private final Lazy viewModelFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaysheetActivity.viewModelFactory_delegate$lambda$0(this.f$0);
        }
    });
    private final String paysheetRequestsSaveRestoreKey = "paysheetRequestsSaveRestoreKey";

    /* JADX INFO: compiled from: PaysheetActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PayChangeRequestFieldType.values().length];
            try {
                iArr[PayChangeRequestFieldType.REQUEST_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayChangeRequestFieldType.LABOR_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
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

    public final WorkfileSearchViewModel getSearchViewModel() {
        WorkfileSearchViewModel workfileSearchViewModel = this.searchViewModel;
        if (workfileSearchViewModel != null) {
            return workfileSearchViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
        return null;
    }

    public final void setSearchViewModel(WorkfileSearchViewModel workfileSearchViewModel) {
        Intrinsics.checkNotNullParameter(workfileSearchViewModel, "<set-?>");
        this.searchViewModel = workfileSearchViewModel;
    }

    public final QuickSearchViewModel getQuickSearchViewModel() {
        QuickSearchViewModel quickSearchViewModel = this.quickSearchViewModel;
        if (quickSearchViewModel != null) {
            return quickSearchViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("quickSearchViewModel");
        return null;
    }

    public final void setQuickSearchViewModel(QuickSearchViewModel quickSearchViewModel) {
        Intrinsics.checkNotNullParameter(quickSearchViewModel, "<set-?>");
        this.quickSearchViewModel = quickSearchViewModel;
    }

    public final AttachmentService getAttachmentService() {
        AttachmentService attachmentService = this.attachmentService;
        if (attachmentService != null) {
            return attachmentService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentService");
        return null;
    }

    public final void setAttachmentService(AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(attachmentService, "<set-?>");
        this.attachmentService = attachmentService;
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

    static final Unit paysheetContext$lambda$0(PaysheetActivity paysheetActivity, PaysheetAssignmentViewModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        paysheetActivity.viewAssignment(it);
        return Unit.INSTANCE;
    }

    static final Unit paysheetContext$lambda$1(PaysheetActivity paysheetActivity, PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel) {
        paysheetActivity.viewPayRequest(paysheetFlatRateRowViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadingViewController getCreateRequestLoadingView() {
        return (LoadingViewController) this.createRequestLoadingView.getValue();
    }

    private final MyPayDashboardViewModel.Factory getViewModelFactory() {
        return (MyPayDashboardViewModel.Factory) this.viewModelFactory.getValue();
    }

    static final MyPayDashboardViewModel.Factory viewModelFactory_delegate$lambda$0(PaysheetActivity paysheetActivity) {
        return new MyPayDashboardViewModel.Factory(paysheetActivity.getAppViewModel(), new HRPayrollManagementService(paysheetActivity.getPayrollApiProvider(), paysheetActivity.getAppViewModel().getRepairer().id, paysheetActivity.getAppViewModel().getWorkerId(), paysheetActivity.getAnalyticsService(), paysheetActivity.getSettingsService(), paysheetActivity.getAssetManager()), new CorePayrollManagementService(paysheetActivity.getCorePayrollMgmtApiProvider()), paysheetActivity.getFsCache(), paysheetActivity.getAppDialog(), paysheetActivity.getAnalyticsService(), paysheetActivity.getPendoService(), paysheetActivity.getWorkfileService(), paysheetActivity.getPaysheetCache());
    }

    public final MyPayDashboardViewModel createViewModel() {
        return getViewModelFactory().create(null, null, null, getAppViewModel().getUser().hasPermission(PermissionCodes.viewPendingPaysheetDetail) ? PayTrackingType.RealTime : PayTrackingType.Limited, getPermissionUtil().isHRPayAvailable(), getPermissionUtil().isPayWFAvailable(), false, null);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof PaysheetComponent) {
            PaysheetComponent.INSTANCE.inject(instance, (PaysheetComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            return ((AuthenticatedActivityComponent) parentComponent).getPaysheetComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MyPayDashboardContext myPayDashboardContext = (MyPayDashboardContext) getIntent().getParcelableExtra(PaysheetActivityKt.dashboardContextExtraKey);
        this.dashboardContext = myPayDashboardContext;
        if (myPayDashboardContext == null) {
            finish();
        }
        this.dashboardViewModel = createViewModel();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaysheetActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1", f = "PaysheetActivity.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, nl = {189}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaysheetActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object paysheetAndPayRequests;
            List<PayRequest> payRequests;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaysheetCache paysheetCache = PaysheetActivity.this.getPaysheetCache();
                MyPayDashboardContext myPayDashboardContext = PaysheetActivity.this.dashboardContext;
                Intrinsics.checkNotNull(myPayDashboardContext);
                this.label = 1;
                paysheetAndPayRequests = paysheetCache.getPaysheetAndPayRequests(myPayDashboardContext.getPaysheetId(), this);
                if (paysheetAndPayRequests == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                paysheetAndPayRequests = obj;
            }
            PaysheetPlusPayRequests paysheetPlusPayRequests = (PaysheetPlusPayRequests) paysheetAndPayRequests;
            if (paysheetPlusPayRequests != null) {
                PaysheetActivity paysheetActivity = PaysheetActivity.this;
                PaysheetContext paysheetContext = paysheetActivity.paysheetContext;
                MyPayDashboardContext myPayDashboardContext2 = paysheetActivity.dashboardContext;
                Intrinsics.checkNotNull(myPayDashboardContext2);
                boolean zIsPayRequestEnabled = myPayDashboardContext2.isPayRequestEnabled();
                MyPayDashboardContext myPayDashboardContext3 = paysheetActivity.dashboardContext;
                Intrinsics.checkNotNull(myPayDashboardContext3);
                boolean hasHRPay = myPayDashboardContext3.getHasHRPay();
                GetPaysheetByIdResponse response = paysheetPlusPayRequests.getResponse();
                MyPayDashboardContext myPayDashboardContext4 = paysheetActivity.dashboardContext;
                Intrinsics.checkNotNull(myPayDashboardContext4);
                boolean zIsWorksheet = myPayDashboardContext4.isWorksheet();
                IAnalyticsService analyticsService = paysheetActivity.getAnalyticsService();
                IAndroidPendoService pendoService = paysheetActivity.getPendoService();
                AppViewModel appViewModel = paysheetActivity.getAppViewModel();
                CorePayrollManagementService corePayrollManagementService = new CorePayrollManagementService(paysheetActivity.getCorePayrollMgmtApiProvider());
                IWorkfileService workfileService = paysheetActivity.getWorkfileService();
                ApplicationDialog appDialog = paysheetActivity.getAppDialog();
                PaysheetPayRequestsDto paysheetPayRequestsDto = paysheetActivity.savedPayRequests;
                if (paysheetPayRequestsDto == null || (payRequests = PaysheetViewModelKt.toPayRequestList(paysheetPayRequestsDto)) == null) {
                    payRequests = paysheetPlusPayRequests.getPayRequests();
                }
                paysheetContext.setPaySheetVM(new PaysheetViewModel(zIsPayRequestEnabled, hasHRPay, response, zIsWorksheet, analyticsService, pendoService, appViewModel, corePayrollManagementService, workfileService, appDialog, payRequests));
            }
            PaysheetActivity.this.getWindow().getDecorView().setBackgroundColor(ContextCompat.getColor(PaysheetActivity.this, R.color.white));
            PaysheetActivity.this.getWindow().setSoftInputMode(32);
            final PaysheetActivity paysheetActivity2 = PaysheetActivity.this;
            ComponentActivityKt.setContent$default(paysheetActivity2, null, ComposableLambdaKt.composableLambdaInstance(-1394430412, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1(paysheetActivity2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 1, null);
            EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil.INSTANCE, PaysheetActivity.this, com.cccis.cccone.R.color.white, false, Build.VERSION.SDK_INT < 35 ? Boxing.boxInt(0) : null, 4, null);
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$1(final PaysheetActivity paysheetActivity, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C216@10165L3029,216@10153L3041:PaysheetActivity.kt#tk2loa");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1394430412, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous> (PaysheetActivity.kt:216)");
                }
                ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(535842766, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0(paysheetActivity, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0(final PaysheetActivity paysheetActivity, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C217@10207L23,220@10356L244,220@10328L272,228@10642L2534,228@10622L2554:PaysheetActivity.kt#tk2loa");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(535842766, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:217)");
                }
                paysheetActivity.navHostController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
                NavHostController navHostController = paysheetActivity.navHostController;
                if (navHostController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                    navHostController = null;
                }
                Pendo.setComposeNavigationController(navHostController);
                ComposerKt.sourceInformationMarkerStart(composer, -451171038, "CC(remember):PaysheetActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(paysheetActivity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$0$0(paysheetActivity, (LifecycleResumePauseEffectScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
                WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(1531083828, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1(paysheetActivity, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 384, 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LifecyclePauseOrDisposeEffectResult invokeSuspend$lambda$1$0$0$0(PaysheetActivity paysheetActivity, final LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope) {
            NavHostController navHostController = paysheetActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            Pendo.setComposeNavigationController(navHostController);
            return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$invokeSuspend$lambda$1$0$0$0$$inlined$onPauseOrDispose$1
                @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
                public void runPauseOrOnDisposeEffect() {
                    LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope2 = lifecycleResumePauseEffectScope;
                    Pendo.setComposeNavigationController(null);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1(final PaysheetActivity paysheetActivity, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C230@10731L10,230@10742L17,235@11046L2108,232@10807L2347:PaysheetActivity.kt#tk2loa");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1531083828, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:229)");
                }
                final float top = androidx.compose.foundation.layout.WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composer, 6), composer, 0).getTop();
                ProvidedValue[] providedValueArr = new ProvidedValue[3];
                providedValueArr[0] = LocalAppDialogCompositionKt.getLocalAppDialog().provides(paysheetActivity.getAppDialog());
                ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
                NavHostController navHostController = paysheetActivity.navHostController;
                if (navHostController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                    navHostController = null;
                }
                providedValueArr[1] = localNavController.provides(navHostController);
                providedValueArr[2] = PaysheetActivityKt.getLocalPaysheetContext().provides(paysheetActivity.paysheetContext);
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(-1827168012, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0(paysheetActivity, top, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0(final PaysheetActivity paysheetActivity, final float f, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C240@11242L1886,237@11077L2051:PaysheetActivity.kt#tk2loa");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1827168012, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:237)");
                }
                NavHostController navHostController = paysheetActivity.navHostController;
                if (navHostController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                    navHostController = null;
                }
                ComposerKt.sourceInformationMarkerStart(composer, 733172690, "CC(remember):PaysheetActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(paysheetActivity) | composer.changed(f);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0$0$0(paysheetActivity, f, (NavGraphBuilder) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                NavHostKt.NavHost(navHostController, NavPaths.PaySheetDetail, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0$0$0(final PaysheetActivity paysheetActivity, final float f, NavGraphBuilder navGraphBuilder) {
            NavGraphBuilderKt.composable$default(navGraphBuilder, NavPaths.PaySheetDetail, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(2139397015, true, new Function4() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0$0$0$0(paysheetActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            NavGraphBuilderKt.composable$default(navGraphBuilder, NavPaths.PayHistory, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(880588430, true, new Function4() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0$0$0$1(paysheetActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            NavGraphBuilderKt.composable$default(navGraphBuilder, NavPaths.TimeCard, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(291653903, true, new Function4() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0$0$0$2(paysheetActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            NavGraphBuilderKt.composable$default(navGraphBuilder, NavPaths.ChangeRequest, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-297280624, true, new Function4() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0$0$0$3(paysheetActivity, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            NavGraphBuilderKt.composable$default(navGraphBuilder, NavPaths.RoSearch, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-886215151, true, new Function4() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$onCreate$1$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return PaysheetActivity.AnonymousClass1.invokeSuspend$lambda$1$0$1$0$0$0$4(paysheetActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0$0$0$0(PaysheetActivity paysheetActivity, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "CN(it):PaysheetActivity.kt#tk2loa");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2139397015, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:243)");
            }
            PaysheetViewModel paySheetVM = paysheetActivity.paysheetContext.getPaySheetVM();
            if (paySheetVM != null) {
                composer.startReplaceGroup(1756837095);
                ComposerKt.sourceInformation(composer, "*244@11425L16");
                PaysheetViewKt.PaysheetView(paySheetVM, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1756837094);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0$0$0$1(PaysheetActivity paysheetActivity, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "CN(it):PaysheetActivity.kt#tk2loa");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(880588430, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:249)");
            }
            PaysheetPayHistoryViewModel payHistoryVM = paysheetActivity.paysheetContext.getPayHistoryVM();
            if (payHistoryVM != null) {
                composer.startReplaceGroup(-50253730);
                ComposerKt.sourceInformation(composer, "*250@11693L66");
                MyPayDashboardContext myPayDashboardContext = paysheetActivity.dashboardContext;
                Intrinsics.checkNotNull(myPayDashboardContext);
                PaysheetPayHistoryViewKt.PaysheetPayHistoryView(payHistoryVM, myPayDashboardContext.isPayRequestEnabled(), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-50253731);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0$0$0$2(PaysheetActivity paysheetActivity, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "CN(it):PaysheetActivity.kt#tk2loa");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(291653903, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:255)");
            }
            PaysheetTimeCardViewModel timeCardVM = paysheetActivity.paysheetContext.getTimeCardVM();
            if (timeCardVM != null) {
                composer.startReplaceGroup(-57346713);
                ComposerKt.sourceInformation(composer, "*256@12007L24");
                PaysheetTimeCardViewKt.PaysheetTimeCardView(timeCardVM, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-57346714);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0$0$0$3(PaysheetActivity paysheetActivity, float f, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            Composer composer2;
            ComposerKt.sourceInformation(composer, "CN(it)270@12706L133,270@12685L154:PaysheetActivity.kt#tk2loa");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-297280624, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:261)");
            }
            PaysheetViewModel paySheetVM = paysheetActivity.paysheetContext.getPaySheetVM();
            PayChangeRequestViewModel changeRequestVM = paySheetVM != null ? paySheetVM.getChangeRequestVM() : null;
            if (changeRequestVM != null) {
                composer.startReplaceGroup(-64410742);
                ComposerKt.sourceInformation(composer, "*262@12301L308");
                composer2 = composer;
                PayChangeRequestViewKt.m11144PayChangeRequestViewAjpBEmI(f, changeRequestVM, paysheetActivity, paysheetActivity.getCreateRequestLoadingView(), composer2, 0, 0);
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-64410743);
                composer.endReplaceGroup();
                composer2 = composer;
            }
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 2076146389, "CC(remember):PaysheetActivity.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(paysheetActivity);
            PaysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1 paysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance || paysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                paysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1RememberedValue = new PaysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1(paysheetActivity, null);
                composer2.updateRememberedValue(paysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) paysheetActivity$onCreate$1$2$1$2$1$1$1$4$2$1RememberedValue, composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0$1$0$0$0$4(PaysheetActivity paysheetActivity, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "CN(it)276@12975L89:PaysheetActivity.kt#tk2loa");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-886215151, i, -1, "com.cccis.cccone.views.myPay.paySheet.PaysheetActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaysheetActivity.kt:276)");
            }
            RoSearchViewKt.RoSearchView(new ROSearchViewModel(paysheetActivity.getSearchViewModel(), paysheetActivity.getQuickSearchViewModel()), paysheetActivity.getAttachmentService(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
    }

    private final void viewAssignment(PaysheetAssignmentViewModel paysheetAssignmentViewModel) {
        ViewPaysheetAssignmentActivityKt.startViewPaysheetAssignmentActivity(this, paysheetAssignmentViewModel);
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate
    public void onNewPayRequestAdded(PayRequest newPayRequest) {
        List<PayRequest> payRequests;
        Intrinsics.checkNotNullParameter(newPayRequest, "newPayRequest");
        ArrayList arrayList = new ArrayList();
        PaysheetViewModel paySheetVM = this.paysheetContext.getPaySheetVM();
        if (paySheetVM != null && (payRequests = paySheetVM.getPayRequests()) != null) {
            arrayList.addAll(payRequests);
        }
        arrayList.add(newPayRequest);
        this.savedPayRequests = new PaysheetPayRequestsDto(PaysheetViewModelKt.toDtoList(arrayList));
    }

    static /* synthetic */ void viewPayRequest$default(PaysheetActivity paysheetActivity, PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel, int i, Object obj) {
        if ((i & 1) != 0) {
            paysheetFlatRateRowViewModel = null;
        }
        paysheetActivity.viewPayRequest(paysheetFlatRateRowViewModel);
    }

    private final void viewPayRequest(PaysheetFlatRateRowViewModel flatRateRowViewModel) {
        PaysheetViewModel paySheetVM = this.paysheetContext.getPaySheetVM();
        if (paySheetVM != null) {
            AppViewModel appViewModel = getAppViewModel();
            OneCoreApiProvider corePayrollMgmtApiProvider = getCorePayrollMgmtApiProvider();
            MyPayDashboardContext myPayDashboardContext = this.dashboardContext;
            Intrinsics.checkNotNull(myPayDashboardContext);
            paySheetVM.getPaychangeRequestModel(this, appViewModel, corePayrollMgmtApiProvider, myPayDashboardContext, flatRateRowViewModel);
        }
        NavHostController navHostController = this.navHostController;
        if (navHostController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            navHostController = null;
        }
        NavController_ExtKt.navigateOnce(navHostController, NavPaths.ChangeRequest);
    }

    private final void showBottomSheet(List<BottomSheetPickerItem> items, int title, String value, PayChangeRequestFieldType fieldType) {
        PaysheetActivity paysheetActivity = this;
        BottomSheetPickerView bottomSheetPickerView = new BottomSheetPickerView(paysheetActivity, title);
        BottomSheetPickerAdapter bottomSheetPickerAdapter = new BottomSheetPickerAdapter(items, this, getSelectedIndex(items, value), true);
        MyPayDashboardViewModel myPayDashboardViewModel = this.dashboardViewModel;
        if (myPayDashboardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dashboardViewModel");
            myPayDashboardViewModel = null;
        }
        CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(paysheetActivity, com.cccis.cccone.R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerView.initBottomSheetPickerAdapter(bottomSheetPickerAdapter.initViewModel(myPayDashboardViewModel)));
        this.bottomDialog = cCCBottomSheetDialogInitContentView;
        Intrinsics.checkNotNull(cCCBottomSheetDialogInitContentView);
        cCCBottomSheetDialogInitContentView.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PaysheetActivity.showBottomSheet$lambda$0(this.f$0, dialogInterface);
            }
        });
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        Intrinsics.checkNotNull(cCCBottomSheetDialog);
        cCCBottomSheetDialog.show();
        this.currentFieldType = fieldType;
    }

    static final void showBottomSheet$lambda$0(PaysheetActivity paysheetActivity, DialogInterface dialogInterface) {
        PayChangeRequestViewModel changeRequestVM;
        PaysheetViewModel paySheetVM = paysheetActivity.paysheetContext.getPaySheetVM();
        if (paySheetVM == null || (changeRequestVM = paySheetVM.getChangeRequestVM()) == null) {
            return;
        }
        changeRequestVM.onBottomSheetDismiss();
    }

    private final int getSelectedIndex(List<BottomSheetPickerItem> items, String theText) {
        List<BottomSheetPickerItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BottomSheetPickerItem) it.next()).getDisplay());
        }
        Integer numValueOf = Integer.valueOf(arrayList.indexOf(theText));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener
    public void bottomSheetPickerItemSelected(BottomSheetPickerItem item) {
        PayChangeRequestViewModel changeRequestVM;
        PayChangeRequestDropDownFieldVM requestTypeFieldVM;
        PaysheetViewModel paySheetVM;
        PayChangeRequestViewModel changeRequestVM2;
        PayChangeRequestLaborTypeViewModel laborTypeFieldVM;
        Intrinsics.checkNotNullParameter(item, "item");
        PayChangeRequestFieldType payChangeRequestFieldType = this.currentFieldType;
        int i = payChangeRequestFieldType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[payChangeRequestFieldType.ordinal()];
        if (i == 1) {
            PaysheetViewModel paySheetVM2 = this.paysheetContext.getPaySheetVM();
            if (paySheetVM2 != null && (changeRequestVM = paySheetVM2.getChangeRequestVM()) != null && (requestTypeFieldVM = changeRequestVM.getRequestTypeFieldVM()) != null) {
                requestTypeFieldVM.setSelectedItem(item);
            }
        } else if (i == 2 && (paySheetVM = this.paysheetContext.getPaySheetVM()) != null && (changeRequestVM2 = paySheetVM.getChangeRequestVM()) != null && (laborTypeFieldVM = changeRequestVM2.getLaborTypeFieldVM()) != null) {
            laborTypeFieldVM.setSelectedItem(item);
        }
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            cCCBottomSheetDialog.dismiss();
        }
        this.currentFieldType = null;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate
    public void onRequestTypeClicked(List<BottomSheetPickerItem> items, int title, String value, PayChangeRequestFieldType fieldType) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        showBottomSheet(items, title, value, fieldType);
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate
    public void onLaborTypeClicked(List<BottomSheetPickerItem> items, int title, String value, PayChangeRequestFieldType fieldType) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        showBottomSheet(items, title, value, fieldType);
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate
    public PaysheetFlatRateRowViewModel getLaborAssignment(long roId, LaborAccount laborAccount) {
        Intrinsics.checkNotNullParameter(laborAccount, "laborAccount");
        PaysheetViewModel paySheetVM = this.paysheetContext.getPaySheetVM();
        if (paySheetVM != null) {
            return paySheetVM.getLaborAssignment(roId, laborAccount);
        }
        return null;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        getCreateRequestLoadingView().dispose();
        getPaysheetCache().removeAll();
        super.onDestroy();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        PaysheetPayRequestsDto paysheetPayRequestsDto = this.savedPayRequests;
        if (paysheetPayRequestsDto != null) {
            outState.putParcelable(this.paysheetRequestsSaveRestoreKey, paysheetPayRequestsDto);
        }
        if (BundleTooLargeHelper.INSTANCE.isTooLarge(outState)) {
            outState.clear();
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        PaysheetPayRequestsDto paysheetPayRequestsDto = (PaysheetPayRequestsDto) savedInstanceState.getParcelable(this.paysheetRequestsSaveRestoreKey);
        if (paysheetPayRequestsDto != null) {
            this.savedPayRequests = paysheetPayRequestsDto;
        }
    }
}
