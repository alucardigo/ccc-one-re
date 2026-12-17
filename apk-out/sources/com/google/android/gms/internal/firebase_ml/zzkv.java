package com.google.android.gms.internal.firebase_ml;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzkv extends zzhy {

    @zzjg
    private zzkp boundingPoly;

    @zzjg
    private Float confidence;

    @zzjg
    private String description;

    @zzjg
    private String locale;

    @zzjg
    private List<zzlc> locations;

    @zzjg
    private String mid;

    @zzjg
    private List<Object> properties;

    @zzjg
    private Float score;

    @zzjg
    private Float topicality;

    public final zzkp zziq() {
        return this.boundingPoly;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<zzlc> getLocations() {
        return this.locations;
    }

    public final String getMid() {
        return this.mid;
    }

    public final Float zzir() {
        return this.score;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy
    /* JADX INFO: renamed from: zza */
    public final /* synthetic */ zzhy zzb(String str, Object obj) {
        return (zzkv) zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy
    /* JADX INFO: renamed from: zzfc */
    public final /* synthetic */ zzhy clone() {
        return (zzkv) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzfd */
    public final /* synthetic */ zzjf clone() {
        return (zzkv) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf
    public final /* synthetic */ zzjf zzb(String str, Object obj) {
        return (zzkv) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf, java.util.AbstractMap
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return (zzkv) super.clone();
    }
}
