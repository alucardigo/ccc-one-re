package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgh extends zzgf<zzgs.zzd> {
    zzgh() {
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final boolean zze(zzic zzicVar) {
        return zzicVar instanceof zzgs.zze;
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final zzgi<zzgs.zzd> zzf(Object obj) {
        return ((zzgs.zze) obj).zzwq;
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final zzgi<zzgs.zzd> zzg(Object obj) {
        return ((zzgs.zze) obj).zzgk();
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final void zzh(Object obj) {
        zzf(obj).zzdp();
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final <UT, UB> UB zza(zzis zzisVar, Object obj, zzgd zzgdVar, zzgi<zzgs.zzd> zzgiVar, UB ub, zzjj<UT, UB> zzjjVar) throws IOException {
        Object objValueOf;
        Object objZza;
        ArrayList arrayList;
        zzgs.zzg zzgVar = (zzgs.zzg) obj;
        int i = zzgVar.zzxh.number;
        if (zzgVar.zzxh.zzwo && zzgVar.zzxh.zzwp) {
            switch (zzgg.zzrx[zzgVar.zzxh.zzwn.ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    zzisVar.zza(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    zzisVar.zzb(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    zzisVar.zzd(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    zzisVar.zzc(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    zzisVar.zze(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    zzisVar.zzf(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    zzisVar.zzg(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    zzisVar.zzh(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    zzisVar.zzk(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    zzisVar.zzm(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    zzisVar.zzn(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    zzisVar.zzo(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    zzisVar.zzp(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    zzisVar.zzl(arrayList);
                    ub = (UB) zzit.zza(i, arrayList, zzgVar.zzxh.zzwm, ub, zzjjVar);
                    break;
                default:
                    String strValueOf = String.valueOf(zzgVar.zzxh.zzwn);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
                    sb.append("Type cannot be packed: ");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
            }
            zzgiVar.zza(zzgVar.zzxh, arrayList);
            return ub;
        }
        if (zzgVar.zzxh.zzwn == zzka.zzacf) {
            int iZzdy = zzisVar.zzdy();
            if (zzgVar.zzxh.zzwm.zzh(iZzdy) == null) {
                return (UB) zzit.zza(i, iZzdy, ub, zzjjVar);
            }
            objValueOf = Integer.valueOf(iZzdy);
        } else {
            switch (zzgg.zzrx[zzgVar.zzxh.zzwn.ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(zzisVar.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(zzisVar.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(zzisVar.zzdx());
                    break;
                case 4:
                    objValueOf = Long.valueOf(zzisVar.zzdw());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(zzisVar.zzdy());
                    break;
                case 6:
                    objValueOf = Long.valueOf(zzisVar.zzdz());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(zzisVar.zzea());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(zzisVar.zzeb());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(zzisVar.zzee());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(zzisVar.zzeg());
                    break;
                case 11:
                    objValueOf = Long.valueOf(zzisVar.zzeh());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(zzisVar.zzei());
                    break;
                case 13:
                    objValueOf = Long.valueOf(zzisVar.zzej());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = zzisVar.zzed();
                    break;
                case 16:
                    objValueOf = zzisVar.readString();
                    break;
                case 17:
                    objValueOf = zzisVar.zzb(zzgVar.zzxg.getClass(), zzgdVar);
                    break;
                case 18:
                    objValueOf = zzisVar.zza(zzgVar.zzxg.getClass(), zzgdVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        }
        if (zzgVar.zzxh.zzwo) {
            zzgiVar.zzb(zzgVar.zzxh, objValueOf);
            return ub;
        }
        int i2 = zzgg.zzrx[zzgVar.zzxh.zzwn.ordinal()];
        if ((i2 == 17 || i2 == 18) && (objZza = zzgiVar.zza(zzgVar.zzxh)) != null) {
            objValueOf = zzgt.zzb(objZza, objValueOf);
        }
        zzgiVar.zza(zzgVar.zzxh, objValueOf);
        return ub;
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final int zza(Map.Entry<?, ?> entry) {
        return ((zzgs.zzd) entry.getKey()).number;
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final void zza(zzkg zzkgVar, Map.Entry<?, ?> entry) throws IOException {
        zzgs.zzd zzdVar = (zzgs.zzd) entry.getKey();
        if (zzdVar.zzwo) {
            switch (zzgg.zzrx[zzdVar.zzwn.ordinal()]) {
                case 1:
                    zzit.zza(zzdVar.number, (List<Double>) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 2:
                    zzit.zzb(zzdVar.number, (List<Float>) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 3:
                    zzit.zzc(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 4:
                    zzit.zzd(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 5:
                    zzit.zzh(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 6:
                    zzit.zzf(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 7:
                    zzit.zzk(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 8:
                    zzit.zzn(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 9:
                    zzit.zzi(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 10:
                    zzit.zzl(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 11:
                    zzit.zzg(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 12:
                    zzit.zzj(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 13:
                    zzit.zze(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 14:
                    zzit.zzh(zzdVar.number, (List) entry.getValue(), zzkgVar, zzdVar.zzwp);
                    break;
                case 15:
                    zzit.zzb(zzdVar.number, (List) entry.getValue(), zzkgVar);
                    break;
                case 16:
                    zzit.zza(zzdVar.number, (List<String>) entry.getValue(), zzkgVar);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        zzit.zzb(zzdVar.number, (List<?>) entry.getValue(), zzkgVar, zzin.zzho().zzf(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        zzit.zza(zzdVar.number, (List<?>) entry.getValue(), zzkgVar, zzin.zzho().zzf(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (zzgg.zzrx[zzdVar.zzwn.ordinal()]) {
            case 1:
                zzkgVar.zza(zzdVar.number, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                zzkgVar.zza(zzdVar.number, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                zzkgVar.zzi(zzdVar.number, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                zzkgVar.zza(zzdVar.number, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                zzkgVar.zzg(zzdVar.number, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                zzkgVar.zzc(zzdVar.number, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                zzkgVar.zzj(zzdVar.number, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                zzkgVar.zza(zzdVar.number, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                zzkgVar.zzh(zzdVar.number, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                zzkgVar.zzq(zzdVar.number, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                zzkgVar.zzj(zzdVar.number, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                zzkgVar.zzi(zzdVar.number, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                zzkgVar.zzb(zzdVar.number, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                zzkgVar.zzg(zzdVar.number, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                zzkgVar.zza(zzdVar.number, (zzfh) entry.getValue());
                break;
            case 16:
                zzkgVar.zza(zzdVar.number, (String) entry.getValue());
                break;
            case 17:
                zzkgVar.zzb(zzdVar.number, entry.getValue(), zzin.zzho().zzf(entry.getValue().getClass()));
                break;
            case 18:
                zzkgVar.zza(zzdVar.number, entry.getValue(), zzin.zzho().zzf(entry.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final Object zza(zzgd zzgdVar, zzic zzicVar, int i) {
        return zzgdVar.zza(zzicVar, i);
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final void zza(zzis zzisVar, Object obj, zzgd zzgdVar, zzgi<zzgs.zzd> zzgiVar) throws IOException {
        zzgs.zzg zzgVar = (zzgs.zzg) obj;
        zzgiVar.zza(zzgVar.zzxh, zzisVar.zza(zzgVar.zzxg.getClass(), zzgdVar));
    }

    @Override // com.google.android.gms.internal.vision.zzgf
    final void zza(zzfh zzfhVar, Object obj, zzgd zzgdVar, zzgi<zzgs.zzd> zzgiVar) throws IOException {
        byte[] bArr;
        zzgs.zzg zzgVar = (zzgs.zzg) obj;
        zzic zzicVarZzgb = zzgVar.zzxg.zzgj().zzgb();
        int size = zzfhVar.size();
        if (size == 0) {
            bArr = zzgt.zzxi;
        } else {
            byte[] bArr2 = new byte[size];
            zzfhVar.zza(bArr2, 0, 0, size);
            bArr = bArr2;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap.hasArray()) {
            zzfg zzfgVar = new zzfg(byteBufferWrap, true);
            zzin.zzho().zzv(zzicVarZzgb).zza(zzicVarZzgb, zzfgVar, zzgdVar);
            zzgiVar.zza(zzgVar.zzxh, zzicVarZzgb);
            if (zzfgVar.zzdu() != Integer.MAX_VALUE) {
                throw zzhc.zzgq();
            }
            return;
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }
}
