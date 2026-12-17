package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanStatusIndicatorListViewItem;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanCell;
import com.xenione.libs.swipemaker.SwipeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileRepairPlanSwipeableListViewItemContainerBinding implements ViewBinding {
    public final RepairPlanItemInlineEditorView backgroundView;
    public final View divider;
    public final SwipeLayout foregroundView;
    public final RepairPlanStatusIndicatorListViewItem indicatorView;
    public final WorkFileRepairPlanCell repairPlanCell;
    private final FrameLayout rootView;

    private WorkFileRepairPlanSwipeableListViewItemContainerBinding(FrameLayout frameLayout, RepairPlanItemInlineEditorView repairPlanItemInlineEditorView, View view, SwipeLayout swipeLayout, RepairPlanStatusIndicatorListViewItem repairPlanStatusIndicatorListViewItem, WorkFileRepairPlanCell workFileRepairPlanCell) {
        this.rootView = frameLayout;
        this.backgroundView = repairPlanItemInlineEditorView;
        this.divider = view;
        this.foregroundView = swipeLayout;
        this.indicatorView = repairPlanStatusIndicatorListViewItem;
        this.repairPlanCell = workFileRepairPlanCell;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileRepairPlanSwipeableListViewItemContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileRepairPlanSwipeableListViewItemContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_repair_plan_swipeable_list_view_item_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileRepairPlanSwipeableListViewItemContainerBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.backgroundView;
        RepairPlanItemInlineEditorView repairPlanItemInlineEditorView = (RepairPlanItemInlineEditorView) ViewBindings.findChildViewById(view, i);
        if (repairPlanItemInlineEditorView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
            i = R.id.foregroundView;
            SwipeLayout swipeLayout = (SwipeLayout) ViewBindings.findChildViewById(view, i);
            if (swipeLayout != null) {
                i = R.id.indicatorView;
                RepairPlanStatusIndicatorListViewItem repairPlanStatusIndicatorListViewItem = (RepairPlanStatusIndicatorListViewItem) ViewBindings.findChildViewById(view, i);
                if (repairPlanStatusIndicatorListViewItem != null) {
                    i = R.id.repairPlanCell;
                    WorkFileRepairPlanCell workFileRepairPlanCell = (WorkFileRepairPlanCell) ViewBindings.findChildViewById(view, i);
                    if (workFileRepairPlanCell != null) {
                        return new WorkFileRepairPlanSwipeableListViewItemContainerBinding((FrameLayout) view, repairPlanItemInlineEditorView, viewFindChildViewById, swipeLayout, repairPlanStatusIndicatorListViewItem, workFileRepairPlanCell);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
