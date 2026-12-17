package com.cccis.framework.camera.core;

import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/camera/core/TakePhotoResult;", "", ContentType.Image.TYPE, "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/camera/core/CameraError;", "captureResultParams", "Lcom/cccis/framework/camera/core/PhotoCaptureResultParams;", "<init>", "([BLcom/cccis/framework/camera/core/CameraError;Lcom/cccis/framework/camera/core/PhotoCaptureResultParams;)V", "getImage", "()[B", "getError", "()Lcom/cccis/framework/camera/core/CameraError;", "getCaptureResultParams", "()Lcom/cccis/framework/camera/core/PhotoCaptureResultParams;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakePhotoResult {
    private final PhotoCaptureResultParams captureResultParams;
    private final CameraError error;
    private final byte[] image;

    public TakePhotoResult() {
        this(null, null, null, 7, null);
    }

    public TakePhotoResult(byte[] bArr, CameraError cameraError, PhotoCaptureResultParams photoCaptureResultParams) {
        this.image = bArr;
        this.error = cameraError;
        this.captureResultParams = photoCaptureResultParams;
    }

    public /* synthetic */ TakePhotoResult(byte[] bArr, CameraError cameraError, PhotoCaptureResultParams photoCaptureResultParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bArr, (i & 2) != 0 ? null : cameraError, (i & 4) != 0 ? null : photoCaptureResultParams);
    }

    public final PhotoCaptureResultParams getCaptureResultParams() {
        return this.captureResultParams;
    }

    public final CameraError getError() {
        return this.error;
    }

    public final byte[] getImage() {
        return this.image;
    }
}
