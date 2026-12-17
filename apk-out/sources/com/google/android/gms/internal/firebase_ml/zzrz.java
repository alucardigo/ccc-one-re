package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.vision.Frame;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class zzrz<TDetectionResult> implements Closeable {
    private final zzqb zzbnm;
    private final zzpu<TDetectionResult, zzsf> zzbsf;

    protected zzrz(zzqf zzqfVar, zzpu<TDetectionResult, zzsf> zzpuVar) {
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Persistence key must not be null");
        this.zzbsf = zzpuVar;
        zzqb zzqbVarZza = zzqb.zza(zzqfVar);
        this.zzbnm = zzqbVarZza;
        zzqbVarZza.zza(zzpuVar);
    }

    protected final Task<TDetectionResult> zza(FirebaseVisionImage firebaseVisionImage, boolean z, boolean z2) {
        Preconditions.checkNotNull(firebaseVisionImage, "FirebaseVisionImage can not be null");
        Frame frameZza = firebaseVisionImage.zza(z, z2);
        if (frameZza.getMetadata().getWidth() >= 32 && frameZza.getMetadata().getHeight() >= 32) {
            return this.zzbnm.zza((zzpu<T, zzsf>) this.zzbsf, new zzsf(firebaseVisionImage, frameZza));
        }
        return Tasks.forException(new FirebaseMLException("Image width and height should be at least 32!", 3));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.zzbnm.zzb(this.zzbsf);
    }
}
