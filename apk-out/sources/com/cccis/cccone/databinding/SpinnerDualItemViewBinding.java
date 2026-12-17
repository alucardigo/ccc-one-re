package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class SpinnerDualItemViewBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView text1;
    public final TextView text2;

    private SpinnerDualItemViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.text1 = textView;
        this.text2 = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SpinnerDualItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SpinnerDualItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.spinner_dual_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SpinnerDualItemViewBinding bind(View view) {
        int i = android.R.id.text1;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, android.R.id.text1);
        if (textView != null) {
            i = android.R.id.text2;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, android.R.id.text2);
            if (textView2 != null) {
                return new SpinnerDualItemViewBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
