package com.google.android.gms.internal.firebase_ml;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.vision.face.Face;
import com.google.android.gms.vision.face.FaceDetector;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.vision.face.FirebaseVisionFace;
import com.google.firebase.ml.vision.face.FirebaseVisionFaceDetectorOptions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsh implements zzpu<List<FirebaseVisionFace>, zzsf>, zzqp {
    private static AtomicBoolean zzbob = new AtomicBoolean(true);
    private static volatile Boolean zzbth;
    private final Context zzbkt;
    private final zzqg zzbmd;
    private final zzry zzbqu = new zzry();
    private final FirebaseVisionFaceDetectorOptions zzbti;
    private FaceDetector zzbtj;
    private FaceDetector zzbtk;

    public zzsh(zzqf zzqfVar, FirebaseVisionFaceDetectorOptions firebaseVisionFaceDetectorOptions) {
        Preconditions.checkNotNull(zzqfVar, "MlKitContext can not be null");
        Preconditions.checkNotNull(firebaseVisionFaceDetectorOptions, "FirebaseVisionFaceDetectorOptions can not be null");
        this.zzbkt = zzqfVar.getApplicationContext();
        this.zzbti = firebaseVisionFaceDetectorOptions;
        this.zzbmd = zzqg.zza(zzqfVar, 1);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final zzqp zzoc() {
        return this;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void zzol() {
        if (this.zzbti.getContourMode() == 2) {
            if (this.zzbtk == null) {
                this.zzbtk = new FaceDetector.Builder(this.zzbkt).setLandmarkType(2).setMode(2).setTrackingEnabled(false).setProminentFaceOnly(true).build();
            }
            if ((this.zzbti.getLandmarkMode() == 2 || this.zzbti.getClassificationMode() == 2 || this.zzbti.getPerformanceMode() == 2) && this.zzbtj == null) {
                this.zzbtj = new FaceDetector.Builder(this.zzbkt).setLandmarkType(zzsa.zzbw(this.zzbti.getLandmarkMode())).setClassificationType(zzsa.zzby(this.zzbti.getClassificationMode())).setMode(zzsa.zzbx(this.zzbti.getPerformanceMode())).setMinFaceSize(this.zzbti.getMinFaceSize()).setTrackingEnabled(this.zzbti.isTrackingEnabled()).build();
            }
        } else if (this.zzbtj == null) {
            this.zzbtj = new FaceDetector.Builder(this.zzbkt).setLandmarkType(zzsa.zzbw(this.zzbti.getLandmarkMode())).setClassificationType(zzsa.zzby(this.zzbti.getClassificationMode())).setMode(zzsa.zzbx(this.zzbti.getPerformanceMode())).setMinFaceSize(this.zzbti.getMinFaceSize()).setTrackingEnabled(this.zzbti.isTrackingEnabled()).build();
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final synchronized void release() {
        FaceDetector faceDetector = this.zzbtj;
        if (faceDetector != null) {
            faceDetector.release();
            this.zzbtj = null;
        }
        FaceDetector faceDetector2 = this.zzbtk;
        if (faceDetector2 != null) {
            faceDetector2.release();
            this.zzbtk = null;
        }
        zzbob.set(true);
    }

    private final synchronized List<FirebaseVisionFace> zza(FaceDetector faceDetector, zzsf zzsfVar, long j) throws Throwable {
        Throwable th;
        try {
            try {
                if (this.zzbtk != null) {
                    try {
                        if (zzbth == null) {
                            zzbth = Boolean.valueOf(DynamiteModule.getLocalVersion(this.zzbkt, "com.google.android.gms.vision.dynamite.face") > 0);
                        }
                        if (!zzbth.booleanValue()) {
                            throw new FirebaseMLException("No Face Contour model is bundled. Please check your app setup to include firebase-ml-vision-face-model dependency.", 14);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (!faceDetector.isOperational()) {
                    zza(zzoc.MODEL_NOT_DOWNLOADED, j, zzsfVar, 0, 0);
                    throw new FirebaseMLException("Waiting for the face detection model to be downloaded. Please wait.", 14);
                }
                SparseArray<Face> sparseArrayDetect = faceDetector.detect(zzsfVar.zzbrv);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < sparseArrayDetect.size(); i++) {
                    arrayList.add(new FirebaseVisionFace(sparseArrayDetect.get(sparseArrayDetect.keyAt(i))));
                }
                return arrayList;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final synchronized List<FirebaseVisionFace> zza(zzsf zzsfVar) throws FirebaseMLException {
        List<FirebaseVisionFace> arrayList;
        List<FirebaseVisionFace> list;
        List<FirebaseVisionFace> list2;
        List<FirebaseVisionFace> list3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzbtj == null && this.zzbtk == null) {
            zza(zzoc.UNKNOWN_ERROR, jElapsedRealtime, zzsfVar, 0, 0);
            throw new FirebaseMLException("Face detector wasn't initialized correctly. This is most likely caused by invalid face detector options.", 13);
        }
        this.zzbqu.zzb(zzsfVar);
        FaceDetector faceDetector = this.zzbtj;
        List<FirebaseVisionFace> listZza = null;
        if (faceDetector != null) {
            arrayList = zza(faceDetector, zzsfVar, jElapsedRealtime);
            if (!this.zzbti.isTrackingEnabled()) {
                zzh(arrayList);
            }
        } else {
            arrayList = null;
        }
        FaceDetector faceDetector2 = this.zzbtk;
        if (faceDetector2 != null) {
            listZza = zza(faceDetector2, zzsfVar, jElapsedRealtime);
            zzh(listZza);
        }
        if (arrayList == null && listZza == null) {
            throw new FirebaseMLException("No detector is enabled", 13);
        }
        if (arrayList == null) {
            list = arrayList;
            arrayList = listZza;
            list3 = arrayList;
        } else {
            if (listZza == null) {
                list = arrayList;
            } else {
                HashSet hashSet = new HashSet();
                for (FirebaseVisionFace firebaseVisionFace : listZza) {
                    boolean z = false;
                    for (FirebaseVisionFace firebaseVisionFace2 : arrayList) {
                        if (firebaseVisionFace.getBoundingBox() == null || firebaseVisionFace2.getBoundingBox() == null) {
                            list2 = arrayList;
                        } else {
                            Rect boundingBox = firebaseVisionFace.getBoundingBox();
                            Rect boundingBox2 = firebaseVisionFace2.getBoundingBox();
                            if (boundingBox.intersect(boundingBox2)) {
                                list2 = arrayList;
                                double dMin = (Math.min(boundingBox.right, boundingBox2.right) - Math.max(boundingBox.left, boundingBox2.left)) * (Math.min(boundingBox.bottom, boundingBox2.bottom) - Math.max(boundingBox.top, boundingBox2.top));
                                if (dMin / ((((double) ((boundingBox.right - boundingBox.left) * (boundingBox.bottom - boundingBox.top))) + ((double) ((boundingBox2.right - boundingBox2.left) * (boundingBox2.bottom - boundingBox2.top)))) - dMin) > 0.6d) {
                                    firebaseVisionFace2.zza(firebaseVisionFace.zzqr());
                                    z = true;
                                }
                            } else {
                                list2 = arrayList;
                            }
                        }
                        hashSet.add(firebaseVisionFace2);
                        arrayList = list2;
                    }
                    List<FirebaseVisionFace> list4 = arrayList;
                    if (!z) {
                        hashSet.add(firebaseVisionFace);
                    }
                    arrayList = list4;
                }
                list = arrayList;
                arrayList = new ArrayList<>(hashSet);
            }
            list3 = listZza;
        }
        zza(zzoc.NO_ERROR, jElapsedRealtime, zzsfVar, list3 == null ? 0 : list3.size(), list == null ? 0 : list.size());
        zzbob.set(false);
        return arrayList;
    }

    private static void zzh(List<FirebaseVisionFace> list) {
        Iterator<FirebaseVisionFace> it = list.iterator();
        while (it.hasNext()) {
            it.next().zzbi(-1);
        }
    }

    private final synchronized void zza(final zzoc zzocVar, long j, final zzsf zzsfVar, final int i, final int i2) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.zzbmd.zza(new zzqo(this, jElapsedRealtime, zzocVar, i, i2, zzsfVar) { // from class: com.google.android.gms.internal.firebase_ml.zzsg
            private final long zzbok;
            private final zzoc zzbol;
            private final zzsf zzbqr;
            private final zzsh zzbte;
            private final int zzbtf;
            private final int zzbtg;

            {
                this.zzbte = this;
                this.zzbok = jElapsedRealtime;
                this.zzbol = zzocVar;
                this.zzbtf = i;
                this.zzbtg = i2;
                this.zzbqr = zzsfVar;
            }

            @Override // com.google.android.gms.internal.firebase_ml.zzqo
            public final zzns.zzad.zza zzok() {
                return this.zzbte.zza(this.zzbok, this.zzbol, this.zzbtf, this.zzbtg, this.zzbqr);
            }
        }, zzod.ON_DEVICE_FACE_DETECT);
        this.zzbmd.zza((zzns.zzd.zzb) ((zzwz) zzns.zzd.zzb.zzkg().zze(zzocVar).zzq(zzbob.get()).zzd(zzsa.zzc(zzsfVar)).zzap(i).zzaq(i2).zza(this.zzbti.zzqs()).zzvb()), jElapsedRealtime, zzod.AGGREGATED_ON_DEVICE_FACE_DETECTION, zzsi.zzboj);
    }

    final /* synthetic */ zzns.zzad.zza zza(long j, zzoc zzocVar, int i, int i2, zzsf zzsfVar) {
        return zzns.zzad.zzma().zza((zzns.zzan) ((zzwz) zzns.zzan.zzmv().zzd(zzns.zzaf.zzme().zzk(j).zzk(zzocVar).zzah(zzbob.get()).zzai(true).zzaj(true)).zzc(this.zzbti.zzqs()).zzbm(i).zzbn(i2).zzj(zzsa.zzc(zzsfVar)).zzvb()));
    }
}
