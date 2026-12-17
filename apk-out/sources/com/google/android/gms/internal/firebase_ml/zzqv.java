package com.google.android.gms.internal.firebase_ml;

import android.content.Context;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.common.internal.GmsLogger;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzqv implements zzqg.zzb {
    private static final GmsLogger zzbin = new GmsLogger("MlStatsLogger", "");
    private final ClearcutLogger zzbkp;

    public zzqv(Context context) {
        this.zzbkp = ClearcutLogger.anonymousLogger(context, "FIREBASE_ML_SDK");
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqg.zzb
    public final void zza(zzns.zzad zzadVar) {
        GmsLogger gmsLogger = zzbin;
        String strValueOf = String.valueOf(zzadVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 30);
        sb.append("Logging FirebaseMlSdkLogEvent ");
        sb.append(strValueOf);
        gmsLogger.d("MlStatsLogger", sb.toString());
        this.zzbkp.newEvent(zzadVar.toByteArray()).log();
    }
}
