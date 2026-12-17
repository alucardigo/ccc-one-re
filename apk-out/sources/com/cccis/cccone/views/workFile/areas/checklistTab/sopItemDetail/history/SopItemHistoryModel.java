package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemHistory;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemHistoryFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryFragment;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "historyItems", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemModel;", "getHistoryItems", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemHistoryModel extends SopItemBaseModel<SopItemHistoryFragment> {
    public static final int $stable = 8;
    private final List<SopItemHistoryItemModel> historyItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemHistoryModel(WorkFileSopItem sopItem, WorkFile workfile, ITimeFormatProvider timeFormatProvider) {
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        List<WorkFileSopItemHistory> historyItems = sopItem.historyItems;
        Intrinsics.checkNotNullExpressionValue(historyItems, "historyItems");
        List<WorkFileSopItemHistory> listSortedWith = CollectionsKt.sortedWith(historyItems, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryModel$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WorkFileSopItemHistory) t2).createdDateTime, ((WorkFileSopItemHistory) t).createdDateTime);
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (WorkFileSopItemHistory workFileSopItemHistory : listSortedWith) {
            Intrinsics.checkNotNull(workFileSopItemHistory);
            arrayList.add(new SopItemHistoryItemModel(workFileSopItemHistory, timeFormatProvider));
        }
        this.historyItems = arrayList;
    }

    public final List<SopItemHistoryItemModel> getHistoryItems() {
        return this.historyItems;
    }
}
