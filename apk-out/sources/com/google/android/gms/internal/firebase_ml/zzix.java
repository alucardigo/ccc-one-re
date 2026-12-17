package com.google.android.gms.internal.firebase_ml;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzix {
    private static final Boolean zzagr;
    private static final String zzags;
    private static final Character zzagt;
    private static final Byte zzagu;
    private static final Short zzagv;
    private static final Integer zzagw;
    private static final Float zzagx;
    private static final Long zzagy;
    private static final Double zzagz;
    private static final BigInteger zzaha;
    private static final BigDecimal zzahb;
    private static final zzje zzahc;
    private static final ConcurrentHashMap<Class<?>, Object> zzahd;

    public static <T> T zzd(Class<?> cls) {
        T t;
        T t2 = (T) zzahd.get(cls);
        if (t2 != null) {
            return t2;
        }
        if (cls.isArray()) {
            int i = 0;
            Class<?> componentType = cls;
            do {
                componentType = componentType.getComponentType();
                i++;
            } while (componentType.isArray());
            t = (T) Array.newInstance(componentType, new int[i]);
        } else if (cls.isEnum()) {
            zzjd zzjdVarZzao = zziv.zzc(cls).zzao(null);
            Object[] objArr = {cls};
            if (zzjdVarZzao == null) {
                throw new NullPointerException(zzms.zzb("enum missing constant with @NullValue annotation: %s", objArr));
            }
            t = (T) zzjdVarZzao.zzic();
        } else {
            t = (T) zzjs.zzf((Class) cls);
        }
        T t3 = (T) zzahd.putIfAbsent(cls, t);
        return t3 == null ? t : t3;
    }

    public static boolean isNull(Object obj) {
        return obj != null && obj == zzahd.get(obj.getClass());
    }

    public static Map<String, Object> zzf(Object obj) {
        if (obj == null || isNull(obj)) {
            return Collections.EMPTY_MAP;
        }
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return new zzja(obj, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T clone(T t) {
        T t2;
        if (t == 0 || zza(t.getClass())) {
            return t;
        }
        if (t instanceof zzjf) {
            return (T) ((zzjf) ((zzjf) t).clone());
        }
        Class<?> cls = t.getClass();
        if (cls.isArray()) {
            t2 = (T) Array.newInstance(cls.getComponentType(), Array.getLength(t));
        } else if (t instanceof zziq) {
            t2 = (T) ((zziq) ((zziq) t).clone());
        } else {
            if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
                Object[] array = ((List) t).toArray();
                zza(array, array);
                return (T) Arrays.asList(array);
            }
            t2 = (T) zzjs.zzf((Class) cls);
        }
        zza(t, t2);
        return t2;
    }

    public static void zza(Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        int i = 0;
        zzml.checkArgument(cls == obj2.getClass());
        if (cls.isArray()) {
            zzml.checkArgument(Array.getLength(obj) == Array.getLength(obj2));
            Iterator it = zzjs.zzi(obj).iterator();
            while (it.hasNext()) {
                Array.set(obj2, i, clone(it.next()));
                i++;
            }
            return;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            Collection collection = (Collection) obj;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) obj2).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) obj2;
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                collection2.add(clone(it2.next()));
            }
            return;
        }
        boolean zIsAssignableFrom = zzjf.class.isAssignableFrom(cls);
        if (zIsAssignableFrom || !Map.class.isAssignableFrom(cls)) {
            zziv zzivVarZzc = zIsAssignableFrom ? ((zzjf) obj).zzacg : zziv.zzc(cls);
            Iterator<String> it3 = zzivVarZzc.zzagq.iterator();
            while (it3.hasNext()) {
                zzjd zzjdVarZzao = zzivVarZzc.zzao(it3.next());
                if (!zzjdVarZzao.zzib() && (!zIsAssignableFrom || !zzjdVarZzao.isPrimitive())) {
                    Object objZzh = zzjdVarZzao.zzh(obj);
                    if (objZzh != null) {
                        zzjdVarZzao.zzb(obj2, clone(objZzh));
                    }
                }
            }
            return;
        }
        if (zziq.class.isAssignableFrom(cls)) {
            zziq zziqVar = (zziq) obj2;
            zziq zziqVar2 = (zziq) obj;
            int size = zziqVar2.size();
            while (i < size) {
                zziqVar.set(i, clone(zziqVar2.zzaj(i)));
                i++;
            }
            return;
        }
        Map map = (Map) obj2;
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            map.put((String) entry.getKey(), clone(entry.getValue()));
        }
    }

    public static boolean zza(Type type) {
        if (type instanceof WildcardType) {
            type = zzjs.zza((WildcardType) type);
        }
        if (!(type instanceof Class)) {
            return false;
        }
        Class cls = (Class) type;
        return cls.isPrimitive() || cls == Character.class || cls == String.class || cls == Integer.class || cls == Long.class || cls == Short.class || cls == Byte.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == zzje.class || cls == Boolean.class;
    }

    public static boolean zzg(Object obj) {
        return obj == null || zza(obj.getClass());
    }

    public static Object zza(Type type, String str) {
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || cls != null) {
            if (cls == Void.class) {
                return null;
            }
            if (str == null || cls == null || cls.isAssignableFrom(String.class)) {
                return str;
            }
            if (cls == Character.class || cls == Character.TYPE) {
                if (str.length() != 1) {
                    String strValueOf = String.valueOf(cls);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 37);
                    sb.append("expected type Character/char but got ");
                    sb.append(strValueOf);
                    throw new IllegalArgumentException(sb.toString());
                }
                return Character.valueOf(str.charAt(0));
            }
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return Boolean.valueOf(str);
            }
            if (cls == Byte.class || cls == Byte.TYPE) {
                return Byte.valueOf(str);
            }
            if (cls == Short.class || cls == Short.TYPE) {
                return Short.valueOf(str);
            }
            if (cls == Integer.class || cls == Integer.TYPE) {
                return Integer.valueOf(str);
            }
            if (cls == Long.class || cls == Long.TYPE) {
                return Long.valueOf(str);
            }
            if (cls == Float.class || cls == Float.TYPE) {
                return Float.valueOf(str);
            }
            if (cls == Double.class || cls == Double.TYPE) {
                return Double.valueOf(str);
            }
            if (cls == zzje.class) {
                return zzje.zzap(str);
            }
            if (cls == BigInteger.class) {
                return new BigInteger(str);
            }
            if (cls == BigDecimal.class) {
                return new BigDecimal(str);
            }
            if (cls.isEnum()) {
                if (!zziv.zzc(cls).zzagq.contains(str)) {
                    throw new IllegalArgumentException(String.format("given enum name %s not part of enumeration", str));
                }
                return zziv.zzc(cls).zzao(str).zzic();
            }
        }
        String strValueOf2 = String.valueOf(type);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 35);
        sb2.append("expected primitive class, but got: ");
        sb2.append(strValueOf2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static Collection<Object> zzb(Type type) {
        if (type instanceof WildcardType) {
            type = zzjs.zza((WildcardType) type);
        }
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || (type instanceof GenericArrayType) || (cls != null && (cls.isArray() || cls.isAssignableFrom(ArrayList.class)))) {
            return new ArrayList();
        }
        if (cls == null) {
            String strValueOf = String.valueOf(type);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 39);
            sb.append("unable to create new instance of type: ");
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        return (Collection) zzjs.zzf(cls);
    }

    public static Map<String, Object> zze(Class<?> cls) {
        if (cls == null || cls.isAssignableFrom(zziq.class)) {
            return new zziq();
        }
        if (cls.isAssignableFrom(TreeMap.class)) {
            return new TreeMap();
        }
        return (Map) zzjs.zzf((Class) cls);
    }

    public static Type zza(List<Type> list, Type type) {
        if (type instanceof WildcardType) {
            type = zzjs.zza((WildcardType) type);
        }
        while (type instanceof TypeVariable) {
            Type typeZza = zzjs.zza(list, (TypeVariable<?>) type);
            if (typeZza != null) {
                type = typeZza;
            }
            if (type instanceof TypeVariable) {
                type = ((TypeVariable) type).getBounds()[0];
            }
        }
        return type;
    }

    static {
        Boolean bool = new Boolean(true);
        zzagr = bool;
        String str = new String();
        zzags = str;
        Character ch = new Character((char) 0);
        zzagt = ch;
        Byte b = new Byte((byte) 0);
        zzagu = b;
        Short sh = new Short((short) 0);
        zzagv = sh;
        Integer num = new Integer(0);
        zzagw = num;
        Float f = new Float(0.0f);
        zzagx = f;
        Long l = new Long(0L);
        zzagy = l;
        Double d = new Double(0.0d);
        zzagz = d;
        BigInteger bigInteger = new BigInteger("0");
        zzaha = bigInteger;
        BigDecimal bigDecimal = new BigDecimal("0");
        zzahb = bigDecimal;
        zzje zzjeVar = new zzje(0L);
        zzahc = zzjeVar;
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = new ConcurrentHashMap<>();
        zzahd = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch);
        concurrentHashMap.put(Byte.class, b);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f);
        concurrentHashMap.put(Long.class, l);
        concurrentHashMap.put(Double.class, d);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(zzje.class, zzjeVar);
    }
}
