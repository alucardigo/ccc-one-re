package com.google.firebase.ml.vision.document;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzkl;
import com.google.android.gms.internal.firebase_ml.zzkz;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzod;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqg;
import com.google.android.gms.internal.firebase_ml.zzqh;
import com.google.android.gms.internal.firebase_ml.zzrr;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseVisionDocumentTextRecognizer extends zzrr<FirebaseVisionDocumentText> {
    private static final Map<zzqh<FirebaseVisionCloudDocumentRecognizerOptions>, FirebaseVisionDocumentTextRecognizer> zzbim = new HashMap();

    public static synchronized FirebaseVisionDocumentTextRecognizer zza(zzqf zzqfVar, FirebaseVisionCloudDocumentRecognizerOptions firebaseVisionCloudDocumentRecognizerOptions) {
        FirebaseVisionDocumentTextRecognizer firebaseVisionDocumentTextRecognizer;
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        Preconditions.checkNotNull(firebaseVisionCloudDocumentRecognizerOptions, "Options must not be null");
        zzqh<FirebaseVisionCloudDocumentRecognizerOptions> zzqhVarZzj = zzqh.zzj(zzqfVar.getPersistenceKey(), firebaseVisionCloudDocumentRecognizerOptions);
        Map<zzqh<FirebaseVisionCloudDocumentRecognizerOptions>, FirebaseVisionDocumentTextRecognizer> map = zzbim;
        firebaseVisionDocumentTextRecognizer = map.get(zzqhVarZzj);
        if (firebaseVisionDocumentTextRecognizer == null) {
            zzkz zzkzVar = new zzkz();
            zzkzVar.zzd(firebaseVisionCloudDocumentRecognizerOptions.getHintedLanguages());
            FirebaseVisionDocumentTextRecognizer firebaseVisionDocumentTextRecognizer2 = new FirebaseVisionDocumentTextRecognizer(zzqfVar, zzkzVar, firebaseVisionCloudDocumentRecognizerOptions.isEnforceCertFingerprintMatch());
            map.put(zzqhVarZzj, firebaseVisionDocumentTextRecognizer2);
            firebaseVisionDocumentTextRecognizer = firebaseVisionDocumentTextRecognizer2;
        }
        return firebaseVisionDocumentTextRecognizer;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final int zzqk() {
        return 1024;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final int zzql() {
        return 768;
    }

    private FirebaseVisionDocumentTextRecognizer(zzqf zzqfVar, zzkz zzkzVar, boolean z) {
        super(zzqfVar, "DOCUMENT_TEXT_DETECTION", zzkzVar, z);
        zzqg.zza(zzqfVar, 1).zza(zzns.zzad.zzma(), zzod.CLOUD_DOCUMENT_TEXT_CREATE);
    }

    public Task<FirebaseVisionDocumentText> processImage(FirebaseVisionImage firebaseVisionImage) {
        zzqg.zza(this.zzbkb, 1).zza(zzns.zzad.zzma(), zzod.CLOUD_DOCUMENT_TEXT_DETECT);
        return super.zza(firebaseVisionImage);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final /* synthetic */ FirebaseVisionDocumentText zza(zzkl zzklVar, float f) {
        return FirebaseVisionDocumentText.zza(zzklVar.zzii(), 1.0f / f);
    }
}
