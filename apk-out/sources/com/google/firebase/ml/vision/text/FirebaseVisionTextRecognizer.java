package com.google.firebase.ml.vision.text;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzss;
import com.google.android.gms.internal.firebase_ml.zzsu;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseVisionTextRecognizer implements Closeable {
    public static final int CLOUD = 2;
    public static final int ON_DEVICE = 1;
    private static final Map<zzsu, FirebaseVisionTextRecognizer> zzbtr = new HashMap();
    private static final Map<zzss, FirebaseVisionTextRecognizer> zzbts = new HashMap();
    private final zzsu zzbux;
    private final zzss zzbuy;
    private final int zzbuz;

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    @Retention(RetentionPolicy.CLASS)
    public @interface RecognizerType {
    }

    public static synchronized FirebaseVisionTextRecognizer zza(zzqf zzqfVar, FirebaseVisionCloudTextRecognizerOptions firebaseVisionCloudTextRecognizerOptions, boolean z) {
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        if (!z) {
            Preconditions.checkNotNull(firebaseVisionCloudTextRecognizerOptions, "Options must not be null");
        }
        if (z) {
            zzsu zzsuVarZzc = zzsu.zzc(zzqfVar);
            Map<zzsu, FirebaseVisionTextRecognizer> map = zzbtr;
            FirebaseVisionTextRecognizer firebaseVisionTextRecognizer = map.get(zzsuVarZzc);
            if (firebaseVisionTextRecognizer == null) {
                firebaseVisionTextRecognizer = new FirebaseVisionTextRecognizer(zzsuVarZzc, null, 1);
                map.put(zzsuVarZzc, firebaseVisionTextRecognizer);
            }
            return firebaseVisionTextRecognizer;
        }
        zzss zzssVarZza = zzss.zza(zzqfVar, firebaseVisionCloudTextRecognizerOptions);
        Map<zzss, FirebaseVisionTextRecognizer> map2 = zzbts;
        FirebaseVisionTextRecognizer firebaseVisionTextRecognizer2 = map2.get(zzssVarZza);
        if (firebaseVisionTextRecognizer2 == null) {
            firebaseVisionTextRecognizer2 = new FirebaseVisionTextRecognizer(null, zzssVarZza, 2);
            map2.put(zzssVarZza, firebaseVisionTextRecognizer2);
        }
        return firebaseVisionTextRecognizer2;
    }

    private FirebaseVisionTextRecognizer(zzsu zzsuVar, zzss zzssVar, int i) {
        this.zzbuz = i;
        this.zzbux = zzsuVar;
        this.zzbuy = zzssVar;
    }

    public Task<FirebaseVisionText> processImage(FirebaseVisionImage firebaseVisionImage) {
        Preconditions.checkArgument((this.zzbux == null && this.zzbuy == null) ? false : true, "Either on-device or cloud text recognizer should be enabled.");
        zzsu zzsuVar = this.zzbux;
        if (zzsuVar != null) {
            return zzsuVar.processImage(firebaseVisionImage);
        }
        return this.zzbuy.processImage(firebaseVisionImage);
    }

    public int getRecognizerType() {
        return this.zzbuz;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        zzsu zzsuVar = this.zzbux;
        if (zzsuVar != null) {
            zzsuVar.close();
        }
        zzss zzssVar = this.zzbuy;
        if (zzssVar != null) {
            zzssVar.close();
        }
    }
}
