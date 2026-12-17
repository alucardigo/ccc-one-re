package com.cccis.cccone.views.workFile.areas.checklistTab.phases;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.WorkFileChecklistSummaryViewBinding;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.SopItemUnauthorizedCell;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.CellActionInfo;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell;
import com.cccis.cccone.views.workFile.areas.tasks.TaskCell;
import com.cccis.cccone.views.workFile.areas.tasks.viewModels.WorkfileTaskItemViewModel;
import com.cccis.framework.core.common.ui.ViewModel;
import com.cccis.framework.ui.ExpandableListDataSourceKt;
import com.cccis.framework.ui.GroupNode;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileChecklistSummaryView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u001d\u001a\u00020\u001e2$\u0010\u001f\u001a \u0012\u001c\u0012\u001a\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030#0!0 J.\u0010)\u001a\u00020\u001e2$\u0010\u001f\u001a \u0012\u001c\u0012\u001a\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030#0!0 H\u0002J\u0006\u0010*\u001a\u00020\u001eJ\u0006\u0010+\u001a\u00020%J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.H\u0016J\u0018\u0010/\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u00100\u001a\u000201H\u0016J\u0018\u00102\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u000205H\u0016J\u0010\u00109\u001a\u00020\u001e2\u0006\u0010-\u001a\u000208H\u0016J\b\u0010:\u001a\u00020\u001eH\u0016J\b\u0010;\u001a\u00020\u001eH\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u00106\u001a\n\u0012\u0004\u0012\u000208\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSummaryView;", "Landroid/widget/FrameLayout;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;", "Lcom/cccis/cccone/views/workFile/areas/tasks/TaskCell$Delegate;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/SopItemUnauthorizedCell$Delegate;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSummaryViewBinding;", "sopItemCellDelegate", "getSopItemCellDelegate", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;", "setSopItemCellDelegate", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;)V", "taskCellDelegate", "getTaskCellDelegate", "()Lcom/cccis/cccone/views/workFile/areas/tasks/TaskCell$Delegate;", "setTaskCellDelegate", "(Lcom/cccis/cccone/views/workFile/areas/tasks/TaskCell$Delegate;)V", "listView", "Landroid/widget/ExpandableListView;", "getListView", "()Landroid/widget/ExpandableListView;", "setDataSource", "", "phasesData", "", "Lcom/cccis/framework/ui/GroupNode;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "value", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryExpandableListAdapter;", "listAdapter", "getListAdapter", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryExpandableListAdapter;", "bindData", "clearAdapter", "requireListAdapter", "onCellTapped", "cell", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "onCellActionTapped", "cellActionInfo", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;", "onCellSwipedCompletely", "onTaskCellTapped", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/WorkfileTaskItemViewModel;", "selectedCell", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/SopItemUnauthorizedCell;", "onUnauthedCellTapped", "deselectSelectedCells", "resetCells", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileChecklistSummaryView extends FrameLayout implements SopItemCell.Delegate, TaskCell.Delegate, SopItemUnauthorizedCell.Delegate {
    public static final int $stable = 8;
    private final WorkFileChecklistSummaryViewBinding binding;
    private ChecklistSummaryExpandableListAdapter listAdapter;
    private final ExpandableListView listView;
    private WeakReference<SopItemUnauthorizedCell> selectedCell;
    private SopItemCell.Delegate sopItemCellDelegate;
    private TaskCell.Delegate taskCellDelegate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistSummaryView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistSummaryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistSummaryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        WorkFileChecklistSummaryViewBinding workFileChecklistSummaryViewBindingInflate = WorkFileChecklistSummaryViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSummaryViewBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSummaryViewBindingInflate;
        ExpandableListView checklistPhasesList = workFileChecklistSummaryViewBindingInflate.checklistPhasesList;
        Intrinsics.checkNotNullExpressionValue(checklistPhasesList, "checklistPhasesList");
        this.listView = checklistPhasesList;
    }

    public /* synthetic */ WorkfileChecklistSummaryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final SopItemCell.Delegate getSopItemCellDelegate() {
        return this.sopItemCellDelegate;
    }

    public final void setSopItemCellDelegate(SopItemCell.Delegate delegate) {
        this.sopItemCellDelegate = delegate;
    }

    public final TaskCell.Delegate getTaskCellDelegate() {
        return this.taskCellDelegate;
    }

    public final void setTaskCellDelegate(TaskCell.Delegate delegate) {
        this.taskCellDelegate = delegate;
    }

    public final ExpandableListView getListView() {
        return this.listView;
    }

    public final void setDataSource(List<GroupNode<ChecklistItemsViewModelBase<?, ?>, ViewModel<?>>> phasesData) {
        Intrinsics.checkNotNullParameter(phasesData, "phasesData");
        bindData(phasesData);
    }

    public final ChecklistSummaryExpandableListAdapter getListAdapter() {
        return this.listAdapter;
    }

    private final void bindData(List<GroupNode<ChecklistItemsViewModelBase<?, ?>, ViewModel<?>>> phasesData) {
        ChecklistSummaryExpandableListAdapter checklistSummaryExpandableListAdapter = new ChecklistSummaryExpandableListAdapter(phasesData, this);
        this.listAdapter = checklistSummaryExpandableListAdapter;
        this.listView.setAdapter(checklistSummaryExpandableListAdapter);
    }

    public final void clearAdapter() {
        this.listAdapter = null;
        this.listView.setAdapter((ExpandableListAdapter) null);
    }

    public final ChecklistSummaryExpandableListAdapter requireListAdapter() {
        ChecklistSummaryExpandableListAdapter checklistSummaryExpandableListAdapter = this.listAdapter;
        if (checklistSummaryExpandableListAdapter != null) {
            return checklistSummaryExpandableListAdapter;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void onCellTapped(SopItemCell cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        resetCells();
        SopItemCell.Delegate delegate = this.sopItemCellDelegate;
        if (delegate != null) {
            delegate.onCellTapped(cell);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void onCellActionTapped(SopItemCell cell, CellActionInfo cellActionInfo) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(cellActionInfo, "cellActionInfo");
        resetCells();
        SopItemCell.Delegate delegate = this.sopItemCellDelegate;
        if (delegate != null) {
            delegate.onCellActionTapped(cell, cellActionInfo);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void onCellSwipedCompletely(SopItemCell cell, CellActionInfo cellActionInfo) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(cellActionInfo, "cellActionInfo");
        SopItemCell.Delegate delegate = this.sopItemCellDelegate;
        if (delegate != null) {
            delegate.onCellSwipedCompletely(cell, cellActionInfo);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasks.TaskCell.Delegate
    public void onTaskCellTapped(WorkfileTaskItemViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        resetCells();
        TaskCell.Delegate delegate = this.taskCellDelegate;
        if (delegate != null) {
            delegate.onTaskCellTapped(viewModel);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.SopItemUnauthorizedCell.Delegate
    public void onUnauthedCellTapped(SopItemUnauthorizedCell cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        resetCells();
        this.selectedCell = new WeakReference<>(cell);
        cell.setSelected(true);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell.Delegate
    public void deselectSelectedCells() {
        SopItemUnauthorizedCell sopItemUnauthorizedCell;
        WeakReference<SopItemUnauthorizedCell> weakReference = this.selectedCell;
        if (weakReference == null || (sopItemUnauthorizedCell = weakReference.get()) == null) {
            return;
        }
        sopItemUnauthorizedCell.setSelected(false);
    }

    private final void resetCells() {
        deselectSelectedCells();
        ExpandableListDataSourceKt.applyToAllCells(this.listView, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.WorkfileChecklistSummaryView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileChecklistSummaryView.resetCells$lambda$0((View) obj);
            }
        });
    }

    static final Unit resetCells$lambda$0(View cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (cell instanceof SopItemCell) {
            ((SopItemCell) cell).closeSwipeActions();
        }
        return Unit.INSTANCE;
    }
}
