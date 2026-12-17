package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.navigationHub.locations.LocationsButton;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationsViewBinding implements ViewBinding {
    public final LocationsButton locationsBtn;
    private final LinearLayout rootView;

    private LocationsViewBinding(LinearLayout linearLayout, LocationsButton locationsButton) {
        this.rootView = linearLayout;
        this.locationsBtn = locationsButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LocationsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LocationsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.locations_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LocationsViewBinding bind(View view) {
        int i = R.id.locations_btn;
        LocationsButton locationsButton = (LocationsButton) ViewBindings.findChildViewById(view, i);
        if (locationsButton != null) {
            return new LocationsViewBinding((LinearLayout) view, locationsButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
