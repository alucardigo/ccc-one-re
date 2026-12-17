package com.cccis.cccone.p002domainobjects;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SopItemExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\f\u0010\b\u001a\u00020\t*\u00020\u0006H\u0007J\f\u0010\n\u001a\u00020\t*\u00020\u0006H\u0007J\u0014\u0010\u000b\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0007J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainobjects/SopItemExtensions;", "", "<init>", "()V", "updateItem", "", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "sopItemUpdated", "isStatusComplete", "", "isTypeNoteRequired", "getStatusTitle", "", "alternateLanguage", "typeTextFor", "type", "Lcom/cccis/cccone/domainobjects/SopItemType;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemExtensions {
    public static final SopItemExtensions INSTANCE = new SopItemExtensions();

    private SopItemExtensions() {
    }

    @JvmStatic
    public static final void updateItem(WorkFileSopItem workFileSopItem, WorkFileSopItem sopItemUpdated) {
        Intrinsics.checkNotNullParameter(workFileSopItem, "<this>");
        Intrinsics.checkNotNullParameter(sopItemUpdated, "sopItemUpdated");
        workFileSopItem.sopItemStatus = sopItemUpdated.sopItemStatus;
        workFileSopItem.modifiedDateTime = sopItemUpdated.modifiedDateTime;
        workFileSopItem.sequence = sopItemUpdated.sequence;
        workFileSopItem.historyItems.clear();
        List<WorkFileSopItemHistory> list = workFileSopItem.historyItems;
        List<WorkFileSopItemHistory> historyItems = sopItemUpdated.historyItems;
        Intrinsics.checkNotNullExpressionValue(historyItems, "historyItems");
        list.addAll(historyItems);
    }

    @JvmStatic
    public static final boolean isStatusComplete(WorkFileSopItem workFileSopItem) {
        Intrinsics.checkNotNullParameter(workFileSopItem, "<this>");
        return workFileSopItem.sopItemStatus == WorkFileSopItemStatusType.Positive || workFileSopItem.sopItemStatus == WorkFileSopItemStatusType.Negative;
    }

    @JvmStatic
    public static final boolean isTypeNoteRequired(WorkFileSopItem workFileSopItem) {
        Intrinsics.checkNotNullParameter(workFileSopItem, "<this>");
        return workFileSopItem.sopItemType == SopItemType.NoteRequired;
    }

    @JvmStatic
    public static final String getStatusTitle(WorkFileSopItem workFileSopItem, boolean z) {
        String sopItemName;
        String str;
        Intrinsics.checkNotNullParameter(workFileSopItem, "<this>");
        SopItemExtensions sopItemExtensions = INSTANCE;
        SopItemType sopItemType = workFileSopItem.sopItemType;
        Intrinsics.checkNotNullExpressionValue(sopItemType, "sopItemType");
        WorkFileSopItemStatusType sopItemStatus = workFileSopItem.sopItemStatus;
        Intrinsics.checkNotNullExpressionValue(sopItemStatus, "sopItemStatus");
        String strTypeTextFor = sopItemExtensions.typeTextFor(sopItemType, sopItemStatus);
        if (!z || (str = workFileSopItem.sopItemName2) == null || StringsKt.isBlank(str)) {
            sopItemName = workFileSopItem.sopItemName;
            Intrinsics.checkNotNullExpressionValue(sopItemName, "sopItemName");
        } else {
            sopItemName = workFileSopItem.sopItemName2;
            Intrinsics.checkNotNull(sopItemName);
        }
        if (strTypeTextFor == null) {
            return sopItemName;
        }
        return strTypeTextFor + " - " + sopItemName;
    }

    private final String typeTextFor(SopItemType type, WorkFileSopItemStatusType status) {
        if (type == SopItemType.PassFail && status == WorkFileSopItemStatusType.Positive) {
            return ChecklistActions.Pass;
        }
        if (type == SopItemType.PassFail && status == WorkFileSopItemStatusType.Negative) {
            return ChecklistActions.Fail;
        }
        if (type == SopItemType.YesNo && status == WorkFileSopItemStatusType.Positive) {
            return ChecklistActions.Yes;
        }
        if (type == SopItemType.YesNo && status == WorkFileSopItemStatusType.Negative) {
            return ChecklistActions.No;
        }
        if (status == WorkFileSopItemStatusType.Positive) {
            return ChecklistTypeStatus.Completed;
        }
        return null;
    }
}
