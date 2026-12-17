package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import android.text.InputFilter;
import android.view.View;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BaseBottomSheetPickerListener;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleLicenseViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseCardDelegate;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BaseBottomSheetPickerListener;", "showLicenseStateBottomSheet", "", "vm", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseViewModel;", "onLicenseStateItemClicked", "position", "", "onExpirationDateClicked", "licenseFilters", "", "Landroid/text/InputFilter;", "getLicenseFilters", "()[Landroid/text/InputFilter;", "licenseNumberTextFocusListener", "Landroid/view/View$OnFocusChangeListener;", "getLicenseNumberTextFocusListener", "()Landroid/view/View$OnFocusChangeListener;", "licenseNumberTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getLicenseNumberTextController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehicleLicenseCardDelegate extends BaseBottomSheetPickerListener {
    InputFilter[] getLicenseFilters();

    ClearableEditTextController getLicenseNumberTextController();

    View.OnFocusChangeListener getLicenseNumberTextFocusListener();

    void onExpirationDateClicked();

    void onLicenseStateItemClicked(int position, VehicleLicenseViewModel vm);

    void showLicenseStateBottomSheet(VehicleLicenseViewModel vm);
}
