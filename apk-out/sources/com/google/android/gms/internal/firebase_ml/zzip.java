package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzip {

    @Deprecated
    private final byte zzafv;
    protected final byte zzafw;
    private final int zzafx;
    private final int zzafy;
    protected final int zzafz;
    private final int zzaga;

    protected zzip(int i, int i2, int i3, int i4) {
        this(3, 4, i3, i4, (byte) 61);
    }

    abstract void zza(byte[] bArr, int i, int i2, zzio zzioVar);

    protected abstract boolean zza(byte b);

    private zzip(int i, int i2, int i3, int i4, byte b) {
        this.zzafv = (byte) 61;
        this.zzafx = 3;
        this.zzafy = 4;
        this.zzafz = (i3 <= 0 || i4 <= 0) ? 0 : (i3 / 4) << 2;
        this.zzaga = i4;
        this.zzafw = (byte) 61;
    }

    protected final byte[] zza(int i, zzio zzioVar) {
        if (zzioVar.buffer == null || zzioVar.buffer.length < zzioVar.pos + i) {
            if (zzioVar.buffer == null) {
                zzioVar.buffer = new byte[8192];
                zzioVar.pos = 0;
                zzioVar.zzafs = 0;
            } else {
                byte[] bArr = new byte[zzioVar.buffer.length << 1];
                System.arraycopy(zzioVar.buffer, 0, bArr, 0, zzioVar.buffer.length);
                zzioVar.buffer = bArr;
            }
            return zzioVar.buffer;
        }
        return zzioVar.buffer;
    }

    public final long zzc(byte[] bArr) {
        int length = bArr.length;
        int i = this.zzafx;
        long j = ((long) (((length + i) - 1) / i)) * ((long) this.zzafy);
        int i2 = this.zzafz;
        return i2 > 0 ? j + ((((((long) i2) + j) - 1) / ((long) i2)) * ((long) this.zzaga)) : j;
    }
}
