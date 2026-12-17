package com.cccis.framework.camera.core;

import android.hardware.camera2.CaptureFailure;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/camera/core/PhotoCaptureFailed;", "Lcom/cccis/framework/camera/core/CameraError;", "innerError", "Landroid/hardware/camera2/CaptureFailure;", "<init>", "(Landroid/hardware/camera2/CaptureFailure;)V", "getInnerError", "()Landroid/hardware/camera2/CaptureFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoCaptureFailed extends CameraError {
    private final CaptureFailure innerError;

    public static /* synthetic */ PhotoCaptureFailed copy$default(PhotoCaptureFailed photoCaptureFailed, CaptureFailure captureFailure, int i, Object obj) {
        if ((i & 1) != 0) {
            captureFailure = photoCaptureFailed.innerError;
        }
        return photoCaptureFailed.copy(captureFailure);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CaptureFailure getInnerError() {
        return this.innerError;
    }

    public final PhotoCaptureFailed copy(CaptureFailure innerError) {
        return new PhotoCaptureFailed(innerError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhotoCaptureFailed) && Intrinsics.areEqual(this.innerError, ((PhotoCaptureFailed) other).innerError);
    }

    public int hashCode() {
        CaptureFailure captureFailure = this.innerError;
        if (captureFailure == null) {
            return 0;
        }
        return captureFailure.hashCode();
    }

    public String toString() {
        return "PhotoCaptureFailed(innerError=" + this.innerError + ")";
    }

    public PhotoCaptureFailed(CaptureFailure captureFailure) {
        super(null);
        this.innerError = captureFailure;
    }

    public final CaptureFailure getInnerError() {
        return this.innerError;
    }
}
