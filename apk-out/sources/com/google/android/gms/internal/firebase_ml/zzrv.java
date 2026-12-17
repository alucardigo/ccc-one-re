package com.google.android.gms.internal.firebase_ml;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
final class zzrv extends zzkj {
    private final /* synthetic */ FirebaseApp zzbrn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzrv(zzrt zzrtVar, String str, FirebaseApp firebaseApp) {
        super(str);
        this.zzbrn = firebaseApp;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzkj
    protected final void zza(zzkg<?> zzkgVar) throws IOException {
        super.zza(zzkgVar);
        Context applicationContext = this.zzbrn.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        zzkgVar.zzfl().put("X-Android-Package", packageName);
        zzkgVar.zzfl().put("X-Android-Cert", zzrt.zzb(applicationContext, packageName));
    }
}
