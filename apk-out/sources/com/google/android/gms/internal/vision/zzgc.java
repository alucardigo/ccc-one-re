package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgc implements zzkg {
    private final zzga zzsj;

    public static zzgc zza(zzga zzgaVar) {
        return zzgaVar.zzsy != null ? zzgaVar.zzsy : new zzgc(zzgaVar);
    }

    private zzgc(zzga zzgaVar) {
        zzga zzgaVar2 = (zzga) zzgt.zza(zzgaVar, "output");
        this.zzsj = zzgaVar2;
        zzgaVar2.zzsy = this;
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final int zzfj() {
        return zzgs.zzf.zzxc;
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzq(int i, int i2) throws IOException {
        this.zzsj.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzi(int i, long j) throws IOException {
        this.zzsj.zza(i, j);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzj(int i, long j) throws IOException {
        this.zzsj.zzc(i, j);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, float f) throws IOException {
        this.zzsj.zza(i, f);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, double d) throws IOException {
        this.zzsj.zza(i, d);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzr(int i, int i2) throws IOException {
        this.zzsj.zzg(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, long j) throws IOException {
        this.zzsj.zza(i, j);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzg(int i, int i2) throws IOException {
        this.zzsj.zzg(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzc(int i, long j) throws IOException {
        this.zzsj.zzc(i, j);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzj(int i, int i2) throws IOException {
        this.zzsj.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, boolean z) throws IOException {
        this.zzsj.zza(i, z);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, String str) throws IOException {
        this.zzsj.zza(i, str);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, zzfh zzfhVar) throws IOException {
        this.zzsj.zza(i, zzfhVar);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzh(int i, int i2) throws IOException {
        this.zzsj.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzi(int i, int i2) throws IOException {
        this.zzsj.zzi(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzb(int i, long j) throws IOException {
        this.zzsj.zzb(i, j);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, Object obj, zzir zzirVar) throws IOException {
        this.zzsj.zza(i, (zzic) obj, zzirVar);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzb(int i, Object obj, zzir zzirVar) throws IOException {
        zzga zzgaVar = this.zzsj;
        zzgaVar.writeTag(i, 3);
        zzirVar.zza((zzic) obj, zzgaVar.zzsy);
        zzgaVar.writeTag(i, 4);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzbk(int i) throws IOException {
        this.zzsj.writeTag(i, 3);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzbl(int i) throws IOException {
        this.zzsj.writeTag(i, 4);
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, Object obj) throws IOException {
        boolean z = obj instanceof zzfh;
        zzga zzgaVar = this.zzsj;
        if (z) {
            zzgaVar.zzb(i, (zzfh) obj);
        } else {
            zzgaVar.zza(i, (zzic) obj);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzbc = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzbc += zzga.zzbc(list.get(i3).intValue());
            }
            this.zzsj.zzay(iZzbc);
            while (i2 < list.size()) {
                this.zzsj.zzax(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzg(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzb(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzbf = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzbf += zzga.zzbf(list.get(i3).intValue());
            }
            this.zzsj.zzay(iZzbf);
            while (i2 < list.size()) {
                this.zzsj.zzba(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzj(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzc(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzv = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzv += zzga.zzv(list.get(i3).longValue());
            }
            this.zzsj.zzay(iZzv);
            while (i2 < list.size()) {
                this.zzsj.zzs(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zza(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzd(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzw = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzw += zzga.zzw(list.get(i3).longValue());
            }
            this.zzsj.zzay(iZzw);
            while (i2 < list.size()) {
                this.zzsj.zzs(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zza(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zze(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzy = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzy += zzga.zzy(list.get(i3).longValue());
            }
            this.zzsj.zzay(iZzy);
            while (i2 < list.size()) {
                this.zzsj.zzu(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzc(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzf(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzt = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzt += zzga.zzt(list.get(i3).floatValue());
            }
            this.zzsj.zzay(iZzt);
            while (i2 < list.size()) {
                this.zzsj.zzs(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zza(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzg(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzb = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzb += zzga.zzb(list.get(i3).doubleValue());
            }
            this.zzsj.zzay(iZzb);
            while (i2 < list.size()) {
                this.zzsj.zza(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zza(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzh(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzbh = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzbh += zzga.zzbh(list.get(i3).intValue());
            }
            this.zzsj.zzay(iZzbh);
            while (i2 < list.size()) {
                this.zzsj.zzax(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzg(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzi(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzl = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzl += zzga.zzl(list.get(i3).booleanValue());
            }
            this.zzsj.zzay(iZzl);
            while (i2 < list.size()) {
                this.zzsj.zzk(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zza(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof zzhj) {
            zzhj zzhjVar = (zzhj) list;
            while (i2 < list.size()) {
                Object raw = zzhjVar.getRaw(i2);
                boolean z = raw instanceof String;
                zzga zzgaVar = this.zzsj;
                if (z) {
                    zzgaVar.zza(i, (String) raw);
                } else {
                    zzgaVar.zza(i, (zzfh) raw);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zza(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzb(int i, List<zzfh> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zzsj.zza(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzj(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzbd = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzbd += zzga.zzbd(list.get(i3).intValue());
            }
            this.zzsj.zzay(iZzbd);
            while (i2 < list.size()) {
                this.zzsj.zzay(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzh(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzk(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzbg = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzbg += zzga.zzbg(list.get(i3).intValue());
            }
            this.zzsj.zzay(iZzbg);
            while (i2 < list.size()) {
                this.zzsj.zzba(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzj(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzl(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzz = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzz += zzga.zzz(list.get(i3).longValue());
            }
            this.zzsj.zzay(iZzz);
            while (i2 < list.size()) {
                this.zzsj.zzu(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzc(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzm(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzbe = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzbe += zzga.zzbe(list.get(i3).intValue());
            }
            this.zzsj.zzay(iZzbe);
            while (i2 < list.size()) {
                this.zzsj.zzaz(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzi(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzn(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zzsj.writeTag(i, 2);
            int iZzx = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzx += zzga.zzx(list.get(i3).longValue());
            }
            this.zzsj.zzay(iZzx);
            while (i2 < list.size()) {
                this.zzsj.zzt(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zzsj.zzb(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zza(int i, List<?> list, zzir zzirVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zza(i, list.get(i2), zzirVar);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final void zzb(int i, List<?> list, zzir zzirVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzb(i, list.get(i2), zzirVar);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkg
    public final <K, V> void zza(int i, zzht<K, V> zzhtVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zzsj.writeTag(i, 2);
            this.zzsj.zzay(zzhu.zza(zzhtVar, entry.getKey(), entry.getValue()));
            zzhu.zza(this.zzsj, zzhtVar, entry.getKey(), entry.getValue());
        }
    }
}
