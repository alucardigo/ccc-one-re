package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanListView;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileRepairPhasesViewBinding implements ViewBinding {
    public final LinearLayout emptyRepairPlanView;
    public final LinearLayout headerView;
    public final RepairPlanListView repairPlanListView;
    public final ConstraintLayout repairPlanRoot;
    private final LinearLayout rootView;
    public final TextView vehicleOutDateTextView;

    private WorkFileRepairPhasesViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RepairPlanListView repairPlanListView, ConstraintLayout constraintLayout, TextView textView) {
        this.rootView = linearLayout;
        this.emptyRepairPlanView = linearLayout2;
        this.headerView = linearLayout3;
        this.repairPlanListView = repairPlanListView;
        this.repairPlanRoot = constraintLayout;
        this.vehicleOutDateTextView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileRepairPhasesViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileRepairPhasesViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_repair_phases_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileRepairPhasesViewBinding bind(View view) {
        int i = R.id.emptyRepairPlanView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.header_view;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.repair_plan_list_view;
                RepairPlanListView repairPlanListView = (RepairPlanListView) ViewBindings.findChildViewById(view, i);
                if (repairPlanListView != null) {
                    i = R.id.repairPlanRoot;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.vehicle_out_date_text_view;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new WorkFileRepairPhasesViewBinding((LinearLayout) view, linearLayout, linearLayout2, repairPlanListView, constraintLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
