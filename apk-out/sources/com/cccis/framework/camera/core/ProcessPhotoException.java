package com.cccis.framework.camera.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/framework/camera/core/ProcessPhotoException;", "Lcom/cccis/framework/camera/core/CameraError;", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getEx", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProcessPhotoException extends CameraError {
    private final Exception ex;

    public static /* synthetic */ ProcessPhotoException copy$default(ProcessPhotoException processPhotoException, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            exc = processPhotoException.ex;
        }
        return processPhotoException.copy(exc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Exception getEx() {
        return this.ex;
    }

    public final ProcessPhotoException copy(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        return new ProcessPhotoException(ex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProcessPhotoException) && Intrinsics.areEqual(this.ex, ((ProcessPhotoException) other).ex);
    }

    public int hashCode() {
        return this.ex.hashCode();
    }

    public String toString() {
        return "ProcessPhotoException(ex=" + this.ex + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessPhotoException(Exception ex) {
        super(null);
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.ex = ex;
    }

    public final Exception getEx() {
        return this.ex;
    }
}
