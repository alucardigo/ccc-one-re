package com.cccis.cccone.views.navigationHub.locations;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.cccis.cccone.databinding.LocationsViewBinding;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationsView extends LinearLayout {
    private LocationsViewBinding binding;

    public LocationsButton getLocationsBtn() {
        return this.binding.locationsBtn;
    }

    public LocationsView(Context context) {
        super(context);
        init();
    }

    public LocationsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public LocationsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.binding = LocationsViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public void setLocation(RepairFacilityViewModel repairFacilityViewModel) {
        this.binding.locationsBtn.setLocationText(repairFacilityViewModel.name);
    }
}
