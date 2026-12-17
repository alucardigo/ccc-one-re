package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateHandler;", "", "onSopItemUpdated", "", "result", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "onSopItemUpdateError", "throwable", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SopItemUpdateHandler {
    void onSopItemUpdateError(Throwable throwable);

    void onSopItemUpdated(SopItemUpdateResult result);
}
