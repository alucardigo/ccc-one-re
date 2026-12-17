package com.cccis.framework.camera.core.camera1;

import android.util.Size;
import com.cccis.framework.camera.core.ExposureSettings;
import com.cccis.framework.camera.core.ICameraSettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera1Settings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 62\u00020\u0001:\u00016B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010/\u001a\u00020\u0003H\u0016J\b\u00100\u001a\u00020\u0003H\u0016J\b\u00101\u001a\u00020\u0003H\u0016J\b\u00102\u001a\u00020\u0003H\u0016J\b\u00103\u001a\u00020\u0003H\u0016J\b\u00104\u001a\u00020\u0003H\u0016J\b\u00105\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u00067"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/Camera1Settings;", "Lcom/cccis/framework/camera/core/ICameraSettings;", "hasFlashControl", "", "hasAFAreasSupport", "hasAFMeteringSupport", "maxZoomLevel", "", "minFocusDistance", "aeModes", "", "afModes", "hasAutoFocus", "hasZooom", "zoomRatios", "", "", "wideAngleCameraId", "supportedPreviewSizes", "Landroid/util/Size;", "supportedPictureSizes", "exposureSettings", "Lcom/cccis/framework/camera/core/ExposureSettings;", "<init>", "(ZZZLjava/lang/Float;Ljava/lang/Float;[I[IZZLjava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/cccis/framework/camera/core/ExposureSettings;)V", "getHasFlashControl", "()Z", "getHasAFAreasSupport", "getHasAFMeteringSupport", "getMaxZoomLevel", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMinFocusDistance", "getAeModes", "()[I", "getAfModes", "getHasAutoFocus", "getHasZooom", "getZoomRatios", "()Ljava/util/List;", "getWideAngleCameraId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSupportedPreviewSizes", "getSupportedPictureSizes", "getExposureSettings", "()Lcom/cccis/framework/camera/core/ExposureSettings;", "isWideAngleLensSupported", "isZoomSupported", "isAFAreasSupported", "isAFMeteringSupported", "isFlashSupported", "isAutoFocusSupported", "isAutoExposureSupported", "Companion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Camera1Settings implements ICameraSettings {
    public static final int DefaultExposureCompensation = 0;
    private final int[] aeModes;
    private final int[] afModes;
    private final ExposureSettings exposureSettings;
    private final boolean hasAFAreasSupport;
    private final boolean hasAFMeteringSupport;
    private final boolean hasAutoFocus;
    private final boolean hasFlashControl;
    private final boolean hasZooom;
    private final Float maxZoomLevel;
    private final Float minFocusDistance;
    private final List<Size> supportedPictureSizes;
    private final List<Size> supportedPreviewSizes;
    private final Integer wideAngleCameraId;
    private final List<Integer> zoomRatios;

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAutoExposureSupported() {
        return false;
    }

    public Camera1Settings(boolean z, boolean z2, boolean z3, Float f, Float f2, int[] iArr, int[] iArr2, boolean z4, boolean z5, List<Integer> list, Integer num, List<Size> supportedPreviewSizes, List<Size> supportedPictureSizes, ExposureSettings exposureSettings) {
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
        this.hasAutoFocus = z4;
        this.hasZooom = z5;
        this.zoomRatios = list;
        this.wideAngleCameraId = num;
        this.supportedPreviewSizes = supportedPreviewSizes;
        this.supportedPictureSizes = supportedPictureSizes;
        this.exposureSettings = exposureSettings;
    }

    public /* synthetic */ Camera1Settings(boolean z, boolean z2, boolean z3, Float f, Float f2, int[] iArr, int[] iArr2, boolean z4, boolean z5, List list, Integer num, List list2, List list3, ExposureSettings exposureSettings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, z3, f, f2, iArr, iArr2, z4, z5, (i & 512) != 0 ? null : list, (i & 1024) != 0 ? null : num, list2, list3, exposureSettings);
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

    public final Float getMinFocusDistance() {
        return this.minFocusDistance;
    }

    public final int[] getAeModes() {
        return this.aeModes;
    }

    public final int[] getAfModes() {
        return this.afModes;
    }

    public final boolean getHasAutoFocus() {
        return this.hasAutoFocus;
    }

    public final boolean getHasZooom() {
        return this.hasZooom;
    }

    public final List<Integer> getZoomRatios() {
        return this.zoomRatios;
    }

    public final Integer getWideAngleCameraId() {
        return this.wideAngleCameraId;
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
    public boolean isWideAngleLensSupported() {
        Integer num = this.wideAngleCameraId;
        if (num != null) {
            return num == null || num.intValue() != -1;
        }
        return false;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isZoomSupported() {
        return this.hasZooom;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAFAreasSupported() {
        return this.hasAFMeteringSupport;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAFMeteringSupported() {
        return this.hasAFMeteringSupport;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isFlashSupported() {
        return this.hasFlashControl;
    }

    @Override // com.cccis.framework.camera.core.ICameraSettings
    public boolean isAutoFocusSupported() {
        return this.hasAutoFocus;
    }
}
