package com.cccis.framework.core.android.tools;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ReflectionUtil {
    @Deprecated
    public static Field findField(Class cls, Class cls2, String str) throws NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static List<Field> getAllFields(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            Collections.addAll(arrayList, cls.getDeclaredFields());
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public static Field findField(Class<?> cls, String str) throws NoSuchFieldException {
        Class<?> superclass = cls;
        do {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            }
        } while (superclass != null);
        throw new NoSuchFieldException("Field '" + str + "' not found on class " + cls);
    }
}
