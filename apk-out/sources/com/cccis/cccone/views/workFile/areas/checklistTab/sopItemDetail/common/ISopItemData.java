package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0018\u001a\u00020\u0019H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0012\u0010\u0012\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemData;", "", "workfileID", "", "getWorkfileID", "()J", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "repairOrderSopItemID", "getRepairOrderSopItemID", "note", "", "getNote", "()Ljava/lang/String;", "attachmentGuid", "getAttachmentGuid", "defaultName", "getDefaultName", "sopItemType", "Lcom/cccis/cccone/domainobjects/SopItemType;", "getSopItemType", "()Lcom/cccis/cccone/domainobjects/SopItemType;", "isComplete", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISopItemData {
    String getAttachmentGuid();

    String getDefaultName();

    String getNote();

    long getRepairOrderSopItemID();

    SopItemType getSopItemType();

    WorkFileSopItemStatusType getStatus();

    long getWorkfileID();

    boolean isComplete();
}
