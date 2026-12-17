package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkerTaskItemViewBinding implements ViewBinding {
    public final FrameLayout appointItemRoot;
    public final ConstraintLayout constraintLayout;
    public final View divider;
    public final TextView dueDateTime;
    public final TextView repairOrderIdLabel;
    private final FrameLayout rootView;
    public final RelativeLayout shadowFrame;
    public final TextView taskNameLabel;
    public final TextView vehicleLabel;

    private WorkerTaskItemViewBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2, RelativeLayout relativeLayout, TextView textView3, TextView textView4) {
        this.rootView = frameLayout;
        this.appointItemRoot = frameLayout2;
        this.constraintLayout = constraintLayout;
        this.divider = view;
        this.dueDateTime = textView;
        this.repairOrderIdLabel = textView2;
        this.shadowFrame = relativeLayout;
        this.taskNameLabel = textView3;
        this.vehicleLabel = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkerTaskItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkerTaskItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.worker_task_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkerTaskItemViewBinding bind(View view) {
        View viewFindChildViewById;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.constraintLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
            i = R.id.dueDateTime;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.repair_order_id_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.shadowFrame;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                    if (relativeLayout != null) {
                        i = R.id.task_name_label;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.vehicle_label;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                return new WorkerTaskItemViewBinding(frameLayout, frameLayout, constraintLayout, viewFindChildViewById, textView, textView2, relativeLayout, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
