package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzjh {
    public static long zzb(zzjq zzjqVar) throws IOException {
        zzit zzitVar = new zzit();
        try {
            zzjqVar.writeTo(zzitVar);
            return zzitVar.zzagi;
        } finally {
            zzitVar.close();
        }
    }
}
