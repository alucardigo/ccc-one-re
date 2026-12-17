package com.google.firebase.ml.common.internal.modeldownload;

import android.net.Uri;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
final class zzd {
    private static final GmsLogger zzbin = new GmsLogger("BaseModelInfoRetriever", "");

    static zzaa zza(FirebaseRemoteModel firebaseRemoteModel, zzw zzwVar) throws FirebaseMLException {
        HttpsURLConnection httpsURLConnectionZza = zzad.zza(String.format("https://mlkit.googleapis.com/_i/v1/1p/m?n=%s", firebaseRemoteModel.getModelNameForBackend()), zzwVar);
        if (httpsURLConnectionZza == null) {
            return null;
        }
        String headerField = httpsURLConnectionZza.getHeaderField("Content-Location");
        String headerField2 = httpsURLConnectionZza.getHeaderField("ETag");
        GmsLogger gmsLogger = zzbin;
        String strValueOf = String.valueOf(headerField);
        gmsLogger.d("BaseModelInfoRetriever", strValueOf.length() != 0 ? "Received download URL: ".concat(strValueOf) : new String("Received download URL: "));
        if (headerField == null) {
            return null;
        }
        if (headerField2 == null) {
            zzwVar.zza(zzoc.MODEL_INFO_DOWNLOAD_NO_HASH, false, zzn.BASE, zzns.zzai.zza.MODEL_INFO_RETRIEVAL_FAILED);
            throw new FirebaseMLException("No hash value for the base model", 13);
        }
        if (!firebaseRemoteModel.baseModelHashMatches(headerField2)) {
            throw new FirebaseMLException("Downloaded model hash doesn't match the expected. ", 13);
        }
        firebaseRemoteModel.setModelHash(headerField2);
        return new zzaa(firebaseRemoteModel.getUniqueModelNameForPersist(), Uri.parse(headerField), headerField2, zzn.BASE);
    }
}
