package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemBaseModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u0018\u001a\u00020\u0019H&R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u0004\u0018\u00010\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0018\u0010\f\u001a\u00020\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006R\u0012\u0010\u0016\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemDetailModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemData;", "note", "", "getNote", "()Ljava/lang/String;", "setNote", "(Ljava/lang/String;)V", "attachmentGuid", "getAttachmentGuid", "setAttachmentGuid", "sopItemIsComplete", "", "getSopItemIsComplete", "()Z", "setSopItemIsComplete", "(Z)V", "validatePhotoInput", "validateNoteInput", "trainingUrl", "getTrainingUrl", "shouldLaunchTrainingWebSite", "getShouldLaunchTrainingWebSite", "launchTrainingUrl", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISopItemDetailModel extends ISopItemModel, ISopItemData {
    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    String getAttachmentGuid();

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    String getNote();

    boolean getShouldLaunchTrainingWebSite();

    boolean getSopItemIsComplete();

    String getTrainingUrl();

    void launchTrainingUrl();

    void setAttachmentGuid(String str);

    void setNote(String str);

    void setSopItemIsComplete(boolean z);

    String validateNoteInput();

    String validatePhotoInput();
}
