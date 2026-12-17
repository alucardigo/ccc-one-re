package com.cccis.cccone.views.myPay.paySheet;

import com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetAssignmentViewModel;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000b0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/PaysheetContext;", "", "payHistoryVM", "Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;", "timeCardVM", "Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel;", "paySheetVM", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetViewModel;", "viewAssignment", "Lkotlin/Function1;", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "", "viewPayChangeRequest", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getPayHistoryVM", "()Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;", "setPayHistoryVM", "(Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;)V", "getTimeCardVM", "()Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel;", "setTimeCardVM", "(Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel;)V", "getPaySheetVM", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetViewModel;", "setPaySheetVM", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetViewModel;)V", "getViewAssignment", "()Lkotlin/jvm/functions/Function1;", "setViewAssignment", "(Lkotlin/jvm/functions/Function1;)V", "getViewPayChangeRequest", "setViewPayChangeRequest", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetContext {
    public static final int $stable = 8;
    private PaysheetPayHistoryViewModel payHistoryVM;
    private PaysheetViewModel paySheetVM;
    private PaysheetTimeCardViewModel timeCardVM;
    private Function1<? super PaysheetAssignmentViewModel, Unit> viewAssignment;
    private Function1<? super PaysheetFlatRateRowViewModel, Unit> viewPayChangeRequest;

    public PaysheetContext(PaysheetPayHistoryViewModel paysheetPayHistoryViewModel, PaysheetTimeCardViewModel paysheetTimeCardViewModel, PaysheetViewModel paysheetViewModel, Function1<? super PaysheetAssignmentViewModel, Unit> viewAssignment, Function1<? super PaysheetFlatRateRowViewModel, Unit> viewPayChangeRequest) {
        Intrinsics.checkNotNullParameter(viewAssignment, "viewAssignment");
        Intrinsics.checkNotNullParameter(viewPayChangeRequest, "viewPayChangeRequest");
        this.payHistoryVM = paysheetPayHistoryViewModel;
        this.timeCardVM = paysheetTimeCardViewModel;
        this.paySheetVM = paysheetViewModel;
        this.viewAssignment = viewAssignment;
        this.viewPayChangeRequest = viewPayChangeRequest;
    }

    public /* synthetic */ PaysheetContext(PaysheetPayHistoryViewModel paysheetPayHistoryViewModel, PaysheetTimeCardViewModel paysheetTimeCardViewModel, PaysheetViewModel paysheetViewModel, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : paysheetPayHistoryViewModel, (i & 2) != 0 ? null : paysheetTimeCardViewModel, (i & 4) != 0 ? null : paysheetViewModel, function1, function2);
    }

    public final PaysheetPayHistoryViewModel getPayHistoryVM() {
        return this.payHistoryVM;
    }

    public final void setPayHistoryVM(PaysheetPayHistoryViewModel paysheetPayHistoryViewModel) {
        this.payHistoryVM = paysheetPayHistoryViewModel;
    }

    public final PaysheetTimeCardViewModel getTimeCardVM() {
        return this.timeCardVM;
    }

    public final void setTimeCardVM(PaysheetTimeCardViewModel paysheetTimeCardViewModel) {
        this.timeCardVM = paysheetTimeCardViewModel;
    }

    public final PaysheetViewModel getPaySheetVM() {
        return this.paySheetVM;
    }

    public final void setPaySheetVM(PaysheetViewModel paysheetViewModel) {
        this.paySheetVM = paysheetViewModel;
    }

    public final Function1<PaysheetAssignmentViewModel, Unit> getViewAssignment() {
        return this.viewAssignment;
    }

    public final void setViewAssignment(Function1<? super PaysheetAssignmentViewModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.viewAssignment = function1;
    }

    public final Function1<PaysheetFlatRateRowViewModel, Unit> getViewPayChangeRequest() {
        return this.viewPayChangeRequest;
    }

    public final void setViewPayChangeRequest(Function1<? super PaysheetFlatRateRowViewModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.viewPayChangeRequest = function1;
    }
}
