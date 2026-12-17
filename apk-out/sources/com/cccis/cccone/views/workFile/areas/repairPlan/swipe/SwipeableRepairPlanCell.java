package com.cccis.cccone.views.workFile.areas.repairPlan.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.cccis.cccone.databinding.WorkFileRepairPlanSwipeableListViewItemContainerBinding;
import com.cccis.cccone.views.workFile.areas.repairPlan.IRepairPlanCell;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanStatusIndicatorListViewItem;
import com.xenione.libs.swipemaker.SwipeLayout;

/* JADX INFO: loaded from: classes7.dex */
public class SwipeableRepairPlanCell extends SwipeableRepairPlanCellBase {
    private WorkFileRepairPlanSwipeableListViewItemContainerBinding binding;
    private IRepairPlanCell repairPlanCell;

    public SwipeableRepairPlanCell(Context context) {
        super(context);
        init(context);
    }

    public SwipeableRepairPlanCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public SwipeableRepairPlanCell(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        WorkFileRepairPlanSwipeableListViewItemContainerBinding workFileRepairPlanSwipeableListViewItemContainerBindingInflate = WorkFileRepairPlanSwipeableListViewItemContainerBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = workFileRepairPlanSwipeableListViewItemContainerBindingInflate;
        this.repairPlanCell = workFileRepairPlanSwipeableListViewItemContainerBindingInflate.repairPlanCell;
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
