package com.google.android.gms.internal.firebase_ml;

import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.vision.cloud.FirebaseVisionCloudDetectorOptions;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzrr<ResultType> implements Closeable {
    private final zzkz imageContext;
    protected final zzqf zzbkb;
    private final zzqb zzbnm;
    private final zzru zzbrb;
    private final zzku zzbrc;

    protected zzrr(zzqf zzqfVar, String str, FirebaseVisionCloudDetectorOptions firebaseVisionCloudDetectorOptions) {
        this(zzqfVar, new zzku().zza(Integer.valueOf(firebaseVisionCloudDetectorOptions.getMaxResults())).zzay(str).zzax(zzrq.zzbv(firebaseVisionCloudDetectorOptions.getModelType())), (zzkz) null, firebaseVisionCloudDetectorOptions.isEnforceCertFingerprintMatch());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    protected abstract ResultType zza(zzkl zzklVar, float f);

    protected abstract int zzqk();

    protected abstract int zzql();

    protected zzrr(zzqf zzqfVar, String str, zzkz zzkzVar, boolean z) {
        this(zzqfVar, new zzku().zzay(str).zzax(zzrq.zzbv(1)), (zzkz) Preconditions.checkNotNull(zzkzVar, "ImageContext must not be null"), z);
    }

    private zzrr(zzqf zzqfVar, zzku zzkuVar, zzkz zzkzVar, boolean z) {
        Preconditions.checkNotNull(zzqfVar, "MlKitContext must not be null");
        Preconditions.checkNotNull(zzqfVar.getPersistenceKey(), "Firebase app name must not be null");
        this.zzbrc = (zzku) Preconditions.checkNotNull(zzkuVar);
        this.zzbnm = zzqb.zza(zzqfVar);
        this.zzbrb = new zzru(this, zzqfVar.zzoh(), z);
        this.zzbkb = zzqfVar;
        this.imageContext = zzkzVar;
    }

    public final Task<ResultType> zza(FirebaseVisionImage firebaseVisionImage) {
        Preconditions.checkNotNull(firebaseVisionImage, "Input image can not be null");
        Pair<byte[], Float> pairZze = firebaseVisionImage.zze(zzqk(), zzql());
        if (pairZze.first == null) {
            return Tasks.forException(new FirebaseMLException("Can not convert the image format", 3));
        }
        return this.zzbnm.zza(this.zzbrb, new zzrs((byte[]) pairZze.first, ((Float) pairZze.second).floatValue(), Collections.singletonList(this.zzbrc), this.imageContext));
    }
}
