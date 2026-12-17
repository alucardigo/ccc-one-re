package com.google.android.gms.vision.label;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.gms.internal.vision.zzp;
import com.google.android.gms.internal.vision.zzq;
import com.google.android.gms.vision.Detector;
import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.label.internal.client.ImageLabelerOptions;
import com.google.android.gms.vision.label.internal.client.LabelOptions;
import com.google.android.gms.vision.label.internal.client.zzi;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-image-label@@18.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class ImageLabeler extends Detector<ImageLabel> {
    private static final LabelOptions zzdn = new LabelOptions(-1);
    private final zzi zzdm;

    private ImageLabeler(zzi zziVar) {
        this.zzdm = zziVar;
    }

    @Override // com.google.android.gms.vision.Detector
    public SparseArray<ImageLabel> detect(Frame frame) {
        return detect(frame, zzdn);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-image-label@@18.0.3 */
    public static class Builder {
        private ImageLabelerOptions zzdq = new ImageLabelerOptions(ImageLabelerOptions.zza(Locale.getDefault().getLanguage()), -1, 0.5f, 1);
        private Context zze;

        public Builder(Context context) {
            this.zze = context;
        }

        public Builder setScoreThreshold(float f) {
            if (f < 0.0f || f > 1.0f) {
                throw new IllegalArgumentException("scoreThreshold should be between [0, 1]");
            }
            this.zzdq.zzdv = f;
            return this;
        }

        public ImageLabeler build() {
            return new ImageLabeler(new zzi(this.zze, this.zzdq));
        }
    }

    public SparseArray<ImageLabel> detect(Frame frame, LabelOptions labelOptions) {
        if (frame == null) {
            throw new IllegalArgumentException("No frame supplied.");
        }
        ImageLabel[] imageLabelArrZza = this.zzdm.zza(zzq.zzb(frame.getBitmap(), zzp.zzc(frame)), labelOptions);
        SparseArray<ImageLabel> sparseArray = new SparseArray<>(imageLabelArrZza.length);
        for (int i = 0; i < imageLabelArrZza.length; i++) {
            sparseArray.append(i, imageLabelArrZza[i]);
        }
        return sparseArray;
    }

    @Override // com.google.android.gms.vision.Detector
    public boolean isOperational() {
        return this.zzdm.isOperational();
    }

    @Override // com.google.android.gms.vision.Detector
    public void release() {
        super.release();
        this.zzdm.zzo();
    }
}
