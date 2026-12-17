package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.os.Bundle;
import android.os.Parcelable;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.framework.ui.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkOrderDetailsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsActivity extends BaseRFActivity {
    public static final int $stable = 8;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.slide_in_right, R.anim.hold);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_DETAILS_ARGS_PARCEL");
        if (parcelableExtra != null) {
            WorkOrderDetailsArgumentsParcel workOrderDetailsArgumentsParcel = (WorkOrderDetailsArgumentsParcel) parcelableExtra;
            final WorkOrderDetailsViewController workOrderDetailsViewController = new WorkOrderDetailsViewController((WorkOrderDetailsViewModel) new WorkOrderDetailsViewModelFactory(workOrderDetailsArgumentsParcel.getDetailsFinalItems(), workOrderDetailsArgumentsParcel.getTitle(), workOrderDetailsArgumentsParcel.getShouldShowAssignedHours(), workOrderDetailsArgumentsParcel.getShowLaborAsUnits(), workOrderDetailsArgumentsParcel.getWorkerType(), workOrderDetailsArgumentsParcel.getTeamType(), workOrderDetailsArgumentsParcel.getPayType()).create(WorkOrderDetailsViewModel.class), this);
            setContentView(workOrderDetailsViewController.getView());
            workOrderDetailsViewController.execute();
            addDisposable(workOrderDetailsViewController);
            workOrderDetailsViewController.getView().postDelayed(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    workOrderDetailsViewController.initialScrollToElasticContentStart();
                }
            }, 1L);
            EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, android.R.color.white, false, 4, null);
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.hold, R.anim.slide_out_right);
    }
}
