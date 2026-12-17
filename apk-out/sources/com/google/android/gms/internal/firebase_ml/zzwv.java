package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final /* synthetic */ class zzwv {
    static final /* synthetic */ int[] zzcit;
    static final /* synthetic */ int[] zzciu;

    static {
        int[] iArr = new int[zzxm.values().length];
        zzciu = iArr;
        try {
            iArr[zzxm.BYTE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zzciu[zzxm.MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zzciu[zzxm.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[zzwy.values().length];
        zzcit = iArr2;
        try {
            iArr2[zzwy.MAP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            zzcit[zzwy.VECTOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            zzcit[zzwy.SCALAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
