package com.google.android.gms.internal.firebase_ml;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzjd {
    private static final Map<Field, zzjd> zzahn = new WeakHashMap();
    private final String name;
    private final boolean zzaho;
    private final Field zzahp;

    public static zzjd zza(Enum<?> r3) {
        try {
            zzjd zzjdVarZza = zza(r3.getClass().getField(r3.name()));
            Object[] objArr = {r3};
            if (zzjdVarZza != null) {
                return zzjdVarZza;
            }
            throw new IllegalArgumentException(zzms.zzb("enum constant missing @Value or @NullValue annotation: %s", objArr));
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    public static zzjd zza(Field field) {
        String strValue = null;
        if (field == null) {
            return null;
        }
        Map<Field, zzjd> map = zzahn;
        synchronized (map) {
            zzjd zzjdVar = map.get(field);
            boolean zIsEnumConstant = field.isEnumConstant();
            if (zzjdVar == null && (zIsEnumConstant || !Modifier.isStatic(field.getModifiers()))) {
                if (zIsEnumConstant) {
                    zzjx zzjxVar = (zzjx) field.getAnnotation(zzjx.class);
                    if (zzjxVar != null) {
                        strValue = zzjxVar.value();
                    } else if (((zzjn) field.getAnnotation(zzjn.class)) == null) {
                        return null;
                    }
                } else {
                    zzjg zzjgVar = (zzjg) field.getAnnotation(zzjg.class);
                    if (zzjgVar == null) {
                        return null;
                    }
                    strValue = zzjgVar.value();
                    field.setAccessible(true);
                }
                if ("##default".equals(strValue)) {
                    strValue = field.getName();
                }
                zzjdVar = new zzjd(field, strValue);
                map.put(field, zzjdVar);
            }
            return zzjdVar;
        }
    }

    private zzjd(Field field, String str) {
        this.zzahp = field;
        this.name = str == null ? null : str.intern();
        this.zzaho = zzix.zza(field.getType());
    }

    public final Field zzia() {
        return this.zzahp;
    }

    public final String getName() {
        return this.name;
    }

    public final Type getGenericType() {
        return this.zzahp.getGenericType();
    }

    public final boolean zzib() {
        return Modifier.isFinal(this.zzahp.getModifiers());
    }

    public final boolean isPrimitive() {
        return this.zzaho;
    }

    public final Object zzh(Object obj) {
        return zza(this.zzahp, obj);
    }

    public final void zzb(Object obj, Object obj2) {
        zza(this.zzahp, obj, obj2);
    }

    public final <T extends Enum<T>> T zzic() {
        return (T) Enum.valueOf(this.zzahp.getDeclaringClass(), this.zzahp.getName());
    }

    private static Object zza(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void zza(Field field, Object obj, Object obj2) {
        if (Modifier.isFinal(field.getModifiers())) {
            Object objZza = zza(field, obj);
            if (obj2 == null) {
                if (objZza == null) {
                    return;
                }
            } else if (obj2.equals(objZza)) {
                return;
            }
            String strValueOf = String.valueOf(objZza);
            String strValueOf2 = String.valueOf(obj2);
            String name = field.getName();
            String name2 = obj.getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 48 + String.valueOf(strValueOf2).length() + String.valueOf(name).length() + String.valueOf(name2).length());
            sb.append("expected final value <");
            sb.append(strValueOf);
            sb.append("> but was <");
            sb.append(strValueOf2);
            sb.append("> on ");
            sb.append(name);
            sb.append(" field in ");
            sb.append(name2);
            throw new IllegalArgumentException(sb.toString());
        }
        try {
            field.set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        } catch (SecurityException e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
