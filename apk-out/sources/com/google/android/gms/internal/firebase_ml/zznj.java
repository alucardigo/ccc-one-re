package com.google.android.gms.internal.firebase_ml;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zznj extends WeakReference<Throwable> {
    private final int zzamb;

    public zznj(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.zzamb = System.identityHashCode(th);
    }

    public final int hashCode() {
        return this.zzamb;
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (this == obj) {
                return true;
            }
            zznj zznjVar = (zznj) obj;
            if (this.zzamb == zznjVar.zzamb && get() == zznjVar.get()) {
                return true;
            }
        }
        return false;
    }
}
