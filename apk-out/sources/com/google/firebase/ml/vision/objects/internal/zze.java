package com.google.firebase.ml.vision.objects.internal;

import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.firebase_ml.zzmw;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.android.gms.internal.firebase_ml.zzod;
import com.google.android.gms.internal.firebase_ml.zzpu;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqg;
import com.google.android.gms.internal.firebase_ml.zzqo;
import com.google.android.gms.internal.firebase_ml.zzqp;
import com.google.android.gms.internal.firebase_ml.zzsa;
import com.google.android.gms.internal.firebase_ml.zzsb;
import com.google.android.gms.internal.firebase_ml.zzsf;
import com.google.android.gms.internal.firebase_ml.zzwz;
import com.google.android.gms.vision.Frame;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.vision.objects.FirebaseVisionObject;
import com.google.firebase.ml.vision.objects.FirebaseVisionObjectDetectorOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public final class zze implements zzpu<List<FirebaseVisionObject>, zzsf>, zzqp {
    private static final AtomicBoolean zzbob = new AtomicBoolean(true);
    private final zzqf zzbkb;
    private final zzqg zzbmd;
    private final FirebaseVisionObjectDetectorOptions zzbuj;
    private long zzbuk = -1;
    private final zzns.zzas zzbul;
    private IObjectDetector zzbum;

    public zze(zzqf zzqfVar, FirebaseVisionObjectDetectorOptions firebaseVisionObjectDetectorOptions) {
        zzns.zzas.zza zzaVar;
        Preconditions.checkNotNull(zzqfVar, "Context can not be null");
        Preconditions.checkNotNull(firebaseVisionObjectDetectorOptions, "FirebaseVisionObjectDetectorOptions can not be null");
        this.zzbuj = firebaseVisionObjectDetectorOptions;
        this.zzbkb = zzqfVar;
        zzqg zzqgVarZza = zzqg.zza(zzqfVar, 1);
        this.zzbmd = zzqgVarZza;
        zzns.zzas.zzb zzbVarZznh = zzns.zzas.zznh();
        int iZzqw = firebaseVisionObjectDetectorOptions.zzqw();
        if (iZzqw == 1) {
            zzaVar = zzns.zzas.zza.STREAM;
        } else if (iZzqw != 2) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unexpected detector mode: ");
            sb.append(iZzqw);
            Log.e("ObjectDetectorTask", sb.toString());
            zzaVar = zzns.zzas.zza.MODE_UNSPECIFIED;
        } else {
            zzaVar = zzns.zzas.zza.SINGLE_IMAGE;
        }
        zzns.zzas zzasVar = (zzns.zzas) ((zzwz) zzbVarZznh.zzb(zzaVar).zzao(firebaseVisionObjectDetectorOptions.zzqy()).zzap(firebaseVisionObjectDetectorOptions.zzqx()).zzvb());
        this.zzbul = zzasVar;
        zzqgVarZza.zza(zzns.zzad.zzma().zza(zzns.zzar.zznf().zzc(zzasVar).zzm(zzoc.NO_ERROR)), zzod.ON_DEVICE_OBJECT_CREATE);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final zzqp zzoc() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final synchronized List<FirebaseVisionObject> zza(zzsf zzsfVar) throws FirebaseMLException {
        Preconditions.checkNotNull(zzsfVar, "Mobile vision input can not bu null");
        Preconditions.checkNotNull(zzsfVar.zzbsk, "Input image can not be null");
        Preconditions.checkNotNull(zzsfVar.zzbrv, "Input frame can not be null");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (this.zzbum == null) {
                Log.e("ObjectDetectorTask", "Object detector is not initialized.");
                return zzmw.zzji();
            }
            if (this.zzbuj.zzqw() == 1) {
                long j = this.zzbuk;
                if (j > 0 && jElapsedRealtime - j > 300) {
                    Log.w("ObjectDetectorTask", "Object detector pipeline is reset.");
                    zzra();
                }
            }
            this.zzbuk = jElapsedRealtime;
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(zzsfVar.zzbrv);
            IObjectDetector iObjectDetector = this.zzbum;
            Frame.Metadata metadata = zzsfVar.zzbrv.getMetadata();
            zzj[] zzjVarArrZzc = iObjectDetector.zzc(iObjectWrapperWrap, new zzsb(metadata.getWidth(), metadata.getHeight(), metadata.getId(), metadata.getTimestampMillis(), metadata.getRotation()));
            ArrayList arrayList = new ArrayList();
            for (zzj zzjVar : zzjVarArrZzc) {
                arrayList.add(new FirebaseVisionObject(zzjVar));
            }
            zza(zzoc.NO_ERROR, zzsfVar, arrayList, jElapsedRealtime);
            zzbob.set(false);
            return arrayList;
        } catch (RemoteException e) {
            Log.e("ObjectDetectorTask", "Error calling object detector inference", e);
            zza(zzoc.UNKNOWN_ERROR, zzsfVar, zzmw.zzji(), jElapsedRealtime);
            throw new FirebaseMLException("Cannot run object detector.", 14);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void zzol() throws FirebaseMLException {
        try {
            if (this.zzbum == null) {
                zzc zzcVarZzqz = zzqz();
                if (zzcVarZzqz == null) {
                    Log.e("ObjectDetectorTask", "Error when creating object detector creator");
                    zzp(zzoc.UNKNOWN_ERROR);
                    throw new FirebaseMLException("Cannot load object detector module.", 14);
                }
                IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(this.zzbkb.getApplicationContext());
                FirebaseVisionObjectDetectorOptions firebaseVisionObjectDetectorOptions = this.zzbuj;
                this.zzbum = zzcVarZzqz.newObjectDetector(iObjectWrapperWrap, new ObjectDetectorOptionsParcel(firebaseVisionObjectDetectorOptions.zzqw(), firebaseVisionObjectDetectorOptions.zzqy(), firebaseVisionObjectDetectorOptions.zzqx()));
                zzp(zzoc.NO_ERROR);
            }
            this.zzbum.start();
        } catch (RemoteException e) {
            Log.e("ObjectDetectorTask", "Error when creating object detector");
            zzp(zzoc.UNKNOWN_ERROR);
            throw new FirebaseMLException("Can not create ObjectDetector", 14, e);
        }
    }

    private final zzc zzqz() throws FirebaseMLException {
        try {
            return zzb.asInterface(DynamiteModule.load(this.zzbkb.getApplicationContext(), DynamiteModule.PREFER_LOCAL, "com.google.firebase.ml.vision.dynamite.objects").instantiate("com.google.firebase.ml.vision.objects.ObjectDetectorCreator"));
        } catch (DynamiteModule.LoadingException e) {
            Log.e("ObjectDetectorTask", "Error when loading object detector module");
            throw new FirebaseMLException("Cannot load object detector module.", 14, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0017 A[Catch: all -> 0x0009, RemoteException -> 0x001b, TRY_LEAVE, TryCatch #1 {RemoteException -> 0x001b, blocks: (B:11:0x0013, B:13:0x0017), top: B:24:0x0013, outer: #0 }] */
    private final synchronized void zzra() {
        IObjectDetector iObjectDetector;
        try {
            IObjectDetector iObjectDetector2 = this.zzbum;
            if (iObjectDetector2 != null) {
                iObjectDetector2.stop();
                try {
                    iObjectDetector = this.zzbum;
                    if (iObjectDetector != null) {
                        iObjectDetector.start();
                    }
                } catch (RemoteException e) {
                    Log.e("ObjectDetectorTask", "Error calling object detector restart", e);
                }
                zzbob.set(true);
            } else {
                iObjectDetector = this.zzbum;
                if (iObjectDetector != null) {
                    iObjectDetector.start();
                }
                zzbob.set(true);
            }
        } catch (RemoteException e2) {
            Log.e("ObjectDetectorTask", "Error calling object detector stop", e2);
        }
        throw th;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void release() {
        try {
            IObjectDetector iObjectDetector = this.zzbum;
            if (iObjectDetector != null) {
                iObjectDetector.stop();
            }
            zzbob.set(true);
            this.zzbmd.zza(zzns.zzad.zzma(), zzod.ON_DEVICE_OBJECT_CLOSE);
        } catch (RemoteException e) {
            Log.e("ObjectDetectorTask", "Error calling object detector stop", e);
        }
    }

    private final void zzp(zzoc zzocVar) {
        this.zzbmd.zza(zzns.zzad.zzma().zza(zzns.zzau.zznl().zze(this.zzbul).zzn(zzocVar)), zzod.ON_DEVICE_OBJECT_LOAD);
    }

    private final void zza(final zzoc zzocVar, final zzsf zzsfVar, final List<FirebaseVisionObject> list, long j) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.zzbmd.zza(new zzqo(this, list, jElapsedRealtime, zzocVar, zzsfVar) { // from class: com.google.firebase.ml.vision.objects.internal.zzh
            private final long zzboh;
            private final zze zzbun;
            private final List zzbuo;
            private final zzoc zzbup;
            private final zzsf zzbuq;

            {
                this.zzbun = this;
                this.zzbuo = list;
                this.zzboh = jElapsedRealtime;
                this.zzbup = zzocVar;
                this.zzbuq = zzsfVar;
            }

            @Override // com.google.android.gms.internal.firebase_ml.zzqo
            public final zzns.zzad.zza zzok() {
                return this.zzbun.zza(this.zzbuo, this.zzboh, this.zzbup, this.zzbuq);
            }
        }, zzod.ON_DEVICE_OBJECT_INFERENCE);
        this.zzbmd.zza((zzns.zzf.zzb) ((zzwz) zzns.zzf.zzb.zzkm().zza(this.zzbul).zzg(zzocVar).zzt(zzbob.get()).zzf(zzsa.zzc(zzsfVar)).zzs(!list.isEmpty()).zzvb()), jElapsedRealtime, zzod.AGGREGATED_ON_DEVICE_OBJECT_INFERENCE, zzg.zzboj);
    }

    final /* synthetic */ zzns.zzad.zza zza(List list, long j, zzoc zzocVar, zzsf zzsfVar) {
        zzns.zzal.zzb zzbVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FirebaseVisionObject firebaseVisionObject = (FirebaseVisionObject) it.next();
            zzns.zzal.zza zzaVarZzmr = zzns.zzal.zzmr();
            int classificationCategory = firebaseVisionObject.getClassificationCategory();
            if (classificationCategory == 0) {
                zzbVar = zzns.zzal.zzb.CATEGORY_UNKNOWN;
            } else if (classificationCategory == 1) {
                zzbVar = zzns.zzal.zzb.CATEGORY_HOME_GOOD;
            } else if (classificationCategory == 2) {
                zzbVar = zzns.zzal.zzb.CATEGORY_FASHION_GOOD;
            } else if (classificationCategory == 3) {
                zzbVar = zzns.zzal.zzb.CATEGORY_FOOD;
            } else if (classificationCategory == 4) {
                zzbVar = zzns.zzal.zzb.CATEGORY_PLACE;
            } else if (classificationCategory == 5) {
                zzbVar = zzns.zzal.zzb.CATEGORY_PLANT;
            } else {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unexpected category: ");
                sb.append(classificationCategory);
                Log.e("ObjectDetectorTask", sb.toString());
                zzbVar = zzns.zzal.zzb.CATEGORY_UNKNOWN;
            }
            zzns.zzal.zza zzaVarZza = zzaVarZzmr.zza(zzbVar);
            if (firebaseVisionObject.getClassificationConfidence() != null) {
                zzaVarZza.zzm(firebaseVisionObject.getClassificationConfidence().floatValue());
            }
            if (firebaseVisionObject.getTrackingId() != null) {
                zzaVarZza.zzbh(firebaseVisionObject.getTrackingId().intValue());
            }
            arrayList.add((zzns.zzal) ((zzwz) zzaVarZza.zzvb()));
        }
        return zzns.zzad.zzma().zza(zzns.zzat.zznj().zzf(zzns.zzaf.zzme().zzk(j).zzk(zzocVar).zzah(zzbob.get()).zzai(true).zzaj(true)).zzl(zzsa.zzc(zzsfVar)).zzd(this.zzbul).zzu(arrayList));
    }
}
