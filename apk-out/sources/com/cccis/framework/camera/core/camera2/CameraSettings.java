package com.cccis.framework.camera.core.camera2;

import android.util.Size;
import com.cccis.framework.camera.core.ExposureSettings;
import com.cccis.framework.camera.core.ICameraSettings;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010(\u001a\u00020\u0003H\u0016J\b\u0010)\u001a\u00020\u0003H\u0016J\b\u0010*\u001a\u00020\u0003H\u0016J\b\u0010+\u001a\u00020\u0003H\u0016J\b\u0010,\u001a\u00020\u0003H\u0016J\b\u0010-\u001a\u00020\u0003H\u0016J\b\u0010.\u001a\u00020\u0003H\u0016J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00109\u001a\u00020\u0012HÆ\u0003J\u0090\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0083\u0004J\n\u0010?\u001a\u00020@HÖ\u0081\u0004J\n\u0010A\u001a\u00020BHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006C"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CameraSettings;", "Lcom/cccis/framework/camera/core/ICameraSettings;", "hasFlashControl", "", "hasAFAreasSupport", "hasAFMeteringSupport", "maxZoomLevel", "", "minFocusDistance", "aeModes", "", "afModes", "hasZoom", "supportedPreviewSizes", "", "Landroid/util/Size;", "supportedPictureSizes", "exposureSettings", "Lcom/cccis/framework/camera/core/ExposureSettings;", "<init>", "(ZZZLjava/lang/Float;Ljava/lang/Float;[I[IZLjava/util/List;Ljava/util/List;Lcom/cccis/framework/camera/core/ExposureSettings;)V", "getHasFlashControl", "()Z", "getHasAFAreasSupport", "getHasAFMeteringSupport", "getMaxZoomLevel", "()Ljava/lang/Float;", "setMaxZoomLevel", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getMinFocusDistance", "getAeModes", "()[I", "getAfModes", "getHasZoom", "getSupportedPreviewSizes", "()Ljava/util/List;", "getSupportedPictureSizes", "getExposureSettings", "()Lcom/cccis/framework/camera/core/ExposureSettings;", "isWideAngleLensSupported", "isZoomSupported", "isAutoExposureSupported", "isAutoFocusSupported", "isFlashSupported", "isAFAreasSupported", "isAFMeteringSupported", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(ZZZLjava/lang/Float;Ljava/lang/Float;[I[IZLjava/util/List;Ljava/util/List;Lcom/cccis/framework/camera/core/ExposureSettings;)Lcom/cccis/framework/camera/core/camera2/CameraSettings;", "equals", "other", "", "hashCode", "", "toString", "", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CameraSettings implements ICameraSettings {
    private final int[] aeModes;
    private final int[] afModes;
    private final ExposureSettings exposureSettings;
    private final boolean hasAFAreasSupport;
    private final boolean hasAFMeteringSupport;
    private final boolean hasFlashControl;
    private final boolean hasZoom;
    private Float maxZoomLevel;
    private final Float minFocusDistance;
    private final List<Size> supportedPictureSizes;
    private final List<Size> supportedPreviewSizes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CameraSettings copy$default(CameraSettings cameraSettings, boolean z, boolean z2, boolean z3, Float f, Float f2, int[] iArr, int[] iArr2, boolean z4, List list, List list2, ExposureSettings exposureSettings, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cameraSettings.hasFlashControl;
        }
        if ((i & 2) != 0) {
            z2 = cameraSettings.hasAFAreasSupport;
        }
        if ((i & 4) != 0) {
            z3 = cameraSettings.hasAFMeteringSupport;
        }
        if ((i & 8) != 0) {
            f = cameraSettings.maxZoomLevel;
        }
        if ((i & 16) != 0) {
            f2 = cameraSettings.minFocusDistance;
        }
        if ((i & 32) != 0) {
            iArr = cameraSettings.aeModes;
        }
        if ((i & 64) != 0) {
            iArr2 = cameraSettings.afModes;
        }
        if ((i & 128) != 0) {
            z4 = cameraSettings.hasZoom;
        }
        if ((i & 256) != 0) {
            list = cameraSettings.supportedPreviewSizes;
        }
        if ((i & 512) != 0) {
            list2 = cameraSettings.supportedPictureSizes;
        }
        if ((i & 1024) != 0) {
            exposureSettings = cameraSettings.exposureSettings;
        }
        List list3 = list2;
        ExposureSettings exposureSettings2 = exposureSettings;
        boolean z5 = z4;
        List list4 = list;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        Float f3 = f2;
        boolean z6 = z3;
        return cameraSettings.copy(z, z2, z6, f, f3, iArr3, iArr4, z5, list4, list3, exposureSettings2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasFlashControl() {
        return this.hasFlashControl;
    }

    public final List<Size> component10() {
        return this.supportedPictureSizes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ExposureSettings getExposureSettings() {
        return this.exposureSettings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasAFAreasSupport() {
        return this.hasAFAreasSupport;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasAFMeteringSupport() {
        return this.hasAFMeteringSupport;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getMaxZoomLevel() {
        return this.maxZoomLevel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getMinFocusDistance() {
        return this.minFocusDistance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int[] getAeModes() {
        return this.aeModes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int[] getAfModes() {
        return this.afModes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasZoom() {
        return this.hasZoom;
    }

    public final List<Size> component9() {
        return this.supportedPreviewSizes;
    }

    public final CameraSettings copy(boolean hasFlashControl, boolean hasAFAreasSupport, boolean hasAFMeteringSupport, Float maxZoomLevel, Float minFocusDistance, int[] aeModes, int[] afModes, boolean hasZoom, List<Size> supportedPreviewSizes, List<Size> supportedPictureSizes, ExposureSettings exposureSettings) {
        Intrinsics.checkNotNullParameter(supportedPreviewSizes, "supportedPreviewSizes");
        Intrinsics.checkNotNullParameter(supportedPictureSizes, "supportedPictureSizes");
        Intrinsics.checkNotNullParameter(exposureSettings, "exposureSettings");
        return new CameraSettings(hasFlashControl, hasAFAreasSupport, hasAFMeteringSupport, maxZoomLevel, minFocusDistance, aeModes, afModes, hasZoom, supportedPreviewSizes, supportedPictureSizes, exposureSettings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraSettings)) {
            return false;
        }
        CameraSettings cameraSettings = (CameraSettings) other;
        return this.hasFlashControl == cameraSettings.hasFlashControl && this.hasAFAreasSupport == cameraSettings.hasAFAreasSupport && this.hasAFMeteringSupport == cameraSettings.hasAFMeteringSupport && Intrinsics.areEqual((Object) this.maxZoomLevel, (Object) cameraSettings.maxZoomLevel) && Intrinsics.areEqual((Object) this.minFocusDistance, (Object) cameraSettings.minFocusDistance) && Intrinsics.areEqual(this.aeModes, cameraSettings.aeModes) && Intrinsics.areEqual(this.afModes, cameraSettings.afModes) && this.hasZoom == cameraSettings.hasZoom && Intrinsics.areEqual(this.supportedPreviewSizes, cameraSettings.supportedPreviewSizes) && Intrinsics.areEqual(this.supportedPictureSizes, cameraSettings.supportedPictureSizes) && Intrinsics.areEqual(this.exposureSettings, cameraSettings.exposureSettings);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.hasFlashControl) * 31) + Boolean.hashCode(this.hasAFAreasSupport)) * 31) + Boolean.hashCode(this.hasAFMeteringSupport)) * 31;
        Float f = this.maxZoomLevel;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.minFocusDistance;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        int[] iArr = this.aeModes;
        int iHashCode4 = (iHashCode3 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.afModes;
        return ((((((((iHashCode4 + (iArr2 != null ? Arrays.hashCode(iArr2) : 0)) * 31) + Boolean.hashCode(this.hasZoom)) * 31) + this.supportedPreviewSizes.hashCode()) * 31) + this.supportedPictureSizes.hashCode()) * 31) + this.exposureSettings.hashCode();
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isWideAngleLensSupported() {
        return false;
    }

    public String toString() {
        return "CameraSettings(hasFlashControl=" + this.hasFlashControl + ", hasAFAreasSupport=" + this.hasAFAreasSupport + ", hasAFMeteringSupport=" + this.hasAFMeteringSupport + ", maxZoomLevel=" + this.maxZoomLevel + ", minFocusDistance=" + this.minFocusDistance + ", aeModes=" + Arrays.toString(this.aeModes) + ", afModes=" + Arrays.toString(this.afModes) + ", hasZoom=" + this.hasZoom + ", supportedPreviewSizes=" + this.supportedPreviewSizes + ", supportedPictureSizes=" + this.supportedPictureSizes + ", exposureSettings=" + this.exposureSettings + ")";
    }

    public CameraSettings(boolean z, boolean z2, boolean z3, Float f, Float f2, int[] iArr, int[] iArr2, boolean z4, List<Size> supportedPreviewSizes, List<Size> supportedPictureSizes, ExposureSettings exposureSettings) {
        Intrinsics.checkNotNullParameter(supportedPreviewSizes, "supportedPreviewSizes");
        Intrinsics.checkNotNullParameter(supportedPictureSizes, "supportedPictureSizes");
        Intrinsics.checkNotNullParameter(exposureSettings, "exposureSettings");
        this.hasFlashControl = z;
        this.hasAFAreasSupport = z2;
        this.hasAFMeteringSupport = z3;
        this.maxZoomLevel = f;
        this.minFocusDistance = f2;
        this.aeModes = iArr;
        this.afModes = iArr2;
        this.hasZoom = z4;
        this.supportedPreviewSizes = supportedPreviewSizes;
        this.supportedPictureSizes = supportedPictureSizes;
        this.exposureSettings = exposureSettings;
    }

    public final boolean getHasFlashControl() {
        return this.hasFlashControl;
    }

    public final boolean getHasAFAreasSupport() {
        return this.hasAFAreasSupport;
    }

    public final boolean getHasAFMeteringSupport() {
        return this.hasAFMeteringSupport;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public Float getMaxZoomLevel() {
        return this.maxZoomLevel;
    }

    public void setMaxZoomLevel(Float f) {
        this.maxZoomLevel = f;
    }

    public final Float getMinFocusDistance() {
        return this.minFocusDistance;
    }

    public final int[] getAeModes() {
        return this.aeModes;
    }

    public final int[] getAfModes() {
        return this.afModes;
    }

    public final boolean getHasZoom() {
        return this.hasZoom;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public List<Size> getSupportedPreviewSizes() {
        return this.supportedPreviewSizes;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public List<Size> getSupportedPictureSizes() {
        return this.supportedPictureSizes;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public ExposureSettings getExposureSettings() {
        return this.exposureSettings;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isZoomSupported() {
        return this.hasZoom;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAutoExposureSupported() {
        int[] iArr = this.aeModes;
        return (iArr == null || iArr.length == 0 || (iArr.length == 1 && iArr[0] == 0)) ? false : true;
    }

    private static final boolean isAutoFocusSupported$isFixedFocus(CameraSettings cameraSettings) {
        return Intrinsics.areEqual(cameraSettings.minFocusDistance, 0.0f);
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAutoFocusSupported() {
        int[] iArr = this.afModes;
        if (iArr == null || iArr.length == 0 || (iArr.length == 1 && iArr[0] == 0)) {
            return false;
        }
        return this.minFocusDistance == null || !isAutoFocusSupported$isFixedFocus(this);
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isFlashSupported() {
        return this.hasFlashControl;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAFAreasSupported() {
        return this.hasAFAreasSupport;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAFMeteringSupported() {
        return this.hasAFMeteringSupport;
    }
}
