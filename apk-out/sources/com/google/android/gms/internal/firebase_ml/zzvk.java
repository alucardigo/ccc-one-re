package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.internal.firebase_ml.zzvk;
import com.google.android.gms.internal.firebase_ml.zzvl;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzvk<MessageType extends zzvl<MessageType, BuilderType>, BuilderType extends zzvk<MessageType, BuilderType>> implements zzyn {
    protected abstract BuilderType zza(MessageType messagetype);

    @Override // 
    /* JADX INFO: renamed from: zztf, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    @Override // com.google.android.gms.internal.firebase_ml.zzyn
    public final /* synthetic */ zzyn zza(zzyk zzykVar) {
        if (!zzuv().getClass().isInstance(zzykVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        return zza((zzvl) zzykVar);
    }
}
