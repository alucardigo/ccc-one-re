package com.cccis.framework.camera.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/camera/core/TakePhotoError;", "Lcom/cccis/framework/camera/core/CameraError;", "errorCode", "", "<init>", "(I)V", "getErrorCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TakePhotoError extends CameraError {
    private final int errorCode;

    public static /* synthetic */ TakePhotoError copy$default(TakePhotoError takePhotoError, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = takePhotoError.errorCode;
        }
        return takePhotoError.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    public final TakePhotoError copy(int errorCode) {
        return new TakePhotoError(errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TakePhotoError) && this.errorCode == ((TakePhotoError) other).errorCode;
    }

    public int hashCode() {
        return Integer.hashCode(this.errorCode);
    }

    public String toString() {
        return "TakePhotoError(errorCode=" + this.errorCode + ")";
    }

    public TakePhotoError(int i) {
        super(null);
        this.errorCode = i;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
