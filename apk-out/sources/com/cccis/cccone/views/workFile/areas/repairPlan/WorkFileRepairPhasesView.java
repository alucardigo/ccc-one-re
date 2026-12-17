package com.cccis.cccone.views.workFile.areas.repairPlan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.WorkFileRepairPhasesViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public class WorkFileRepairPhasesView extends LinearLayout {
    private WorkFileRepairPhasesViewBinding binding;

    public WorkFileRepairPhasesView(Context context) {
        super(context);
        init();
    }

    public WorkFileRepairPhasesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public WorkFileRepairPhasesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public void setNoRepairPlanView() {
        this.binding.emptyRepairPlanView.setVisibility(0);
        this.binding.repairPlanListView.setVisibility(8);
        this.binding.headerView.setVisibility(8);
    }

    private void init() {
        this.binding = WorkFileRepairPhasesViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public RepairPlanListView getRepairPlanListView() {
        return this.binding.repairPlanListView;
    }

    public LinearLayout getEmptyRepairPlanView() {
        return this.binding.emptyRepairPlanView;
    }

    public LinearLayout getHeaderView() {
        return this.binding.headerView;
    }

    public TextView getVehicleOutDateTextView() {
        return this.binding.vehicleOutDateTextView;
    }
}
