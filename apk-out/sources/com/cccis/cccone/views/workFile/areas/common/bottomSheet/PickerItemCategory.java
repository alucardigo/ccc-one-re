package com.cccis.cccone.views.workFile.areas.common.bottomSheet;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J4\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItemCategory;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItem;", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "typeId", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "getDisplay", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getTypeId", "()Ljava/lang/Integer;", "setTypeId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/PickerItemCategory;", "equals", "", "other", "", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickerItemCategory implements PickerItem {
    public static final int $stable = 8;
    private final String display;
    private final List<BottomSheetPickerItem> items;
    private Integer typeId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickerItemCategory copy$default(PickerItemCategory pickerItemCategory, String str, List list, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pickerItemCategory.display;
        }
        if ((i & 2) != 0) {
            list = pickerItemCategory.items;
        }
        if ((i & 4) != 0) {
            num = pickerItemCategory.typeId;
        }
        return pickerItemCategory.copy(str, list, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    public final List<BottomSheetPickerItem> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTypeId() {
        return this.typeId;
    }

    public final PickerItemCategory copy(String display, List<BottomSheetPickerItem> items, Integer typeId) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PickerItemCategory(display, items, typeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickerItemCategory)) {
            return false;
        }
        PickerItemCategory pickerItemCategory = (PickerItemCategory) other;
        return Intrinsics.areEqual(this.display, pickerItemCategory.display) && Intrinsics.areEqual(this.items, pickerItemCategory.items) && Intrinsics.areEqual(this.typeId, pickerItemCategory.typeId);
    }

    public int hashCode() {
        int iHashCode = ((this.display.hashCode() * 31) + this.items.hashCode()) * 31;
        Integer num = this.typeId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "PickerItemCategory(display=" + this.display + ", items=" + this.items + ", typeId=" + this.typeId + ")";
    }

    public PickerItemCategory(String display, List<BottomSheetPickerItem> items, Integer num) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(items, "items");
        this.display = display;
        this.items = items;
        this.typeId = num;
    }

    public /* synthetic */ PickerItemCategory(String str, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : num);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.bottomSheet.PickerItem
    public String getDisplay() {
        return this.display;
    }

    public final List<BottomSheetPickerItem> getItems() {
        return this.items;
    }

    public final Integer getTypeId() {
        return this.typeId;
    }

    public final void setTypeId(Integer num) {
        this.typeId = num;
    }
}
