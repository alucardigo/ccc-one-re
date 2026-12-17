package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraPreviewFrame;", "", "bitmap", "Landroid/graphics/Bitmap;", "jpegBytes", "", "<init>", "(Landroid/graphics/Bitmap;[B)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getJpegBytes", "()[B", "isReleased", "", "equals", "other", "hashCode", "", "release", "", "component1", "component2", "copy", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FusionAICameraPreviewFrame {
    public static final int $stable = 8;
    private final Bitmap bitmap;
    private volatile boolean isReleased;
    private final byte[] jpegBytes;

    public static /* synthetic */ FusionAICameraPreviewFrame copy$default(FusionAICameraPreviewFrame fusionAICameraPreviewFrame, Bitmap bitmap, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            bitmap = fusionAICameraPreviewFrame.bitmap;
        }
        if ((i & 2) != 0) {
            bArr = fusionAICameraPreviewFrame.jpegBytes;
        }
        return fusionAICameraPreviewFrame.copy(bitmap, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getJpegBytes() {
        return this.jpegBytes;
    }

    public final FusionAICameraPreviewFrame copy(Bitmap bitmap, byte[] jpegBytes) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new FusionAICameraPreviewFrame(bitmap, jpegBytes);
    }

    public String toString() {
        return "FusionAICameraPreviewFrame(bitmap=" + this.bitmap + ", jpegBytes=" + Arrays.toString(this.jpegBytes) + ")";
    }

    public FusionAICameraPreviewFrame(Bitmap bitmap, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.bitmap = bitmap;
        this.jpegBytes = bArr;
    }

    public /* synthetic */ FusionAICameraPreviewFrame(Bitmap bitmap, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, (i & 2) != 0 ? null : bArr);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final byte[] getJpegBytes() {
        return this.jpegBytes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.cccis.cccone.app.camera.fusionai.FusionAICameraPreviewFrame");
        FusionAICameraPreviewFrame fusionAICameraPreviewFrame = (FusionAICameraPreviewFrame) other;
        if (!Intrinsics.areEqual(this.bitmap, fusionAICameraPreviewFrame.bitmap)) {
            return false;
        }
        byte[] bArr = this.jpegBytes;
        if (bArr != null) {
            byte[] bArr2 = fusionAICameraPreviewFrame.jpegBytes;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (fusionAICameraPreviewFrame.jpegBytes != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.bitmap.hashCode() * 31;
        byte[] bArr = this.jpegBytes;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final void release() {
        synchronized (this) {
            if (this.isReleased) {
                return;
            }
            this.isReleased = true;
            Unit unit = Unit.INSTANCE;
            FusionAICameraViewKt.safeRecycle(this.bitmap);
        }
    }
}
