package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.compose.ui.platform.ComposeView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.home.ActionBarView;

/* JADX INFO: loaded from: classes6.dex */
public final class HomeViewNewBinding implements ViewBinding {
    public final ComposeView composeActionBar;
    public final FrameLayout contentFrame;
    public final ActionBarView homeActionBar;
    public final LinearLayout refreshContainer;
    private final LinearLayout rootView;
    public final LinearLayout scrollContent;
    public final ScrollView scrollView;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final LinearLayout underBarContainer;

    private HomeViewNewBinding(LinearLayout linearLayout, ComposeView composeView, FrameLayout frameLayout, ActionBarView actionBarView, LinearLayout linearLayout2, LinearLayout linearLayout3, ScrollView scrollView, SwipeRefreshLayout swipeRefreshLayout, LinearLayout linearLayout4) {
        this.rootView = linearLayout;
        this.composeActionBar = composeView;
        this.contentFrame = frameLayout;
        this.homeActionBar = actionBarView;
        this.refreshContainer = linearLayout2;
        this.scrollContent = linearLayout3;
        this.scrollView = scrollView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.underBarContainer = linearLayout4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static HomeViewNewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HomeViewNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.home_view_new, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static HomeViewNewBinding bind(View view) {
        int i = R.id.compose_action_bar;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null) {
            i = R.id.content_frame;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.home_action_bar;
                ActionBarView actionBarView = (ActionBarView) ViewBindings.findChildViewById(view, i);
                if (actionBarView != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R.id.scrollContent;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.scrollView;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                        if (scrollView != null) {
                            i = R.id.swipe_refresh_layout;
                            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(view, i);
                            if (swipeRefreshLayout != null) {
                                i = R.id.under_bar_container;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout3 != null) {
                                    return new HomeViewNewBinding(linearLayout, composeView, frameLayout, actionBarView, linearLayout, linearLayout2, scrollView, swipeRefreshLayout, linearLayout3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
