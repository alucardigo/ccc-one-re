package com.google.android.gms.internal.firebase_ml;

import androidx.window.core.layout.WindowSizeClass;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.vision.cloud.FirebaseVisionCloudDetectorOptions;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import com.google.firebase.ml.vision.label.FirebaseVisionImageLabel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsj extends zzrr<List<FirebaseVisionImageLabel>> {
    public zzsj(zzqf zzqfVar, FirebaseVisionCloudDetectorOptions firebaseVisionCloudDetectorOptions) {
        super(zzqfVar, "LABEL_DETECTION", firebaseVisionCloudDetectorOptions);
        zzqg.zza(zzqfVar, 1).zza(zzns.zzad.zzma(), zzod.CLOUD_IMAGE_LABEL_CREATE);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final int zzqk() {
        return 640;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final int zzql() {
        return WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND;
    }

    public final Task<List<FirebaseVisionImageLabel>> detectInImage(FirebaseVisionImage firebaseVisionImage) {
        zzqg.zza(this.zzbkb, 1).zza(zzns.zzad.zzma(), zzod.CLOUD_IMAGE_LABEL_DETECT);
        return super.zza(firebaseVisionImage);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzrr
    protected final /* synthetic */ List<FirebaseVisionImageLabel> zza(zzkl zzklVar, float f) {
        if (zzklVar.zzij() == null) {
            return new ArrayList();
        }
        List<zzkv> listZzij = zzklVar.zzij();
        ArrayList arrayList = new ArrayList();
        Iterator<zzkv> it = listZzij.iterator();
        while (it.hasNext()) {
            FirebaseVisionImageLabel firebaseVisionImageLabelZza = FirebaseVisionImageLabel.zza(it.next());
            if (firebaseVisionImageLabelZza != null) {
                arrayList.add(firebaseVisionImageLabelZza);
            }
        }
        return arrayList;
    }
}
