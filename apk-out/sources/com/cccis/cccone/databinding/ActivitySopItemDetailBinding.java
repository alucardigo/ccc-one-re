package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivitySopItemDetailBinding implements ViewBinding {
    public final CoordinatorLayout rootLayout;
    private final CoordinatorLayout rootView;
    public final FrameLayout sopItemDetailContainer;
    public final ToolbarChecklistDetailBinding toolbar;

    private ActivitySopItemDetailBinding(CoordinatorLayout coordinatorLayout, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout, ToolbarChecklistDetailBinding toolbarChecklistDetailBinding) {
        this.rootView = coordinatorLayout;
        this.rootLayout = coordinatorLayout2;
        this.sopItemDetailContainer = frameLayout;
        this.toolbar = toolbarChecklistDetailBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySopItemDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySopItemDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sop_item_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySopItemDetailBinding bind(View view) {
        View viewFindChildViewById;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
        int i = R.id.sopItemDetailContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.toolbar))) != null) {
            return new ActivitySopItemDetailBinding(coordinatorLayout, coordinatorLayout, frameLayout, ToolbarChecklistDetailBinding.bind(viewFindChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
