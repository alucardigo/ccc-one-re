package com.cccis.cccone.views.workFile.areas.repairPlan.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.cccis.cccone.databinding.WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding;
import com.cccis.cccone.views.workFile.areas.repairPlan.IRepairPlanCell;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanStatusIndicatorListViewItem;
import com.xenione.libs.swipemaker.SwipeLayout;

/* JADX INFO: loaded from: classes7.dex */
public class SwipeableRepairPlanTaskCell extends SwipeableRepairPlanCellBase {
    private WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding binding;
    private IRepairPlanCell repairPlanCell;

    public SwipeableRepairPlanTaskCell(Context context) {
        super(context);
        init(context);
    }

    public SwipeableRepairPlanTaskCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public SwipeableRepairPlanTaskCell(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding workFileRepairPlanTaskSwipeableListViewItemContainerBindingInflate = WorkFileRepairPlanTaskSwipeableListViewItemContainerBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = workFileRepairPlanTaskSwipeableListViewItemContainerBindingInflate;
        this.repairPlanCell = workFileRepairPlanTaskSwipeableListViewItemContainerBindingInflate.repairPlanCell;
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase
    public IRepairPlanCell getRepairPlanCell() {
        return this.repairPlanCell;
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase
    public RepairPlanStatusIndicatorListViewItem getIndicatorView() {
        return this.binding.indicatorView;
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase
    public View getDividerView() {
        return this.binding.divider;
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase
    public SwipeLayout getSwipeLayout() {
        return this.binding.foregroundView;
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase
    public RepairPlanItemInlineEditorView getInlineEditorView() {
        return this.binding.backgroundView;
    }
}
