package com.google.android.gms.internal.gtm;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwn<T> implements zzwx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzxy.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzwk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzvy zzn;
    private final zzxo<?, ?> zzo;
    private final zzuk<?> zzp;
    private final zzwq zzq;
    private final zzwf zzr;

    /* JADX WARN: Multi-variable type inference failed */
    private zzwn(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzwk zzwkVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = i2 instanceof zzuz;
        this.zzj = zzwkVar;
        boolean z3 = false;
        if (zzxoVar != 0 && zzxoVar.zzi(i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzk = z2;
        this.zzl = iArr3;
        this.zzm = i3;
        this.zzq = i4;
        this.zzn = zzwqVar;
        this.zzo = zzvyVar;
        this.zzp = zzxoVar;
        this.zzg = i2;
        this.zzr = zzukVar;
    }

    private final int zzA(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzB(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzC(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzD(T t, long j) {
        return ((Long) zzxy.zzf(t, j)).longValue();
    }

    private final zzvd zzE(int i) {
        int i2 = i / 3;
        return (zzvd) this.zzd[i2 + i2 + 1];
    }

    private final zzwx zzF(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzwx zzwxVar = (zzwx) this.zzd[i3];
        if (zzwxVar != null) {
            return zzwxVar;
        }
        zzwx<T> zzwxVarZzb = zzwt.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzwxVarZzb;
        return zzwxVarZzb;
    }

    private final <UT, UB> UB zzG(Object obj, int i, UB ub, zzxo<UT, UB> zzxoVar) {
        int i2 = this.zzc[i];
        Object objZzf = zzxy.zzf(obj, zzC(i) & 1048575);
        if (objZzf == null || zzE(i) == null) {
            return ub;
        }
        throw null;
    }

    private final Object zzH(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzI(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void zzJ(T t, T t2, int i) {
        long jZzC = zzC(i) & 1048575;
        if (zzQ(t2, i)) {
            Object objZzf = zzxy.zzf(t, jZzC);
            Object objZzf2 = zzxy.zzf(t2, jZzC);
            if (objZzf != null && objZzf2 != null) {
                zzxy.zzs(t, jZzC, zzvi.zzg(objZzf, objZzf2));
                zzM(t, i);
            } else if (objZzf2 != null) {
                zzxy.zzs(t, jZzC, objZzf2);
                zzM(t, i);
            }
        }
    }

    private final void zzK(T t, T t2, int i) {
        int iZzC = zzC(i);
        int i2 = this.zzc[i];
        long j = iZzC & 1048575;
        if (zzT(t2, i2, i)) {
            Object objZzf = zzT(t, i2, i) ? zzxy.zzf(t, j) : null;
            Object objZzf2 = zzxy.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzxy.zzs(t, j, zzvi.zzg(objZzf, objZzf2));
                zzN(t, i2, i);
            } else if (objZzf2 != null) {
                zzxy.zzs(t, j, objZzf2);
                zzN(t, i2, i);
            }
        }
    }

    private final void zzL(Object obj, int i, zzww zzwwVar) throws IOException {
        if (zzP(i)) {
            zzxy.zzs(obj, i & 1048575, zzwwVar.zzx());
        } else if (this.zzi) {
            zzxy.zzs(obj, i & 1048575, zzwwVar.zzv());
        } else {
            zzxy.zzs(obj, i & 1048575, zzwwVar.zzq());
        }
    }

    private final void zzM(T t, int i) {
        int iZzz = zzz(i);
        long j = 1048575 & iZzz;
        if (j == 1048575) {
            return;
        }
        zzxy.zzq(t, j, (1 << (iZzz >>> 20)) | zzxy.zzc(t, j));
    }

    private final void zzN(T t, int i, int i2) {
        zzxy.zzq(t, zzz(i2) & 1048575, i);
    }

    private final boolean zzO(T t, T t2, int i) {
        return zzQ(t, i) == zzQ(t2, i);
    }

    private static boolean zzP(int i) {
        return (i & GroupFlagsKt.HasMovableContentFlag) != 0;
    }

    private final boolean zzQ(T t, int i) {
        int iZzz = zzz(i);
        long j = iZzz & 1048575;
        if (j != 1048575) {
            return (zzxy.zzc(t, j) & (1 << (iZzz >>> 20))) != 0;
        }
        int iZzC = zzC(i);
        long j2 = iZzC & 1048575;
        switch (zzB(iZzC)) {
            case 0:
                return zzxy.zza(t, j2) != 0.0d;
            case 1:
                return zzxy.zzb(t, j2) != 0.0f;
            case 2:
                return zzxy.zzd(t, j2) != 0;
            case 3:
                return zzxy.zzd(t, j2) != 0;
            case 4:
                return zzxy.zzc(t, j2) != 0;
            case 5:
                return zzxy.zzd(t, j2) != 0;
            case 6:
                return zzxy.zzc(t, j2) != 0;
            case 7:
                return zzxy.zzw(t, j2);
            case 8:
                Object objZzf = zzxy.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zztd) {
                    return !zztd.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzxy.zzf(t, j2) != null;
            case 10:
                return !zztd.zzb.equals(zzxy.zzf(t, j2));
            case 11:
                return zzxy.zzc(t, j2) != 0;
            case 12:
                return zzxy.zzc(t, j2) != 0;
            case 13:
                return zzxy.zzc(t, j2) != 0;
            case 14:
                return zzxy.zzd(t, j2) != 0;
            case 15:
                return zzxy.zzc(t, j2) != 0;
            case 16:
                return zzxy.zzd(t, j2) != 0;
            case 17:
                return zzxy.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzR(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzQ(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzS(Object obj, int i, zzwx zzwxVar) {
        return zzwxVar.zzk(zzxy.zzf(obj, i & 1048575));
    }

    private final boolean zzT(T t, int i, int i2) {
        return zzxy.zzc(t, (long) (zzz(i2) & 1048575)) == i;
    }

    private static <T> boolean zzU(T t, long j) {
        return ((Boolean) zzxy.zzf(t, j)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzV(T t, zztp zztpVar) throws IOException {
        Iterator itZzf;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzh) {
            zzuo<T> zzuoVarZzb = this.zzp.zzb(t);
            if (zzuoVarZzb.zza.isEmpty()) {
                itZzf = null;
                entry = null;
            } else {
                itZzf = zzuoVarZzb.zzf();
                entry = (Map.Entry) itZzf.next();
            }
        } else {
            itZzf = null;
            entry = null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzC = zzC(i4);
            int i5 = this.zzc[i4];
            int iZzB = zzB(iZzC);
            if (iZzB <= 17) {
                int i6 = this.zzc[i4 + 2];
                int i7 = i6 & 1048575;
                if (i7 != i2) {
                    i3 = unsafe.getInt(t, i7);
                    i2 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            while (entry != null && this.zzp.zza(entry) <= i5) {
                this.zzp.zzj(zztpVar, entry);
                entry = itZzf.hasNext() ? (Map.Entry) itZzf.next() : null;
            }
            long j = iZzC & 1048575;
            switch (iZzB) {
                case 0:
                    if ((i & i3) != 0) {
                        zztpVar.zzf(i5, zzxy.zza(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        zztpVar.zzo(i5, zzxy.zzb(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        zztpVar.zzt(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        zztpVar.zzK(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        zztpVar.zzr(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        zztpVar.zzm(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        zztpVar.zzk(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        zztpVar.zzb(i5, zzxy.zzw(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i & i3) != 0) {
                        zzX(i5, unsafe.getObject(t, j), zztpVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i & i3) != 0) {
                        zztpVar.zzv(i5, unsafe.getObject(t, j), zzF(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i & i3) != 0) {
                        zztpVar.zzd(i5, (zztd) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i & i3) != 0) {
                        zztpVar.zzI(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        zztpVar.zzi(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i & i3) != 0) {
                        zztpVar.zzx(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i & i3) != 0) {
                        zztpVar.zzz(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i & i3) != 0) {
                        zztpVar.zzB(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        zztpVar.zzD(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i & i3) != 0) {
                        zztpVar.zzq(i5, unsafe.getObject(t, j), zzF(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzwz.zzL(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 19:
                    zzwz.zzP(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 20:
                    zzwz.zzS(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 21:
                    zzwz.zzaa(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 22:
                    zzwz.zzR(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 23:
                    zzwz.zzO(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 24:
                    zzwz.zzN(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 25:
                    zzwz.zzJ(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 26:
                    zzwz.zzY(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar);
                    break;
                case 27:
                    zzwz.zzT(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, zzF(i4));
                    break;
                case 28:
                    zzwz.zzK(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar);
                    break;
                case 29:
                    zzwz.zzZ(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 30:
                    zzwz.zzM(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 31:
                    zzwz.zzU(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 32:
                    zzwz.zzV(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 33:
                    zzwz.zzW(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 34:
                    zzwz.zzX(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, false);
                    continue;
                    break;
                case 35:
                    zzwz.zzL(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 36:
                    zzwz.zzP(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 37:
                    zzwz.zzS(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 38:
                    zzwz.zzaa(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 39:
                    zzwz.zzR(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 40:
                    zzwz.zzO(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 41:
                    zzwz.zzN(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 42:
                    zzwz.zzJ(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 43:
                    zzwz.zzZ(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 44:
                    zzwz.zzM(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 45:
                    zzwz.zzU(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 46:
                    zzwz.zzV(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 47:
                    zzwz.zzW(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 48:
                    zzwz.zzX(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, true);
                    break;
                case 49:
                    zzwz.zzQ(this.zzc[i4], (List) unsafe.getObject(t, j), zztpVar, zzF(i4));
                    break;
                case 50:
                    zzW(zztpVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzf(i5, zzo(t, j));
                    }
                    break;
                case 52:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzo(i5, zzp(t, j));
                    }
                    break;
                case 53:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzt(i5, zzD(t, j));
                    }
                    break;
                case 54:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzK(i5, zzD(t, j));
                    }
                    break;
                case 55:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzr(i5, zzs(t, j));
                    }
                    break;
                case 56:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzm(i5, zzD(t, j));
                    }
                    break;
                case 57:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzk(i5, zzs(t, j));
                    }
                    break;
                case 58:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzb(i5, zzU(t, j));
                    }
                    break;
                case 59:
                    if (zzT(t, i5, i4)) {
                        zzX(i5, unsafe.getObject(t, j), zztpVar);
                    }
                    break;
                case 60:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzv(i5, unsafe.getObject(t, j), zzF(i4));
                    }
                    break;
                case 61:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzd(i5, (zztd) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzI(i5, zzs(t, j));
                    }
                    break;
                case 63:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzi(i5, zzs(t, j));
                    }
                    break;
                case 64:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzx(i5, zzs(t, j));
                    }
                    break;
                case 65:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzz(i5, zzD(t, j));
                    }
                    break;
                case 66:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzB(i5, zzs(t, j));
                    }
                    break;
                case 67:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzD(i5, zzD(t, j));
                    }
                    break;
                case 68:
                    if (zzT(t, i5, i4)) {
                        zztpVar.zzq(i5, unsafe.getObject(t, j), zzF(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzp.zzj(zztpVar, entry);
            entry = itZzf.hasNext() ? (Map.Entry) itZzf.next() : null;
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        zzxoVar.zzs(zzxoVar.zzd(t), zztpVar);
    }

    private final <K, V> void zzW(zztp zztpVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzX(int i, Object obj, zztp zztpVar) throws IOException {
        if (obj instanceof String) {
            zztpVar.zzG(i, (String) obj);
        } else {
            zztpVar.zzd(i, (zztd) obj);
        }
    }

    static zzxp zzd(Object obj) {
        zzuz zzuzVar = (zzuz) obj;
        zzxp zzxpVar = zzuzVar.zzc;
        if (zzxpVar != zzxp.zzc()) {
            return zzxpVar;
        }
        zzxp zzxpVarZze = zzxp.zze();
        zzuzVar.zzc = zzxpVarZze;
        return zzxpVarZze;
    }

    static <T> zzwn<T> zzl(Class<T> cls, zzwh zzwhVar, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        if (zzwhVar instanceof zzwv) {
            return zzm((zzwv) zzwhVar, zzwqVar, zzvyVar, zzxoVar, zzukVar, zzwfVar);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260  */
    /* JADX WARN: Code duplicated, block: B:127:0x0279  */
    /* JADX WARN: Code duplicated, block: B:128:0x027c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0373  */
    /* JADX WARN: Code duplicated, block: B:182:0x0388  */
    static <T> zzwn<T> zzm(zzwv zzwvVar, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        int iObjectFieldOffset;
        int i16;
        int i17;
        int i18;
        Field fieldZzI;
        char cCharAt9;
        int i19;
        int i20;
        int i21;
        Object obj;
        Field fieldZzI2;
        int i22;
        Object obj2;
        Field fieldZzI3;
        int i23;
        char cCharAt10;
        int i24;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        boolean z = zzwvVar.zzc() == 2;
        String strZzd = zzwvVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (strZzd.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt5 = strZzd.charAt(i);
        if (iCharAt5 >= 55296) {
            int i30 = iCharAt5 & 8191;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt13 = strZzd.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt5 = i30 | (cCharAt13 << i31);
            i29 = i27;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i3 = 0;
            iCharAt4 = 0;
            i2 = 0;
            iArr = zza;
            i4 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt6 = strZzd.charAt(i29);
            if (iCharAt6 >= 55296) {
                int i33 = iCharAt6 & 8191;
                int i34 = 13;
                while (true) {
                    i12 = i32 + 1;
                    cCharAt8 = strZzd.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i12;
                }
                iCharAt6 = i33 | (cCharAt8 << i34);
                i32 = i12;
            }
            int i35 = i32 + 1;
            int iCharAt7 = strZzd.charAt(i32);
            if (iCharAt7 >= 55296) {
                int i36 = iCharAt7 & 8191;
                int i37 = 13;
                while (true) {
                    i11 = i35 + 1;
                    cCharAt7 = strZzd.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i11;
                }
                iCharAt7 = i36 | (cCharAt7 << i37);
                i35 = i11;
            }
            int i38 = i35 + 1;
            iCharAt = strZzd.charAt(i35);
            if (iCharAt >= 55296) {
                int i39 = iCharAt & 8191;
                int i40 = 13;
                while (true) {
                    i10 = i38 + 1;
                    cCharAt6 = strZzd.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i10;
                }
                iCharAt = i39 | (cCharAt6 << i40);
                i38 = i10;
            }
            int i41 = i38 + 1;
            iCharAt2 = strZzd.charAt(i38);
            if (iCharAt2 >= 55296) {
                int i42 = iCharAt2 & 8191;
                int i43 = 13;
                while (true) {
                    i9 = i41 + 1;
                    cCharAt5 = strZzd.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i9;
                }
                iCharAt2 = i42 | (cCharAt5 << i43);
                i41 = i9;
            }
            int i44 = i41 + 1;
            iCharAt3 = strZzd.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i8 = i44 + 1;
                    cCharAt4 = strZzd.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i8;
                }
                iCharAt3 = i45 | (cCharAt4 << i46);
                i44 = i8;
            }
            int i47 = i44 + 1;
            int iCharAt8 = strZzd.charAt(i44);
            if (iCharAt8 >= 55296) {
                int i48 = iCharAt8 & 8191;
                int i49 = 13;
                while (true) {
                    i7 = i47 + 1;
                    cCharAt3 = strZzd.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i7;
                }
                iCharAt8 = i48 | (cCharAt3 << i49);
                i47 = i7;
            }
            int i50 = i47 + 1;
            int iCharAt9 = strZzd.charAt(i47);
            if (iCharAt9 >= 55296) {
                int i51 = iCharAt9 & 8191;
                int i52 = 13;
                while (true) {
                    i6 = i50 + 1;
                    cCharAt2 = strZzd.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i6;
                }
                iCharAt9 = i51 | (cCharAt2 << i52);
                i50 = i6;
            }
            int i53 = i50 + 1;
            iCharAt4 = strZzd.charAt(i50);
            if (iCharAt4 >= 55296) {
                int i54 = iCharAt4 & 8191;
                int i55 = 13;
                while (true) {
                    i5 = i53 + 1;
                    cCharAt = strZzd.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i5;
                }
                iCharAt4 = i54 | (cCharAt << i55);
                i53 = i5;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = iCharAt6 + iCharAt6 + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i4 = iCharAt6;
            i29 = i53;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzwvVar.zze();
        Class<?> cls = zzwvVar.zza().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i56 = i3 + iCharAt4;
        int i57 = i56;
        int i58 = iCharAt4;
        int i59 = 0;
        int i60 = 0;
        while (i29 < length) {
            int i61 = i29 + 1;
            int iCharAt10 = strZzd.charAt(i29);
            if (iCharAt10 >= c) {
                int i62 = iCharAt10 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i26 = i63 + 1;
                    cCharAt12 = strZzd.charAt(i63);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i62 |= (cCharAt12 & 8191) << i64;
                    i64 += 13;
                    i63 = i26;
                }
                iCharAt10 = i62 | (cCharAt12 << i64);
                i13 = i26;
            } else {
                i13 = i61;
            }
            int i65 = i13 + 1;
            int iCharAt11 = strZzd.charAt(i13);
            if (iCharAt11 >= c) {
                int i66 = iCharAt11 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i25 = i67 + 1;
                    cCharAt11 = strZzd.charAt(i67);
                    i14 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt11 & 8191) << i68;
                    i68 += 13;
                    i67 = i25;
                    length = i14;
                }
                iCharAt11 = i66 | (cCharAt11 << i68);
                i15 = i25;
            } else {
                i14 = length;
                i15 = i65;
            }
            int i69 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i60] = i59;
                i60++;
            }
            if (i69 >= 51) {
                int i70 = i15 + 1;
                int iCharAt12 = strZzd.charAt(i15);
                if (iCharAt12 >= 55296) {
                    int i71 = iCharAt12 & 8191;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i23 = i72 + 1;
                        cCharAt10 = strZzd.charAt(i72);
                        i24 = i71;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i71 = i24 | ((cCharAt10 & 8191) << i73);
                        i73 += 13;
                        i72 = i23;
                    }
                    iCharAt12 = i24 | (cCharAt10 << i73);
                    i19 = i23;
                } else {
                    i19 = i70;
                }
                int i74 = iCharAt12;
                int i75 = i69 - 51;
                int i76 = i19;
                if (i75 == 9 || i75 == 17) {
                    int i77 = i59 / 3;
                    i20 = i2 + 1;
                    objArr[i77 + i77 + 1] = objArrZze[i2];
                } else {
                    if (i75 == 12 && !z) {
                        int i78 = i59 / 3;
                        i20 = i2 + 1;
                        objArr[i78 + i78 + 1] = objArrZze[i2];
                    }
                    i21 = i74 + i74;
                    obj = objArrZze[i21];
                    if (obj instanceof Field) {
                        fieldZzI2 = (Field) obj;
                    } else {
                        fieldZzI2 = zzI(cls, (String) obj);
                        objArrZze[i21] = fieldZzI2;
                    }
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzI2);
                    i22 = i21 + 1;
                    obj2 = objArrZze[i22];
                    if (obj2 instanceof Field) {
                        fieldZzI3 = (Field) obj2;
                    } else {
                        fieldZzI3 = zzI(cls, (String) obj2);
                        objArrZze[i22] = fieldZzI3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzI3);
                    i17 = iObjectFieldOffset2;
                    strZzd = strZzd;
                    i29 = i76;
                    i16 = 0;
                }
                i2 = i20;
                i21 = i74 + i74;
                obj = objArrZze[i21];
                if (obj instanceof Field) {
                    fieldZzI2 = (Field) obj;
                } else {
                    fieldZzI2 = zzI(cls, (String) obj);
                    objArrZze[i21] = fieldZzI2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzI2);
                i22 = i21 + 1;
                obj2 = objArrZze[i22];
                if (obj2 instanceof Field) {
                    fieldZzI3 = (Field) obj2;
                } else {
                    fieldZzI3 = zzI(cls, (String) obj2);
                    objArrZze[i22] = fieldZzI3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzI3);
                i17 = iObjectFieldOffset3;
                strZzd = strZzd;
                i29 = i76;
                i16 = 0;
            } else {
                int i79 = i2 + 1;
                Field fieldZzI4 = zzI(cls, (String) objArrZze[i2]);
                if (i69 == 9 || i69 == 17) {
                    int i80 = i59 / 3;
                    objArr[i80 + i80 + 1] = fieldZzI4.getType();
                } else {
                    if (i69 == 27 || i69 == 49) {
                        int i81 = i59 / 3;
                        i2 += 2;
                        objArr[i81 + i81 + 1] = objArrZze[i79];
                    } else if (i69 == 12 || i69 == 30 || i69 == 44) {
                        if (!z) {
                            int i82 = i59 / 3;
                            i2 += 2;
                            objArr[i82 + i82 + 1] = objArrZze[i79];
                        }
                    } else if (i69 == 50) {
                        int i83 = i58 + 1;
                        iArr[i58] = i59;
                        int i84 = i59 / 3;
                        int i85 = i84 + i84;
                        int i86 = i2 + 2;
                        objArr[i85] = objArrZze[i79];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i85 + 1] = objArrZze[i86];
                            i2 += 3;
                        } else {
                            i2 = i86;
                        }
                        i58 = i83;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzI4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i69 > 17) {
                        i29 = i15;
                        i16 = 0;
                    } else {
                        int i87 = i15 + 1;
                        int iCharAt13 = strZzd.charAt(i15);
                        if (iCharAt13 >= 55296) {
                            int i88 = iCharAt13 & 8191;
                            int i89 = 13;
                            while (true) {
                                i18 = i87 + 1;
                                cCharAt9 = strZzd.charAt(i87);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i88 |= (cCharAt9 & 8191) << i89;
                                i89 += 13;
                                i87 = i18;
                            }
                            iCharAt13 = i88 | (cCharAt9 << i89);
                        } else {
                            i18 = i87;
                        }
                        int i90 = i4 + i4 + (iCharAt13 / 32);
                        Object obj3 = objArrZze[i90];
                        if (obj3 instanceof Field) {
                            fieldZzI = (Field) obj3;
                        } else {
                            fieldZzI = zzI(cls, (String) obj3);
                            objArrZze[i90] = fieldZzI;
                        }
                        i16 = iCharAt13 % 32;
                        int i91 = i18;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzI);
                        i29 = i91;
                    }
                    if (i69 < 18 && i69 <= 49) {
                        iArr[i57] = iObjectFieldOffset4;
                        i57++;
                    }
                    i17 = iObjectFieldOffset4;
                }
                i2 = i79;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzI4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i29 = i15;
                    i16 = 0;
                } else {
                    i29 = i15;
                    i16 = 0;
                }
                if (i69 < 18) {
                }
                i17 = iObjectFieldOffset5;
            }
            int i92 = i59 + 1;
            iArr4[i59] = iCharAt10;
            int i93 = i59 + 2;
            int i94 = i16;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? GroupFlagsKt.HasMovableContentFlag : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i69 << 20) | i17;
            i59 += 3;
            iArr4[i93] = (i94 << 20) | iObjectFieldOffset;
            iArr3 = iArr4;
            length = i14;
            strZzd = strZzd;
            c = 55296;
        }
        return new zzwn<>(iArr3, objArr, iCharAt, iCharAt2, zzwvVar.zza(), z, false, iArr, iCharAt4, i56, zzwqVar, zzvyVar, zzxoVar, zzukVar, zzwfVar, null);
    }

    private static <T> double zzo(T t, long j) {
        return ((Double) zzxy.zzf(t, j)).doubleValue();
    }

    private static <T> float zzp(T t, long j) {
        return ((Float) zzxy.zzf(t, j)).floatValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final int zzq(T t) {
        int i;
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzx;
        int iZzD5;
        int iZzD6;
        int iZzd;
        int iZzD7;
        int iZzo;
        int iZzC;
        int iZzD8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int iZzC2 = zzC(i6);
            int i7 = this.zzc[i6];
            int iZzB = zzB(iZzC2);
            if (iZzB <= 17) {
                int i8 = this.zzc[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i5) {
                    i4 = unsafe.getInt(t, i9);
                    i5 = i9;
                }
            } else {
                i = 0;
            }
            long j = iZzC2 & 1048575;
            switch (iZzB) {
                case 0:
                    if ((i4 & i) != 0) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(j2);
                        iZzo = iZzD3 + iZzE;
                        i3 += iZzo;
                    }
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(j3);
                        iZzo = iZzD3 + iZzE;
                        i3 += iZzo;
                    }
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(i10);
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        iZzD5 = zzto.zzD(i7 << 3);
                        iZzo = iZzD5 + 1;
                        i3 += iZzo;
                    }
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zztd) {
                            iZzD6 = zzto.zzD(i7 << 3);
                            iZzd = ((zztd) object).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i2 = iZzD6 + iZzD7 + iZzd;
                            i3 += i2;
                        } else {
                            iZzD4 = zzto.zzD(i7 << 3);
                            iZzx = zzto.zzB((String) object);
                            i2 = iZzD4 + iZzx;
                            i3 += i2;
                        }
                    }
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        iZzo = zzwz.zzo(i7, unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        zztd zztdVar = (zztd) unsafe.getObject(t, j);
                        iZzD6 = zzto.zzD(i7 << 3);
                        iZzd = zztdVar.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i2 = iZzD6 + iZzD7 + iZzd;
                        i3 += i2;
                    }
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD(i11);
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(i12);
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD((i13 >> 31) ^ (i13 + i13));
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzE((j4 >> 63) ^ (j4 + j4));
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        iZzo = zzto.zzv(i7, (zzwk) unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
                case 18:
                    iZzo = zzwz.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 19:
                    iZzo = zzwz.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 20:
                    iZzo = zzwz.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 21:
                    iZzo = zzwz.zzx(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 22:
                    iZzo = zzwz.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 23:
                    iZzo = zzwz.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 24:
                    iZzo = zzwz.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 25:
                    iZzo = zzwz.zza(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 26:
                    iZzo = zzwz.zzu(i7, (List) unsafe.getObject(t, j));
                    i3 += iZzo;
                    break;
                case 27:
                    iZzo = zzwz.zzp(i7, (List) unsafe.getObject(t, j), zzF(i6));
                    i3 += iZzo;
                    break;
                case 28:
                    iZzo = zzwz.zzc(i7, (List) unsafe.getObject(t, j));
                    i3 += iZzo;
                    break;
                case 29:
                    iZzo = zzwz.zzv(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 30:
                    iZzo = zzwz.zzd(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 31:
                    iZzo = zzwz.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 32:
                    iZzo = zzwz.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 33:
                    iZzo = zzwz.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 34:
                    iZzo = zzwz.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 35:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 36:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 37:
                    iZzx = zzwz.zzn((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 38:
                    iZzx = zzwz.zzy((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 39:
                    iZzx = zzwz.zzl((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 40:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 41:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 42:
                    iZzx = zzwz.zzb((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 43:
                    iZzx = zzwz.zzw((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 44:
                    iZzx = zzwz.zze((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 45:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 46:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 47:
                    iZzx = zzwz.zzr((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 48:
                    iZzx = zzwz.zzt((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 49:
                    iZzo = zzwz.zzj(i7, (List) unsafe.getObject(t, j), zzF(i6));
                    i3 += iZzo;
                    break;
                case 50:
                    zzwf.zza(i7, unsafe.getObject(t, j), zzH(i6));
                    break;
                case 51:
                    if (zzT(t, i7, i6)) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 52:
                    if (zzT(t, i7, i6)) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 53:
                    if (zzT(t, i7, i6)) {
                        long jZzD = zzD(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(jZzD);
                        iZzo = iZzD3 + iZzE;
                        i3 += iZzo;
                    }
                    break;
                case 54:
                    if (zzT(t, i7, i6)) {
                        long jZzD2 = zzD(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(jZzD2);
                        iZzo = iZzD3 + iZzE;
                        i3 += iZzo;
                    }
                    break;
                case 55:
                    if (zzT(t, i7, i6)) {
                        int iZzs = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(iZzs);
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 56:
                    if (zzT(t, i7, i6)) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 57:
                    if (zzT(t, i7, i6)) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 58:
                    if (zzT(t, i7, i6)) {
                        iZzD5 = zzto.zzD(i7 << 3);
                        iZzo = iZzD5 + 1;
                        i3 += iZzo;
                    }
                    break;
                case 59:
                    if (zzT(t, i7, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zztd) {
                            iZzD6 = zzto.zzD(i7 << 3);
                            iZzd = ((zztd) object2).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i2 = iZzD6 + iZzD7 + iZzd;
                            i3 += i2;
                        } else {
                            iZzD4 = zzto.zzD(i7 << 3);
                            iZzx = zzto.zzB((String) object2);
                            i2 = iZzD4 + iZzx;
                            i3 += i2;
                        }
                    }
                    break;
                case 60:
                    if (zzT(t, i7, i6)) {
                        iZzo = zzwz.zzo(i7, unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
                case 61:
                    if (zzT(t, i7, i6)) {
                        zztd zztdVar2 = (zztd) unsafe.getObject(t, j);
                        iZzD6 = zzto.zzD(i7 << 3);
                        iZzd = zztdVar2.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i2 = iZzD6 + iZzD7 + iZzd;
                        i3 += i2;
                    }
                    break;
                case 62:
                    if (zzT(t, i7, i6)) {
                        int iZzs2 = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD(iZzs2);
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 63:
                    if (zzT(t, i7, i6)) {
                        int iZzs3 = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(iZzs3);
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 64:
                    if (zzT(t, i7, i6)) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 65:
                    if (zzT(t, i7, i6)) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 66:
                    if (zzT(t, i7, i6)) {
                        int iZzs4 = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD((iZzs4 >> 31) ^ (iZzs4 + iZzs4));
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 67:
                    if (zzT(t, i7, i6)) {
                        long jZzD3 = zzD(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzE((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        i2 = iZzD4 + iZzx;
                        i3 += i2;
                    }
                    break;
                case 68:
                    if (zzT(t, i7, i6)) {
                        iZzo = zzto.zzv(i7, (zzwk) unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        int iZza = i3 + zzxoVar.zza(zzxoVar.zzd(t));
        if (!this.zzh) {
            return iZza;
        }
        zzuo<T> zzuoVarZzb = this.zzp.zzb(t);
        int iZza2 = 0;
        for (int i14 = 0; i14 < zzuoVarZzb.zza.zzb(); i14++) {
            Map.Entry entryZzg = zzuoVarZzb.zza.zzg(i14);
            iZza2 += zzuo.zza((zzun) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzuoVarZzb.zza.zzc()) {
            iZza2 += zzuo.zza((zzun) entry.getKey(), entry.getValue());
        }
        return iZza + iZza2;
    }

    private final int zzr(T t) {
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzx;
        int iZzD5;
        int iZzD6;
        int iZzd;
        int iZzD7;
        int iZzo;
        int iZzC;
        int iZzD8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzC2 = zzC(i3);
            int iZzB = zzB(iZzC2);
            int i4 = this.zzc[i3];
            long j = iZzC2 & 1048575;
            if (iZzB >= zzup.DOUBLE_LIST_PACKED.zza() && iZzB <= zzup.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (iZzB) {
                case 0:
                    if (zzQ(t, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 1:
                    if (zzQ(t, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 2:
                    if (zzQ(t, i3)) {
                        long jZzd = zzxy.zzd(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzd);
                        i2 += iZzD3 + iZzE;
                    }
                    break;
                case 3:
                    if (zzQ(t, i3)) {
                        long jZzd2 = zzxy.zzd(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzd2);
                        i2 += iZzD3 + iZzE;
                    }
                    break;
                case 4:
                    if (zzQ(t, i3)) {
                        int iZzc = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzc);
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 5:
                    if (zzQ(t, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 6:
                    if (zzQ(t, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 7:
                    if (zzQ(t, i3)) {
                        iZzD5 = zzto.zzD(i4 << 3);
                        iZzo = iZzD5 + 1;
                        i2 += iZzo;
                    }
                    break;
                case 8:
                    if (zzQ(t, i3)) {
                        Object objZzf = zzxy.zzf(t, j);
                        if (objZzf instanceof zztd) {
                            iZzD6 = zzto.zzD(i4 << 3);
                            iZzd = ((zztd) objZzf).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i = iZzD6 + iZzD7 + iZzd;
                            i2 += i;
                        } else {
                            iZzD4 = zzto.zzD(i4 << 3);
                            iZzx = zzto.zzB((String) objZzf);
                            i = iZzD4 + iZzx;
                            i2 += i;
                        }
                    }
                    break;
                case 9:
                    if (zzQ(t, i3)) {
                        iZzo = zzwz.zzo(i4, zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
                case 10:
                    if (zzQ(t, i3)) {
                        zztd zztdVar = (zztd) zzxy.zzf(t, j);
                        iZzD6 = zzto.zzD(i4 << 3);
                        iZzd = zztdVar.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i = iZzD6 + iZzD7 + iZzd;
                        i2 += i;
                    }
                    break;
                case 11:
                    if (zzQ(t, i3)) {
                        int iZzc2 = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD(iZzc2);
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 12:
                    if (zzQ(t, i3)) {
                        int iZzc3 = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzc3);
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 13:
                    if (zzQ(t, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 14:
                    if (zzQ(t, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 15:
                    if (zzQ(t, i3)) {
                        int iZzc4 = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD((iZzc4 >> 31) ^ (iZzc4 + iZzc4));
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 16:
                    if (zzQ(t, i3)) {
                        long jZzd3 = zzxy.zzd(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzE((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 17:
                    if (zzQ(t, i3)) {
                        iZzo = zzto.zzv(i4, (zzwk) zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
                case 18:
                    iZzo = zzwz.zzh(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 19:
                    iZzo = zzwz.zzf(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 20:
                    iZzo = zzwz.zzm(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 21:
                    iZzo = zzwz.zzx(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 22:
                    iZzo = zzwz.zzk(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 23:
                    iZzo = zzwz.zzh(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 24:
                    iZzo = zzwz.zzf(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 25:
                    iZzo = zzwz.zza(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 26:
                    iZzo = zzwz.zzu(i4, (List) zzxy.zzf(t, j));
                    i2 += iZzo;
                    break;
                case 27:
                    iZzo = zzwz.zzp(i4, (List) zzxy.zzf(t, j), zzF(i3));
                    i2 += iZzo;
                    break;
                case 28:
                    iZzo = zzwz.zzc(i4, (List) zzxy.zzf(t, j));
                    i2 += iZzo;
                    break;
                case 29:
                    iZzo = zzwz.zzv(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 30:
                    iZzo = zzwz.zzd(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 31:
                    iZzo = zzwz.zzf(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 32:
                    iZzo = zzwz.zzh(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 33:
                    iZzo = zzwz.zzq(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 34:
                    iZzo = zzwz.zzs(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 35:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 36:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 37:
                    iZzx = zzwz.zzn((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 38:
                    iZzx = zzwz.zzy((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 39:
                    iZzx = zzwz.zzl((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 40:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 41:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 42:
                    iZzx = zzwz.zzb((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 43:
                    iZzx = zzwz.zzw((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 44:
                    iZzx = zzwz.zze((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 45:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 46:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 47:
                    iZzx = zzwz.zzr((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 48:
                    iZzx = zzwz.zzt((List) unsafe.getObject(t, j));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 49:
                    iZzo = zzwz.zzj(i4, (List) zzxy.zzf(t, j), zzF(i3));
                    i2 += iZzo;
                    break;
                case 50:
                    zzwf.zza(i4, zzxy.zzf(t, j), zzH(i3));
                    break;
                case 51:
                    if (zzT(t, i4, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 52:
                    if (zzT(t, i4, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 53:
                    if (zzT(t, i4, i3)) {
                        long jZzD = zzD(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzD);
                        i2 += iZzD3 + iZzE;
                    }
                    break;
                case 54:
                    if (zzT(t, i4, i3)) {
                        long jZzD2 = zzD(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzD2);
                        i2 += iZzD3 + iZzE;
                    }
                    break;
                case 55:
                    if (zzT(t, i4, i3)) {
                        int iZzs = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzs);
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 56:
                    if (zzT(t, i4, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 57:
                    if (zzT(t, i4, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 58:
                    if (zzT(t, i4, i3)) {
                        iZzD5 = zzto.zzD(i4 << 3);
                        iZzo = iZzD5 + 1;
                        i2 += iZzo;
                    }
                    break;
                case 59:
                    if (zzT(t, i4, i3)) {
                        Object objZzf2 = zzxy.zzf(t, j);
                        if (objZzf2 instanceof zztd) {
                            iZzD6 = zzto.zzD(i4 << 3);
                            iZzd = ((zztd) objZzf2).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i = iZzD6 + iZzD7 + iZzd;
                            i2 += i;
                        } else {
                            iZzD4 = zzto.zzD(i4 << 3);
                            iZzx = zzto.zzB((String) objZzf2);
                            i = iZzD4 + iZzx;
                            i2 += i;
                        }
                    }
                    break;
                case 60:
                    if (zzT(t, i4, i3)) {
                        iZzo = zzwz.zzo(i4, zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
                case 61:
                    if (zzT(t, i4, i3)) {
                        zztd zztdVar2 = (zztd) zzxy.zzf(t, j);
                        iZzD6 = zzto.zzD(i4 << 3);
                        iZzd = zztdVar2.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i = iZzD6 + iZzD7 + iZzd;
                        i2 += i;
                    }
                    break;
                case 62:
                    if (zzT(t, i4, i3)) {
                        int iZzs2 = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD(iZzs2);
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 63:
                    if (zzT(t, i4, i3)) {
                        int iZzs3 = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzs3);
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 64:
                    if (zzT(t, i4, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 65:
                    if (zzT(t, i4, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 66:
                    if (zzT(t, i4, i3)) {
                        int iZzs4 = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD((iZzs4 >> 31) ^ (iZzs4 + iZzs4));
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 67:
                    if (zzT(t, i4, i3)) {
                        long jZzD3 = zzD(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzE((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        i = iZzD4 + iZzx;
                        i2 += i;
                    }
                    break;
                case 68:
                    if (zzT(t, i4, i3)) {
                        iZzo = zzto.zzv(i4, (zzwk) zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        return i2 + zzxoVar.zza(zzxoVar.zzd(t));
    }

    private static <T> int zzs(T t, long j) {
        return ((Integer) zzxy.zzf(t, j)).intValue();
    }

    private final <K, V> int zzt(T t, byte[] bArr, int i, int i2, int i3, long j, zzsl zzslVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzH = zzH(i3);
        Object object = unsafe.getObject(t, j);
        if (zzwf.zzb(object)) {
            zzwe<K, V> zzweVarZzb = zzwe.zza().zzb();
            zzwf.zzc(zzweVarZzb, object);
            unsafe.putObject(t, j, zzweVarZzb);
        }
        throw null;
    }

    private final int zzu(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzsl zzslVar) throws IOException {
        Object object;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzsm.zzo(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzsm.zzb(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzsm.zzm(bArr, i, zzslVar);
                unsafe.putObject(t, j, Long.valueOf(zzslVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzsm.zzj(bArr, i, zzslVar);
                unsafe.putObject(t, j, Integer.valueOf(zzslVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzj;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(zzsm.zzo(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzsm.zzb(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzsm.zzm(bArr, i, zzslVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzslVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzsm.zzj(bArr, i, zzslVar);
                int i9 = zzslVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & GroupFlagsKt.HasMovableContentFlag) != 0 && !zzyd.zzf(bArr, iZzj2, iZzj2 + i9)) {
                        throw zzvk.zzd();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZzj2, i9, zzvi.zza));
                    iZzj2 += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZzd = zzsm.zzd(zzF(i8), bArr, i, i2, zzslVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzslVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzvi.zzg(object, zzslVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzd;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzsm.zza(bArr, i, zzslVar);
                unsafe.putObject(t, j, zzslVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzsm.zzj(bArr, i, zzslVar);
                int i10 = zzslVar.zza;
                zzvd zzvdVarZzE = zzE(i8);
                if (zzvdVarZzE != null && !zzvdVarZzE.zza(i10)) {
                    zzd(t).zzh(i3, Long.valueOf(i10));
                    return iZzj3;
                }
                unsafe.putObject(t, j, Integer.valueOf(i10));
                unsafe.putInt(t, j2, i4);
                return iZzj3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iZzj4 = zzsm.zzj(bArr, i, zzslVar);
                unsafe.putObject(t, j, Integer.valueOf(zztj.zzs(zzslVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzsm.zzm(bArr, i, zzslVar);
                unsafe.putObject(t, j, Long.valueOf(zztj.zzt(zzslVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzm3;
            case 68:
                if (i5 == 3) {
                    int iZzc = zzsm.zzc(zzF(i8), bArr, i, i2, (i3 & (-8)) | 4, zzslVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzslVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzvi.zzg(object, zzslVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzc;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008d. Please report as an issue. */
    private final int zzv(T t, byte[] bArr, int i, int i2, zzsl zzslVar) throws IOException {
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iZzj;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        zzwn<T> zzwnVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i16 = i2;
        zzsl zzslVar2 = zzslVar;
        Unsafe unsafe2 = zzb;
        int i17 = -1;
        int i18 = i;
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        int i22 = 1048575;
        while (i18 < i16) {
            int iZzk = i18 + 1;
            int i23 = bArr2[i18];
            if (i23 < 0) {
                iZzk = zzsm.zzk(i23, bArr2, iZzk, zzslVar2);
                i23 = zzslVar2.zza;
            }
            int i24 = iZzk;
            int i25 = i23 >>> 3;
            int i26 = i23 & 7;
            int iZzy = i25 > i19 ? zzwnVar.zzy(i25, i20 / 3) : zzwnVar.zzx(i25);
            if (iZzy == i17) {
                t = t2;
                unsafe = unsafe2;
                i3 = i23;
                i4 = i17;
                i5 = i24;
                i6 = i25;
                i7 = 0;
            } else {
                int i27 = zzwnVar.zzc[iZzy + 1];
                int iZzB = zzB(i27);
                int i28 = i23;
                int i29 = iZzy;
                long j = i27 & 1048575;
                if (iZzB <= 17) {
                    int i30 = zzwnVar.zzc[i29 + 2];
                    int i31 = 1 << (i30 >>> 20);
                    int i32 = i30 & 1048575;
                    if (i32 != i22) {
                        if (i22 != 1048575) {
                            unsafe2.putInt(t2, i22, i21);
                            i10 = i32;
                            i9 = 1048575;
                        } else {
                            i9 = 1048575;
                            i10 = i32;
                        }
                        if (i10 != i9) {
                            i21 = unsafe2.getInt(t2, i10);
                        }
                        i22 = i10;
                    }
                    switch (iZzB) {
                        case 0:
                            i8 = i29;
                            if (i26 != 1) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                zzxy.zzo(t2, j, Double.longBitsToDouble(zzsm.zzo(bArr2, i24)));
                                i18 = i24 + 8;
                                i21 |= i31;
                                bArr2 = bArr;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 1:
                            i8 = i29;
                            if (i26 != 5) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                zzxy.zzp(t2, j, Float.intBitsToFloat(zzsm.zzb(bArr2, i24)));
                                i18 = i24 + 4;
                                i21 |= i31;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                int iZzm = zzsm.zzm(bArr2, i24, zzslVar2);
                                Unsafe unsafe3 = unsafe2;
                                T t3 = t2;
                                unsafe3.putLong(t3, j, zzslVar2.zzb);
                                unsafe2 = unsafe3;
                                t2 = t3;
                                i21 |= i31;
                                i18 = iZzm;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                                i16 = i2;
                            }
                            break;
                        case 4:
                        case 11:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzsm.zzj(bArr2, i24, zzslVar2);
                                unsafe2.putInt(t2, j, zzslVar2.zza);
                                i21 |= i31;
                                i16 = i2;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i8 = i29;
                            if (i26 != 1) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                T t4 = t2;
                                unsafe4.putLong(t4, j, zzsm.zzo(bArr2, i24));
                                unsafe2 = unsafe4;
                                t2 = t4;
                                i18 = i24 + 8;
                                i21 |= i31;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i8 = i29;
                            if (i26 != 5) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                unsafe2.putInt(t2, j, zzsm.zzb(bArr2, i24));
                                i18 = i24 + 4;
                                i21 |= i31;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 7:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                int iZzm2 = zzsm.zzm(bArr2, i24, zzslVar2);
                                zzxy.zzm(t2, j, zzslVar2.zzb != 0);
                                i21 |= i31;
                                i18 = iZzm2;
                                i16 = i2;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 8:
                            i8 = i29;
                            if (i26 != 2) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = (i27 & GroupFlagsKt.HasMovableContentFlag) == 0 ? zzsm.zzg(bArr2, i24, zzslVar2) : zzsm.zzh(bArr2, i24, zzslVar2);
                                unsafe2.putObject(t2, j, zzslVar2.zzc);
                                i21 |= i31;
                                i16 = i2;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 9:
                            i8 = i29;
                            if (i26 != 2) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzsm.zzd(zzwnVar.zzF(i8), bArr2, i24, i16, zzslVar2);
                                Object object = unsafe2.getObject(t2, j);
                                if (object == null) {
                                    unsafe2.putObject(t2, j, zzslVar2.zzc);
                                } else {
                                    unsafe2.putObject(t2, j, zzvi.zzg(object, zzslVar2.zzc));
                                }
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 10:
                            i8 = i29;
                            if (i26 != 2) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzsm.zza(bArr2, i24, zzslVar2);
                                unsafe2.putObject(t2, j, zzslVar2.zzc);
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 12:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzsm.zzj(bArr2, i24, zzslVar2);
                                unsafe2.putInt(t2, j, zzslVar2.zza);
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 15:
                            i8 = i29;
                            if (i26 != 0) {
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                iZzj = zzsm.zzj(bArr2, i24, zzslVar2);
                                unsafe2.putInt(t2, j, zztj.zzs(zzslVar2.zza));
                                i21 |= i31;
                                i18 = iZzj;
                                i20 = i8;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        case 16:
                            if (i26 != 0) {
                                i8 = i29;
                                i3 = i28 == true ? 1 : 0;
                                t = t2;
                                unsafe = unsafe2;
                                i5 = i24;
                                i6 = i25;
                                i4 = -1;
                                i7 = i8;
                            } else {
                                int iZzm3 = zzsm.zzm(bArr2, i24, zzslVar2);
                                Unsafe unsafe5 = unsafe2;
                                T t5 = t2;
                                unsafe5.putLong(t5, j, zztj.zzt(zzslVar2.zzb));
                                unsafe2 = unsafe5;
                                t2 = t5;
                                i21 |= i31;
                                i18 = iZzm3;
                                i20 = i29;
                                i19 = i25;
                                i17 = -1;
                            }
                            break;
                        default:
                            i8 = i29;
                            i3 = i28 == true ? 1 : 0;
                            t = t2;
                            unsafe = unsafe2;
                            i5 = i24;
                            i6 = i25;
                            i4 = -1;
                            i7 = i8;
                            break;
                    }
                } else if (iZzB != 27) {
                    Unsafe unsafe6 = unsafe2;
                    if (iZzB <= 49) {
                        i11 = i21;
                        unsafe = unsafe6;
                        i4 = -1;
                        i14 = i22;
                        int iZzw = zzwnVar.zzw(t, bArr, i24, i2, i28 == true ? 1 : 0, i25, i26, i29, i27, iZzB, j, zzslVar);
                        i15 = i28 == true ? 1 : 0;
                        i13 = i25;
                        i7 = i29;
                        if (iZzw != i24) {
                            zzwnVar = this;
                            t2 = t;
                            i16 = i2;
                            zzslVar2 = zzslVar;
                            i18 = iZzw;
                            i19 = i13;
                            i20 = i7;
                            i22 = i14;
                            i17 = -1;
                            unsafe2 = unsafe;
                            i21 = i11;
                            bArr2 = bArr;
                        } else {
                            i5 = iZzw;
                            i6 = i13;
                            i3 = i15;
                            i22 = i14;
                            i21 = i11;
                        }
                    } else {
                        i7 = i29;
                        i11 = i21;
                        unsafe = unsafe6;
                        i4 = -1;
                        i12 = i24;
                        i14 = i22;
                        i13 = i25;
                        i15 = i28 == true ? 1 : 0;
                        if (iZzB != 50) {
                            i6 = i13;
                            int iZzu = zzu(t, bArr, i12, i2, i15 == true ? 1 : 0, i6, i26, i27, iZzB, j, i7, zzslVar);
                            t = t;
                            if (iZzu != i12) {
                                zzwnVar = this;
                                zzslVar2 = zzslVar;
                                i19 = i6;
                                i18 = iZzu;
                                t2 = t;
                                i20 = i7;
                                i22 = i14;
                                i17 = -1;
                                unsafe2 = unsafe;
                                i21 = i11;
                                bArr2 = bArr;
                                i16 = i2;
                            } else {
                                i3 = i15 == true ? 1 : 0;
                                i5 = iZzu;
                                i22 = i14;
                                i21 = i11;
                            }
                        } else if (i26 == 2) {
                            int iZzt = zzt(t, bArr, i12, i2, i7, j, zzslVar);
                            if (iZzt != i12) {
                                zzwnVar = this;
                                t2 = t;
                                bArr2 = bArr;
                                i16 = i2;
                                zzslVar2 = zzslVar;
                                i18 = iZzt;
                                i19 = i13;
                                i20 = i7;
                                i22 = i14;
                                i17 = -1;
                                unsafe2 = unsafe;
                                i21 = i11;
                            } else {
                                i5 = iZzt;
                                i6 = i13;
                                i3 = i15;
                                i22 = i14;
                                i21 = i11;
                            }
                        } else {
                            i5 = i12;
                            i6 = i13;
                            i3 = i15;
                            i22 = i14;
                            i21 = i11;
                        }
                    }
                } else if (i26 == 2) {
                    zzvh zzvhVarZzd = (zzvh) unsafe2.getObject(t2, j);
                    if (!zzvhVarZzd.zzc()) {
                        int size = zzvhVarZzd.size();
                        zzvhVarZzd = zzvhVarZzd.zzd(size == 0 ? 10 : size + size);
                        unsafe2.putObject(t2, j, zzvhVarZzd);
                    }
                    int iZze = zzsm.zze(zzwnVar.zzF(i29), i28 == true ? 1 : 0, bArr, i24, i2, zzvhVarZzd, zzslVar2);
                    bArr2 = bArr;
                    zzslVar2 = zzslVar;
                    i18 = iZze;
                    i20 = i29;
                    i19 = i25;
                    unsafe2 = unsafe2;
                    i17 = -1;
                    t2 = t;
                    i16 = i2;
                } else {
                    i11 = i21;
                    i12 = i24;
                    i13 = i25;
                    unsafe = unsafe2;
                    i4 = -1;
                    i7 = i29;
                    i14 = i22;
                    i15 = i28 == true ? 1 : 0;
                    i5 = i12;
                    i6 = i13;
                    i3 = i15;
                    i22 = i14;
                    i21 = i11;
                }
            }
            int iZzi = zzsm.zzi(i3 == true ? 1 : 0, bArr, i5, i2, zzd(t), zzslVar);
            bArr2 = bArr;
            zzslVar2 = zzslVar;
            i19 = i6;
            t2 = t;
            i20 = i7;
            i17 = i4;
            unsafe2 = unsafe;
            i16 = i2;
            i18 = iZzi;
            zzwnVar = this;
        }
        Unsafe unsafe7 = unsafe2;
        int i33 = i16;
        int i34 = i22;
        int i35 = i21;
        T t6 = t2;
        if (i34 != 1048575) {
            unsafe7.putInt(t6, i34, i35);
        }
        if (i18 == i33) {
            return i18;
        }
        throw zzvk.zzg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zzw(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzsl zzslVar) throws IOException {
        int iZzl;
        byte[] bArr2 = bArr;
        int i8 = i2;
        Unsafe unsafe = zzb;
        zzvh zzvhVarZzd = (zzvh) unsafe.getObject(t, j2);
        if (!zzvhVarZzd.zzc()) {
            int size = zzvhVarZzd.size();
            zzvhVarZzd = zzvhVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzvhVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzug zzugVar = (zzug) zzvhVarZzd;
                    int iZzj = zzsm.zzj(bArr2, i, zzslVar);
                    int i9 = zzslVar.zza + iZzj;
                    while (iZzj < i9) {
                        zzugVar.zze(Double.longBitsToDouble(zzsm.zzo(bArr2, iZzj)));
                        iZzj += 8;
                    }
                    if (iZzj == i9) {
                        return iZzj;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 1) {
                    zzug zzugVar2 = (zzug) zzvhVarZzd;
                    zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, i)));
                    int i10 = i + 8;
                    while (i10 < i8) {
                        int iZzj2 = zzsm.zzj(bArr2, i10, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return i10;
                        }
                        zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr2, iZzj2)));
                        i10 = iZzj2 + 8;
                    }
                    return i10;
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzuq zzuqVar = (zzuq) zzvhVarZzd;
                    int iZzj3 = zzsm.zzj(bArr2, i, zzslVar);
                    int i11 = zzslVar.zza + iZzj3;
                    while (iZzj3 < i11) {
                        zzuqVar.zze(Float.intBitsToFloat(zzsm.zzb(bArr2, iZzj3)));
                        iZzj3 += 4;
                    }
                    if (iZzj3 == i11) {
                        return iZzj3;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 5) {
                    zzuq zzuqVar2 = (zzuq) zzvhVarZzd;
                    zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, i)));
                    int i12 = i + 4;
                    while (i12 < i8) {
                        int iZzj4 = zzsm.zzj(bArr2, i12, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return i12;
                        }
                        zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr2, iZzj4)));
                        i12 = iZzj4 + 4;
                    }
                    return i12;
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzvz zzvzVar = (zzvz) zzvhVarZzd;
                    int iZzj5 = zzsm.zzj(bArr2, i, zzslVar);
                    int i13 = zzslVar.zza + iZzj5;
                    while (iZzj5 < i13) {
                        iZzj5 = zzsm.zzm(bArr2, iZzj5, zzslVar);
                        zzvzVar.zzf(zzslVar.zzb);
                    }
                    if (iZzj5 == i13) {
                        return iZzj5;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzvz zzvzVar2 = (zzvz) zzvhVarZzd;
                    int iZzm = zzsm.zzm(bArr2, i, zzslVar);
                    zzvzVar2.zzf(zzslVar.zzb);
                    while (iZzm < i8) {
                        int iZzj6 = zzsm.zzj(bArr2, iZzm, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzsm.zzm(bArr2, iZzj6, zzslVar);
                        zzvzVar2.zzf(zzslVar.zzb);
                    }
                    return iZzm;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzsm.zzf(bArr2, i, zzvhVarZzd, zzslVar);
                }
                if (i5 == 0) {
                    return zzsm.zzl(i3, bArr2, i, i8, zzvhVarZzd, zzslVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzvz zzvzVar3 = (zzvz) zzvhVarZzd;
                    int iZzj7 = zzsm.zzj(bArr2, i, zzslVar);
                    int i14 = zzslVar.zza + iZzj7;
                    while (iZzj7 < i14) {
                        zzvzVar3.zzf(zzsm.zzo(bArr2, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i14) {
                        return iZzj7;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 1) {
                    zzvz zzvzVar4 = (zzvz) zzvhVarZzd;
                    zzvzVar4.zzf(zzsm.zzo(bArr, i));
                    int i15 = i + 8;
                    while (i15 < i8) {
                        int iZzj8 = zzsm.zzj(bArr2, i15, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return i15;
                        }
                        zzvzVar4.zzf(zzsm.zzo(bArr2, iZzj8));
                        i15 = iZzj8 + 8;
                    }
                    return i15;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzva zzvaVar = (zzva) zzvhVarZzd;
                    int iZzj9 = zzsm.zzj(bArr2, i, zzslVar);
                    int i16 = zzslVar.zza + iZzj9;
                    while (iZzj9 < i16) {
                        zzvaVar.zzh(zzsm.zzb(bArr2, iZzj9));
                        iZzj9 += 4;
                    }
                    if (iZzj9 == i16) {
                        return iZzj9;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 5) {
                    zzva zzvaVar2 = (zzva) zzvhVarZzd;
                    zzvaVar2.zzh(zzsm.zzb(bArr, i));
                    int i17 = i + 4;
                    while (i17 < i8) {
                        int iZzj10 = zzsm.zzj(bArr2, i17, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return i17;
                        }
                        zzvaVar2.zzh(zzsm.zzb(bArr2, iZzj10));
                        i17 = iZzj10 + 4;
                    }
                    return i17;
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzsr zzsrVar = (zzsr) zzvhVarZzd;
                    int iZzj11 = zzsm.zzj(bArr2, i, zzslVar);
                    int i18 = zzslVar.zza + iZzj11;
                    while (iZzj11 < i18) {
                        iZzj11 = zzsm.zzm(bArr2, iZzj11, zzslVar);
                        zzsrVar.zze(zzslVar.zzb != 0);
                    }
                    if (iZzj11 == i18) {
                        return iZzj11;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzsr zzsrVar2 = (zzsr) zzvhVarZzd;
                    int iZzm2 = zzsm.zzm(bArr2, i, zzslVar);
                    zzsrVar2.zze(zzslVar.zzb != 0);
                    while (iZzm2 < i8) {
                        int iZzj12 = zzsm.zzj(bArr2, iZzm2, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzsm.zzm(bArr2, iZzj12, zzslVar);
                        zzsrVar2.zze(zzslVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return i;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZzj13 = zzsm.zzj(bArr2, i, zzslVar);
                        int i19 = zzslVar.zza;
                        if (i19 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i19 == 0) {
                            zzvhVarZzd.add("");
                        } else {
                            zzvhVarZzd.add(new String(bArr2, iZzj13, i19, zzvi.zza));
                            iZzj13 += i19;
                        }
                        while (iZzj13 < i8) {
                            int iZzj14 = zzsm.zzj(bArr2, iZzj13, zzslVar);
                            if (i3 != zzslVar.zza) {
                                return iZzj13;
                            }
                            iZzj13 = zzsm.zzj(bArr2, iZzj14, zzslVar);
                            int i20 = zzslVar.zza;
                            if (i20 < 0) {
                                throw zzvk.zzf();
                            }
                            if (i20 == 0) {
                                zzvhVarZzd.add("");
                            } else {
                                zzvhVarZzd.add(new String(bArr2, iZzj13, i20, zzvi.zza));
                                iZzj13 += i20;
                            }
                        }
                        return iZzj13;
                    }
                    int iZzj15 = zzsm.zzj(bArr2, i, zzslVar);
                    int i21 = zzslVar.zza;
                    if (i21 < 0) {
                        throw zzvk.zzf();
                    }
                    if (i21 == 0) {
                        zzvhVarZzd.add("");
                    } else {
                        int i22 = iZzj15 + i21;
                        if (!zzyd.zzf(bArr2, iZzj15, i22)) {
                            throw zzvk.zzd();
                        }
                        zzvhVarZzd.add(new String(bArr2, iZzj15, i21, zzvi.zza));
                        iZzj15 = i22;
                    }
                    while (iZzj15 < i8) {
                        int iZzj16 = zzsm.zzj(bArr2, iZzj15, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzj15;
                        }
                        iZzj15 = zzsm.zzj(bArr2, iZzj16, zzslVar);
                        int i23 = zzslVar.zza;
                        if (i23 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i23 == 0) {
                            zzvhVarZzd.add("");
                        } else {
                            int i24 = iZzj15 + i23;
                            if (!zzyd.zzf(bArr2, iZzj15, i24)) {
                                throw zzvk.zzd();
                            }
                            zzvhVarZzd.add(new String(bArr2, iZzj15, i23, zzvi.zza));
                            iZzj15 = i24;
                        }
                    }
                    return iZzj15;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return zzsm.zze(zzF(i6), i3, bArr2, i, i8, zzvhVarZzd, zzslVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int iZzj17 = zzsm.zzj(bArr2, i, zzslVar);
                    int i25 = zzslVar.zza;
                    if (i25 < 0) {
                        throw zzvk.zzf();
                    }
                    if (i25 > bArr2.length - iZzj17) {
                        throw zzvk.zzj();
                    }
                    if (i25 == 0) {
                        zzvhVarZzd.add(zztd.zzb);
                    } else {
                        zzvhVarZzd.add(zztd.zzn(bArr2, iZzj17, i25));
                        iZzj17 += i25;
                    }
                    while (iZzj17 < i8) {
                        int iZzj18 = zzsm.zzj(bArr2, iZzj17, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzsm.zzj(bArr2, iZzj18, zzslVar);
                        int i26 = zzslVar.zza;
                        if (i26 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i26 > bArr2.length - iZzj17) {
                            throw zzvk.zzj();
                        }
                        if (i26 == 0) {
                            zzvhVarZzd.add(zztd.zzb);
                        } else {
                            zzvhVarZzd.add(zztd.zzn(bArr2, iZzj17, i26));
                            iZzj17 += i26;
                        }
                    }
                    return iZzj17;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZzl = zzsm.zzl(i3, bArr2, i, i8, zzvhVarZzd, zzslVar);
                    }
                    return i;
                }
                iZzl = zzsm.zzf(bArr2, i, zzvhVarZzd, zzslVar);
                zzuz zzuzVar = (zzuz) t;
                zzxp zzxpVar = zzuzVar.zzc;
                if (zzxpVar == zzxp.zzc()) {
                    zzxpVar = null;
                }
                Object objZzC = zzwz.zzC(i4, zzvhVarZzd, zzE(i6), zzxpVar, this.zzo);
                if (objZzC == null) {
                    return iZzl;
                }
                zzuzVar.zzc = (zzxp) objZzC;
                return iZzl;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzva zzvaVar3 = (zzva) zzvhVarZzd;
                    int iZzj19 = zzsm.zzj(bArr2, i, zzslVar);
                    int i27 = zzslVar.zza + iZzj19;
                    while (iZzj19 < i27) {
                        iZzj19 = zzsm.zzj(bArr2, iZzj19, zzslVar);
                        zzvaVar3.zzh(zztj.zzs(zzslVar.zza));
                    }
                    if (iZzj19 == i27) {
                        return iZzj19;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzva zzvaVar4 = (zzva) zzvhVarZzd;
                    int iZzj20 = zzsm.zzj(bArr2, i, zzslVar);
                    zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    while (iZzj20 < i8) {
                        int iZzj21 = zzsm.zzj(bArr2, iZzj20, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzj20;
                        }
                        iZzj20 = zzsm.zzj(bArr2, iZzj21, zzslVar);
                        zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    }
                    return iZzj20;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzvz zzvzVar5 = (zzvz) zzvhVarZzd;
                    int iZzj22 = zzsm.zzj(bArr2, i, zzslVar);
                    int i28 = zzslVar.zza + iZzj22;
                    while (iZzj22 < i28) {
                        iZzj22 = zzsm.zzm(bArr2, iZzj22, zzslVar);
                        zzvzVar5.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    if (iZzj22 == i28) {
                        return iZzj22;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzvz zzvzVar6 = (zzvz) zzvhVarZzd;
                    int iZzm3 = zzsm.zzm(bArr2, i, zzslVar);
                    zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    while (iZzm3 < i8) {
                        int iZzj23 = zzsm.zzj(bArr2, iZzm3, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzsm.zzm(bArr2, iZzj23, zzslVar);
                        zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    return iZzm3;
                }
                return i;
            default:
                if (i5 == 3) {
                    zzwx zzwxVarZzF = zzF(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int iZzc = zzsm.zzc(zzwxVarZzF, bArr2, i, i8, i29, zzslVar);
                    zzvhVarZzd.add(zzslVar.zzc);
                    while (iZzc < i8) {
                        int iZzj24 = zzsm.zzj(bArr2, iZzc, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzsm.zzc(zzwxVarZzF, bArr2, iZzj24, i8, i29, zzslVar);
                        zzvhVarZzd.add(zzslVar.zzc);
                        bArr2 = bArr;
                        i8 = i2;
                    }
                    return iZzc;
                }
                return i;
        }
    }

    private final int zzx(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, 0);
    }

    private final int zzy(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, i2);
    }

    private final int zzz(int i) {
        return this.zzc[i + 2];
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t) {
        return this.zzj ? zzr(t) : zzq(t);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t) {
        int i;
        int iZzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzC = zzC(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzC;
            int iHashCode = 37;
            switch (zzB(iZzC)) {
                case 0:
                    i = i2 * 53;
                    iZzc = zzvi.zzc(Double.doubleToLongBits(zzxy.zza(t, j)));
                    i2 = i + iZzc;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzc = Float.floatToIntBits(zzxy.zzb(t, j));
                    i2 = i + iZzc;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzc = zzxy.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzc = zzxy.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzc = zzvi.zza(zzxy.zzw(t, j));
                    i2 = i + iZzc;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzc = ((String) zzxy.zzf(t, j)).hashCode();
                    i2 = i + iZzc;
                    break;
                case 9:
                    Object objZzf = zzxy.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzc = zzxy.zzf(t, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzc = zzxy.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzc = zzxy.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzc = zzxy.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzc = zzxy.zzc(t, j);
                    i2 = i + iZzc;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i2 = i + iZzc;
                    break;
                case 17:
                    Object objZzf2 = zzxy.zzf(t, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZzc = zzxy.zzf(t, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzc = zzxy.zzf(t, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 51:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zzc(Double.doubleToLongBits(zzo(t, j)));
                        i2 = i + iZzc;
                    }
                    break;
                case 52:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = Float.floatToIntBits(zzp(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 53:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 54:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 55:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzs(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 56:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 57:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzs(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 58:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zza(zzU(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 59:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = ((String) zzxy.zzf(t, j)).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
                case 60:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzxy.zzf(t, j).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
                case 61:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzxy.zzf(t, j).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
                case 62:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzs(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 63:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzs(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 64:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzs(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 65:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 66:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzs(t, j);
                        i2 = i + iZzc;
                    }
                    break;
                case 67:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i2 = i + iZzc;
                    }
                    break;
                case 68:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzxy.zzf(t, j).hashCode();
                        i2 = i + iZzc;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzo.zzd(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzp.zzb(t).zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0548  */
    /* JADX WARN: Code duplicated, block: B:186:0x054d  */
    final int zzc(T t, byte[] bArr, int i, int i2, int i3, zzsl zzslVar) throws IOException {
        Unsafe unsafe;
        int i4;
        int i5;
        int iZzi;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Object objValueOf;
        int iOrdinal;
        Object objZze;
        int i11;
        boolean z;
        int i12;
        Unsafe unsafe2;
        Unsafe unsafe3;
        int i13;
        int i14;
        zzwn<T> zzwnVar = this;
        T t2 = t;
        bArr = bArr;
        int i15 = i2;
        zzslVar = zzslVar;
        Unsafe unsafe4 = zzb;
        int iZzc = i;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        int i20 = 1048575;
        while (true) {
            if (iZzc < i15) {
                int iZzk = iZzc + 1;
                int i21 = bArr[iZzc];
                if (i21 < 0) {
                    iZzk = zzsm.zzk(i21, bArr, iZzk, zzslVar);
                    i21 = zzslVar.zza;
                }
                int i22 = iZzk;
                int i23 = i21;
                int i24 = i22;
                int i25 = (i23 == true ? 1 : 0) >>> 3;
                int i26 = (i23 == true ? 1 : 0) & 7;
                int iZzy = i25 > i19 ? zzwnVar.zzy(i25, i17 / 3) : zzwnVar.zzx(i25);
                boolean z2 = true;
                if (iZzy == -1) {
                    i3 = i3;
                    this = zzwnVar;
                    unsafe = unsafe4;
                    iZzi = i24;
                    i5 = i20;
                    i6 = i25;
                    i7 = 0;
                    t = t2;
                    i8 = i23 == true ? 1 : 0;
                } else {
                    int i27 = zzwnVar.zzc[iZzy + 1];
                    int iZzB = zzB(i27);
                    int i28 = iZzy;
                    long j = i27 & 1048575;
                    if (iZzB <= 17) {
                        int i29 = zzwnVar.zzc[i28 + 2];
                        int i30 = 1 << (i29 >>> 20);
                        int i31 = i29 & 1048575;
                        if (i31 != i20) {
                            if (i20 != 1048575) {
                                unsafe4.putInt(t2, i20, i18);
                            }
                            i18 = unsafe4.getInt(t2, i31);
                            i20 = i31;
                        }
                        switch (iZzB) {
                            case 0:
                                i11 = i24;
                                i5 = i20;
                                z = true;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                t = t2;
                                unsafe2 = unsafe4;
                                if (i26 == 1) {
                                    zzxy.zzo(t, j, Double.longBitsToDouble(zzsm.zzo(bArr, i11)));
                                    iZzc = i11 + 8;
                                    i18 |= i30;
                                    unsafe4 = unsafe2;
                                    t2 = t;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    unsafe3 = unsafe2;
                                    i24 = i11;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 1:
                                i13 = i24;
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                t = t2;
                                unsafe2 = unsafe4;
                                if (i26 == 5) {
                                    zzxy.zzp(t, j, Float.intBitsToFloat(zzsm.zzb(bArr, i13)));
                                    iZzc = i13 + 4;
                                    i18 |= i30;
                                    unsafe4 = unsafe2;
                                    t2 = t;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    unsafe3 = unsafe2;
                                    i24 = i13;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 2:
                            case 3:
                                i13 = i24;
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 0) {
                                    int iZzm = zzsm.zzm(bArr, i13, zzslVar);
                                    Unsafe unsafe5 = unsafe4;
                                    T t3 = t2;
                                    unsafe5.putLong(t3, j, zzslVar.zzb);
                                    t = t3;
                                    i18 |= i30;
                                    unsafe4 = unsafe5;
                                    iZzc = iZzm;
                                    t2 = t;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    i24 = i13;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 4:
                            case 11:
                                i13 = i24;
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 0) {
                                    int iZzj = zzsm.zzj(bArr, i13, zzslVar);
                                    unsafe4.putInt(t2, j, zzslVar.zza);
                                    i18 |= i30;
                                    iZzc = iZzj;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    i24 = i13;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 5:
                            case 14:
                                i5 = i20;
                                z = true;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 1) {
                                    Unsafe unsafe6 = unsafe4;
                                    T t4 = t2;
                                    unsafe6.putLong(t4, j, zzsm.zzo(bArr, i24));
                                    unsafe4 = unsafe6;
                                    t2 = t4;
                                    iZzc = i24 + 8;
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 6:
                            case 13:
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 5) {
                                    unsafe4.putInt(t2, j, zzsm.zzb(bArr, i24));
                                    iZzc = i24 + 4;
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 7:
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 0) {
                                    iZzc = zzsm.zzm(bArr, i24, zzslVar);
                                    zzxy.zzm(t2, j, zzslVar.zzb != 0);
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 8:
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 2) {
                                    iZzc = (536870912 & i27) == 0 ? zzsm.zzg(bArr, i24, zzslVar) : zzsm.zzh(bArr, i24, zzslVar);
                                    unsafe4.putObject(t2, j, zzslVar.zzc);
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 9:
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 2) {
                                    iZzc = zzsm.zzd(zzwnVar.zzF(i12), bArr, i24, i15, zzslVar);
                                    if ((i18 & i30) == 0) {
                                        unsafe4.putObject(t2, j, zzslVar.zzc);
                                    } else {
                                        unsafe4.putObject(t2, j, zzvi.zzg(unsafe4.getObject(t2, j), zzslVar.zzc));
                                    }
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 10:
                                i5 = i20;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 2) {
                                    iZzc = zzsm.zza(bArr, i24, zzslVar);
                                    unsafe4.putObject(t2, j, zzslVar.zzc);
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                } else {
                                    t = t2;
                                    unsafe3 = unsafe4;
                                    z = true;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 12:
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 0) {
                                    iZzc = zzsm.zzj(bArr, i24, zzslVar);
                                    int i32 = zzslVar.zza;
                                    zzvd zzvdVarZzE = zzwnVar.zzE(i12);
                                    if (zzvdVarZzE == null || zzvdVarZzE.zza(i32)) {
                                        unsafe4.putInt(t2, j, i32);
                                        i18 |= i30;
                                    } else {
                                        zzd(t2).zzh(i8 == true ? 1 : 0, Long.valueOf(i32));
                                    }
                                    i16 = i8;
                                    i17 = i12;
                                    i19 = i25;
                                } else {
                                    unsafe3 = unsafe4;
                                    i5 = i20;
                                    z = true;
                                    t = t2;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 15:
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                if (i26 == 0) {
                                    iZzc = zzsm.zzj(bArr, i24, zzslVar);
                                    unsafe4.putInt(t2, j, zztj.zzs(zzslVar.zza));
                                    i18 |= i30;
                                    i16 = i8;
                                    i17 = i12;
                                    i19 = i25;
                                } else {
                                    unsafe3 = unsafe4;
                                    i5 = i20;
                                    z = true;
                                    t = t2;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            case 16:
                                if (i26 == 0) {
                                    int iZzm2 = zzsm.zzm(bArr, i24, zzslVar);
                                    long jZzt = zztj.zzt(zzslVar.zzb);
                                    Unsafe unsafe7 = unsafe4;
                                    T t5 = t2;
                                    i8 = i23 == true ? 1 : 0;
                                    i12 = i28;
                                    unsafe7.putLong(t5, j, jZzt);
                                    unsafe4 = unsafe7;
                                    t2 = t5;
                                    i18 |= i30;
                                    iZzc = iZzm2;
                                    i16 = i8;
                                    i17 = i12;
                                    i19 = i25;
                                } else {
                                    i8 = i23 == true ? 1 : 0;
                                    i12 = i28;
                                    unsafe3 = unsafe4;
                                    i5 = i20;
                                    z = true;
                                    t = t2;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                            default:
                                i11 = i24;
                                i5 = i20;
                                z = true;
                                i8 = i23 == true ? 1 : 0;
                                i12 = i28;
                                t = t2;
                                unsafe2 = unsafe4;
                                if (i26 == 3) {
                                    iZzc = zzsm.zzc(zzwnVar.zzF(i12), bArr, i11, i15, (i25 << 3) | 4, zzslVar);
                                    if ((i18 & i30) == 0) {
                                        unsafe2.putObject(t, j, zzslVar.zzc);
                                    } else {
                                        unsafe2.putObject(t, j, zzvi.zzg(unsafe2.getObject(t, j), zzslVar.zzc));
                                    }
                                    i18 |= i30;
                                    unsafe4 = unsafe2;
                                    t2 = t;
                                    i16 = i8 == true ? 1 : 0;
                                    i17 = i12;
                                    i20 = i5;
                                    i19 = i25;
                                    i15 = i2;
                                } else {
                                    unsafe3 = unsafe2;
                                    i24 = i11;
                                    i3 = i3;
                                    iZzi = i24;
                                    z2 = z;
                                    unsafe = unsafe3;
                                    i7 = i12;
                                    i6 = i25;
                                    this = zzwnVar;
                                }
                                break;
                        }
                    } else {
                        Unsafe unsafe8 = unsafe4;
                        int i33 = i18;
                        i25 = i25;
                        i8 = i23 == true ? 1 : 0;
                        if (iZzB != 27) {
                            if (iZzB <= 49) {
                                z2 = true;
                                unsafe = unsafe8;
                                i5 = i20;
                                int iZzw = zzwnVar.zzw(t, bArr, i24, i2, i8 == true ? 1 : 0, i25, i26, i28, i27, iZzB, j, zzslVar);
                                i8 = i8 == true ? 1 : 0;
                                i7 = i28;
                                if (iZzw != i24) {
                                    zzwnVar = this;
                                    t2 = t;
                                    i18 = i33;
                                    i15 = i2;
                                    zzslVar = zzslVar;
                                    iZzc = iZzw;
                                    i16 = i8 == true ? 1 : 0;
                                    unsafe4 = unsafe;
                                    i20 = i5;
                                    i17 = i7;
                                    i19 = i25;
                                    bArr = bArr;
                                } else {
                                    this = this;
                                    t = t;
                                    i18 = i33;
                                    zzslVar = zzslVar;
                                    iZzi = iZzw;
                                    i6 = i25;
                                }
                            } else {
                                z2 = true;
                                unsafe = unsafe8;
                                i7 = i28;
                                i14 = i33;
                                i5 = i20;
                                if (iZzB == 50) {
                                    if (i26 == 2) {
                                        int iZzt = zzt(t, bArr, i24, i2, i7, j, zzslVar);
                                        if (iZzt != i24) {
                                            zzwnVar = this;
                                            t2 = t;
                                            bArr = bArr;
                                            i18 = i14;
                                            i15 = i2;
                                            zzslVar = zzslVar;
                                            iZzc = iZzt;
                                            i16 = i8 == true ? 1 : 0;
                                            unsafe4 = unsafe;
                                            i20 = i5;
                                            i17 = i7;
                                            i19 = i25;
                                        } else {
                                            i18 = i14;
                                            iZzi = iZzt;
                                        }
                                    } else {
                                        i18 = i14;
                                        iZzi = i24;
                                    }
                                    i6 = i25;
                                } else {
                                    i6 = i25;
                                    zzslVar = zzslVar;
                                    int iZzu = zzu(t, bArr, i24, i2, i8 == true ? 1 : 0, i6, i26, i27, iZzB, j, i7, zzslVar);
                                    this = this;
                                    t = t;
                                    i18 = i14;
                                    if (iZzu != i24) {
                                        i19 = i6;
                                        iZzc = iZzu;
                                        zzwnVar = this;
                                        t2 = t;
                                        i16 = i8 == true ? 1 : 0;
                                        unsafe4 = unsafe;
                                        i20 = i5;
                                        i17 = i7;
                                        i15 = i2;
                                    } else {
                                        iZzi = iZzu;
                                    }
                                }
                            }
                            i3 = i3;
                        } else if (i26 == 2) {
                            zzvh zzvhVarZzd = (zzvh) unsafe8.getObject(t2, j);
                            if (!zzvhVarZzd.zzc()) {
                                int size = zzvhVarZzd.size();
                                zzvhVarZzd = zzvhVarZzd.zzd(size == 0 ? 10 : size + size);
                                unsafe8.putObject(t2, j, zzvhVarZzd);
                            }
                            zzslVar = zzslVar;
                            iZzc = zzsm.zze(zzwnVar.zzF(i28), i8 == true ? 1 : 0, bArr, i24, i2, zzvhVarZzd, zzslVar);
                            unsafe4 = unsafe8;
                            i16 = i8 == true ? 1 : 0;
                            i17 = i28;
                            i18 = i33;
                            i19 = i25;
                            t2 = t;
                            i15 = i2;
                        } else {
                            z2 = true;
                            unsafe = unsafe8;
                            i7 = i28;
                            i14 = i33;
                            i5 = i20;
                            i18 = i14;
                            iZzi = i24;
                            i6 = i25;
                        }
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    if (!this.zzh || zzslVar.zzd == zzuj.zza()) {
                        iZzi = zzsm.zzi(i8 == true ? 1 : 0, bArr, iZzi, i2, zzd(t), zzslVar);
                        i9 = i2;
                    } else {
                        zzwk zzwkVar = this.zzg;
                        zzxo<?, ?> zzxoVar = this.zzo;
                        zzux zzuxVarZzc = zzslVar.zzd.zzc(zzwkVar, i6);
                        if (zzuxVarZzc == null) {
                            iZzi = zzsm.zzi(i8 == true ? 1 : 0, bArr, iZzi, i2, zzd(t), zzslVar);
                            i10 = i2;
                        } else {
                            i10 = i2;
                            zzuv zzuvVar = (zzuv) t;
                            zzuvVar.zzU();
                            zzuo<zzuw> zzuoVar = zzuvVar.zza;
                            if (zzuxVarZzc.zzd.zzc != zzye.ENUM) {
                                switch (zzuxVarZzc.zzd.zzc) {
                                    case DOUBLE:
                                        objValueOf = Double.valueOf(Double.longBitsToDouble(zzsm.zzo(bArr, iZzi)));
                                        iZzi += 8;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if ((iOrdinal != 9 || iOrdinal == 10) && (objZze = zzuoVar.zze(zzuxVarZzc.zzd)) != null) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case FLOAT:
                                        objValueOf = Float.valueOf(Float.intBitsToFloat(zzsm.zzb(bArr, iZzi)));
                                        iZzi += 4;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        objValueOf = iOrdinal != 9 ? zzvi.zzg(objZze, objValueOf) : zzvi.zzg(objZze, objValueOf);
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case INT64:
                                    case UINT64:
                                        iZzi = zzsm.zzm(bArr, iZzi, zzslVar);
                                        objValueOf = Long.valueOf(zzslVar.zzb);
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case INT32:
                                    case UINT32:
                                        iZzi = zzsm.zzj(bArr, iZzi, zzslVar);
                                        objValueOf = Integer.valueOf(zzslVar.zza);
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case FIXED64:
                                    case SFIXED64:
                                        objValueOf = Long.valueOf(zzsm.zzo(bArr, iZzi));
                                        iZzi += 8;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case FIXED32:
                                    case SFIXED32:
                                        objValueOf = Integer.valueOf(zzsm.zzb(bArr, iZzi));
                                        iZzi += 4;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case BOOL:
                                        iZzi = zzsm.zzm(bArr, iZzi, zzslVar);
                                        if (zzslVar.zzb == 0) {
                                            z2 = false;
                                        }
                                        objValueOf = Boolean.valueOf(z2);
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case STRING:
                                        iZzi = zzsm.zzg(bArr, iZzi, zzslVar);
                                        objValueOf = zzslVar.zzc;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case GROUP:
                                        iZzi = zzsm.zzc(zzwt.zza().zzb(zzuxVarZzc.zzc.getClass()), bArr, iZzi, i10, (i6 << 3) | 4, zzslVar);
                                        objValueOf = zzslVar.zzc;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                    case MESSAGE:
                                        iZzi = zzsm.zzd(zzwt.zza().zzb(zzuxVarZzc.zzc.getClass()), bArr, iZzi, i10, zzslVar);
                                        objValueOf = zzslVar.zzc;
                                        break;
                                    case BYTES:
                                        iZzi = zzsm.zza(bArr, iZzi, zzslVar);
                                        objValueOf = zzslVar.zzc;
                                        break;
                                    case ENUM:
                                        throw new IllegalStateException("Shouldn't reach here.");
                                    case SINT32:
                                        iZzi = zzsm.zzj(bArr, iZzi, zzslVar);
                                        objValueOf = Integer.valueOf(zztj.zzs(zzslVar.zza));
                                        break;
                                    case SINT64:
                                        iZzi = zzsm.zzm(bArr, iZzi, zzslVar);
                                        objValueOf = Long.valueOf(zztj.zzt(zzslVar.zzb));
                                        break;
                                    default:
                                        objValueOf = null;
                                        zzuxVarZzc.zza();
                                        iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                        zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                                        i9 = i2;
                                        break;
                                }
                            } else {
                                iZzi = zzsm.zzj(bArr, iZzi, zzslVar);
                                zzvc<?> zzvcVar = zzuxVarZzc.zzd.zza;
                                if (zzyl.zzc(zzslVar.zza) == null) {
                                    zzxp zzxpVarZze = zzuvVar.zzc;
                                    if (zzxpVarZze == zzxp.zzc()) {
                                        zzxpVarZze = zzxp.zze();
                                        zzuvVar.zzc = zzxpVarZze;
                                    }
                                    zzwz.zzD(i6, zzslVar.zza, zzxpVarZze, zzxoVar);
                                } else {
                                    objValueOf = Integer.valueOf(zzslVar.zza);
                                }
                            }
                            zzuxVarZzc.zza();
                            iOrdinal = zzuxVarZzc.zzd.zzc.ordinal();
                            if (iOrdinal != 9) {
                            }
                            zzuoVar.zzi(zzuxVarZzc.zzd, objValueOf);
                            i9 = i2;
                        }
                        iZzc = iZzi;
                        i9 = i10;
                        bArr = bArr;
                        zzslVar = zzslVar;
                        zzwnVar = this;
                        t2 = t;
                        i16 = i8;
                        unsafe4 = unsafe;
                        i20 = i5;
                        i15 = i9;
                        i19 = i6;
                        i17 = i7;
                    }
                    iZzc = iZzi;
                    bArr = bArr;
                    zzslVar = zzslVar;
                    zzwnVar = this;
                    t2 = t;
                    i16 = i8;
                    unsafe4 = unsafe;
                    i20 = i5;
                    i15 = i9;
                    i19 = i6;
                    i17 = i7;
                } else {
                    i4 = i2;
                    iZzc = iZzi;
                    i16 = i8;
                }
            } else {
                i3 = i3;
                unsafe = unsafe4;
                i4 = i15;
                i5 = i20;
                this = zzwnVar;
                t = t2;
            }
        }
        int i34 = i5;
        if (i34 != 1048575) {
            unsafe.putInt(t, i34, i18);
        }
        for (int i35 = this.zzl; i35 < this.zzm; i35++) {
            this.zzG(t, this.zzk[i35], null, this.zzo);
        }
        if (i3 == 0) {
            if (iZzc != i4) {
                throw zzvk.zzg();
            }
        } else if (iZzc > i4 || i16 != i3) {
            throw zzvk.zzg();
        }
        return iZzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) ((zzuz) this.zzg).zzb(4, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t, zzww zzwwVar, zzuj zzujVar) throws IOException {
        zzujVar.getClass();
        zzxo<?, ?> zzxoVar = this.zzo;
        zzuk<?> zzukVar = this.zzp;
        zzuo zzuoVarZzc = null;
        Object objZze = null;
        while (true) {
            try {
                int iZzc = zzwwVar.zzc();
                int iZzx = zzx(iZzc);
                if (iZzx >= 0) {
                    int iZzC = zzC(iZzx);
                    try {
                        switch (zzB(iZzC)) {
                            case 0:
                                zzxy.zzo(t, iZzC & 1048575, zzwwVar.zza());
                                zzM(t, iZzx);
                                break;
                            case 1:
                                zzxy.zzp(t, iZzC & 1048575, zzwwVar.zzb());
                                zzM(t, iZzx);
                                break;
                            case 2:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzl());
                                zzM(t, iZzx);
                                break;
                            case 3:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzo());
                                zzM(t, iZzx);
                                break;
                            case 4:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzg());
                                zzM(t, iZzx);
                                break;
                            case 5:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzk());
                                zzM(t, iZzx);
                                break;
                            case 6:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzf());
                                zzM(t, iZzx);
                                break;
                            case 7:
                                zzxy.zzm(t, iZzC & 1048575, zzwwVar.zzS());
                                zzM(t, iZzx);
                                break;
                            case 8:
                                zzL(t, iZzC, zzwwVar);
                                zzM(t, iZzx);
                                break;
                            case 9:
                                if (zzQ(t, iZzx)) {
                                    long j = iZzC & 1048575;
                                    zzxy.zzs(t, j, zzvi.zzg(zzxy.zzf(t, j), zzwwVar.zzu(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzu(zzF(iZzx), zzujVar));
                                    zzM(t, iZzx);
                                }
                                break;
                            case 10:
                                zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzq());
                                zzM(t, iZzx);
                                break;
                            case 11:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzj());
                                zzM(t, iZzx);
                                break;
                            case 12:
                                int iZze = zzwwVar.zze();
                                zzvd zzvdVarZzE = zzE(iZzx);
                                if (zzvdVarZzE == null || zzvdVarZzE.zza(iZze)) {
                                    zzxy.zzq(t, iZzC & 1048575, iZze);
                                    zzM(t, iZzx);
                                } else {
                                    objZze = zzwz.zzD(iZzc, iZze, objZze, zzxoVar);
                                }
                                break;
                            case 13:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzh());
                                zzM(t, iZzx);
                                break;
                            case 14:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzm());
                                zzM(t, iZzx);
                                break;
                            case 15:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzi());
                                zzM(t, iZzx);
                                break;
                            case 16:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzn());
                                zzM(t, iZzx);
                                break;
                            case 17:
                                if (zzQ(t, iZzx)) {
                                    long j2 = iZzC & 1048575;
                                    zzxy.zzs(t, j2, zzvi.zzg(zzxy.zzf(t, j2), zzwwVar.zzs(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzs(zzF(iZzx), zzujVar));
                                    zzM(t, iZzx);
                                }
                                break;
                            case 18:
                                zzwwVar.zzA(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 19:
                                zzwwVar.zzE(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 20:
                                zzwwVar.zzH(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 21:
                                zzwwVar.zzR(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 22:
                                zzwwVar.zzG(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 23:
                                zzwwVar.zzD(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 24:
                                zzwwVar.zzC(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 25:
                                zzwwVar.zzy(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 26:
                                boolean zZzP = zzP(iZzC);
                                zzvy zzvyVar = this.zzn;
                                if (zZzP) {
                                    zzwwVar.zzP(zzvyVar.zza(t, iZzC & 1048575));
                                } else {
                                    zzwwVar.zzN(zzvyVar.zza(t, iZzC & 1048575));
                                }
                                break;
                            case 27:
                                zzwwVar.zzI(this.zzn.zza(t, iZzC & 1048575), zzF(iZzx), zzujVar);
                                break;
                            case 28:
                                zzwwVar.zzz(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 29:
                                zzwwVar.zzQ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 30:
                                List<Integer> listZza = this.zzn.zza(t, iZzC & 1048575);
                                zzwwVar.zzB(listZza);
                                objZze = zzwz.zzC(iZzc, listZza, zzE(iZzx), objZze, zzxoVar);
                                break;
                            case 31:
                                zzwwVar.zzJ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 32:
                                zzwwVar.zzK(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 33:
                                zzwwVar.zzL(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 34:
                                zzwwVar.zzM(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 35:
                                zzwwVar.zzA(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 36:
                                zzwwVar.zzE(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 37:
                                zzwwVar.zzH(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 38:
                                zzwwVar.zzR(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 39:
                                zzwwVar.zzG(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 40:
                                zzwwVar.zzD(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 41:
                                zzwwVar.zzC(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 42:
                                zzwwVar.zzy(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 43:
                                zzwwVar.zzQ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzn.zza(t, iZzC & 1048575);
                                zzwwVar.zzB(listZza2);
                                objZze = zzwz.zzC(iZzc, listZza2, zzE(iZzx), objZze, zzxoVar);
                                break;
                            case 45:
                                zzwwVar.zzJ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 46:
                                zzwwVar.zzK(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 47:
                                zzwwVar.zzL(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 48:
                                zzwwVar.zzM(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 49:
                                zzwwVar.zzF(this.zzn.zza(t, iZzC & 1048575), zzF(iZzx), zzujVar);
                                break;
                            case 50:
                                Object objZzH = zzH(iZzx);
                                long jZzC = zzC(iZzx) & 1048575;
                                Object objZzf = zzxy.zzf(t, jZzC);
                                if (objZzf == null) {
                                    objZzf = zzwe.zza().zzb();
                                    zzxy.zzs(t, jZzC, objZzf);
                                } else if (zzwf.zzb(objZzf)) {
                                    Object objZzb = zzwe.zza().zzb();
                                    zzwf.zzc(objZzb, objZzf);
                                    zzxy.zzs(t, jZzC, objZzb);
                                    objZzf = objZzb;
                                }
                                throw null;
                            case 51:
                                zzxy.zzs(t, iZzC & 1048575, Double.valueOf(zzwwVar.zza()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 52:
                                zzxy.zzs(t, iZzC & 1048575, Float.valueOf(zzwwVar.zzb()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 53:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzl()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 54:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzo()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 55:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzg()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 56:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzk()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 57:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzf()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 58:
                                zzxy.zzs(t, iZzC & 1048575, Boolean.valueOf(zzwwVar.zzS()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 59:
                                zzL(t, iZzC, zzwwVar);
                                zzN(t, iZzc, iZzx);
                                break;
                            case 60:
                                if (zzT(t, iZzc, iZzx)) {
                                    long j3 = iZzC & 1048575;
                                    zzxy.zzs(t, j3, zzvi.zzg(zzxy.zzf(t, j3), zzwwVar.zzu(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzu(zzF(iZzx), zzujVar));
                                    zzM(t, iZzx);
                                }
                                zzN(t, iZzc, iZzx);
                                break;
                            case 61:
                                zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzq());
                                zzN(t, iZzc, iZzx);
                                break;
                            case 62:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzj()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 63:
                                int iZze2 = zzwwVar.zze();
                                zzvd zzvdVarZzE2 = zzE(iZzx);
                                if (zzvdVarZzE2 == null || zzvdVarZzE2.zza(iZze2)) {
                                    zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(iZze2));
                                    zzN(t, iZzc, iZzx);
                                } else {
                                    objZze = zzwz.zzD(iZzc, iZze2, objZze, zzxoVar);
                                }
                                break;
                            case 64:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzh()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 65:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzm()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 66:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzi()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 67:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzn()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 68:
                                zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzs(zzF(iZzx), zzujVar));
                                zzN(t, iZzc, iZzx);
                                break;
                            default:
                                if (objZze == null) {
                                    objZze = zzxoVar.zzf();
                                }
                                if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                                    for (int i = this.zzl; i < this.zzm; i++) {
                                        zzG(t, this.zzk[i], objZze, zzxoVar);
                                    }
                                    zzxoVar.zzn(t, (Object) objZze);
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (zzvj unused) {
                        zzxoVar.zzq(zzwwVar);
                        if (objZze == null) {
                            objZze = zzxoVar.zzc(t);
                        }
                        if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                            for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                                zzG(t, this.zzk[i2], objZze, zzxoVar);
                            }
                            if (objZze != null) {
                                zzxoVar.zzn(t, (Object) objZze);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                            zzG(t, this.zzk[i3], objZze, zzxoVar);
                        }
                        if (objZze != null) {
                            zzxoVar.zzn(t, (Object) objZze);
                            return;
                        }
                        return;
                    }
                    Object objZzd = !this.zzh ? null : zzukVar.zzd(zzujVar, this.zzg, iZzc);
                    if (objZzd != null) {
                        if (zzuoVarZzc == null) {
                            zzuoVarZzc = zzukVar.zzc(t);
                        }
                        zzuj zzujVar2 = zzujVar;
                        zzuo zzuoVar = zzuoVarZzc;
                        zzww zzwwVar2 = zzwwVar;
                        objZze = zzukVar.zze(zzwwVar2, objZzd, zzujVar2, zzuoVar, objZze, zzxoVar);
                        zzwwVar = zzwwVar2;
                        zzujVar = zzujVar2;
                        zzuoVarZzc = zzuoVar;
                    } else {
                        zzxoVar.zzq(zzwwVar);
                        if (objZze == null) {
                            objZze = zzxoVar.zzc(t);
                        }
                        if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                            for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                zzG(t, this.zzk[i4], objZze, zzxoVar);
                            }
                            if (objZze != null) {
                                zzxoVar.zzn(t, (Object) objZze);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                    zzG(t, this.zzk[i5], objZze, zzxoVar);
                }
                if (objZze == null) {
                    throw th;
                }
                zzxoVar.zzn(t, (Object) objZze);
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzi(T t, byte[] bArr, int i, int i2, zzsl zzslVar) throws IOException {
        if (this.zzj) {
            zzv(t, bArr, i, i2, zzslVar);
        } else {
            zzc(t, bArr, i, i2, 0, zzslVar);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t, T t2) {
        boolean zZzH;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzC = zzC(i);
            long j = iZzC & 1048575;
            switch (zzB(iZzC)) {
                case 0:
                    if (!zzO(t, t2, i) || Double.doubleToLongBits(zzxy.zza(t, j)) != Double.doubleToLongBits(zzxy.zza(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzO(t, t2, i) || Float.floatToIntBits(zzxy.zzb(t, j)) != Float.floatToIntBits(zzxy.zzb(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzO(t, t2, i) || zzxy.zzw(t, j) != zzxy.zzw(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzH = zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j));
                    break;
                case 50:
                    zZzH = zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzz = zzz(i) & 1048575;
                    if (zzxy.zzc(t, jZzz) != zzxy.zzc(t2, jZzz) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzH) {
                return false;
            }
        }
        if (!this.zzo.zzd(t).equals(this.zzo.zzd(t2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzp.zzb(t).equals(this.zzp.zzb(t2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzk(T t) {
        int i;
        int i2;
        List list;
        zzwx zzwxVarZzF;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.zzl) {
            int i7 = this.zzk[i5];
            int i8 = this.zzc[i7];
            int iZzC = this.zzC(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i6 = zzb.getInt(t, i10);
                }
                i2 = i6;
                i = i10;
            } else {
                i = i4;
                i2 = i6;
            }
            zzwn<T> zzwnVar = this;
            T t2 = t;
            if ((268435456 & iZzC) != 0 && !zzwnVar.zzR(t2, i7, i, i2, i11)) {
                return false;
            }
            int iZzB = zzB(iZzC);
            if (iZzB == 9 || iZzB == 17) {
                if (zzwnVar.zzR(t2, i7, i, i2, i11) && !zzS(t2, iZzC, zzwnVar.zzF(i7))) {
                    return false;
                }
            } else if (iZzB == 27) {
                list = (List) zzxy.zzf(t2, iZzC & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzwxVarZzF = zzwnVar.zzF(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzwxVarZzF.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzB == 60 || iZzB == 68) {
                if (zzwnVar.zzT(t2, i8, i7) && !zzS(t2, iZzC, zzwnVar.zzF(i7))) {
                    return false;
                }
            } else if (iZzB == 49) {
                list = (List) zzxy.zzf(t2, iZzC & 1048575);
                if (list.isEmpty()) {
                    zzwxVarZzF = zzwnVar.zzF(i7);
                    while (i3 < list.size()) {
                        if (!zzwxVarZzF.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzB == 50 && !((zzwe) zzxy.zzf(t2, iZzC & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            this = zzwnVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzwn<T> zzwnVar2 = this;
        return !zzwnVar2.zzh || zzwnVar2.zzp.zzb(t).zzk();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzn(T t, zztp zztpVar) throws IOException {
        Iterator itZzf;
        Map.Entry<?, ?> entry;
        if (!this.zzj) {
            zzV(t, zztpVar);
            return;
        }
        if (this.zzh) {
            zzuo<T> zzuoVarZzb = this.zzp.zzb(t);
            if (zzuoVarZzb.zza.isEmpty()) {
                itZzf = null;
                entry = null;
            } else {
                itZzf = zzuoVarZzb.zzf();
                entry = (Map.Entry) itZzf.next();
            }
        } else {
            itZzf = null;
            entry = null;
        }
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzC = zzC(i);
            int i2 = this.zzc[i];
            while (entry != null && this.zzp.zza(entry) <= i2) {
                this.zzp.zzj(zztpVar, entry);
                entry = itZzf.hasNext() ? (Map.Entry) itZzf.next() : null;
            }
            switch (zzB(iZzC)) {
                case 0:
                    if (zzQ(t, i)) {
                        zztpVar.zzf(i2, zzxy.zza(t, iZzC & 1048575));
                    }
                    break;
                case 1:
                    if (zzQ(t, i)) {
                        zztpVar.zzo(i2, zzxy.zzb(t, iZzC & 1048575));
                    }
                    break;
                case 2:
                    if (zzQ(t, i)) {
                        zztpVar.zzt(i2, zzxy.zzd(t, iZzC & 1048575));
                    }
                    break;
                case 3:
                    if (zzQ(t, i)) {
                        zztpVar.zzK(i2, zzxy.zzd(t, iZzC & 1048575));
                    }
                    break;
                case 4:
                    if (zzQ(t, i)) {
                        zztpVar.zzr(i2, zzxy.zzc(t, iZzC & 1048575));
                    }
                    break;
                case 5:
                    if (zzQ(t, i)) {
                        zztpVar.zzm(i2, zzxy.zzd(t, iZzC & 1048575));
                    }
                    break;
                case 6:
                    if (zzQ(t, i)) {
                        zztpVar.zzk(i2, zzxy.zzc(t, iZzC & 1048575));
                    }
                    break;
                case 7:
                    if (zzQ(t, i)) {
                        zztpVar.zzb(i2, zzxy.zzw(t, iZzC & 1048575));
                    }
                    break;
                case 8:
                    if (zzQ(t, i)) {
                        zzX(i2, zzxy.zzf(t, iZzC & 1048575), zztpVar);
                    }
                    break;
                case 9:
                    if (zzQ(t, i)) {
                        zztpVar.zzv(i2, zzxy.zzf(t, iZzC & 1048575), zzF(i));
                    }
                    break;
                case 10:
                    if (zzQ(t, i)) {
                        zztpVar.zzd(i2, (zztd) zzxy.zzf(t, iZzC & 1048575));
                    }
                    break;
                case 11:
                    if (zzQ(t, i)) {
                        zztpVar.zzI(i2, zzxy.zzc(t, iZzC & 1048575));
                    }
                    break;
                case 12:
                    if (zzQ(t, i)) {
                        zztpVar.zzi(i2, zzxy.zzc(t, iZzC & 1048575));
                    }
                    break;
                case 13:
                    if (zzQ(t, i)) {
                        zztpVar.zzx(i2, zzxy.zzc(t, iZzC & 1048575));
                    }
                    break;
                case 14:
                    if (zzQ(t, i)) {
                        zztpVar.zzz(i2, zzxy.zzd(t, iZzC & 1048575));
                    }
                    break;
                case 15:
                    if (zzQ(t, i)) {
                        zztpVar.zzB(i2, zzxy.zzc(t, iZzC & 1048575));
                    }
                    break;
                case 16:
                    if (zzQ(t, i)) {
                        zztpVar.zzD(i2, zzxy.zzd(t, iZzC & 1048575));
                    }
                    break;
                case 17:
                    if (zzQ(t, i)) {
                        zztpVar.zzq(i2, zzxy.zzf(t, iZzC & 1048575), zzF(i));
                    }
                    break;
                case 18:
                    zzwz.zzL(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 19:
                    zzwz.zzP(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 20:
                    zzwz.zzS(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 21:
                    zzwz.zzaa(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 22:
                    zzwz.zzR(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 23:
                    zzwz.zzO(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 24:
                    zzwz.zzN(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 25:
                    zzwz.zzJ(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 26:
                    zzwz.zzY(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar);
                    break;
                case 27:
                    zzwz.zzT(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, zzF(i));
                    break;
                case 28:
                    zzwz.zzK(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar);
                    break;
                case 29:
                    zzwz.zzZ(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 30:
                    zzwz.zzM(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 31:
                    zzwz.zzU(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 32:
                    zzwz.zzV(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 33:
                    zzwz.zzW(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 34:
                    zzwz.zzX(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, false);
                    break;
                case 35:
                    zzwz.zzL(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 36:
                    zzwz.zzP(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 37:
                    zzwz.zzS(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 38:
                    zzwz.zzaa(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 39:
                    zzwz.zzR(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 40:
                    zzwz.zzO(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 41:
                    zzwz.zzN(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 42:
                    zzwz.zzJ(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 43:
                    zzwz.zzZ(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 44:
                    zzwz.zzM(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 45:
                    zzwz.zzU(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 46:
                    zzwz.zzV(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 47:
                    zzwz.zzW(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 48:
                    zzwz.zzX(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, true);
                    break;
                case 49:
                    zzwz.zzQ(this.zzc[i], (List) zzxy.zzf(t, iZzC & 1048575), zztpVar, zzF(i));
                    break;
                case 50:
                    zzW(zztpVar, i2, zzxy.zzf(t, iZzC & 1048575), i);
                    break;
                case 51:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzf(i2, zzo(t, iZzC & 1048575));
                    }
                    break;
                case 52:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzo(i2, zzp(t, iZzC & 1048575));
                    }
                    break;
                case 53:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzt(i2, zzD(t, iZzC & 1048575));
                    }
                    break;
                case 54:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzK(i2, zzD(t, iZzC & 1048575));
                    }
                    break;
                case 55:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzr(i2, zzs(t, iZzC & 1048575));
                    }
                    break;
                case 56:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzm(i2, zzD(t, iZzC & 1048575));
                    }
                    break;
                case 57:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzk(i2, zzs(t, iZzC & 1048575));
                    }
                    break;
                case 58:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzb(i2, zzU(t, iZzC & 1048575));
                    }
                    break;
                case 59:
                    if (zzT(t, i2, i)) {
                        zzX(i2, zzxy.zzf(t, iZzC & 1048575), zztpVar);
                    }
                    break;
                case 60:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzv(i2, zzxy.zzf(t, iZzC & 1048575), zzF(i));
                    }
                    break;
                case 61:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzd(i2, (zztd) zzxy.zzf(t, iZzC & 1048575));
                    }
                    break;
                case 62:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzI(i2, zzs(t, iZzC & 1048575));
                    }
                    break;
                case 63:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzi(i2, zzs(t, iZzC & 1048575));
                    }
                    break;
                case 64:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzx(i2, zzs(t, iZzC & 1048575));
                    }
                    break;
                case 65:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzz(i2, zzD(t, iZzC & 1048575));
                    }
                    break;
                case 66:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzB(i2, zzs(t, iZzC & 1048575));
                    }
                    break;
                case 67:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzD(i2, zzD(t, iZzC & 1048575));
                    }
                    break;
                case 68:
                    if (zzT(t, i2, i)) {
                        zztpVar.zzq(i2, zzxy.zzf(t, iZzC & 1048575), zzF(i));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzp.zzj(zztpVar, entry);
            entry = itZzf.hasNext() ? (Map.Entry) itZzf.next() : null;
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        zzxoVar.zzs(zzxoVar.zzd(t), zztpVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t) {
        int i;
        int[] iArr;
        int i2 = this.zzl;
        while (true) {
            i = this.zzm;
            iArr = this.zzk;
            if (i2 >= i) {
                break;
            }
            long jZzC = zzC(iArr[i2]) & 1048575;
            Object objZzf = zzxy.zzf(t, jZzC);
            if (objZzf != null) {
                ((zzwe) objZzf).zzc();
                zzxy.zzs(t, jZzC, objZzf);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.zzn.zzb(t, this.zzk[i]);
            i++;
        }
        this.zzo.zzm(t);
        if (this.zzh) {
            this.zzp.zzf(t);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzC = zzC(i);
            long j = 1048575 & iZzC;
            int i2 = this.zzc[i];
            switch (zzB(iZzC)) {
                case 0:
                    if (zzQ(t2, i)) {
                        zzxy.zzo(t, j, zzxy.zza(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 1:
                    if (zzQ(t2, i)) {
                        zzxy.zzp(t, j, zzxy.zzb(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 2:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 3:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 4:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 5:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 6:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 7:
                    if (zzQ(t2, i)) {
                        zzxy.zzm(t, j, zzxy.zzw(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 8:
                    if (zzQ(t2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 9:
                    zzJ(t, t2, i);
                    break;
                case 10:
                    if (zzQ(t2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 11:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 12:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 13:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 14:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 15:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 16:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 17:
                    zzJ(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzn.zzc(t, t2, j);
                    break;
                case 50:
                    zzwz.zzI(this.zzr, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzT(t2, i2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzN(t, i2, i);
                    }
                    break;
                case 60:
                    zzK(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(t2, i2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzN(t, i2, i);
                    }
                    break;
                case 68:
                    zzK(t, t2, i);
                    break;
            }
        }
        zzwz.zzF(this.zzo, t, t2);
        if (this.zzh) {
            zzwz.zzE(this.zzp, t, t2);
        }
    }
}
