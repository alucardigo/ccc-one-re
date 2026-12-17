package com.cccis.cccone.app.camera.fusionai;

import kotlin.Metadata;

/* JADX INFO: compiled from: FusionAICameraFrameHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FrameScratch;", "", "<init>", "()V", "y", "", "u", "v", "px", "", "yBytes", "n", "", "uBytes", "vBytes", "pixels", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class FrameScratch {
    private byte[] y = new byte[0];
    private byte[] u = new byte[0];
    private byte[] v = new byte[0];
    private int[] px = new int[0];

    public final byte[] yBytes(int n) {
        byte[] bArr = this.y;
        if (bArr.length >= n) {
            return bArr;
        }
        byte[] bArr2 = new byte[n];
        this.y = bArr2;
        return bArr2;
    }

    public final byte[] uBytes(int n) {
        byte[] bArr = this.u;
        if (bArr.length >= n) {
            return bArr;
        }
        byte[] bArr2 = new byte[n];
        this.u = bArr2;
        return bArr2;
    }

    public final byte[] vBytes(int n) {
        byte[] bArr = this.v;
        if (bArr.length >= n) {
            return bArr;
        }
        byte[] bArr2 = new byte[n];
        this.v = bArr2;
        return bArr2;
    }

    public final int[] pixels(int n) {
        int[] iArr = this.px;
        if (iArr.length >= n) {
            return iArr;
        }
        int[] iArr2 = new int[n];
        this.px = iArr2;
        return iArr2;
    }
}
