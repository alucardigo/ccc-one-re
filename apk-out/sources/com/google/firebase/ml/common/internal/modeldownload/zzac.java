package com.google.firebase.ml.common.internal.modeldownload;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
final /* synthetic */ class zzac {
    static final /* synthetic */ int[] zzbkv;

    static {
        int[] iArr = new int[zzn.values().length];
        zzbkv = iArr;
        try {
            iArr[zzn.AUTOML.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zzbkv[zzn.TRANSLATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zzbkv[zzn.BASE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zzbkv[zzn.CUSTOM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
