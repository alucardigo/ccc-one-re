package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.widget.CCCImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationSearchBoxBinding implements ViewBinding {
    public final CCCImageView locationSearchClear;
    public final RelativeLayout locationSearchContainer;
    public final EditText locationSearchEdittext;
    private final LinearLayout rootView;

    private LocationSearchBoxBinding(LinearLayout linearLayout, CCCImageView cCCImageView, RelativeLayout relativeLayout, EditText editText) {
        this.rootView = linearLayout;
        this.locationSearchClear = cCCImageView;
        this.locationSearchContainer = relativeLayout;
        this.locationSearchEdittext = editText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LocationSearchBoxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LocationSearchBoxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.location_search_box, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LocationSearchBoxBinding bind(View view) {
        int i = R.id.location_search_clear;
        CCCImageView cCCImageView = (CCCImageView) ViewBindings.findChildViewById(view, i);
        if (cCCImageView != null) {
            i = R.id.location_search_container;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.location_search_edittext;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                if (editText != null) {
                    return new LocationSearchBoxBinding((LinearLayout) view, cCCImageView, relativeLayout, editText);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
