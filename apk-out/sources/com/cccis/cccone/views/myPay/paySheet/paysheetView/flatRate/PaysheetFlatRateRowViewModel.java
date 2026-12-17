package com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.WorkOrder;
import com.cccis.cccone.p002domainobjects.WorkOrderDetails;
import com.cccis.cccone.p002domainobjects.WorkOrderDetailsLineItem;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.payroll.PayHistoryByROResult;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetAssignmentItem;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetLaborPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.ReviewedLaborPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.SubmittedLaborPayRequest;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.services.workfile.EstimateResult;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.WorkOrderDetailsResult;
import com.cccis.cccone.services.workfile.WorkOrdersResult;
import com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetAssignmentViewModel;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryItemViewModel;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetPayableRowViewModel;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersSettings;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewModel;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewModelFactory;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.ui.android.ApplicationDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetFlatRateRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u00102\u001a\u000203H\u0086@¢\u0006\u0002\u00104J\u000e\u00105\u001a\u000206H\u0086@¢\u0006\u0002\u00104J,\u00107\u001a\b\u0012\u0004\u0012\u000209082\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020=H\u0082@¢\u0006\u0002\u0010>J\u0006\u0010?\u001a\u00020@R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010$\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010&\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010(\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0011\u00100\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001f¨\u0006A"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetPayableRowViewModel;", "isPayRequestEnabled", "", "paysheetItem", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetAssignmentItem;", "paysheetId", "", "isWorksheet", "numberFormat", "Ljava/text/DecimalFormat;", "currencyFormat", "percentFormat", "Ljava/text/NumberFormat;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "payrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "<init>", "(ZLcom/cccis/cccone/domainobjects/payroll/PaysheetAssignmentItem;JZLjava/text/DecimalFormat;Ljava/text/DecimalFormat;Ljava/text/NumberFormat;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/workfile/IWorkfileService;)V", "getPaysheetId", "()J", "assignedHours", "", "getAssignedHours", "()Ljava/lang/String;", "flaggedPercent", "getFlaggedPercent", "vehicleDetails", "getVehicleDetails", TypedValues.CycleType.S_WAVE_PHASE, "getPhase", "roId", "getRoId", "roNumber", "getRoNumber", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "getLaborAccount", "()Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "paidHours", "getPaidHours", "unpaidHours", "getUnpaidHours", "onViewPayHistory", "Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onViewAssignment", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "loadWorkOrderDetailsData", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "workfileId", "laborAssignmentId", "settings", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersSettings;", "(JJLcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackPayAdjustmentSelectedEvent", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetFlatRateRowViewModel extends PaysheetPayableRowViewModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final String assignedHours;
    private final String flaggedPercent;
    private final LaborAccount laborAccount;
    private final String paidHours;
    private final ICorePayrollManagementService payrollService;
    private final long paysheetId;
    private final PaysheetAssignmentItem paysheetItem;
    private final String phase;
    private final long roId;
    private final String roNumber;
    private final String unpaidHours;
    private final String vehicleDetails;
    private final IWorkfileService workfileService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel$loadWorkOrderDetailsData$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaysheetFlatRateRowViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel", f = "PaysheetFlatRateRowViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {192, 193}, m = "loadWorkOrderDetailsData", n = {"settings", "workfileId", "laborAssignmentId", "settings", "workOrdersResult", "workfileId", "laborAssignmentId"}, nl = {191, 195}, s = {"L$0", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaysheetFlatRateRowViewModel.this.loadWorkOrderDetailsData(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel$onViewAssignment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaysheetFlatRateRowViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel", f = "PaysheetFlatRateRowViewModel.kt", i = {1, 1, 1}, l = {148, 161}, m = "onViewAssignment", n = {"summary", "workOrder", "setting"}, nl = {150, Token.METHOD}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C11041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11041(Continuation<? super C11041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaysheetFlatRateRowViewModel.this.onViewAssignment(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel$onViewPayHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaysheetFlatRateRowViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel", f = "PaysheetFlatRateRowViewModel.kt", i = {0, 1, 1}, l = {97, 104}, m = "onViewPayHistory", n = {"laborAccountId", "paysheetHistory", "laborAccountId"}, nl = {104, 111}, s = {"I$0", "L$0", "I$0"}, v = 2)
    static final class C11051 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11051(Continuation<? super C11051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaysheetFlatRateRowViewModel.this.onViewPayHistory(this);
        }
    }

    public final long getPaysheetId() {
        return this.paysheetId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaysheetFlatRateRowViewModel(boolean z, PaysheetAssignmentItem paysheetItem, long j, boolean z2, DecimalFormat numberFormat, DecimalFormat currencyFormat, NumberFormat percentFormat, ApplicationDialog appDialog, IAnalyticsService analyticsService, ICorePayrollManagementService payrollService, AppViewModel appViewModel, IWorkfileService workfileService) {
        String str;
        String str2;
        String str3;
        super(z, paysheetItem, currencyFormat, appDialog, analyticsService);
        Intrinsics.checkNotNullParameter(paysheetItem, "paysheetItem");
        Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
        Intrinsics.checkNotNullParameter(currencyFormat, "currencyFormat");
        Intrinsics.checkNotNullParameter(percentFormat, "percentFormat");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        this.paysheetItem = paysheetItem;
        this.paysheetId = j;
        this.payrollService = payrollService;
        this.appViewModel = appViewModel;
        this.workfileService = workfileService;
        String str4 = "--";
        if (paysheetItem.getAssignedHours() == 0.0d) {
            str = "--";
        } else {
            try {
                str = numberFormat.format(paysheetItem.getAssignedHours());
                Intrinsics.checkNotNull(str);
            } catch (ArithmeticException unused) {
                str = "--";
            }
        }
        this.assignedHours = str;
        try {
            str2 = percentFormat.format(this.paysheetItem.getFlaggedPercent());
        } catch (ArithmeticException unused2) {
            str2 = null;
        }
        this.flaggedPercent = str2;
        this.vehicleDetails = this.paysheetItem.getVehicleDescription();
        this.phase = this.paysheetItem.getCurrentRepairPhaseName();
        this.roId = this.paysheetItem.getRepairOrderId();
        this.roNumber = this.paysheetItem.getRepairOrderNumber();
        this.laborAccount = this.paysheetItem.getLaborAccount();
        if (z2 || this.paysheetItem.getPayHours() == 0.0d) {
            str3 = "--";
        } else {
            try {
                str3 = numberFormat.format(this.paysheetItem.getPayHours());
                Intrinsics.checkNotNull(str3);
            } catch (ArithmeticException unused3) {
                str3 = "--";
            }
        }
        this.paidHours = str3;
        if (this.paysheetItem.getUnpaidHours() != 0.0d) {
            try {
                String str5 = numberFormat.format(this.paysheetItem.getUnpaidHours());
                Intrinsics.checkNotNull(str5);
                str4 = str5;
            } catch (ArithmeticException unused4) {
            }
        }
        this.unpaidHours = str4;
        setTitle(this.paysheetItem.getLaborAccount().getName());
        if (z2) {
            setPayAmount(null);
        }
        setHasUnpaidHours(this.paysheetItem.getUnpaidHours() > 0.0d);
    }

    public final String getAssignedHours() {
        return this.assignedHours;
    }

    public final String getFlaggedPercent() {
        return this.flaggedPercent;
    }

    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }

    public final String getPhase() {
        return this.phase;
    }

    public final long getRoId() {
        return this.roId;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final LaborAccount getLaborAccount() {
        return this.laborAccount;
    }

    public final String getPaidHours() {
        return this.paidHours;
    }

    public final String getUnpaidHours() {
        return this.unpaidHours;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c1 A[LOOP:0: B:30:0x00bb->B:32:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed A[LOOP:1: B:34:0x00e7->B:36:0x00ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0119 A[LOOP:2: B:38:0x0113->B:40:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onViewPayHistory(Continuation<? super PaysheetPayHistoryViewModel> continuation) {
        C11051 c11051;
        int id;
        Integer laborAccountId;
        List list;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator<T> it2;
        ArrayList arrayList3;
        Iterator<T> it3;
        ArrayList arrayList4;
        if (continuation instanceof C11051) {
            c11051 = (C11051) continuation;
            if ((c11051.label & Integer.MIN_VALUE) != 0) {
                c11051.label -= Integer.MIN_VALUE;
            } else {
                c11051 = new C11051(continuation);
            }
        } else {
            c11051 = new C11051(continuation);
        }
        C11051 c11052 = c11051;
        Object paysheetPayHistory = c11052.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11052.label;
        if (i != 0) {
            if (i == 1) {
                int i2 = c11052.I$0;
                ResultKt.throwOnFailure(paysheetPayHistory);
                id = i2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = c11052.I$0;
                list = (List) c11052.L$0;
                ResultKt.throwOnFailure(paysheetPayHistory);
            }
            GetLaborPayRequestHistoryResponse getLaborPayRequestHistoryResponse = (GetLaborPayRequestHistoryResponse) paysheetPayHistory;
            List list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new PaysheetPayHistoryItemViewModel((PayHistoryByROResult) it.next()));
            }
            ArrayList arrayList5 = arrayList;
            List<SubmittedLaborPayRequest> submittedRequests = getLaborPayRequestHistoryResponse.getSubmittedRequests();
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(submittedRequests, 10));
            it2 = submittedRequests.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new PaysheetPayHistoryItemViewModel((SubmittedLaborPayRequest) it2.next()));
            }
            ArrayList arrayList6 = arrayList2;
            List<ReviewedLaborPayRequest> reviewedRequests = getLaborPayRequestHistoryResponse.getReviewedRequests();
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(reviewedRequests, 10));
            it3 = reviewedRequests.iterator();
            while (it3.hasNext()) {
                arrayList3.add(new PaysheetPayHistoryItemViewModel((ReviewedLaborPayRequest) it3.next()));
            }
            arrayList4 = new ArrayList();
            arrayList4.addAll(arrayList5);
            arrayList4.addAll(arrayList6);
            arrayList4.addAll(arrayList3);
            if (arrayList4.size() > 1) {
                CollectionsKt.sortWith(arrayList4, new Comparator() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel$onViewPayHistory$$inlined$sortByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((PaysheetPayHistoryItemViewModel) t2).getModifiedDate(), ((PaysheetPayHistoryItemViewModel) t).getModifiedDate());
                    }
                });
            }
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAY_HISTORY, "flat");
            String str = this.roNumber;
            return new PaysheetPayHistoryViewModel(str, "RO# " + str, getTitle(), arrayList4, getAnalyticsService());
        }
        ResultKt.throwOnFailure(paysheetPayHistory);
        PayRequest payRequest = getPayRequest();
        id = (payRequest == null || (laborAccountId = payRequest.getLaborAccountId()) == null) ? this.paysheetItem.getLaborAccount().getId() : laborAccountId.intValue();
        ICorePayrollManagementService iCorePayrollManagementService = this.payrollService;
        long j = this.roId;
        long j2 = this.paysheetId;
        long userId = this.appViewModel.getUserId();
        int workerId = this.appViewModel.getWorkerId();
        c11052.I$0 = id;
        c11052.label = 1;
        paysheetPayHistory = iCorePayrollManagementService.getPaysheetPayHistory(j, j2, id, userId, workerId, c11052);
        c11052 = c11052;
        if (paysheetPayHistory != coroutine_suspended) {
        }
        return coroutine_suspended;
        List list3 = (List) paysheetPayHistory;
        ICorePayrollManagementService iCorePayrollManagementService2 = this.payrollService;
        int userId2 = (int) this.appViewModel.getUserId();
        int workerId2 = this.appViewModel.getWorkerId();
        long j3 = this.roId;
        c11052.L$0 = list3;
        c11052.I$0 = id;
        c11052.label = 2;
        Object laborPayRequestHistory = iCorePayrollManagementService2.getLaborPayRequestHistory(userId2, workerId2, j3, id, c11052);
        if (laborPayRequestHistory != coroutine_suspended) {
            list = list3;
            paysheetPayHistory = laborPayRequestHistory;
            GetLaborPayRequestHistoryResponse getLaborPayRequestHistoryResponse2 = (GetLaborPayRequestHistoryResponse) paysheetPayHistory;
            List list4 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(new PaysheetPayHistoryItemViewModel((PayHistoryByROResult) it.next()));
            }
            ArrayList arrayList7 = arrayList;
            List<SubmittedLaborPayRequest> submittedRequests2 = getLaborPayRequestHistoryResponse2.getSubmittedRequests();
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(submittedRequests2, 10));
            it2 = submittedRequests2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new PaysheetPayHistoryItemViewModel((SubmittedLaborPayRequest) it2.next()));
            }
            ArrayList arrayList8 = arrayList2;
            List<ReviewedLaborPayRequest> reviewedRequests2 = getLaborPayRequestHistoryResponse2.getReviewedRequests();
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(reviewedRequests2, 10));
            it3 = reviewedRequests2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(new PaysheetPayHistoryItemViewModel((ReviewedLaborPayRequest) it3.next()));
            }
            arrayList4 = new ArrayList();
            arrayList4.addAll(arrayList7);
            arrayList4.addAll(arrayList8);
            arrayList4.addAll(arrayList3);
            if (arrayList4.size() > 1) {
                CollectionsKt.sortWith(arrayList4, new Comparator() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel$onViewPayHistory$$inlined$sortByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((PaysheetPayHistoryItemViewModel) t2).getModifiedDate(), ((PaysheetPayHistoryItemViewModel) t).getModifiedDate());
                    }
                });
            }
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAY_HISTORY, "flat");
            String str2 = this.roNumber;
            return new PaysheetPayHistoryViewModel(str2, "RO# " + str2, getTitle(), arrayList4, getAnalyticsService());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object onViewAssignment(Continuation<? super PaysheetAssignmentViewModel> continuation) throws CCCBusinessLogicException {
        C11041 c11041;
        WorkOrdersSettings workOrdersSettings;
        WorkOrder workOrder;
        if (continuation instanceof C11041) {
            c11041 = (C11041) continuation;
            if ((c11041.label & Integer.MIN_VALUE) != 0) {
                c11041.label -= Integer.MIN_VALUE;
            } else {
                c11041 = new C11041(continuation);
            }
        } else {
            c11041 = new C11041(continuation);
        }
        C11041 c11042 = c11041;
        Object workOrdersAsync = c11042.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11042.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(workOrdersAsync);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workOrdersSettings = (WorkOrdersSettings) c11042.L$2;
                workOrder = (WorkOrder) c11042.L$1;
                ResultKt.throwOnFailure(workOrdersAsync);
            }
            List list = (List) workOrdersAsync;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto>");
            WorkOrderDetailsViewModel workOrderDetailsViewModel = (WorkOrderDetailsViewModel) new WorkOrderDetailsViewModelFactory((ArrayList) list, workOrder.getWorkerName(), !workOrdersSettings.getShowLaborAsUnits(), workOrdersSettings.getShowLaborAsUnits(), workOrder.getWorkerType(), workOrder.getTeamType(), workOrder.getPayType()).create(WorkOrderDetailsViewModel.class);
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAY_ASSIGNMENT, null);
            return new PaysheetAssignmentViewModel(this.roNumber, workOrderDetailsViewModel);
        }
        ResultKt.throwOnFailure(workOrdersAsync);
        IWorkfileService iWorkfileService = this.workfileService;
        long j = this.roId;
        c11042.label = 1;
        workOrdersAsync = iWorkfileService.getWorkOrdersAsync(j, c11042);
        if (workOrdersAsync != coroutine_suspended) {
        }
        return coroutine_suspended;
        WorkOrdersResult workOrdersResult = (WorkOrdersResult) workOrdersAsync;
        List<WorkOrder> result = workOrdersResult.getResult();
        if (result != null) {
            for (WorkOrder workOrder2 : result) {
                if (workOrder2.getAbstractWorkerId() == this.appViewModel.getWorkerId()) {
                    if (workOrder2 != null) {
                        RepairFacilityViewModel selectedRepairFacilityViewModel = this.appViewModel.getSelectedRepairFacilityViewModel();
                        Intrinsics.checkNotNull(selectedRepairFacilityViewModel);
                        WorkOrdersSettings workOrdersSettings2 = new WorkOrdersSettings(this.appViewModel.isUserTechnician() && Intrinsics.areEqual(selectedRepairFacilityViewModel.hideAssignedHoursOnWorkOrder, Boxing.boxBoolean(true)), Intrinsics.areEqual(selectedRepairFacilityViewModel.showLaborAsUnits, Boxing.boxBoolean(true)));
                        long j2 = this.roId;
                        long laborAssignmentId = workOrder2.getLaborAssignmentId();
                        c11042.L$0 = SpillingKt.nullOutSpilledVariable(workOrdersResult);
                        c11042.L$1 = workOrder2;
                        c11042.L$2 = workOrdersSettings2;
                        c11042.label = 2;
                        workOrdersAsync = loadWorkOrderDetailsData(j2, laborAssignmentId, workOrdersSettings2, c11042);
                        if (workOrdersAsync != coroutine_suspended) {
                            workOrdersSettings = workOrdersSettings2;
                            workOrder = workOrder2;
                            List list2 = (List) workOrdersAsync;
                            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto>");
                            WorkOrderDetailsViewModel workOrderDetailsViewModel2 = (WorkOrderDetailsViewModel) new WorkOrderDetailsViewModelFactory((ArrayList) list2, workOrder.getWorkerName(), !workOrdersSettings.getShowLaborAsUnits(), workOrdersSettings.getShowLaborAsUnits(), workOrder.getWorkerType(), workOrder.getTeamType(), workOrder.getPayType()).create(WorkOrderDetailsViewModel.class);
                            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAY_ASSIGNMENT, null);
                            return new PaysheetAssignmentViewModel(this.roNumber, workOrderDetailsViewModel2);
                        }
                        return coroutine_suspended;
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        throw new CCCBusinessLogicException("Unable to locate the workOrder from paysheet " + this.paysheetId + " for worker: " + this.appViewModel.getWorkerId() + ", workfileId: " + this.roId, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadWorkOrderDetailsData(long j, long j2, WorkOrdersSettings workOrdersSettings, Continuation<? super List<WorkOrderDetailsFinalItemDto>> continuation) {
        AnonymousClass1 anonymousClass1;
        long j3;
        long j4;
        WorkOrderDetailsResult workOrderDetailsResult;
        WorkOrdersSettings workOrdersSettings2;
        Estimate result;
        List<EstimateLineItem> estimateLineItems;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object workOrderDetailsAsync = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(workOrderDetailsAsync);
            IWorkfileService iWorkfileService = this.workfileService;
            anonymousClass2.L$0 = workOrdersSettings;
            anonymousClass2.J$0 = j;
            anonymousClass2.J$1 = j2;
            anonymousClass2.label = 1;
            workOrderDetailsAsync = iWorkfileService.getWorkOrderDetailsAsync(j, j2, anonymousClass2);
            if (workOrderDetailsAsync != coroutine_suspended) {
                j3 = j;
                j4 = j2;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j4 = anonymousClass2.J$1;
            j3 = anonymousClass2.J$0;
            workOrdersSettings = (WorkOrdersSettings) anonymousClass2.L$0;
            ResultKt.throwOnFailure(workOrderDetailsAsync);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = anonymousClass2.J$1;
            long j6 = anonymousClass2.J$0;
            workOrderDetailsResult = (WorkOrderDetailsResult) anonymousClass2.L$1;
            workOrdersSettings2 = (WorkOrdersSettings) anonymousClass2.L$0;
            ResultKt.throwOnFailure(workOrderDetailsAsync);
        }
        WorkOrdersViewModel.Companion companion = WorkOrdersViewModel.INSTANCE;
        WorkOrderDetails result2 = workOrderDetailsResult.getResult();
        Intrinsics.checkNotNull(result2);
        List<WorkOrderDetailsLineItem> items = result2.getItems();
        result = ((EstimateResult) workOrderDetailsAsync).getResult();
        if (result != null) {
            estimateLineItems = result.getEstimateLineItems();
        } else {
            estimateLineItems = null;
        }
        return companion.matchWorkOrderDetailsWithEstimateLines(items, estimateLineItems, !workOrdersSettings2.getShouldHideAssignedHoursForTechnicians());
        WorkOrderDetailsResult workOrderDetailsResult2 = (WorkOrderDetailsResult) workOrderDetailsAsync;
        IWorkfileService iWorkfileService2 = this.workfileService;
        anonymousClass2.L$0 = workOrdersSettings;
        anonymousClass2.L$1 = workOrderDetailsResult2;
        anonymousClass2.J$0 = j3;
        anonymousClass2.J$1 = j4;
        anonymousClass2.label = 2;
        Object estimateAsync = iWorkfileService2.getEstimateAsync(j3, anonymousClass2);
        if (estimateAsync != coroutine_suspended) {
            workOrderDetailsAsync = estimateAsync;
            workOrderDetailsResult = workOrderDetailsResult2;
            workOrdersSettings2 = workOrdersSettings;
            WorkOrdersViewModel.Companion companion2 = WorkOrdersViewModel.INSTANCE;
            WorkOrderDetails result3 = workOrderDetailsResult.getResult();
            Intrinsics.checkNotNull(result3);
            List<WorkOrderDetailsLineItem> items2 = result3.getItems();
            result = ((EstimateResult) workOrderDetailsAsync).getResult();
            if (result != null) {
                estimateLineItems = result.getEstimateLineItems();
            } else {
                estimateLineItems = null;
            }
            return companion2.matchWorkOrderDetailsWithEstimateLines(items2, estimateLineItems, !workOrdersSettings2.getShouldHideAssignedHoursForTechnicians());
        }
        return coroutine_suspended;
    }

    public final void trackPayAdjustmentSelectedEvent() {
        getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAYREQUEST_ADJUSTMENT, null);
    }
}
