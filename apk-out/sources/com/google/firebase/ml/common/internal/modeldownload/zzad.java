package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import com.google.firebase.perf.util.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzad {
    private static final GmsLogger zzbin = new GmsLogger("RmModelInfoRetriever", "");

    static zzaa zza(zzqf zzqfVar, FirebaseRemoteModel firebaseRemoteModel, zzw zzwVar) throws FirebaseMLException {
        zzaa zzaaVarZza = firebaseRemoteModel.isBaseModel() ? zzd.zza(firebaseRemoteModel, zzwVar) : zzu.zza(zzqfVar, zzqfVar.zzoh(), firebaseRemoteModel, zzwVar);
        if (zzaaVarZza != null) {
            zzwVar.zza(zzoc.NO_ERROR, false, zzaaVarZza.zzpm(), zzns.zzai.zza.MODEL_INFO_RETRIEVAL_SUCCEEDED);
        }
        return zzaaVarZza;
    }

    static HttpsURLConnection zza(String str, zzw zzwVar) throws FirebaseMLException {
        String str2;
        zzoc zzocVar;
        if (str == null) {
            return null;
        }
        try {
            zzai zzaiVar = new zzai(str);
            GmsLogger gmsLogger = zzbin;
            String strValueOf = String.valueOf(str);
            gmsLogger.d("RmModelInfoRetriever", strValueOf.length() != 0 ? "Checking model URL: ".concat(strValueOf) : new String("Checking model URL: "));
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) zzaiVar.openConnection();
            httpsURLConnection.setConnectTimeout(Constants.MAX_URL_LENGTH);
            httpsURLConnection.connect();
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 200 || responseCode == 304) {
                return httpsURLConnection;
            }
            if (responseCode == 408) {
                zzocVar = zzoc.TIME_OUT_FETCHING_MODEL_METADATA;
            } else {
                zzocVar = zzoc.MODEL_INFO_DOWNLOAD_UNSUCCESSFUL_HTTP_STATUS;
            }
            zzwVar.zza(zzocVar, httpsURLConnection.getResponseCode());
            InputStream errorStream = httpsURLConnection.getErrorStream();
            throw new FirebaseMLException(String.format(Locale.getDefault(), "Failed to connect to Firebase ML console server with HTTP status code: %d and error message: %s", Integer.valueOf(httpsURLConnection.getResponseCode()), errorStream == null ? "" : new String(IOUtils.readInputStreamFully(errorStream))), 13);
        } catch (SocketTimeoutException e) {
            zzwVar.zzo(zzoc.TIME_OUT_FETCHING_MODEL_METADATA);
            throw new FirebaseMLException("Failed to get model URL due to time out", 13, e);
        } catch (IOException e2) {
            zzoc zzocVar2 = zzoc.MODEL_INFO_DOWNLOAD_CONNECTION_FAILED;
            if (!(e2 instanceof UnknownHostException)) {
                str2 = "Failed to get model URL";
            } else {
                zzocVar2 = zzoc.NO_NETWORK_CONNECTION;
                str2 = "Failed to retrieve model info due to no internet connection.";
            }
            zzwVar.zzo(zzocVar2);
            throw new FirebaseMLException(str2, 13, e2);
        }
    }
}
