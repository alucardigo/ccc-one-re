package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwd {
    private final byte[] buffer;
    private final zzwi zzchu;

    private zzwd(int i) {
        byte[] bArr = new byte[i];
        this.buffer = bArr;
        this.zzchu = zzwi.zzg(bArr);
    }

    public final zzvv zztv() {
        this.zzchu.zztz();
        return new zzwf(this.buffer);
    }

    public final zzwi zztw() {
        return this.zzchu;
    }

    /* synthetic */ zzwd(int i, zzvu zzvuVar) {
        this(i);
    }
}
