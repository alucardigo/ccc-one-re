package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileTabNotesBinding implements ViewBinding {
    public final LinearLayout emptyNotesView;
    public final RelativeLayout fabContainer;
    public final TextView fabText;
    public final ConstraintLayout notesTabRoot;
    public final EpoxyRecyclerView recyclerView;
    private final ConstraintLayout rootView;

    private WorkfileTabNotesBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, ConstraintLayout constraintLayout2, EpoxyRecyclerView epoxyRecyclerView) {
        this.rootView = constraintLayout;
        this.emptyNotesView = linearLayout;
        this.fabContainer = relativeLayout;
        this.fabText = textView;
        this.notesTabRoot = constraintLayout2;
        this.recyclerView = epoxyRecyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileTabNotesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileTabNotesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_tab_notes, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileTabNotesBinding bind(View view) {
        int i = R.id.emptyNotesView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.fabContainer;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.fabText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.recyclerView;
                    EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(view, i);
                    if (epoxyRecyclerView != null) {
                        return new WorkfileTabNotesBinding(constraintLayout, linearLayout, relativeLayout, textView, constraintLayout, epoxyRecyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
