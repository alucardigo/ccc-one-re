package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzit {
    private static final Class<?> zzzx = zzhv();
    private static final zzjj<?, ?> zzzy = zzn(false);
    private static final zzjj<?, ?> zzzz = zzn(true);
    private static final zzjj<?, ?> zzaaa = new zzjl();

    public static void zzg(Class<?> cls) {
        Class<?> cls2;
        if (!zzgs.class.isAssignableFrom(cls) && (cls2 = zzzx) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzkg zzkgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzkg zzkgVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zza(i, list);
    }

    public static void zzb(int i, List<zzfh> list, zzkg zzkgVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzkg zzkgVar, zzir zzirVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zza(i, list, zzirVar);
    }

    public static void zzb(int i, List<?> list, zzkg zzkgVar, zzir zzirVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzkgVar.zzb(i, list, zzirVar);
    }

    static int zzq(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzhq)) {
            int iZzv = 0;
            while (i < size) {
                iZzv += zzga.zzv(list.get(i).longValue());
                i++;
            }
            return iZzv;
        }
        zzhq zzhqVar = (zzhq) list;
        int iZzv2 = 0;
        while (i < size) {
            iZzv2 += zzga.zzv(zzhqVar.getLong(i));
            i++;
        }
        return iZzv2;
    }

    static int zzo(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzq(list) + (list.size() * zzga.zzbb(i));
    }

    static int zzr(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzhq)) {
            int iZzw = 0;
            while (i < size) {
                iZzw += zzga.zzw(list.get(i).longValue());
                i++;
            }
            return iZzw;
        }
        zzhq zzhqVar = (zzhq) list;
        int iZzw2 = 0;
        while (i < size) {
            iZzw2 += zzga.zzw(zzhqVar.getLong(i));
            i++;
        }
        return iZzw2;
    }

    static int zzp(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzga.zzbb(i));
    }

    static int zzs(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzhq)) {
            int iZzx = 0;
            while (i < size) {
                iZzx += zzga.zzx(list.get(i).longValue());
                i++;
            }
            return iZzx;
        }
        zzhq zzhqVar = (zzhq) list;
        int iZzx2 = 0;
        while (i < size) {
            iZzx2 += zzga.zzx(zzhqVar.getLong(i));
            i++;
        }
        return iZzx2;
    }

    static int zzq(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzga.zzbb(i));
    }

    static int zzt(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgu)) {
            int iZzbh = 0;
            while (i < size) {
                iZzbh += zzga.zzbh(list.get(i).intValue());
                i++;
            }
            return iZzbh;
        }
        zzgu zzguVar = (zzgu) list;
        int iZzbh2 = 0;
        while (i < size) {
            iZzbh2 += zzga.zzbh(zzguVar.getInt(i));
            i++;
        }
        return iZzbh2;
    }

    static int zzr(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzga.zzbb(i));
    }

    static int zzu(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgu)) {
            int iZzbc = 0;
            while (i < size) {
                iZzbc += zzga.zzbc(list.get(i).intValue());
                i++;
            }
            return iZzbc;
        }
        zzgu zzguVar = (zzgu) list;
        int iZzbc2 = 0;
        while (i < size) {
            iZzbc2 += zzga.zzbc(zzguVar.getInt(i));
            i++;
        }
        return iZzbc2;
    }

    static int zzs(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzu(list) + (size * zzga.zzbb(i));
    }

    static int zzv(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgu)) {
            int iZzbd = 0;
            while (i < size) {
                iZzbd += zzga.zzbd(list.get(i).intValue());
                i++;
            }
            return iZzbd;
        }
        zzgu zzguVar = (zzgu) list;
        int iZzbd2 = 0;
        while (i < size) {
            iZzbd2 += zzga.zzbd(zzguVar.getInt(i));
            i++;
        }
        return iZzbd2;
    }

    static int zzt(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzga.zzbb(i));
    }

    static int zzw(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgu)) {
            int iZzbe = 0;
            while (i < size) {
                iZzbe += zzga.zzbe(list.get(i).intValue());
                i++;
            }
            return iZzbe;
        }
        zzgu zzguVar = (zzgu) list;
        int iZzbe2 = 0;
        while (i < size) {
            iZzbe2 += zzga.zzbe(zzguVar.getInt(i));
            i++;
        }
        return iZzbe2;
    }

    static int zzu(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzga.zzbb(i));
    }

    static int zzx(List<?> list) {
        return list.size() << 2;
    }

    static int zzv(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzga.zzn(i, 0);
    }

    static int zzy(List<?> list) {
        return list.size() << 3;
    }

    static int zzw(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzga.zzg(i, 0L);
    }

    static int zzz(List<?> list) {
        return list.size();
    }

    static int zzx(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzga.zzb(i, true);
    }

    static int zzc(int i, List<?> list) {
        int iZzy;
        int iZzy2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzga.zzbb(i) * size;
        if (!(list instanceof zzhj)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzfh) {
                    iZzy = zzga.zzb((zzfh) obj);
                } else {
                    iZzy = zzga.zzy((String) obj);
                }
                iZzbb += iZzy;
                i2++;
            }
            return iZzbb;
        }
        zzhj zzhjVar = (zzhj) list;
        while (i2 < size) {
            Object raw = zzhjVar.getRaw(i2);
            if (raw instanceof zzfh) {
                iZzy2 = zzga.zzb((zzfh) raw);
            } else {
                iZzy2 = zzga.zzy((String) raw);
            }
            iZzbb += iZzy2;
            i2++;
        }
        return iZzbb;
    }

    static int zzc(int i, Object obj, zzir zzirVar) {
        if (obj instanceof zzhh) {
            return zzga.zza(i, (zzhh) obj);
        }
        return zzga.zzb(i, (zzic) obj, zzirVar);
    }

    static int zzc(int i, List<?> list, zzir zzirVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzga.zzbb(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzhh) {
                iZza = zzga.zza((zzhh) obj);
            } else {
                iZza = zzga.zza((zzic) obj, zzirVar);
            }
            iZzbb += iZza;
        }
        return iZzbb;
    }

    static int zzd(int i, List<zzfh> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = size * zzga.zzbb(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzbb += zzga.zzb(list.get(i2));
        }
        return iZzbb;
    }

    static int zzd(int i, List<zzic> list, zzir zzirVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzga.zzc(i, list.get(i2), zzirVar);
        }
        return iZzc;
    }

    public static zzjj<?, ?> zzhs() {
        return zzzy;
    }

    public static zzjj<?, ?> zzht() {
        return zzzz;
    }

    public static zzjj<?, ?> zzhu() {
        return zzaaa;
    }

    private static zzjj<?, ?> zzn(boolean z) {
        try {
            Class<?> clsZzhw = zzhw();
            if (clsZzhw == null) {
                return null;
            }
            return (zzjj) clsZzhw.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzhv() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzhw() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zze(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zzhv zzhvVar, T t, T t2, long j) {
        zzjp.zza(t, j, zzhvVar.zzc(zzjp.zzp(t, j), zzjp.zzp(t2, j)));
    }

    static <T, FT extends zzgk<FT>> void zza(zzgf<FT> zzgfVar, T t, T t2) {
        zzgi<T> zzgiVarZzf = zzgfVar.zzf(t2);
        if (zzgiVarZzf.zzth.isEmpty()) {
            return;
        }
        zzgfVar.zzg(t).zza(zzgiVarZzf);
    }

    static <T, UT, UB> void zza(zzjj<UT, UB> zzjjVar, T t, T t2) {
        zzjjVar.zzf(t, zzjjVar.zzh(zzjjVar.zzw(t), zzjjVar.zzw(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzgv<?> zzgvVar, UB ub, zzjj<UT, UB> zzjjVar) {
        if (zzgvVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (zzgvVar.zzh(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzjjVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
            return ub;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (zzgvVar.zzh(iIntValue2) == null) {
                ub = (UB) zza(i, iIntValue2, ub, zzjjVar);
                it.remove();
            }
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzgy zzgyVar, UB ub, zzjj<UT, UB> zzjjVar) {
        if (zzgyVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (zzgyVar.zzg(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzjjVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
            return ub;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (!zzgyVar.zzg(iIntValue2)) {
                ub = (UB) zza(i, iIntValue2, ub, zzjjVar);
                it.remove();
            }
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzjj<UT, UB> zzjjVar) {
        if (ub == null) {
            ub = zzjjVar.zzif();
        }
        zzjjVar.zza(ub, i, i2);
        return ub;
    }
}
