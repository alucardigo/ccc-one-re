package com.google.firebase.ml.vision.label;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzkv;
import com.google.android.gms.internal.firebase_ml.zzms;
import com.google.android.gms.internal.firebase_ml.zzrq;
import com.google.android.gms.vision.label.ImageLabel;
import com.google.firebase.ml.vision.automl.internal.zzl;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseVisionImageLabel {
    private final String text;
    private final String zzbpu;
    private final float zzbpv;

    public FirebaseVisionImageLabel(ImageLabel imageLabel) {
        this(imageLabel.getLabel(), imageLabel.getConfidence(), imageLabel.getMid());
    }

    @Nullable
    public static FirebaseVisionImageLabel zza(@Nullable zzkv zzkvVar) {
        if (zzkvVar == null) {
            return null;
        }
        return new FirebaseVisionImageLabel(zzkvVar.getDescription(), zzrq.zza(zzkvVar.zzir()), zzkvVar.getMid());
    }

    public static FirebaseVisionImageLabel zza(zzl zzlVar) {
        Preconditions.checkNotNull(zzlVar, "Returned image label parcel can not be null");
        return new FirebaseVisionImageLabel(zzlVar.text, zzlVar.zzbpv, zzlVar.zzbpu);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0012 A[PHI: r1
  0x0012: PHI (r1v4 float) = (r1v2 float), (r1v3 float) binds: [B:3:0x0010, B:6:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    private FirebaseVisionImageLabel(@Nullable String str, float f, @Nullable String str2) {
        this.text = zzms.zzbb(str);
        this.zzbpu = str2;
        float f2 = 0.0f;
        if (Float.compare(f, 0.0f) >= 0) {
            f2 = 1.0f;
            f = Float.compare(f, 1.0f) > 0 ? f2 : f;
        }
        this.zzbpv = f;
    }

    @Nullable
    public String getEntityId() {
        return this.zzbpu;
    }

    public String getText() {
        return this.text;
    }

    public float getConfidence() {
        return this.zzbpv;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FirebaseVisionImageLabel)) {
            return false;
        }
        FirebaseVisionImageLabel firebaseVisionImageLabel = (FirebaseVisionImageLabel) obj;
        return Objects.equal(this.zzbpu, firebaseVisionImageLabel.getEntityId()) && Objects.equal(this.text, firebaseVisionImageLabel.getText()) && Float.compare(this.zzbpv, firebaseVisionImageLabel.getConfidence()) == 0;
    }

    public int hashCode() {
        return Objects.hashCode(this.zzbpu, this.text, Float.valueOf(this.zzbpv));
    }
}
