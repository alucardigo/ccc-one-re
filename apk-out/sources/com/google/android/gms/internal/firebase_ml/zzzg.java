package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzg {
    private static final Class<?> zzcpj = zzwo();
    private static final zzzw<?, ?> zzcpk = zzba(false);
    private static final zzzw<?, ?> zzcpl = zzba(true);
    private static final zzzw<?, ?> zzcpm = new zzzy();

    public static void zzm(Class<?> cls) {
        Class<?> cls2;
        if (!zzwz.class.isAssignableFrom(cls) && (cls2 = zzcpj) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzaat zzaatVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzaat zzaatVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zza(i, list);
    }

    public static void zzb(int i, List<zzvv> list, zzaat zzaatVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzaat zzaatVar, zzze zzzeVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zza(i, list, zzzeVar);
    }

    public static void zzb(int i, List<?> list, zzaat zzaatVar, zzze zzzeVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaatVar.zzb(i, list, zzzeVar);
    }

    static int zzi(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxy)) {
            int iZzz = 0;
            while (i < size) {
                iZzz += zzwi.zzz(list.get(i).longValue());
                i++;
            }
            return iZzz;
        }
        zzxy zzxyVar = (zzxy) list;
        int iZzz2 = 0;
        while (i < size) {
            iZzz2 += zzwi.zzz(zzxyVar.getLong(i));
            i++;
        }
        return iZzz2;
    }

    static int zzo(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzi(list) + (list.size() * zzwi.zzdf(i));
    }

    static int zzj(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxy)) {
            int iZzaa = 0;
            while (i < size) {
                iZzaa += zzwi.zzaa(list.get(i).longValue());
                i++;
            }
            return iZzaa;
        }
        zzxy zzxyVar = (zzxy) list;
        int iZzaa2 = 0;
        while (i < size) {
            iZzaa2 += zzwi.zzaa(zzxyVar.getLong(i));
            i++;
        }
        return iZzaa2;
    }

    static int zzp(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzwi.zzdf(i));
    }

    static int zzk(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxy)) {
            int iZzab = 0;
            while (i < size) {
                iZzab += zzwi.zzab(list.get(i).longValue());
                i++;
            }
            return iZzab;
        }
        zzxy zzxyVar = (zzxy) list;
        int iZzab2 = 0;
        while (i < size) {
            iZzab2 += zzwi.zzab(zzxyVar.getLong(i));
            i++;
        }
        return iZzab2;
    }

    static int zzq(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzk(list) + (size * zzwi.zzdf(i));
    }

    static int zzl(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxb)) {
            int iZzdl = 0;
            while (i < size) {
                iZzdl += zzwi.zzdl(list.get(i).intValue());
                i++;
            }
            return iZzdl;
        }
        zzxb zzxbVar = (zzxb) list;
        int iZzdl2 = 0;
        while (i < size) {
            iZzdl2 += zzwi.zzdl(zzxbVar.getInt(i));
            i++;
        }
        return iZzdl2;
    }

    static int zzr(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzwi.zzdf(i));
    }

    static int zzm(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxb)) {
            int iZzdg = 0;
            while (i < size) {
                iZzdg += zzwi.zzdg(list.get(i).intValue());
                i++;
            }
            return iZzdg;
        }
        zzxb zzxbVar = (zzxb) list;
        int iZzdg2 = 0;
        while (i < size) {
            iZzdg2 += zzwi.zzdg(zzxbVar.getInt(i));
            i++;
        }
        return iZzdg2;
    }

    static int zzs(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzm(list) + (size * zzwi.zzdf(i));
    }

    static int zzn(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxb)) {
            int iZzdh = 0;
            while (i < size) {
                iZzdh += zzwi.zzdh(list.get(i).intValue());
                i++;
            }
            return iZzdh;
        }
        zzxb zzxbVar = (zzxb) list;
        int iZzdh2 = 0;
        while (i < size) {
            iZzdh2 += zzwi.zzdh(zzxbVar.getInt(i));
            i++;
        }
        return iZzdh2;
    }

    static int zzt(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzn(list) + (size * zzwi.zzdf(i));
    }

    static int zzo(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzxb)) {
            int iZzdi = 0;
            while (i < size) {
                iZzdi += zzwi.zzdi(list.get(i).intValue());
                i++;
            }
            return iZzdi;
        }
        zzxb zzxbVar = (zzxb) list;
        int iZzdi2 = 0;
        while (i < size) {
            iZzdi2 += zzwi.zzdi(zzxbVar.getInt(i));
            i++;
        }
        return iZzdi2;
    }

    static int zzu(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzo(list) + (size * zzwi.zzdf(i));
    }

    static int zzp(List<?> list) {
        return list.size() << 2;
    }

    static int zzv(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzwi.zzo(i, 0);
    }

    static int zzq(List<?> list) {
        return list.size() << 3;
    }

    static int zzw(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzwi.zzg(i, 0L);
    }

    static int zzr(List<?> list) {
        return list.size();
    }

    static int zzx(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzwi.zzb(i, true);
    }

    static int zzc(int i, List<?> list) {
        int iZzcl;
        int iZzcl2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzdf = zzwi.zzdf(i) * size;
        if (!(list instanceof zzxv)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzvv) {
                    iZzcl = zzwi.zzd((zzvv) obj);
                } else {
                    iZzcl = zzwi.zzcl((String) obj);
                }
                iZzdf += iZzcl;
                i2++;
            }
            return iZzdf;
        }
        zzxv zzxvVar = (zzxv) list;
        while (i2 < size) {
            Object raw = zzxvVar.getRaw(i2);
            if (raw instanceof zzvv) {
                iZzcl2 = zzwi.zzd((zzvv) raw);
            } else {
                iZzcl2 = zzwi.zzcl((String) raw);
            }
            iZzdf += iZzcl2;
            i2++;
        }
        return iZzdf;
    }

    static int zzc(int i, Object obj, zzze zzzeVar) {
        if (obj instanceof zzxt) {
            return zzwi.zza(i, (zzxt) obj);
        }
        return zzwi.zzb(i, (zzyk) obj, zzzeVar);
    }

    static int zzc(int i, List<?> list, zzze zzzeVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzdf = zzwi.zzdf(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzxt) {
                iZza = zzwi.zza((zzxt) obj);
            } else {
                iZza = zzwi.zza((zzyk) obj, zzzeVar);
            }
            iZzdf += iZza;
        }
        return iZzdf;
    }

    static int zzd(int i, List<zzvv> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzdf = size * zzwi.zzdf(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzdf += zzwi.zzd(list.get(i2));
        }
        return iZzdf;
    }

    static int zzd(int i, List<zzyk> list, zzze zzzeVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzwi.zzc(i, list.get(i2), zzzeVar);
        }
        return iZzc;
    }

    public static zzzw<?, ?> zzwl() {
        return zzcpk;
    }

    public static zzzw<?, ?> zzwm() {
        return zzcpl;
    }

    public static zzzw<?, ?> zzwn() {
        return zzcpm;
    }

    private static zzzw<?, ?> zzba(boolean z) {
        try {
            Class<?> clsZzwp = zzwp();
            if (clsZzwp == null) {
                return null;
            }
            return (zzzw) clsZzwp.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzwo() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzwp() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zzf(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zzyh zzyhVar, T t, T t2, long j) {
        zzaac.zza(t, j, zzyhVar.zzd(zzaac.zzp(t, j), zzaac.zzp(t2, j)));
    }

    static <T, FT extends zzwt<FT>> void zza(zzwq<FT> zzwqVar, T t, T t2) {
        zzwr<T> zzwrVarZzo = zzwqVar.zzo(t2);
        if (zzwrVarZzo.zzcil.isEmpty()) {
            return;
        }
        zzwqVar.zzp(t).zza(zzwrVarZzo);
    }

    static <T, UT, UB> void zza(zzzw<UT, UB> zzzwVar, T t, T t2) {
        zzzwVar.zzg(t, zzzwVar.zzi(zzzwVar.zzae(t), zzzwVar.zzae(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzxe zzxeVar, UB ub, zzzw<UT, UB> zzzwVar) {
        if (zzxeVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (zzxeVar.zzb(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzzwVar);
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
            if (!zzxeVar.zzb(iIntValue2)) {
                ub = (UB) zza(i, iIntValue2, ub, zzzwVar);
                it.remove();
            }
        }
        return ub;
    }

    private static <UT, UB> UB zza(int i, int i2, UB ub, zzzw<UT, UB> zzzwVar) {
        if (ub == null) {
            ub = zzzwVar.zzwy();
        }
        zzzwVar.zza(ub, i, i2);
        return ub;
    }
}
