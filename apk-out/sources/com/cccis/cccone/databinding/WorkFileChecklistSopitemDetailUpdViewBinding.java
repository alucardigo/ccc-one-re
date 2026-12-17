package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelListView;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointSelectorView;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopitemDetailUpdViewBinding implements ViewBinding {
    public final DamagePanelListView damagePanelListView;
    public final DamagePointSelectorView damagePointSelectorView;
    public final View dividerColumn;
    private final ConstraintLayout rootView;

    private WorkFileChecklistSopitemDetailUpdViewBinding(ConstraintLayout constraintLayout, DamagePanelListView damagePanelListView, DamagePointSelectorView damagePointSelectorView, View view) {
        this.rootView = constraintLayout;
        this.damagePanelListView = damagePanelListView;
        this.damagePointSelectorView = damagePointSelectorView;
        this.dividerColumn = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemDetailUpdViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemDetailUpdViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_detail_upd_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemDetailUpdViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.damagePanelListView;
        DamagePanelListView damagePanelListView = (DamagePanelListView) ViewBindings.findChildViewById(view, i);
        if (damagePanelListView != null) {
            i = R.id.damagePointSelectorView;
            DamagePointSelectorView damagePointSelectorView = (DamagePointSelectorView) ViewBindings.findChildViewById(view, i);
            if (damagePointSelectorView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerColumn))) != null) {
                return new WorkFileChecklistSopitemDetailUpdViewBinding((ConstraintLayout) view, damagePanelListView, damagePointSelectorView, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
