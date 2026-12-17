package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemHistory;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemHistoryFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemModel;", "", "historyItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemHistory;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItemHistory;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "notes", "", "getNotes", "()Ljava/lang/String;", "createdByFullName", "getCreatedByFullName", "attachmentGuid", "getAttachmentGuid", "createdDateText", "getCreatedDateText", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "repairOrderSopItemHistoryID", "", "getRepairOrderSopItemHistoryID", "()J", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemHistoryItemModel {
    public static final int $stable = 0;
    private final String attachmentGuid;
    private final String createdByFullName;
    private final String createdDateText;
    private final String notes;
    private final long repairOrderSopItemHistoryID;
    private final WorkFileSopItemStatusType status;

    public SopItemHistoryItemModel(WorkFileSopItemHistory historyItem, ITimeFormatProvider timeFormatProvider) {
        Intrinsics.checkNotNullParameter(historyItem, "historyItem");
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        this.notes = historyItem.notes;
        String str = historyItem.createdByDisplayName;
        this.createdByFullName = (str == null || str.length() == 0) ? Strings.UNKNOWN_STRING : historyItem.createdByDisplayName;
        this.attachmentGuid = historyItem.attachmentGuid;
        String strConvertToFriendlyDateTimeString = DateTimeUtil.convertToFriendlyDateTimeString(historyItem.createdDateTime, "MM/dd/yyyy ", timeFormatProvider.getFormatString());
        Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString, "convertToFriendlyDateTimeString(...)");
        this.createdDateText = strConvertToFriendlyDateTimeString;
        WorkFileSopItemStatusType sopItemStatus = historyItem.sopItemStatus;
        Intrinsics.checkNotNullExpressionValue(sopItemStatus, "sopItemStatus");
        this.status = sopItemStatus;
        this.repairOrderSopItemHistoryID = historyItem.repairOrderSopItemHistoryID;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getCreatedByFullName() {
        return this.createdByFullName;
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final String getCreatedDateText() {
        return this.createdDateText;
    }

    public final WorkFileSopItemStatusType getStatus() {
        return this.status;
    }

    public final long getRepairOrderSopItemHistoryID() {
        return this.repairOrderSopItemHistoryID;
    }
}
