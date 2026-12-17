package com.google.firebase.ml.vision.cloud.landmark;

import android.graphics.Rect;
import com.google.android.gms.internal.firebase_ml.zzkv;
import com.google.android.gms.internal.firebase_ml.zzlc;
import com.google.android.gms.internal.firebase_ml.zzms;
import com.google.android.gms.internal.firebase_ml.zzrq;
import com.google.firebase.ml.vision.common.FirebaseVisionLatLng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public class FirebaseVisionCloudLandmark {
    private final List<FirebaseVisionLatLng> locations;
    private final String mid;
    private final float zzbpv;
    private final String zzbrp;
    private final Rect zzbrq;

    public String getEntityId() {
        return this.mid;
    }

    public String getLandmark() {
        return this.zzbrp;
    }

    public Rect getBoundingBox() {
        return this.zzbrq;
    }

    public float getConfidence() {
        return this.zzbpv;
    }

    public List<FirebaseVisionLatLng> getLocations() {
        return this.locations;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001a A[PHI: r1
  0x001a: PHI (r1v5 float) = (r1v3 float), (r1v4 float) binds: [B:3:0x0018, B:6:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    private FirebaseVisionCloudLandmark(String str, float f, Rect rect, String str2, List<FirebaseVisionLatLng> list) {
        this.zzbrq = rect;
        this.zzbrp = zzms.zzbb(str);
        this.mid = zzms.zzbb(str2);
        this.locations = list;
        float f2 = 0.0f;
        if (Float.compare(f, 0.0f) >= 0) {
            f2 = 1.0f;
            f = Float.compare(f, 1.0f) > 0 ? f2 : f;
        }
        this.zzbpv = f;
    }

    static FirebaseVisionCloudLandmark zza(zzkv zzkvVar, float f) {
        ArrayList arrayList;
        if (zzkvVar == null) {
            return null;
        }
        float fZza = zzrq.zza(zzkvVar.zzir());
        Rect rectZza = zzrq.zza(zzkvVar.zziq(), f);
        String description = zzkvVar.getDescription();
        String mid = zzkvVar.getMid();
        List<zzlc> locations = zzkvVar.getLocations();
        if (locations == null) {
            arrayList = new ArrayList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (zzlc zzlcVar : locations) {
                if (zzlcVar.zziu() != null && zzlcVar.zziu().zzis() != null && zzlcVar.zziu().zzit() != null) {
                    arrayList2.add(new FirebaseVisionLatLng(zzlcVar.zziu().zzis().doubleValue(), zzlcVar.zziu().zzit().doubleValue()));
                }
            }
            arrayList = arrayList2;
        }
        return new FirebaseVisionCloudLandmark(description, fZza, rectZza, mid, arrayList);
    }
}
