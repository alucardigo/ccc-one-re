package com.cccis.framework.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.framework.ui.AdjustableTabLayout;
import com.cccis.framework.ui.R;

/* JADX INFO: loaded from: classes7.dex */
public final class AdjustableTabLayoutBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final AdjustableTabLayout tabLayout;

    private AdjustableTabLayoutBinding(LinearLayout linearLayout, AdjustableTabLayout adjustableTabLayout) {
        this.rootView = linearLayout;
        this.tabLayout = adjustableTabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static AdjustableTabLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AdjustableTabLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.adjustable_tab_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static AdjustableTabLayoutBinding bind(View view) {
        int i = R.id.tab_layout;
        AdjustableTabLayout adjustableTabLayout = (AdjustableTabLayout) ViewBindings.findChildViewById(view, i);
        if (adjustableTabLayout != null) {
            return new AdjustableTabLayoutBinding((LinearLayout) view, adjustableTabLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
