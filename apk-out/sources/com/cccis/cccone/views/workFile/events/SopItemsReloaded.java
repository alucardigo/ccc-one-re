package com.cccis.cccone.views.workFile.events;

import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileUpdates.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/events/SopItemsReloaded;", "", "updatedItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "attachmentGuid", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Ljava/lang/String;)V", "getUpdatedItem", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "getAttachmentGuid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SopItemsReloaded {
    public static final int $stable = 8;
    private final String attachmentGuid;
    private final WorkFileSopItem updatedItem;

    public static /* synthetic */ SopItemsReloaded copy$default(SopItemsReloaded sopItemsReloaded, WorkFileSopItem workFileSopItem, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            workFileSopItem = sopItemsReloaded.updatedItem;
        }
        if ((i & 2) != 0) {
            str = sopItemsReloaded.attachmentGuid;
        }
        return sopItemsReloaded.copy(workFileSopItem, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkFileSopItem getUpdatedItem() {
        return this.updatedItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final SopItemsReloaded copy(WorkFileSopItem updatedItem, String attachmentGuid) {
        Intrinsics.checkNotNullParameter(updatedItem, "updatedItem");
        return new SopItemsReloaded(updatedItem, attachmentGuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SopItemsReloaded)) {
            return false;
        }
        SopItemsReloaded sopItemsReloaded = (SopItemsReloaded) other;
        return Intrinsics.areEqual(this.updatedItem, sopItemsReloaded.updatedItem) && Intrinsics.areEqual(this.attachmentGuid, sopItemsReloaded.attachmentGuid);
    }

    public int hashCode() {
        int iHashCode = this.updatedItem.hashCode() * 31;
        String str = this.attachmentGuid;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SopItemsReloaded(updatedItem=" + this.updatedItem + ", attachmentGuid=" + this.attachmentGuid + ")";
    }

    public SopItemsReloaded(WorkFileSopItem updatedItem, String str) {
        Intrinsics.checkNotNullParameter(updatedItem, "updatedItem");
        this.updatedItem = updatedItem;
        this.attachmentGuid = str;
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final WorkFileSopItem getUpdatedItem() {
        return this.updatedItem;
    }
}
