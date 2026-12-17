package com.cccis.cccone.views.workFile.areas.workOrders;

import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkOrdersViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/Grouping;", "", "header", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "headerLineNumber", "", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;Ljava/lang/Integer;)V", "getHeaderLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Grouping {
    public static final int $stable = 8;
    private final Integer headerLineNumber;
    private final List<WorkOrderDetailsFinalItemDto> items;

    public Grouping(WorkOrderDetailsFinalItemDto workOrderDetailsFinalItemDto, Integer num) {
        this.headerLineNumber = num;
        ArrayList arrayList = new ArrayList();
        this.items = arrayList;
        if (workOrderDetailsFinalItemDto != null) {
            arrayList.add(workOrderDetailsFinalItemDto);
        }
    }

    public final Integer getHeaderLineNumber() {
        return this.headerLineNumber;
    }

    public final List<WorkOrderDetailsFinalItemDto> getItems() {
        return this.items;
    }
}
