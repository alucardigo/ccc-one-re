package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzmo extends zzmr {
    private final /* synthetic */ zzmp zzakg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzmo(zzmp zzmpVar, zzmm zzmmVar, CharSequence charSequence) {
        super(zzmmVar, charSequence);
        this.zzakg = zzmpVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmr
    final int zzao(int i) {
        return i + 1;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzmr
    final int zzan(int i) {
        return this.zzakg.zzakh.zza(this.zzaki, i);
    }
}
