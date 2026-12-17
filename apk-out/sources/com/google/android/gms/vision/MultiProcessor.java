package com.google.android.gms.vision;

import android.util.SparseArray;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class MultiProcessor<T> implements Detector.Processor<T> {
    private int zzak;
    private Factory<T> zzax;
    private SparseArray<zza> zzay;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public interface Factory<T> {
        Tracker<T> create(T t);
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void release() {
        int i = 0;
        while (true) {
            int size = this.zzay.size();
            SparseArray<zza> sparseArray = this.zzay;
            if (i >= size) {
                sparseArray.clear();
                return;
            } else {
                sparseArray.valueAt(i).zzaj.onDone();
                i++;
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    class zza {
        private Tracker<T> zzaj;
        private int zzan;

        private zza(MultiProcessor multiProcessor) {
            this.zzan = 0;
        }

        static /* synthetic */ int zzb(zza zzaVar) {
            int i = zzaVar.zzan;
            zzaVar.zzan = i + 1;
            return i;
        }

        static /* synthetic */ int zza(zza zzaVar, int i) {
            zzaVar.zzan = 0;
            return 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static class Builder<T> {
        private MultiProcessor<T> zzba;

        public Builder(Factory<T> factory) {
            MultiProcessor<T> multiProcessor = new MultiProcessor<>();
            this.zzba = multiProcessor;
            if (factory == null) {
                throw new IllegalArgumentException("No factory supplied.");
            }
            ((MultiProcessor) multiProcessor).zzax = factory;
        }

        public Builder<T> setMaxGapFrames(int i) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder(28);
                sb.append("Invalid max gap: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            ((MultiProcessor) this.zzba).zzak = i;
            return this;
        }

        public MultiProcessor<T> build() {
            return this.zzba;
        }
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void receiveDetections(Detector.Detections<T> detections) {
        SparseArray<T> detectedItems = detections.getDetectedItems();
        for (int i = 0; i < detectedItems.size(); i++) {
            int iKeyAt = detectedItems.keyAt(i);
            T tValueAt = detectedItems.valueAt(i);
            if (this.zzay.get(iKeyAt) == null) {
                zza zzaVar = new zza();
                zzaVar.zzaj = this.zzax.create(tValueAt);
                zzaVar.zzaj.onNewItem(iKeyAt, tValueAt);
                this.zzay.append(iKeyAt, zzaVar);
            }
        }
        SparseArray<T> detectedItems2 = detections.getDetectedItems();
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < this.zzay.size(); i2++) {
            int iKeyAt2 = this.zzay.keyAt(i2);
            if (detectedItems2.get(iKeyAt2) == null) {
                zza zzaVarValueAt = this.zzay.valueAt(i2);
                zza.zzb(zzaVarValueAt);
                if (zzaVarValueAt.zzan >= this.zzak) {
                    zzaVarValueAt.zzaj.onDone();
                    hashSet.add(Integer.valueOf(iKeyAt2));
                } else {
                    zzaVarValueAt.zzaj.onMissing(detections);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.zzay.delete(((Integer) it.next()).intValue());
        }
        SparseArray<T> detectedItems3 = detections.getDetectedItems();
        for (int i3 = 0; i3 < detectedItems3.size(); i3++) {
            int iKeyAt3 = detectedItems3.keyAt(i3);
            T tValueAt2 = detectedItems3.valueAt(i3);
            zza zzaVar2 = this.zzay.get(iKeyAt3);
            zza.zza(zzaVar2, 0);
            zzaVar2.zzaj.onUpdate(detections, tValueAt2);
        }
    }

    private MultiProcessor() {
        this.zzay = new SparseArray<>();
        this.zzak = 3;
    }
}
