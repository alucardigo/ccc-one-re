package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhy implements zzhv {
    zzhy() {
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final Map<?, ?> zzl(Object obj) {
        return (zzhw) obj;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final zzht<?, ?> zzq(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final Map<?, ?> zzm(Object obj) {
        return (zzhw) obj;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final boolean zzn(Object obj) {
        return !((zzhw) obj).isMutable();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final Object zzo(Object obj) {
        ((zzhw) obj).zzdp();
        return obj;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final Object zzp(Object obj) {
        return zzhw.zzhc().zzhd();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final Object zzc(Object obj, Object obj2) {
        zzhw zzhwVarZzhd = (zzhw) obj;
        zzhw zzhwVar = (zzhw) obj2;
        if (!zzhwVar.isEmpty()) {
            if (!zzhwVarZzhd.isMutable()) {
                zzhwVarZzhd = zzhwVarZzhd.zzhd();
            }
            zzhwVarZzhd.zza(zzhwVar);
        }
        return zzhwVarZzhd;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzb(int i, Object obj, Object obj2) {
        zzhw zzhwVar = (zzhw) obj;
        if (zzhwVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzhwVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
