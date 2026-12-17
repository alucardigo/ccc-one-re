package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.framework.ui.android.base.BindableViewModel;
import com.cccis.framework.ui.android.base.ParcelableObservable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorPaletteItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0007J\u0014\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPaletteItem;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Landroid/os/Parcelable;", "Lcom/cccis/framework/ui/android/base/ParcelableObservable;", "name", "", "colorInt", "", "isBordered", "", "<init>", "(Ljava/lang/String;IZ)V", "getName", "()Ljava/lang/String;", "getColorInt", "()I", "()Z", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ColorPaletteItem extends BindableViewModel implements Parcelable, ParcelableObservable {
    private final int colorInt;
    private final boolean isBordered;
    private final String name;
    public static final Parcelable.Creator<ColorPaletteItem> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ColorPaletteItem.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ColorPaletteItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ColorPaletteItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ColorPaletteItem(parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ColorPaletteItem[] newArray(int i) {
            return new ColorPaletteItem[i];
        }
    }

    public static /* synthetic */ ColorPaletteItem copy$default(ColorPaletteItem colorPaletteItem, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = colorPaletteItem.name;
        }
        if ((i2 & 2) != 0) {
            i = colorPaletteItem.colorInt;
        }
        if ((i2 & 4) != 0) {
            z = colorPaletteItem.isBordered;
        }
        return colorPaletteItem.copy(str, i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColorInt() {
        return this.colorInt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsBordered() {
        return this.isBordered;
    }

    public final ColorPaletteItem copy(String name, int colorInt, boolean isBordered) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ColorPaletteItem(name, colorInt, isBordered);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorPaletteItem)) {
            return false;
        }
        ColorPaletteItem colorPaletteItem = (ColorPaletteItem) other;
        return Intrinsics.areEqual(this.name, colorPaletteItem.name) && this.colorInt == colorPaletteItem.colorInt && this.isBordered == colorPaletteItem.isBordered;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.colorInt)) * 31) + Boolean.hashCode(this.isBordered);
    }

    public String toString() {
        return "ColorPaletteItem(name=" + this.name + ", colorInt=" + this.colorInt + ", isBordered=" + this.isBordered + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeInt(this.colorInt);
        dest.writeInt(this.isBordered ? 1 : 0);
    }

    public ColorPaletteItem(String name, int i, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.colorInt = i;
        this.isBordered = z;
    }

    public final String getName() {
        return this.name;
    }

    public final int getColorInt() {
        return this.colorInt;
    }

    public final boolean isBordered() {
        return this.isBordered;
    }
}
