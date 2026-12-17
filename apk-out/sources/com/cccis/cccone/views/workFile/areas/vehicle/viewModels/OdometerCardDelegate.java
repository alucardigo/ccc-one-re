package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import android.view.View;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleOdometerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/OdometerCardDelegate;", "", "odometerTextFocusListener", "Landroid/view/View$OnFocusChangeListener;", "getOdometerTextFocusListener", "()Landroid/view/View$OnFocusChangeListener;", "odometerTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getOdometerTextController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OdometerCardDelegate {
    ClearableEditTextController getOdometerTextController();

    View.OnFocusChangeListener getOdometerTextFocusListener();
}
