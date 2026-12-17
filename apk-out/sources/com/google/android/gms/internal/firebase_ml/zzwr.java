package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.internal.firebase_ml.zzwt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwr<T extends zzwt<T>> {
    private static final zzwr zzcio = new zzwr(true);
    final zzzj<T, Object> zzcil;
    private boolean zzcim;
    private boolean zzcin;

    private zzwr() {
        this.zzcil = zzzj.zzeb(16);
    }

    private zzwr(boolean z) {
        this(zzzj.zzeb(0));
        zztm();
    }

    private zzwr(zzzj<T, Object> zzzjVar) {
        this.zzcil = zzzjVar;
        zztm();
    }

    public static <T extends zzwt<T>> zzwr<T> zzud() {
        return zzcio;
    }

    public final void zztm() {
        if (this.zzcim) {
            return;
        }
        this.zzcil.zztm();
        this.zzcim = true;
    }

    public final boolean isImmutable() {
        return this.zzcim;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzwr) {
            return this.zzcil.equals(((zzwr) obj).zzcil);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzcil.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> iterator() {
        if (this.zzcin) {
            return new zzxq(this.zzcil.entrySet().iterator());
        }
        return this.zzcil.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> descendingIterator() {
        if (this.zzcin) {
            return new zzxq(this.zzcil.zzws().iterator());
        }
        return this.zzcil.zzws().iterator();
    }

    private final Object zza(T t) {
        Object obj = this.zzcil.get(t);
        if (!(obj instanceof zzxp)) {
            return obj;
        }
        return zzxp.zzvl();
    }

    private final void zza(T t, Object obj) {
        if (t.zzuk()) {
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
                zza(t.zzui(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzui(), obj);
        }
        if (obj instanceof zzxp) {
            this.zzcin = true;
        }
        this.zzcil.put(t, obj);
    }

    private static void zza(zzaan zzaanVar, Object obj) {
        zzxd.checkNotNull(obj);
        boolean z = true;
        switch (zzwu.zzcir[zzaanVar.zzxi().ordinal()]) {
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
                if (!(obj instanceof zzvv) && !(obj instanceof byte[])) {
                    z = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzxc)) {
                    z = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzyk) && !(obj instanceof zzxp)) {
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
            int iZzwq = this.zzcil.zzwq();
            zzzj<T, Object> zzzjVar = this.zzcil;
            if (i < iZzwq) {
                if (!zzb(zzzjVar.zzec(i))) {
                    return false;
                }
                i++;
            } else {
                Iterator it = zzzjVar.zzwr().iterator();
                while (it.hasNext()) {
                    if (!zzb((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    private static <T extends zzwt<T>> boolean zzb(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzuj() == zzaaq.MESSAGE) {
            if (key.zzuk()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzyk) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzyk) {
                    if (!((zzyk) value).isInitialized()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzxp) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzwr<T> zzwrVar) {
        for (int i = 0; i < zzwrVar.zzcil.zzwq(); i++) {
            zzc(zzwrVar.zzcil.zzec(i));
        }
        Iterator it = zzwrVar.zzcil.zzwr().iterator();
        while (it.hasNext()) {
            zzc((Map.Entry) it.next());
        }
    }

    private static Object zzr(Object obj) {
        if (obj instanceof zzyt) {
            return ((zzyt) obj).clone();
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
        zzyk zzykVarZzvb;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzxp) {
            value = zzxp.zzvl();
        }
        if (key.zzuk()) {
            Object objZza = zza(key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zzr(it.next()));
            }
            this.zzcil.put(key, objZza);
            return;
        }
        if (key.zzuj() == zzaaq.MESSAGE) {
            Object objZza2 = zza(key);
            if (objZza2 == null) {
                this.zzcil.put(key, zzr(value));
                return;
            }
            if (objZza2 instanceof zzyt) {
                zzykVarZzvb = key.zza((zzyt) objZza2, (zzyt) value);
            } else {
                zzykVarZzvb = key.zza(((zzyk) objZza2).zzut(), (zzyk) value).zzvb();
            }
            this.zzcil.put(key, zzykVarZzvb);
            return;
        }
        this.zzcil.put(key, zzr(value));
    }

    static void zza(zzwi zzwiVar, zzaan zzaanVar, int i, Object obj) throws IOException {
        if (zzaanVar == zzaan.zzcrn) {
            zzyk zzykVar = (zzyk) obj;
            zzxd.zzf(zzykVar);
            zzwiVar.writeTag(i, 3);
            zzykVar.zzb(zzwiVar);
            zzwiVar.writeTag(i, 4);
        }
        zzwiVar.writeTag(i, zzaanVar.zzxj());
        switch (zzwu.zzcis[zzaanVar.ordinal()]) {
            case 1:
                zzwiVar.zzc(((Double) obj).doubleValue());
                break;
            case 2:
                zzwiVar.zzq(((Float) obj).floatValue());
                break;
            case 3:
                zzwiVar.zzw(((Long) obj).longValue());
                break;
            case 4:
                zzwiVar.zzw(((Long) obj).longValue());
                break;
            case 5:
                zzwiVar.zzdb(((Integer) obj).intValue());
                break;
            case 6:
                zzwiVar.zzy(((Long) obj).longValue());
                break;
            case 7:
                zzwiVar.zzde(((Integer) obj).intValue());
                break;
            case 8:
                zzwiVar.zzax(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzyk) obj).zzb(zzwiVar);
                break;
            case 10:
                zzwiVar.zzb((zzyk) obj);
                break;
            case 11:
                if (obj instanceof zzvv) {
                    zzwiVar.zzc((zzvv) obj);
                } else {
                    zzwiVar.zzck((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzvv) {
                    zzwiVar.zzc((zzvv) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzwiVar.zze(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzwiVar.zzdc(((Integer) obj).intValue());
                break;
            case 14:
                zzwiVar.zzde(((Integer) obj).intValue());
                break;
            case 15:
                zzwiVar.zzy(((Long) obj).longValue());
                break;
            case 16:
                zzwiVar.zzdd(((Integer) obj).intValue());
                break;
            case 17:
                zzwiVar.zzx(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzxc) {
                    zzwiVar.zzdb(((zzxc) obj).zzd());
                } else {
                    zzwiVar.zzdb(((Integer) obj).intValue());
                }
                break;
        }
    }

    public final int zzue() {
        zzzj<T, Object> zzzjVar;
        int i = 0;
        int iZzd = 0;
        while (true) {
            int iZzwq = this.zzcil.zzwq();
            zzzjVar = this.zzcil;
            if (i >= iZzwq) {
                break;
            }
            iZzd += zzd(zzzjVar.zzec(i));
            i++;
        }
        Iterator it = zzzjVar.zzwr().iterator();
        while (it.hasNext()) {
            iZzd += zzd((Map.Entry) it.next());
        }
        return iZzd;
    }

    private static int zzd(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzuj() == zzaaq.MESSAGE && !key.zzuk() && !key.zzul()) {
            if (value instanceof zzxp) {
                return zzwi.zzb(entry.getKey().zzd(), (zzxp) value);
            }
            return zzwi.zzb(entry.getKey().zzd(), (zzyk) value);
        }
        return zzb((zzwt<?>) key, value);
    }

    static int zza(zzaan zzaanVar, int i, Object obj) {
        int iZzdf = zzwi.zzdf(i);
        if (zzaanVar == zzaan.zzcrn) {
            zzxd.zzf((zzyk) obj);
            iZzdf <<= 1;
        }
        return iZzdf + zzb(zzaanVar, obj);
    }

    private static int zzb(zzaan zzaanVar, Object obj) {
        switch (zzwu.zzcis[zzaanVar.ordinal()]) {
            case 1:
                return zzwi.zzd(((Double) obj).doubleValue());
            case 2:
                return zzwi.zzr(((Float) obj).floatValue());
            case 3:
                return zzwi.zzz(((Long) obj).longValue());
            case 4:
                return zzwi.zzaa(((Long) obj).longValue());
            case 5:
                return zzwi.zzdg(((Integer) obj).intValue());
            case 6:
                return zzwi.zzac(((Long) obj).longValue());
            case 7:
                return zzwi.zzdj(((Integer) obj).intValue());
            case 8:
                return zzwi.zzay(((Boolean) obj).booleanValue());
            case 9:
                return zzwi.zzd((zzyk) obj);
            case 10:
                if (obj instanceof zzxp) {
                    return zzwi.zza((zzxp) obj);
                }
                return zzwi.zzc((zzyk) obj);
            case 11:
                if (obj instanceof zzvv) {
                    return zzwi.zzd((zzvv) obj);
                }
                return zzwi.zzcl((String) obj);
            case 12:
                if (obj instanceof zzvv) {
                    return zzwi.zzd((zzvv) obj);
                }
                return zzwi.zzh((byte[]) obj);
            case 13:
                return zzwi.zzdh(((Integer) obj).intValue());
            case 14:
                return zzwi.zzdk(((Integer) obj).intValue());
            case 15:
                return zzwi.zzad(((Long) obj).longValue());
            case 16:
                return zzwi.zzdi(((Integer) obj).intValue());
            case 17:
                return zzwi.zzab(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzxc) {
                    return zzwi.zzdl(((zzxc) obj).zzd());
                }
                return zzwi.zzdl(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zzb(zzwt<?> zzwtVar, Object obj) {
        zzaan zzaanVarZzui = zzwtVar.zzui();
        int iZzd = zzwtVar.zzd();
        if (zzwtVar.zzuk()) {
            int iZza = 0;
            if (zzwtVar.zzul()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza += zzb(zzaanVarZzui, it.next());
                }
                return zzwi.zzdf(iZzd) + iZza + zzwi.zzdo(iZza);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza += zza(zzaanVarZzui, iZzd, it2.next());
            }
            return iZza;
        }
        return zza(zzaanVarZzui, iZzd, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzzj<T, Object> zzzjVar;
        zzwr zzwrVar = new zzwr();
        int i = 0;
        while (true) {
            int iZzwq = this.zzcil.zzwq();
            zzzjVar = this.zzcil;
            if (i >= iZzwq) {
                break;
            }
            Map.Entry<K, Object> entryZzec = zzzjVar.zzec(i);
            zzwrVar.zza((zzwt) entryZzec.getKey(), entryZzec.getValue());
            i++;
        }
        Iterator it = zzzjVar.zzwr().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzwrVar.zza((zzwt) entry.getKey(), entry.getValue());
        }
        zzwrVar.zzcin = this.zzcin;
        return zzwrVar;
    }
}
