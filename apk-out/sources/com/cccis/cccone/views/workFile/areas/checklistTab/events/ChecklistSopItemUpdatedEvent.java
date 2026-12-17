package com.cccis.cccone.views.workFile.areas.checklistTab.events;

import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistItemEvents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/events/ChecklistSopItemUpdatedEvent;", "", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;)V", "getSopItem", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistSopItemUpdatedEvent {
    public static final int $stable = 8;
    private final WorkFileSopItem sopItem;

    public ChecklistSopItemUpdatedEvent(WorkFileSopItem sopItem) {
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        this.sopItem = sopItem;
    }

    public final WorkFileSopItem getSopItem() {
        return this.sopItem;
    }
}
