package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsGroupBottomSheetPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupSelectListener;", "", "onGroupItemClicked", "", "newName", "", "newGroup", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "vm", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;", "onSubgroupItemClicked", "newSubGroup", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "onGroupItemUpdated", "onSubgroupItemUpdated", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GraphicsGroupSelectListener {
    void onGroupItemClicked(String newName, JumpstartGroupingModel newGroup, IGraphicsGroupSelectViewModel vm);

    void onGroupItemUpdated(String newName, JumpstartGroupingModel newGroup, IGraphicsGroupSelectViewModel vm);

    void onSubgroupItemClicked(String newName, JumpstartSubgroupModel newSubGroup, IGraphicsGroupSelectViewModel vm);

    void onSubgroupItemUpdated(String newName, JumpstartSubgroupModel newSubGroup, IGraphicsGroupSelectViewModel vm);
}
