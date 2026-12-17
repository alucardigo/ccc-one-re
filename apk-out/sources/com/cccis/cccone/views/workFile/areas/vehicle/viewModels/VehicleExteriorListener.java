package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import android.view.View;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleExteriorViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0012\u0010\u0010\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorListener;", "", "onExteriorColorClicked", "", "currentExteriorColor", "", "paintCodeTextFocusListener", "Landroid/view/View$OnFocusChangeListener;", "getPaintCodeTextFocusListener", "()Landroid/view/View$OnFocusChangeListener;", "paintCodeTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getPaintCodeTextController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "trimCodeTextFocusListener", "getTrimCodeTextFocusListener", "trimCodeTextController", "getTrimCodeTextController", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehicleExteriorListener {
    ClearableEditTextController getPaintCodeTextController();

    View.OnFocusChangeListener getPaintCodeTextFocusListener();

    ClearableEditTextController getTrimCodeTextController();

    View.OnFocusChangeListener getTrimCodeTextFocusListener();

    void onExteriorColorClicked(String currentExteriorColor);
}
