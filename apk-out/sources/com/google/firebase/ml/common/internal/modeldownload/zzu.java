package com.google.firebase.ml.common.internal.modeldownload;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.firebase.FirebaseApp;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
final class zzu {
    private static final GmsLogger zzbin = new GmsLogger("ModelInfoRetriever", "");

    static zzaa zza(zzqf zzqfVar, FirebaseApp firebaseApp, FirebaseRemoteModel firebaseRemoteModel, zzw zzwVar) throws FirebaseMLException {
        JSONObject jSONObject;
        HttpsURLConnection httpsURLConnectionZza = zzad.zza(zza(firebaseApp, firebaseRemoteModel.getModelNameForBackend(), zzwVar), zzwVar);
        if (httpsURLConnectionZza == null) {
            return null;
        }
        String headerField = httpsURLConnectionZza.getHeaderField("Content-Location");
        String headerField2 = httpsURLConnectionZza.getHeaderField("ETag");
        GmsLogger gmsLogger = zzbin;
        String strValueOf = String.valueOf(headerField);
        gmsLogger.d("ModelInfoRetriever", strValueOf.length() != 0 ? "Received download URL: ".concat(strValueOf) : new String("Received download URL: "));
        if (headerField == null) {
            return null;
        }
        if (headerField2 == null) {
            zzwVar.zza(zzoc.MODEL_INFO_DOWNLOAD_NO_HASH, false, zzn.UNKNOWN, zzns.zzai.zza.MODEL_INFO_RETRIEVAL_FAILED);
            throw new FirebaseMLException("No hash value for the custom model", 13);
        }
        firebaseRemoteModel.setModelHash(headerField2);
        try {
            String str = new String(IOUtils.readInputStreamFully(httpsURLConnectionZza.getInputStream()));
            if (TextUtils.isEmpty(str)) {
                str = "{}";
            }
            JSONObject jSONObject2 = new JSONObject(str);
            zzn zznVar = jSONObject2.has("inferenceInfo") ? zzn.AUTOML : zzn.CUSTOM;
            if (zznVar.equals(zzn.AUTOML) && (jSONObject = jSONObject2.getJSONObject("inferenceInfo")) != null) {
                JSONArray jSONArray = jSONObject.getJSONArray("labels");
                if (jSONArray == null || jSONArray.length() == 0) {
                    throw new FirebaseMLException("Cannot parse AutoML model's labels from model downloading backend.", 13);
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                zza.zza(zzqfVar, firebaseRemoteModel.getUniqueModelNameForPersist(), arrayList);
            }
            return new zzaa(firebaseRemoteModel.getUniqueModelNameForPersist(), Uri.parse(headerField), headerField2, zznVar);
        } catch (IOException | JSONException e) {
            throw new FirebaseMLException("Failed to parse the model backend response message", 13, e);
        }
    }

    private static String zza(FirebaseApp firebaseApp, String str, zzw zzwVar) throws FirebaseMLException {
        String str2;
        String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId == null) {
            throw new FirebaseMLException("GCM sender id cannot be null in FirebaseOptions. Please configure FirebaseApp properly.", 9);
        }
        FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance(firebaseApp);
        if (firebaseInstanceId == null) {
            zzbin.w("ModelInfoRetriever", "Cannot get a valid instance of FirebaseInstanceId. Cannot retrieve model info.");
            return null;
        }
        String id = firebaseInstanceId.getId();
        if (id == null) {
            zzbin.w("ModelInfoRetriever", "Firebase instance id is null. Cannot retrieve model info.");
            return null;
        }
        try {
            String token = firebaseInstanceId.getToken(gcmSenderId, "*");
            if (token == null) {
                zzbin.w("ModelInfoRetriever", "Firebase instance token is null. Cannot retrieve model info.");
                return null;
            }
            return String.format("https://mlkit.googleapis.com/v1beta1/projects/%s/models/%s/versions/active?key=%s&app_instance_id=%s&app_instance_token=%s", firebaseApp.getOptions().getProjectId(), str, firebaseApp.getOptions().getApiKey(), id, token);
        } catch (IOException e) {
            zzoc zzocVar = zzoc.MODEL_INFO_DOWNLOAD_CONNECTION_FAILED;
            if (!(e instanceof UnknownHostException)) {
                str2 = "Failed to get model URL";
            } else {
                zzocVar = zzoc.NO_NETWORK_CONNECTION;
                str2 = "Failed to retrieve model info due to no internet connection.";
            }
            zzwVar.zza(zzocVar, false, zzn.UNKNOWN, zzns.zzai.zza.MODEL_INFO_RETRIEVAL_FAILED);
            throw new FirebaseMLException(str2, 13, e);
        }
    }
}
