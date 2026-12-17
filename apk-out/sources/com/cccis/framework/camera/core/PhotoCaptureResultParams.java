package com.cccis.framework.camera.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/cccis/framework/camera/core/PhotoCaptureResultParams;", "", "zoomLevel", "", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "exposure", "", "params", "", "<init>", "(DLcom/cccis/framework/camera/core/FlashMode;ILjava/lang/String;)V", "getZoomLevel", "()D", "getFlashMode", "()Lcom/cccis/framework/camera/core/FlashMode;", "getExposure", "()I", "getParams", "()Ljava/lang/String;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCaptureResultParams {
    private final int exposure;
    private final FlashMode flashMode;
    private final String params;
    private final double zoomLevel;

    public PhotoCaptureResultParams(double d, FlashMode flashMode, int i, String str) {
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        this.zoomLevel = d;
        this.flashMode = flashMode;
        this.exposure = i;
        this.params = str;
    }

    public /* synthetic */ PhotoCaptureResultParams(double d, FlashMode flashMode, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, flashMode, i, (i2 & 8) != 0 ? null : str);
    }

    public final int getExposure() {
        return this.exposure;
    }

    public final FlashMode getFlashMode() {
        return this.flashMode;
    }

    public final String getParams() {
        return this.params;
    }

    public final double getZoomLevel() {
        return this.zoomLevel;
    }
}
