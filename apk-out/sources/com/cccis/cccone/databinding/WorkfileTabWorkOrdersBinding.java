package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileTabWorkOrdersBinding implements ViewBinding {
    public final LinearLayout emptyWorkOrdersView;
    public final EpoxyRecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final TextView workOrdersErrorText;

    private WorkfileTabWorkOrdersBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, EpoxyRecyclerView epoxyRecyclerView, TextView textView) {
        this.rootView = constraintLayout;
        this.emptyWorkOrdersView = linearLayout;
        this.recyclerView = epoxyRecyclerView;
        this.workOrdersErrorText = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileTabWorkOrdersBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileTabWorkOrdersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_tab_work_orders, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileTabWorkOrdersBinding bind(View view) {
        int i = R.id.emptyWorkOrdersView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.recyclerView;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(view, i);
            if (epoxyRecyclerView != null) {
                i = R.id.workOrdersErrorText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new WorkfileTabWorkOrdersBinding((ConstraintLayout) view, linearLayout, epoxyRecyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
