package com.google.android.gms.internal.firebase_ml;

import io.ktor.http.auth.HttpAuthHeader;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class zzkg<T> extends zzgo<T> {

    @zzjg("$.xgafv")
    private String $Xgafv;

    @zzjg("access_token")
    private String accessToken;

    @zzjg
    private String alt;

    @zzjg
    private String callback;

    @zzjg
    private String fields;

    @zzjg
    private String key;

    @zzjg(HttpAuthHeader.Parameters.OAuthToken)
    private String oauthToken;

    @zzjg
    private Boolean prettyPrint;

    @zzjg
    private String quotaUser;

    @zzjg("upload_protocol")
    private String uploadProtocol;

    @zzjg
    private String uploadType;

    public zzkg(zzkc zzkcVar, String str, String str2, Object obj, Class<T> cls) {
        super(zzkcVar, str, str2, obj, cls);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgo, com.google.android.gms.internal.firebase_ml.zzgg, com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public zzkg<T> zzb(String str, Object obj) {
        return (zzkg) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgo
    /* JADX INFO: renamed from: zzd */
    public /* synthetic */ zzgo zzb(String str, Object obj) {
        return (zzkg) zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgo
    /* JADX INFO: renamed from: zzfq */
    public final /* synthetic */ zzgm zzfk() {
        return (zzkc) zzfk();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgo, com.google.android.gms.internal.firebase_ml.zzgg
    /* JADX INFO: renamed from: zzc */
    public /* synthetic */ zzgg zzb(String str, Object obj) {
        return (zzkg) zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgo, com.google.android.gms.internal.firebase_ml.zzgg
    public final /* synthetic */ zzge zzfk() {
        return (zzkc) super.zzfk();
    }
}
