package com.google.android.gms.internal.firebase_ml;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhu extends FilterInputStream {
    private long zzaee;
    private final /* synthetic */ zzhr zzaef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhu(zzhr zzhrVar, InputStream inputStream) {
        super(inputStream);
        this.zzaef = zzhrVar;
        this.zzaee = 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.in.read(bArr, i, i2);
        if (i3 == -1) {
            zzgs();
            return i3;
        }
        this.zzaee += (long) i3;
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = this.in.read();
        if (i == -1) {
            zzgs();
            return i;
        }
        this.zzaee++;
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = this.in.skip(j);
        this.zzaee += jSkip;
        return jSkip;
    }

    private final void zzgs() throws IOException {
        long contentLength = this.zzaef.getContentLength();
        if (contentLength == -1) {
            return;
        }
        long j = this.zzaee;
        if (j == 0 || j >= contentLength) {
            return;
        }
        long j2 = this.zzaee;
        StringBuilder sb = new StringBuilder(102);
        sb.append("Connection closed prematurely: bytesRead = ");
        sb.append(j2);
        sb.append(", Content-Length = ");
        sb.append(contentLength);
        throw new IOException(sb.toString());
    }
}
