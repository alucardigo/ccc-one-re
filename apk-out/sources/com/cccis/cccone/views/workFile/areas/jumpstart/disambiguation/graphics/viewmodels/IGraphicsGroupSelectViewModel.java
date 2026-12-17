package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: GraphicsGroupSelectionModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H&J\"\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u0014H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;", "", "selectedGroupName", "", "getSelectedGroupName", "()Ljava/lang/String;", "selectedSubgroupName", "getSelectedSubgroupName", "selectedGroupNameFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedGroupNameFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "selectedSubgroupNameFlow", "getSelectedSubgroupNameFlow", "onGroupNameSelected", "", "newName", "newGroup", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "isClicked", "", "onSubgroupNameSelected", "newSubgroup", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IGraphicsGroupSelectViewModel {
    String getSelectedGroupName();

    StateFlow<String> getSelectedGroupNameFlow();

    String getSelectedSubgroupName();

    StateFlow<String> getSelectedSubgroupNameFlow();

    void onGroupNameSelected(String newName, JumpstartGroupingModel newGroup, boolean isClicked);

    void onSubgroupNameSelected(String newName, JumpstartSubgroupModel newSubgroup, boolean isClicked);

    /* JADX INFO: compiled from: GraphicsGroupSelectionModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onGroupNameSelected$default(IGraphicsGroupSelectViewModel iGraphicsGroupSelectViewModel, String str, JumpstartGroupingModel jumpstartGroupingModel, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onGroupNameSelected");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        iGraphicsGroupSelectViewModel.onGroupNameSelected(str, jumpstartGroupingModel, z);
    }

    static /* synthetic */ void onSubgroupNameSelected$default(IGraphicsGroupSelectViewModel iGraphicsGroupSelectViewModel, String str, JumpstartSubgroupModel jumpstartSubgroupModel, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSubgroupNameSelected");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        iGraphicsGroupSelectViewModel.onSubgroupNameSelected(str, jumpstartSubgroupModel, z);
    }
}
