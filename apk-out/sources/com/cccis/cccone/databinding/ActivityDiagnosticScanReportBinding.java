package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.cccis.cccone.R;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityDiagnosticScanReportBinding implements ViewBinding {
    public final ViewPager2 pager;
    private final ConstraintLayout rootView;
    public final View tabBackground;
    public final TabLayout tabLayout;
    public final Toolbar toolbar;

    private ActivityDiagnosticScanReportBinding(ConstraintLayout constraintLayout, ViewPager2 viewPager2, View view, TabLayout tabLayout, Toolbar toolbar) {
        this.rootView = constraintLayout;
        this.pager = viewPager2;
        this.tabBackground = view;
        this.tabLayout = tabLayout;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDiagnosticScanReportBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDiagnosticScanReportBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_diagnostic_scan_report, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDiagnosticScanReportBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.pager;
        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
        if (viewPager2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tab_background))) != null) {
            i = R.id.tabLayout;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
            if (tabLayout != null) {
                i = R.id.toolbar;
                Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                if (toolbar != null) {
                    return new ActivityDiagnosticScanReportBinding((ConstraintLayout) view, viewPager2, viewFindChildViewById, tabLayout, toolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
