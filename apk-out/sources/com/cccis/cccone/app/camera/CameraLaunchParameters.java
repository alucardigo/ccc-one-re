package com.cccis.cccone.app.camera;

import com.cccis.framework.camera.CameraActivityKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/app/camera/CameraLaunchParameters;", "", "isMultiShot", "", "maxPhotos", "", CameraActivityKt.EXTRA_DISPLAY_THUMBNAILS, "imageLabel", "", "workfileId", "", "captureContext", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "<init>", "(ZIZLjava/lang/String;JLcom/cccis/cccone/app/camera/IPhotoCaptureContext;)V", "()Z", "getMaxPhotos", "()I", "getShouldDisplayThumbnails", "getImageLabel", "()Ljava/lang/String;", "getWorkfileId", "()J", "getCaptureContext", "()Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraLaunchParameters {
    public static final int $stable = 8;
    private final IPhotoCaptureContext captureContext;
    private final String imageLabel;
    private final boolean isMultiShot;
    private final int maxPhotos;
    private final boolean shouldDisplayThumbnails;
    private final long workfileId;

    public CameraLaunchParameters(boolean z, int i, boolean z2, String str, long j, IPhotoCaptureContext captureContext) {
        Intrinsics.checkNotNullParameter(captureContext, "captureContext");
        this.isMultiShot = z;
        this.maxPhotos = i;
        this.shouldDisplayThumbnails = z2;
        this.imageLabel = str;
        this.workfileId = j;
        this.captureContext = captureContext;
    }

    /* JADX INFO: renamed from: isMultiShot, reason: from getter */
    public final boolean getIsMultiShot() {
        return this.isMultiShot;
    }

    public final int getMaxPhotos() {
        return this.maxPhotos;
    }

    public final boolean getShouldDisplayThumbnails() {
        return this.shouldDisplayThumbnails;
    }

    public final String getImageLabel() {
        return this.imageLabel;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final IPhotoCaptureContext getCaptureContext() {
        return this.captureContext;
    }
}
