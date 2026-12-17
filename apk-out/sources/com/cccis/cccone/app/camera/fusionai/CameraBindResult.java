package com.cccis.cccone.app.camera.fusionai;

import kotlin.Metadata;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/CameraBindResult;", "", "hasFlashUnit", "", "minZoomRatio", "", "maxZoomRatio", "currentZoomRatio", "<init>", "(ZFFF)V", "getHasFlashUnit", "()Z", "getMinZoomRatio", "()F", "getMaxZoomRatio", "getCurrentZoomRatio", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CameraBindResult {
    public static final int $stable = 0;
    private final float currentZoomRatio;
    private final boolean hasFlashUnit;
    private final float maxZoomRatio;
    private final float minZoomRatio;

    public static /* synthetic */ CameraBindResult copy$default(CameraBindResult cameraBindResult, boolean z, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cameraBindResult.hasFlashUnit;
        }
        if ((i & 2) != 0) {
            f = cameraBindResult.minZoomRatio;
        }
        if ((i & 4) != 0) {
            f2 = cameraBindResult.maxZoomRatio;
        }
        if ((i & 8) != 0) {
            f3 = cameraBindResult.currentZoomRatio;
        }
        return cameraBindResult.copy(z, f, f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasFlashUnit() {
        return this.hasFlashUnit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getMinZoomRatio() {
        return this.minZoomRatio;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMaxZoomRatio() {
        return this.maxZoomRatio;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getCurrentZoomRatio() {
        return this.currentZoomRatio;
    }

    public final CameraBindResult copy(boolean hasFlashUnit, float minZoomRatio, float maxZoomRatio, float currentZoomRatio) {
        return new CameraBindResult(hasFlashUnit, minZoomRatio, maxZoomRatio, currentZoomRatio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraBindResult)) {
            return false;
        }
        CameraBindResult cameraBindResult = (CameraBindResult) other;
        return this.hasFlashUnit == cameraBindResult.hasFlashUnit && Float.compare(this.minZoomRatio, cameraBindResult.minZoomRatio) == 0 && Float.compare(this.maxZoomRatio, cameraBindResult.maxZoomRatio) == 0 && Float.compare(this.currentZoomRatio, cameraBindResult.currentZoomRatio) == 0;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.hasFlashUnit) * 31) + Float.hashCode(this.minZoomRatio)) * 31) + Float.hashCode(this.maxZoomRatio)) * 31) + Float.hashCode(this.currentZoomRatio);
    }

    public String toString() {
        return "CameraBindResult(hasFlashUnit=" + this.hasFlashUnit + ", minZoomRatio=" + this.minZoomRatio + ", maxZoomRatio=" + this.maxZoomRatio + ", currentZoomRatio=" + this.currentZoomRatio + ")";
    }

    public CameraBindResult(boolean z, float f, float f2, float f3) {
        this.hasFlashUnit = z;
        this.minZoomRatio = f;
        this.maxZoomRatio = f2;
        this.currentZoomRatio = f3;
    }

    public final boolean getHasFlashUnit() {
        return this.hasFlashUnit;
    }

    public final float getMinZoomRatio() {
        return this.minZoomRatio;
    }

    public final float getMaxZoomRatio() {
        return this.maxZoomRatio;
    }

    public final float getCurrentZoomRatio() {
        return this.currentZoomRatio;
    }
}
