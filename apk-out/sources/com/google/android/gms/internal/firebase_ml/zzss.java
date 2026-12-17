package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import com.google.firebase.ml.vision.text.FirebaseVisionCloudTextRecognizerOptions;
import com.google.firebase.ml.vision.text.FirebaseVisionText;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzss extends zzrr<FirebaseVisionText> {
    private static final Map<zzqh<FirebaseVisionCloudTextRecognizerOptions>, zzss> zzbim = new HashMap();
    private final FirebaseVisionCloudTextRecognizerOptions zzbva;

    public static synchronized zzss zza(zzqf zzqfVar, FirebaseVisionCloudTextRecognizerOptions firebaseVisionCloudTextRecognizerOptions) {
        zzss zzssVar;
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        Preconditions.checkNotNull(firebaseVisionCloudTextRecognizerOptions, "Options must not be null");
        zzqh<FirebaseVisionCloudTextRecognizerOptions> zzqhVarZzj = zzqh.zzj(zzqfVar.getPersistenceKey(), firebaseVisionCloudTextRecognizerOptions);
        Map<zzqh<FirebaseVisionCloudTextRecognizerOptions>, zzss> map = zzbim;
        zzssVar = map.get(zzqhVarZzj);
        if (zzssVar == null) {
            zzssVar = new zzss(zzqfVar, firebaseVisionCloudTextRecognizerOptions);
            map.put(zzqhVarZzj, zzssVar);
        }
        return zzssVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final int zzqk() {
        return 1024;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final int zzql() {
        return 768;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private zzss(zzqf zzqfVar, FirebaseVisionCloudTextRecognizerOptions firebaseVisionCloudTextRecognizerOptions) {
        String str;
        if (firebaseVisionCloudTextRecognizerOptions.getModelType() == 1) {
            str = "TEXT_DETECTION";
        } else {
            str = "DOCUMENT_TEXT_DETECTION";
        }
        super(zzqfVar, str, new zzkz(), firebaseVisionCloudTextRecognizerOptions.isEnforceCertFingerprintMatch());
        this.zzbva = firebaseVisionCloudTextRecognizerOptions;
        zzqg.zza(zzqfVar, 1).zza(zzns.zzad.zzma(), firebaseVisionCloudTextRecognizerOptions.getModelType() == 2 ? zzod.CLOUD_DOCUMENT_TEXT_CREATE : zzod.CLOUD_TEXT_CREATE);
    }

    public final Task<FirebaseVisionText> processImage(FirebaseVisionImage firebaseVisionImage) {
        zzod zzodVar = zzod.CLOUD_TEXT_DETECT;
        if (this.zzbva.getModelType() == 2) {
            zzodVar = zzod.CLOUD_DOCUMENT_TEXT_DETECT;
        }
        zzqg.zza(this.zzbkb, 1).zza(zzns.zzad.zzma(), zzodVar);
        return super.zza(firebaseVisionImage);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final /* synthetic */ FirebaseVisionText zza(zzkl zzklVar, float f) {
        return zzsy.zzb(zzklVar.zzii(), 1.0f / f);
    }
}
