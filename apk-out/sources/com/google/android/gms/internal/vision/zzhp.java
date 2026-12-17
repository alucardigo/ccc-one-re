package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhp implements zziu {
    private static final zzhz zzyo = new zzhs();
    private final zzhz zzyn;

    public zzhp() {
        this(new zzhr(zzgq.zzfw(), zzhb()));
    }

    private zzhp(zzhz zzhzVar) {
        this.zzyn = (zzhz) zzgt.zza(zzhzVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.vision.zziu
    public final <T> zzir<T> zze(Class<T> cls) {
        zzit.zzg(cls);
        zzia zziaVarZzb = this.zzyn.zzb(cls);
        if (zziaVarZzb.zzhj()) {
            if (zzgs.class.isAssignableFrom(cls)) {
                return zzii.zza(zzit.zzhu(), zzgj.zzfq(), zziaVarZzb.zzhk());
            }
            return zzii.zza(zzit.zzhs(), zzgj.zzfr(), zziaVarZzb.zzhk());
        }
        if (zzgs.class.isAssignableFrom(cls)) {
            if (zza(zziaVarZzb)) {
                return zzig.zza(cls, zziaVarZzb, zzim.zzhm(), zzhm.zzha(), zzit.zzhu(), zzgj.zzfq(), zzhx.zzhg());
            }
            return zzig.zza(cls, zziaVarZzb, zzim.zzhm(), zzhm.zzha(), zzit.zzhu(), (zzgf<?>) null, zzhx.zzhg());
        }
        if (zza(zziaVarZzb)) {
            return zzig.zza(cls, zziaVarZzb, zzim.zzhl(), zzhm.zzgz(), zzit.zzhs(), zzgj.zzfr(), zzhx.zzhf());
        }
        return zzig.zza(cls, zziaVarZzb, zzim.zzhl(), zzhm.zzgz(), zzit.zzht(), (zzgf<?>) null, zzhx.zzhf());
    }

    private static boolean zza(zzia zziaVar) {
        return zziaVar.zzhi() == zzgs.zzf.zzwz;
    }

    private static zzhz zzhb() {
        try {
            return (zzhz) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return zzyo;
        }
    }
}
