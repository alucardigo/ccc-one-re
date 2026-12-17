package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.AdjustableTabLayout;
import com.cccis.framework.ui.widget.ViewPagerEx;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileViewBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final AdjustableTabLayout tabLayout;
    public final ViewPagerEx viewPager;

    private WorkfileViewBinding(LinearLayout linearLayout, AdjustableTabLayout adjustableTabLayout, ViewPagerEx viewPagerEx) {
        this.rootView = linearLayout;
        this.tabLayout = adjustableTabLayout;
        this.viewPager = viewPagerEx;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileViewBinding bind(View view) {
        int i = R.id.tab_layout;
        AdjustableTabLayout adjustableTabLayout = (AdjustableTabLayout) ViewBindings.findChildViewById(view, i);
        if (adjustableTabLayout != null) {
            i = R.id.view_pager;
            ViewPagerEx viewPagerEx = (ViewPagerEx) ViewBindings.findChildViewById(view, i);
            if (viewPagerEx != null) {
                return new WorkfileViewBinding((LinearLayout) view, adjustableTabLayout, viewPagerEx);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
