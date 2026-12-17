package com.cccis.cccone.views.myPay.paySheet.paysheetView.requests;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetBase;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetOtherPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.ReviewedOtherPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.SubmittedOtherPayRequest;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.services.payroll.PayrollManagementServiceError;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryItemViewModel;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetWageType;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: compiled from: OtherPayRequestRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/requests/OtherPayRequestRowViewModel;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/requests/PayRequestRowViewModel;", "isPayRequestEnabled", "", "request", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "paysheet", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "hasHRPay", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "payrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "paysheetType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "<init>", "(ZLcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;ZLcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "onViewPayHistory", "Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OtherPayRequestRowViewModel extends PayRequestRowViewModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final ICorePayrollManagementService payrollService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.OtherPayRequestRowViewModel$onViewPayHistory$1, reason: invalid class name */
    /* JADX INFO: compiled from: OtherPayRequestRowViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.OtherPayRequestRowViewModel", f = "OtherPayRequestRowViewModel.kt", i = {0, 0}, l = {36}, m = "onViewPayHistory", n = {"payRequestId", "payRequestType"}, nl = {45}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return OtherPayRequestRowViewModel.this.onViewPayHistory(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherPayRequestRowViewModel(boolean z, PayRequest request, PaysheetBase paysheet, boolean z2, ApplicationDialog appDialog, IAnalyticsService analyticsService, ICorePayrollManagementService payrollService, AppViewModel appViewModel, PaysheetWageType paysheetType) {
        super(z, request, paysheet, z2, appDialog, analyticsService, paysheetType);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(paysheet, "paysheet");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(paysheetType, "paysheetType");
        this.payrollService = payrollService;
        this.appViewModel = appViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.PayRequestRowViewModel
    public Object onViewPayHistory(Continuation<? super PaysheetPayHistoryViewModel> continuation) throws PayrollManagementServiceError.GetPayHistoryError {
        AnonymousClass1 anonymousClass1;
        String repairOrderNumber;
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
        Object otherPayRequestHistory = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(otherPayRequestHistory);
            PayRequest payRequest = getPayRequest();
            Long lBoxLong = payRequest != null ? Boxing.boxLong(payRequest.getPayRequestId()) : null;
            PayRequest payRequest2 = getPayRequest();
            String payRequestType = payRequest2 != null ? payRequest2.getPayRequestType() : null;
            if (payRequestType == null || lBoxLong == null) {
                throw new PayrollManagementServiceError.GetPayHistoryError(null, "Missing PayRequest Id or Type", 1, null);
            }
            ICorePayrollManagementService iCorePayrollManagementService = this.payrollService;
            int userId = (int) this.appViewModel.getUserId();
            int workerId = this.appViewModel.getWorkerId();
            long id = getPaysheet().getId();
            long jLongValue = lBoxLong.longValue();
            boolean hasHRPay = getHasHRPay();
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(lBoxLong);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(payRequestType);
            anonymousClass2.label = 1;
            otherPayRequestHistory = iCorePayrollManagementService.getOtherPayRequestHistory(userId, workerId, id, jLongValue, payRequestType, hasHRPay, anonymousClass2);
            if (otherPayRequestHistory == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(otherPayRequestHistory);
        }
        GetOtherPayRequestHistoryResponse getOtherPayRequestHistoryResponse = (GetOtherPayRequestHistoryResponse) otherPayRequestHistory;
        List<SubmittedOtherPayRequest> submittedRequests = getOtherPayRequestHistoryResponse.getSubmittedRequests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(submittedRequests, 10));
        Iterator<T> it = submittedRequests.iterator();
        while (it.hasNext()) {
            arrayList.add(new PaysheetPayHistoryItemViewModel((SubmittedOtherPayRequest) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        List<ReviewedOtherPayRequest> reviewedRequests = getOtherPayRequestHistoryResponse.getReviewedRequests();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(reviewedRequests, 10));
        Iterator<T> it2 = reviewedRequests.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new PaysheetPayHistoryItemViewModel((ReviewedOtherPayRequest) it2.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        if (arrayList4.size() > 1) {
            CollectionsKt.sortWith(arrayList4, new Comparator() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.OtherPayRequestRowViewModel$onViewPayHistory$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((PaysheetPayHistoryItemViewModel) t2).getModifiedDate(), ((PaysheetPayHistoryItemViewModel) t).getModifiedDate());
                }
            });
        }
        String str = DateTimeUtil.convertToString(getPaysheet().getPayPeriodStartDate(), "MM/dd") + " - " + DateTimeUtil.convertToString(getPaysheet().getPayPeriodEndDate(), "MM/dd");
        PayRequest payRequest3 = getPayRequest();
        if (payRequest3 == null || (repairOrderNumber = payRequest3.getRepairOrderNumber()) == null) {
            repairOrderNumber = "";
        }
        return new PaysheetPayHistoryViewModel(repairOrderNumber, getTitle(), str, arrayList4, getAnalyticsService());
    }
}
