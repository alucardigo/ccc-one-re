package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.widget.PulsatingPageIndicatorView;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import com.cccis.framework.ui.widget.ViewPagerEx;

/* JADX INFO: loaded from: classes6.dex */
public final class IntroViewBinding implements ViewBinding {
    public final Button loginBtn;
    public final PulsatingPageIndicatorView pageIndicatorView;
    private final LinearLayout rootView;
    public final SlidingTabLayout slidingTabLayout;
    public final ViewPagerEx viewPager;

    private IntroViewBinding(LinearLayout linearLayout, Button button, PulsatingPageIndicatorView pulsatingPageIndicatorView, SlidingTabLayout slidingTabLayout, ViewPagerEx viewPagerEx) {
        this.rootView = linearLayout;
        this.loginBtn = button;
        this.pageIndicatorView = pulsatingPageIndicatorView;
        this.slidingTabLayout = slidingTabLayout;
        this.viewPager = viewPagerEx;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static IntroViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IntroViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.intro_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static IntroViewBinding bind(View view) {
        int i = R.id.loginBtn;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.pageIndicatorView;
            PulsatingPageIndicatorView pulsatingPageIndicatorView = (PulsatingPageIndicatorView) ViewBindings.findChildViewById(view, i);
            if (pulsatingPageIndicatorView != null) {
                i = R.id.sliding_tab_layout;
                SlidingTabLayout slidingTabLayout = (SlidingTabLayout) ViewBindings.findChildViewById(view, i);
                if (slidingTabLayout != null) {
                    i = R.id.view_pager;
                    ViewPagerEx viewPagerEx = (ViewPagerEx) ViewBindings.findChildViewById(view, i);
                    if (viewPagerEx != null) {
                        return new IntroViewBinding((LinearLayout) view, button, pulsatingPageIndicatorView, slidingTabLayout, viewPagerEx);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
