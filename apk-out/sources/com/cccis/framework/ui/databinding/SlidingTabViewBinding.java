package com.cccis.framework.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import com.cccis.framework.ui.widget.ViewPagerEx;

/* JADX INFO: loaded from: classes7.dex */
public final class SlidingTabViewBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final SlidingTabLayout slidingTabLayout;
    public final ViewPagerEx viewPager;

    private SlidingTabViewBinding(LinearLayout linearLayout, SlidingTabLayout slidingTabLayout, ViewPagerEx viewPagerEx) {
        this.rootView = linearLayout;
        this.slidingTabLayout = slidingTabLayout;
        this.viewPager = viewPagerEx;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SlidingTabViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SlidingTabViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.sliding_tab_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SlidingTabViewBinding bind(View view) {
        int i = R.id.sliding_tab_layout;
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) ViewBindings.findChildViewById(view, i);
        if (slidingTabLayout != null) {
            i = R.id.view_pager;
            ViewPagerEx viewPagerEx = (ViewPagerEx) ViewBindings.findChildViewById(view, i);
            if (viewPagerEx != null) {
                return new SlidingTabViewBinding((LinearLayout) view, slidingTabLayout, viewPagerEx);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
