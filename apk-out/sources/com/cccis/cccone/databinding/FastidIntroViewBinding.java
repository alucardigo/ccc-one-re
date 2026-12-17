package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.widget.PulsatingPageIndicatorView;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import com.cccis.framework.ui.widget.ViewPagerEx;

/* JADX INFO: loaded from: classes6.dex */
public final class FastidIntroViewBinding implements ViewBinding {
    public final PulsatingPageIndicatorView pageIndicatorView;
    private final LinearLayout rootView;
    public final SlidingTabLayout slidingTabLayout;
    public final ViewPagerEx viewPager;

    private FastidIntroViewBinding(LinearLayout linearLayout, PulsatingPageIndicatorView pulsatingPageIndicatorView, SlidingTabLayout slidingTabLayout, ViewPagerEx viewPagerEx) {
        this.rootView = linearLayout;
        this.pageIndicatorView = pulsatingPageIndicatorView;
        this.slidingTabLayout = slidingTabLayout;
        this.viewPager = viewPagerEx;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FastidIntroViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FastidIntroViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fastid_intro_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FastidIntroViewBinding bind(View view) {
        int i = R.id.pageIndicatorView;
        PulsatingPageIndicatorView pulsatingPageIndicatorView = (PulsatingPageIndicatorView) ViewBindings.findChildViewById(view, i);
        if (pulsatingPageIndicatorView != null) {
            i = R.id.sliding_tab_layout;
            SlidingTabLayout slidingTabLayout = (SlidingTabLayout) ViewBindings.findChildViewById(view, i);
            if (slidingTabLayout != null) {
                i = R.id.view_pager;
                ViewPagerEx viewPagerEx = (ViewPagerEx) ViewBindings.findChildViewById(view, i);
                if (viewPagerEx != null) {
                    return new FastidIntroViewBinding((LinearLayout) view, pulsatingPageIndicatorView, slidingTabLayout, viewPagerEx);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
