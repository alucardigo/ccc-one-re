package com.google.android.gms.internal.firebase_ml;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzkm extends zzhy {

    @zzjg
    private String blockType;

    @zzjg
    private zzkp boundingBox;

    @zzjg
    private Float confidence;

    @zzjg
    private List<zzle> paragraphs;

    @zzjg
    private zzln property;

    public final zzkp zzil() {
        return this.boundingBox;
    }

    public final Float getConfidence() {
        return this.confidence;
    }

    public final List<zzle> getParagraphs() {
        return this.paragraphs;
    }

    public final zzln zzim() {
        return this.property;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy
    /* JADX INFO: renamed from: zza */
    public final /* synthetic */ zzhy zzb(String str, Object obj) {
        return (zzkm) zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy
    /* JADX INFO: renamed from: zzfc */
    public final /* synthetic */ zzhy clone() {
        return (zzkm) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzfd */
    public final /* synthetic */ zzjf clone() {
        return (zzkm) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf
    public final /* synthetic */ zzjf zzb(String str, Object obj) {
        return (zzkm) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf, java.util.AbstractMap
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return (zzkm) super.clone();
    }
}
