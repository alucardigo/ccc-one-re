package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScanManualVinViewBinding implements ViewBinding {
    public final TextView countTextView;
    public final TextInputEditText manualVinText;
    private final ConstraintLayout rootView;

    private VinScanManualVinViewBinding(ConstraintLayout constraintLayout, TextView textView, TextInputEditText textInputEditText) {
        this.rootView = constraintLayout;
        this.countTextView = textView;
        this.manualVinText = textInputEditText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static VinScanManualVinViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VinScanManualVinViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vin_scan_manual_vin_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static VinScanManualVinViewBinding bind(View view) {
        int i = R.id.countTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.manualVinText;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
            if (textInputEditText != null) {
                return new VinScanManualVinViewBinding((ConstraintLayout) view, textView, textInputEditText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
