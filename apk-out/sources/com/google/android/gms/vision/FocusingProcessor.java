package com.google.android.gms.vision;

import android.util.Log;
import android.util.SparseArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FocusingProcessor<T> implements Detector.Processor<T> {
    private Tracker<T> zzaj;
    private int zzam;
    private Detector<T> zzt;
    private int zzak = 3;
    private boolean zzal = false;
    private int zzan = 0;

    public FocusingProcessor(Detector<T> detector, Tracker<T> tracker) {
        this.zzt = detector;
        this.zzaj = tracker;
    }

    public abstract int selectFocus(Detector.Detections<T> detections);

    @Override // com.google.android.gms.vision.Detector.Processor
    public void release() {
        this.zzaj.onDone();
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void receiveDetections(Detector.Detections<T> detections) {
        SparseArray<T> detectedItems = detections.getDetectedItems();
        if (detectedItems.size() == 0) {
            int i = this.zzan;
            int i2 = this.zzak;
            Tracker<T> tracker = this.zzaj;
            if (i == i2) {
                tracker.onDone();
                this.zzal = false;
            } else {
                tracker.onMissing(detections);
            }
            this.zzan++;
            return;
        }
        this.zzan = 0;
        if (this.zzal) {
            T t = detectedItems.get(this.zzam);
            Tracker<T> tracker2 = this.zzaj;
            if (t != null) {
                tracker2.onUpdate(detections, t);
                return;
            } else {
                tracker2.onDone();
                this.zzal = false;
            }
        }
        int iSelectFocus = selectFocus(detections);
        T t2 = detectedItems.get(iSelectFocus);
        if (t2 == null) {
            StringBuilder sb = new StringBuilder(35);
            sb.append("Invalid focus selected: ");
            sb.append(iSelectFocus);
            Log.w("FocusingProcessor", sb.toString());
            return;
        }
        this.zzal = true;
        this.zzam = iSelectFocus;
        this.zzt.setFocus(iSelectFocus);
        this.zzaj.onNewItem(this.zzam, t2);
        this.zzaj.onUpdate(detections, t2);
    }

    protected final void zza(int i) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("Invalid max gap: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.zzak = i;
    }
}
