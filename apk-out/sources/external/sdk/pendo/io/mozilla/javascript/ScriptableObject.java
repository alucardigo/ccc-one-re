package external.sdk.pendo.io.mozilla.javascript;

import external.sdk.pendo.io.mozilla.javascript.annotations.JSConstructor;
import external.sdk.pendo.io.mozilla.javascript.annotations.JSFunction;
import external.sdk.pendo.io.mozilla.javascript.annotations.JSGetter;
import external.sdk.pendo.io.mozilla.javascript.annotations.JSSetter;
import external.sdk.pendo.io.mozilla.javascript.annotations.JSStaticFunction;
import external.sdk.pendo.io.mozilla.javascript.debug.DebuggableObject;
import io.ktor.util.date.GMTDateParser;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ScriptableObject implements Scriptable, SymbolScriptable, Serializable, DebuggableObject, ConstProperties {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CONST = 13;
    public static final int DONTENUM = 2;
    public static final int EMPTY = 0;
    private static final Method GET_ARRAY_LENGTH;
    private static final Comparator<Object> KEY_COMPARATOR;
    public static final int PERMANENT = 4;
    public static final int READONLY = 1;
    public static final int UNINITIALIZED_CONST = 8;
    private static final long serialVersionUID = 2829861078851942586L;
    private volatile Map<Object, Object> associatedValues;
    private transient ExternalArrayData externalData;
    private boolean isExtensible;
    private boolean isSealed;
    private Scriptable parentScopeObject;
    private Scriptable prototypeObject;
    private transient SlotMapContainer slotMap;

    public static final class KeyComparator implements Comparator<Object>, Serializable {
        private static final long serialVersionUID = 6411335891523988149L;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (!(obj instanceof Integer)) {
                return obj2 instanceof Integer ? 1 : 0;
            }
            if (obj2 instanceof Integer) {
                return ((Integer) obj).compareTo((Integer) obj2);
            }
            return -1;
        }
    }

    static {
        try {
            GET_ARRAY_LENGTH = ScriptableObject.class.getMethod("getExternalArrayLength", null);
            KEY_COMPARATOR = new KeyComparator();
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public ScriptableObject() {
        this.isExtensible = true;
        this.isSealed = false;
        this.slotMap = createSlotMap(0);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x019c  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01be  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:138:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x020c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0210  */
    /* JADX WARN: Code duplicated, block: B:144:0x0213  */
    /* JADX WARN: Code duplicated, block: B:147:0x0220  */
    /* JADX WARN: Code duplicated, block: B:149:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x0268  */
    /* JADX WARN: Code duplicated, block: B:169:0x026e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0276  */
    /* JADX WARN: Code duplicated, block: B:172:0x0279  */
    /* JADX WARN: Code duplicated, block: B:199:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    static <T extends Scriptable> BaseFunction buildClassCtor(Scriptable scriptable, Class<T> cls, boolean z, boolean z2) throws IllegalAccessException, InvocationTargetException {
        Constructor<?> constructor;
        Class<T> cls2;
        Scriptable objectPrototype;
        Member member;
        Member member2;
        Annotation annotation;
        GenericDeclaration genericDeclaration;
        String str;
        int i;
        HashSet hashSet;
        String propertyName;
        Method methodFindSetterMethod;
        int i2;
        Member member3;
        Constructor<?> constructor2;
        Method methodFindSingleMethod;
        String strDefineClass;
        BaseFunction baseFunction;
        Object prototypeProperty;
        Method[] methodList = FunctionObject.getMethodList(cls);
        int length = methodList.length;
        int i3 = 0;
        while (true) {
            int i4 = 3;
            int i5 = 2;
            int i6 = 1;
            if (i3 >= length) {
                Constructor<?>[] constructors = cls.getConstructors();
                int length2 = constructors.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i7];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    }
                    i7++;
                }
                if (constructor == null) {
                    throw Context.reportRuntimeErrorById("msg.zero.arg.ctor", cls.getName());
                }
                Scriptable scriptable2 = (Scriptable) constructor.newInstance(ScriptRuntime.emptyArgs);
                String className = scriptable2.getClassName();
                Object property = getProperty(getTopLevelScope(scriptable), className);
                if (!(property instanceof BaseFunction) || (prototypeProperty = (baseFunction = (BaseFunction) property).getPrototypeProperty()) == null) {
                    cls2 = cls;
                } else {
                    cls2 = cls;
                    if (cls2.equals(prototypeProperty.getClass())) {
                        return baseFunction;
                    }
                }
                if (z2) {
                    Class<? super T> superclass = cls2.getSuperclass();
                    if (!ScriptRuntime.ScriptableClass.isAssignableFrom(superclass) || Modifier.isAbstract(superclass.getModifiers()) || (strDefineClass = defineClass(scriptable, extendsScriptable(superclass), z, z2)) == null) {
                        objectPrototype = null;
                    } else {
                        objectPrototype = getClassPrototype(scriptable, strDefineClass);
                    }
                } else {
                    objectPrototype = null;
                }
                if (objectPrototype == null) {
                    objectPrototype = getObjectPrototype(scriptable);
                }
                scriptable2.setPrototype(objectPrototype);
                Member memberFindAnnotatedMember = findAnnotatedMember(methodList, JSConstructor.class);
                Member memberFindAnnotatedMember2 = memberFindAnnotatedMember;
                if (memberFindAnnotatedMember == null) {
                    memberFindAnnotatedMember2 = findAnnotatedMember(constructors, JSConstructor.class);
                }
                Member member4 = memberFindAnnotatedMember2;
                if (memberFindAnnotatedMember2 == null) {
                    methodFindSingleMethod = FunctionObject.findSingleMethod(methodList, "jsConstructor");
                }
                if (member4 == null) {
                    if (constructors.length == 1) {
                        constructor2 = constructors[0];
                    } else if (constructors.length == 2) {
                        if (constructors[0].getParameterTypes().length == 0) {
                            member4 = methodFindSingleMethod;
                            member4 = member4;
                            member4 = constructors[1];
                        } else if (constructors[1].getParameterTypes().length == 0) {
                            member4 = methodFindSingleMethod;
                            member4 = member4;
                            member4 = member4;
                            member4 = constructors[0];
                        }
                    }
                    if (member4 == null) {
                        member4 = methodFindSingleMethod;
                        member4 = constructor2;
                        throw Context.reportRuntimeErrorById("msg.ctor.multiple.parms", cls2.getName());
                    }
                }
                member4 = methodFindSingleMethod;
                member4 = constructor2;
                member4 = methodFindSingleMethod;
                FunctionObject functionObject = new FunctionObject(className, member4, scriptable);
                if (functionObject.isVarArgsMethod()) {
                    throw Context.reportRuntimeErrorById("msg.varargs.ctor", member4.getName());
                }
                functionObject.initAsConstructor(scriptable, scriptable2, 7);
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                int length3 = methodList.length;
                int i8 = 0;
                Method method = null;
                while (i8 < length3) {
                    int i9 = i6;
                    Method method2 = methodList[i8];
                    if (method2 == member) {
                        member = member4;
                        member2 = member;
                        hashSet2 = hashSet2;
                    } else {
                        String name = method2.getName();
                        int i10 = i5;
                        if (name.equals("finishInit")) {
                            Class<?>[] parameterTypes = method2.getParameterTypes();
                            if (parameterTypes.length == i4) {
                                Class<?> cls3 = parameterTypes[0];
                                Class<Scriptable> cls4 = ScriptRuntime.ScriptableClass;
                                if (cls3 == cls4) {
                                    member3 = member;
                                    if (parameterTypes[i9] == FunctionObject.class && parameterTypes[i10] == cls4 && Modifier.isStatic(method2.getModifiers())) {
                                        member = member4;
                                        member2 = member3;
                                        member2 = member3;
                                        member2 = member3;
                                        method = method2;
                                        member2 = member3;
                                    }
                                } else {
                                    member = member4;
                                    member = member4;
                                    member = member4;
                                    member2 = member;
                                }
                                member = member4;
                                member2 = member3;
                                member2 = member3;
                                member2 = member3;
                                member = member4;
                                member2 = member3;
                                member2 = member3;
                                member = member4;
                                member2 = member3;
                                member2 = member2;
                                if (name.indexOf(36) != -1 && !name.equals("jsConstructor")) {
                                    if (method2.isAnnotationPresent(JSFunction.class)) {
                                        member2 = member2;
                                        genericDeclaration = JSFunction.class;
                                    } else if (method2.isAnnotationPresent(JSStaticFunction.class)) {
                                        member2 = member2;
                                        genericDeclaration = JSStaticFunction.class;
                                    } else if (method2.isAnnotationPresent(JSGetter.class)) {
                                        member2 = member2;
                                        genericDeclaration = JSGetter.class;
                                    } else if (!method2.isAnnotationPresent(JSSetter.class)) {
                                        member2 = member2;
                                        member2 = member2;
                                        annotation = null;
                                        if (annotation == null) {
                                            str = "jsFunction_";
                                            if (!name.startsWith("jsFunction_")) {
                                                if (name.startsWith("jsStaticFunction_")) {
                                                    str = "jsStaticFunction_";
                                                } else if (name.startsWith("jsGet_")) {
                                                    member2 = member2;
                                                    str = "jsGet_";
                                                }
                                            }
                                        } else {
                                            str = null;
                                        }
                                        if (!(annotation instanceof JSStaticFunction) || str == "jsStaticFunction_") {
                                            i = i9;
                                        } else {
                                            i = 0;
                                        }
                                        if (i != 0) {
                                            hashSet = hashSet2;
                                        } else {
                                            hashSet = hashSet3;
                                        }
                                        int i11 = i;
                                        propertyName = getPropertyName(name, str, annotation);
                                        if (!hashSet.contains(propertyName)) {
                                            throw Context.reportRuntimeErrorById("duplicate.defineClass.name", name, propertyName);
                                        }
                                        hashSet.add(propertyName);
                                        if (!(annotation instanceof JSGetter) || str == "jsGet_") {
                                            i5 = i10;
                                            if (!(scriptable2 instanceof ScriptableObject)) {
                                                throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                            }
                                            methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                            if (methodFindSetterMethod != null) {
                                                i2 = 0;
                                            } else {
                                                i2 = i9;
                                            }
                                            ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                        } else {
                                            if (i11 != 0 && !Modifier.isStatic(method2.getModifiers())) {
                                                throw Context.reportRuntimeError("jsStaticFunction must be used with static method.");
                                            }
                                            FunctionObject functionObject2 = new FunctionObject(propertyName, method2, scriptable2);
                                            if (functionObject2.isVarArgsConstructor()) {
                                                throw Context.reportRuntimeErrorById("msg.varargs.fun", member2.getName());
                                            }
                                            i5 = i10;
                                            defineProperty(i11 != 0 ? functionObject : scriptable2, propertyName, functionObject2, i5);
                                            if (z) {
                                                functionObject2.sealObject();
                                            }
                                        }
                                    }
                                    annotation = method2.getAnnotation(genericDeclaration);
                                    if (annotation == null) {
                                        str = "jsFunction_";
                                        if (!name.startsWith("jsFunction_")) {
                                            if (name.startsWith("jsStaticFunction_")) {
                                                str = "jsStaticFunction_";
                                            } else if (name.startsWith("jsGet_")) {
                                                member2 = member2;
                                                str = "jsGet_";
                                            }
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (annotation instanceof JSStaticFunction) {
                                        i = i9;
                                    } else {
                                        i = i9;
                                    }
                                    if (i != 0) {
                                        hashSet = hashSet2;
                                    } else {
                                        hashSet = hashSet3;
                                    }
                                    int i12 = i;
                                    propertyName = getPropertyName(name, str, annotation);
                                    if (!hashSet.contains(propertyName)) {
                                        throw Context.reportRuntimeErrorById("duplicate.defineClass.name", name, propertyName);
                                    }
                                    hashSet.add(propertyName);
                                    if (annotation instanceof JSGetter) {
                                        i5 = i10;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i2 = 0;
                                        } else {
                                            i2 = i9;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                    } else {
                                        i5 = i10;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i2 = 0;
                                        } else {
                                            i2 = i9;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                    }
                                }
                            } else {
                                member = member4;
                                member = member4;
                                member = member4;
                                member2 = member;
                                member = member4;
                                member2 = member3;
                                member2 = member3;
                                member2 = member3;
                                member = member4;
                                member2 = member3;
                                member2 = member3;
                                member = member4;
                                member2 = member3;
                                member2 = member2;
                                if (name.indexOf(36) != -1) {
                                    if (method2.isAnnotationPresent(JSFunction.class)) {
                                        member2 = member2;
                                        genericDeclaration = JSFunction.class;
                                    } else if (method2.isAnnotationPresent(JSStaticFunction.class)) {
                                        member2 = member2;
                                        genericDeclaration = JSStaticFunction.class;
                                    } else if (method2.isAnnotationPresent(JSGetter.class)) {
                                        member2 = member2;
                                        genericDeclaration = JSGetter.class;
                                    } else if (!method2.isAnnotationPresent(JSSetter.class)) {
                                        member2 = member2;
                                        member2 = member2;
                                        annotation = null;
                                        if (annotation == null) {
                                            str = "jsFunction_";
                                            if (!name.startsWith("jsFunction_")) {
                                                if (name.startsWith("jsStaticFunction_")) {
                                                    str = "jsStaticFunction_";
                                                } else if (name.startsWith("jsGet_")) {
                                                    member2 = member2;
                                                    str = "jsGet_";
                                                }
                                            }
                                        } else {
                                            str = null;
                                        }
                                        if (annotation instanceof JSStaticFunction) {
                                            i = i9;
                                        } else {
                                            i = i9;
                                        }
                                        if (i != 0) {
                                            hashSet = hashSet2;
                                        } else {
                                            hashSet = hashSet3;
                                        }
                                        int i13 = i;
                                        propertyName = getPropertyName(name, str, annotation);
                                        if (!hashSet.contains(propertyName)) {
                                            throw Context.reportRuntimeErrorById("duplicate.defineClass.name", name, propertyName);
                                        }
                                        hashSet.add(propertyName);
                                        if (annotation instanceof JSGetter) {
                                            i5 = i10;
                                            if (!(scriptable2 instanceof ScriptableObject)) {
                                                throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                            }
                                            methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                            if (methodFindSetterMethod != null) {
                                                i2 = 0;
                                            } else {
                                                i2 = i9;
                                            }
                                            ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                        } else {
                                            i5 = i10;
                                            if (!(scriptable2 instanceof ScriptableObject)) {
                                                throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                            }
                                            methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                            if (methodFindSetterMethod != null) {
                                                i2 = 0;
                                            } else {
                                                i2 = i9;
                                            }
                                            ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                        }
                                    }
                                    annotation = method2.getAnnotation(genericDeclaration);
                                    if (annotation == null) {
                                        str = "jsFunction_";
                                        if (!name.startsWith("jsFunction_")) {
                                            if (name.startsWith("jsStaticFunction_")) {
                                                str = "jsStaticFunction_";
                                            } else if (name.startsWith("jsGet_")) {
                                                member2 = member2;
                                                str = "jsGet_";
                                            }
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (annotation instanceof JSStaticFunction) {
                                        i = i9;
                                    } else {
                                        i = i9;
                                    }
                                    if (i != 0) {
                                        hashSet = hashSet2;
                                    } else {
                                        hashSet = hashSet3;
                                    }
                                    int i14 = i;
                                    propertyName = getPropertyName(name, str, annotation);
                                    if (!hashSet.contains(propertyName)) {
                                        throw Context.reportRuntimeErrorById("duplicate.defineClass.name", name, propertyName);
                                    }
                                    hashSet.add(propertyName);
                                    if (annotation instanceof JSGetter) {
                                        i5 = i10;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i2 = 0;
                                        } else {
                                            i2 = i9;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                    } else {
                                        i5 = i10;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i2 = 0;
                                        } else {
                                            i2 = i9;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                    }
                                }
                            }
                        } else {
                            member = member4;
                            member = member4;
                            member = member4;
                            member2 = member;
                            member = member4;
                            member2 = member3;
                            member2 = member3;
                            member2 = member3;
                            member = member4;
                            member2 = member3;
                            member2 = member3;
                            member = member4;
                            member2 = member3;
                            member2 = member2;
                            if (name.indexOf(36) != -1) {
                                if (method2.isAnnotationPresent(JSFunction.class)) {
                                    member2 = member2;
                                    genericDeclaration = JSFunction.class;
                                } else if (method2.isAnnotationPresent(JSStaticFunction.class)) {
                                    member2 = member2;
                                    genericDeclaration = JSStaticFunction.class;
                                } else if (method2.isAnnotationPresent(JSGetter.class)) {
                                    member2 = member2;
                                    genericDeclaration = JSGetter.class;
                                } else if (!method2.isAnnotationPresent(JSSetter.class)) {
                                    member2 = member2;
                                    member2 = member2;
                                    annotation = null;
                                    if (annotation == null) {
                                        str = "jsFunction_";
                                        if (!name.startsWith("jsFunction_")) {
                                            if (name.startsWith("jsStaticFunction_")) {
                                                str = "jsStaticFunction_";
                                            } else if (name.startsWith("jsGet_")) {
                                                member2 = member2;
                                                str = "jsGet_";
                                            }
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (annotation instanceof JSStaticFunction) {
                                        i = i9;
                                    } else {
                                        i = i9;
                                    }
                                    if (i != 0) {
                                        hashSet = hashSet2;
                                    } else {
                                        hashSet = hashSet3;
                                    }
                                    int i15 = i;
                                    propertyName = getPropertyName(name, str, annotation);
                                    if (!hashSet.contains(propertyName)) {
                                        throw Context.reportRuntimeErrorById("duplicate.defineClass.name", name, propertyName);
                                    }
                                    hashSet.add(propertyName);
                                    if (annotation instanceof JSGetter) {
                                        i5 = i10;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i2 = 0;
                                        } else {
                                            i2 = i9;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                    } else {
                                        i5 = i10;
                                        if (!(scriptable2 instanceof ScriptableObject)) {
                                            throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                        }
                                        methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                        if (methodFindSetterMethod != null) {
                                            i2 = 0;
                                        } else {
                                            i2 = i9;
                                        }
                                        ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                    }
                                }
                                annotation = method2.getAnnotation(genericDeclaration);
                                if (annotation == null) {
                                    str = "jsFunction_";
                                    if (!name.startsWith("jsFunction_")) {
                                        if (name.startsWith("jsStaticFunction_")) {
                                            str = "jsStaticFunction_";
                                        } else if (name.startsWith("jsGet_")) {
                                            member2 = member2;
                                            str = "jsGet_";
                                        }
                                    }
                                } else {
                                    str = null;
                                }
                                if (annotation instanceof JSStaticFunction) {
                                    i = i9;
                                } else {
                                    i = i9;
                                }
                                if (i != 0) {
                                    hashSet = hashSet2;
                                } else {
                                    hashSet = hashSet3;
                                }
                                int i16 = i;
                                propertyName = getPropertyName(name, str, annotation);
                                if (!hashSet.contains(propertyName)) {
                                    throw Context.reportRuntimeErrorById("duplicate.defineClass.name", name, propertyName);
                                }
                                hashSet.add(propertyName);
                                if (annotation instanceof JSGetter) {
                                    i5 = i10;
                                    if (!(scriptable2 instanceof ScriptableObject)) {
                                        throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                    }
                                    methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                    if (methodFindSetterMethod != null) {
                                        i2 = 0;
                                    } else {
                                        i2 = i9;
                                    }
                                    ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                } else {
                                    i5 = i10;
                                    if (!(scriptable2 instanceof ScriptableObject)) {
                                        throw Context.reportRuntimeErrorById("msg.extend.scriptable", scriptable2.getClass().toString(), propertyName);
                                    }
                                    methodFindSetterMethod = findSetterMethod(methodList, propertyName, "jsSet_");
                                    if (methodFindSetterMethod != null) {
                                        i2 = 0;
                                    } else {
                                        i2 = i9;
                                    }
                                    ((ScriptableObject) scriptable2).defineProperty(propertyName, null, method2, methodFindSetterMethod, i2 | 6);
                                }
                            }
                        }
                        member2 = member2;
                        member2 = member2;
                        member2 = member2;
                        member2 = member2;
                        hashSet2 = hashSet2;
                        i5 = i10;
                    }
                    i8++;
                    member = member2;
                    hashSet2 = hashSet2;
                    i6 = i9;
                    i4 = 3;
                }
                if (method != null) {
                    member = member4;
                    method.invoke(null, scriptable, functionObject, scriptable2);
                }
                if (z) {
                    functionObject.sealObject();
                    if (scriptable2 instanceof ScriptableObject) {
                        ((ScriptableObject) scriptable2).sealObject();
                    }
                }
                return functionObject;
            }
            Method method3 = methodList[i3];
            if (method3.getName().equals("init")) {
                Class<?>[] parameterTypes2 = method3.getParameterTypes();
                if (parameterTypes2.length == 3 && parameterTypes2[0] == ScriptRuntime.ContextClass && parameterTypes2[1] == ScriptRuntime.ScriptableClass && parameterTypes2[2] == Boolean.TYPE && Modifier.isStatic(method3.getModifiers())) {
                    method3.invoke(null, Context.getContext(), scriptable, z ? Boolean.TRUE : Boolean.FALSE);
                    return null;
                }
                if (parameterTypes2.length == 1 && parameterTypes2[0] == ScriptRuntime.ScriptableClass && Modifier.isStatic(method3.getModifiers())) {
                    method3.invoke(null, scriptable);
                    return null;
                }
            }
            i3++;
        }
    }

    protected static ScriptableObject buildDataDescriptor(Scriptable scriptable, Object obj, int i) {
        NativeObject nativeObject = new NativeObject();
        ScriptRuntime.setBuiltinProtoAndParent(nativeObject, scriptable, TopLevel.Builtins.Object);
        nativeObject.defineProperty("value", obj, 0);
        nativeObject.setCommonDescriptorProperties(i, true);
        return nativeObject;
    }

    public static Object callMethod(Context context, Scriptable scriptable, String str, Object[] objArr) {
        Object property = getProperty(scriptable, str);
        if (!(property instanceof Function)) {
            throw ScriptRuntime.notFunctionError(scriptable, str);
        }
        Function function = (Function) property;
        Scriptable topLevelScope = getTopLevelScope(scriptable);
        return context != null ? function.call(context, topLevelScope, scriptable, objArr) : Context.call(null, function, topLevelScope, scriptable, objArr);
    }

    private void checkNotSealed(Object obj, int i) {
        if (isSealed()) {
            throw Context.reportRuntimeErrorById("msg.modify.sealed", obj != null ? obj.toString() : Integer.toString(i));
        }
    }

    static void checkValidAttributes(int i) {
        if ((i & (-16)) != 0) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    private static SlotMapContainer createSlotMap(int i) {
        Context currentContext = Context.getCurrentContext();
        return (currentContext == null || !currentContext.hasFeature(17)) ? new SlotMapContainer(i) : new ThreadSafeSlotMapContainer(i);
    }

    public static <T extends Scriptable> String defineClass(Scriptable scriptable, Class<T> cls, boolean z, boolean z2) throws IllegalAccessException, InvocationTargetException {
        BaseFunction baseFunctionBuildClassCtor = buildClassCtor(scriptable, cls, z, z2);
        if (baseFunctionBuildClassCtor == null) {
            return null;
        }
        String className = baseFunctionBuildClassCtor.getClassPrototype().getClassName();
        defineProperty(scriptable, className, baseFunctionBuildClassCtor, 2);
        return className;
    }

    public static void defineConstProperty(Scriptable scriptable, String str) {
        if (scriptable instanceof ConstProperties) {
            ((ConstProperties) scriptable).defineConst(str, scriptable);
        } else {
            defineProperty(scriptable, str, Undefined.instance, 13);
        }
    }

    public static boolean deleteProperty(Scriptable scriptable, int i) {
        Scriptable base = getBase(scriptable, i);
        if (base == null) {
            return true;
        }
        base.delete(i);
        return !base.has(i, scriptable);
    }

    protected static Scriptable ensureScriptable(Object obj) {
        if (obj instanceof Scriptable) {
            return (Scriptable) obj;
        }
        throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(obj));
    }

    protected static ScriptableObject ensureScriptableObject(Object obj) {
        if (obj instanceof ScriptableObject) {
            return (ScriptableObject) obj;
        }
        if (obj instanceof Delegator) {
            return (ScriptableObject) ((Delegator) obj).getDelegee();
        }
        throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(obj));
    }

    protected static SymbolScriptable ensureSymbolScriptable(Object obj) {
        if (obj instanceof SymbolScriptable) {
            return (SymbolScriptable) obj;
        }
        throw ScriptRuntime.typeErrorById("msg.object.not.symbolscriptable", ScriptRuntime.typeof(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T extends Scriptable> Class<T> extendsScriptable(Class<?> cls) {
        if (ScriptRuntime.ScriptableClass.isAssignableFrom(cls)) {
            return cls;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Member findAnnotatedMember(AccessibleObject[] accessibleObjectArr, Class<? extends Annotation> cls) {
        for (Method method : accessibleObjectArr) {
            if (method.isAnnotationPresent(cls)) {
                return method;
            }
        }
        return null;
    }

    private static Method findSetterMethod(Method[] methodArr, String str, String str2) {
        StringBuilder sb = new StringBuilder("set");
        sb.append(Character.toUpperCase(str.charAt(0)));
        sb.append(str.substring(1));
        String string = sb.toString();
        for (Method method : methodArr) {
            JSSetter jSSetter = (JSSetter) method.getAnnotation(JSSetter.class);
            if (jSSetter != null && (str.equals(jSSetter.value()) || ("".equals(jSSetter.value()) && string.equals(method.getName())))) {
                return method;
            }
        }
        String str3 = str2 + str;
        for (Method method2 : methodArr) {
            if (str3.equals(method2.getName())) {
                return method2;
            }
        }
        return null;
    }

    public static Scriptable getArrayPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.Array);
    }

    private Slot getAttributeSlot(Symbol symbol) {
        Slot slotQuery = this.slotMap.query(symbol, 0);
        if (slotQuery != null) {
            return slotQuery;
        }
        throw Context.reportRuntimeErrorById("msg.prop.not.found", symbol);
    }

    static Scriptable getBase(Scriptable scriptable, int i) {
        Scriptable prototype = scriptable;
        while (!prototype.has(i, scriptable)) {
            prototype = prototype.getPrototype();
            if (prototype == null) {
                return prototype;
            }
        }
        return prototype;
    }

    public static Scriptable getClassPrototype(Scriptable scriptable, String str) {
        Object prototypeProperty;
        Object property = getProperty(getTopLevelScope(scriptable), str);
        if (!(property instanceof BaseFunction)) {
            if (property instanceof Scriptable) {
                Scriptable scriptable2 = (Scriptable) property;
                prototypeProperty = scriptable2.get("prototype", scriptable2);
            }
            return null;
        }
        prototypeProperty = ((BaseFunction) property).getPrototypeProperty();
        if (prototypeProperty instanceof Scriptable) {
            return (Scriptable) prototypeProperty;
        }
        return null;
    }

    public static Object getDefaultValue(Scriptable scriptable, Class<?> cls) {
        Context context = null;
        for (int i = 0; i < 2; i++) {
            boolean z = true;
            if (cls != ScriptRuntime.StringClass ? i != 1 : i != 0) {
                z = false;
            }
            Object property = getProperty(scriptable, z ? "toString" : "valueOf");
            if (property instanceof Function) {
                Function function = (Function) property;
                if (context == null) {
                    context = Context.getContext();
                }
                Object objCall = function.call(context, function.getParentScope(), scriptable, ScriptRuntime.emptyArgs);
                if (objCall != null) {
                    if ((objCall instanceof Scriptable) && cls != ScriptRuntime.ScriptableClass && cls != ScriptRuntime.FunctionClass) {
                        if (z && (objCall instanceof Wrapper)) {
                            objCall = ((Wrapper) objCall).unwrap();
                            if (objCall instanceof String) {
                            }
                        }
                    }
                    return objCall;
                }
                continue;
            }
        }
        throw ScriptRuntime.typeErrorById("msg.default.value", cls == null ? "undefined" : cls.getName());
    }

    public static Scriptable getFunctionPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.Function);
    }

    public static Scriptable getGeneratorFunctionPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.GeneratorFunction);
    }

    public static Scriptable getObjectPrototype(Scriptable scriptable) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scriptable), TopLevel.Builtins.Object);
    }

    public static Object getProperty(Scriptable scriptable, int i) {
        Object obj;
        Scriptable prototype = scriptable;
        do {
            obj = prototype.get(i, scriptable);
            if (obj != Scriptable.NOT_FOUND) {
                break;
            }
            prototype = prototype.getPrototype();
        } while (prototype != null);
        return obj;
    }

    public static Object[] getPropertyIds(Scriptable scriptable) {
        if (scriptable == null) {
            return ScriptRuntime.emptyArgs;
        }
        Object[] ids = scriptable.getIds();
        ObjToIntMap objToIntMap = null;
        while (true) {
            scriptable = scriptable.getPrototype();
            if (scriptable == null) {
                break;
            }
            Object[] ids2 = scriptable.getIds();
            if (ids2.length != 0) {
                if (objToIntMap == null) {
                    if (ids.length == 0) {
                        ids = ids2;
                    } else {
                        objToIntMap = new ObjToIntMap(ids.length + ids2.length);
                        for (int i = 0; i != ids.length; i++) {
                            objToIntMap.intern(ids[i]);
                        }
                        ids = null;
                    }
                }
                for (int i2 = 0; i2 != ids2.length; i2++) {
                    objToIntMap.intern(ids2[i2]);
                }
            }
        }
        return objToIntMap != null ? objToIntMap.getKeys() : ids;
    }

    private static String getPropertyName(String str, String str2, Annotation annotation) {
        String strValue;
        if (str2 != null) {
            return str.substring(str2.length());
        }
        if (annotation instanceof JSGetter) {
            strValue = ((JSGetter) annotation).value();
            if ((strValue == null || strValue.length() == 0) && str.length() > 3 && str.startsWith("get")) {
                strValue = str.substring(3);
                if (Character.isUpperCase(strValue.charAt(0))) {
                    if (strValue.length() == 1) {
                        strValue = strValue.toLowerCase();
                    } else if (!Character.isUpperCase(strValue.charAt(1))) {
                        strValue = Character.toLowerCase(strValue.charAt(0)) + strValue.substring(1);
                    }
                }
            }
        } else if (annotation instanceof JSFunction) {
            strValue = ((JSFunction) annotation).value();
        } else {
            strValue = annotation instanceof JSStaticFunction ? ((JSStaticFunction) annotation).value() : null;
        }
        return (strValue == null || strValue.length() == 0) ? str : strValue;
    }

    public static Scriptable getTopLevelScope(Scriptable scriptable) {
        while (true) {
            Scriptable parentScope = scriptable.getParentScope();
            if (parentScope == null) {
                return scriptable;
            }
            scriptable = parentScope;
        }
    }

    public static Object getTopScopeValue(Scriptable scriptable, Object obj) {
        Object associatedValue;
        Scriptable topLevelScope = getTopLevelScope(scriptable);
        do {
            if ((topLevelScope instanceof ScriptableObject) && (associatedValue = ((ScriptableObject) topLevelScope).getAssociatedValue(obj)) != null) {
                return associatedValue;
            }
            topLevelScope = topLevelScope.getPrototype();
        } while (topLevelScope != null);
        return null;
    }

    public static <T> T getTypedProperty(Scriptable scriptable, int i, Class<T> cls) {
        Object property = getProperty(scriptable, i);
        if (property == Scriptable.NOT_FOUND) {
            property = null;
        }
        return cls.cast(Context.jsToJava(property, cls));
    }

    public static boolean hasProperty(Scriptable scriptable, int i) {
        return getBase(scriptable, i) != null;
    }

    protected static boolean isAccessorDescriptor(ScriptableObject scriptableObject) {
        return hasProperty(scriptableObject, "get") || hasProperty(scriptableObject, "set");
    }

    protected static boolean isDataDescriptor(ScriptableObject scriptableObject) {
        return hasProperty(scriptableObject, "value") || hasProperty(scriptableObject, "writable");
    }

    protected static boolean isFalse(Object obj) {
        return !isTrue(obj);
    }

    protected static boolean isTrue(Object obj) {
        return obj != Scriptable.NOT_FOUND && ScriptRuntime.toBoolean(obj);
    }

    private boolean putConstImpl(String str, int i, Scriptable scriptable, Object obj, int i2) {
        Slot slotQuery;
        if (!this.isExtensible && Context.getContext().isStrictMode()) {
            throw ScriptRuntime.typeErrorById("msg.not.extensible", new Object[0]);
        }
        if (this != scriptable) {
            slotQuery = this.slotMap.query(str, i);
            if (slotQuery == null) {
                return false;
            }
        } else {
            if (isExtensible()) {
                checkNotSealed(str, i);
                Slot slotModify = this.slotMap.modify(str, i, 13);
                int attributes = slotModify.getAttributes();
                if ((attributes & 1) == 0) {
                    throw Context.reportRuntimeErrorById("msg.var.redecl", str);
                }
                if ((attributes & 8) != 0) {
                    slotModify.value = obj;
                    if (i2 != 8) {
                        slotModify.setAttributes(attributes & (-9));
                    }
                }
                return true;
            }
            slotQuery = this.slotMap.query(str, i);
            if (slotQuery == null) {
                return true;
            }
        }
        return slotQuery.setValue(obj, this, scriptable);
    }

    public static void putConstProperty(Scriptable scriptable, String str, Object obj) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            base = scriptable;
        }
        if (base instanceof ConstProperties) {
            ((ConstProperties) base).putConst(str, scriptable, obj);
        }
    }

    private boolean putImpl(Object obj, int i, Scriptable scriptable, Object obj2) {
        return putImpl(obj, i, scriptable, obj2, Context.isCurrentContextStrict());
    }

    public static void putProperty(Scriptable scriptable, int i, Object obj) {
        Scriptable base = getBase(scriptable, i);
        if (base == null) {
            base = scriptable;
        }
        base.put(i, scriptable, obj);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        this.slotMap = createSlotMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.slotMap.add((Slot) objectInputStream.readObject());
        }
    }

    public static void redefineProperty(Scriptable scriptable, String str, boolean z) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            return;
        }
        if ((base instanceof ConstProperties) && ((ConstProperties) base).isConst(str)) {
            throw ScriptRuntime.typeErrorById("msg.const.redecl", str);
        }
        if (z) {
            throw ScriptRuntime.typeErrorById("msg.var.redecl", str);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        long lock = this.slotMap.readLock();
        try {
            int iDirtySize = this.slotMap.dirtySize();
            if (iDirtySize == 0) {
                objectOutputStream.writeInt(0);
            } else {
                objectOutputStream.writeInt(iDirtySize);
                Iterator<Slot> it = this.slotMap.iterator();
                while (it.hasNext()) {
                    objectOutputStream.writeObject(it.next());
                }
            }
        } finally {
            this.slotMap.unlockRead(lock);
        }
    }

    void addLazilyInitializedValue(String str, int i, LazilyLoadedCtor lazilyLoadedCtor, int i2) {
        LazyLoadSlot lazyLoadSlot;
        if (str != null && i != 0) {
            throw new IllegalArgumentException(str);
        }
        checkNotSealed(str, i);
        Slot slotModify = this.slotMap.modify(str, i, 0);
        if (slotModify instanceof LazyLoadSlot) {
            lazyLoadSlot = (LazyLoadSlot) slotModify;
        } else {
            LazyLoadSlot lazyLoadSlot2 = new LazyLoadSlot(slotModify);
            this.slotMap.replace(slotModify, lazyLoadSlot2);
            lazyLoadSlot = lazyLoadSlot2;
        }
        lazyLoadSlot.setAttributes(i2);
        lazyLoadSlot.value = lazilyLoadedCtor;
    }

    protected int applyDescriptorToAttributeBitset(int i, ScriptableObject scriptableObject) {
        Object property = getProperty(scriptableObject, "enumerable");
        Object obj = Scriptable.NOT_FOUND;
        if (property != obj) {
            i = ScriptRuntime.toBoolean(property) ? i & (-3) : i | 2;
        }
        Object property2 = getProperty(scriptableObject, "writable");
        if (property2 != obj) {
            i = ScriptRuntime.toBoolean(property2) ? i & (-2) : i | 1;
        }
        Object property3 = getProperty(scriptableObject, "configurable");
        if (property3 != obj) {
            return ScriptRuntime.toBoolean(property3) ? i & (-5) : i | 4;
        }
        return i;
    }

    public final synchronized Object associateValue(Object obj, Object obj2) {
        Map map;
        try {
            if (obj2 == null) {
                throw new IllegalArgumentException();
            }
            map = this.associatedValues;
            if (map == null) {
                map = new HashMap();
                this.associatedValues = map;
            }
        } catch (Throwable th) {
            throw th;
        }
        return Kit.initHash(map, obj, obj2);
    }

    public boolean avoidObjectDetection() {
        return false;
    }

    protected void checkPropertyChange(Object obj, ScriptableObject scriptableObject, ScriptableObject scriptableObject2) {
        if (scriptableObject == null) {
            if (!isExtensible()) {
                throw ScriptRuntime.typeErrorById("msg.not.extensible", new Object[0]);
            }
            return;
        }
        if (isFalse(scriptableObject.get("configurable", scriptableObject))) {
            if (isTrue(getProperty(scriptableObject2, "configurable"))) {
                throw ScriptRuntime.typeErrorById("msg.change.configurable.false.to.true", obj);
            }
            if (isTrue(scriptableObject.get("enumerable", scriptableObject)) != isTrue(getProperty(scriptableObject2, "enumerable"))) {
                throw ScriptRuntime.typeErrorById("msg.change.enumerable.with.configurable.false", obj);
            }
            boolean zIsDataDescriptor = isDataDescriptor(scriptableObject2);
            boolean zIsAccessorDescriptor = isAccessorDescriptor(scriptableObject2);
            if (zIsDataDescriptor || zIsAccessorDescriptor) {
                if (zIsDataDescriptor && isDataDescriptor(scriptableObject)) {
                    if (isFalse(scriptableObject.get("writable", scriptableObject))) {
                        if (isTrue(getProperty(scriptableObject2, "writable"))) {
                            throw ScriptRuntime.typeErrorById("msg.change.writable.false.to.true.with.configurable.false", obj);
                        }
                        if (!sameValue(getProperty(scriptableObject2, "value"), scriptableObject.get("value", scriptableObject))) {
                            throw ScriptRuntime.typeErrorById("msg.change.value.with.writable.false", obj);
                        }
                        return;
                    }
                    return;
                }
                if (!zIsAccessorDescriptor || !isAccessorDescriptor(scriptableObject)) {
                    if (!isDataDescriptor(scriptableObject)) {
                        throw ScriptRuntime.typeErrorById("msg.change.property.accessor.to.data.with.configurable.false", obj);
                    }
                    throw ScriptRuntime.typeErrorById("msg.change.property.data.to.accessor.with.configurable.false", obj);
                }
                if (!sameValue(getProperty(scriptableObject2, "set"), scriptableObject.get("set", scriptableObject))) {
                    throw ScriptRuntime.typeErrorById("msg.change.setter.with.configurable.false", obj);
                }
                if (!sameValue(getProperty(scriptableObject2, "get"), scriptableObject.get("get", scriptableObject))) {
                    throw ScriptRuntime.typeErrorById("msg.change.getter.with.configurable.false", obj);
                }
            }
        }
    }

    protected void checkPropertyDefinition(ScriptableObject scriptableObject) {
        Object property = getProperty(scriptableObject, "get");
        Object obj = Scriptable.NOT_FOUND;
        if (property != obj && property != Undefined.instance && !(property instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(property);
        }
        Object property2 = getProperty(scriptableObject, "set");
        if (property2 != obj && property2 != Undefined.instance && !(property2 instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(property2);
        }
        if (isDataDescriptor(scriptableObject) && isAccessorDescriptor(scriptableObject)) {
            throw ScriptRuntime.typeErrorById("msg.both.data.and.accessor.desc", new Object[0]);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ConstProperties
    public void defineConst(String str, Scriptable scriptable) {
        if (putConstImpl(str, 0, scriptable, Undefined.instance, 8)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        if (scriptable instanceof ConstProperties) {
            ((ConstProperties) scriptable).defineConst(str, scriptable);
        }
    }

    public void defineFunctionProperties(String[] strArr, Class<?> cls, int i) {
        Method[] methodList = FunctionObject.getMethodList(cls);
        for (String str : strArr) {
            Method methodFindSingleMethod = FunctionObject.findSingleMethod(methodList, str);
            if (methodFindSingleMethod == null) {
                throw Context.reportRuntimeErrorById("msg.method.not.found", str, cls.getName());
            }
            defineProperty(str, new FunctionObject(str, methodFindSingleMethod, this), i);
        }
    }

    public void defineOwnProperties(Context context, ScriptableObject scriptableObject) {
        Object[] ids = scriptableObject.getIds(false, true);
        ScriptableObject[] scriptableObjectArr = new ScriptableObject[ids.length];
        int length = ids.length;
        for (int i = 0; i < length; i++) {
            ScriptableObject scriptableObjectEnsureScriptableObject = ensureScriptableObject(ScriptRuntime.getObjectElem((Scriptable) scriptableObject, ids[i], context));
            checkPropertyDefinition(scriptableObjectEnsureScriptableObject);
            scriptableObjectArr[i] = scriptableObjectEnsureScriptableObject;
        }
        int length2 = ids.length;
        for (int i2 = 0; i2 < length2; i2++) {
            defineOwnProperty(context, ids[i2], scriptableObjectArr[i2]);
        }
    }

    public void defineOwnProperty(Context context, Object obj, ScriptableObject scriptableObject) {
        checkPropertyDefinition(scriptableObject);
        defineOwnProperty(context, obj, scriptableObject, true);
    }

    protected void defineProperty(Scriptable scriptable, String str, int i, Callable callable, int i2, int i3) {
        LambdaFunction lambdaFunction = new LambdaFunction(scriptable, str, i, callable);
        lambdaFunction.setStandardPropertyAttributes(i3);
        defineProperty(str, lambdaFunction, i2);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void delete(int i) {
        checkNotSealed(null, i);
        this.slotMap.remove(null, i);
    }

    protected Object equivalentValues(Object obj) {
        return this == obj ? Boolean.TRUE : Scriptable.NOT_FOUND;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object get(int i, Scriptable scriptable) {
        ExternalArrayData externalArrayData = this.externalData;
        if (externalArrayData != null) {
            return i < externalArrayData.getArrayLength() ? this.externalData.getArrayElement(i) : Scriptable.NOT_FOUND;
        }
        Slot slotQuery = this.slotMap.query(null, i);
        return slotQuery == null ? Scriptable.NOT_FOUND : slotQuery.getValue(scriptable);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.debug.DebuggableObject
    public Object[] getAllIds() {
        return getIds(true, false);
    }

    public final Object getAssociatedValue(Object obj) {
        Map<Object, Object> map = this.associatedValues;
        if (map == null) {
            return null;
        }
        return map.get(obj);
    }

    public int getAttributes(int i) {
        return getAttributeSlot(null, i).getAttributes();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public abstract String getClassName();

    public ExternalArrayData getExternalArrayData() {
        return this.externalData;
    }

    public Object getExternalArrayLength() {
        ExternalArrayData externalArrayData = this.externalData;
        return Integer.valueOf(externalArrayData == null ? 0 : externalArrayData.getArrayLength());
    }

    public Object getGetterOrSetter(String str, int i, Scriptable scriptable, boolean z) {
        if (str != null && i != 0) {
            throw new IllegalArgumentException(str);
        }
        Slot slotQuery = this.slotMap.query(str, i);
        if (slotQuery == null) {
            return null;
        }
        Function setterFunction = z ? slotQuery.getSetterFunction(str, scriptable) : slotQuery.getGetterFunction(str, scriptable);
        return setterFunction == null ? Undefined.instance : setterFunction;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object[] getIds() {
        return getIds(false, false);
    }

    protected ScriptableObject getOwnPropertyDescriptor(Context context, Object obj) {
        Slot slotQuerySlot = querySlot(context, obj);
        if (slotQuerySlot == null) {
            return null;
        }
        return slotQuerySlot.getPropertyDescriptor(context, this);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Scriptable getParentScope() {
        return this.parentScopeObject;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Scriptable getPrototype() {
        return this.prototypeObject;
    }

    public String getTypeOf() {
        return avoidObjectDetection() ? "undefined" : "object";
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public boolean has(int i, Scriptable scriptable) {
        ExternalArrayData externalArrayData = this.externalData;
        if (externalArrayData != null) {
            return i < externalArrayData.getArrayLength();
        }
        return this.slotMap.query(null, i) != null;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public boolean hasInstance(Scriptable scriptable) {
        return ScriptRuntime.jsDelegatesTo(scriptable, this);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ConstProperties
    public boolean isConst(String str) {
        Slot slotQuery = this.slotMap.query(str, 0);
        return slotQuery != null && (slotQuery.getAttributes() & 5) == 5;
    }

    public boolean isEmpty() {
        return this.slotMap.isEmpty();
    }

    public boolean isExtensible() {
        return this.isExtensible;
    }

    protected boolean isGenericDescriptor(ScriptableObject scriptableObject) {
        return (isDataDescriptor(scriptableObject) || isAccessorDescriptor(scriptableObject)) ? false : true;
    }

    protected boolean isGetterOrSetter(String str, int i, boolean z) {
        Slot slotQuery = this.slotMap.query(str, i);
        return slotQuery != null && slotQuery.isSetterSlot();
    }

    public final boolean isSealed() {
        return this.isSealed;
    }

    public void preventExtensions() {
        this.isExtensible = false;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void put(int i, Scriptable scriptable, Object obj) {
        ExternalArrayData externalArrayData = this.externalData;
        if (externalArrayData != null) {
            if (i >= externalArrayData.getArrayLength()) {
                throw new JavaScriptException(ScriptRuntime.newNativeError(Context.getCurrentContext(), this, TopLevel.NativeErrors.RangeError, new Object[]{"External array index out of bounds "}), null, 0);
            }
            this.externalData.setArrayElement(i, obj);
        } else {
            if (putImpl(null, i, scriptable, obj)) {
                return;
            }
            if (scriptable == this) {
                throw Kit.codeBug();
            }
            scriptable.put(i, scriptable, obj);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ConstProperties
    public void putConst(String str, Scriptable scriptable, Object obj) {
        if (putConstImpl(str, 0, scriptable, obj, 1)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        if (scriptable instanceof ConstProperties) {
            ((ConstProperties) scriptable).putConst(str, scriptable, obj);
        } else {
            scriptable.put(str, scriptable, obj);
        }
    }

    protected Slot querySlot(Context context, Object obj) {
        if (obj instanceof Symbol) {
            return this.slotMap.query(obj, 0);
        }
        ScriptRuntime.StringIdOrIndex stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(obj);
        String str = stringIdOrIndex.stringId;
        SlotMapContainer slotMapContainer = this.slotMap;
        return str == null ? slotMapContainer.query(null, stringIdOrIndex.index) : slotMapContainer.query(str, 0);
    }

    protected boolean sameValue(Object obj, Object obj2) {
        Object obj3 = Scriptable.NOT_FOUND;
        if (obj == obj3) {
            return true;
        }
        if (obj2 == obj3) {
            obj2 = Undefined.instance;
        }
        if ((obj2 instanceof Number) && (obj instanceof Number)) {
            double dDoubleValue = ((Number) obj2).doubleValue();
            double dDoubleValue2 = ((Number) obj).doubleValue();
            if (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2)) {
                return true;
            }
            if (dDoubleValue == 0.0d && Double.doubleToLongBits(dDoubleValue) != Double.doubleToLongBits(dDoubleValue2)) {
                return false;
            }
        }
        return ScriptRuntime.shallowEq(obj2, obj);
    }

    public void sealObject() {
        if (this.isSealed) {
            return;
        }
        long lock = this.slotMap.readLock();
        try {
            for (Slot slot : this.slotMap) {
                Object obj = slot.value;
                if (obj instanceof LazilyLoadedCtor) {
                    LazilyLoadedCtor lazilyLoadedCtor = (LazilyLoadedCtor) obj;
                    try {
                        lazilyLoadedCtor.init();
                        slot.value = lazilyLoadedCtor.getValue();
                    } catch (Throwable th) {
                        slot.value = lazilyLoadedCtor.getValue();
                        throw th;
                    }
                }
            }
            this.isSealed = true;
            this.slotMap.unlockRead(lock);
        } catch (Throwable th2) {
            this.slotMap.unlockRead(lock);
            throw th2;
        }
    }

    public void setAttributes(int i, int i2) {
        checkNotSealed(null, i);
        this.slotMap.modify(null, i, 0).setAttributes(i2);
    }

    protected void setCommonDescriptorProperties(int i, boolean z) {
        if (z) {
            defineProperty("writable", Boolean.valueOf((i & 1) == 0), 0);
        }
        defineProperty("enumerable", Boolean.valueOf((i & 2) == 0), 0);
        defineProperty("configurable", Boolean.valueOf((i & 4) == 0), 0);
    }

    public void setExternalArrayData(ExternalArrayData externalArrayData) {
        this.externalData = externalArrayData;
        if (externalArrayData == null) {
            delete("length");
        } else {
            defineProperty("length", null, GET_ARRAY_LENGTH, null, 3);
        }
    }

    public void setGetterOrSetter(String str, int i, Callable callable, boolean z) {
        AccessorSlot accessorSlot;
        if (str != null && i != 0) {
            throw new IllegalArgumentException(str);
        }
        checkNotSealed(str, i);
        boolean zIsExtensible = isExtensible();
        SlotMapContainer slotMapContainer = this.slotMap;
        if (zIsExtensible) {
            Slot slotModify = slotMapContainer.modify(str, i, 0);
            if (slotModify instanceof AccessorSlot) {
                accessorSlot = (AccessorSlot) slotModify;
            } else {
                AccessorSlot accessorSlot2 = new AccessorSlot(slotModify);
                this.slotMap.replace(slotModify, accessorSlot2);
                accessorSlot = accessorSlot2;
            }
        } else {
            Slot slotQuery = slotMapContainer.query(str, i);
            if (!(slotQuery instanceof AccessorSlot)) {
                return;
            } else {
                accessorSlot = (AccessorSlot) slotQuery;
            }
        }
        if ((accessorSlot.getAttributes() & 1) != 0) {
            throw Context.reportRuntimeErrorById("msg.modify.readonly", str);
        }
        boolean z2 = callable instanceof Function;
        if (z) {
            accessorSlot.setter = z2 ? new AccessorSlot.FunctionSetter(callable) : null;
        } else {
            accessorSlot.getter = z2 ? new AccessorSlot.FunctionGetter(callable) : null;
        }
        accessorSlot.value = Undefined.instance;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void setParentScope(Scriptable scriptable) {
        this.parentScopeObject = scriptable;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void setPrototype(Scriptable scriptable) {
        this.prototypeObject = scriptable;
    }

    public int size() {
        return this.slotMap.size();
    }

    public ScriptableObject(Scriptable scriptable, Scriptable scriptable2) {
        this.isExtensible = true;
        this.isSealed = false;
        if (scriptable == null) {
            throw new IllegalArgumentException();
        }
        this.parentScopeObject = scriptable;
        this.prototypeObject = scriptable2;
        this.slotMap = createSlotMap(0);
    }

    public static Object callMethod(Scriptable scriptable, String str, Object[] objArr) {
        return callMethod(null, scriptable, str, objArr);
    }

    public static <T extends Scriptable> void defineClass(Scriptable scriptable, Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        defineClass(scriptable, cls, false, false);
    }

    public static void defineProperty(Scriptable scriptable, String str, Object obj, int i) {
        if (scriptable instanceof ScriptableObject) {
            ((ScriptableObject) scriptable).defineProperty(str, obj, i);
        } else {
            scriptable.put(str, scriptable, obj);
        }
    }

    public static boolean deleteProperty(Scriptable scriptable, String str) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            return true;
        }
        base.delete(str);
        return !base.has(str, scriptable);
    }

    private Slot getAttributeSlot(String str, int i) {
        Slot slotQuery = this.slotMap.query(str, i);
        if (slotQuery != null) {
            return slotQuery;
        }
        if (str == null) {
            str = Integer.toString(i);
        }
        throw Context.reportRuntimeErrorById("msg.prop.not.found", str);
    }

    private static Scriptable getBase(Scriptable scriptable, Symbol symbol) {
        Scriptable prototype = scriptable;
        while (!ensureSymbolScriptable(prototype).has(symbol, scriptable)) {
            prototype = prototype.getPrototype();
            if (prototype == null) {
                return prototype;
            }
        }
        return prototype;
    }

    public static Object getProperty(Scriptable scriptable, Symbol symbol) {
        Object obj;
        Scriptable prototype = scriptable;
        do {
            obj = ensureSymbolScriptable(prototype).get(symbol, scriptable);
            if (obj != Scriptable.NOT_FOUND) {
                break;
            }
            prototype = prototype.getPrototype();
        } while (prototype != null);
        return obj;
    }

    public static <T> T getTypedProperty(Scriptable scriptable, String str, Class<T> cls) {
        Object property = getProperty(scriptable, str);
        if (property == Scriptable.NOT_FOUND) {
            property = null;
        }
        return cls.cast(Context.jsToJava(property, cls));
    }

    public static boolean hasProperty(Scriptable scriptable, Symbol symbol) {
        return getBase(scriptable, symbol) != null;
    }

    public static void putProperty(Scriptable scriptable, Symbol symbol, Object obj) {
        Scriptable base = getBase(scriptable, symbol);
        if (base == null) {
            base = scriptable;
        }
        ensureSymbolScriptable(base).put(symbol, scriptable, obj);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0021 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e A[PHI: r6
  0x009e: PHI (r6v4 java.lang.Object) = (r6v2 java.lang.Object), (r6v3 java.lang.Object) binds: [B:42:0x009c, B:45:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    protected void defineOwnProperty(Context context, Object obj, ScriptableObject scriptableObject, boolean z) {
        Object obj2;
        int i;
        Slot slotQuery;
        boolean z2;
        boolean zIsAccessorDescriptor;
        int attributes;
        int iApplyDescriptorToAttributeBitset;
        Object property;
        AccessorSlot accessorSlot;
        Object property2;
        Object obj3;
        Object property3;
        if (!(obj instanceof Symbol)) {
            ScriptRuntime.StringIdOrIndex stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(obj);
            obj2 = stringIdOrIndex.stringId;
            if (obj2 == null) {
                i = stringIdOrIndex.index;
                obj2 = null;
            }
            slotQuery = this.slotMap.query(obj2, i);
            if (slotQuery == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                checkPropertyChange(obj, slotQuery != null ? slotQuery.getPropertyDescriptor(context, this) : null, scriptableObject);
            }
            zIsAccessorDescriptor = isAccessorDescriptor(scriptableObject);
            if (slotQuery == null) {
                slotQuery = this.slotMap.modify(obj2, i, 0);
                attributes = 7;
            } else {
                attributes = slotQuery.getAttributes();
            }
            iApplyDescriptorToAttributeBitset = applyDescriptorToAttributeBitset(attributes, scriptableObject);
            if (zIsAccessorDescriptor) {
                if (!slotQuery.isValueSlot() && isDataDescriptor(scriptableObject)) {
                    Slot slot = new Slot(slotQuery);
                    this.slotMap.replace(slotQuery, slot);
                    slotQuery = slot;
                }
                property = getProperty(scriptableObject, "value");
                if (property == Scriptable.NOT_FOUND) {
                    slotQuery.value = property;
                } else if (z2) {
                    property = Undefined.instance;
                    slotQuery.value = property;
                }
                slotQuery.setAttributes(iApplyDescriptorToAttributeBitset);
                return;
            }
            if (slotQuery instanceof AccessorSlot) {
                accessorSlot = (AccessorSlot) slotQuery;
            } else {
                AccessorSlot accessorSlot2 = new AccessorSlot(slotQuery);
                this.slotMap.replace(slotQuery, accessorSlot2);
                accessorSlot = accessorSlot2;
            }
            property2 = getProperty(scriptableObject, "get");
            obj3 = Scriptable.NOT_FOUND;
            if (property2 != obj3) {
                accessorSlot.getter = new AccessorSlot.FunctionGetter(property2);
            }
            property3 = getProperty(scriptableObject, "set");
            if (property3 != obj3) {
                accessorSlot.setter = new AccessorSlot.FunctionSetter(property3);
            }
            accessorSlot.value = Undefined.instance;
            accessorSlot.setAttributes(iApplyDescriptorToAttributeBitset);
        }
        obj2 = obj;
        i = 0;
        slotQuery = this.slotMap.query(obj2, i);
        if (slotQuery == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            checkPropertyChange(obj, slotQuery != null ? slotQuery.getPropertyDescriptor(context, this) : null, scriptableObject);
        }
        zIsAccessorDescriptor = isAccessorDescriptor(scriptableObject);
        if (slotQuery == null) {
            slotQuery = this.slotMap.modify(obj2, i, 0);
            attributes = 7;
        } else {
            attributes = slotQuery.getAttributes();
        }
        iApplyDescriptorToAttributeBitset = applyDescriptorToAttributeBitset(attributes, scriptableObject);
        if (zIsAccessorDescriptor) {
            if (!slotQuery.isValueSlot()) {
                Slot slot2 = new Slot(slotQuery);
                this.slotMap.replace(slotQuery, slot2);
                slotQuery = slot2;
            }
            property = getProperty(scriptableObject, "value");
            if (property == Scriptable.NOT_FOUND) {
                slotQuery.value = property;
            } else if (z2) {
                property = Undefined.instance;
                slotQuery.value = property;
            }
            slotQuery.setAttributes(iApplyDescriptorToAttributeBitset);
            return;
        }
        if (slotQuery instanceof AccessorSlot) {
            accessorSlot = (AccessorSlot) slotQuery;
        } else {
            AccessorSlot accessorSlot3 = new AccessorSlot(slotQuery);
            this.slotMap.replace(slotQuery, accessorSlot3);
            accessorSlot = accessorSlot3;
        }
        property2 = getProperty(scriptableObject, "get");
        obj3 = Scriptable.NOT_FOUND;
        if (property2 != obj3) {
            accessorSlot.getter = new AccessorSlot.FunctionGetter(property2);
        }
        property3 = getProperty(scriptableObject, "set");
        if (property3 != obj3) {
            accessorSlot.setter = new AccessorSlot.FunctionSetter(property3);
        }
        accessorSlot.value = Undefined.instance;
        accessorSlot.setAttributes(iApplyDescriptorToAttributeBitset);
    }

    public void delete(Symbol symbol) {
        checkNotSealed(symbol, 0);
        this.slotMap.remove(symbol, 0);
    }

    public Object get(Symbol symbol, Scriptable scriptable) {
        Slot slotQuery = this.slotMap.query(symbol, 0);
        return slotQuery == null ? Scriptable.NOT_FOUND : slotQuery.getValue(scriptable);
    }

    @Deprecated
    public final int getAttributes(int i, Scriptable scriptable) {
        return getAttributes(i);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object getDefaultValue(Class<?> cls) {
        return getDefaultValue(this, cls);
    }

    @Deprecated
    public Object getGetterOrSetter(String str, int i, boolean z) {
        return getGetterOrSetter(str, i, this, z);
    }

    Object[] getIds(boolean z, boolean z2) {
        Object[] objArr;
        ExternalArrayData externalArrayData = this.externalData;
        int arrayLength = externalArrayData == null ? 0 : externalArrayData.getArrayLength();
        if (arrayLength == 0) {
            objArr = ScriptRuntime.emptyArgs;
        } else {
            objArr = new Object[arrayLength];
            for (int i = 0; i < arrayLength; i++) {
                objArr[i] = Integer.valueOf(i);
            }
        }
        if (this.slotMap.isEmpty()) {
            return objArr;
        }
        long lock = this.slotMap.readLock();
        try {
            int i2 = arrayLength;
            for (Slot slot : this.slotMap) {
                if (z || (slot.getAttributes() & 2) == 0) {
                    if (z2 || !(slot.name instanceof Symbol)) {
                        if (i2 == arrayLength) {
                            Object[] objArr2 = new Object[this.slotMap.dirtySize() + arrayLength];
                            if (objArr != null) {
                                System.arraycopy(objArr, 0, objArr2, 0, arrayLength);
                            }
                            objArr = objArr2;
                        }
                        int i3 = i2 + 1;
                        Object objValueOf = slot.name;
                        if (objValueOf == null) {
                            objValueOf = Integer.valueOf(slot.indexOrHash);
                        }
                        objArr[i2] = objValueOf;
                        i2 = i3;
                    }
                }
            }
            this.slotMap.unlockRead(lock);
            if (i2 != objArr.length + arrayLength) {
                Object[] objArr3 = new Object[i2];
                System.arraycopy(objArr, 0, objArr3, 0, i2);
                objArr = objArr3;
            }
            Context currentContext = Context.getCurrentContext();
            if (currentContext != null && currentContext.hasFeature(16)) {
                Arrays.sort(objArr, KEY_COMPARATOR);
            }
            return objArr;
        } catch (Throwable th) {
            this.slotMap.unlockRead(lock);
            throw th;
        }
    }

    public boolean has(Symbol symbol, Scriptable scriptable) {
        return this.slotMap.query(symbol, 0) != null;
    }

    public void put(Symbol symbol, Scriptable scriptable, Object obj) {
        if (putImpl(symbol, 0, scriptable, obj)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        ensureSymbolScriptable(scriptable).put(symbol, scriptable, obj);
    }

    boolean putImpl(Object obj, int i, Scriptable scriptable, Object obj2, boolean z) {
        Slot slotModify;
        if (this != scriptable) {
            slotModify = this.slotMap.query(obj, i);
            if (!this.isExtensible && ((slotModify == null || (!(slotModify instanceof AccessorSlot) && (slotModify.getAttributes() & 1) != 0)) && z)) {
                throw ScriptRuntime.typeErrorById("msg.not.extensible", new Object[0]);
            }
            if (slotModify == null) {
                return false;
            }
        } else if (this.isExtensible) {
            if (this.isSealed) {
                checkNotSealed(obj, i);
            }
            slotModify = this.slotMap.modify(obj, i, 0);
        } else {
            slotModify = this.slotMap.query(obj, i);
            if ((slotModify == null || !((slotModify instanceof AccessorSlot) || (slotModify.getAttributes() & 1) == 0)) && z) {
                throw ScriptRuntime.typeErrorById("msg.not.extensible", new Object[0]);
            }
            if (slotModify == null) {
                return true;
            }
        }
        return slotModify.setValue(obj2, this, scriptable, z);
    }

    @Deprecated
    public void setAttributes(int i, Scriptable scriptable, int i2) {
        setAttributes(i, i2);
    }

    public static <T extends Scriptable> void defineClass(Scriptable scriptable, Class<T> cls, boolean z) throws IllegalAccessException, InvocationTargetException {
        defineClass(scriptable, cls, z, false);
    }

    static Scriptable getBase(Scriptable scriptable, String str) {
        Scriptable prototype = scriptable;
        while (!prototype.has(str, scriptable)) {
            prototype = prototype.getPrototype();
            if (prototype == null) {
                return prototype;
            }
        }
        return prototype;
    }

    public static Object getProperty(Scriptable scriptable, String str) {
        Object obj;
        Scriptable prototype = scriptable;
        do {
            obj = prototype.get(str, scriptable);
            if (obj != Scriptable.NOT_FOUND) {
                break;
            }
            prototype = prototype.getPrototype();
        } while (prototype != null);
        return obj;
    }

    public static boolean hasProperty(Scriptable scriptable, String str) {
        return getBase(scriptable, str) != null;
    }

    public static void putProperty(Scriptable scriptable, String str, Object obj) {
        Scriptable base = getBase(scriptable, str);
        if (base == null) {
            base = scriptable;
        }
        base.put(str, scriptable, obj);
    }

    public void defineProperty(Symbol symbol, Object obj, int i) {
        checkNotSealed(symbol, 0);
        put(symbol, this, obj);
        setAttributes(symbol, i);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void delete(String str) {
        checkNotSealed(str, 0);
        this.slotMap.remove(str, 0);
    }

    public Object get(Object obj) {
        Object obj2;
        if (obj instanceof String) {
            obj2 = get((String) obj, this);
        } else if (obj instanceof Symbol) {
            obj2 = get((Symbol) obj, this);
        } else {
            obj2 = obj instanceof Number ? get(((Number) obj).intValue(), this) : null;
        }
        if (obj2 == Scriptable.NOT_FOUND || obj2 == Undefined.instance) {
            return null;
        }
        return obj2 instanceof Wrapper ? ((Wrapper) obj2).unwrap() : obj2;
    }

    public int getAttributes(Symbol symbol) {
        return getAttributeSlot(symbol).getAttributes();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public boolean has(String str, Scriptable scriptable) {
        return this.slotMap.query(str, 0) != null;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void put(String str, Scriptable scriptable, Object obj) {
        if (putImpl(str, 0, scriptable, obj)) {
            return;
        }
        if (scriptable == this) {
            throw Kit.codeBug();
        }
        scriptable.put(str, scriptable, obj);
    }

    public void setAttributes(Symbol symbol, int i) {
        checkNotSealed(symbol, 0);
        this.slotMap.modify(symbol, 0, 0).setAttributes(i);
    }

    public void defineProperty(String str, Class<?> cls, int i) {
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        char[] cArr = new char[length + 3];
        str.getChars(0, length, cArr, 3);
        cArr[3] = Character.toUpperCase(cArr[3]);
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        String str2 = new String(cArr);
        cArr[0] = GMTDateParser.SECONDS;
        String str3 = new String(cArr);
        Method[] methodList = FunctionObject.getMethodList(cls);
        Method methodFindSingleMethod = FunctionObject.findSingleMethod(methodList, str2);
        Method methodFindSingleMethod2 = FunctionObject.findSingleMethod(methodList, str3);
        if (methodFindSingleMethod2 == null) {
            i |= 1;
        }
        int i2 = i;
        if (methodFindSingleMethod2 == null) {
            methodFindSingleMethod2 = null;
        }
        defineProperty(str, null, methodFindSingleMethod, methodFindSingleMethod2, i2);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object get(String str, Scriptable scriptable) {
        Slot slotQuery = this.slotMap.query(str, 0);
        return slotQuery == null ? Scriptable.NOT_FOUND : slotQuery.getValue(scriptable);
    }

    public int getAttributes(String str) {
        return getAttributeSlot(str, 0).getAttributes();
    }

    public void setAttributes(String str, int i) {
        checkNotSealed(str, 0);
        this.slotMap.modify(str, 0, 0).setAttributes(i);
    }

    public void defineProperty(String str, Object obj, int i) {
        checkNotSealed(str, 0);
        put(str, this, obj);
        setAttributes(str, i);
    }

    @Deprecated
    public final int getAttributes(String str, Scriptable scriptable) {
        return getAttributes(str);
    }

    @Deprecated
    public final void setAttributes(String str, Scriptable scriptable, int i) {
        setAttributes(str, i);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    public void defineProperty(String str, Object obj, Method method, Method method2, int i) {
        MemberBox memberBox;
        AccessorSlot accessorSlot;
        boolean z;
        boolean z2;
        String str2;
        Class<?> cls;
        MemberBox memberBox2 = null;
        str = null;
        String str3 = null;
        if (method != null) {
            memberBox = new MemberBox(method);
            if (Modifier.isStatic(method.getModifiers())) {
                memberBox.delegateTo = Void.TYPE;
                z2 = true;
            } else {
                boolean z3 = obj != null;
                memberBox.delegateTo = obj;
                z2 = z3;
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 0) {
                if (z2) {
                    str2 = "msg.obj.getter.parms";
                } else {
                    str2 = null;
                }
            } else if (parameterTypes.length == 1 && (((cls = parameterTypes[0]) == ScriptRuntime.ScriptableClass || cls == ScriptRuntime.ScriptableObjectClass) && z2)) {
                str2 = null;
            } else {
                str2 = "msg.bad.getter.parms";
            }
            if (str2 != null) {
                throw Context.reportRuntimeErrorById(str2, method.toString());
            }
        } else {
            memberBox = null;
        }
        if (method2 != null) {
            if (method2.getReturnType() != Void.TYPE) {
                throw Context.reportRuntimeErrorById("msg.setter.return", method2.toString());
            }
            MemberBox memberBox3 = new MemberBox(method2);
            if (Modifier.isStatic(method2.getModifiers())) {
                memberBox3.delegateTo = Void.TYPE;
                z = true;
            } else {
                boolean z4 = obj != null;
                memberBox3.delegateTo = obj;
                z = z4;
            }
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            if (parameterTypes2.length == 1) {
                if (z) {
                    str3 = "msg.setter2.expected";
                }
            } else if (parameterTypes2.length == 2) {
                Class<?> cls2 = parameterTypes2[0];
                if (cls2 != ScriptRuntime.ScriptableClass && cls2 != ScriptRuntime.ScriptableObjectClass) {
                    str3 = "msg.setter2.parms";
                } else if (!z) {
                    str3 = "msg.setter1.parms";
                }
            } else {
                str3 = "msg.setter.parms";
            }
            if (str3 != null) {
                throw Context.reportRuntimeErrorById(str3, method2.toString());
            }
            memberBox2 = memberBox3;
        }
        Slot slotModify = this.slotMap.modify(str, 0, 0);
        if (slotModify instanceof AccessorSlot) {
            accessorSlot = (AccessorSlot) slotModify;
        } else {
            AccessorSlot accessorSlot2 = new AccessorSlot(slotModify);
            this.slotMap.replace(slotModify, accessorSlot2);
            accessorSlot = accessorSlot2;
        }
        accessorSlot.setAttributes(i);
        if (memberBox != null) {
            accessorSlot.getter = new AccessorSlot.MemberBoxGetter(memberBox);
        }
        if (memberBox2 != null) {
            accessorSlot.setter = new AccessorSlot.MemberBoxSetter(memberBox2);
        }
    }

    public void defineProperty(String str, Supplier<Object> supplier, Consumer<Object> consumer, int i) {
        LambdaSlot lambdaSlot;
        Slot slotModify = this.slotMap.modify(str, 0, i);
        if (slotModify instanceof LambdaSlot) {
            lambdaSlot = (LambdaSlot) slotModify;
        } else {
            LambdaSlot lambdaSlot2 = new LambdaSlot(slotModify);
            this.slotMap.replace(slotModify, lambdaSlot2);
            lambdaSlot = lambdaSlot2;
        }
        lambdaSlot.getter = supplier;
        lambdaSlot.setter = consumer;
        setAttributes(str, i);
    }
}
