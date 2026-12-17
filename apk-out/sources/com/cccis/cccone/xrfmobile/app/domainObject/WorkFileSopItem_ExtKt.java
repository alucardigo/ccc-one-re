package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemHistoryEntry;
import com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemTriggerType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.SopPhaseType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItemStatusType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemHistory;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: WorkFileSopItem+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"toSharedSOPItem", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "toSharedSOPPhase", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase;", "Lcom/cccis/cccone/domainobjects/WorkFileSopPhase;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkFileSopItem_ExtKt {
    public static final WorkFileSopItem toSharedSOPItem(com.cccis.cccone.p002domainobjects.WorkFileSopItem workFileSopItem) throws CCCException {
        Intrinsics.checkNotNullParameter(workFileSopItem, "<this>");
        SopItemType sopItemTypeFromRawValue = SopItemType.INSTANCE.fromRawValue(workFileSopItem.sopItemType.getValue().intValue());
        if (sopItemTypeFromRawValue == null) {
            throw new CCCException("Failed to map sopItemType to KMP", null, 2, null);
        }
        WorkFileSopItemStatusType.Companion companion = WorkFileSopItemStatusType.INSTANCE;
        Integer value = workFileSopItem.sopItemStatus.getValue();
        String str = "getId(...)";
        Intrinsics.checkNotNullExpressionValue(value, "getId(...)");
        WorkFileSopItemStatusType workFileSopItemStatusTypeFromRawValue = companion.fromRawValue(value.intValue());
        if (workFileSopItemStatusTypeFromRawValue == null) {
            throw new CCCException("Failed to map sopItemStatus to KMP", null, 2, null);
        }
        SopItemTriggerType.Companion companion2 = SopItemTriggerType.INSTANCE;
        Integer value2 = workFileSopItem.sopItemTriggerType.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getId(...)");
        SopItemTriggerType sopItemTriggerTypeFromRawValue = companion2.fromRawValue(value2.intValue());
        if (sopItemTriggerTypeFromRawValue == null) {
            throw new CCCException("Failed to map sopItemTriggerType to KMP", null, 2, null);
        }
        long j = workFileSopItem.workfileID;
        int i = workFileSopItem.sopItemID;
        int i2 = workFileSopItem.sopID;
        int i3 = workFileSopItem.sopPhaseID;
        long j2 = workFileSopItem.repairOrderSopItemID;
        String sopItemName = workFileSopItem.sopItemName;
        Intrinsics.checkNotNullExpressionValue(sopItemName, "sopItemName");
        String str2 = workFileSopItem.sopItemName2;
        String str3 = workFileSopItem.sopItemDescription;
        String str4 = workFileSopItem.sopItemDescription2;
        int i4 = workFileSopItem.sequence;
        String str5 = workFileSopItem.trainingUrl;
        Integer num = workFileSopItem.requiredRoleID;
        boolean z = workFileSopItem.isMandatory;
        Date createdDateTime = workFileSopItem.createdDateTime;
        Intrinsics.checkNotNullExpressionValue(createdDateTime, "createdDateTime");
        LocalDateTime localDateTime = WorkfileSearchServiceWrapperKt.toLocalDateTime(createdDateTime);
        Date date = workFileSopItem.modifiedDateTime;
        LocalDateTime localDateTime2 = date != null ? WorkfileSearchServiceWrapperKt.toLocalDateTime(date) : null;
        Date date2 = workFileSopItem.repairOrderSopItemCreatedDateTime;
        LocalDateTime localDateTime3 = date2 != null ? WorkfileSearchServiceWrapperKt.toLocalDateTime(date2) : null;
        String str6 = workFileSopItem.createdByUserDisplayName;
        Integer numValueOf = Integer.valueOf(workFileSopItem.createdByUserID);
        List<WorkFileSopItemHistory> historyItems = workFileSopItem.historyItems;
        Intrinsics.checkNotNullExpressionValue(historyItems, "historyItems");
        List<WorkFileSopItemHistory> list = historyItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WorkFileSopItemHistory workFileSopItemHistory = (WorkFileSopItemHistory) it.next();
            Iterator it2 = it;
            WorkFileSopItemStatusType.Companion companion3 = WorkFileSopItemStatusType.INSTANCE;
            int i5 = i;
            Integer value3 = workFileSopItemHistory.sopItemStatus.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, str);
            WorkFileSopItemStatusType workFileSopItemStatusTypeFromRawValue2 = companion3.fromRawValue(value3.intValue());
            if (workFileSopItemStatusTypeFromRawValue2 == null) {
                throw new CCCException("Failed to map sopItemStatus to KMP", null, 2, null);
            }
            String str7 = str;
            long j3 = workFileSopItemHistory.repairOrderSopItemID;
            String str8 = workFileSopItemHistory.notes;
            String str9 = workFileSopItemHistory.attachmentGuid;
            Date createdDateTime2 = workFileSopItemHistory.createdDateTime;
            Intrinsics.checkNotNullExpressionValue(createdDateTime2, "createdDateTime");
            arrayList.add(new SopItemHistoryEntry(j3, workFileSopItemStatusTypeFromRawValue2, str8, str9, WorkfileSearchServiceWrapperKt.toLocalDateTime(createdDateTime2), workFileSopItemHistory.createdByUserID, workFileSopItemHistory.createdByDisplayName, workFileSopItemHistory.isPhoto, workFileSopItemHistory.hasSignature));
            it = it2;
            i = i5;
            str = str7;
        }
        return new WorkFileSopItem(j, i, i2, i3, j2, sopItemName, str2, str3, str4, sopItemTypeFromRawValue, workFileSopItemStatusTypeFromRawValue, i4, str5, num, z, localDateTime, localDateTime2, localDateTime3, str6, numValueOf, sopItemTriggerTypeFromRawValue, arrayList);
    }

    public static final WorkFileSopPhase toSharedSOPPhase(com.cccis.cccone.p002domainobjects.WorkFileSopPhase workFileSopPhase) throws CCCException {
        Intrinsics.checkNotNullParameter(workFileSopPhase, "<this>");
        SopPhaseType.Companion companion = SopPhaseType.INSTANCE;
        Integer value = workFileSopPhase.sopPhaseType.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getId(...)");
        SopPhaseType sopPhaseTypeFromRawValue = companion.fromRawValue(value.intValue());
        if (sopPhaseTypeFromRawValue == null) {
            throw new CCCException("Failed to map sopPhaseType to KMP", null, 2, null);
        }
        int i = workFileSopPhase.sopPhaseID;
        int i2 = workFileSopPhase.sopID;
        String sopPhaseName = workFileSopPhase.sopPhaseName;
        Intrinsics.checkNotNullExpressionValue(sopPhaseName, "sopPhaseName");
        int i3 = workFileSopPhase.sequence;
        List<com.cccis.cccone.p002domainobjects.WorkFileSopItem> items = workFileSopPhase.items;
        Intrinsics.checkNotNullExpressionValue(items, "items");
        List<com.cccis.cccone.p002domainobjects.WorkFileSopItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (com.cccis.cccone.p002domainobjects.WorkFileSopItem workFileSopItem : list) {
            Intrinsics.checkNotNull(workFileSopItem);
            arrayList.add(toSharedSOPItem(workFileSopItem));
        }
        return new WorkFileSopPhase(i, i2, sopPhaseName, i3, sopPhaseTypeFromRawValue, arrayList);
    }
}
