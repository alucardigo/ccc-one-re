package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzfh implements Serializable, Iterable<Byte> {
    public static final zzfh zzsd = new zzfr(zzgt.zzxi);
    private static final zzfn zzse;
    private static final Comparator<zzfh> zzsf;
    private int zzmm = 0;

    zzfh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zza(byte b) {
        return b & 255;
    }

    public abstract boolean equals(Object obj);

    public abstract int size();

    protected abstract String zza(Charset charset);

    abstract void zza(zzfi zzfiVar) throws IOException;

    protected abstract void zza(byte[] bArr, int i, int i2, int i3);

    public abstract byte zzao(int i);

    abstract byte zzap(int i);

    protected abstract int zzb(int i, int i2, int i3);

    public abstract boolean zzes();

    public abstract zzfh zzf(int i, int i2);

    public static zzfh zza(byte[] bArr, int i, int i2) {
        zzc(i, i + i2, bArr.length);
        return new zzfr(zzse.zzd(bArr, i, i2));
    }

    static zzfh zzd(byte[] bArr) {
        return new zzfr(bArr);
    }

    static zzfh zzb(byte[] bArr, int i, int i2) {
        return new zzfo(bArr, i, i2);
    }

    public static zzfh zzw(String str) {
        return new zzfr(str.getBytes(zzgt.UTF_8));
    }

    public final String zzer() {
        return size() == 0 ? "" : zza(zzgt.UTF_8);
    }

    public final int hashCode() {
        int iZzb = this.zzmm;
        if (iZzb == 0) {
            int size = size();
            iZzb = zzb(size, 0, size);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzmm = iZzb;
        }
        return iZzb;
    }

    static zzfp zzaq(int i) {
        return new zzfp(i, null);
    }

    protected final int zzet() {
        return this.zzmm;
    }

    static int zzc(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), size() <= 50 ? zzjf.zzd(this) : String.valueOf(zzjf.zzd(zzf(0, 47))).concat("..."));
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzfk(this);
    }

    static {
        zzfk zzfkVar = null;
        zzse = zzfa.zzdr() ? new zzfu(zzfkVar) : new zzfl(zzfkVar);
        zzsf = new zzfj();
    }
}
