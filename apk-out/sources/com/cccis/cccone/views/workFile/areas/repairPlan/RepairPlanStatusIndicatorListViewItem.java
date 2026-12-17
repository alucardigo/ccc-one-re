package com.cccis.cccone.views.workFile.areas.repairPlan;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.cccis.cccone.databinding.WorkFileRepairPlanStatusIndicatorListViewItemBinding;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.R;

/* JADX INFO: loaded from: classes7.dex */
public class RepairPlanStatusIndicatorListViewItem extends LinearLayout {
    private WorkFileRepairPlanStatusIndicatorListViewItemBinding binding;
    private int count;
    private int index;
    RepairPhaseViewModel viewModel;

    public RepairPlanStatusIndicatorListViewItem(Context context) {
        super(context);
        init(null, 0);
    }

    public RepairPlanStatusIndicatorListViewItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public RepairPlanStatusIndicatorListViewItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    private void init(AttributeSet attributeSet, int i) {
        this.binding = WorkFileRepairPlanStatusIndicatorListViewItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public void setDataSource(RepairPhaseViewModel repairPhaseViewModel, int i, int i2) {
        this.viewModel = repairPhaseViewModel;
        this.index = i;
        this.count = i2;
        bindData();
    }

    private void bindData() {
        GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) ResourcesCompat.getDrawable(getResources(), R.drawable.repair_phase_status_indicator, null)).findDrawableByLayerId(R.id.shape_repair_phase_status);
        this.binding.icon.setBackground(gradientDrawable);
        setStatusColor(gradientDrawable);
        configureLayout();
    }

    private void configureLayout() {
        int i = this.index;
        if (i == 0) {
            this.binding.topView.setVisibility(4);
        } else if (i == this.count - 1) {
            this.binding.bottomView.setVisibility(4);
        }
        ((LinearLayout) getChildAt(0)).setLayoutParams(new LinearLayout.LayoutParams(-1, (int) ScreenUtil.convertDipToPixel(getContext(), 111)));
    }

    private void setStatusColor(GradientDrawable gradientDrawable) {
        int i = com.cccis.cccone.R.color.repair_plan_item_status_complete_indicator_color;
        if (this.viewModel.isOverdue()) {
            i = com.cccis.cccone.R.color.repair_plan_item_status_overdue_indicator_color;
        } else if (!this.viewModel.isCompleted) {
            i = com.cccis.cccone.R.color.repair_plan_item_status_incomplete_indicator_color;
        }
        gradientDrawable.setColor(getResources().getColor(i));
    }
}
