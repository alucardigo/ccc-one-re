package com.cccis.cccone.views.workFile.areas.common.bottomSheet;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItem;", "id", "", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "", "item", "", "<init>", "(JLjava/lang/String;Ljava/lang/Object;)V", "getId", "()J", "getDisplay", "()Ljava/lang/String;", "getItem", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BottomSheetPickerItem implements PickerItem {
    public static final int $stable = 8;
    private final String display;
    private final long id;
    private final Object item;

    public static /* synthetic */ BottomSheetPickerItem copy$default(BottomSheetPickerItem bottomSheetPickerItem, long j, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            j = bottomSheetPickerItem.id;
        }
        if ((i & 2) != 0) {
            str = bottomSheetPickerItem.display;
        }
        if ((i & 4) != 0) {
            obj = bottomSheetPickerItem.item;
        }
        return bottomSheetPickerItem.copy(j, str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getItem() {
        return this.item;
    }

    public final BottomSheetPickerItem copy(long id, String display, Object item) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(item, "item");
        return new BottomSheetPickerItem(id, display, item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheetPickerItem)) {
            return false;
        }
        BottomSheetPickerItem bottomSheetPickerItem = (BottomSheetPickerItem) other;
        return this.id == bottomSheetPickerItem.id && Intrinsics.areEqual(this.display, bottomSheetPickerItem.display) && Intrinsics.areEqual(this.item, bottomSheetPickerItem.item);
    }

    public int hashCode() {
        return (((Long.hashCode(this.id) * 31) + this.display.hashCode()) * 31) + this.item.hashCode();
    }

    public String toString() {
        return "BottomSheetPickerItem(id=" + this.id + ", display=" + this.display + ", item=" + this.item + ")";
    }

    public BottomSheetPickerItem(long j, String display, Object item) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(item, "item");
        this.id = j;
        this.display = display;
        this.item = item;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.bottomSheet.PickerItem
    public String getDisplay() {
        return this.display;
    }

    public final long getId() {
        return this.id;
    }

    public final Object getItem() {
        return this.item;
    }
}
