package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwl implements zzaat {
    private final zzwi zzchu;

    public static zzwl zza(zzwi zzwiVar) {
        return zzwiVar.zzchz != null ? zzwiVar.zzchz : new zzwl(zzwiVar);
    }

    private zzwl(zzwi zzwiVar) {
        zzwi zzwiVar2 = (zzwi) zzxd.checkNotNull(zzwiVar, "output");
        this.zzchu = zzwiVar2;
        zzwiVar2.zzchz = this;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final int zzub() {
        return zzwz.zzg.zzcme;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzr(int i, int i2) throws IOException {
        this.zzchu.zzk(i, i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzi(int i, long j) throws IOException {
        this.zzchu.zza(i, j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzj(int i, long j) throws IOException {
        this.zzchu.zzc(i, j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, float f) throws IOException {
        this.zzchu.zza(i, f);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, double d) throws IOException {
        this.zzchu.zza(i, d);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzs(int i, int i2) throws IOException {
        this.zzchu.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, long j) throws IOException {
        this.zzchu.zza(i, j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzh(int i, int i2) throws IOException {
        this.zzchu.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzc(int i, long j) throws IOException {
        this.zzchu.zzc(i, j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzk(int i, int i2) throws IOException {
        this.zzchu.zzk(i, i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, boolean z) throws IOException {
        this.zzchu.zza(i, z);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzb(int i, String str) throws IOException {
        this.zzchu.zzb(i, str);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, zzvv zzvvVar) throws IOException {
        this.zzchu.zza(i, zzvvVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzi(int i, int i2) throws IOException {
        this.zzchu.zzi(i, i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzj(int i, int i2) throws IOException {
        this.zzchu.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzb(int i, long j) throws IOException {
        this.zzchu.zzb(i, j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, Object obj, zzze zzzeVar) throws IOException {
        this.zzchu.zza(i, (zzyk) obj, zzzeVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzb(int i, Object obj, zzze zzzeVar) throws IOException {
        zzwi zzwiVar = this.zzchu;
        zzwiVar.writeTag(i, 3);
        zzzeVar.zza((zzyk) obj, zzwiVar.zzchz);
        zzwiVar.writeTag(i, 4);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzdp(int i) throws IOException {
        this.zzchu.writeTag(i, 3);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzdq(int i) throws IOException {
        this.zzchu.writeTag(i, 4);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, Object obj) throws IOException {
        boolean z = obj instanceof zzvv;
        zzwi zzwiVar = this.zzchu;
        if (z) {
            zzwiVar.zzb(i, (zzvv) obj);
        } else {
            zzwiVar.zza(i, (zzyk) obj);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzdg = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzdg += zzwi.zzdg(list.get(i3).intValue());
            }
            this.zzchu.zzdc(iZzdg);
            while (i2 < list.size()) {
                this.zzchu.zzdb(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzh(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzb(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzdj = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzdj += zzwi.zzdj(list.get(i3).intValue());
            }
            this.zzchu.zzdc(iZzdj);
            while (i2 < list.size()) {
                this.zzchu.zzde(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzk(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzc(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzz = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzz += zzwi.zzz(list.get(i3).longValue());
            }
            this.zzchu.zzdc(iZzz);
            while (i2 < list.size()) {
                this.zzchu.zzw(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zza(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzd(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzaa = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzaa += zzwi.zzaa(list.get(i3).longValue());
            }
            this.zzchu.zzdc(iZzaa);
            while (i2 < list.size()) {
                this.zzchu.zzw(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zza(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zze(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzac = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzac += zzwi.zzac(list.get(i3).longValue());
            }
            this.zzchu.zzdc(iZzac);
            while (i2 < list.size()) {
                this.zzchu.zzy(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzc(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzf(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzr = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzr += zzwi.zzr(list.get(i3).floatValue());
            }
            this.zzchu.zzdc(iZzr);
            while (i2 < list.size()) {
                this.zzchu.zzq(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zza(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzg(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzd = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzd += zzwi.zzd(list.get(i3).doubleValue());
            }
            this.zzchu.zzdc(iZzd);
            while (i2 < list.size()) {
                this.zzchu.zzc(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zza(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzh(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzdl = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzdl += zzwi.zzdl(list.get(i3).intValue());
            }
            this.zzchu.zzdc(iZzdl);
            while (i2 < list.size()) {
                this.zzchu.zzdb(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzh(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzi(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzay = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzay += zzwi.zzay(list.get(i3).booleanValue());
            }
            this.zzchu.zzdc(iZzay);
            while (i2 < list.size()) {
                this.zzchu.zzax(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zza(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof zzxv) {
            zzxv zzxvVar = (zzxv) list;
            while (i2 < list.size()) {
                Object raw = zzxvVar.getRaw(i2);
                boolean z = raw instanceof String;
                zzwi zzwiVar = this.zzchu;
                if (z) {
                    zzwiVar.zzb(i, (String) raw);
                } else {
                    zzwiVar.zza(i, (zzvv) raw);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzb(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzb(int i, List<zzvv> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zzchu.zza(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzj(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzdh = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzdh += zzwi.zzdh(list.get(i3).intValue());
            }
            this.zzchu.zzdc(iZzdh);
            while (i2 < list.size()) {
                this.zzchu.zzdc(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzi(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzk(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzdk = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzdk += zzwi.zzdk(list.get(i3).intValue());
            }
            this.zzchu.zzdc(iZzdk);
            while (i2 < list.size()) {
                this.zzchu.zzde(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzk(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzl(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzad = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzad += zzwi.zzad(list.get(i3).longValue());
            }
            this.zzchu.zzdc(iZzad);
            while (i2 < list.size()) {
                this.zzchu.zzy(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzc(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzm(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzdi = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzdi += zzwi.zzdi(list.get(i3).intValue());
            }
            this.zzchu.zzdc(iZzdi);
            while (i2 < list.size()) {
                this.zzchu.zzdd(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzj(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzn(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzchu.writeTag(i, 2);
            int iZzab = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzab += zzwi.zzab(list.get(i3).longValue());
            }
            this.zzchu.zzdc(iZzab);
            while (i2 < list.size()) {
                this.zzchu.zzx(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzchu.zzb(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zza(int i, List<?> list, zzze zzzeVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zza(i, list.get(i2), zzzeVar);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final void zzb(int i, List<?> list, zzze zzzeVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzb(i, list.get(i2), zzzeVar);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzaat
    public final <K, V> void zza(int i, zzyf<K, V> zzyfVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zzchu.writeTag(i, 2);
            this.zzchu.zzdc(zzyc.zza(zzyfVar, entry.getKey(), entry.getValue()));
            zzyc.zza(this.zzchu, zzyfVar, entry.getKey(), entry.getValue());
        }
    }
}
