package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyb implements zzzh {
    private static final zzyl zzcnn = new zzya();
    private final zzyl zzcnm;

    public zzyb() {
        this(new zzyd(zzxa.zzuw(), zzvs()));
    }

    private zzyb(zzyl zzylVar) {
        this.zzcnm = (zzyl) zzxd.checkNotNull(zzylVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzzh
    public final <T> zzze<T> zzk(Class<T> cls) {
        zzzg.zzm((Class<?>) cls);
        zzyi zzyiVarZzj = this.zzcnm.zzj(cls);
        if (zzyiVarZzj.zzvy()) {
            if (zzwz.class.isAssignableFrom(cls)) {
                return zzyq.zza(zzzg.zzwn(), zzws.zzug(), zzyiVarZzj.zzvz());
            }
            return zzyq.zza(zzzg.zzwl(), zzws.zzuh(), zzyiVarZzj.zzvz());
        }
        if (zzwz.class.isAssignableFrom(cls)) {
            if (zza(zzyiVarZzj)) {
                return zzyo.zza(cls, zzyiVarZzj, zzyu.zzwe(), zzxu.zzvq(), zzzg.zzwn(), zzws.zzug(), zzyj.zzwb());
            }
            return zzyo.zza(cls, zzyiVarZzj, zzyu.zzwe(), zzxu.zzvq(), zzzg.zzwn(), (zzwq<?>) null, zzyj.zzwb());
        }
        if (zza(zzyiVarZzj)) {
            return zzyo.zza(cls, zzyiVarZzj, zzyu.zzwd(), zzxu.zzvp(), zzzg.zzwl(), zzws.zzuh(), zzyj.zzwa());
        }
        return zzyo.zza(cls, zzyiVarZzj, zzyu.zzwd(), zzxu.zzvp(), zzzg.zzwm(), (zzwq<?>) null, zzyj.zzwa());
    }

    private static boolean zza(zzyi zzyiVar) {
        return zzyiVar.zzvx() == zzwz.zzg.zzcmb;
    }

    private static zzyl zzvs() {
        try {
            return (zzyl) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return zzcnn;
        }
    }
}
