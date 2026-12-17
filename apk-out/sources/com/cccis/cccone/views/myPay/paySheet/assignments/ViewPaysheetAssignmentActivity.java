package com.cccis.cccone.views.myPay.paySheet.assignments;

import android.os.Bundle;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.tools.BundleTooLargeHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewPaysheetAssignmentActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0013H\u0014J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/assignments/ViewPaysheetAssignmentActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "workOrderDetailsVC", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetWorkOrderDetailsViewController;", "getWorkOrderDetailsVC", "()Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetWorkOrderDetailsViewController;", "setWorkOrderDetailsVC", "(Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetWorkOrderDetailsViewController;)V", "paysheetAssignmentVM", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "getPaysheetAssignmentVM", "()Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "setPaysheetAssignmentVM", "(Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewPaysheetAssignmentActivity extends BaseRFActivity {
    public static final int $stable = 8;
    public PaysheetAssignmentViewModel paysheetAssignmentVM;
    public PaysheetWorkOrderDetailsViewController workOrderDetailsVC;

    public final PaysheetWorkOrderDetailsViewController getWorkOrderDetailsVC() {
        PaysheetWorkOrderDetailsViewController paysheetWorkOrderDetailsViewController = this.workOrderDetailsVC;
        if (paysheetWorkOrderDetailsViewController != null) {
            return paysheetWorkOrderDetailsViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workOrderDetailsVC");
        return null;
    }

    public final void setWorkOrderDetailsVC(PaysheetWorkOrderDetailsViewController paysheetWorkOrderDetailsViewController) {
        Intrinsics.checkNotNullParameter(paysheetWorkOrderDetailsViewController, "<set-?>");
        this.workOrderDetailsVC = paysheetWorkOrderDetailsViewController;
    }

    public final PaysheetAssignmentViewModel getPaysheetAssignmentVM() {
        PaysheetAssignmentViewModel paysheetAssignmentViewModel = this.paysheetAssignmentVM;
        if (paysheetAssignmentViewModel != null) {
            return paysheetAssignmentViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paysheetAssignmentVM");
        return null;
    }

    public final void setPaysheetAssignmentVM(PaysheetAssignmentViewModel paysheetAssignmentViewModel) {
        Intrinsics.checkNotNullParameter(paysheetAssignmentViewModel, "<set-?>");
        this.paysheetAssignmentVM = paysheetAssignmentViewModel;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Object obj = extras.get(ViewPaysheetAssignmentActivityKt.PAYSHEET_ASSIGNMENT_VM_KEY);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetAssignmentViewModelDto");
        setPaysheetAssignmentVM(((PaysheetAssignmentViewModelDto) obj).toDomainObject());
        PaysheetAssignmentViewModel paysheetAssignmentVM = getPaysheetAssignmentVM();
        if (paysheetAssignmentVM != null) {
            setWorkOrderDetailsVC(new PaysheetWorkOrderDetailsViewController(paysheetAssignmentVM, this, null));
            getWorkOrderDetailsVC().execute();
            addDisposable(getWorkOrderDetailsVC());
            setContentView(getWorkOrderDetailsVC().getView());
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable(ViewPaysheetAssignmentActivityKt.PAYSHEET_ASSIGNMENT_VM_KEY, ViewPaysheetAssignmentActivityKt.toDto(getPaysheetAssignmentVM()));
        if (BundleTooLargeHelper.INSTANCE.isTooLarge(outState)) {
            outState.clear();
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        PaysheetAssignmentViewModelDto paysheetAssignmentViewModelDto = (PaysheetAssignmentViewModelDto) savedInstanceState.getParcelable(ViewPaysheetAssignmentActivityKt.PAYSHEET_ASSIGNMENT_VM_KEY);
        if (paysheetAssignmentViewModelDto != null) {
            setPaysheetAssignmentVM(paysheetAssignmentViewModelDto.toDomainObject());
        }
    }
}
