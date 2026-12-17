package com.cccis.cccone.app.camera;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\n\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/app/camera/PhotoCaptureContext;", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "Landroid/os/Parcelable;", "isRetake", "", "useFrontCamera", "<init>", "(ZZ)V", "()Z", "getUseFrontCamera", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoCaptureContext implements IPhotoCaptureContext, Parcelable {
    private final boolean isRetake;
    private final boolean useFrontCamera;
    public static final Parcelable.Creator<PhotoCaptureContext> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CameraFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PhotoCaptureContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoCaptureContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhotoCaptureContext(parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoCaptureContext[] newArray(int i) {
            return new PhotoCaptureContext[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PhotoCaptureContext() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ PhotoCaptureContext copy$default(PhotoCaptureContext photoCaptureContext, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = photoCaptureContext.isRetake;
        }
        if ((i & 2) != 0) {
            z2 = photoCaptureContext.useFrontCamera;
        }
        return photoCaptureContext.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRetake() {
        return this.isRetake;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUseFrontCamera() {
        return this.useFrontCamera;
    }

    public final PhotoCaptureContext copy(boolean isRetake, boolean useFrontCamera) {
        return new PhotoCaptureContext(isRetake, useFrontCamera);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCaptureContext)) {
            return false;
        }
        PhotoCaptureContext photoCaptureContext = (PhotoCaptureContext) other;
        return this.isRetake == photoCaptureContext.isRetake && this.useFrontCamera == photoCaptureContext.useFrontCamera;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isRetake) * 31) + Boolean.hashCode(this.useFrontCamera);
    }

    public String toString() {
        return "PhotoCaptureContext(isRetake=" + this.isRetake + ", useFrontCamera=" + this.useFrontCamera + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isRetake ? 1 : 0);
        dest.writeInt(this.useFrontCamera ? 1 : 0);
    }

    public PhotoCaptureContext(boolean z, boolean z2) {
        this.isRetake = z;
        this.useFrontCamera = z2;
    }

    public /* synthetic */ PhotoCaptureContext(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    @Override // com.cccis.cccone.app.camera.IPhotoCaptureContext
    public boolean isRetake() {
        return this.isRetake;
    }

    @Override // com.cccis.cccone.app.camera.IPhotoCaptureContext
    public boolean getUseFrontCamera() {
        return this.useFrontCamera;
    }
}
