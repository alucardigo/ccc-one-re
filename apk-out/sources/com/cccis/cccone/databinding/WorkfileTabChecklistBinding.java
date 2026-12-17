package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileTabChecklistBinding implements ViewBinding {
    public final FrameLayout checklistContentView;
    public final TabLayout checklistFiltersTabLayout;
    public final ConstraintLayout checklistTabRoot;
    public final WorkfileChecklistEmptyViewBinding emptyChecklistView;
    public final RelativeLayout fabContainer;
    public final TextView fabText;
    private final ConstraintLayout rootView;

    private WorkfileTabChecklistBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, TabLayout tabLayout, ConstraintLayout constraintLayout2, WorkfileChecklistEmptyViewBinding workfileChecklistEmptyViewBinding, RelativeLayout relativeLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.checklistContentView = frameLayout;
        this.checklistFiltersTabLayout = tabLayout;
        this.checklistTabRoot = constraintLayout2;
        this.emptyChecklistView = workfileChecklistEmptyViewBinding;
        this.fabContainer = relativeLayout;
        this.fabText = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileTabChecklistBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileTabChecklistBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_tab_checklist, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileTabChecklistBinding bind(View view) {
        int i = R.id.checklistContentView;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.checklistFiltersTabLayout;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
            if (tabLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.emptyChecklistView;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
                if (viewFindChildViewById != null) {
                    WorkfileChecklistEmptyViewBinding workfileChecklistEmptyViewBindingBind = WorkfileChecklistEmptyViewBinding.bind(viewFindChildViewById);
                    i = R.id.fabContainer;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                    if (relativeLayout != null) {
                        i = R.id.fabText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new WorkfileTabChecklistBinding(constraintLayout, frameLayout, tabLayout, constraintLayout, workfileChecklistEmptyViewBindingBind, relativeLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
