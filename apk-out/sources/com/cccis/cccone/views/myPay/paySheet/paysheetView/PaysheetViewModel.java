package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.compose.component.CCCTabBarViewModel;
import com.cccis.cccone.app.ui.compose.component.CCCTabViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetAssignmentItem;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetBase;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetModernTimecardItem;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetOtherPay;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetTeamAssignmentItem;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetTeamItem;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetTimeCardItem;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.services.payroll.CorePayrollManagementService;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardContext;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.CreatedNewPayRequest;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestTypeFactory;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PaychangeRequestType;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.emptyPaysheetView.EmptyPaysheetViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.emptyPaysheetView.PaysheetEmptyType;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetPayableRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowViewModelBase;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetSection.PaysheetSectionViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.LaborPayRequestRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.OtherPayRequestRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.PaysheetTotalsViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections.TotalsSectionItemViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections.TotalsSectionViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.threeten.bp.LocalDateTime;
import org.threeten.bp.format.DateTimeFormatter;

/* JADX INFO: compiled from: PaysheetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\n\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0002J\u0011\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0085\u0001\u001a\u00020MJ\u0014\u0010\u0086\u0001\u001a\u00030\u0083\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u001e\u0010\u0089\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u008a\u0001\u001a\u00020\u00032\t\b\u0002\u0010\u008b\u0001\u001a\u00020\u0003H\u0002J\u001d\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0007\u0010\u008e\u0001\u001a\u0002082\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001J=\u0010\u0091\u0001\u001a\u00030\u0083\u00012\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u0094\u0001\u001a\u00020\r2\b\u0010\u0095\u0001\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012\f\b\u0002\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u008d\u0001J\u0014\u0010\u009a\u0001\u001a\u00030\u0083\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0002JI\u0010\u009d\u0001\u001a\u00030\u0083\u00012\r\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020U0L2\u0007\u0010\u009f\u0001\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010 \u0001\u001a\u00030¡\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u000b\b\u0002\u0010¢\u0001\u001a\u0004\u0018\u00010=H\u0002J\u0014\u0010£\u0001\u001a\u00030\u0083\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0002J\b\u0010¤\u0001\u001a\u00030\u0083\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n 6*\u0004\u0018\u00010505X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010;\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0019R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010?\"\u0004\bB\u0010CR\u0011\u0010D\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0019R\u001a\u0010E\u001a\u00020FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010N\u001a\u00020O¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020U0LX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010V\u001a\b\u0012\u0004\u0012\u00020U0LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0\u00150\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0\u00150^8F¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010c\u001a\u0004\u0018\u00010bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0^¢\u0006\b\n\u0000\u001a\u0004\bk\u0010`R\"\u0010m\u001a\u0004\u0018\u00010i2\b\u0010l\u001a\u0004\u0018\u00010i@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bn\u0010oR$\u0010r\u001a\u0004\u0018\u00010q2\b\u0010p\u001a\u0004\u0018\u00010q@BX\u0086\u000e¢\u0006\n\n\u0002\u0010u\u001a\u0004\bs\u0010tR\u001e\u0010v\u001a\u00020q2\u0006\u0010p\u001a\u00020q@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bw\u0010xR\u001e\u0010y\u001a\u00020q2\u0006\u0010p\u001a\u00020q@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bz\u0010xR\u001e\u0010{\u001a\u00020q2\u0006\u0010p\u001a\u00020q@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b|\u0010xR\u001e\u0010}\u001a\u00020q2\u0006\u0010p\u001a\u00020q@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b~\u0010xR\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00030\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030^¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010`¨\u0006¥\u0001"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetViewModel;", "Landroidx/lifecycle/ViewModel;", "isPayRequestEnabled", "", "hasHRPay", "response", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "isWorksheet", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "payrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "payRequests", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "<init>", "(ZZLcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;ZLcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/framework/ui/android/ApplicationDialog;Ljava/util/List;)V", "()Z", "getHasHRPay", "getResponse", "()Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "getPayrollService", "()Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "getWorkfileService", "()Lcom/cccis/cccone/services/workfile/IWorkfileService;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "getPayRequests", "()Ljava/util/List;", "changeRequestVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;", "getChangeRequestVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;", "setChangeRequestVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;)V", "currencyFormat", "Ljava/text/DecimalFormat;", "numberFormat", "percentageFormat", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "id", "", "getId", "()J", "isApproved", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "paysheetTotal", "getPaysheetTotal", "setPaysheetTotal", "(Ljava/lang/String;)V", "isPendingLabelVisible", "paysheetType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "getPaysheetType", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "setPaysheetType", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "tabVMs", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabViewModel;", "filterVM", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;", "getFilterVM", "()Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;", "selectedTabType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetTabTitle;", "unfilteredItems", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetSection/PaysheetSectionViewModel;", FirebaseAnalytics.Param.ITEMS, "getItems", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "setItems", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)V", "_filteredSectionItemsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "filteredSectionItemsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getFilteredSectionItemsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "internalTotalVM", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/PaysheetTotalsViewModel;", "totalsVM", "getTotalsVM", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/PaysheetTotalsViewModel;", "setTotalsVM", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/PaysheetTotalsViewModel;)V", "_emptyPaysheetViewModelFlow", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/emptyPaysheetView/EmptyPaysheetViewModel;", "emptyPaysheetViewModelFlow", "getEmptyPaysheetViewModelFlow", "newValue", "emptyPaysheetViewModel", "setEmptyPaysheetViewModel", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/emptyPaysheetView/EmptyPaysheetViewModel;)V", "value", "", "totalTeamAmount", "getTotalTeamAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "totalSalaryAmount", "getTotalSalaryAmount", "()D", "totalRegularHourlyAmount", "getTotalRegularHourlyAmount", "totalRegularFlatRateAmount", "getTotalRegularFlatRateAmount", "totalOtherPayAmount", "getTotalOtherPayAmount", "_shouldDisplayFooterView", "shouldDisplayFooterView", "getShouldDisplayFooterView", "trackPaysheetLoaded", "", "onTabChanged", "tabMode", "onFilter", "tabId", "", "configureEmptyView", "isUnpaidFilterSelected", "isRequestsFilterSelected", "getLaborAssignment", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;", "roId", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "getPaychangeRequestModel", "delegate", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;", "appVM", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "dashboardContext", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "flatRateRowViewModel", "onAddLaborPayRequest", "createdRequest", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/CreatedNewPayRequest;", "addLaborPayRequest", "sections", "request", "paysheet", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "vehicleDescription", "onAddOtherPayRequest", "trackAddPaySheetFromTopBarEvent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<EmptyPaysheetViewModel> _emptyPaysheetViewModelFlow;
    private MutableStateFlow<List<PaysheetSectionViewModel>> _filteredSectionItemsFlow;
    private final MutableStateFlow<Boolean> _shouldDisplayFooterView;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private PayChangeRequestViewModel changeRequestVM;
    private final DecimalFormat currencyFormat;
    private EmptyPaysheetViewModel emptyPaysheetViewModel;
    private final StateFlow<EmptyPaysheetViewModel> emptyPaysheetViewModelFlow;
    private final CCCTabBarViewModel filterVM;
    private final boolean hasHRPay;
    private final long id;
    private PaysheetTotalsViewModel internalTotalVM;
    private final boolean isApproved;
    private final boolean isPayRequestEnabled;
    private final boolean isPendingLabelVisible;
    private final boolean isWorksheet;
    private SnapshotStateList<PaysheetSectionViewModel> items;
    private final DecimalFormat numberFormat;
    private final List<PayRequest> payRequests;
    private final ICorePayrollManagementService payrollService;
    private String paysheetTotal;
    private PaysheetWageType paysheetType;
    private final IAndroidPendoService pendoService;
    private final NumberFormat percentageFormat;
    private final GetPaysheetByIdResponse response;
    private PaysheetTabTitle selectedTabType;
    private final StateFlow<Boolean> shouldDisplayFooterView;
    private final SnapshotStateList<CCCTabViewModel> tabVMs;
    private final String title;
    private double totalOtherPayAmount;
    private double totalRegularFlatRateAmount;
    private double totalRegularHourlyAmount;
    private double totalSalaryAmount;
    private Double totalTeamAmount;
    private PaysheetTotalsViewModel totalsVM;
    private final SnapshotStateList<PaysheetSectionViewModel> unfilteredItems;
    private final IWorkfileService workfileService;

    /* JADX INFO: compiled from: PaysheetViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaysheetWageType.values().length];
            try {
                iArr[PaysheetWageType.Salary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaysheetWageType.FlatRate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaysheetWageType.Hourly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaysheetWageType.HourlyFlatRate.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0571  */
    /* JADX WARN: Code duplicated, block: B:103:0x058a  */
    /* JADX WARN: Code duplicated, block: B:108:0x05b5 A[LOOP:7: B:106:0x05af->B:108:0x05b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x061a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0631  */
    /* JADX WARN: Code duplicated, block: B:152:0x0725  */
    /* JADX WARN: Code duplicated, block: B:154:0x0762  */
    /* JADX WARN: Code duplicated, block: B:155:0x0764  */
    /* JADX WARN: Code duplicated, block: B:159:0x0774  */
    /* JADX WARN: Code duplicated, block: B:161:0x0780  */
    /* JADX WARN: Code duplicated, block: B:163:0x078e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0790  */
    /* JADX WARN: Code duplicated, block: B:168:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:170:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:178:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:180:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:182:0x07da  */
    /* JADX WARN: Code duplicated, block: B:184:0x080c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0854  */
    /* JADX WARN: Code duplicated, block: B:196:0x086d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0872  */
    /* JADX WARN: Code duplicated, block: B:199:0x088d  */
    /* JADX WARN: Code duplicated, block: B:206:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:208:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:209:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:212:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:214:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:215:0x0904  */
    /* JADX WARN: Code duplicated, block: B:217:0x0923  */
    /* JADX WARN: Code duplicated, block: B:220:0x092b  */
    /* JADX WARN: Code duplicated, block: B:221:0x094f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0955  */
    /* JADX WARN: Code duplicated, block: B:225:0x0958  */
    /* JADX WARN: Code duplicated, block: B:228:0x097b  */
    /* JADX WARN: Code duplicated, block: B:229:0x097e  */
    /* JADX WARN: Code duplicated, block: B:232:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:233:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:236:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:241:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0594 A[SYNTHETIC] */
    public PaysheetViewModel(boolean z, boolean z2, GetPaysheetByIdResponse response, boolean z3, IAnalyticsService analyticsService, IAndroidPendoService pendoService, AppViewModel appViewModel, ICorePayrollManagementService payrollService, IWorkfileService workfileService, ApplicationDialog appDialog, List<PayRequest> payRequests) {
        String str;
        double teamPayTotalAmount;
        ArrayList arrayList;
        double amount;
        double d;
        TotalsSectionViewModel totalsSectionViewModel;
        TotalsSectionViewModel totalsSectionViewModel2;
        TotalsSectionViewModel totalsSectionViewModel3;
        TotalsSectionViewModel totalsSectionViewModel4;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList2;
        List list;
        String lowerCase;
        String lowerCase2;
        TotalsSectionViewModel totalsSectionViewModel5;
        TotalsSectionViewModel totalsSectionViewModel6;
        TotalsSectionViewModel totalsSectionViewModel7;
        TotalsSectionViewModel totalsSectionViewModel8;
        TotalsSectionViewModel totalsSectionViewModel9;
        double guaranteeActualPayAmount;
        TotalsSectionViewModel totalsSectionViewModel10;
        boolean z4;
        List<PaysheetModernTimecardItem> timecards;
        Double d2;
        double dDoubleValue;
        PaysheetWageType paysheetWageType;
        ArrayList arrayList3;
        OtherPayRequestRowViewModel otherPayRequestRowViewModel;
        OtherPayRequestRowViewModel otherPayRequestRowViewModel2;
        Long lValueOf;
        Long lValueOf2;
        ArrayList arrayList4;
        PaychangeRequestType paychangeRequestTypeCreate;
        Long l;
        Long l2;
        OtherPayRequestRowViewModel otherPayRequestRowViewModel3;
        Object next;
        PaysheetRowViewModelBase next2;
        LocalDateTime localDateTimeAtStartOfDay;
        Object obj;
        List<PaysheetModernTimecardItem> timecards2;
        ArrayList arrayList5;
        Iterator<PaysheetTeamItem> it;
        double d3;
        Iterator<PaysheetTeamItem> it2;
        Object next3;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(payRequests, "payRequests");
        this.isPayRequestEnabled = z;
        this.hasHRPay = z2;
        this.response = response;
        this.isWorksheet = z3;
        this.analyticsService = analyticsService;
        this.pendoService = pendoService;
        this.appViewModel = appViewModel;
        this.payrollService = payrollService;
        this.workfileService = workfileService;
        this.appDialog = appDialog;
        this.payRequests = payRequests;
        DecimalFormat decimalFormat = new DecimalFormat("$#,##0.00");
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.currencyFormat = decimalFormat;
        DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.00");
        decimalFormat2.setMaximumFractionDigits(2);
        decimalFormat2.setMinimumFractionDigits(2);
        decimalFormat2.setRoundingMode(RoundingMode.DOWN);
        this.numberFormat = decimalFormat2;
        NumberFormat percentInstance = NumberFormat.getPercentInstance(Locale.getDefault());
        percentInstance.setMaximumFractionDigits(0);
        percentInstance.setMinimumFractionDigits(0);
        this.percentageFormat = percentInstance;
        this.id = response.getPaysheet().getId();
        this.isApproved = response.getPaysheet().getIsApproved();
        this.title = z3 ? "Worksheet" : "Paysheet";
        if (z3) {
            str = "Pending";
        } else {
            str = decimalFormat.format(response.getPaysheet().getPaysheetTotalAmount());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        this.paysheetTotal = str;
        this.isPendingLabelVisible = !z3;
        this.paysheetType = PaysheetWageType.FlatRate;
        CCCTabViewModel cCCTabViewModel = new CCCTabViewModel(PaysheetTabTitle.All.ordinal(), "All");
        cCCTabViewModel.selectTab();
        Unit unit = Unit.INSTANCE;
        SnapshotStateList<CCCTabViewModel> snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf(cCCTabViewModel);
        if (!z3) {
            snapshotStateListMutableStateListOf.add(new CCCTabViewModel(PaysheetTabTitle.Pay.ordinal(), EventNames.Categories.EVENT_CATEGORY_PAY));
            snapshotStateListMutableStateListOf.add(new CCCTabViewModel(PaysheetTabTitle.Unpaid.ordinal(), "Unpaid"));
        }
        snapshotStateListMutableStateListOf.add(new CCCTabViewModel(PaysheetTabTitle.Requests.ordinal(), "Requests"));
        this.tabVMs = snapshotStateListMutableStateListOf;
        this.filterVM = new CCCTabBarViewModel(snapshotStateListMutableStateListOf, snapshotStateListMutableStateListOf.get(0));
        this.selectedTabType = PaysheetTabTitle.All;
        this.unfilteredItems = SnapshotStateKt.mutableStateListOf();
        SnapshotStateList<PaysheetSectionViewModel> snapshotStateListMutableStateListOf2 = SnapshotStateKt.mutableStateListOf();
        this.items = snapshotStateListMutableStateListOf2;
        this._filteredSectionItemsFlow = StateFlowKt.MutableStateFlow(snapshotStateListMutableStateListOf2);
        MutableStateFlow<EmptyPaysheetViewModel> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._emptyPaysheetViewModelFlow = MutableStateFlow;
        this.emptyPaysheetViewModelFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(true);
        this._shouldDisplayFooterView = MutableStateFlow2;
        this.shouldDisplayFooterView = FlowKt.asStateFlow(MutableStateFlow2);
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        final Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
        double bonusAmount = response.getPaysheet().getBonusAmount();
        final Ref.DoubleRef doubleRef3 = new Ref.DoubleRef();
        final Ref.DoubleRef doubleRef4 = new Ref.DoubleRef();
        final Ref.DoubleRef doubleRef5 = new Ref.DoubleRef();
        final Ref.DoubleRef doubleRef6 = new Ref.DoubleRef();
        final Ref.DoubleRef doubleRef7 = new Ref.DoubleRef();
        final Ref.DoubleRef doubleRef8 = new Ref.DoubleRef();
        double advanceAmount = response.getPaysheet().getAdvanceAmount();
        ArrayList arrayList6 = new ArrayList();
        if (response.getPaysheet().getTeamItems().isEmpty()) {
            teamPayTotalAmount = 0.0d;
        } else {
            Iterator<PaysheetTeamItem> it3 = response.getPaysheet().getTeamItems().iterator();
            teamPayTotalAmount = 0.0d;
            while (it3.hasNext()) {
                PaysheetTeamItem next4 = it3.next();
                teamPayTotalAmount += next4.getTeamPayTotalAmount();
                List<PaysheetTeamAssignmentItem> teamAssignmentItems = next4.getTeamAssignmentItems();
                if (teamAssignmentItems != null) {
                    for (PaysheetTeamAssignmentItem paysheetTeamAssignmentItem : teamAssignmentItems) {
                        String str2 = next4.getTeamName() + ", " + paysheetTeamAssignmentItem.getLaborAccountName();
                        Iterator it4 = arrayList6.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                it2 = it3;
                                next3 = null;
                                break;
                            } else {
                                next3 = it4.next();
                                it2 = it3;
                                if (Intrinsics.areEqual(((TotalsSectionItemViewModel) next3).getTitle(), str2)) {
                                    break;
                                } else {
                                    it3 = it2;
                                }
                            }
                        }
                        TotalsSectionItemViewModel totalsSectionItemViewModel = (TotalsSectionItemViewModel) next3;
                        if (totalsSectionItemViewModel != null) {
                            totalsSectionItemViewModel.add(paysheetTeamAssignmentItem.getHours(), paysheetTeamAssignmentItem.getAmount());
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            Boolean.valueOf(arrayList6.add(new TotalsSectionItemViewModel(str2, paysheetTeamAssignmentItem.getHours(), paysheetTeamAssignmentItem.getAmount())));
                        }
                        it3 = it2;
                        bonusAmount = bonusAmount;
                    }
                    it = it3;
                    d3 = bonusAmount;
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                } else {
                    it = it3;
                    d3 = bonusAmount;
                }
                it3 = it;
                bonusAmount = d3;
            }
        }
        double d4 = bonusAmount;
        List<PaysheetOtherPay> paysheetOtherPays = this.response.getPaysheet().getPaysheetOtherPays();
        if (paysheetOtherPays != null) {
            Iterator<PaysheetOtherPay> it5 = paysheetOtherPays.iterator();
            amount = d4;
            double amount2 = 0.0d;
            while (it5.hasNext()) {
                PaysheetOtherPay next5 = it5.next();
                it5 = it5;
                String lowerCase3 = next5.getOtherPayType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase3, "bonuspay")) {
                    amount += next5.getAmount();
                } else {
                    String lowerCase4 = next5.getOtherPayType().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase4, "overtime")) {
                        arrayList5 = arrayList6;
                        doubleRef5.element += next5.getAmount();
                    } else {
                        arrayList5 = arrayList6;
                        String lowerCase5 = next5.getOtherPayType().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase5, "doubleovertime")) {
                            doubleRef7.element += next5.getAmount();
                        } else {
                            String lowerCase6 = next5.getOtherPayType().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                            if (Intrinsics.areEqual(lowerCase6, "advance")) {
                                advanceAmount += next5.getAmount();
                            } else {
                                amount2 += next5.getAmount();
                            }
                        }
                    }
                    arrayList6 = arrayList5;
                }
            }
            arrayList = arrayList6;
            TotalsSectionViewModel totalsSectionViewModel11 = new TotalsSectionViewModel("OTHER PAY", null, amount2, null, false, 16, null);
            Unit unit5 = Unit.INSTANCE;
            Unit unit6 = Unit.INSTANCE;
            totalsSectionViewModel = totalsSectionViewModel11;
            d = amount2;
        } else {
            arrayList = arrayList6;
            amount = d4;
            d = 0.0d;
            totalsSectionViewModel = null;
        }
        final ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = arrayList;
        double d5 = amount;
        List listCompactMap = CollectionExtensionsKt.compactMap(this.response.getPaysheet().getAssignmentItems(), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PaysheetViewModel._init_$lambda$2(doubleRef, doubleRef2, arrayList7, this, (PaysheetAssignmentItem) obj2);
            }
        });
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it6 = listCompactMap.iterator();
        while (it6.hasNext()) {
            ArrayList arrayList9 = arrayList7;
            Object next6 = it6.next();
            List list2 = listCompactMap;
            Long lValueOf3 = Long.valueOf(((PaysheetFlatRateRowViewModel) next6).getRoId());
            Object obj2 = linkedHashMap2.get(lValueOf3);
            if (obj2 == null) {
                ArrayList arrayList10 = new ArrayList();
                linkedHashMap2.put(lValueOf3, arrayList10);
                obj2 = arrayList10;
            }
            ((List) obj2).add(next6);
            it6 = it6;
            arrayList7 = arrayList9;
            listCompactMap = list2;
        }
        ArrayList arrayList11 = arrayList7;
        List list3 = listCompactMap;
        ArrayList arrayList12 = new ArrayList();
        for (Iterator it7 = linkedHashMap2.entrySet().iterator(); it7.hasNext(); it7 = it7) {
            Map.Entry entry = (Map.Entry) it7.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            List list4 = (List) entry.getValue();
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel = (PaysheetFlatRateRowViewModel) CollectionsKt.firstOrNull(list4);
            PaysheetSectionViewModel paysheetSectionViewModel = paysheetFlatRateRowViewModel != null ? new PaysheetSectionViewModel((int) jLongValue, "RO# " + paysheetFlatRateRowViewModel.getRoNumber(), this.isWorksheet, SnapshotStateKt.toMutableStateList(list4), paysheetFlatRateRowViewModel.getVehicleDetails(), paysheetFlatRateRowViewModel.getPhase(), false, 64, null) : null;
            if (paysheetSectionViewModel != null) {
                arrayList12.add(paysheetSectionViewModel);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList12, new Comparator() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PaysheetSectionViewModel) t).getTitle(), ((PaysheetSectionViewModel) t2).getTitle());
            }
        });
        this.unfilteredItems.addAll(listSortedWith);
        List listCompactMap2 = CollectionExtensionsKt.compactMap(this.response.getPaysheet().getTimecardItems(), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return PaysheetViewModel._init_$lambda$6(doubleRef3, doubleRef4, doubleRef5, doubleRef6, doubleRef7, doubleRef8, this, (PaysheetTimeCardItem) obj3);
            }
        });
        List<PaysheetModernTimecardItem> timecards3 = this.response.getPaysheet().getTimecards();
        List listPlus = CollectionsKt.plus((Collection) listCompactMap2, (Iterable) CollectionExtensionsKt.compactMap(timecards3 == null ? CollectionsKt.emptyList() : timecards3, new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return PaysheetViewModel._init_$lambda$7(doubleRef3, doubleRef4, doubleRef5, doubleRef6, doubleRef7, doubleRef8, this, (PaysheetModernTimecardItem) obj3);
            }
        }));
        if (!this.response.getPaysheet().getTimecardItems().isEmpty() || ((timecards2 = this.response.getPaysheet().getTimecards()) != null && !timecards2.isEmpty())) {
            TotalsSectionViewModel totalsSectionViewModel12 = new TotalsSectionViewModel("HOURLY REGULAR PAY", Double.valueOf(doubleRef4.element), doubleRef3.element, null, false, 16, null);
            TotalsSectionViewModel totalsSectionViewModel13 = doubleRef6.element > 0.0d ? new TotalsSectionViewModel("OVERTIME 1 PAY", Double.valueOf(doubleRef6.element), doubleRef5.element, null, false, 16, null) : null;
            if (doubleRef8.element > 0.0d) {
                totalsSectionViewModel2 = totalsSectionViewModel12;
                totalsSectionViewModel3 = totalsSectionViewModel13;
                totalsSectionViewModel4 = new TotalsSectionViewModel("OVERTIME 2 PAY", Double.valueOf(doubleRef8.element), doubleRef7.element, null, false, 16, null);
            } else {
                totalsSectionViewModel2 = totalsSectionViewModel12;
                totalsSectionViewModel3 = totalsSectionViewModel13;
            }
            linkedHashMap = new LinkedHashMap();
            for (Object obj3 : listPlus) {
                localDateTimeAtStartOfDay = DateExtensionsKt.toLocalDate(((PaysheetHourlyRowViewModel) obj3).getStartDateTime()).atStartOfDay();
                obj = linkedHashMap.get(localDateTimeAtStartOfDay);
                if (obj == null) {
                    obj = (List) new ArrayList();
                    linkedHashMap.put(localDateTimeAtStartOfDay, obj);
                }
                ((List) obj).add(obj3);
            }
            SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap);
            arrayList2 = new ArrayList();
            for (Map.Entry entry2 : sortedMap.entrySet()) {
                LocalDateTime localDateTime = (LocalDateTime) entry2.getKey();
                List list5 = (List) entry2.getValue();
                Intrinsics.checkNotNull(list5);
                List listSortedWith2 = CollectionsKt.sortedWith(list5, new Comparator() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$_init_$lambda$9$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((PaysheetHourlyRowViewModel) t).getStartDateTime(), ((PaysheetHourlyRowViewModel) t2).getStartDateTime());
                    }
                });
                String str3 = localDateTime.format(DateTimeFormatter.ofPattern("EEEE, M/d/yyyy"));
                int iHashCode = localDateTime.hashCode();
                Intrinsics.checkNotNull(str3);
                arrayList2.add(new PaysheetSectionViewModel(iHashCode, str3, this.isWorksheet, SnapshotStateKt.toMutableStateList(listSortedWith2), null, null, false, 112, null));
            }
            this.unfilteredItems.addAll(arrayList2);
            if (this.payRequests.isEmpty()) {
                list = listPlus;
            } else {
                arrayList3 = new ArrayList();
                otherPayRequestRowViewModel = null;
                otherPayRequestRowViewModel2 = null;
                lValueOf = null;
                lValueOf2 = null;
                for (PayRequest payRequest : this.payRequests) {
                    List list6 = listSortedWith;
                    List list7 = listPlus;
                    paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType());
                    if (paychangeRequestTypeCreate != null || !paychangeRequestTypeCreate.isLaborType()) {
                        l = lValueOf;
                        l2 = lValueOf2;
                        otherPayRequestRowViewModel3 = new OtherPayRequestRowViewModel(this.isPayRequestEnabled, payRequest, this.response.getPaysheet(), this.hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType);
                        if (PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType()) == PaychangeRequestType.ADVANCE) {
                            if (l != null || payRequest.getPayRequestId() > l.longValue()) {
                                lValueOf = Long.valueOf(payRequest.getPayRequestId());
                                otherPayRequestRowViewModel = otherPayRequestRowViewModel3;
                            } else {
                                lValueOf = l;
                            }
                            Unit unit7 = Unit.INSTANCE;
                            lValueOf2 = l2;
                        } else if (PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType()) == PaychangeRequestType.BONUS_ADJUSTMENT) {
                            if (l2 != null || payRequest.getPayRequestId() > l2.longValue()) {
                                lValueOf2 = Long.valueOf(payRequest.getPayRequestId());
                                otherPayRequestRowViewModel2 = otherPayRequestRowViewModel3;
                            } else {
                                lValueOf2 = l2;
                            }
                            Unit unit8 = Unit.INSTANCE;
                            lValueOf = l;
                        } else {
                            Boolean.valueOf(arrayList3.add(otherPayRequestRowViewModel3));
                        }
                        listSortedWith = list6;
                        listPlus = list7;
                    } else {
                        Iterator it8 = list6.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                l = lValueOf;
                                l2 = lValueOf2;
                                next = null;
                                break;
                            }
                            next = it8.next();
                            PaysheetSectionViewModel paysheetSectionViewModel2 = (PaysheetSectionViewModel) next;
                            Long repairOrderId = payRequest.getRepairOrderId();
                            Iterator it9 = it8;
                            if (repairOrderId != null) {
                                int id = paysheetSectionViewModel2.getId();
                                l = lValueOf;
                                l2 = lValueOf2;
                                if (id == ((int) repairOrderId.longValue())) {
                                    break;
                                }
                            } else {
                                l = lValueOf;
                                l2 = lValueOf2;
                            }
                            it8 = it9;
                            lValueOf = l;
                            lValueOf2 = l2;
                        }
                        PaysheetSectionViewModel paysheetSectionViewModel3 = (PaysheetSectionViewModel) next;
                        if (paysheetSectionViewModel3 == null) {
                            addLaborPayRequest$default(this, this.unfilteredItems, payRequest, this.isWorksheet, this.response.getPaysheet(), this.hasHRPay, null, 32, null);
                        } else {
                            Iterator<PaysheetRowViewModelBase> it10 = paysheetSectionViewModel3.getItems().iterator();
                            while (true) {
                                if (!it10.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it10.next();
                                PaysheetRowViewModelBase paysheetRowViewModelBase = next2;
                                PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel2 = paysheetRowViewModelBase instanceof PaysheetFlatRateRowViewModel ? (PaysheetFlatRateRowViewModel) paysheetRowViewModelBase : null;
                                if (paysheetFlatRateRowViewModel2 != null) {
                                    int id2 = paysheetFlatRateRowViewModel2.getLaborAccount().getId();
                                    Integer laborAccountId = payRequest.getLaborAccountId();
                                    if (laborAccountId != null && id2 == laborAccountId.intValue()) {
                                        break;
                                    }
                                }
                            }
                            PaysheetRowViewModelBase paysheetRowViewModelBase2 = next2;
                            if (paysheetRowViewModelBase2 != null) {
                                paysheetRowViewModelBase2.setPayRequest(payRequest);
                            } else {
                                addLaborPayRequest$default(this, this.unfilteredItems, payRequest, this.isWorksheet, this.response.getPaysheet(), this.hasHRPay, null, 32, null);
                            }
                        }
                        Unit unit9 = Unit.INSTANCE;
                    }
                    lValueOf = l;
                    lValueOf2 = l2;
                    listSortedWith = list6;
                    listPlus = list7;
                }
                list = listPlus;
                arrayList4 = arrayList3;
                if (arrayList4.isEmpty() || otherPayRequestRowViewModel != null || otherPayRequestRowViewModel2 != null) {
                    if (otherPayRequestRowViewModel2 != null) {
                        arrayList3.add(0, otherPayRequestRowViewModel2);
                        Unit unit10 = Unit.INSTANCE;
                        Unit unit11 = Unit.INSTANCE;
                    }
                    if (otherPayRequestRowViewModel != null) {
                        arrayList3.add(0, otherPayRequestRowViewModel);
                        Unit unit12 = Unit.INSTANCE;
                        Unit unit13 = Unit.INSTANCE;
                    }
                    this.unfilteredItems.add(new PaysheetSectionViewModel(PaysheetSectionViewModel.INSTANCE.getOtherPayRequestSectionId(), PaysheetSectionViewModel.INSTANCE.getOtherPayRequestTitle(), this.isWorksheet, SnapshotStateKt.toMutableStateList(arrayList4), null, null, true, 48, null));
                }
            }
            SnapshotStateList<PaysheetSectionViewModel> mutableStateList = SnapshotStateKt.toMutableStateList(this.unfilteredItems);
            this.items = mutableStateList;
            this._filteredSectionItemsFlow.setValue(mutableStateList);
            if (list3.isEmpty() && !list.isEmpty()) {
                String lowerCase7 = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase7, "hourly")) {
                    paysheetWageType = PaysheetWageType.HourlyFlatRate;
                } else {
                    paysheetWageType = PaysheetWageType.FlatRateHourly;
                }
                this.paysheetType = paysheetWageType;
            } else {
                lowerCase = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "hourly")) {
                    this.paysheetType = PaysheetWageType.Hourly;
                } else {
                    lowerCase2 = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase2, "salary")) {
                        this.paysheetType = PaysheetWageType.Salary;
                    }
                }
            }
            this.totalTeamAmount = Double.valueOf(teamPayTotalAmount);
            this.totalRegularHourlyAmount = doubleRef3.element;
            this.totalRegularFlatRateAmount = doubleRef.element;
            this.totalOtherPayAmount = d;
            this.totalSalaryAmount = this.response.getPaysheet().getSalaryPerPayPeriodAmount();
            if (this.isWorksheet || this.paysheetType == PaysheetWageType.Salary) {
                if (arrayList11.isEmpty()) {
                    totalsSectionViewModel5 = null;
                } else {
                    totalsSectionViewModel5 = new TotalsSectionViewModel("FLAT RATE / COMMISSION", Double.valueOf(doubleRef2.element), doubleRef.element, arrayList11, false, 16, null);
                }
                if (arrayList8.isEmpty()) {
                    totalsSectionViewModel6 = null;
                } else {
                    d2 = this.totalTeamAmount;
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    totalsSectionViewModel6 = new TotalsSectionViewModel("TEAM PAY", null, dDoubleValue, arrayList8, false, 16, null);
                }
                if (this.paysheetType == PaysheetWageType.Salary) {
                    totalsSectionViewModel7 = new TotalsSectionViewModel("SALARY", null, this.response.getPaysheet().getSalaryPerPayPeriodAmount(), null, this.isWorksheet);
                } else {
                    totalsSectionViewModel7 = null;
                }
                if (d5 == 0.0d) {
                    totalsSectionViewModel8 = null;
                } else {
                    totalsSectionViewModel8 = new TotalsSectionViewModel("BONUS", null, d5, null, false, 16, null);
                }
                if (advanceAmount == 0.0d) {
                    totalsSectionViewModel9 = null;
                } else {
                    totalsSectionViewModel9 = new TotalsSectionViewModel("ADVANCE", null, advanceAmount, null, false, 16, null);
                }
                guaranteeActualPayAmount = this.response.getPaysheet().getGuaranteeActualPayAmount();
                if (guaranteeActualPayAmount > 0.0d) {
                    totalsSectionViewModel10 = new TotalsSectionViewModel("GUARANTEE", null, guaranteeActualPayAmount, null, false, 16, null);
                } else {
                    totalsSectionViewModel10 = null;
                }
                PaysheetWageType paysheetWageType2 = this.paysheetType;
                boolean z5 = !this.response.getPaysheet().getAssignmentItems().isEmpty();
                if (this.response.getPaysheet().getTimecardItems().isEmpty() || !((timecards = this.response.getPaysheet().getTimecards()) == null || timecards.isEmpty())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                PaysheetTotalsViewModel paysheetTotalsViewModel = new PaysheetTotalsViewModel(paysheetWageType2, z5, z4, this.isWorksheet, this.currencyFormat, this.response.getPaysheet().getPaysheetTotalAmount(), totalsSectionViewModel5, totalsSectionViewModel6, totalsSectionViewModel2, totalsSectionViewModel3, totalsSectionViewModel4, totalsSectionViewModel7, totalsSectionViewModel8, totalsSectionViewModel9, totalsSectionViewModel10, totalsSectionViewModel);
                this.totalsVM = paysheetTotalsViewModel;
                this.internalTotalVM = paysheetTotalsViewModel;
            }
            configureEmptyView$default(this, false, false, 2, null);
            trackPaysheetLoaded();
        }
        totalsSectionViewModel2 = null;
        totalsSectionViewModel3 = null;
        totalsSectionViewModel4 = null;
        linkedHashMap = new LinkedHashMap();
        while (r9.hasNext()) {
            localDateTimeAtStartOfDay = DateExtensionsKt.toLocalDate(((PaysheetHourlyRowViewModel) obj3).getStartDateTime()).atStartOfDay();
            obj = linkedHashMap.get(localDateTimeAtStartOfDay);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(localDateTimeAtStartOfDay, obj);
            }
            ((List) obj).add(obj3);
        }
        SortedMap sortedMap2 = MapsKt.toSortedMap(linkedHashMap);
        arrayList2 = new ArrayList();
        while (r9.hasNext()) {
            LocalDateTime localDateTime2 = (LocalDateTime) entry2.getKey();
            List list8 = (List) entry2.getValue();
            Intrinsics.checkNotNull(list8);
            List listSortedWith3 = CollectionsKt.sortedWith(list8, new Comparator() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$_init_$lambda$9$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((PaysheetHourlyRowViewModel) t).getStartDateTime(), ((PaysheetHourlyRowViewModel) t2).getStartDateTime());
                }
            });
            String str4 = localDateTime2.format(DateTimeFormatter.ofPattern("EEEE, M/d/yyyy"));
            int iHashCode2 = localDateTime2.hashCode();
            Intrinsics.checkNotNull(str4);
            arrayList2.add(new PaysheetSectionViewModel(iHashCode2, str4, this.isWorksheet, SnapshotStateKt.toMutableStateList(listSortedWith3), null, null, false, 112, null));
        }
        this.unfilteredItems.addAll(arrayList2);
        if (this.payRequests.isEmpty()) {
            arrayList3 = new ArrayList();
            otherPayRequestRowViewModel = null;
            otherPayRequestRowViewModel2 = null;
            lValueOf = null;
            lValueOf2 = null;
            while (r10.hasNext()) {
                List list9 = listSortedWith;
                List list10 = listPlus;
                paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType());
                if (paychangeRequestTypeCreate != null) {
                    l = lValueOf;
                    l2 = lValueOf2;
                    otherPayRequestRowViewModel3 = new OtherPayRequestRowViewModel(this.isPayRequestEnabled, payRequest, this.response.getPaysheet(), this.hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType);
                    if (PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType()) == PaychangeRequestType.ADVANCE) {
                        if (l != null) {
                            lValueOf = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel = otherPayRequestRowViewModel3;
                        } else {
                            lValueOf = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel = otherPayRequestRowViewModel3;
                        }
                        Unit unit14 = Unit.INSTANCE;
                        lValueOf2 = l2;
                    } else if (PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType()) == PaychangeRequestType.BONUS_ADJUSTMENT) {
                        if (l2 != null) {
                            lValueOf2 = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel2 = otherPayRequestRowViewModel3;
                        } else {
                            lValueOf2 = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel2 = otherPayRequestRowViewModel3;
                        }
                        Unit unit15 = Unit.INSTANCE;
                        lValueOf = l;
                    } else {
                        Boolean.valueOf(arrayList3.add(otherPayRequestRowViewModel3));
                        lValueOf = l;
                        lValueOf2 = l2;
                    }
                } else {
                    l = lValueOf;
                    l2 = lValueOf2;
                    otherPayRequestRowViewModel3 = new OtherPayRequestRowViewModel(this.isPayRequestEnabled, payRequest, this.response.getPaysheet(), this.hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType);
                    if (PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType()) == PaychangeRequestType.ADVANCE) {
                        if (l != null) {
                            lValueOf = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel = otherPayRequestRowViewModel3;
                        } else {
                            lValueOf = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel = otherPayRequestRowViewModel3;
                        }
                        Unit unit16 = Unit.INSTANCE;
                        lValueOf2 = l2;
                    } else if (PaychangeRequestType.INSTANCE.create(payRequest.getPayRequestType()) == PaychangeRequestType.BONUS_ADJUSTMENT) {
                        if (l2 != null) {
                            lValueOf2 = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel2 = otherPayRequestRowViewModel3;
                        } else {
                            lValueOf2 = Long.valueOf(payRequest.getPayRequestId());
                            otherPayRequestRowViewModel2 = otherPayRequestRowViewModel3;
                        }
                        Unit unit17 = Unit.INSTANCE;
                        lValueOf = l;
                    } else {
                        Boolean.valueOf(arrayList3.add(otherPayRequestRowViewModel3));
                        lValueOf = l;
                        lValueOf2 = l2;
                    }
                }
                listSortedWith = list9;
                listPlus = list10;
            }
            list = listPlus;
            arrayList4 = arrayList3;
            if (arrayList4.isEmpty()) {
                if (otherPayRequestRowViewModel2 != null) {
                    arrayList3.add(0, otherPayRequestRowViewModel2);
                    Unit unit18 = Unit.INSTANCE;
                    Unit unit19 = Unit.INSTANCE;
                }
                if (otherPayRequestRowViewModel != null) {
                    arrayList3.add(0, otherPayRequestRowViewModel);
                    Unit unit110 = Unit.INSTANCE;
                    Unit unit111 = Unit.INSTANCE;
                }
                this.unfilteredItems.add(new PaysheetSectionViewModel(PaysheetSectionViewModel.INSTANCE.getOtherPayRequestSectionId(), PaysheetSectionViewModel.INSTANCE.getOtherPayRequestTitle(), this.isWorksheet, SnapshotStateKt.toMutableStateList(arrayList4), null, null, true, 48, null));
            } else {
                if (otherPayRequestRowViewModel2 != null) {
                    arrayList3.add(0, otherPayRequestRowViewModel2);
                    Unit unit112 = Unit.INSTANCE;
                    Unit unit113 = Unit.INSTANCE;
                }
                if (otherPayRequestRowViewModel != null) {
                    arrayList3.add(0, otherPayRequestRowViewModel);
                    Unit unit114 = Unit.INSTANCE;
                    Unit unit115 = Unit.INSTANCE;
                }
                this.unfilteredItems.add(new PaysheetSectionViewModel(PaysheetSectionViewModel.INSTANCE.getOtherPayRequestSectionId(), PaysheetSectionViewModel.INSTANCE.getOtherPayRequestTitle(), this.isWorksheet, SnapshotStateKt.toMutableStateList(arrayList4), null, null, true, 48, null));
            }
        } else {
            list = listPlus;
        }
        SnapshotStateList<PaysheetSectionViewModel> mutableStateList2 = SnapshotStateKt.toMutableStateList(this.unfilteredItems);
        this.items = mutableStateList2;
        this._filteredSectionItemsFlow.setValue(mutableStateList2);
        if (list3.isEmpty()) {
            lowerCase = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "hourly")) {
                this.paysheetType = PaysheetWageType.Hourly;
            } else {
                lowerCase2 = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, "salary")) {
                    this.paysheetType = PaysheetWageType.Salary;
                }
            }
        } else {
            lowerCase = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "hourly")) {
                this.paysheetType = PaysheetWageType.Hourly;
            } else {
                lowerCase2 = this.response.getPaysheet().getWagePayType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, "salary")) {
                    this.paysheetType = PaysheetWageType.Salary;
                }
            }
        }
        this.totalTeamAmount = Double.valueOf(teamPayTotalAmount);
        this.totalRegularHourlyAmount = doubleRef3.element;
        this.totalRegularFlatRateAmount = doubleRef.element;
        this.totalOtherPayAmount = d;
        this.totalSalaryAmount = this.response.getPaysheet().getSalaryPerPayPeriodAmount();
        if (this.isWorksheet) {
            if (arrayList11.isEmpty()) {
                totalsSectionViewModel5 = new TotalsSectionViewModel("FLAT RATE / COMMISSION", Double.valueOf(doubleRef2.element), doubleRef.element, arrayList11, false, 16, null);
            } else {
                totalsSectionViewModel5 = null;
            }
            if (arrayList8.isEmpty()) {
                d2 = this.totalTeamAmount;
                if (d2 != null) {
                    dDoubleValue = d2.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                totalsSectionViewModel6 = new TotalsSectionViewModel("TEAM PAY", null, dDoubleValue, arrayList8, false, 16, null);
            } else {
                totalsSectionViewModel6 = null;
            }
            if (this.paysheetType == PaysheetWageType.Salary) {
                totalsSectionViewModel7 = new TotalsSectionViewModel("SALARY", null, this.response.getPaysheet().getSalaryPerPayPeriodAmount(), null, this.isWorksheet);
            } else {
                totalsSectionViewModel7 = null;
            }
            if (d5 == 0.0d) {
                totalsSectionViewModel8 = null;
            } else {
                totalsSectionViewModel8 = new TotalsSectionViewModel("BONUS", null, d5, null, false, 16, null);
            }
            if (advanceAmount == 0.0d) {
                totalsSectionViewModel9 = null;
            } else {
                totalsSectionViewModel9 = new TotalsSectionViewModel("ADVANCE", null, advanceAmount, null, false, 16, null);
            }
            guaranteeActualPayAmount = this.response.getPaysheet().getGuaranteeActualPayAmount();
            if (guaranteeActualPayAmount > 0.0d) {
                totalsSectionViewModel10 = new TotalsSectionViewModel("GUARANTEE", null, guaranteeActualPayAmount, null, false, 16, null);
            } else {
                totalsSectionViewModel10 = null;
            }
            PaysheetWageType paysheetWageType3 = this.paysheetType;
            boolean z6 = !this.response.getPaysheet().getAssignmentItems().isEmpty();
            if (this.response.getPaysheet().getTimecardItems().isEmpty()) {
                z4 = true;
            } else {
                z4 = true;
            }
            PaysheetTotalsViewModel paysheetTotalsViewModel2 = new PaysheetTotalsViewModel(paysheetWageType3, z6, z4, this.isWorksheet, this.currencyFormat, this.response.getPaysheet().getPaysheetTotalAmount(), totalsSectionViewModel5, totalsSectionViewModel6, totalsSectionViewModel2, totalsSectionViewModel3, totalsSectionViewModel4, totalsSectionViewModel7, totalsSectionViewModel8, totalsSectionViewModel9, totalsSectionViewModel10, totalsSectionViewModel);
            this.totalsVM = paysheetTotalsViewModel2;
            this.internalTotalVM = paysheetTotalsViewModel2;
        } else {
            if (arrayList11.isEmpty()) {
                totalsSectionViewModel5 = new TotalsSectionViewModel("FLAT RATE / COMMISSION", Double.valueOf(doubleRef2.element), doubleRef.element, arrayList11, false, 16, null);
            } else {
                totalsSectionViewModel5 = null;
            }
            if (arrayList8.isEmpty()) {
                d2 = this.totalTeamAmount;
                if (d2 != null) {
                    dDoubleValue = d2.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                totalsSectionViewModel6 = new TotalsSectionViewModel("TEAM PAY", null, dDoubleValue, arrayList8, false, 16, null);
            } else {
                totalsSectionViewModel6 = null;
            }
            if (this.paysheetType == PaysheetWageType.Salary) {
                totalsSectionViewModel7 = new TotalsSectionViewModel("SALARY", null, this.response.getPaysheet().getSalaryPerPayPeriodAmount(), null, this.isWorksheet);
            } else {
                totalsSectionViewModel7 = null;
            }
            if (d5 == 0.0d) {
                totalsSectionViewModel8 = null;
            } else {
                totalsSectionViewModel8 = new TotalsSectionViewModel("BONUS", null, d5, null, false, 16, null);
            }
            if (advanceAmount == 0.0d) {
                totalsSectionViewModel9 = null;
            } else {
                totalsSectionViewModel9 = new TotalsSectionViewModel("ADVANCE", null, advanceAmount, null, false, 16, null);
            }
            guaranteeActualPayAmount = this.response.getPaysheet().getGuaranteeActualPayAmount();
            if (guaranteeActualPayAmount > 0.0d) {
                totalsSectionViewModel10 = new TotalsSectionViewModel("GUARANTEE", null, guaranteeActualPayAmount, null, false, 16, null);
            } else {
                totalsSectionViewModel10 = null;
            }
            PaysheetWageType paysheetWageType4 = this.paysheetType;
            boolean z7 = !this.response.getPaysheet().getAssignmentItems().isEmpty();
            if (this.response.getPaysheet().getTimecardItems().isEmpty()) {
                z4 = true;
            } else {
                z4 = true;
            }
            PaysheetTotalsViewModel paysheetTotalsViewModel3 = new PaysheetTotalsViewModel(paysheetWageType4, z7, z4, this.isWorksheet, this.currencyFormat, this.response.getPaysheet().getPaysheetTotalAmount(), totalsSectionViewModel5, totalsSectionViewModel6, totalsSectionViewModel2, totalsSectionViewModel3, totalsSectionViewModel4, totalsSectionViewModel7, totalsSectionViewModel8, totalsSectionViewModel9, totalsSectionViewModel10, totalsSectionViewModel);
            this.totalsVM = paysheetTotalsViewModel3;
            this.internalTotalVM = paysheetTotalsViewModel3;
        }
        configureEmptyView$default(this, false, false, 2, null);
        trackPaysheetLoaded();
    }

    /* JADX INFO: renamed from: isPayRequestEnabled, reason: from getter */
    public final boolean getIsPayRequestEnabled() {
        return this.isPayRequestEnabled;
    }

    public final boolean getHasHRPay() {
        return this.hasHRPay;
    }

    public final GetPaysheetByIdResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: isWorksheet, reason: from getter */
    public final boolean getIsWorksheet() {
        return this.isWorksheet;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final IAndroidPendoService getPendoService() {
        return this.pendoService;
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    public final ICorePayrollManagementService getPayrollService() {
        return this.payrollService;
    }

    public final IWorkfileService getWorkfileService() {
        return this.workfileService;
    }

    public final ApplicationDialog getAppDialog() {
        return this.appDialog;
    }

    public /* synthetic */ PaysheetViewModel(boolean z, boolean z2, GetPaysheetByIdResponse getPaysheetByIdResponse, boolean z3, IAnalyticsService iAnalyticsService, IAndroidPendoService iAndroidPendoService, AppViewModel appViewModel, ICorePayrollManagementService iCorePayrollManagementService, IWorkfileService iWorkfileService, ApplicationDialog applicationDialog, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, getPaysheetByIdResponse, z3, iAnalyticsService, iAndroidPendoService, appViewModel, iCorePayrollManagementService, iWorkfileService, applicationDialog, (i & 1024) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<PayRequest> getPayRequests() {
        return this.payRequests;
    }

    public final PayChangeRequestViewModel getChangeRequestVM() {
        return this.changeRequestVM;
    }

    public final void setChangeRequestVM(PayChangeRequestViewModel payChangeRequestViewModel) {
        this.changeRequestVM = payChangeRequestViewModel;
    }

    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: isApproved, reason: from getter */
    public final boolean getIsApproved() {
        return this.isApproved;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPaysheetTotal() {
        return this.paysheetTotal;
    }

    public final void setPaysheetTotal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paysheetTotal = str;
    }

    /* JADX INFO: renamed from: isPendingLabelVisible, reason: from getter */
    public final boolean getIsPendingLabelVisible() {
        return this.isPendingLabelVisible;
    }

    public final PaysheetWageType getPaysheetType() {
        return this.paysheetType;
    }

    public final void setPaysheetType(PaysheetWageType paysheetWageType) {
        Intrinsics.checkNotNullParameter(paysheetWageType, "<set-?>");
        this.paysheetType = paysheetWageType;
    }

    public final CCCTabBarViewModel getFilterVM() {
        return this.filterVM;
    }

    public final SnapshotStateList<PaysheetSectionViewModel> getItems() {
        return this.items;
    }

    public final void setItems(SnapshotStateList<PaysheetSectionViewModel> snapshotStateList) {
        Intrinsics.checkNotNullParameter(snapshotStateList, "<set-?>");
        this.items = snapshotStateList;
    }

    public final StateFlow<List<PaysheetSectionViewModel>> getFilteredSectionItemsFlow() {
        return this._filteredSectionItemsFlow;
    }

    public final PaysheetTotalsViewModel getTotalsVM() {
        return this.totalsVM;
    }

    public final void setTotalsVM(PaysheetTotalsViewModel paysheetTotalsViewModel) {
        this.totalsVM = paysheetTotalsViewModel;
    }

    public final StateFlow<EmptyPaysheetViewModel> getEmptyPaysheetViewModelFlow() {
        return this.emptyPaysheetViewModelFlow;
    }

    private final void setEmptyPaysheetViewModel(EmptyPaysheetViewModel emptyPaysheetViewModel) {
        this.emptyPaysheetViewModel = emptyPaysheetViewModel;
        this._emptyPaysheetViewModelFlow.setValue(emptyPaysheetViewModel);
    }

    public final Double getTotalTeamAmount() {
        return this.totalTeamAmount;
    }

    public final double getTotalSalaryAmount() {
        return this.totalSalaryAmount;
    }

    public final double getTotalRegularHourlyAmount() {
        return this.totalRegularHourlyAmount;
    }

    public final double getTotalRegularFlatRateAmount() {
        return this.totalRegularFlatRateAmount;
    }

    public final double getTotalOtherPayAmount() {
        return this.totalOtherPayAmount;
    }

    public final StateFlow<Boolean> getShouldDisplayFooterView() {
        return this.shouldDisplayFooterView;
    }

    static final PaysheetFlatRateRowViewModel _init_$lambda$2(Ref.DoubleRef doubleRef, Ref.DoubleRef doubleRef2, List list, PaysheetViewModel paysheetViewModel, PaysheetAssignmentItem assignItem) {
        Object next;
        Intrinsics.checkNotNullParameter(assignItem, "assignItem");
        if (assignItem.isSelected()) {
            doubleRef.element += assignItem.getPayAmount();
            doubleRef2.element += assignItem.getPayHours();
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TotalsSectionItemViewModel) next).getTitle(), assignItem.getLaborAccount().getName()));
            TotalsSectionItemViewModel totalsSectionItemViewModel = (TotalsSectionItemViewModel) next;
            if (totalsSectionItemViewModel != null) {
                totalsSectionItemViewModel.add(assignItem.getPayHours(), assignItem.getPayAmount());
            } else {
                list.add(new TotalsSectionItemViewModel(assignItem.getLaborAccount().getName(), assignItem.getPayHours(), assignItem.getPayAmount()));
            }
        }
        boolean z = paysheetViewModel.isPayRequestEnabled;
        long id = paysheetViewModel.response.getPaysheet().getId();
        boolean z2 = paysheetViewModel.isWorksheet;
        DecimalFormat decimalFormat = paysheetViewModel.numberFormat;
        DecimalFormat decimalFormat2 = paysheetViewModel.currencyFormat;
        NumberFormat percentageFormat = paysheetViewModel.percentageFormat;
        Intrinsics.checkNotNullExpressionValue(percentageFormat, "percentageFormat");
        return new PaysheetFlatRateRowViewModel(z, assignItem, id, z2, decimalFormat, decimalFormat2, percentageFormat, paysheetViewModel.appDialog, paysheetViewModel.analyticsService, paysheetViewModel.payrollService, paysheetViewModel.appViewModel, paysheetViewModel.workfileService);
    }

    static final PaysheetHourlyRowViewModel _init_$lambda$6(Ref.DoubleRef doubleRef, Ref.DoubleRef doubleRef2, Ref.DoubleRef doubleRef3, Ref.DoubleRef doubleRef4, Ref.DoubleRef doubleRef5, Ref.DoubleRef doubleRef6, PaysheetViewModel paysheetViewModel, PaysheetTimeCardItem timeCardItem) {
        Intrinsics.checkNotNullParameter(timeCardItem, "timeCardItem");
        if (timeCardItem.isSelected()) {
            doubleRef.element += timeCardItem.getHours() * timeCardItem.getHourlyRateAmount();
            doubleRef2.element += timeCardItem.getHours();
            doubleRef3.element += timeCardItem.getOvertime1Hours() * timeCardItem.getOvertime1Rate();
            doubleRef4.element += timeCardItem.getOvertime1Hours();
            doubleRef5.element += timeCardItem.getOvertime2Hours() * timeCardItem.getOvertime2Rate();
            doubleRef6.element += timeCardItem.getOvertime2Hours();
        }
        return new PaysheetHourlyRowViewModel(paysheetViewModel.isPayRequestEnabled, timeCardItem, paysheetViewModel.numberFormat, paysheetViewModel.currencyFormat, paysheetViewModel.appDialog, paysheetViewModel.analyticsService, paysheetViewModel.payrollService, paysheetViewModel.appViewModel);
    }

    static final PaysheetHourlyRowViewModel _init_$lambda$7(Ref.DoubleRef doubleRef, Ref.DoubleRef doubleRef2, Ref.DoubleRef doubleRef3, Ref.DoubleRef doubleRef4, Ref.DoubleRef doubleRef5, Ref.DoubleRef doubleRef6, PaysheetViewModel paysheetViewModel, PaysheetModernTimecardItem timecardItem) {
        Intrinsics.checkNotNullParameter(timecardItem, "timecardItem");
        if (timecardItem.isSelected()) {
            doubleRef.element += timecardItem.getHours() * timecardItem.getHourlyRateAmount();
            doubleRef2.element += timecardItem.getHours();
            doubleRef3.element += timecardItem.getOvertime1Hours() * timecardItem.getOvertime1Rate();
            doubleRef4.element += timecardItem.getOvertime1Hours();
            doubleRef5.element += timecardItem.getOvertime2Hours() * timecardItem.getOvertime2Rate();
            doubleRef6.element += timecardItem.getOvertime2Hours();
        }
        return new PaysheetHourlyRowViewModel(paysheetViewModel.isPayRequestEnabled, timecardItem, paysheetViewModel.numberFormat, paysheetViewModel.currencyFormat, paysheetViewModel.appDialog, paysheetViewModel.analyticsService, paysheetViewModel.payrollService, paysheetViewModel.appViewModel);
    }

    private final void trackPaysheetLoaded() {
        String str;
        String str2 = this.isWorksheet ? EventNames.EVENT_NAME_WORKSHEET_LOADED : EventNames.EVENT_NAME_PAYSHEET_LOADED;
        int i = WhenMappings.$EnumSwitchMapping$0[this.paysheetType.ordinal()];
        if (i == 1) {
            str = "salary";
        } else if (i == 2) {
            str = "flat";
        } else if (i == 3) {
            str = "hourly";
        } else {
            str = i != 4 ? "" : "mixed";
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, str2, str);
    }

    public final void onTabChanged(CCCTabViewModel tabMode) {
        Intrinsics.checkNotNullParameter(tabMode, "tabMode");
        this.filterVM.updateSelectedTab(tabMode);
        if (tabMode.getId() != this.selectedTabType.ordinal()) {
            this.selectedTabType = PaysheetTabTitle.INSTANCE.toType(tabMode.getId());
            onFilter(tabMode.getId());
        }
        this._shouldDisplayFooterView.setValue(Boolean.valueOf((this.selectedTabType == PaysheetTabTitle.Unpaid || this.selectedTabType == PaysheetTabTitle.Requests) ? false : true));
    }

    static /* synthetic */ void onFilter$filter$default(PaysheetViewModel paysheetViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        onFilter$filter(paysheetViewModel, z, z2);
    }

    private static final void onFilter$filter(PaysheetViewModel paysheetViewModel, final boolean z, final boolean z2) {
        List listCompactMap = CollectionExtensionsKt.compactMap(paysheetViewModel.unfilteredItems, new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaysheetViewModel.onFilter$filter$lambda$0(z2, z, (PaysheetSectionViewModel) obj);
            }
        });
        paysheetViewModel.items.clear();
        paysheetViewModel.items.addAll(listCompactMap);
    }

    static final PaysheetSectionViewModel onFilter$filter$lambda$0(boolean z, boolean z2, PaysheetSectionViewModel paysheetSectionViewModel) {
        boolean hasPaidHours;
        Intrinsics.checkNotNullParameter(paysheetSectionViewModel, "paysheetSectionViewModel");
        if (z) {
            SnapshotStateList<PaysheetRowViewModelBase> items = paysheetSectionViewModel.getItems();
            ArrayList arrayList = new ArrayList();
            for (PaysheetRowViewModelBase paysheetRowViewModelBase : items) {
                if (paysheetRowViewModelBase.getPayRequest() != null) {
                    arrayList.add(paysheetRowViewModelBase);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                return null;
            }
            return new PaysheetSectionViewModel(paysheetSectionViewModel.getId(), paysheetSectionViewModel.getTitle(), paysheetSectionViewModel.getIsWorksheet(), SnapshotStateKt.toMutableStateList(arrayList2), paysheetSectionViewModel.getVehicleDetails(), paysheetSectionViewModel.getPhase(), paysheetSectionViewModel.getIsOtherSection());
        }
        SnapshotStateList<PaysheetRowViewModelBase> items2 = paysheetSectionViewModel.getItems();
        ArrayList arrayList3 = new ArrayList();
        for (PaysheetRowViewModelBase paysheetRowViewModelBase2 : items2) {
            PaysheetRowViewModelBase paysheetRowViewModelBase3 = paysheetRowViewModelBase2;
            PaysheetPayableRowViewModel paysheetPayableRowViewModel = paysheetRowViewModelBase3 instanceof PaysheetPayableRowViewModel ? (PaysheetPayableRowViewModel) paysheetRowViewModelBase3 : null;
            if (paysheetPayableRowViewModel != null) {
                hasPaidHours = z2 ? paysheetPayableRowViewModel.getHasPaidHours() : paysheetPayableRowViewModel.getHasUnpaidHours();
            } else {
                hasPaidHours = false;
            }
            if (hasPaidHours) {
                arrayList3.add(paysheetRowViewModelBase2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return null;
        }
        return new PaysheetSectionViewModel(paysheetSectionViewModel.getId(), paysheetSectionViewModel.getTitle(), paysheetSectionViewModel.getIsWorksheet(), SnapshotStateKt.toMutableStateList(arrayList4), paysheetSectionViewModel.getVehicleDetails(), paysheetSectionViewModel.getPhase(), paysheetSectionViewModel.getIsOtherSection());
    }

    private final void onFilter(int tabId) {
        configureEmptyView(tabId == 2, tabId == 3);
        if (tabId == 0) {
            this.totalsVM = this.internalTotalVM;
            this.items = SnapshotStateKt.toMutableStateList(this.unfilteredItems);
        } else if (tabId == 1) {
            this.totalsVM = this.internalTotalVM;
            onFilter$filter$default(this, true, false, 4, null);
        } else if (tabId == 2) {
            this.totalsVM = null;
            onFilter$filter$default(this, false, false, 4, null);
        } else if (tabId == 3) {
            this.totalsVM = null;
            onFilter$filter(this, false, true);
        }
        this._filteredSectionItemsFlow.setValue(this.items);
    }

    static /* synthetic */ void configureEmptyView$default(PaysheetViewModel paysheetViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        paysheetViewModel.configureEmptyView(z, z2);
    }

    private final void configureEmptyView(boolean isUnpaidFilterSelected, boolean isRequestsFilterSelected) {
        if (isRequestsFilterSelected) {
            setEmptyPaysheetViewModel(new EmptyPaysheetViewModel(PaysheetEmptyType.NoPayChangeRequests));
            return;
        }
        if (this.paysheetType == PaysheetWageType.FlatRate || this.paysheetType == PaysheetWageType.FlatRateHourly) {
            setEmptyPaysheetViewModel(new EmptyPaysheetViewModel(isUnpaidFilterSelected ? PaysheetEmptyType.NoUnpaidLabor : PaysheetEmptyType.NoLabor));
            return;
        }
        if (this.paysheetType == PaysheetWageType.Hourly || this.paysheetType == PaysheetWageType.HourlyFlatRate) {
            setEmptyPaysheetViewModel(new EmptyPaysheetViewModel(isUnpaidFilterSelected ? PaysheetEmptyType.NoUnpaidTimeCards : PaysheetEmptyType.NoTimeCards));
            return;
        }
        if (this.paysheetType == PaysheetWageType.Salary && isUnpaidFilterSelected) {
            setEmptyPaysheetViewModel(new EmptyPaysheetViewModel(PaysheetEmptyType.NoUnpaidItems));
        } else if (this.emptyPaysheetViewModel != null) {
            setEmptyPaysheetViewModel(null);
        }
    }

    public final PaysheetFlatRateRowViewModel getLaborAssignment(long roId, LaborAccount laborAccount) {
        Intrinsics.checkNotNullParameter(laborAccount, "laborAccount");
        Iterator<PaysheetSectionViewModel> it = this.unfilteredItems.iterator();
        while (it.hasNext()) {
            for (PaysheetRowViewModelBase paysheetRowViewModelBase : it.next().getItems()) {
                if (paysheetRowViewModelBase instanceof PaysheetFlatRateRowViewModel) {
                    PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel = (PaysheetFlatRateRowViewModel) paysheetRowViewModelBase;
                    int id = paysheetFlatRateRowViewModel.getLaborAccount().getId();
                    int id2 = laborAccount.getId();
                    if (paysheetFlatRateRowViewModel.getRoId() == roId && id == id2) {
                        return paysheetFlatRateRowViewModel;
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ void getPaychangeRequestModel$default(PaysheetViewModel paysheetViewModel, PayChangeRequestDelegate payChangeRequestDelegate, AppViewModel appViewModel, OneCoreApiProvider oneCoreApiProvider, MyPayDashboardContext myPayDashboardContext, PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel, int i, Object obj) {
        if ((i & 16) != 0) {
            paysheetFlatRateRowViewModel = null;
        }
        paysheetViewModel.getPaychangeRequestModel(payChangeRequestDelegate, appViewModel, oneCoreApiProvider, myPayDashboardContext, paysheetFlatRateRowViewModel);
    }

    public final void getPaychangeRequestModel(PayChangeRequestDelegate delegate, AppViewModel appVM, OneCoreApiProvider corePayrollMgmtApiProvider, MyPayDashboardContext dashboardContext, PaysheetFlatRateRowViewModel flatRateRowViewModel) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(corePayrollMgmtApiProvider, "corePayrollMgmtApiProvider");
        Intrinsics.checkNotNullParameter(dashboardContext, "dashboardContext");
        ApplicationDialog applicationDialog = this.appDialog;
        IAnalyticsService iAnalyticsService = this.analyticsService;
        this.changeRequestVM = new PayChangeRequestViewModel(delegate, appVM, new CorePayrollManagementService(corePayrollMgmtApiProvider), new PayChangeRequestTypeFactory(dashboardContext, this.paysheetType.toPayType()), flatRateRowViewModel, applicationDialog, iAnalyticsService);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$getPaychangeRequestModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaysheetViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$getPaychangeRequestModel$1", f = "PaysheetViewModel.kt", i = {0, 0, 0}, l = {952}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {953}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaysheetViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$getPaychangeRequestModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaysheetViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "createdRequest", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/CreatedNewPayRequest;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$getPaychangeRequestModel$1$1", f = "PaysheetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01221 extends SuspendLambda implements Function2<CreatedNewPayRequest, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaysheetViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01221(PaysheetViewModel paysheetViewModel, Continuation<? super C01221> continuation) {
                super(2, continuation);
                this.this$0 = paysheetViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01221 c01221 = new C01221(this.this$0, continuation);
                c01221.L$0 = obj;
                return c01221;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CreatedNewPayRequest createdNewPayRequest, Continuation<? super Unit> continuation) {
                return ((C01221) create(createdNewPayRequest, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                PayRequest payRequest;
                CreatedNewPayRequest createdNewPayRequest = (CreatedNewPayRequest) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaychangeRequestType paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create((createdNewPayRequest == null || (payRequest = createdNewPayRequest.getPayRequest()) == null) ? null : payRequest.getPayRequestType());
                if (paychangeRequestTypeCreate != null) {
                    PaysheetViewModel paysheetViewModel = this.this$0;
                    if (paychangeRequestTypeCreate.isLaborType()) {
                        Intrinsics.checkNotNull(createdNewPayRequest);
                        paysheetViewModel.onAddLaborPayRequest(createdNewPayRequest);
                    } else {
                        Intrinsics.checkNotNull(createdNewPayRequest);
                        paysheetViewModel.onAddOtherPayRequest(createdNewPayRequest);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<CreatedNewPayRequest> createdPayRequestFlow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PayChangeRequestViewModel changeRequestVM = PaysheetViewModel.this.getChangeRequestVM();
                if (changeRequestVM == null || (createdPayRequestFlow = changeRequestVM.getCreatedPayRequestFlow()) == null) {
                    return Unit.INSTANCE;
                }
                StateFlow<CreatedNewPayRequest> stateFlow = createdPayRequestFlow;
                C01221 c01221 = new C01221(PaysheetViewModel.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(stateFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(c01221);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) stateFlow, (Function2) c01221, (Continuation<? super Unit>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new IllegalStateException("SharedFlow never completes, this call should never return.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddLaborPayRequest(CreatedNewPayRequest createdRequest) {
        addLaborPayRequest(this.unfilteredItems, createdRequest.getPayRequest(), this.isWorksheet, this.response.getPaysheet(), this.hasHRPay, createdRequest.getVehicleDescription());
        onFilter(this.filterVM.getCurrentlySelectedTabFlow().getValue().getId());
    }

    static /* synthetic */ void addLaborPayRequest$default(PaysheetViewModel paysheetViewModel, SnapshotStateList snapshotStateList, PayRequest payRequest, boolean z, PaysheetBase paysheetBase, boolean z2, String str, int i, Object obj) {
        if ((i & 32) != 0) {
            str = null;
        }
        paysheetViewModel.addLaborPayRequest(snapshotStateList, payRequest, z, paysheetBase, z2, str);
    }

    private final void addLaborPayRequest(SnapshotStateList<PaysheetSectionViewModel> sections, final PayRequest request, boolean isWorksheet, PaysheetBase paysheet, boolean hasHRPay, String vehicleDescription) {
        PaysheetSectionViewModel next;
        int iNextIndex;
        int id;
        Long repairOrderId;
        Iterator<PaysheetSectionViewModel> it = sections.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            id = next.getId();
            repairOrderId = request.getRepairOrderId();
            Intrinsics.checkNotNull(repairOrderId);
        } while (id != ((int) repairOrderId.longValue()));
        PaysheetSectionViewModel paysheetSectionViewModel = next;
        if (paysheetSectionViewModel != null) {
            CollectionsKt.removeAll((List) paysheetSectionViewModel.getItems(), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(PaysheetViewModel.addLaborPayRequest$lambda$1(request, (PaysheetRowViewModelBase) obj));
                }
            });
            paysheetSectionViewModel.getItems().add(new LaborPayRequestRowViewModel(this.isPayRequestEnabled, request, paysheet, hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType));
            return;
        }
        LaborPayRequestRowViewModel laborPayRequestRowViewModel = new LaborPayRequestRowViewModel(this.isPayRequestEnabled, request, paysheet, hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType);
        Long repairOrderId2 = request.getRepairOrderId();
        Intrinsics.checkNotNull(repairOrderId2);
        int iLongValue = (int) repairOrderId2.longValue();
        String repairOrderNumber = request.getRepairOrderNumber();
        if (repairOrderNumber == null) {
            repairOrderNumber = "";
        }
        PaysheetSectionViewModel paysheetSectionViewModel2 = new PaysheetSectionViewModel(iLongValue, "RO# " + repairOrderNumber, isWorksheet, SnapshotStateKt.mutableStateListOf(laborPayRequestRowViewModel), vehicleDescription, null, false, 64, null);
        SnapshotStateList<PaysheetSectionViewModel> snapshotStateList = sections;
        ListIterator<PaysheetSectionViewModel> listIterator = snapshotStateList.listIterator(snapshotStateList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (listIterator.previous().getId() == PaysheetSectionViewModel.INSTANCE.getOtherPayRequestSectionId()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            sections.add(iNextIndex, paysheetSectionViewModel2);
        } else {
            sections.add(paysheetSectionViewModel2);
        }
    }

    static final boolean addLaborPayRequest$lambda$1(PayRequest payRequest, PaysheetRowViewModelBase item) {
        Intrinsics.checkNotNullParameter(item, "item");
        PayRequest payRequest2 = item.getPayRequest();
        if (!Intrinsics.areEqual(payRequest2 != null ? payRequest2.getLaborAccountId() : null, payRequest.getLaborAccountId())) {
            return false;
        }
        PayRequest payRequest3 = item.getPayRequest();
        return Intrinsics.areEqual(payRequest3 != null ? payRequest3.getPayRequestType() : null, PaychangeRequestType.MISSING_LABOR.getApiValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddOtherPayRequest(CreatedNewPayRequest createdRequest) {
        PaysheetSectionViewModel paysheetSectionViewModelPrevious;
        SnapshotStateList<PaysheetSectionViewModel> snapshotStateList = this.unfilteredItems;
        ListIterator<PaysheetSectionViewModel> listIterator = snapshotStateList.listIterator(snapshotStateList.size());
        do {
            if (!listIterator.hasPrevious()) {
                paysheetSectionViewModelPrevious = null;
                break;
            }
            paysheetSectionViewModelPrevious = listIterator.previous();
        } while (paysheetSectionViewModelPrevious.getId() != PaysheetSectionViewModel.INSTANCE.getOtherPayRequestSectionId());
        PaysheetSectionViewModel paysheetSectionViewModel = paysheetSectionViewModelPrevious;
        if (paysheetSectionViewModel != null) {
            if (Intrinsics.areEqual(createdRequest.getPayRequest().getPayRequestType(), PaychangeRequestType.ADVANCE.getApiValue())) {
                CollectionsKt.removeAll((List) paysheetSectionViewModel.getItems(), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(PaysheetViewModel.onAddOtherPayRequest$lambda$1((PaysheetRowViewModelBase) obj));
                    }
                });
            } else if (Intrinsics.areEqual(createdRequest.getPayRequest().getPayRequestType(), PaychangeRequestType.BONUS_ADJUSTMENT.getApiValue()) && !this.hasHRPay) {
                CollectionsKt.removeAll((List) paysheetSectionViewModel.getItems(), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(PaysheetViewModel.onAddOtherPayRequest$lambda$2((PaysheetRowViewModelBase) obj));
                    }
                });
            }
            paysheetSectionViewModel.getItems().add(new OtherPayRequestRowViewModel(this.isPayRequestEnabled, createdRequest.getPayRequest(), this.response.getPaysheet(), this.hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType));
        } else {
            this.unfilteredItems.add(new PaysheetSectionViewModel(PaysheetSectionViewModel.INSTANCE.getOtherPayRequestSectionId(), PaysheetSectionViewModel.INSTANCE.getOtherPayRequestTitle(), this.isWorksheet, SnapshotStateKt.mutableStateListOf(new OtherPayRequestRowViewModel(this.isPayRequestEnabled, createdRequest.getPayRequest(), this.response.getPaysheet(), this.hasHRPay, this.appDialog, this.analyticsService, this.payrollService, this.appViewModel, this.paysheetType)), null, null, true, 48, null));
        }
        onFilter(this.filterVM.getCurrentlySelectedTabFlow().getValue().getId());
    }

    static final boolean onAddOtherPayRequest$lambda$1(PaysheetRowViewModelBase item) {
        Intrinsics.checkNotNullParameter(item, "item");
        PayRequest payRequest = item.getPayRequest();
        return Intrinsics.areEqual(payRequest != null ? payRequest.getPayRequestType() : null, PaychangeRequestType.ADVANCE.getApiValue());
    }

    static final boolean onAddOtherPayRequest$lambda$2(PaysheetRowViewModelBase item) {
        Intrinsics.checkNotNullParameter(item, "item");
        PayRequest payRequest = item.getPayRequest();
        return Intrinsics.areEqual(payRequest != null ? payRequest.getPayRequestType() : null, PaychangeRequestType.BONUS_ADJUSTMENT.getApiValue());
    }

    public final void trackAddPaySheetFromTopBarEvent() {
        IAndroidPendoService.track$default(this.pendoService, "add-pay-request-button", null, 2, null);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAYREQUEST_ADD, "paysheet");
    }
}
