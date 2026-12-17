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
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanTaskCell;
import com.xenione.libs.swipemaker.SwipeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding implements ViewBinding {
    public final RepairPlanItemInlineEditorView backgroundView;
    public final View divider;
    public final SwipeLayout foregroundView;
    public final RepairPlanStatusIndicatorListViewItem indicatorView;
    public final WorkFileRepairPlanTaskCell repairPlanCell;
    private final FrameLayout rootView;

    private WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding(FrameLayout frameLayout, RepairPlanItemInlineEditorView repairPlanItemInlineEditorView, View view, SwipeLayout swipeLayout, RepairPlanStatusIndicatorListViewItem repairPlanStatusIndicatorListViewItem, WorkFileRepairPlanTaskCell workFileRepairPlanTaskCell) {
        this.rootView = frameLayout;
        this.backgroundView = repairPlanItemInlineEditorView;
        this.divider = view;
        this.foregroundView = swipeLayout;
        this.indicatorView = repairPlanStatusIndicatorListViewItem;
        this.repairPlanCell = workFileRepairPlanTaskCell;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_repair_plan_task_swipeable_list_view_item_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding bind(View view) {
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
                    WorkFileRepairPlanTaskCell workFileRepairPlanTaskCell = (WorkFileRepairPlanTaskCell) ViewBindings.findChildViewById(view, i);
                    if (workFileRepairPlanTaskCell != null) {
                        return new WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding((FrameLayout) view, repairPlanItemInlineEditorView, viewFindChildViewById, swipeLayout, repairPlanStatusIndicatorListViewItem, workFileRepairPlanTaskCell);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
