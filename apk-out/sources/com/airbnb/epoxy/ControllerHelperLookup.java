package com.airbnb.epoxy;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class ControllerHelperLookup {
    private static final String GENERATED_HELPER_CLASS_SUFFIX = "_EpoxyHelper";
    private static final Map<Class<?>, Constructor<?>> BINDINGS = new LinkedHashMap();
    private static final NoOpControllerHelper NO_OP_CONTROLLER_HELPER = new NoOpControllerHelper();

    ControllerHelperLookup() {
    }

    static ControllerHelper getHelperForController(EpoxyController epoxyController) {
        Constructor<?> constructorFindConstructorForClass = findConstructorForClass(epoxyController.getClass());
        if (constructorFindConstructorForClass == null) {
            return NO_OP_CONTROLLER_HELPER;
        }
        try {
            return (ControllerHelper) constructorFindConstructorForClass.newInstance(epoxyController);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Unable to invoke " + constructorFindConstructorForClass, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Unable to invoke " + constructorFindConstructorForClass, e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unable to get Epoxy helper class.", cause);
        }
    }

    private static Constructor<?> findConstructorForClass(Class<?> cls) {
        Constructor<?> constructorFindConstructorForClass;
        Map<Class<?>, Constructor<?>> map = BINDINGS;
        Constructor<?> constructor = map.get(cls);
        if (constructor != null || map.containsKey(cls)) {
            return constructor;
        }
        String name = cls.getName();
        if (name.startsWith("android.") || name.startsWith("java.")) {
            return null;
        }
        try {
            constructorFindConstructorForClass = Class.forName(name + GENERATED_HELPER_CLASS_SUFFIX).getConstructor(cls);
        } catch (ClassNotFoundException unused) {
            constructorFindConstructorForClass = findConstructorForClass(cls.getSuperclass());
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Unable to find Epoxy Helper constructor for " + name, e);
        }
        BINDINGS.put(cls, constructorFindConstructorForClass);
        return constructorFindConstructorForClass;
    }
}
