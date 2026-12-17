package com.google.android.gms.internal.firebase_ml;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzkl extends zzhy {

    @zzjg
    private zzkw context;

    @zzjg
    private zzko cropHintsAnnotation;

    @zzjg
    private zzli error;

    @zzjg
    private List<Object> faceAnnotations;

    @zzjg
    private zzlk fullTextAnnotation;

    @zzjg
    private zzky imagePropertiesAnnotation;

    @zzjg
    private List<zzkv> labelAnnotations;

    @zzjg
    private List<zzkv> landmarkAnnotations;

    @zzjg
    private List<Object> localizedObjectAnnotations;

    @zzjg
    private List<zzkv> logoAnnotations;

    @zzjg
    private zzlg productSearchResults;

    @zzjg
    private zzlj safeSearchAnnotation;

    @zzjg
    private List<zzkv> textAnnotations;

    @zzjg
    private zzlp webDetection;

    public final zzlk zzii() {
        return this.fullTextAnnotation;
    }

    public final List<zzkv> zzij() {
        return this.labelAnnotations;
    }

    public final List<zzkv> zzik() {
        return this.landmarkAnnotations;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy
    /* JADX INFO: renamed from: zza */
    public final /* synthetic */ zzhy zzb(String str, Object obj) {
        return (zzkl) zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy
    /* JADX INFO: renamed from: zzfc */
    public final /* synthetic */ zzhy clone() {
        return (zzkl) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzfd */
    public final /* synthetic */ zzjf clone() {
        return (zzkl) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf
    public final /* synthetic */ zzjf zzb(String str, Object obj) {
        return (zzkl) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhy, com.google.android.gms.internal.firebase_ml.zzjf, java.util.AbstractMap
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return (zzkl) super.clone();
    }
}
