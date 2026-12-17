package com.google.android.gms.internal.firebase_ml;

import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzib {
    private static WeakHashMap<Class<?>, Field> zzaej = new WeakHashMap<>();
    private static final Lock zzaek = new ReentrantLock();

    public abstract void close() throws IOException;

    public abstract int getIntValue() throws IOException;

    public abstract String getText() throws IOException;

    public abstract zzhx zzhb();

    public abstract zzih zzhc() throws IOException;

    public abstract zzih zzhd();

    public abstract String zzhe() throws IOException;

    public abstract zzib zzhf() throws IOException;

    public abstract byte zzhg() throws IOException;

    public abstract short zzhh() throws IOException;

    public abstract float zzhi() throws IOException;

    public abstract long zzhj() throws IOException;

    public abstract double zzhk() throws IOException;

    public abstract BigInteger zzhl() throws IOException;

    public abstract BigDecimal zzhm() throws IOException;

    public final <T> T zza(Class<T> cls, zzhv zzhvVar) throws IOException {
        try {
            return (T) zza(cls, false, null);
        } finally {
            close();
        }
    }

    public final String zza(Set<String> set) throws IOException {
        zzih zzihVarZzho = zzho();
        while (zzihVarZzho == zzih.FIELD_NAME) {
            String text = getText();
            zzhc();
            if (set.contains(text)) {
                return text;
            }
            zzhf();
            zzihVarZzho = zzhc();
        }
        return null;
    }

    private final zzih zzhn() throws IOException {
        zzih zzihVarZzhd = zzhd();
        if (zzihVarZzhd == null) {
            zzihVarZzhd = zzhc();
        }
        zzml.checkArgument(zzihVarZzhd != null, "no JSON input found");
        return zzihVarZzhd;
    }

    private final zzih zzho() throws IOException {
        zzih zzihVarZzhn = zzhn();
        int i = zzie.zzaem[zzihVarZzhn.ordinal()];
        boolean z = true;
        if (i != 1) {
            return i != 2 ? zzihVarZzhn : zzhc();
        }
        zzih zzihVarZzhc = zzhc();
        if (zzihVarZzhc != zzih.FIELD_NAME && zzihVarZzhc != zzih.END_OBJECT) {
            z = false;
        }
        zzml.checkArgument(z, zzihVarZzhc);
        return zzihVarZzhc;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:28:? A[SYNTHETIC] */
    public final Object zza(Type type, boolean z, zzhv zzhvVar) throws Throwable {
        zzib zzibVar;
        Throwable th;
        try {
            if (!Void.class.equals(type)) {
                try {
                    zzhn();
                } catch (Throwable th2) {
                    th = th2;
                    zzibVar = this;
                    if (z) {
                        zzibVar.close();
                        throw th;
                    }
                    throw th;
                }
            }
            zzibVar = this;
            try {
                Object objZza = zzibVar.zza(null, type, new ArrayList<>(), null, null, true);
                if (z) {
                    zzibVar.close();
                }
                return objZza;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                if (z) {
                    zzibVar.close();
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            zzibVar = this;
        }
    }

    private final void zza(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, zzhv zzhvVar) throws IOException {
        zzih zzihVarZzho = zzho();
        while (zzihVarZzho == zzih.FIELD_NAME) {
            String text = this.getText();
            this.zzhc();
            if (zzhvVar != null) {
                throw new NoSuchMethodError();
            }
            zzib zzibVar = this;
            map.put(text, zzibVar.zza(field, type, arrayList, map, zzhvVar, true));
            zzihVarZzho = zzibVar.zzhc();
            this = zzibVar;
        }
    }

    private final Object zza(Field field, Type type, ArrayList<Type> arrayList, Object obj, zzhv zzhvVar, boolean z) throws IOException {
        Object objZze;
        ArrayList<Type> arrayList2;
        Object obj2;
        Type typeZzhs;
        Field field2 = field;
        Type typeZza = zzix.zza((List<Type>) arrayList, type);
        Type typeZze = null;
        Class<?> clsZza = typeZza instanceof Class ? (Class) typeZza : null;
        if (typeZza instanceof ParameterizedType) {
            clsZza = zzjs.zza((ParameterizedType) typeZza);
        }
        if (clsZza == Void.class) {
            zzhf();
            return null;
        }
        zzih zzihVarZzhd = zzhd();
        try {
            boolean z2 = false;
            try {
                switch (zzie.zzaem[zzhd().ordinal()]) {
                    case 1:
                    case 4:
                    case 5:
                        Object[] objArr = {typeZza};
                        if (zzjs.zzc(typeZza)) {
                            throw new IllegalArgumentException(zzms.zzb("expected object or map type but got %s", objArr));
                        }
                        Field fieldZzb = z ? zzb(clsZza) : null;
                        if (clsZza != null && zzhvVar != null) {
                            throw new NoSuchMethodError();
                        }
                        boolean z3 = clsZza != null && zzjs.zza(clsZza, (Class<?>) Map.class);
                        if (fieldZzb != null) {
                            objZze = new zzhy();
                        } else if (z3 || clsZza == null) {
                            objZze = zzix.zze(clsZza);
                        } else {
                            objZze = zzjs.zzf((Class<Object>) clsZza);
                        }
                        Object obj3 = objZze;
                        int size = arrayList.size();
                        if (typeZza != null) {
                            arrayList.add(typeZza);
                        }
                        if (z3 && !zzjf.class.isAssignableFrom(clsZza)) {
                            Type typeZzf = Map.class.isAssignableFrom(clsZza) ? zzjs.zzf(typeZza) : null;
                            if (typeZzf != null) {
                                zza(field, (Map) obj3, typeZzf, arrayList, zzhvVar);
                                return obj3;
                            }
                        }
                        if (obj3 instanceof zzhy) {
                            ((zzhy) obj3).zza(zzhb());
                        }
                        zzih zzihVarZzho = zzho();
                        Class<?> cls = obj3.getClass();
                        zziv zzivVarZzc = zziv.zzc(cls);
                        boolean zIsAssignableFrom = zzjf.class.isAssignableFrom(cls);
                        if (!zIsAssignableFrom && Map.class.isAssignableFrom(cls)) {
                            zza(null, (Map) obj3, zzjs.zzf((Type) cls), arrayList, zzhvVar);
                            arrayList2 = arrayList;
                        } else {
                            arrayList2 = arrayList;
                            while (zzihVarZzho == zzih.FIELD_NAME) {
                                String text = getText();
                                zzhc();
                                if (zzhvVar != null) {
                                    throw new NoSuchMethodError();
                                }
                                zzjd zzjdVarZzao = zzivVarZzc.zzao(text);
                                if (zzjdVarZzao != null) {
                                    if (zzjdVarZzao.zzib() && !zzjdVarZzao.isPrimitive()) {
                                        throw new IllegalArgumentException("final array/object fields are not supported");
                                    }
                                    Field fieldZzia = zzjdVarZzao.zzia();
                                    int size2 = arrayList2.size();
                                    arrayList2.add(fieldZzia.getGenericType());
                                    obj2 = obj3;
                                    Object objZza = zza(fieldZzia, zzjdVarZzao.getGenericType(), arrayList2, obj2, zzhvVar, true);
                                    arrayList2.remove(size2);
                                    zzjdVarZzao.zzb(obj2, objZza);
                                } else {
                                    obj2 = obj3;
                                    if (zIsAssignableFrom) {
                                        ((zzjf) obj2).zzb(text, zza(null, null, arrayList2, obj2, zzhvVar, true));
                                    } else {
                                        if (zzhvVar != null) {
                                            throw new NoSuchMethodError();
                                        }
                                        zzhf();
                                    }
                                }
                                zzihVarZzho = zzhc();
                                obj3 = obj2;
                            }
                        }
                        Object obj4 = obj3;
                        if (typeZza != null) {
                            arrayList2.remove(size);
                        }
                        if (fieldZzb == null) {
                            return obj4;
                        }
                        Object obj5 = ((zzhy) obj4).get(fieldZzb.getName());
                        zzml.checkArgument(obj5 != null, "No value specified for @JsonPolymorphicTypeMap field");
                        String string = obj5.toString();
                        zzid.zza[] zzaVarArrZzhq = ((zzid) fieldZzb.getAnnotation(zzid.class)).zzhq();
                        int length = zzaVarArrZzhq.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                zzid.zza zzaVar = zzaVarArrZzhq[i];
                                if (zzaVar.zzhr().equals(string)) {
                                    typeZzhs = zzaVar.zzhs();
                                } else {
                                    i++;
                                }
                            } else {
                                typeZzhs = null;
                            }
                        }
                        z2 = typeZzhs != null;
                        String strValueOf = String.valueOf(string);
                        zzml.checkArgument(z2, strValueOf.length() != 0 ? "No TypeDef annotation found with key: ".concat(strValueOf) : new String("No TypeDef annotation found with key: "));
                        zzhx zzhxVarZzhb = zzhb();
                        zzib zzibVarZzam = zzhxVarZzhb.zzam(zzhxVarZzhb.toString(obj4));
                        zzibVarZzam.zzhn();
                        try {
                            return zzibVarZzam.zza(field, typeZzhs, arrayList, null, null, false);
                        } catch (IllegalArgumentException e) {
                            e = e;
                            field2 = field;
                        }
                        break;
                        break;
                    case 2:
                    case 3:
                        boolean zZzc = zzjs.zzc(typeZza);
                        if (typeZza == null || zZzc || (clsZza != null && zzjs.zza(clsZza, (Class<?>) Collection.class))) {
                            z2 = true;
                        }
                        Object[] objArr2 = {typeZza};
                        if (!z2) {
                            throw new IllegalArgumentException(zzms.zzb("expected collection or array type but got %s", objArr2));
                        }
                        if (zzhvVar != null && field2 != null) {
                            throw new NoSuchMethodError();
                        }
                        Collection<Object> collectionZzb = zzix.zzb(typeZza);
                        if (zZzc) {
                            typeZze = zzjs.zzd(typeZza);
                        } else if (clsZza != null && Iterable.class.isAssignableFrom(clsZza)) {
                            typeZze = zzjs.zze(typeZza);
                        }
                        Type typeZza2 = zzix.zza((List<Type>) arrayList, typeZze);
                        zzih zzihVarZzho2 = zzho();
                        while (zzihVarZzho2 != zzih.END_ARRAY) {
                            collectionZzb.add(zza(field2, typeZza2, arrayList, collectionZzb, zzhvVar, true));
                            zzihVarZzho2 = zzhc();
                            field2 = field;
                        }
                        return zZzc ? zzjs.zza((Collection<?>) collectionZzb, zzjs.zzb(arrayList, typeZza2)) : collectionZzb;
                    case 6:
                    case 7:
                        if (typeZza == null || clsZza == Boolean.TYPE || (clsZza != null && clsZza.isAssignableFrom(Boolean.class))) {
                            z2 = true;
                        }
                        Object[] objArr3 = {typeZza};
                        if (z2) {
                            return zzihVarZzhd == zzih.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                        }
                        throw new IllegalArgumentException(zzms.zzb("expected type Boolean or boolean but got %s", objArr3));
                    case 8:
                    case 9:
                        zzml.checkArgument(field2 == null || field2.getAnnotation(zzif.class) == null, "number type formatted as a JSON number cannot use @JsonString annotation");
                        if (clsZza != null && !clsZza.isAssignableFrom(BigDecimal.class)) {
                            if (clsZza == BigInteger.class) {
                                return zzhl();
                            }
                            if (clsZza != Double.class && clsZza != Double.TYPE) {
                                if (clsZza != Long.class && clsZza != Long.TYPE) {
                                    if (clsZza != Float.class && clsZza != Float.TYPE) {
                                        if (clsZza != Integer.class && clsZza != Integer.TYPE) {
                                            if (clsZza != Short.class && clsZza != Short.TYPE) {
                                                if (clsZza != Byte.class && clsZza != Byte.TYPE) {
                                                    String strValueOf2 = String.valueOf(typeZza);
                                                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 30);
                                                    sb.append("expected numeric type but got ");
                                                    sb.append(strValueOf2);
                                                    throw new IllegalArgumentException(sb.toString());
                                                }
                                                return Byte.valueOf(zzhg());
                                            }
                                            return Short.valueOf(zzhh());
                                        }
                                        return Integer.valueOf(getIntValue());
                                    }
                                    return Float.valueOf(zzhi());
                                }
                                return Long.valueOf(zzhj());
                            }
                            return Double.valueOf(zzhk());
                        }
                        return zzhm();
                    case 10:
                        String lowerCase = getText().trim().toLowerCase(Locale.US);
                        if ((clsZza != Float.TYPE && clsZza != Float.class && clsZza != Double.TYPE && clsZza != Double.class) || (!lowerCase.equals("nan") && !lowerCase.equals("infinity") && !lowerCase.equals("-infinity"))) {
                            if (clsZza == null || !Number.class.isAssignableFrom(clsZza) || (field2 != null && field2.getAnnotation(zzif.class) != null)) {
                                z2 = true;
                            }
                            zzml.checkArgument(z2, "number field formatted as a JSON string must use the @JsonString annotation");
                        }
                        return zzix.zza(typeZza, getText());
                    case 11:
                        zzml.checkArgument(clsZza == null || !clsZza.isPrimitive(), "primitive number field but found a JSON null");
                        if (clsZza != null && (clsZza.getModifiers() & AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT) != 0) {
                            if (zzjs.zza(clsZza, (Class<?>) Collection.class)) {
                                return zzix.zzd(zzix.zzb(typeZza).getClass());
                            }
                            if (zzjs.zza(clsZza, (Class<?>) Map.class)) {
                                return zzix.zzd(zzix.zze(clsZza).getClass());
                            }
                        }
                        return zzix.zzd(zzjs.zzb(arrayList, typeZza));
                    default:
                        String strValueOf3 = String.valueOf(zzihVarZzhd);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf3).length() + 27);
                        sb2.append("unexpected JSON node type: ");
                        sb2.append(strValueOf3);
                        throw new IllegalArgumentException(sb2.toString());
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                field2 = field;
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
        }
        StringBuilder sb3 = new StringBuilder();
        String strZzhe = zzhe();
        if (strZzhe != null) {
            sb3.append("key ");
            sb3.append(strZzhe);
        }
        if (field2 != null) {
            if (strZzhe != null) {
                sb3.append(", ");
            }
            sb3.append("field ");
            sb3.append(field2);
        }
        throw new IllegalArgumentException(sb3.toString(), e);
    }

    private static Field zzb(Class<?> cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock = zzaek;
        lock.lock();
        try {
            if (zzaej.containsKey(cls)) {
                Field field2 = zzaej.get(cls);
                lock.unlock();
                return field2;
            }
            Iterator<zzjd> it = zziv.zzc(cls).zzhz().iterator();
            while (it.hasNext()) {
                Field fieldZzia = it.next().zzia();
                zzid zzidVar = (zzid) fieldZzia.getAnnotation(zzid.class);
                if (zzidVar != null) {
                    boolean z = true;
                    Object[] objArr = {cls};
                    if (!(field == null)) {
                        throw new IllegalArgumentException(zzms.zzb("Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", objArr));
                    }
                    boolean zZza = zzix.zza(fieldZzia.getType());
                    Object[] objArr2 = {cls, fieldZzia.getType()};
                    if (!zZza) {
                        throw new IllegalArgumentException(zzms.zzb("Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", objArr2));
                    }
                    zzid.zza[] zzaVarArrZzhq = zzidVar.zzhq();
                    HashSet hashSet = new HashSet();
                    if (zzaVarArrZzhq.length <= 0) {
                        z = false;
                    }
                    zzml.checkArgument(z, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (zzid.zza zzaVar : zzaVarArrZzhq) {
                        boolean zAdd = hashSet.add(zzaVar.zzhr());
                        Object[] objArr3 = {zzaVar.zzhr()};
                        if (!zAdd) {
                            throw new IllegalArgumentException(zzms.zzb("Class contains two @TypeDef annotations with identical key: %s", objArr3));
                        }
                    }
                    field = fieldZzia;
                }
            }
            zzaej.put(cls, field);
            zzaek.unlock();
            return field;
        } catch (Throwable th) {
            zzaek.unlock();
            throw th;
        }
    }
}
