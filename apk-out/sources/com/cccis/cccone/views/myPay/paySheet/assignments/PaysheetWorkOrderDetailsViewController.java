package com.cccis.cccone.views.myPay.paySheet.assignments;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewController;
import com.cccis.framework.ui.android.INavigationController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetWorkOrderDetailsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetWorkOrderDetailsViewController;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewController;", "paysheetAssignmentViewModel", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "activity", "Lcom/cccis/cccone/app/BaseRFActivity;", "navigatorController", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;Lcom/cccis/cccone/app/BaseRFActivity;Lcom/cccis/framework/ui/android/INavigationController;)V", "getNavigatorController", "()Lcom/cccis/framework/ui/android/INavigationController;", "onActivated", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetWorkOrderDetailsViewController extends WorkOrderDetailsViewController {
    public static final int $stable = 8;
    private final INavigationController navigatorController;
    private final PaysheetAssignmentViewModel paysheetAssignmentViewModel;

    public final INavigationController getNavigatorController() {
        return this.navigatorController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaysheetWorkOrderDetailsViewController(PaysheetAssignmentViewModel paysheetAssignmentViewModel, BaseRFActivity activity, INavigationController iNavigationController) {
        super(paysheetAssignmentViewModel.getWorkOrderDetailsVM(), activity);
        Intrinsics.checkNotNullParameter(paysheetAssignmentViewModel, "paysheetAssignmentViewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.paysheetAssignmentViewModel = paysheetAssignmentViewModel;
        this.navigatorController = iNavigationController;
        Toolbar toolbar = (Toolbar) this.view.findViewById(R.id.toolbar);
        toolbar.setTitle(paysheetAssignmentViewModel.getTitle());
        toolbar.setTitleTextColor(-16777216);
        toolbar.setNavigationIcon(R.drawable.ic_back_arrow);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetWorkOrderDetailsViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaysheetWorkOrderDetailsViewController._init_$lambda$0(this.f$0, view);
            }
        });
    }

    static final void _init_$lambda$0(PaysheetWorkOrderDetailsViewController paysheetWorkOrderDetailsViewController, View view) {
        INavigationController iNavigationController = paysheetWorkOrderDetailsViewController.navigatorController;
        if (iNavigationController != null) {
            iNavigationController.popViewController();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabMaterialSheetViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.view.postDelayed(new Runnable() { // from class: com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetWorkOrderDetailsViewController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.initialScrollToElasticContentStart();
            }
        }, 1L);
    }
}
