package com.google.android.gms.internal.firebase_ml;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.vision.text.TextBlock;
import com.google.android.gms.vision.text.TextRecognizer;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.vision.text.FirebaseVisionText;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzst implements zzpu<FirebaseVisionText, zzsf>, zzqp {
    static boolean zzbqs = true;
    private final Context zzbkt;
    private final zzqg zzbmd;
    private final zzry zzbqu = new zzry();
    private TextRecognizer zzbvb;

    zzst(zzqf zzqfVar) {
        Preconditions.checkNotNull(zzqfVar, "MlKitContext can not be null");
        this.zzbkt = zzqfVar.getApplicationContext();
        this.zzbmd = zzqg.zza(zzqfVar, 1);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final zzqp zzoc() {
        return this;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void zzol() {
        if (this.zzbvb == null) {
            this.zzbvb = new TextRecognizer.Builder(this.zzbkt).build();
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void release() {
        TextRecognizer textRecognizer = this.zzbvb;
        if (textRecognizer != null) {
            textRecognizer.release();
            this.zzbvb = null;
        }
        zzbqs = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final synchronized FirebaseVisionText zza(zzsf zzsfVar) throws FirebaseMLException {
        SparseArray<TextBlock> sparseArrayDetect;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TextRecognizer textRecognizer = this.zzbvb;
        if (textRecognizer == null) {
            zza(zzoc.UNKNOWN_ERROR, jElapsedRealtime, zzsfVar);
            throw new FirebaseMLException("Model source is unavailable. Please load the model resource first.", 13);
        }
        if (!textRecognizer.isOperational()) {
            zza(zzoc.MODEL_NOT_DOWNLOADED, jElapsedRealtime, zzsfVar);
            throw new FirebaseMLException("Waiting for the text recognition model to be downloaded. Please wait.", 14);
        }
        this.zzbqu.zzb(zzsfVar);
        sparseArrayDetect = this.zzbvb.detect(zzsfVar.zzbrv);
        zza(zzoc.NO_ERROR, jElapsedRealtime, zzsfVar);
        zzbqs = false;
        return new FirebaseVisionText(sparseArrayDetect);
    }

    private final void zza(final zzoc zzocVar, long j, final zzsf zzsfVar) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.zzbmd.zza(new zzqo(jElapsedRealtime, zzocVar, zzsfVar) { // from class: com.google.android.gms.internal.firebase_ml.zzsw
            private final long zzbvc;
            private final zzoc zzbvd;
            private final zzsf zzbve;

            {
                this.zzbvc = jElapsedRealtime;
                this.zzbvd = zzocVar;
                this.zzbve = zzsfVar;
            }

            @Override // com.google.android.gms.internal.firebase_ml.zzqo
            public final zzns.zzad.zza zzok() {
                long j2 = this.zzbvc;
                return zzns.zzad.zzma().zza((zzns.zzaz) ((zzwz) zzns.zzaz.zzns().zzg(zzns.zzaf.zzme().zzk(j2).zzk(this.zzbvd).zzah(zzst.zzbqs).zzai(true).zzaj(true)).zzm(zzsa.zzc(this.zzbve)).zzvb()));
            }
        }, zzod.ON_DEVICE_TEXT_DETECT);
        this.zzbmd.zza((zzns.zzi.zzb) ((zzwz) zzns.zzi.zzb.zzkt().zzh(zzocVar).zzv(zzbqs).zzg(zzsa.zzc(zzsfVar)).zzvb()), jElapsedRealtime, zzod.AGGREGATED_ON_DEVICE_TEXT_DETECTION, zzsv.zzboj);
    }
}
