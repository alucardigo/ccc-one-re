package com.google.android.gms.internal.firebase_ml;

import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.vision.Frame;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.internal.modeldownload.zzn;
import com.google.firebase.ml.common.internal.modeldownload.zzt;
import com.google.firebase.ml.vision.automl.FirebaseAutoMLLocalModel;
import com.google.firebase.ml.vision.automl.FirebaseAutoMLRemoteModel;
import com.google.firebase.ml.vision.automl.internal.IOnDeviceAutoMLImageLabeler;
import com.google.firebase.ml.vision.automl.internal.OnDeviceAutoMLImageLabelerOptionsParcel;
import com.google.firebase.ml.vision.automl.internal.zzg;
import com.google.firebase.ml.vision.automl.internal.zzj;
import com.google.firebase.ml.vision.automl.internal.zzl;
import com.google.firebase.ml.vision.label.FirebaseVisionImageLabel;
import com.google.firebase.ml.vision.label.FirebaseVisionOnDeviceAutoMLImageLabelerOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzso implements zzpu<List<FirebaseVisionImageLabel>, zzsf>, zzqp {
    private static final AtomicBoolean zzbob = new AtomicBoolean(true);
    private final zzqf zzbkb;
    private final zzqg zzbmd;
    private final AtomicBoolean zzboe = new AtomicBoolean(false);
    private final FirebaseAutoMLLocalModel zzboy;
    private final FirebaseAutoMLRemoteModel zzbpo;
    private final FirebaseVisionOnDeviceAutoMLImageLabelerOptions zzbtz;
    private IOnDeviceAutoMLImageLabeler zzbua;

    zzso(zzqf zzqfVar, FirebaseVisionOnDeviceAutoMLImageLabelerOptions firebaseVisionOnDeviceAutoMLImageLabelerOptions) {
        this.zzbkb = zzqfVar;
        this.zzbtz = firebaseVisionOnDeviceAutoMLImageLabelerOptions;
        this.zzbmd = zzqg.zza(zzqfVar, 5);
        this.zzbpo = firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqu();
        this.zzboy = firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqt();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final zzqp zzoc() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final synchronized List<FirebaseVisionImageLabel> zza(zzsf zzsfVar) throws FirebaseMLException {
        Preconditions.checkNotNull(zzsfVar, "Mobile vision input can not be null");
        Preconditions.checkNotNull(zzsfVar.zzbrv, "Input frame can not be null");
        boolean z = this.zzboe.get();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzbua == null) {
            zza(zzoc.UNKNOWN_ERROR, jElapsedRealtime, z, zzsfVar);
            Log.e("ODAutoMLImgLabelerTask", "On device AutoML Image Labeler is not initialized.");
            throw new FirebaseMLException("Image labeler not initialized.", 13);
        }
        if (zzsfVar.zzbrv.getBitmap() == null) {
            Log.e("ODAutoMLImgLabelerTask", "No image data found.");
            throw new FirebaseMLException("No image data found.", 3);
        }
        try {
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(zzsfVar.zzbrv.getBitmap());
            IOnDeviceAutoMLImageLabeler iOnDeviceAutoMLImageLabeler = this.zzbua;
            Frame.Metadata metadata = zzsfVar.zzbrv.getMetadata();
            zzl[] zzlVarArrZza = iOnDeviceAutoMLImageLabeler.zza(iObjectWrapperWrap, new zzsb(metadata.getWidth(), metadata.getHeight(), metadata.getId(), metadata.getTimestampMillis(), metadata.getRotation()));
            zza(zzoc.NO_ERROR, jElapsedRealtime, z, zzsfVar);
            if (zzlVarArrZza == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            for (zzl zzlVar : zzlVarArrZza) {
                arrayList.add(FirebaseVisionImageLabel.zza(zzlVar));
            }
            zzbob.set(false);
            return arrayList;
        } catch (RemoteException e) {
            zza(zzoc.UNKNOWN_ERROR, jElapsedRealtime, z, zzsfVar);
            Log.e("ODAutoMLImgLabelerTask", "Error calling on device auto ml inference.", e);
            throw new FirebaseMLException("Cannot run on device automl image labeler.", 13, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void zzol() throws FirebaseMLException {
        String filePath;
        try {
            try {
                if (this.zzbua == null) {
                    zzg zzgVarAsInterface = zzj.asInterface(DynamiteModule.load(this.zzbkb.getApplicationContext(), DynamiteModule.PREFER_LOCAL, "com.google.firebase.ml.vision.dynamite.automl").instantiate("com.google.firebase.ml.vision.automl.OnDeviceAutoMLImageLabelerCreator"));
                    if (zzgVarAsInterface == null) {
                        Log.e("ODAutoMLImgLabelerTask", "Error when creating on device AutoML Image Labeler creator.");
                        throw new FirebaseMLException("Can not create on device AutoML Image Labeler.", 14);
                    }
                    IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(this.zzbkb);
                    FirebaseVisionOnDeviceAutoMLImageLabelerOptions firebaseVisionOnDeviceAutoMLImageLabelerOptions = this.zzbtz;
                    String assetFilePath = null;
                    String modelName = firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqu() != null ? firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqu().getModelName() : null;
                    if (firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqt() == null) {
                        filePath = null;
                    } else if (firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqt().getAssetFilePath() != null) {
                        filePath = null;
                        assetFilePath = firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqt().getAssetFilePath();
                    } else if (firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqt().getFilePath() != null) {
                        filePath = firebaseVisionOnDeviceAutoMLImageLabelerOptions.zzqt().getFilePath();
                    } else {
                        filePath = null;
                    }
                    this.zzbua = zzgVarAsInterface.newOnDeviceAutoMLImageLabeler(iObjectWrapperWrap, new OnDeviceAutoMLImageLabelerOptionsParcel(firebaseVisionOnDeviceAutoMLImageLabelerOptions.getConfidenceThreshold(), modelName, assetFilePath, filePath));
                }
                try {
                    this.zzbua.zzol();
                    this.zzboe.set(this.zzbua.zzou());
                } catch (RemoteException e) {
                    Log.e("ODAutoMLImgLabelerTask", "Error while loading the AutoML image labeling model.", e);
                    throw new FirebaseMLException("Cannot load the AutoML image labeling model.", 14, e);
                }
            } catch (RemoteException e2) {
                Log.e("ODAutoMLImgLabelerTask", "Error when creating on device AutoML Image Labeler.", e2);
                throw new FirebaseMLException("Can not create on device AutoML Image Labeler.", 14, e2);
            } catch (DynamiteModule.LoadingException e3) {
                Log.e("ODAutoMLImgLabelerTask", "Error when loading automl module.", e3);
                throw new FirebaseMLException("Cannot load automl module. Please add dependency firebase-ml-vision-automl.", 14);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final void release() {
        try {
            IOnDeviceAutoMLImageLabeler iOnDeviceAutoMLImageLabeler = this.zzbua;
            if (iOnDeviceAutoMLImageLabeler != null) {
                iOnDeviceAutoMLImageLabeler.close();
            }
            zzbob.set(true);
        } catch (RemoteException e) {
            Log.e("ODAutoMLImgLabelerTask", "Error closing on device AutoML Image Labeler", e);
        }
    }

    private final void zza(final zzoc zzocVar, long j, final boolean z, final zzsf zzsfVar) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.zzbmd.zza(new zzqo(this, jElapsedRealtime, zzocVar, zzsfVar, z) { // from class: com.google.android.gms.internal.firebase_ml.zzsr
            private final long zzbok;
            private final zzoc zzbol;
            private final zzsf zzbty;
            private final zzso zzbub;
            private final boolean zzbuc;

            {
                this.zzbub = this;
                this.zzbok = jElapsedRealtime;
                this.zzbol = zzocVar;
                this.zzbty = zzsfVar;
                this.zzbuc = z;
            }

            @Override // com.google.android.gms.internal.firebase_ml.zzqo
            public final zzns.zzad.zza zzok() {
                return this.zzbub.zza(this.zzbok, this.zzbol, this.zzbty, this.zzbuc);
            }
        }, zzod.AUTOML_IMAGE_LABELING_RUN);
        this.zzbmd.zza((zzns.zza.zzb) ((zzwz) zzns.zza.zzb.zzjx().zza(zzocVar).zzm(zzbob.get()).zza(zzsa.zzc(zzsfVar)).zzvb()), jElapsedRealtime, zzod.AGGREGATED_AUTO_ML_IMAGE_LABELING_INFERENCE, zzsq.zzboj);
    }

    final /* synthetic */ zzns.zzad.zza zza(long j, zzoc zzocVar, zzsf zzsfVar, boolean z) {
        FirebaseAutoMLRemoteModel firebaseAutoMLRemoteModel;
        zzns.zzk.zza zzaVarZzh = zzns.zzk.zzkx().zza(zzns.zzaf.zzme().zzk(j).zzk(zzocVar).zzah(zzbob.get()).zzai(true).zzaj(true)).zzh(zzsa.zzc(zzsfVar));
        if (z && (firebaseAutoMLRemoteModel = this.zzbpo) != null) {
            zzaVarZzh.zza(zzt.zza(firebaseAutoMLRemoteModel, zzn.AUTOML));
        } else {
            FirebaseAutoMLLocalModel firebaseAutoMLLocalModel = this.zzboy;
            if (firebaseAutoMLLocalModel != null) {
                zzaVarZzh.zza(firebaseAutoMLLocalModel.zza(zzn.AUTOML));
            }
        }
        return zzns.zzad.zzma().zza(zzaVarZzh);
    }
}
