package com.cccis.cccone.views.myPay.paySheet.assignments;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewPaysheetAssignmentActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"startViewPaysheetAssignmentActivity", "", "Landroid/app/Activity;", "paysheetAssignmentVM", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "PAYSHEET_ASSIGNMENT_VM_KEY", "", "REQUEST_VIEW_PAYSHEET_ASSIGNMENT", "", "toDto", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModelDto;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewPaysheetAssignmentActivityKt {
    public static final String PAYSHEET_ASSIGNMENT_VM_KEY = "paysheet_assignment_model";
    public static final int REQUEST_VIEW_PAYSHEET_ASSIGNMENT = 59654;

    public static final void startViewPaysheetAssignmentActivity(Activity activity, PaysheetAssignmentViewModel paysheetAssignmentVM) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(paysheetAssignmentVM, "paysheetAssignmentVM");
        Intent intent = new Intent(activity, (Class<?>) ViewPaysheetAssignmentActivity.class);
        intent.addFlags(67108864);
        intent.putExtra(PAYSHEET_ASSIGNMENT_VM_KEY, toDto(paysheetAssignmentVM));
        activity.startActivityForResult(intent, REQUEST_VIEW_PAYSHEET_ASSIGNMENT);
    }

    public static final PaysheetAssignmentViewModelDto toDto(PaysheetAssignmentViewModel paysheetAssignmentViewModel) {
        Intrinsics.checkNotNullParameter(paysheetAssignmentViewModel, "<this>");
        return new PaysheetAssignmentViewModelDto(paysheetAssignmentViewModel.getRoNumber(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getDetailsFinalItemDto(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getTitle(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getShouldShowAssignedHours(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getShowLaborAsUnits(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getWorkerType(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getTeamType(), paysheetAssignmentViewModel.getWorkOrderDetailsVM().getPayType());
    }
}
