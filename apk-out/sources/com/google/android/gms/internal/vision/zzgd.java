package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class zzgd {
    private static volatile boolean zztb = false;
    private static boolean zztc = true;
    private static volatile zzgd zztd;
    private static volatile zzgd zzte;
    private static final zzgd zztf = new zzgd(true);
    private final Map<zza, zzgs.zzg<?, ?>> zztg;

    public static zzgd zzfk() {
        return new zzgd();
    }

    public static zzgd zzfl() {
        zzgd zzgdVar;
        zzgd zzgdVar2 = zztd;
        if (zzgdVar2 != null) {
            return zzgdVar2;
        }
        synchronized (zzgd.class) {
            zzgdVar = zztd;
            if (zzgdVar == null) {
                zzgdVar = zztf;
                zztd = zzgdVar;
            }
        }
        return zzgdVar;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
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

    public static zzgd zzfm() {
        zzgd zzgdVar = zzte;
        if (zzgdVar != null) {
            return zzgdVar;
        }
        synchronized (zzgd.class) {
            zzgd zzgdVar2 = zzte;
            if (zzgdVar2 != null) {
                return zzgdVar2;
            }
            zzgd zzgdVarZzc = zzgr.zzc(zzgd.class);
            zzte = zzgdVarZzc;
            return zzgdVarZzc;
        }
    }

    public final <ContainingType extends zzic> zzgs.zzg<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzgs.zzg) this.zztg.get(new zza(containingtype, i));
    }

    public final void zza(zzgs.zzg<?, ?> zzgVar) {
        this.zztg.put(new zza(zzgVar.zzxf, zzgVar.zzxh.number), zzgVar);
    }

    zzgd() {
        this.zztg = new HashMap();
    }

    private zzgd(boolean z) {
        this.zztg = Collections.EMPTY_MAP;
    }
}
