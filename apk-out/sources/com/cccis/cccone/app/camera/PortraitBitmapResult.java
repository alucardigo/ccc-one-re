package com.cccis.cccone.app.camera;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraOverlayUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/app/camera/PortraitBitmapResult;", "", "bitmap", "Landroid/graphics/Bitmap;", "wasRotated", "", "<init>", "(Landroid/graphics/Bitmap;Z)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getWasRotated", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PortraitBitmapResult {
    public static final int $stable = 8;
    private final Bitmap bitmap;
    private final boolean wasRotated;

    public static /* synthetic */ PortraitBitmapResult copy$default(PortraitBitmapResult portraitBitmapResult, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            bitmap = portraitBitmapResult.bitmap;
        }
        if ((i & 2) != 0) {
            z = portraitBitmapResult.wasRotated;
        }
        return portraitBitmapResult.copy(bitmap, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWasRotated() {
        return this.wasRotated;
    }

    public final PortraitBitmapResult copy(Bitmap bitmap, boolean wasRotated) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new PortraitBitmapResult(bitmap, wasRotated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortraitBitmapResult)) {
            return false;
        }
        PortraitBitmapResult portraitBitmapResult = (PortraitBitmapResult) other;
        return Intrinsics.areEqual(this.bitmap, portraitBitmapResult.bitmap) && this.wasRotated == portraitBitmapResult.wasRotated;
    }

    public int hashCode() {
        return (this.bitmap.hashCode() * 31) + Boolean.hashCode(this.wasRotated);
    }

    public String toString() {
        return "PortraitBitmapResult(bitmap=" + this.bitmap + ", wasRotated=" + this.wasRotated + ")";
    }

    public PortraitBitmapResult(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.wasRotated = z;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final boolean getWasRotated() {
        return this.wasRotated;
    }
}
