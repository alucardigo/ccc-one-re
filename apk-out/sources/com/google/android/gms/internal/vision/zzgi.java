package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgi<T extends zzgk<T>> {
    private static final zzgi zztk = new zzgi(true);
    final zziw<T, Object> zzth;
    private boolean zzti;
    private boolean zztj;

    private zzgi() {
        this.zzth = zziw.zzbu(16);
    }

    private zzgi(boolean z) {
        this(zziw.zzbu(0));
        zzdp();
    }

    private zzgi(zziw<T, Object> zziwVar) {
        this.zzth = zziwVar;
        zzdp();
    }

    public static <T extends zzgk<T>> zzgi<T> zzfn() {
        return zztk;
    }

    public final void zzdp() {
        if (this.zzti) {
            return;
        }
        this.zzth.zzdp();
        this.zzti = true;
    }

    public final boolean isImmutable() {
        return this.zzti;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzgi) {
            return this.zzth.equals(((zzgi) obj).zzth);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzth.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> iterator() {
        if (this.zztj) {
            return new zzhi(this.zzth.entrySet().iterator());
        }
        return this.zzth.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> descendingIterator() {
        if (this.zztj) {
            return new zzhi(this.zzth.zzhz().iterator());
        }
        return this.zzth.zzhz().iterator();
    }

    public final Object zza(T t) {
        Object obj = this.zzth.get(t);
        if (!(obj instanceof zzhd)) {
            return obj;
        }
        return zzhd.zzgu();
    }

    public final void zza(T t, Object obj) {
        if (t.zzfu()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                zza(t.zzfs(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzfs(), obj);
        }
        if (obj instanceof zzhd) {
            this.zztj = true;
        }
        this.zzth.put(t, obj);
    }

    public final void zzb(T t, Object obj) {
        List arrayList;
        if (!t.zzfu()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        zza(t.zzfs(), obj);
        Object objZza = zza(t);
        if (objZza == null) {
            arrayList = new ArrayList();
            this.zzth.put(t, arrayList);
        } else {
            arrayList = (List) objZza;
        }
        arrayList.add(obj);
    }

    private static void zza(zzka zzkaVar, Object obj) {
        zzgt.checkNotNull(obj);
        boolean z = true;
        switch (zzgl.zztn[zzkaVar.zzip().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzfh) && !(obj instanceof byte[])) {
                    z = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzgw)) {
                    z = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzic) && !(obj instanceof zzhd)) {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public final boolean isInitialized() {
        int i = 0;
        while (true) {
            int iZzhx = this.zzth.zzhx();
            zziw<T, Object> zziwVar = this.zzth;
            if (i < iZzhx) {
                if (!zzb(zziwVar.zzbv(i))) {
                    return false;
                }
                i++;
            } else {
                Iterator it = zziwVar.zzhy().iterator();
                while (it.hasNext()) {
                    if (!zzb((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    private static <T extends zzgk<T>> boolean zzb(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzft() == zzkd.MESSAGE) {
            if (key.zzfu()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzic) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzic) {
                    if (!((zzic) value).isInitialized()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzhd) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzgi<T> zzgiVar) {
        for (int i = 0; i < zzgiVar.zzth.zzhx(); i++) {
            zzc(zzgiVar.zzth.zzbv(i));
        }
        Iterator it = zzgiVar.zzth.zzhy().iterator();
        while (it.hasNext()) {
            zzc((Map.Entry) it.next());
        }
    }

    private static Object zzi(Object obj) {
        if (obj instanceof zzih) {
            return ((zzih) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final void zzc(Map.Entry<T, Object> entry) {
        zzic zzicVarZzgc;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzhd) {
            value = zzhd.zzgu();
        }
        if (key.zzfu()) {
            Object objZza = zza(key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zzi(it.next()));
            }
            this.zzth.put(key, objZza);
            return;
        }
        if (key.zzft() == zzkd.MESSAGE) {
            Object objZza2 = zza(key);
            if (objZza2 == null) {
                this.zzth.put(key, zzi(value));
                return;
            }
            if (objZza2 instanceof zzih) {
                zzicVarZzgc = key.zza((zzih) objZza2, (zzih) value);
            } else {
                zzicVarZzgc = key.zza(((zzic) objZza2).zzgi(), (zzic) value).zzgc();
            }
            this.zzth.put(key, zzicVarZzgc);
            return;
        }
        this.zzth.put(key, zzi(value));
    }

    static void zza(zzga zzgaVar, zzka zzkaVar, int i, Object obj) throws IOException {
        if (zzkaVar == zzka.zzacb) {
            zzic zzicVar = (zzic) obj;
            zzgt.zzf(zzicVar);
            zzgaVar.writeTag(i, 3);
            zzicVar.zzb(zzgaVar);
            zzgaVar.writeTag(i, 4);
        }
        zzgaVar.writeTag(i, zzkaVar.zziq());
        switch (zzgl.zzrx[zzkaVar.ordinal()]) {
            case 1:
                zzgaVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzgaVar.zzs(((Float) obj).floatValue());
                break;
            case 3:
                zzgaVar.zzs(((Long) obj).longValue());
                break;
            case 4:
                zzgaVar.zzs(((Long) obj).longValue());
                break;
            case 5:
                zzgaVar.zzax(((Integer) obj).intValue());
                break;
            case 6:
                zzgaVar.zzu(((Long) obj).longValue());
                break;
            case 7:
                zzgaVar.zzba(((Integer) obj).intValue());
                break;
            case 8:
                zzgaVar.zzk(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzic) obj).zzb(zzgaVar);
                break;
            case 10:
                zzgaVar.zzb((zzic) obj);
                break;
            case 11:
                if (obj instanceof zzfh) {
                    zzgaVar.zza((zzfh) obj);
                } else {
                    zzgaVar.zzx((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzfh) {
                    zzgaVar.zza((zzfh) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzgaVar.zze(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzgaVar.zzay(((Integer) obj).intValue());
                break;
            case 14:
                zzgaVar.zzba(((Integer) obj).intValue());
                break;
            case 15:
                zzgaVar.zzu(((Long) obj).longValue());
                break;
            case 16:
                zzgaVar.zzaz(((Integer) obj).intValue());
                break;
            case 17:
                zzgaVar.zzt(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzgw) {
                    zzgaVar.zzax(((zzgw) obj).zzag());
                } else {
                    zzgaVar.zzax(((Integer) obj).intValue());
                }
                break;
        }
    }

    public final int zzfo() {
        zziw<T, Object> zziwVar;
        int i = 0;
        int iZzd = 0;
        while (true) {
            int iZzhx = this.zzth.zzhx();
            zziwVar = this.zzth;
            if (i >= iZzhx) {
                break;
            }
            iZzd += zzd(zziwVar.zzbv(i));
            i++;
        }
        Iterator it = zziwVar.zzhy().iterator();
        while (it.hasNext()) {
            iZzd += zzd((Map.Entry) it.next());
        }
        return iZzd;
    }

    private static int zzd(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzft() == zzkd.MESSAGE && !key.zzfu() && !key.zzfv()) {
            if (value instanceof zzhd) {
                return zzga.zzb(entry.getKey().zzag(), (zzhd) value);
            }
            return zzga.zzb(entry.getKey().zzag(), (zzic) value);
        }
        return zzc(key, value);
    }

    static int zza(zzka zzkaVar, int i, Object obj) {
        int iZzbb = zzga.zzbb(i);
        if (zzkaVar == zzka.zzacb) {
            zzgt.zzf((zzic) obj);
            iZzbb <<= 1;
        }
        return iZzbb + zzb(zzkaVar, obj);
    }

    private static int zzb(zzka zzkaVar, Object obj) {
        switch (zzgl.zzrx[zzkaVar.ordinal()]) {
            case 1:
                return zzga.zzb(((Double) obj).doubleValue());
            case 2:
                return zzga.zzt(((Float) obj).floatValue());
            case 3:
                return zzga.zzv(((Long) obj).longValue());
            case 4:
                return zzga.zzw(((Long) obj).longValue());
            case 5:
                return zzga.zzbc(((Integer) obj).intValue());
            case 6:
                return zzga.zzy(((Long) obj).longValue());
            case 7:
                return zzga.zzbf(((Integer) obj).intValue());
            case 8:
                return zzga.zzl(((Boolean) obj).booleanValue());
            case 9:
                return zzga.zzd((zzic) obj);
            case 10:
                if (obj instanceof zzhd) {
                    return zzga.zza((zzhd) obj);
                }
                return zzga.zzc((zzic) obj);
            case 11:
                if (obj instanceof zzfh) {
                    return zzga.zzb((zzfh) obj);
                }
                return zzga.zzy((String) obj);
            case 12:
                if (obj instanceof zzfh) {
                    return zzga.zzb((zzfh) obj);
                }
                return zzga.zzf((byte[]) obj);
            case 13:
                return zzga.zzbd(((Integer) obj).intValue());
            case 14:
                return zzga.zzbg(((Integer) obj).intValue());
            case 15:
                return zzga.zzz(((Long) obj).longValue());
            case 16:
                return zzga.zzbe(((Integer) obj).intValue());
            case 17:
                return zzga.zzx(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzgw) {
                    return zzga.zzbh(((zzgw) obj).zzag());
                }
                return zzga.zzbh(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zzc(zzgk<?> zzgkVar, Object obj) {
        zzka zzkaVarZzfs = zzgkVar.zzfs();
        int iZzag = zzgkVar.zzag();
        if (zzgkVar.zzfu()) {
            int iZza = 0;
            if (zzgkVar.zzfv()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza += zzb(zzkaVarZzfs, it.next());
                }
                return zzga.zzbb(iZzag) + iZza + zzga.zzbj(iZza);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza += zza(zzkaVarZzfs, iZzag, it2.next());
            }
            return iZza;
        }
        return zza(zzkaVarZzfs, iZzag, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zziw<T, Object> zziwVar;
        zzgi zzgiVar = new zzgi();
        int i = 0;
        while (true) {
            int iZzhx = this.zzth.zzhx();
            zziwVar = this.zzth;
            if (i >= iZzhx) {
                break;
            }
            Map.Entry<K, Object> entryZzbv = zziwVar.zzbv(i);
            zzgiVar.zza((zzgk) entryZzbv.getKey(), entryZzbv.getValue());
            i++;
        }
        Iterator it = zziwVar.zzhy().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzgiVar.zza((zzgk) entry.getKey(), entry.getValue());
        }
        zzgiVar.zztj = this.zztj;
        return zzgiVar;
    }
}
