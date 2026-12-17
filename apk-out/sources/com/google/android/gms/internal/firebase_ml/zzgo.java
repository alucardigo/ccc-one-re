package com.google.android.gms.internal.firebase_ml;

import com.google.firebase.messaging.Constants;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class zzgo<T> extends zzgg<T> {
    private final Object zzabn;

    /* JADX WARN: Illegal instructions before constructor call */
    protected zzgo(zzgm zzgmVar, String str, String str2, Object obj, Class<T> cls) {
        zzhw zzhwVarZzal = null;
        if (obj != null) {
            zzhwVarZzal = new zzhw(zzgmVar.zzfp(), obj).zzal(((zzhz) zzgmVar.zzfi()).zzgu().isEmpty() ? null : Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        }
        super(zzgmVar, str, str2, zzhwVarZzal, cls);
        this.zzabn = obj;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgg
    /* JADX INFO: renamed from: zzfq, reason: merged with bridge method [inline-methods] */
    public zzgm zzfk() {
        return (zzgm) super.zzfk();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgg, com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public zzgo<T> zzb(String str, Object obj) {
        return (zzgo) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgg
    /* JADX INFO: renamed from: zzc */
    public /* synthetic */ zzgg zzb(String str, Object obj) {
        return (zzgo) zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgg
    protected final /* synthetic */ IOException zza(zzhd zzhdVar) {
        return zzgf.zza(((zzgm) zzfk()).zzfp(), zzhdVar);
    }
}
