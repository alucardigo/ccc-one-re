package com.cccis.cccone.app.photoCapture;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.app.camera.CameraOverlayType;
import com.cccis.cccone.app.camera.IPhotoCaptureContext;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoPicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J\t\u0010)\u001a\u00020\u0004HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0004HÆ\u0001J\u0006\u0010+\u001a\u00020\u0007J\u0014\u0010,\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00100\u001a\u00020\u000fHÖ\u0081\u0004J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00066"}, d2 = {"Lcom/cccis/cccone/app/photoCapture/MultiPhotoCaptureContext;", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "Landroid/os/Parcelable;", "isRetake", "", "useFrontCamera", "zoomVisibility", "", "focusIndicatorVisibility", "exposureControlVisibility", "selfieButtonVisibility", "shouldDisplayExposureControlOnTap", "cameraOverlayType", "Lcom/cccis/cccone/app/camera/CameraOverlayType;", "overlayCameraTitle", "", "useOverlayFlash", "<init>", "(ZZIIIIZLcom/cccis/cccone/app/camera/CameraOverlayType;Ljava/lang/String;Z)V", "()Z", "getUseFrontCamera", "getZoomVisibility", "()I", "getFocusIndicatorVisibility", "getExposureControlVisibility", "getSelfieButtonVisibility", "getShouldDisplayExposureControlOnTap", "getCameraOverlayType", "()Lcom/cccis/cccone/app/camera/CameraOverlayType;", "getOverlayCameraTitle", "()Ljava/lang/String;", "getUseOverlayFlash", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MultiPhotoCaptureContext implements IPhotoCaptureContext, Parcelable {
    private final CameraOverlayType cameraOverlayType;
    private final int exposureControlVisibility;
    private final int focusIndicatorVisibility;
    private final boolean isRetake;
    private final String overlayCameraTitle;
    private final int selfieButtonVisibility;
    private final boolean shouldDisplayExposureControlOnTap;
    private final boolean useFrontCamera;
    private final boolean useOverlayFlash;
    private final int zoomVisibility;
    public static final Parcelable.Creator<MultiPhotoCaptureContext> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhotoPicker.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MultiPhotoCaptureContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MultiPhotoCaptureContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = true;
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            boolean z3 = false;
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = z;
            }
            CameraOverlayType cameraOverlayTypeValueOf = CameraOverlayType.valueOf(parcel.readString());
            boolean z4 = false;
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z4 = z;
            }
            return new MultiPhotoCaptureContext(z, z2, i, i2, i3, i4, z3, cameraOverlayTypeValueOf, string, z4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MultiPhotoCaptureContext[] newArray(int i) {
            return new MultiPhotoCaptureContext[i];
        }
    }

    public MultiPhotoCaptureContext() {
        this(false, false, 0, 0, 0, 0, false, null, null, false, 1023, null);
    }

    public static /* synthetic */ MultiPhotoCaptureContext copy$default(MultiPhotoCaptureContext multiPhotoCaptureContext, boolean z, boolean z2, int i, int i2, int i3, int i4, boolean z3, CameraOverlayType cameraOverlayType, String str, boolean z4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = multiPhotoCaptureContext.isRetake;
        }
        if ((i5 & 2) != 0) {
            z2 = multiPhotoCaptureContext.useFrontCamera;
        }
        if ((i5 & 4) != 0) {
            i = multiPhotoCaptureContext.zoomVisibility;
        }
        if ((i5 & 8) != 0) {
            i2 = multiPhotoCaptureContext.focusIndicatorVisibility;
        }
        if ((i5 & 16) != 0) {
            i3 = multiPhotoCaptureContext.exposureControlVisibility;
        }
        if ((i5 & 32) != 0) {
            i4 = multiPhotoCaptureContext.selfieButtonVisibility;
        }
        if ((i5 & 64) != 0) {
            z3 = multiPhotoCaptureContext.shouldDisplayExposureControlOnTap;
        }
        if ((i5 & 128) != 0) {
            cameraOverlayType = multiPhotoCaptureContext.cameraOverlayType;
        }
        if ((i5 & 256) != 0) {
            str = multiPhotoCaptureContext.overlayCameraTitle;
        }
        if ((i5 & 512) != 0) {
            z4 = multiPhotoCaptureContext.useOverlayFlash;
        }
        String str2 = str;
        boolean z5 = z4;
        boolean z6 = z3;
        CameraOverlayType cameraOverlayType2 = cameraOverlayType;
        int i6 = i3;
        int i7 = i4;
        return multiPhotoCaptureContext.copy(z, z2, i, i2, i6, i7, z6, cameraOverlayType2, str2, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRetake() {
        return this.isRetake;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getUseOverlayFlash() {
        return this.useOverlayFlash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUseFrontCamera() {
        return this.useFrontCamera;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getZoomVisibility() {
        return this.zoomVisibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFocusIndicatorVisibility() {
        return this.focusIndicatorVisibility;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getExposureControlVisibility() {
        return this.exposureControlVisibility;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSelfieButtonVisibility() {
        return this.selfieButtonVisibility;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShouldDisplayExposureControlOnTap() {
        return this.shouldDisplayExposureControlOnTap;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CameraOverlayType getCameraOverlayType() {
        return this.cameraOverlayType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOverlayCameraTitle() {
        return this.overlayCameraTitle;
    }

    public final MultiPhotoCaptureContext copy(boolean isRetake, boolean useFrontCamera, int zoomVisibility, int focusIndicatorVisibility, int exposureControlVisibility, int selfieButtonVisibility, boolean shouldDisplayExposureControlOnTap, CameraOverlayType cameraOverlayType, String overlayCameraTitle, boolean useOverlayFlash) {
        Intrinsics.checkNotNullParameter(cameraOverlayType, "cameraOverlayType");
        Intrinsics.checkNotNullParameter(overlayCameraTitle, "overlayCameraTitle");
        return new MultiPhotoCaptureContext(isRetake, useFrontCamera, zoomVisibility, focusIndicatorVisibility, exposureControlVisibility, selfieButtonVisibility, shouldDisplayExposureControlOnTap, cameraOverlayType, overlayCameraTitle, useOverlayFlash);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPhotoCaptureContext)) {
            return false;
        }
        MultiPhotoCaptureContext multiPhotoCaptureContext = (MultiPhotoCaptureContext) other;
        return this.isRetake == multiPhotoCaptureContext.isRetake && this.useFrontCamera == multiPhotoCaptureContext.useFrontCamera && this.zoomVisibility == multiPhotoCaptureContext.zoomVisibility && this.focusIndicatorVisibility == multiPhotoCaptureContext.focusIndicatorVisibility && this.exposureControlVisibility == multiPhotoCaptureContext.exposureControlVisibility && this.selfieButtonVisibility == multiPhotoCaptureContext.selfieButtonVisibility && this.shouldDisplayExposureControlOnTap == multiPhotoCaptureContext.shouldDisplayExposureControlOnTap && this.cameraOverlayType == multiPhotoCaptureContext.cameraOverlayType && Intrinsics.areEqual(this.overlayCameraTitle, multiPhotoCaptureContext.overlayCameraTitle) && this.useOverlayFlash == multiPhotoCaptureContext.useOverlayFlash;
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.isRetake) * 31) + Boolean.hashCode(this.useFrontCamera)) * 31) + Integer.hashCode(this.zoomVisibility)) * 31) + Integer.hashCode(this.focusIndicatorVisibility)) * 31) + Integer.hashCode(this.exposureControlVisibility)) * 31) + Integer.hashCode(this.selfieButtonVisibility)) * 31) + Boolean.hashCode(this.shouldDisplayExposureControlOnTap)) * 31) + this.cameraOverlayType.hashCode()) * 31) + this.overlayCameraTitle.hashCode()) * 31) + Boolean.hashCode(this.useOverlayFlash);
    }

    public String toString() {
        return "MultiPhotoCaptureContext(isRetake=" + this.isRetake + ", useFrontCamera=" + this.useFrontCamera + ", zoomVisibility=" + this.zoomVisibility + ", focusIndicatorVisibility=" + this.focusIndicatorVisibility + ", exposureControlVisibility=" + this.exposureControlVisibility + ", selfieButtonVisibility=" + this.selfieButtonVisibility + ", shouldDisplayExposureControlOnTap=" + this.shouldDisplayExposureControlOnTap + ", cameraOverlayType=" + this.cameraOverlayType + ", overlayCameraTitle=" + this.overlayCameraTitle + ", useOverlayFlash=" + this.useOverlayFlash + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isRetake ? 1 : 0);
        dest.writeInt(this.useFrontCamera ? 1 : 0);
        dest.writeInt(this.zoomVisibility);
        dest.writeInt(this.focusIndicatorVisibility);
        dest.writeInt(this.exposureControlVisibility);
        dest.writeInt(this.selfieButtonVisibility);
        dest.writeInt(this.shouldDisplayExposureControlOnTap ? 1 : 0);
        dest.writeString(this.cameraOverlayType.name());
        dest.writeString(this.overlayCameraTitle);
        dest.writeInt(this.useOverlayFlash ? 1 : 0);
    }

    public MultiPhotoCaptureContext(boolean z, boolean z2, int i, int i2, int i3, int i4, boolean z3, CameraOverlayType cameraOverlayType, String overlayCameraTitle, boolean z4) {
        Intrinsics.checkNotNullParameter(cameraOverlayType, "cameraOverlayType");
        Intrinsics.checkNotNullParameter(overlayCameraTitle, "overlayCameraTitle");
        this.isRetake = z;
        this.useFrontCamera = z2;
        this.zoomVisibility = i;
        this.focusIndicatorVisibility = i2;
        this.exposureControlVisibility = i3;
        this.selfieButtonVisibility = i4;
        this.shouldDisplayExposureControlOnTap = z3;
        this.cameraOverlayType = cameraOverlayType;
        this.overlayCameraTitle = overlayCameraTitle;
        this.useOverlayFlash = z4;
    }

    @Override // com.cccis.cccone.app.camera.IPhotoCaptureContext
    public boolean isRetake() {
        return this.isRetake;
    }

    @Override // com.cccis.cccone.app.camera.IPhotoCaptureContext
    public boolean getUseFrontCamera() {
        return this.useFrontCamera;
    }

    public final int getZoomVisibility() {
        return this.zoomVisibility;
    }

    public final int getFocusIndicatorVisibility() {
        return this.focusIndicatorVisibility;
    }

    public final int getExposureControlVisibility() {
        return this.exposureControlVisibility;
    }

    public final int getSelfieButtonVisibility() {
        return this.selfieButtonVisibility;
    }

    public final boolean getShouldDisplayExposureControlOnTap() {
        return this.shouldDisplayExposureControlOnTap;
    }

    public /* synthetic */ MultiPhotoCaptureContext(boolean z, boolean z2, int i, int i2, int i3, int i4, boolean z3, CameraOverlayType cameraOverlayType, String str, boolean z4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? false : z2, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4, (i5 & 64) != 0 ? true : z3, (i5 & 128) != 0 ? CameraOverlayType.None : cameraOverlayType, (i5 & 256) != 0 ? "" : str, (i5 & 512) != 0 ? false : z4);
    }

    public final CameraOverlayType getCameraOverlayType() {
        return this.cameraOverlayType;
    }

    public final String getOverlayCameraTitle() {
        return this.overlayCameraTitle;
    }

    public final boolean getUseOverlayFlash() {
        return this.useOverlayFlash;
    }
}
