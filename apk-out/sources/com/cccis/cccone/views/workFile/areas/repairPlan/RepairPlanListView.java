package com.cccis.cccone.views.workFile.areas.repairPlan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.cccis.cccone.databinding.WorkFileRepairPlanListViewBinding;
import com.cccis.cccone.views.workFile.areas.repairPlan.swipe.ISwipeableRow;
import com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCell;
import com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase;
import com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanTaskCell;
import com.cccis.framework.ui.ListViewHelper;
import com.cccis.framework.ui.android.ListDataSource;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RepairPlanListView extends LinearLayout {
    private WorkFileRepairPlanListViewBinding binding;
    private List<RepairPhaseViewModel> datasource;
    private RepairPlanItemDelegate repairPlanItemDelegate;
    private RepairPlanItemListener repairPlanItemListener;

    public RepairPlanListView(Context context) {
        super(context);
        init(null, 0);
    }

    public RepairPlanListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public RepairPlanListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    public ListView getListView() {
        return this.binding.list;
    }

    public void setDataSource(List<RepairPhaseViewModel> list) {
        this.datasource = list;
        bindData();
    }

    public void setRepairPlanItemListener(RepairPlanItemListener repairPlanItemListener) {
        this.repairPlanItemListener = repairPlanItemListener;
    }

    public void setRepairPlanItemDelegate(RepairPlanItemDelegate repairPlanItemDelegate) {
        this.repairPlanItemDelegate = repairPlanItemDelegate;
    }

    public void toggleRepairPlanItemEditor(RepairPhaseViewModel repairPhaseViewModel) {
        ((ISwipeableRow) ListViewHelper.getViewByPosition(this.datasource.indexOf(repairPhaseViewModel), this.binding.list)).toggleBottomViewAnimated();
    }

    private void bindData() {
        this.binding.list.setAdapter((ListAdapter) new ListDataSource<RepairPhaseViewModel>(this.datasource) { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanListView.1
            @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                SwipeableRepairPlanCellBase swipeableRepairPlanCell;
                RepairPhaseViewModel item = getItem(i);
                if (item.isMilestone) {
                    swipeableRepairPlanCell = !(view instanceof WorkFileRepairPlanTaskCell) ? new SwipeableRepairPlanTaskCell(RepairPlanListView.this.getContext()) : (SwipeableRepairPlanTaskCell) view;
                } else {
                    swipeableRepairPlanCell = !(view instanceof WorkFileRepairPlanCell) ? new SwipeableRepairPlanCell(RepairPlanListView.this.getContext()) : (SwipeableRepairPlanCell) view;
                }
                if (i == RepairPlanListView.this.datasource.size() - 1) {
                    swipeableRepairPlanCell.getDividerView().setVisibility(8);
                }
                swipeableRepairPlanCell.getIndicatorView().setDataSource(item, i, RepairPlanListView.this.datasource.size());
                swipeableRepairPlanCell.getRepairPlanCell().setDatasource(item);
                swipeableRepairPlanCell.setBackgroundViewSupported(!item.isCompleted);
                RepairPlanItemInlineEditorView inlineEditorView = swipeableRepairPlanCell.getInlineEditorView();
                inlineEditorView.setRepairPlanItemListener(RepairPlanListView.this.repairPlanItemListener);
                inlineEditorView.setRepairPlanItemDelegate(RepairPlanListView.this.repairPlanItemDelegate);
                inlineEditorView.setDataSource(item);
                return swipeableRepairPlanCell;
            }
        });
    }

    private void init(AttributeSet attributeSet, int i) {
        this.binding = WorkFileRepairPlanListViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }
}
