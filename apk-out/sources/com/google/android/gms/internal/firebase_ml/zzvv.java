package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzvv implements Serializable, Iterable<Byte> {
    public static final zzvv zzchp = new zzwf(zzxd.zzcmh);
    private static final zzwb zzchq;
    private static final Comparator<zzvv> zzchr;
    private int zzamb = 0;

    zzvv() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzb(byte b) {
        return b & 255;
    }

    public abstract boolean equals(Object obj);

    public abstract int size();

    abstract void zza(zzvs zzvsVar) throws IOException;

    protected abstract int zzb(int i, int i2, int i3);

    protected abstract String zzb(Charset charset);

    protected abstract void zzb(byte[] bArr, int i, int i2, int i3);

    protected abstract int zzc(int i, int i2, int i3);

    public abstract byte zzcw(int i);

    abstract byte zzcx(int i);

    public abstract zzvv zzf(int i, int i2);

    public abstract boolean zztq();

    protected abstract int zztr();

    protected abstract boolean zzts();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzto, reason: merged with bridge method [inline-methods] */
    public zzwa iterator() {
        return new zzvu(this);
    }

    public static zzvv zzc(byte[] bArr, int i, int i2) {
        zzd(i, i + i2, bArr.length);
        return new zzwf(zzchq.zzd(bArr, i, i2));
    }

    public static zzvv zzcj(String str) {
        return new zzwf(str.getBytes(zzxd.UTF_8));
    }

    public static zzvv zzb(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            zzvv zzvvVarZzc = i == 0 ? null : zzc(bArr, 0, i);
            if (zzvvVarZzc == null) {
                break;
            }
            arrayList.add(zzvvVarZzc);
            iMin = Math.min(iMin << 1, 8192);
        }
        int size = arrayList.size();
        if (size == 0) {
            return zzchp;
        }
        return zza(arrayList.iterator(), size);
    }

    private static zzvv zza(Iterator<zzvv> it, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i)));
        }
        if (i == 1) {
            return it.next();
        }
        int i2 = i >>> 1;
        zzvv zzvvVarZza = zza(it, i2);
        zzvv zzvvVarZza2 = zza(it, i - i2);
        if (Integer.MAX_VALUE - zzvvVarZza.size() < zzvvVarZza2.size()) {
            int size = zzvvVarZza.size();
            int size2 = zzvvVarZza2.size();
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append(Marker.ANY_NON_NULL_MARKER);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        return zzza.zza(zzvvVarZza, zzvvVarZza2);
    }

    @Deprecated
    public final void zza(byte[] bArr, int i, int i2, int i3) {
        zzd(0, i3, size());
        zzd(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zzb(bArr, 0, i2, i3);
        }
    }

    public final String zztp() {
        return size() == 0 ? "" : zzb(zzxd.UTF_8);
    }

    public final int hashCode() {
        int iZzc = this.zzamb;
        if (iZzc == 0) {
            int size = size();
            iZzc = zzc(size, 0, size);
            if (iZzc == 0) {
                iZzc = 1;
            }
            this.zzamb = iZzc;
        }
        return iZzc;
    }

    static zzwd zzcy(int i) {
        return new zzwd(i, null);
    }

    protected final int zztt() {
        return this.zzamb;
    }

    static void zzg(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder(22);
                sb.append("Index < 0: ");
                sb.append(i);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Index > length: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
    }

    static int zzd(int i, int i2, int i3) {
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
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), size() <= 50 ? zzzs.zzh(this) : String.valueOf(zzzs.zzh(zzf(0, 47))).concat("..."));
    }

    static {
        zzvu zzvuVar = null;
        zzchq = zzvo.zztj() ? new zzwe(zzvuVar) : new zzvz(zzvuVar);
        zzchr = new zzvx();
    }
}
