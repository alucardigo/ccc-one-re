package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartSubgroupModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsGroupBottomSheetPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;", "", "initGroupingBottomSheetAdapters", "", "updateGroupingSubgroupFromSwipe", "group", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "sub", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "vm", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;", "updateSubgroupFromClickedGroup", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GraphicsGroupingUpdateListener {
    void initGroupingBottomSheetAdapters();

    void updateGroupingSubgroupFromSwipe(JumpstartGroupingModel group, JumpstartSubgroupModel sub, IGraphicsGroupSelectViewModel vm);

    int updateSubgroupFromClickedGroup(JumpstartGroupingModel group);
}
