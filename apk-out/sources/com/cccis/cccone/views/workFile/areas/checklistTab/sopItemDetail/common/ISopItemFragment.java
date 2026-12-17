package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemBaseFragments.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\"\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003H&R\u001a\u0010\f\u001a\u0004\u0018\u00010\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemFragment;", "", "getLayoutRes", "", "onFragmentInjected", "", "onViewFinishedLayout", "endActivity", "sopItemId", "attachmentGuid", "", "resultCode", "baseModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;", "getBaseModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;", "setBaseModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISopItemFragment {
    void endActivity(int sopItemId, String attachmentGuid, int resultCode);

    ISopItemModel getBaseModel();

    int getLayoutRes();

    void onFragmentInjected();

    void onViewFinishedLayout();

    void setBaseModel(ISopItemModel iSopItemModel);
}
