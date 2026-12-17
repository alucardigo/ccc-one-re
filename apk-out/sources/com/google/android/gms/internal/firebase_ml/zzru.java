package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.auth.api.AuthProxy;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ml.common.FirebaseMLException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Add missing generic type declarations: [ResultType] */
/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzru<ResultType> implements zzpu<ResultType, zzrs>, zzqp {
    private final GoogleApiClient zzbrj;
    private final zzrt zzbrl;
    private final /* synthetic */ zzrr zzbrm;

    zzru(zzrr zzrrVar, FirebaseApp firebaseApp, boolean z) {
        this.zzbrm = zzrrVar;
        if (z) {
            GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(firebaseApp.getApplicationContext()).addApi(AuthProxy.f198API).build();
            this.zzbrj = googleApiClientBuild;
            googleApiClientBuild.connect();
        } else {
            this.zzbrj = null;
        }
        this.zzbrl = zzrt.zza(firebaseApp, z, this.zzbrj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final zzqp zzoc() {
        return this;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final void zzol() throws FirebaseMLException {
        GoogleApiClient googleApiClient = this.zzbrj;
        if (googleApiClient != null && !zzmf.equal(googleApiClient.blockingConnect(3L, TimeUnit.SECONDS), ConnectionResult.RESULT_SUCCESS)) {
            throw new FirebaseMLException("Failed to contact Google Play services", 14);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzqp
    public final void release() {
        GoogleApiClient googleApiClient = this.zzbrj;
        if (googleApiClient != null) {
            googleApiClient.disconnect();
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzpu
    public final /* synthetic */ Object zza(zzpy zzpyVar) throws FirebaseMLException {
        zzrs zzrsVar = (zzrs) zzpyVar;
        return this.zzbrm.zza(this.zzbrl.zza(zzrsVar), zzrsVar.zzbre);
    }
}
