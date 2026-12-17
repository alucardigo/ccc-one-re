package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import com.google.firebase.ml.vision.text.FirebaseVisionText;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsu extends zzrz<FirebaseVisionText> implements Closeable {
    private static final Map<String, zzsu> zzbim = new HashMap();

    public static synchronized zzsu zzc(zzqf zzqfVar) {
        zzsu zzsuVar;
        Preconditions.checkNotNull(zzqfVar, "MlKitContext can not be null.");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        Map<String, zzsu> map = zzbim;
        zzsuVar = map.get(zzqfVar.getPersistenceKey());
        if (zzsuVar == null) {
            zzsuVar = new zzsu(zzqfVar);
            map.put(zzqfVar.getPersistenceKey(), zzsuVar);
        }
        return zzsuVar;
    }

    private zzsu(zzqf zzqfVar) {
        super(zzqfVar, new zzst(zzqfVar));
        zzqg.zza(zzqfVar, 1).zza(zzns.zzad.zzma().zza(zzns.zzaz.zznt()), zzod.ON_DEVICE_TEXT_CREATE);
    }

    public final Task<FirebaseVisionText> processImage(FirebaseVisionImage firebaseVisionImage) {
        return super.zza(firebaseVisionImage, false, true);
    }
}
