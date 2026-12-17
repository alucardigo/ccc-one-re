package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.widget.CCCImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationsBtnBinding implements ViewBinding {
    public final CCCImageView locationBtnIcon;
    public final TextView locationLabel;
    private final ConstraintLayout rootView;

    private LocationsBtnBinding(ConstraintLayout constraintLayout, CCCImageView cCCImageView, TextView textView) {
        this.rootView = constraintLayout;
        this.locationBtnIcon = cCCImageView;
        this.locationLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LocationsBtnBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LocationsBtnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.locations_btn, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LocationsBtnBinding bind(View view) {
        int i = R.id.location_btn_icon;
        CCCImageView cCCImageView = (CCCImageView) ViewBindings.findChildViewById(view, i);
        if (cCCImageView != null) {
            i = R.id.location_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new LocationsBtnBinding((ConstraintLayout) view, cCCImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
