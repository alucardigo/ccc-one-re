package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;)V", "getSopItem", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "getAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemUpdateResult {
    public static final int $stable = 8;
    private final WorkFileAttachment attachment;
    private final WorkFileSopItem sopItem;

    public SopItemUpdateResult(WorkFileSopItem sopItem, WorkFileAttachment workFileAttachment) {
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        this.sopItem = sopItem;
        this.attachment = workFileAttachment;
    }

    public /* synthetic */ SopItemUpdateResult(WorkFileSopItem workFileSopItem, WorkFileAttachment workFileAttachment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workFileSopItem, (i & 2) != 0 ? null : workFileAttachment);
    }

    public final WorkFileAttachment getAttachment() {
        return this.attachment;
    }

    public final WorkFileSopItem getSopItem() {
        return this.sopItem;
    }
}
