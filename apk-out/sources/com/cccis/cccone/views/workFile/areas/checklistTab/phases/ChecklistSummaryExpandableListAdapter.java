package com.cccis.cccone.views.workFile.areas.checklistTab.phases;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistSopPhaseItemsViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistTaskItemsViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.EmptyChecklistSopItemViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.EmptyTaskItemViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.SopItemCellFactory;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.SopItemUnauthorizedCell;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell;
import com.cccis.cccone.views.workFile.areas.tasks.TaskCell;
import com.cccis.cccone.views.workFile.areas.tasks.viewModels.WorkfileTaskItemViewModel;
import com.cccis.framework.core.common.ui.ViewModel;
import com.cccis.framework.ui.ExpandableListDataSource;
import com.cccis.framework.ui.GroupNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistSummaryExpandableListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u001a\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0001B5\u0012$\u0010\u0004\u001a \u0012\u001c\u0012\u001a\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J,\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J4\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryExpandableListAdapter;", "Lcom/cccis/framework/ui/ExpandableListDataSource;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "phasesData", "", "Lcom/cccis/framework/ui/GroupNode;", "checklistSummaryView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSummaryView;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSummaryView;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "emptyItemView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/EmptyItemView;", "getGroupId", "", "groupPosition", "", "getChildId", "childPosition", "getGroupView", "Landroid/view/View;", "isExpanded", "", "convertView", "parent", "Landroid/view/ViewGroup;", "getChildView", "isLastChild", "isChildSelectable", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistSummaryExpandableListAdapter extends ExpandableListDataSource<ChecklistItemsViewModelBase<?, ?>, ViewModel<?>> {
    public static final int $stable = 8;
    private final WorkfileChecklistSummaryView checklistSummaryView;
    private final Context context;
    private final EmptyItemView emptyItemView;

    @Override // com.cccis.framework.ui.ExpandableListDataSource, android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChecklistSummaryExpandableListAdapter(List<GroupNode<ChecklistItemsViewModelBase<?, ?>, ViewModel<?>>> phasesData, WorkfileChecklistSummaryView checklistSummaryView) {
        super(phasesData);
        Intrinsics.checkNotNullParameter(phasesData, "phasesData");
        Intrinsics.checkNotNullParameter(checklistSummaryView, "checklistSummaryView");
        this.checklistSummaryView = checklistSummaryView;
        Context context = checklistSummaryView.getContext();
        this.context = context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.emptyItemView = new EmptyItemView(context, null, 0, 6, null);
    }

    @Override // com.cccis.framework.ui.ExpandableListDataSource, android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        ChecklistItemsViewModelBase<?, ?> group = getGroup(groupPosition);
        if (group instanceof ChecklistSopPhaseItemsViewModel) {
            return ((ChecklistSopPhaseItemsViewModel) group).getSopPhase().sopPhaseID;
        }
        return group instanceof ChecklistTaskItemsViewModel ? 0L : -1L;
    }

    @Override // com.cccis.framework.ui.ExpandableListDataSource, android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        WorkfileTaskItemViewModel filteredItemAt;
        Long id;
        ChecklistItemsViewModelBase<?, ?> group = getGroup(groupPosition);
        if (group == null) {
            return -1L;
        }
        if (group instanceof ChecklistSopPhaseItemsViewModel) {
            ChecklistSopItemModel filteredItemAt2 = ((ChecklistSopPhaseItemsViewModel) group).getFilteredItemAt(childPosition);
            if (filteredItemAt2 != null) {
                return filteredItemAt2.getSopItem().sopItemID;
            }
            return -1L;
        }
        if (!(group instanceof ChecklistTaskItemsViewModel) || (filteredItemAt = ((ChecklistTaskItemsViewModel) group).getFilteredItemAt(childPosition)) == null || (id = filteredItemAt.requireWorkerTask().getId()) == null) {
            return -1L;
        }
        return id.longValue();
    }

    @Override // com.cccis.framework.ui.ExpandableListDataSource, android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        WorkfileChecklistSopPhaseCell workfileChecklistSopPhaseCell;
        ChecklistItemsViewModelBase<?, ?> group = getGroup(groupPosition);
        if (group == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            WorkfileChecklistSopPhaseCell workfileChecklistSopPhaseCell2 = new WorkfileChecklistSopPhaseCell(context, null, 0, 6, null);
            workfileChecklistSopPhaseCell2.resetView(null);
            return workfileChecklistSopPhaseCell2;
        }
        if (convertView == null) {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            workfileChecklistSopPhaseCell = new WorkfileChecklistSopPhaseCell(context2, null, 0, 6, null);
        } else {
            workfileChecklistSopPhaseCell = (WorkfileChecklistSopPhaseCell) convertView;
        }
        workfileChecklistSopPhaseCell.setDatasource(group);
        workfileChecklistSopPhaseCell.setExpanded(isExpanded);
        return workfileChecklistSopPhaseCell;
    }

    @Override // com.cccis.framework.ui.ExpandableListDataSource, android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        SopItemUnauthorizedCell sopItemUnauthorizedCell;
        ViewModel<?> child = getChild(groupPosition, childPosition);
        if ((child instanceof EmptyChecklistSopItemViewModel) || (child instanceof EmptyTaskItemViewModel)) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return new EmptyItemView(context, null, 0, 6, null);
        }
        if (child instanceof ChecklistSopItemModel) {
            ChecklistSopItemModel checklistSopItemModel = (ChecklistSopItemModel) child;
            if (checklistSopItemModel.isEditable()) {
                SopItemCellFactory sopItemCellFactory = SopItemCellFactory.INSTANCE;
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                SopItemCell sopItemCellCreateCellWithActions = sopItemCellFactory.createCellWithActions(context2, checklistSopItemModel);
                sopItemCellCreateCellWithActions.setClickable(true);
                sopItemCellCreateCellWithActions.setBottomShadowEnabled(isLastChild);
                sopItemCellCreateCellWithActions.setDataSource(checklistSopItemModel);
                sopItemCellCreateCellWithActions.setDividerVisibility(isLastChild ? 8 : 0);
                sopItemCellCreateCellWithActions.setDelegate(this.checklistSummaryView);
                sopItemUnauthorizedCell = sopItemCellCreateCellWithActions;
            } else {
                Context context3 = this.context;
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                SopItemUnauthorizedCell sopItemUnauthorizedCell2 = new SopItemUnauthorizedCell(context3, null, 0, 6, null);
                sopItemUnauthorizedCell2.setBottomShadowEnabled(isLastChild);
                sopItemUnauthorizedCell2.setDataSource(checklistSopItemModel);
                sopItemUnauthorizedCell2.setDividerVisibility(isLastChild ? 8 : 0);
                sopItemUnauthorizedCell = sopItemUnauthorizedCell2;
            }
            return sopItemUnauthorizedCell;
        }
        if (child instanceof WorkfileTaskItemViewModel) {
            Context context4 = this.context;
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            TaskCell taskCell = new TaskCell(context4);
            taskCell.setBottomShadowEnabled(isLastChild);
            taskCell.setDataSource((WorkfileTaskItemViewModel) child);
            taskCell.setDividerVisibility(isLastChild ? 8 : 0);
            return taskCell;
        }
        return this.emptyItemView;
    }
}
