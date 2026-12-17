package com.cccis.cccone.views.workFile.areas.vehicle;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditColorViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorPickerResult;", "Landroid/os/Parcelable;", TypedValues.Custom.S_COLOR, "", "source", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;)V", "getColor", "()Ljava/lang/String;", "getSource", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ColorPickerResult implements Parcelable {
    private final String color;
    private final ColorInputSource source;
    public static final Parcelable.Creator<ColorPickerResult> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: EditColorViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ColorPickerResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ColorPickerResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ColorPickerResult(parcel.readString(), ColorInputSource.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ColorPickerResult[] newArray(int i) {
            return new ColorPickerResult[i];
        }
    }

    public static /* synthetic */ ColorPickerResult copy$default(ColorPickerResult colorPickerResult, String str, ColorInputSource colorInputSource, int i, Object obj) {
        if ((i & 1) != 0) {
            str = colorPickerResult.color;
        }
        if ((i & 2) != 0) {
            colorInputSource = colorPickerResult.source;
        }
        return colorPickerResult.copy(str, colorInputSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorInputSource getSource() {
        return this.source;
    }

    public final ColorPickerResult copy(String color, ColorInputSource source) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ColorPickerResult(color, source);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorPickerResult)) {
            return false;
        }
        ColorPickerResult colorPickerResult = (ColorPickerResult) other;
        return Intrinsics.areEqual(this.color, colorPickerResult.color) && this.source == colorPickerResult.source;
    }

    public int hashCode() {
        return (this.color.hashCode() * 31) + this.source.hashCode();
    }

    public String toString() {
        return "ColorPickerResult(color=" + this.color + ", source=" + this.source + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.color);
        dest.writeString(this.source.name());
    }

    public ColorPickerResult(String color, ColorInputSource source) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(source, "source");
        this.color = color;
        this.source = source;
    }

    public final String getColor() {
        return this.color;
    }

    public final ColorInputSource getSource() {
        return this.source;
    }
}
