package com.cccis.cccone.app.camera.fusionai;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/CameraPresentationError;", "", "throwable", "", "message", "", LinkHeader.Parameters.Title, "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getThrowable", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class CameraPresentationError {
    private final String message;
    private final Throwable throwable;
    private final String title;

    public static /* synthetic */ CameraPresentationError copy$default(CameraPresentationError cameraPresentationError, Throwable th, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            th = cameraPresentationError.throwable;
        }
        if ((i & 2) != 0) {
            str = cameraPresentationError.message;
        }
        if ((i & 4) != 0) {
            str2 = cameraPresentationError.title;
        }
        return cameraPresentationError.copy(th, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final CameraPresentationError copy(Throwable throwable, String message, String title) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        return new CameraPresentationError(throwable, message, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraPresentationError)) {
            return false;
        }
        CameraPresentationError cameraPresentationError = (CameraPresentationError) other;
        return Intrinsics.areEqual(this.throwable, cameraPresentationError.throwable) && Intrinsics.areEqual(this.message, cameraPresentationError.message) && Intrinsics.areEqual(this.title, cameraPresentationError.title);
    }

    public int hashCode() {
        return (((this.throwable.hashCode() * 31) + this.message.hashCode()) * 31) + this.title.hashCode();
    }

    public String toString() {
        return "CameraPresentationError(throwable=" + this.throwable + ", message=" + this.message + ", title=" + this.title + ")";
    }

    public CameraPresentationError(Throwable throwable, String message, String title) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        this.throwable = throwable;
        this.message = message;
        this.title = title;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }
}
