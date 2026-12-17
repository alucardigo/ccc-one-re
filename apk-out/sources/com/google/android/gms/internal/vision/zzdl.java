package com.google.android.gms.internal.vision;

import java.util.Arrays;
import java.util.Map;
import kotlin.UShort;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzdl<K, V> extends zzdg<K, V> {
    private static final zzdg<Object, Object> zzmd = new zzdl(null, new Object[0], 0);
    private final transient int size;
    private final transient Object[] zzmb;
    private final transient Object zzme;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int[]] */
    static <K, V> zzdl<K, V> zza(int i, Object[] objArr) {
        int iHighestOneBit;
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        zzct.zzd(4, objArr.length >> 1);
        int iMax = Math.max(4, 2);
        int i5 = 0;
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (((double) iHighestOneBit) * 0.7d < iMax) {
                iHighestOneBit <<= 1;
            }
        } else {
            zzct.checkArgument(iMax < 1073741824, "collection too large");
            iHighestOneBit = 1073741824;
        }
        int i6 = iHighestOneBit - 1;
        if (iHighestOneBit <= 128) {
            bArr = new byte[iHighestOneBit];
            Arrays.fill(bArr, (byte) -1);
            while (i5 < 4) {
                int i7 = i5 * 2;
                Object obj = objArr[i7];
                Object obj2 = objArr[i7 ^ 1];
                zzda.zza(obj, obj2);
                int iZzs = zzdd.zzs(obj.hashCode());
                while (true) {
                    i4 = iZzs & i6;
                    int i8 = bArr[i4] & 255;
                    if (i8 == 255) {
                        break;
                    }
                    if (objArr[i8].equals(obj)) {
                        throw zza(obj, obj2, objArr, i8);
                    }
                    iZzs = i4 + 1;
                }
                bArr[i4] = (byte) i7;
                i5++;
            }
        } else if (iHighestOneBit <= 32768) {
            bArr = new short[iHighestOneBit];
            Arrays.fill(bArr, (short) -1);
            while (i5 < 4) {
                int i9 = i5 * 2;
                Object obj3 = objArr[i9];
                Object obj4 = objArr[i9 ^ 1];
                zzda.zza(obj3, obj4);
                int iZzs2 = zzdd.zzs(obj3.hashCode());
                while (true) {
                    i3 = iZzs2 & i6;
                    int i10 = bArr[i3] & UShort.MAX_VALUE;
                    if (i10 == 65535) {
                        break;
                    }
                    if (objArr[i10].equals(obj3)) {
                        throw zza(obj3, obj4, objArr, i10);
                    }
                    iZzs2 = i3 + 1;
                }
                bArr[i3] = (short) i9;
                i5++;
            }
        } else {
            bArr = new int[iHighestOneBit];
            Arrays.fill((int[]) bArr, -1);
            while (i5 < 4) {
                int i11 = i5 * 2;
                Object obj5 = objArr[i11];
                Object obj6 = objArr[i11 ^ 1];
                zzda.zza(obj5, obj6);
                int iZzs3 = zzdd.zzs(obj5.hashCode());
                while (true) {
                    i2 = iZzs3 & i6;
                    char c = bArr[i2];
                    if (c == -1) {
                        break;
                    }
                    if (objArr[c].equals(obj5)) {
                        throw zza(obj5, obj6, objArr, c);
                    }
                    iZzs3 = i2 + 1;
                }
                bArr[i2] = i11;
                i5++;
            }
        }
        return new zzdl<>(bArr, objArr, 4);
    }

    private static IllegalArgumentException zza(Object obj, Object obj2, Object[] objArr, int i) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i]);
        String strValueOf4 = String.valueOf(objArr[i ^ 1]);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 39 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length());
        sb.append("Multiple entries with same key: ");
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        sb.append(" and ");
        sb.append(strValueOf3);
        sb.append("=");
        sb.append(strValueOf4);
        return new IllegalArgumentException(sb.toString());
    }

    private zzdl(Object obj, Object[] objArr, int i) {
        this.zzme = obj;
        this.zzmb = objArr;
        this.size = i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.vision.zzdg, java.util.Map
    @NullableDecl
    public final V get(@NullableDecl Object obj) {
        Object obj2 = this.zzme;
        Object[] objArr = this.zzmb;
        int i = this.size;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iZzs = zzdd.zzs(obj.hashCode());
            while (true) {
                int i2 = iZzs & length;
                int i3 = bArr[i2] & 255;
                if (i3 == 255) {
                    return null;
                }
                if (objArr[i3].equals(obj)) {
                    return (V) objArr[i3 ^ 1];
                }
                iZzs = i2 + 1;
            }
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iZzs2 = zzdd.zzs(obj.hashCode());
            while (true) {
                int i4 = iZzs2 & length2;
                int i5 = sArr[i4] & UShort.MAX_VALUE;
                if (i5 == 65535) {
                    return null;
                }
                if (objArr[i5].equals(obj)) {
                    return (V) objArr[i5 ^ 1];
                }
                iZzs2 = i4 + 1;
            }
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iZzs3 = zzdd.zzs(obj.hashCode());
            while (true) {
                int i6 = iZzs3 & length3;
                int i7 = iArr[i6];
                if (i7 == -1) {
                    return null;
                }
                if (objArr[i7].equals(obj)) {
                    return (V) objArr[i7 ^ 1];
                }
                iZzs3 = i6 + 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzdg
    final zzdj<Map.Entry<K, V>> zzce() {
        return new zzdk(this, this.zzmb, 0, this.size);
    }

    @Override // com.google.android.gms.internal.vision.zzdg
    final zzdj<K> zzcf() {
        return new zzdm(this, new zzdp(this.zzmb, 0, this.size));
    }

    @Override // com.google.android.gms.internal.vision.zzdg
    final zzdc<V> zzcg() {
        return new zzdp(this.zzmb, 1, this.size);
    }
}
