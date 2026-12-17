package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzia {
    public abstract void flush() throws IOException;

    public abstract void writeBoolean(boolean z) throws IOException;

    public abstract void writeString(String str) throws IOException;

    public abstract void zza(double d) throws IOException;

    public abstract void zza(BigDecimal bigDecimal) throws IOException;

    public abstract void zza(BigInteger bigInteger) throws IOException;

    public abstract void zzah(int i) throws IOException;

    public abstract void zzan(String str) throws IOException;

    public abstract void zze(long j) throws IOException;

    public abstract void zzgv() throws IOException;

    public abstract void zzgw() throws IOException;

    public abstract void zzgx() throws IOException;

    public abstract void zzgy() throws IOException;

    public abstract void zzgz() throws IOException;

    public void zzha() throws IOException {
    }

    public abstract void zzj(float f) throws IOException;

    public final void zzd(Object obj) throws IOException {
        zza(false, obj);
    }

    private final void zza(boolean z, Object obj) throws IOException {
        boolean z2;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (zzix.isNull(obj)) {
            zzgz();
            return;
        }
        if (obj instanceof String) {
            writeString((String) obj);
            return;
        }
        if (obj instanceof Number) {
            if (z) {
                writeString(obj.toString());
                return;
            }
            if (obj instanceof BigDecimal) {
                zza((BigDecimal) obj);
                return;
            }
            if (obj instanceof BigInteger) {
                zza((BigInteger) obj);
                return;
            }
            if (obj instanceof Long) {
                zze(((Long) obj).longValue());
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Number) obj).floatValue();
                zzml.checkArgument((Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue)) ? false : true);
                zzj(fFloatValue);
                return;
            } else {
                if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                    zzah(((Number) obj).intValue());
                    return;
                }
                double dDoubleValue = ((Number) obj).doubleValue();
                zzml.checkArgument((Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? false : true);
                zza(dDoubleValue);
                return;
            }
        }
        if (obj instanceof Boolean) {
            writeBoolean(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof zzje) {
            writeString(((zzje) obj).zzid());
            return;
        }
        if ((obj instanceof Iterable) || cls.isArray()) {
            zzgv();
            Iterator it = zzjs.zzi(obj).iterator();
            while (it.hasNext()) {
                zza(z, it.next());
            }
            zzgw();
            return;
        }
        if (cls.isEnum()) {
            String name = zzjd.zza((Enum<?>) obj).getName();
            if (name == null) {
                zzgz();
                return;
            } else {
                writeString(name);
                return;
            }
        }
        zzgx();
        boolean z3 = (obj instanceof Map) && !(obj instanceof zzjf);
        zziv zzivVarZzc = z3 ? null : zziv.zzc(cls);
        for (Map.Entry<String, Object> entry : zzix.zzf(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String key = entry.getKey();
                if (z3) {
                    z2 = z;
                } else {
                    zzjd zzjdVarZzao = zzivVarZzc.zzao(key);
                    Field fieldZzia = zzjdVarZzao == null ? null : zzjdVarZzao.zzia();
                    z2 = (fieldZzia == null || fieldZzia.getAnnotation(zzif.class) == null) ? false : true;
                }
                zzan(key);
                zza(z2, value);
            }
        }
        zzgy();
    }
}
