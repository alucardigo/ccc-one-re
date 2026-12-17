package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.android.ApplicationDialog;
import io.ktor.http.LinkHeader;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010s\u001a\u00020tH\u0002J\b\u0010u\u001a\u00020tH\u0002J\u0012\u0010v\u001a\u00020t2\b\u0010w\u001a\u0004\u0018\u00010lH\u0002J\u001c\u0010x\u001a\u00020t2\b\u0010y\u001a\u0004\u0018\u00010z2\b\u0010{\u001a\u0004\u0018\u00010\\H\u0002J\b\u0010|\u001a\u00020tH\u0002J\u0010\u0010}\u001a\u00020t2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0007\u0010\u0080\u0001\u001a\u00020tJ\u0010\u0010\u0081\u0001\u001a\u00020tH\u0086@¢\u0006\u0003\u0010\u0082\u0001J\u0007\u0010\u0083\u0001\u001a\u00020tJ\u0007\u0010\u0084\u0001\u001a\u00020tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0019X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\u001a\u0010F\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020PX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010U\u001a\b\u0012\u0004\u0012\u00020)0VX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020)0X¢\u0006\b\n\u0000\u001a\u0004\bW\u0010YR\u001a\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[0VX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[0X¢\u0006\b\n\u0000\u001a\u0004\b^\u0010YR*\u0010a\u001a\b\u0012\u0004\u0012\u00020\\0`2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\\0`@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bb\u0010cR\u0016\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0VX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0X¢\u0006\b\n\u0000\u001a\u0004\bg\u0010YR\"\u0010h\u001a\u0004\u0018\u00010e2\b\u0010_\u001a\u0004\u0018\u00010e@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bi\u0010jR\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010m\u001a\u00020nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006\u0085\u0001"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;", "Landroidx/lifecycle/ViewModel;", "delegate", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "corePayrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "requestTypeFactory", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/IPayChangeRequestTypeFactory;", "existingLaborAssignment", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/IPayChangeRequestTypeFactory;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "currencyFormat", "Ljava/text/DecimalFormat;", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "workerId", "", "userId", "", "paysheetId", "Ljava/lang/Long;", "selectedPayAdjustmentItem", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "types", "", "getTypes", "()Ljava/util/List;", "isConvertingToPayAdjusment", "", "requestTypeFieldVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;", "getRequestTypeFieldVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;", "setRequestTypeFieldVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;)V", "roFieldVM", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "getRoFieldVM", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "setRoFieldVM", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;)V", "laborTypeFieldVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestLaborTypeViewModel;", "getLaborTypeFieldVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestLaborTypeViewModel;", "setLaborTypeFieldVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestLaborTypeViewModel;)V", "assignedHoursFieldVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestHoursFieldVM;", "getAssignedHoursFieldVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestHoursFieldVM;", "setAssignedHoursFieldVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestHoursFieldVM;)V", "unpaidHoursFieldVM", "getUnpaidHoursFieldVM", "setUnpaidHoursFieldVM", "hoursFieldVM", "getHoursFieldVM", "setHoursFieldVM", "amountFieldVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;", "getAmountFieldVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;", "setAmountFieldVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;)V", "commentsFieldVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestCommentsVM;", "getCommentsFieldVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestCommentsVM;", "setCommentsFieldVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestCommentsVM;)V", "_isSubmitButtonEnabledFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isSubmitButtonEnabledFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_requestFieldsFlow", "", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "requestFieldsFlow", "getRequestFieldsFlow", "newValue", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "requestFields", "setRequestFields", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)V", "_createdPayRequestFlow", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/CreatedNewPayRequest;", "createdPayRequestFlow", "getCreatedPayRequestFlow", "createdPayRequest", "setCreatedPayRequest", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/CreatedNewPayRequest;)V", "selectedRequestType", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PaychangeRequestType;", "payChangeMissingFormFieldROVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingFormFieldROVM;", "getPayChangeMissingFormFieldROVM", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingFormFieldROVM;", "setPayChangeMissingFormFieldROVM", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingFormFieldROVM;)V", "bind", "", "clearFields", "onSelectedRequestTypeChange", "selectedType", "onRequiredFieldChange", "value", "", "fieldVM", "onROInfoChanged", "onLaborTypeChanged", "account", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "resetFieldsFocus", "onSubmitRequest", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackCreatePayRequestError", "onBottomSheetDismiss", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<CreatedNewPayRequest> _createdPayRequestFlow;
    private final MutableStateFlow<Boolean> _isSubmitButtonEnabledFlow;
    private final MutableStateFlow<List<PayChangeRequestFieldVM>> _requestFieldsFlow;
    private PayChangeRequestAmountFieldVM amountFieldVM;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private PayChangeRequestHoursFieldVM assignedHoursFieldVM;
    private PayChangeRequestCommentsVM commentsFieldVM;
    private final ICorePayrollManagementService corePayrollService;
    private CreatedNewPayRequest createdPayRequest;
    private final StateFlow<CreatedNewPayRequest> createdPayRequestFlow;
    private final DecimalFormat currencyFormat;
    private final PayChangeRequestDelegate delegate;
    private PaysheetFlatRateRowViewModel existingLaborAssignment;
    private PayChangeRequestHoursFieldVM hoursFieldVM;
    private boolean isConvertingToPayAdjusment;
    private final StateFlow<Boolean> isSubmitButtonEnabledFlow;
    private PayChangeRequestLaborTypeViewModel laborTypeFieldVM;
    private PayChangeMissingFormFieldROVM payChangeMissingFormFieldROVM;
    private Long paysheetId;
    private SnapshotStateList<PayChangeRequestFieldVM> requestFields;
    private final StateFlow<List<PayChangeRequestFieldVM>> requestFieldsFlow;
    private final IPayChangeRequestTypeFactory requestTypeFactory;
    private PayChangeRequestDropDownFieldVM requestTypeFieldVM;
    private FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> roFieldVM;
    private BottomSheetPickerItem selectedPayAdjustmentItem;
    private PaychangeRequestType selectedRequestType;
    private final String title;
    private final List<BottomSheetPickerItem> types;
    private PayChangeRequestHoursFieldVM unpaidHoursFieldVM;
    private final long userId;
    private final int workerId;

    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaychangeRequestType.values().length];
            try {
                iArr[PaychangeRequestType.PTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaychangeRequestType.STO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaychangeRequestType.ADVANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaychangeRequestType.BONUS_ADJUSTMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaychangeRequestType.COMMISSION_ADJUSTMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaychangeRequestType.MISSING_LABOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PaychangeRequestType.PAY_ADJUSTMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$onSubmitRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {549, 588}, m = "onSubmitRequest", n = {"roDetails", "laborAcccount", "roNumber", "laborPayRequest", "hours", "roId", "hours", "amount", "otherPayRequest"}, nl = {548, 587}, s = {"L$0", "L$1", "L$2", "L$3", "D$0", "J$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class C11031 extends ContinuationImpl {
        double D$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11031(Continuation<? super C11031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PayChangeRequestViewModel.this.onSubmitRequest(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PayChangeRequestViewModel(PayChangeRequestDelegate delegate, AppViewModel appViewModel, ICorePayrollManagementService corePayrollService, IPayChangeRequestTypeFactory requestTypeFactory, PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel, ApplicationDialog appDialog, IAnalyticsService analyticsService) {
        PayChangeRequestDropDownFieldVM payChangeRequestDropDownFieldVM;
        FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> formFieldPropertyViewModel;
        PayChangeRequestLaborTypeViewModel payChangeRequestLaborTypeViewModel;
        PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM;
        PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM2;
        PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM3;
        double d;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(corePayrollService, "corePayrollService");
        Intrinsics.checkNotNullParameter(requestTypeFactory, "requestTypeFactory");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.delegate = delegate;
        this.appViewModel = appViewModel;
        this.corePayrollService = corePayrollService;
        this.requestTypeFactory = requestTypeFactory;
        this.existingLaborAssignment = paysheetFlatRateRowViewModel;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        DecimalFormat decimalFormat = new DecimalFormat("$#,##0.00");
        int i = 2;
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.currencyFormat = decimalFormat;
        this.title = "Pay Request";
        this.workerId = appViewModel.getWorkerId();
        this.userId = appViewModel.getUserId();
        this.paysheetId = Long.valueOf(requestTypeFactory.getContext().getPaysheetId());
        this.selectedPayAdjustmentItem = new BottomSheetPickerItem(PaychangeRequestType.PAY_ADJUSTMENT.ordinal(), PaychangeRequestType.PAY_ADJUSTMENT.getDisplayName(), PaychangeRequestType.PAY_ADJUSTMENT);
        List<BottomSheetPickerItem> listCompactMap = CollectionExtensionsKt.compactMap(requestTypeFactory.getTypes(), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PayChangeRequestViewModel.types$lambda$0((PaychangeRequestType) obj);
            }
        });
        this.types = listCompactMap;
        PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel2 = this.existingLaborAssignment;
        this.isConvertingToPayAdjusment = paysheetFlatRateRowViewModel2 != null;
        if (paysheetFlatRateRowViewModel2 != null) {
            payChangeRequestDropDownFieldVM = new PayChangeRequestDropDownFieldVM(null, true, true, false, false, CollectionsKt.mutableListOf(this.selectedPayAdjustmentItem), this.selectedPayAdjustmentItem, 25, null);
        } else {
            payChangeRequestDropDownFieldVM = new PayChangeRequestDropDownFieldVM(null, false, false, false, false, listCompactMap, null, 95, null);
        }
        this.requestTypeFieldVM = payChangeRequestDropDownFieldVM;
        Function1 function1 = null;
        if (this.existingLaborAssignment != null) {
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel3 = this.existingLaborAssignment;
            Intrinsics.checkNotNull(paysheetFlatRateRowViewModel3);
            String roNumber = paysheetFlatRateRowViewModel3.getRoNumber();
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel4 = this.existingLaborAssignment;
            Intrinsics.checkNotNull(paysheetFlatRateRowViewModel4);
            String roNumber2 = paysheetFlatRateRowViewModel4.getRoNumber();
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel5 = this.existingLaborAssignment;
            Intrinsics.checkNotNull(paysheetFlatRateRowViewModel5);
            formFieldPropertyViewModel = new FormFieldPropertyViewModel<>(new FormFieldProperty(roNumber, (String) null, (Object) new com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails(paysheetFlatRateRowViewModel5.getRoId(), roNumber2, (String) null, (Vehicle) null, (String) null, 20, (DefaultConstructorMarker) null), (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131066, (DefaultConstructorMarker) null), function1, i, null == true ? 1 : 0);
        } else {
            formFieldPropertyViewModel = new FormFieldPropertyViewModel<>(new FormFieldProperty("", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131066, (DefaultConstructorMarker) null), null == true ? 1 : 0, i, null == true ? 1 : 0);
        }
        this.roFieldVM = formFieldPropertyViewModel;
        if (this.existingLaborAssignment != null) {
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel6 = this.existingLaborAssignment;
            Intrinsics.checkNotNull(paysheetFlatRateRowViewModel6);
            List listListOf = CollectionsKt.listOf(paysheetFlatRateRowViewModel6.getLaborAccount());
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel7 = this.existingLaborAssignment;
            Intrinsics.checkNotNull(paysheetFlatRateRowViewModel7);
            payChangeRequestLaborTypeViewModel = new PayChangeRequestLaborTypeViewModel(null, false, true, false, false, listListOf, paysheetFlatRateRowViewModel7.getLaborAccount(), 27, null);
        } else {
            List<LaborAccount> laborAccounts = appViewModel.getLaborAccounts();
            Intrinsics.checkNotNullExpressionValue(laborAccounts, "getLaborAccounts(...)");
            payChangeRequestLaborTypeViewModel = new PayChangeRequestLaborTypeViewModel(null, false, false, false, false, laborAccounts, null, 95, null);
        }
        this.laborTypeFieldVM = payChangeRequestLaborTypeViewModel;
        double d2 = 0.0d;
        if (this.existingLaborAssignment != null) {
            PayChangeRequestFieldType payChangeRequestFieldType = PayChangeRequestFieldType.ASSIGNED_HOURS;
            try {
                PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel8 = this.existingLaborAssignment;
                Intrinsics.checkNotNull(paysheetFlatRateRowViewModel8);
                d = Double.parseDouble(paysheetFlatRateRowViewModel8.getAssignedHours());
            } catch (NumberFormatException unused) {
                d = 0.0d;
            }
            payChangeRequestHoursFieldVM = new PayChangeRequestHoursFieldVM(payChangeRequestFieldType, false, true, false, false, Double.valueOf(d), 26, null);
        } else {
            payChangeRequestHoursFieldVM = new PayChangeRequestHoursFieldVM(PayChangeRequestFieldType.ASSIGNED_HOURS, false, false, false, false, null, 62, null);
        }
        this.assignedHoursFieldVM = payChangeRequestHoursFieldVM;
        if (this.existingLaborAssignment != null) {
            PayChangeRequestFieldType payChangeRequestFieldType2 = PayChangeRequestFieldType.UNPAID_HOURS;
            try {
                PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel9 = this.existingLaborAssignment;
                Intrinsics.checkNotNull(paysheetFlatRateRowViewModel9);
                d2 = Double.parseDouble(paysheetFlatRateRowViewModel9.getUnpaidHours());
            } catch (NumberFormatException unused2) {
            }
            payChangeRequestHoursFieldVM2 = new PayChangeRequestHoursFieldVM(payChangeRequestFieldType2, false, true, false, false, Double.valueOf(d2), 26, null);
        } else {
            payChangeRequestHoursFieldVM2 = new PayChangeRequestHoursFieldVM(PayChangeRequestFieldType.UNPAID_HOURS, false, false, false, false, null, 62, null);
        }
        this.unpaidHoursFieldVM = payChangeRequestHoursFieldVM2;
        if (this.existingLaborAssignment != null) {
            payChangeRequestHoursFieldVM3 = new PayChangeRequestHoursFieldVM(PayChangeRequestFieldType.HOURS, false, false, false, true, null, 42, null);
        } else {
            payChangeRequestHoursFieldVM3 = new PayChangeRequestHoursFieldVM(PayChangeRequestFieldType.HOURS, false, false, false, false, null, 62, null);
        }
        this.hoursFieldVM = payChangeRequestHoursFieldVM3;
        this.amountFieldVM = new PayChangeRequestAmountFieldVM(null, false, false, false, false, null, this.currencyFormat, 63, null);
        this.commentsFieldVM = new PayChangeRequestCommentsVM(null, false, false, false, false, null, 63, null);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._isSubmitButtonEnabledFlow = MutableStateFlow;
        this.isSubmitButtonEnabledFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<PayChangeRequestFieldVM>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM));
        this._requestFieldsFlow = MutableStateFlow2;
        this.requestFieldsFlow = MutableStateFlow2;
        this.requestFields = SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM);
        MutableStateFlow<CreatedNewPayRequest> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._createdPayRequestFlow = MutableStateFlow3;
        this.createdPayRequestFlow = MutableStateFlow3;
        PayChangeMissingFormFieldROVM payChangeMissingFormFieldROVM = new PayChangeMissingFormFieldROVM(this.roFieldVM);
        this.payChangeMissingFormFieldROVM = payChangeMissingFormFieldROVM;
        if (this.existingLaborAssignment != null) {
            setRequestFields(SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM, payChangeMissingFormFieldROVM, this.laborTypeFieldVM, this.assignedHoursFieldVM, this.unpaidHoursFieldVM, this.hoursFieldVM, this.commentsFieldVM));
        }
        bind();
        this.isConvertingToPayAdjusment = false;
    }

    public /* synthetic */ PayChangeRequestViewModel(PayChangeRequestDelegate payChangeRequestDelegate, AppViewModel appViewModel, ICorePayrollManagementService iCorePayrollManagementService, IPayChangeRequestTypeFactory iPayChangeRequestTypeFactory, PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel, ApplicationDialog applicationDialog, IAnalyticsService iAnalyticsService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payChangeRequestDelegate, appViewModel, iCorePayrollManagementService, iPayChangeRequestTypeFactory, (i & 16) != 0 ? null : paysheetFlatRateRowViewModel, applicationDialog, iAnalyticsService);
    }

    public final ApplicationDialog getAppDialog() {
        return this.appDialog;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<BottomSheetPickerItem> getTypes() {
        return this.types;
    }

    static final BottomSheetPickerItem types$lambda$0(PaychangeRequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type != PaychangeRequestType.PAY_ADJUSTMENT) {
            return new BottomSheetPickerItem(type.ordinal(), type.getDisplayName(), type);
        }
        return null;
    }

    public final PayChangeRequestDropDownFieldVM getRequestTypeFieldVM() {
        return this.requestTypeFieldVM;
    }

    public final void setRequestTypeFieldVM(PayChangeRequestDropDownFieldVM payChangeRequestDropDownFieldVM) {
        Intrinsics.checkNotNullParameter(payChangeRequestDropDownFieldVM, "<set-?>");
        this.requestTypeFieldVM = payChangeRequestDropDownFieldVM;
    }

    public final FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> getRoFieldVM() {
        return this.roFieldVM;
    }

    public final void setRoFieldVM(FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> formFieldPropertyViewModel) {
        Intrinsics.checkNotNullParameter(formFieldPropertyViewModel, "<set-?>");
        this.roFieldVM = formFieldPropertyViewModel;
    }

    public final PayChangeRequestLaborTypeViewModel getLaborTypeFieldVM() {
        return this.laborTypeFieldVM;
    }

    public final void setLaborTypeFieldVM(PayChangeRequestLaborTypeViewModel payChangeRequestLaborTypeViewModel) {
        Intrinsics.checkNotNullParameter(payChangeRequestLaborTypeViewModel, "<set-?>");
        this.laborTypeFieldVM = payChangeRequestLaborTypeViewModel;
    }

    public final PayChangeRequestHoursFieldVM getAssignedHoursFieldVM() {
        return this.assignedHoursFieldVM;
    }

    public final void setAssignedHoursFieldVM(PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM) {
        Intrinsics.checkNotNullParameter(payChangeRequestHoursFieldVM, "<set-?>");
        this.assignedHoursFieldVM = payChangeRequestHoursFieldVM;
    }

    public final PayChangeRequestHoursFieldVM getUnpaidHoursFieldVM() {
        return this.unpaidHoursFieldVM;
    }

    public final void setUnpaidHoursFieldVM(PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM) {
        Intrinsics.checkNotNullParameter(payChangeRequestHoursFieldVM, "<set-?>");
        this.unpaidHoursFieldVM = payChangeRequestHoursFieldVM;
    }

    public final PayChangeRequestHoursFieldVM getHoursFieldVM() {
        return this.hoursFieldVM;
    }

    public final void setHoursFieldVM(PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM) {
        Intrinsics.checkNotNullParameter(payChangeRequestHoursFieldVM, "<set-?>");
        this.hoursFieldVM = payChangeRequestHoursFieldVM;
    }

    public final PayChangeRequestAmountFieldVM getAmountFieldVM() {
        return this.amountFieldVM;
    }

    public final void setAmountFieldVM(PayChangeRequestAmountFieldVM payChangeRequestAmountFieldVM) {
        Intrinsics.checkNotNullParameter(payChangeRequestAmountFieldVM, "<set-?>");
        this.amountFieldVM = payChangeRequestAmountFieldVM;
    }

    public final PayChangeRequestCommentsVM getCommentsFieldVM() {
        return this.commentsFieldVM;
    }

    public final void setCommentsFieldVM(PayChangeRequestCommentsVM payChangeRequestCommentsVM) {
        Intrinsics.checkNotNullParameter(payChangeRequestCommentsVM, "<set-?>");
        this.commentsFieldVM = payChangeRequestCommentsVM;
    }

    public final StateFlow<Boolean> isSubmitButtonEnabledFlow() {
        return this.isSubmitButtonEnabledFlow;
    }

    public final StateFlow<List<PayChangeRequestFieldVM>> getRequestFieldsFlow() {
        return this.requestFieldsFlow;
    }

    private final void setRequestFields(SnapshotStateList<PayChangeRequestFieldVM> snapshotStateList) {
        this.requestFields.clear();
        this.requestFields.addAll(snapshotStateList);
        this._requestFieldsFlow.setValue(snapshotStateList);
    }

    public final StateFlow<CreatedNewPayRequest> getCreatedPayRequestFlow() {
        return this.createdPayRequestFlow;
    }

    private final void setCreatedPayRequest(CreatedNewPayRequest createdNewPayRequest) {
        this.createdPayRequest = createdNewPayRequest;
        this._createdPayRequestFlow.setValue(createdNewPayRequest);
    }

    public final PayChangeMissingFormFieldROVM getPayChangeMissingFormFieldROVM() {
        return this.payChangeMissingFormFieldROVM;
    }

    public final void setPayChangeMissingFormFieldROVM(PayChangeMissingFormFieldROVM payChangeMissingFormFieldROVM) {
        Intrinsics.checkNotNullParameter(payChangeMissingFormFieldROVM, "<set-?>");
        this.payChangeMissingFormFieldROVM = payChangeMissingFormFieldROVM;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$1", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0}, l = {619}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {620}, s = {"L$0", "L$1", "I$0"}, v = 2)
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
            return PayChangeRequestViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "selectedItem", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$1$1", f = "PayChangeRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01211 extends SuspendLambda implements Function2<BottomSheetPickerItem, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PayChangeRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01211(PayChangeRequestViewModel payChangeRequestViewModel, Continuation<? super C01211> continuation) {
                super(2, continuation);
                this.this$0 = payChangeRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01211 c01211 = new C01211(this.this$0, continuation);
                c01211.L$0 = obj;
                return c01211;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(BottomSheetPickerItem bottomSheetPickerItem, Continuation<? super Unit> continuation) {
                return ((C01211) create(bottomSheetPickerItem, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                BottomSheetPickerItem bottomSheetPickerItem = (BottomSheetPickerItem) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (bottomSheetPickerItem != null) {
                    PayChangeRequestViewModel payChangeRequestViewModel = this.this$0;
                    payChangeRequestViewModel.selectedRequestType = PaychangeRequestType.INSTANCE.getTypesFromDisplayName(bottomSheetPickerItem.getDisplay());
                    payChangeRequestViewModel.onSelectedRequestTypeChange(payChangeRequestViewModel.selectedRequestType);
                    payChangeRequestViewModel.onRequiredFieldChange(bottomSheetPickerItem, payChangeRequestViewModel.getRequestTypeFieldVM());
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<BottomSheetPickerItem> selectedItemFlow = PayChangeRequestViewModel.this.getRequestTypeFieldVM().getSelectedItemFlow();
                C01211 c01211 = new C01211(PayChangeRequestViewModel.this, null);
                Intrinsics.checkNotNull(selectedItemFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(selectedItemFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(c01211);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) selectedItemFlow, (Function2) c01211, (Continuation<? super Unit>) this) == coroutine_suspended) {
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

    private final void bind() {
        PayChangeRequestViewModel payChangeRequestViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(payChangeRequestViewModel), null, null, new AnonymousClass1(null), 3, null);
        this.payChangeMissingFormFieldROVM.bindViewModelFlows(ViewModelKt.getViewModelScope(payChangeRequestViewModel));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(payChangeRequestViewModel), null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(payChangeRequestViewModel), null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(payChangeRequestViewModel), null, null, new AnonymousClass4(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(payChangeRequestViewModel), null, null, new AnonymousClass5(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(payChangeRequestViewModel), null, null, new AnonymousClass6(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$2", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0}, l = {619}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {620}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "formField", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$2$1", f = "PayChangeRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<FormFieldProperty<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PayChangeRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PayChangeRequestViewModel payChangeRequestViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = payChangeRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FormFieldProperty<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> formFieldProperty, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(formFieldProperty, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FormFieldProperty formFieldProperty = (FormFieldProperty) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (((com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails) formFieldProperty.getValue()) != null) {
                    this.this$0.onROInfoChanged();
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<FormFieldProperty<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails>> model = PayChangeRequestViewModel.this.getRoFieldVM().getModel();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PayChangeRequestViewModel.this, null);
                Intrinsics.checkNotNull(model, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(model);
                this.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) model, (Function2) anonymousClass1, (Continuation<? super Unit>) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$3", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0}, l = {619}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {620}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$3$1", f = "PayChangeRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PayChangeRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PayChangeRequestViewModel payChangeRequestViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = payChangeRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PayChangeRequestViewModel payChangeRequestViewModel = this.this$0;
                payChangeRequestViewModel.onRequiredFieldChange(str, payChangeRequestViewModel.getHoursFieldVM());
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> textFlow = PayChangeRequestViewModel.this.getHoursFieldVM().getTextFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PayChangeRequestViewModel.this, null);
                Intrinsics.checkNotNull(textFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(textFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) textFlow, (Function2) anonymousClass1, (Continuation<? super Unit>) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$4", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0}, l = {619}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {620}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestViewModel.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$4$1", f = "PayChangeRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PayChangeRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PayChangeRequestViewModel payChangeRequestViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = payChangeRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PayChangeRequestViewModel payChangeRequestViewModel = this.this$0;
                payChangeRequestViewModel.onRequiredFieldChange(str, payChangeRequestViewModel.getAmountFieldVM());
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> textFlow = PayChangeRequestViewModel.this.getAmountFieldVM().getTextFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PayChangeRequestViewModel.this, null);
                Intrinsics.checkNotNull(textFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(textFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) textFlow, (Function2) anonymousClass1, (Continuation<? super Unit>) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$5, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$5", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0}, l = {619}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {620}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestViewModel.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "selectedItem", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$5$1", f = "PayChangeRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<BottomSheetPickerItem, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PayChangeRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PayChangeRequestViewModel payChangeRequestViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = payChangeRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(BottomSheetPickerItem bottomSheetPickerItem, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(bottomSheetPickerItem, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                BottomSheetPickerItem bottomSheetPickerItem = (BottomSheetPickerItem) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (bottomSheetPickerItem != null) {
                    PayChangeRequestViewModel payChangeRequestViewModel = this.this$0;
                    Object item = bottomSheetPickerItem.getItem();
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.domainobjects.payroll.LaborAccount");
                    LaborAccount laborAccount = (LaborAccount) item;
                    payChangeRequestViewModel.onLaborTypeChanged(laborAccount);
                    payChangeRequestViewModel.onRequiredFieldChange(laborAccount.getName(), payChangeRequestViewModel.getLaborTypeFieldVM());
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<BottomSheetPickerItem> selectedItemFlow = PayChangeRequestViewModel.this.getLaborTypeFieldVM().getSelectedItemFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PayChangeRequestViewModel.this, null);
                Intrinsics.checkNotNull(selectedItemFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(selectedItemFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) selectedItemFlow, (Function2) anonymousClass1, (Continuation<? super Unit>) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$6, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$6", f = "PayChangeRequestViewModel.kt", i = {0, 0, 0}, l = {619}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {620}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestViewModel.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$bind$6$1", f = "PayChangeRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PayChangeRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PayChangeRequestViewModel payChangeRequestViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = payChangeRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PayChangeRequestViewModel payChangeRequestViewModel = this.this$0;
                payChangeRequestViewModel.onRequiredFieldChange(str, payChangeRequestViewModel.getCommentsFieldVM());
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<String> textFlow = PayChangeRequestViewModel.this.getCommentsFieldVM().getTextFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PayChangeRequestViewModel.this, null);
                Intrinsics.checkNotNull(textFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(textFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) textFlow, (Function2) anonymousClass1, (Continuation<? super Unit>) this) == coroutine_suspended) {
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

    private final void clearFields() {
        if (!this.isConvertingToPayAdjusment) {
            this.payChangeMissingFormFieldROVM.clearField();
            this.laborTypeFieldVM.clearField();
        }
        this.hoursFieldVM.clearField();
        this.amountFieldVM.clearField();
        this.commentsFieldVM.clearField();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSelectedRequestTypeChange(PaychangeRequestType selectedType) {
        clearFields();
        for (PayChangeRequestFieldVM payChangeRequestFieldVM : this.requestFields) {
            if (payChangeRequestFieldVM.getType() != PayChangeRequestFieldType.REQUEST_TYPE) {
                payChangeRequestFieldVM.setRequired(false);
            }
        }
        switch (selectedType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[selectedType.ordinal()]) {
            case -1:
                Tracer.traceWarning("selectedRequestType shouldn't be null", new Object[0]);
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                this.hoursFieldVM.setEnabled(true);
                this.hoursFieldVM.setRequired(true);
                this.commentsFieldVM.setEnabled(true);
                setRequestFields(SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM, this.hoursFieldVM, this.commentsFieldVM));
                break;
            case 3:
            case 4:
            case 5:
                this.amountFieldVM.setEnabled(true);
                this.amountFieldVM.setRequired(true);
                this.commentsFieldVM.setEnabled(true);
                setRequestFields(SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM, this.amountFieldVM, this.commentsFieldVM));
                break;
            case 6:
                this.hoursFieldVM.setEnabled(this.payChangeMissingFormFieldROVM.getRoDetails() != null);
                this.hoursFieldVM.setRequired(true);
                this.commentsFieldVM.setEnabled(this.payChangeMissingFormFieldROVM.getRoDetails() != null);
                this.commentsFieldVM.setRequired(true);
                this.laborTypeFieldVM.setEnabled(this.payChangeMissingFormFieldROVM.getRoDetails() != null);
                this.laborTypeFieldVM.setRequired(true);
                setRequestFields(SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM, this.payChangeMissingFormFieldROVM, this.laborTypeFieldVM, this.hoursFieldVM, this.commentsFieldVM));
                break;
            case 7:
                this.requestTypeFieldVM.setReadOnly(true);
                this.payChangeMissingFormFieldROVM.setReadOnly(true);
                this.laborTypeFieldVM.setReadOnly(true);
                this.assignedHoursFieldVM.setReadOnly(true);
                this.unpaidHoursFieldVM.setReadOnly(true);
                this.hoursFieldVM.setRequired(true);
                setRequestFields(SnapshotStateKt.mutableStateListOf(this.requestTypeFieldVM, this.payChangeMissingFormFieldROVM, this.laborTypeFieldVM, this.assignedHoursFieldVM, this.unpaidHoursFieldVM, this.hoursFieldVM, this.commentsFieldVM));
                break;
        }
        this._isSubmitButtonEnabledFlow.setValue(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequiredFieldChange(Object value, PayChangeRequestFieldVM fieldVM) {
        boolean zIsValueValid;
        if (fieldVM == null || fieldVM.getIsRequired()) {
            MutableStateFlow<Boolean> mutableStateFlow = this._isSubmitButtonEnabledFlow;
            SnapshotStateList<PayChangeRequestFieldVM> snapshotStateList = this.requestFields;
            boolean z = true;
            if (!(snapshotStateList instanceof Collection) || !snapshotStateList.isEmpty()) {
                for (PayChangeRequestFieldVM payChangeRequestFieldVM : snapshotStateList) {
                    if (fieldVM != null && fieldVM.getId() == payChangeRequestFieldVM.getId()) {
                        zIsValueValid = fieldVM.validateOnValueChange(value);
                    } else {
                        zIsValueValid = payChangeRequestFieldVM.isValueValid();
                    }
                    if (!zIsValueValid) {
                        z = false;
                        break;
                    }
                }
            }
            mutableStateFlow.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onROInfoChanged() {
        this.hoursFieldVM.setEnabled(true);
        this.commentsFieldVM.setEnabled(true);
        this.laborTypeFieldVM.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r9v6, types: [T, com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel] */
    public final void onLaborTypeChanged(LaborAccount account) {
        if (this.payChangeMissingFormFieldROVM.getRoDetails() == null) {
            Tracer.traceError(new CCCException("Missing RO details at OnLaborTypeChanged", null, 2, null), "Missing RO details to continue", new Object[0]);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails roDetails = this.payChangeMissingFormFieldROVM.getRoDetails();
        if (roDetails != null) {
            objectRef.element = this.delegate.getLaborAssignment(roDetails.getRoId(), account);
        }
        if (objectRef.element != 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C11022(objectRef, null), 3, null);
        } else {
            this.commentsFieldVM.setRequired(true);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$onLaborTypeChanged$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel$onLaborTypeChanged$2", f = "PayChangeRequestViewModel.kt", i = {}, l = {497}, m = "invokeSuspend", n = {}, nl = {498}, s = {}, v = 2)
    static final class C11022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<PaysheetFlatRateRowViewModel> $foundAssignment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11022(Ref.ObjectRef<PaysheetFlatRateRowViewModel> objectRef, Continuation<? super C11022> continuation) {
            super(2, continuation);
            this.$foundAssignment = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestViewModel.this.new C11022(this.$foundAssignment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Double dBoxDouble;
            Double dBoxDouble2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PayChangeRequestViewModel.this.isConvertingToPayAdjusment = true;
                PayChangeRequestViewModel.this.getRequestTypeFieldVM().setSelectedItem(PayChangeRequestViewModel.this.selectedPayAdjustmentItem);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PayChangeRequestViewModel payChangeRequestViewModel = PayChangeRequestViewModel.this;
            PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel = this.$foundAssignment.element;
            Intrinsics.checkNotNull(paysheetFlatRateRowViewModel);
            payChangeRequestViewModel.existingLaborAssignment = paysheetFlatRateRowViewModel;
            PayChangeRequestHoursFieldVM assignedHoursFieldVM = PayChangeRequestViewModel.this.getAssignedHoursFieldVM();
            try {
                PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel2 = this.$foundAssignment.element;
                Intrinsics.checkNotNull(paysheetFlatRateRowViewModel2);
                dBoxDouble = Boxing.boxDouble(Double.parseDouble(paysheetFlatRateRowViewModel2.getAssignedHours()));
            } catch (NumberFormatException unused) {
                dBoxDouble = Boxing.boxDouble(0.0d);
            }
            assignedHoursFieldVM.setAmount(dBoxDouble);
            PayChangeRequestHoursFieldVM unpaidHoursFieldVM = PayChangeRequestViewModel.this.getUnpaidHoursFieldVM();
            try {
                PaysheetFlatRateRowViewModel paysheetFlatRateRowViewModel3 = this.$foundAssignment.element;
                Intrinsics.checkNotNull(paysheetFlatRateRowViewModel3);
                dBoxDouble2 = Boxing.boxDouble(Double.parseDouble(paysheetFlatRateRowViewModel3.getUnpaidHours()));
            } catch (NumberFormatException unused2) {
                dBoxDouble2 = Boxing.boxDouble(0.0d);
            }
            unpaidHoursFieldVM.setAmount(dBoxDouble2);
            PayChangeRequestViewModel.this.isConvertingToPayAdjusment = false;
            return Unit.INSTANCE;
        }
    }

    public final void resetFieldsFocus() {
        this.requestTypeFieldVM.setFocused(false);
        this.payChangeMissingFormFieldROVM.setFocused(false);
        this.laborTypeFieldVM.setFocused(false);
        this.assignedHoursFieldVM.setFocused(false);
        this.unpaidHoursFieldVM.setFocused(false);
        this.hoursFieldVM.setFocused(false);
        this.amountFieldVM.setFocused(false);
        this.commentsFieldVM.setFocused(false);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0122  */
    /* JADX WARN: Code duplicated, block: B:38:0x012a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0132  */
    /* JADX WARN: Code duplicated, block: B:41:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a8, code lost:
    
        if (r1 == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSubmitRequest(kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws com.cccis.framework.core.common.exceptions.CCCBusinessLogicException {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel.onSubmitRequest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void trackCreatePayRequestError() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAYREQUEST_CREATEERROR, null);
    }

    public final void onBottomSheetDismiss() {
        resetFieldsFocus();
    }
}
