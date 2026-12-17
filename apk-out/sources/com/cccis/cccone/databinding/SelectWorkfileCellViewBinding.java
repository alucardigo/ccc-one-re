package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class SelectWorkfileCellViewBinding implements ViewBinding {
    public final TextView additionalInfoLabel;
    public final View anchor;
    public final TextView claimNumberLabel;
    public final View claimNumberLabelAnchor;
    public final TextView dateLabel;
    public final TextView insuranceCompanyLabel;
    public final TextView ownerNameLabel;
    public final View ownerNameLabelAnchor;
    private final ConstraintLayout rootView;

    private SelectWorkfileCellViewBinding(ConstraintLayout constraintLayout, TextView textView, View view, TextView textView2, View view2, TextView textView3, TextView textView4, TextView textView5, View view3) {
        this.rootView = constraintLayout;
        this.additionalInfoLabel = textView;
        this.anchor = view;
        this.claimNumberLabel = textView2;
        this.claimNumberLabelAnchor = view2;
        this.dateLabel = textView3;
        this.insuranceCompanyLabel = textView4;
        this.ownerNameLabel = textView5;
        this.ownerNameLabelAnchor = view3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SelectWorkfileCellViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectWorkfileCellViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_workfile_cell_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SelectWorkfileCellViewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.additionalInfoLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.anchor))) != null) {
            i = R.id.claimNumberLabel;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.claimNumberLabelAnchor))) != null) {
                i = R.id.dateLabel;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.insuranceCompanyLabel;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView4 != null) {
                        i = R.id.ownerNameLabel;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView5 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.ownerNameLabelAnchor))) != null) {
                            return new SelectWorkfileCellViewBinding((ConstraintLayout) view, textView, viewFindChildViewById, textView2, viewFindChildViewById2, textView3, textView4, textView5, viewFindChildViewById3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
