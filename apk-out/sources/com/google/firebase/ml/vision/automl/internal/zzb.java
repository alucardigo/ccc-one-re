package com.google.firebase.ml.vision.automl.internal;

import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzod;
import com.google.android.gms.internal.firebase_ml.zzpx;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqg;
import com.google.android.gms.internal.firebase_ml.zzwz;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.internal.modeldownload.RemoteModelManagerInterface;
import com.google.firebase.ml.common.internal.modeldownload.zzn;
import com.google.firebase.ml.common.internal.modeldownload.zzv;
import com.google.firebase.ml.common.internal.modeldownload.zzw;
import com.google.firebase.ml.common.modeldownload.FirebaseModelDownloadConditions;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import com.google.firebase.ml.vision.automl.FirebaseAutoMLRemoteModel;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class zzb implements RemoteModelManagerInterface<FirebaseAutoMLRemoteModel> {
    private final zzqf zzbkb;
    private final zzqg zzbmd;

    public zzb(zzqf zzqfVar, zzqg zzqgVar) {
        this.zzbkb = zzqfVar;
        this.zzbmd = zzqgVar;
    }

    @Override // com.google.firebase.ml.common.internal.modeldownload.RemoteModelManagerInterface
    public Task<Set<FirebaseAutoMLRemoteModel>> getDownloadedModels() {
        return Tasks.forException(new FirebaseMLException("AutoML Remote model does not support listing downloaded models", 12));
    }

    @Override // com.google.firebase.ml.common.internal.modeldownload.RemoteModelManagerInterface
    public /* synthetic */ Task getLatestModelFile(FirebaseRemoteModel firebaseRemoteModel) {
        return Tasks.forException(new FirebaseMLException("Getting latest model file not supported for AutoML models.", 12));
    }

    @Override // com.google.firebase.ml.common.internal.modeldownload.RemoteModelManagerInterface
    public /* synthetic */ Task isModelDownloaded(FirebaseRemoteModel firebaseRemoteModel) {
        final FirebaseAutoMLRemoteModel firebaseAutoMLRemoteModel = (FirebaseAutoMLRemoteModel) firebaseRemoteModel;
        return zzpx.zzof().zza(new Callable(this, firebaseAutoMLRemoteModel) { // from class: com.google.firebase.ml.vision.automl.internal.zzc
            private final zzb zzbps;
            private final FirebaseAutoMLRemoteModel zzbpt;

            {
                this.zzbps = this;
                this.zzbpt = firebaseAutoMLRemoteModel;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zzbps.zza(this.zzbpt);
            }
        }).addOnCompleteListener(new OnCompleteListener(this) { // from class: com.google.firebase.ml.vision.automl.internal.zzf
            private final zzb zzbps;

            {
                this.zzbps = this;
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.zzbps.zzc(task);
            }
        });
    }

    @Override // com.google.firebase.ml.common.internal.modeldownload.RemoteModelManagerInterface
    public /* synthetic */ Task deleteDownloadedModel(FirebaseRemoteModel firebaseRemoteModel) {
        final FirebaseAutoMLRemoteModel firebaseAutoMLRemoteModel = (FirebaseAutoMLRemoteModel) firebaseRemoteModel;
        return Tasks.call(zzpx.zzoe(), new Callable(this, firebaseAutoMLRemoteModel) { // from class: com.google.firebase.ml.vision.automl.internal.zza
            private final zzb zzbps;
            private final FirebaseAutoMLRemoteModel zzbpt;

            {
                this.zzbps = this;
                this.zzbpt = firebaseAutoMLRemoteModel;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zzbps.zzb(this.zzbpt);
            }
        }).addOnCompleteListener(new OnCompleteListener(this) { // from class: com.google.firebase.ml.vision.automl.internal.zzd
            private final zzb zzbps;

            {
                this.zzbps = this;
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.zzbps.zzd(task);
            }
        });
    }

    @Override // com.google.firebase.ml.common.internal.modeldownload.RemoteModelManagerInterface
    public /* synthetic */ Task download(FirebaseRemoteModel firebaseRemoteModel, FirebaseModelDownloadConditions firebaseModelDownloadConditions) {
        FirebaseAutoMLRemoteModel firebaseAutoMLRemoteModel = (FirebaseAutoMLRemoteModel) firebaseRemoteModel;
        final zzv zzvVarZza = zzv.zza(this.zzbkb, firebaseAutoMLRemoteModel, new com.google.firebase.ml.common.internal.modeldownload.zzg(this.zzbkb), new zzw(this.zzbkb, firebaseAutoMLRemoteModel));
        zzvVarZza.zza(firebaseModelDownloadConditions);
        return Tasks.forResult(null).onSuccessTask(zzpx.zzoe(), new SuccessContinuation(zzvVarZza) { // from class: com.google.firebase.ml.vision.automl.internal.zze
            private final zzv zzbny;

            {
                this.zzbny = zzvVarZza;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.zzbny.zzpg();
            }
        });
    }

    final /* synthetic */ void zzc(Task task) {
        this.zzbmd.zza(zzns.zzad.zzma().zza((zzns.zzag) ((zzwz) zzns.zzag.zzmg().zzc(zzns.zzaj.zzb.AUTOML_IMAGE_LABELING).zzal(((Boolean) task.getResult()).booleanValue()).zzvb())), zzod.REMOTE_MODEL_IS_DOWNLOADED);
    }

    final /* synthetic */ Boolean zza(FirebaseAutoMLRemoteModel firebaseAutoMLRemoteModel) throws Exception {
        return Boolean.valueOf(zzv.zza(this.zzbkb, firebaseAutoMLRemoteModel, new com.google.firebase.ml.common.internal.modeldownload.zzg(this.zzbkb), new zzw(this.zzbkb, firebaseAutoMLRemoteModel)).zzpf());
    }

    final /* synthetic */ void zzd(Task task) {
        this.zzbmd.zza(zzns.zzad.zzma().zza((zzns.zzaa) ((zzwz) zzns.zzaa.zzlu().zza(zzns.zzaj.zzb.AUTOML_IMAGE_LABELING).zzy(task.isSuccessful()).zzvb())), zzod.REMOTE_MODEL_DELETE_ON_DEVICE);
    }

    final /* synthetic */ Void zzb(FirebaseAutoMLRemoteModel firebaseAutoMLRemoteModel) throws Exception {
        new com.google.firebase.ml.common.internal.modeldownload.zzi(this.zzbkb).zza(zzn.AUTOML, firebaseAutoMLRemoteModel.getModelName());
        return null;
    }
}
