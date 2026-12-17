package com.google.firebase.ml.vision.label;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqh;
import com.google.android.gms.internal.firebase_ml.zzsj;
import com.google.android.gms.internal.firebase_ml.zzsl;
import com.google.android.gms.internal.firebase_ml.zzsp;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.vision.cloud.FirebaseVisionCloudDetectorOptions;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseVisionImageLabeler implements Closeable {
    public static final int CLOUD = 2;
    public static final int ON_DEVICE = 1;
    public static final int ON_DEVICE_AUTOML = 3;
    private static final Map<zzqh<FirebaseVisionOnDeviceImageLabelerOptions>, FirebaseVisionImageLabeler> zzbtr = new HashMap();
    private static final Map<zzqh<FirebaseVisionCloudImageLabelerOptions>, FirebaseVisionImageLabeler> zzbts = new HashMap();
    private static final Map<zzqh<FirebaseVisionOnDeviceAutoMLImageLabelerOptions>, FirebaseVisionImageLabeler> zzbtt = new HashMap();
    private final zzsj zzbtm;
    private final zzsl zzbtn;
    private final zzsp zzbto;
    private final FirebaseVisionCloudImageLabelerOptions zzbtp;
    private final int zzbtq;

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    @Retention(RetentionPolicy.CLASS)
    public @interface ImageLabelerType {
    }

    public static synchronized FirebaseVisionImageLabeler zza(zzqf zzqfVar, FirebaseVisionOnDeviceImageLabelerOptions firebaseVisionOnDeviceImageLabelerOptions) {
        FirebaseVisionImageLabeler firebaseVisionImageLabeler;
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        zzqh<FirebaseVisionOnDeviceImageLabelerOptions> zzqhVarZzj = zzqh.zzj(zzqfVar.getPersistenceKey(), firebaseVisionOnDeviceImageLabelerOptions);
        Map<zzqh<FirebaseVisionOnDeviceImageLabelerOptions>, FirebaseVisionImageLabeler> map = zzbtr;
        firebaseVisionImageLabeler = map.get(zzqhVarZzj);
        if (firebaseVisionImageLabeler == null) {
            FirebaseVisionImageLabeler firebaseVisionImageLabeler2 = new FirebaseVisionImageLabeler(new zzsl(zzqfVar, firebaseVisionOnDeviceImageLabelerOptions));
            map.put(zzqhVarZzj, firebaseVisionImageLabeler2);
            firebaseVisionImageLabeler = firebaseVisionImageLabeler2;
        }
        return firebaseVisionImageLabeler;
    }

    public static synchronized FirebaseVisionImageLabeler zza(zzqf zzqfVar, FirebaseVisionOnDeviceAutoMLImageLabelerOptions firebaseVisionOnDeviceAutoMLImageLabelerOptions) throws FirebaseMLException {
        FirebaseVisionImageLabeler firebaseVisionImageLabeler;
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        zzqh<FirebaseVisionOnDeviceAutoMLImageLabelerOptions> zzqhVarZzj = zzqh.zzj(zzqfVar.getPersistenceKey(), firebaseVisionOnDeviceAutoMLImageLabelerOptions);
        Map<zzqh<FirebaseVisionOnDeviceAutoMLImageLabelerOptions>, FirebaseVisionImageLabeler> map = zzbtt;
        firebaseVisionImageLabeler = map.get(zzqhVarZzj);
        if (firebaseVisionImageLabeler == null) {
            FirebaseVisionImageLabeler firebaseVisionImageLabeler2 = new FirebaseVisionImageLabeler(new zzsp(zzqfVar, firebaseVisionOnDeviceAutoMLImageLabelerOptions));
            map.put(zzqhVarZzj, firebaseVisionImageLabeler2);
            firebaseVisionImageLabeler = firebaseVisionImageLabeler2;
        }
        return firebaseVisionImageLabeler;
    }

    public static synchronized FirebaseVisionImageLabeler zza(zzqf zzqfVar, FirebaseVisionCloudImageLabelerOptions firebaseVisionCloudImageLabelerOptions) {
        FirebaseVisionImageLabeler firebaseVisionImageLabeler;
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        zzqh<FirebaseVisionCloudImageLabelerOptions> zzqhVarZzj = zzqh.zzj(zzqfVar.getPersistenceKey(), firebaseVisionCloudImageLabelerOptions);
        Map<zzqh<FirebaseVisionCloudImageLabelerOptions>, FirebaseVisionImageLabeler> map = zzbts;
        firebaseVisionImageLabeler = map.get(zzqhVarZzj);
        if (firebaseVisionImageLabeler == null) {
            FirebaseVisionCloudDetectorOptions.Builder maxResults = new FirebaseVisionCloudDetectorOptions.Builder().setMaxResults(20);
            if (firebaseVisionCloudImageLabelerOptions.isEnforceCertFingerprintMatch()) {
                maxResults.enforceCertFingerprintMatch();
            }
            firebaseVisionImageLabeler = new FirebaseVisionImageLabeler(new zzsj(zzqfVar, maxResults.build()), firebaseVisionCloudImageLabelerOptions);
            map.put(zzqhVarZzj, firebaseVisionImageLabeler);
        }
        return firebaseVisionImageLabeler;
    }

    public Task<List<FirebaseVisionImageLabel>> processImage(FirebaseVisionImage firebaseVisionImage) {
        Preconditions.checkState((this.zzbtn == null && this.zzbtm == null && this.zzbto == null) ? false : true, "One of on-device, cloud, or on-device AutoML image labeler should be set.");
        zzsl zzslVar = this.zzbtn;
        if (zzslVar != null) {
            return zzslVar.detectInImage(firebaseVisionImage);
        }
        zzsp zzspVar = this.zzbto;
        if (zzspVar != null) {
            return zzspVar.detectInImage(firebaseVisionImage);
        }
        return this.zzbtm.detectInImage(firebaseVisionImage).continueWith(new zzb(this));
    }

    public int getImageLabelerType() {
        return this.zzbtq;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        zzsl zzslVar = this.zzbtn;
        if (zzslVar != null) {
            zzslVar.close();
        }
        zzsj zzsjVar = this.zzbtm;
        if (zzsjVar != null) {
            zzsjVar.close();
        }
        zzsp zzspVar = this.zzbto;
        if (zzspVar != null) {
            zzspVar.close();
        }
    }

    private FirebaseVisionImageLabeler(zzsl zzslVar) {
        this(zzslVar, null, null, null);
    }

    private FirebaseVisionImageLabeler(zzsj zzsjVar, FirebaseVisionCloudImageLabelerOptions firebaseVisionCloudImageLabelerOptions) {
        this(null, zzsjVar, null, firebaseVisionCloudImageLabelerOptions);
    }

    private FirebaseVisionImageLabeler(zzsp zzspVar) {
        this(null, null, zzspVar, null);
    }

    private FirebaseVisionImageLabeler(zzsl zzslVar, zzsj zzsjVar, zzsp zzspVar, FirebaseVisionCloudImageLabelerOptions firebaseVisionCloudImageLabelerOptions) {
        Preconditions.checkArgument((zzslVar == null && zzsjVar == null && zzspVar == null) ? false : true, "One of on-device, cloud or on-device AutoML image labeler should be set.");
        this.zzbtn = zzslVar;
        this.zzbtm = zzsjVar;
        this.zzbtp = firebaseVisionCloudImageLabelerOptions;
        this.zzbto = zzspVar;
        if (zzsjVar != null) {
            this.zzbtq = 2;
        } else if (zzslVar != null) {
            this.zzbtq = 1;
        } else {
            this.zzbtq = 3;
        }
    }
}
