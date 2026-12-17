package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems;

import kotlin.Metadata;

/* JADX INFO: compiled from: ISopItemActionsHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ISopItemActionsHandler;", "", "displayPhotoCapture", "", "itemModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "addPhotosFromLibrary", "displayDetailView", "displayHistoryView", "displayNoteDetailView", "updateWithReverseStatus", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISopItemActionsHandler {
    void addPhotosFromLibrary(ChecklistSopItemModel itemModel);

    void displayDetailView(ChecklistSopItemModel itemModel);

    void displayHistoryView(ChecklistSopItemModel itemModel);

    void displayNoteDetailView(ChecklistSopItemModel itemModel);

    void displayPhotoCapture(ChecklistSopItemModel itemModel);

    void updateWithReverseStatus(ChecklistSopItemModel itemModel);
}
