package com.google.android.gms.internal.firebase_ml;

import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzxd {
    public static final byte[] zzcmh;
    private static final ByteBuffer zzcmi;
    private static final zzwh zzcmj;
    static final Charset UTF_8 = Charset.forName(Key.STRING_CHARSET_NAME);
    private static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");

    public static int zzaf(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int zzaz(boolean z) {
        return z ? 1231 : 1237;
    }

    static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static boolean zzi(byte[] bArr) {
        return zzaaf.zzi(bArr);
    }

    public static String zzj(byte[] bArr) {
        return new String(bArr, UTF_8);
    }

    public static int hashCode(byte[] bArr) {
        int length = bArr.length;
        int iZza = zza(length, bArr, 0, length);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    static int zza(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static boolean zzf(zzyk zzykVar) {
        if (!(zzykVar instanceof zzvn)) {
            return false;
        }
        return false;
    }

    static Object zzc(Object obj, Object obj2) {
        return ((zzyk) obj).zzut().zza((zzyk) obj2).zzva();
    }

    static {
        byte[] bArr = new byte[0];
        zzcmh = bArr;
        zzcmi = ByteBuffer.wrap(bArr);
        zzcmj = zzwh.zza(bArr, 0, bArr.length, false);
    }
}
