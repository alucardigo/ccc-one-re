package com.cccis.cccone.views.workFile.areas.repairPlan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.cccis.cccone.databinding.WorkFileRepalrPlanItemInlineEditorLayoutBinding;

/* JADX INFO: loaded from: classes7.dex */
public class RepairPlanItemInlineEditorView extends LinearLayout {
    private WorkFileRepalrPlanItemInlineEditorLayoutBinding binding;
    private RepairPlanItemDelegate repairPlanItemDelegate;
    private RepairPlanItemListener repairPlanItemListener;
    private RepairPhaseViewModel viewModel;

    public RepairPlanItemInlineEditorView(Context context) {
        super(context);
        init(null, 0);
    }

    public RepairPlanItemInlineEditorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public RepairPlanItemInlineEditorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    public void setDataSource(RepairPhaseViewModel repairPhaseViewModel) {
        this.viewModel = repairPhaseViewModel;
        this.binding.button1.setEnabled(this.viewModel.isCompleteAsScheduledAllowed());
        this.binding.button2.setEnabled(this.viewModel.isCompleteAllowed());
    }

    public void setRepairPlanItemDelegate(RepairPlanItemDelegate repairPlanItemDelegate) {
        this.repairPlanItemDelegate = repairPlanItemDelegate;
    }

    public void setRepairPlanItemListener(RepairPlanItemListener repairPlanItemListener) {
        this.repairPlanItemListener = repairPlanItemListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEditClicked() {
        RepairPlanItemDelegate repairPlanItemDelegate = this.repairPlanItemDelegate;
        if (repairPlanItemDelegate != null) {
            repairPlanItemDelegate.onEditRepairPhase(this.viewModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCompleteNowClicked() {
        RepairPlanItemListener repairPlanItemListener = this.repairPlanItemListener;
        if (repairPlanItemListener != null) {
            repairPlanItemListener.onCompleteRepairPhase(this.viewModel, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCompleteAsScheduledClicked() {
        RepairPlanItemListener repairPlanItemListener = this.repairPlanItemListener;
        if (repairPlanItemListener != null) {
            repairPlanItemListener.onCompleteRepairPhase(this.viewModel, false);
        }
    }

    private void init(AttributeSet attributeSet, int i) {
        WorkFileRepalrPlanItemInlineEditorLayoutBinding workFileRepalrPlanItemInlineEditorLayoutBindingInflate = WorkFileRepalrPlanItemInlineEditorLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.binding = workFileRepalrPlanItemInlineEditorLayoutBindingInflate;
        workFileRepalrPlanItemInlineEditorLayoutBindingInflate.button1.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RepairPlanItemInlineEditorView.this.onCompleteAsScheduledClicked();
            }
        });
        this.binding.button2.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RepairPlanItemInlineEditorView.this.onCompleteNowClicked();
            }
        });
        this.binding.button3.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RepairPlanItemInlineEditorView.this.onEditClicked();
            }
        });
    }
}
