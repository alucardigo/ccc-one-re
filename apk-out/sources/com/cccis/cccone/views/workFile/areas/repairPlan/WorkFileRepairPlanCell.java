package com.cccis.cccone.views.workFile.areas.repairPlan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileRepairPlanListViewItemBinding;

/* JADX INFO: loaded from: classes7.dex */
public class WorkFileRepairPlanCell extends RelativeLayout implements IRepairPlanCell {
    private WorkFileRepairPlanListViewItemBinding binding;
    private RepairPhaseViewModel viewModel;

    public WorkFileRepairPlanCell(Context context) {
        super(context);
        init(null, 0);
    }

    public WorkFileRepairPlanCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public WorkFileRepairPlanCell(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.IRepairPlanCell
    public void setDatasource(RepairPhaseViewModel repairPhaseViewModel) {
        this.viewModel = repairPhaseViewModel;
        bindData();
    }

    private void init(AttributeSet attributeSet, int i) {
        this.binding = WorkFileRepairPlanListViewItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    private void bindData() {
        this.binding.nameLabel.setText(this.viewModel.name);
        this.binding.scheduledCompleteDateLabel.setText(this.viewModel.getFriendlyScheduledCompleteDateTime());
        configureCompletedDateTitle();
    }

    private void configureCompletedDateTitle() {
        if (this.viewModel.isCompleted) {
            this.binding.completedDateTitle.setText(WorkFileRepairPlanViewModel.ACTUAL_TEXT);
            this.binding.completedDateTitle.setTextColor(getResources().getColor(R.color.repair_plan_item_status_complete_indicator_color));
            this.binding.scheduledCompleteDateLabel.setTextColor(getResources().getColor(R.color.repair_plan_item_status_complete_indicator_color));
            return;
        }
        boolean zIsOverdue = this.viewModel.isOverdue();
        WorkFileRepairPlanListViewItemBinding workFileRepairPlanListViewItemBinding = this.binding;
        if (zIsOverdue) {
            workFileRepairPlanListViewItemBinding.completedDateTitle.setText(WorkFileRepairPlanViewModel.OVERDUE_TEXT);
            this.binding.completedDateTitle.setTextColor(getResources().getColor(R.color.repair_plan_item_status_overdue_indicator_color));
            this.binding.scheduledCompleteDateLabel.setTextColor(getResources().getColor(R.color.repair_plan_item_status_overdue_indicator_color));
        } else {
            workFileRepairPlanListViewItemBinding.completedDateTitle.setText(WorkFileRepairPlanViewModel.SCHEDULED_TEXT);
            this.binding.completedDateTitle.setTextColor(getResources().getColor(R.color.repair_plan_item_status_incomplete_text_color));
            this.binding.scheduledCompleteDateLabel.setTextColor(getResources().getColor(R.color.repair_plan_item_status_incomplete_text_color));
        }
    }
}
