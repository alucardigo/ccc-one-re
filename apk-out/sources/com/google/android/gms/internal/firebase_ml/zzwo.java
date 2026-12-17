package com.google.android.gms.internal.firebase_ml;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public class zzwo {
    private static volatile boolean zzcig = false;
    private static boolean zzcih = true;
    private static volatile zzwo zzcii;
    private static final zzwo zzcij = new zzwo(true);
    private final Map<zza, zzwz.zze<?, ?>> zzcik;

    public static zzwo zzuc() {
        zzwo zzwoVar;
        zzwo zzwoVar2 = zzcii;
        if (zzwoVar2 != null) {
            return zzwoVar2;
        }
        synchronized (zzwo.class) {
            zzwoVar = zzcii;
            if (zzwoVar == null) {
                zzwoVar = zzcij;
                zzcii = zzwoVar;
            }
        }
        return zzwoVar;
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    static final class zza {
        private final int number;
        private final Object object;

        zza(Object obj, int i) {
            this.object = obj;
            this.number = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.object == zzaVar.object && this.number == zzaVar.number;
        }
    }

    public final <ContainingType extends zzyk> zzwz.zze<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzwz.zze) this.zzcik.get(new zza(containingtype, i));
    }

    zzwo() {
        this.zzcik = new HashMap();
    }

    private zzwo(boolean z) {
        this.zzcik = Collections.EMPTY_MAP;
    }
}
