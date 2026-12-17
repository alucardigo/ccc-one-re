package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSummaryViewBinding implements ViewBinding {
    public final ExpandableListView checklistPhasesList;
    private final ExpandableListView rootView;

    private WorkFileChecklistSummaryViewBinding(ExpandableListView expandableListView, ExpandableListView expandableListView2) {
        this.rootView = expandableListView;
        this.checklistPhasesList = expandableListView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ExpandableListView getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSummaryViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSummaryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_summary_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSummaryViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ExpandableListView expandableListView = (ExpandableListView) view;
        return new WorkFileChecklistSummaryViewBinding(expandableListView, expandableListView);
    }
}
