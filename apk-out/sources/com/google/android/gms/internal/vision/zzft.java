package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzft {
    int zzsl;
    int zzsm;
    private int zzsn;
    zzfy zzso;
    private boolean zzsp;

    static zzft zza(byte[] bArr, int i, int i2, boolean z) {
        zzfv zzfvVar = new zzfv(bArr, 0, i2, false);
        try {
            zzfvVar.zzat(i2);
            return zzfvVar;
        } catch (zzhc e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int zzav(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long zzr(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public abstract double readDouble() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract String readString() throws IOException;

    public abstract void zzar(int i) throws zzhc;

    public abstract boolean zzas(int i) throws IOException;

    public abstract int zzat(int i) throws zzhc;

    public abstract void zzau(int i);

    public abstract boolean zzdt() throws IOException;

    public abstract long zzdw() throws IOException;

    public abstract long zzdx() throws IOException;

    public abstract int zzdy() throws IOException;

    public abstract long zzdz() throws IOException;

    public abstract int zzea() throws IOException;

    public abstract boolean zzeb() throws IOException;

    public abstract String zzec() throws IOException;

    public abstract zzfh zzed() throws IOException;

    public abstract int zzee() throws IOException;

    public abstract int zzef() throws IOException;

    public abstract int zzeg() throws IOException;

    public abstract long zzeh() throws IOException;

    public abstract int zzei() throws IOException;

    public abstract long zzej() throws IOException;

    public abstract int zzex() throws IOException;

    abstract long zzey() throws IOException;

    public abstract int zzez();

    private zzft() {
        this.zzsm = 100;
        this.zzsn = Integer.MAX_VALUE;
        this.zzsp = false;
    }
}
