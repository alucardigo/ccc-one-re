package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileRepairPlanStatusIndicatorListViewItemBinding implements ViewBinding {
    public final View bottomView;
    public final ImageView icon;
    private final LinearLayout rootView;
    public final View topView;

    private WorkFileRepairPlanStatusIndicatorListViewItemBinding(LinearLayout linearLayout, View view, ImageView imageView, View view2) {
        this.rootView = linearLayout;
        this.bottomView = view;
        this.icon = imageView;
        this.topView = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileRepairPlanStatusIndicatorListViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileRepairPlanStatusIndicatorListViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_repair_plan_status_indicator_list_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileRepairPlanStatusIndicatorListViewItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.bottomView;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = android.R.id.icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, android.R.id.icon);
            if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.topView))) != null) {
                return new WorkFileRepairPlanStatusIndicatorListViewItemBinding((LinearLayout) view, viewFindChildViewById2, imageView, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
