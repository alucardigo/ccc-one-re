package external.sdk.pendo.io.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class NativeJavaObject implements Scriptable, SymbolScriptable, Wrapper, Serializable {
    static final byte CONVERSION_NONE = 99;
    static final byte CONVERSION_NONTRIVIAL = 0;
    static final byte CONVERSION_TRIVIAL = 1;
    private static final int JSTYPE_BIGINT = 9;
    private static final int JSTYPE_BOOLEAN = 2;
    private static final int JSTYPE_JAVA_ARRAY = 7;
    private static final int JSTYPE_JAVA_CLASS = 5;
    private static final int JSTYPE_JAVA_OBJECT = 6;
    private static final int JSTYPE_NULL = 1;
    private static final int JSTYPE_NUMBER = 3;
    private static final int JSTYPE_OBJECT = 8;
    private static final int JSTYPE_STRING = 4;
    private static final int JSTYPE_UNDEFINED = 0;
    private static Method adapter_readAdapterObject = null;
    private static Method adapter_writeAdapterObject = null;
    private static final long serialVersionUID = -6948590651130498591L;
    private transient Map<String, FieldAndMethods> fieldAndMethods;
    protected transient boolean isAdapter;
    protected transient Object javaObject;
    protected transient JavaMembers members;
    protected Scriptable parent;
    protected Scriptable prototype;
    protected transient Class<?> staticType;
    private static Callable symbol_iterator = new Callable() { // from class: external.sdk.pendo.io.mozilla.javascript.NativeJavaObject$$ExternalSyntheticLambda0
        @Override // external.sdk.pendo.io.mozilla.javascript.Callable
        public final Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
            return NativeJavaObject.lambda$static$0(context, scriptable, scriptable2, objArr);
        }
    };
    private static final Object COERCED_INTERFACE_KEY = "Coerced Interface";

    /* JADX INFO: Access modifiers changed from: private */
    static final class JavaIterableIterator extends ES6Iterator {
        private static final String ITERATOR_TAG = "JavaIterableIterator";
        private static final long serialVersionUID = 1;
        private Iterator iterator;

        private JavaIterableIterator() {
        }

        JavaIterableIterator(Scriptable scriptable, Iterable iterable) {
            super(scriptable, ITERATOR_TAG);
            this.iterator = iterable.iterator();
        }

        static void init(ScriptableObject scriptableObject, boolean z) {
            ES6Iterator.init(scriptableObject, z, new JavaIterableIterator(), ITERATOR_TAG);
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.ScriptableObject, external.sdk.pendo.io.mozilla.javascript.Scriptable
        public String getClassName() {
            return "Java Iterable Iterator";
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.ES6Iterator
        protected String getTag() {
            return ITERATOR_TAG;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.ES6Iterator
        protected boolean isDone(Context context, Scriptable scriptable) {
            return !this.iterator.hasNext();
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.ES6Iterator
        protected Object nextValue(Context context, Scriptable scriptable) {
            if (!this.iterator.hasNext()) {
                return Undefined.instance;
            }
            Object next = this.iterator.next();
            return context.getWrapFactory().wrap(context, this, next, next == null ? null : next.getClass());
        }
    }

    static {
        Class<?>[] clsArr = new Class[2];
        Class<?> clsClassOrNull = Kit.classOrNull("external.sdk.pendo.io.mozilla.javascript.JavaAdapter");
        if (clsClassOrNull != null) {
            try {
                clsArr[0] = ScriptRuntime.ObjectClass;
                clsArr[1] = Kit.classOrNull("java.io.ObjectOutputStream");
                adapter_writeAdapterObject = clsClassOrNull.getMethod("writeAdapterObject", clsArr);
                clsArr[0] = ScriptRuntime.ScriptableClass;
                clsArr[1] = Kit.classOrNull("java.io.ObjectInputStream");
                adapter_readAdapterObject = clsClassOrNull.getMethod("readAdapterObject", clsArr);
            } catch (NoSuchMethodException unused) {
                adapter_writeAdapterObject = null;
                adapter_readAdapterObject = null;
            }
        }
    }

    public NativeJavaObject() {
    }

    public NativeJavaObject(Scriptable scriptable, Object obj, Class<?> cls) {
        this(scriptable, obj, cls, false);
    }

    public static boolean canConvert(Object obj, Class<?> cls) {
        return getConversionWeight(obj, cls) < 99;
    }

    private static Object coerceToNumber(Class<?> cls, Object obj) {
        Class<?> cls2 = obj.getClass();
        if (cls == Character.TYPE || cls == ScriptRuntime.CharacterClass) {
            Class<?> cls3 = ScriptRuntime.CharacterClass;
            return cls2 == cls3 ? obj : Character.valueOf((char) toInteger(obj, cls3, 0.0d, 65535.0d));
        }
        if (cls == ScriptRuntime.ObjectClass || cls == ScriptRuntime.DoubleClass || cls == Double.TYPE) {
            return cls2 == ScriptRuntime.DoubleClass ? obj : Double.valueOf(toDouble(obj));
        }
        Class<?> cls4 = ScriptRuntime.BigIntegerClass;
        if (cls != cls4) {
            Class<?> cls5 = ScriptRuntime.FloatClass;
            if (cls == cls5 || cls == Float.TYPE) {
                if (cls2 == cls5) {
                    return obj;
                }
                double d = toDouble(obj);
                if (Double.isInfinite(d) || Double.isNaN(d) || d == 0.0d) {
                    return Float.valueOf((float) d);
                }
                double dAbs = Math.abs(d);
                if (dAbs < 1.401298464324817E-45d) {
                    return Float.valueOf(d > 0.0d ? 0.0f : -0.0f);
                }
                if (dAbs > 3.4028234663852886E38d) {
                    return Float.valueOf(d > 0.0d ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY);
                }
                return Float.valueOf((float) d);
            }
            Class<?> cls6 = ScriptRuntime.IntegerClass;
            if (cls == cls6 || cls == Integer.TYPE) {
                return cls2 == cls6 ? obj : Integer.valueOf((int) toInteger(obj, cls6, -2.147483648E9d, 2.147483647E9d));
            }
            Class<?> cls7 = ScriptRuntime.LongClass;
            if (cls == cls7 || cls == Long.TYPE) {
                if (cls2 == cls7) {
                    return obj;
                }
                return Long.valueOf(toInteger(obj, cls7, Double.longBitsToDouble(-4332462841530417152L), Double.longBitsToDouble(4890909195324358655L)));
            }
            Class<?> cls8 = ScriptRuntime.ShortClass;
            if (cls == cls8 || cls == Short.TYPE) {
                return cls2 == cls8 ? obj : Short.valueOf((short) toInteger(obj, cls8, -32768.0d, 32767.0d));
            }
            Class<?> cls9 = ScriptRuntime.ByteClass;
            if (cls != cls9 && cls != Byte.TYPE) {
                return Double.valueOf(toDouble(obj));
            }
            if (cls2 != cls9) {
                return Byte.valueOf((byte) toInteger(obj, cls9, -128.0d, 127.0d));
            }
        } else if (cls2 != cls4) {
            return ScriptRuntime.toBigInt(obj);
        }
        return obj;
    }

    @Deprecated
    public static Object coerceType(Class<?> cls, Object obj) {
        return coerceTypeImpl(cls, obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static Object coerceTypeImpl(Class<?> cls, Object obj) {
        if (obj == null || obj.getClass() != cls) {
            int jSTypeCode = getJSTypeCode(obj);
            switch (jSTypeCode) {
                case 0:
                    if (cls == ScriptRuntime.StringClass || cls == ScriptRuntime.ObjectClass) {
                        return "undefined";
                    }
                    reportConversionError("undefined", cls);
                    return obj;
                case 1:
                    if (!cls.isPrimitive()) {
                        return null;
                    }
                    reportConversionError(obj, cls);
                    return null;
                case 2:
                    if (cls != Boolean.TYPE && cls != ScriptRuntime.BooleanClass && cls != ScriptRuntime.ObjectClass) {
                        if (cls == ScriptRuntime.StringClass) {
                            return obj.toString();
                        }
                    }
                    break;
                case 3:
                case 9:
                    if (cls == ScriptRuntime.StringClass) {
                        return ScriptRuntime.toString(obj);
                    }
                    if (cls == ScriptRuntime.ObjectClass) {
                        Context currentContext = Context.getCurrentContext();
                        if (currentContext != null && currentContext.hasFeature(18) && Math.round(toDouble(obj)) == toDouble(obj)) {
                            return coerceToNumber(Long.TYPE, obj);
                        }
                        return coerceToNumber(jSTypeCode == 9 ? BigInteger.class : Double.TYPE, obj);
                    }
                    if ((cls.isPrimitive() && cls != Boolean.TYPE) || ScriptRuntime.NumberClass.isAssignableFrom(cls)) {
                        return coerceToNumber(cls, obj);
                    }
                    break;
                case 4:
                    if (cls == ScriptRuntime.StringClass || cls.isInstance(obj)) {
                        return obj.toString();
                    }
                    if (cls == Character.TYPE || cls == ScriptRuntime.CharacterClass) {
                        CharSequence charSequence = (CharSequence) obj;
                        return charSequence.length() == 1 ? Character.valueOf(charSequence.charAt(0)) : coerceToNumber(cls, obj);
                    }
                    if ((cls.isPrimitive() && cls != Boolean.TYPE) || ScriptRuntime.NumberClass.isAssignableFrom(cls)) {
                        return coerceToNumber(cls, obj);
                    }
                    break;
                case 5:
                    if (obj instanceof Wrapper) {
                        obj = ((Wrapper) obj).unwrap();
                    }
                    if (cls == ScriptRuntime.ClassClass || cls == ScriptRuntime.ObjectClass) {
                        return obj;
                    }
                    if (cls == ScriptRuntime.StringClass) {
                        return obj.toString();
                    }
                    break;
                case 6:
                case 7:
                    if (obj instanceof Wrapper) {
                        obj = ((Wrapper) obj).unwrap();
                    }
                    if (cls.isPrimitive()) {
                        if (cls == Boolean.TYPE) {
                            reportConversionError(obj, cls);
                        }
                        return coerceToNumber(cls, obj);
                    }
                    if (cls == ScriptRuntime.StringClass) {
                        return obj.toString();
                    }
                    if (cls.isInstance(obj)) {
                        return obj;
                    }
                    break;
                case 8:
                    if (cls == ScriptRuntime.StringClass) {
                        return ScriptRuntime.toString(obj);
                    }
                    if (cls.isPrimitive()) {
                        if (cls == Boolean.TYPE) {
                            reportConversionError(obj, cls);
                        }
                        return coerceToNumber(cls, obj);
                    }
                    if (!cls.isInstance(obj)) {
                        if (cls == ScriptRuntime.DateClass && (obj instanceof NativeDate)) {
                            return new Date((long) ((NativeDate) obj).getJSTimeValue());
                        }
                        if (cls.isArray() && (obj instanceof NativeArray)) {
                            NativeArray nativeArray = (NativeArray) obj;
                            long length = nativeArray.getLength();
                            Class<?> componentType = cls.getComponentType();
                            Object objNewInstance = Array.newInstance(componentType, (int) length);
                            for (int i = 0; i < length; i++) {
                                try {
                                    Array.set(objNewInstance, i, coerceTypeImpl(componentType, nativeArray.get(i, nativeArray)));
                                } catch (EvaluatorException unused) {
                                    reportConversionError(obj, cls);
                                }
                            }
                            return objNewInstance;
                        }
                        if (obj instanceof Wrapper) {
                            obj = ((Wrapper) obj).unwrap();
                            if (cls.isInstance(obj)) {
                                return obj;
                            }
                        } else if (cls.isInterface() && ((obj instanceof NativeObject) || ((obj instanceof Callable) && (obj instanceof ScriptableObject)))) {
                            return createInterfaceAdapter(cls, (ScriptableObject) obj);
                        }
                    }
                    break;
            }
            reportConversionError(obj, cls);
            return obj;
        }
        return obj;
    }

    protected static Object createInterfaceAdapter(Class<?> cls, ScriptableObject scriptableObject) {
        Object objMakeHashKeyFromPair = Kit.makeHashKeyFromPair(COERCED_INTERFACE_KEY, cls);
        Object associatedValue = scriptableObject.getAssociatedValue(objMakeHashKeyFromPair);
        return associatedValue != null ? associatedValue : scriptableObject.associateValue(objMakeHashKeyFromPair, InterfaceAdapter.create(Context.getContext(), cls, scriptableObject));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:127:0x0106 A[RETURN] */
    static int getConversionWeight(Object obj, Class<?> cls) {
        int jSTypeCode = getJSTypeCode(obj);
        switch (jSTypeCode) {
            case 0:
                if (cls == ScriptRuntime.StringClass || cls == ScriptRuntime.ObjectClass) {
                    return 1;
                }
                return 99;
            case 1:
                if (cls.isPrimitive()) {
                    return 99;
                }
                return 1;
            case 2:
                if (cls == Boolean.TYPE) {
                    return 1;
                }
                if (cls == ScriptRuntime.BooleanClass) {
                    return 2;
                }
                if (cls == ScriptRuntime.ObjectClass) {
                    return 3;
                }
                if (cls == ScriptRuntime.StringClass) {
                    return 4;
                }
                return 99;
            case 3:
            case 9:
                if (cls.isPrimitive()) {
                    if (cls == Double.TYPE) {
                        return 1;
                    }
                    if (cls != Boolean.TYPE) {
                        return getSizeRank(cls) + 1;
                    }
                } else {
                    if (cls == ScriptRuntime.StringClass) {
                        return 9;
                    }
                    if (cls == ScriptRuntime.BigIntegerClass) {
                        return 10;
                    }
                    if (cls == ScriptRuntime.ObjectClass) {
                        return 11;
                    }
                    if (ScriptRuntime.NumberClass.isAssignableFrom(cls)) {
                        return 2;
                    }
                }
                return 99;
            case 4:
                if (cls == ScriptRuntime.StringClass) {
                    return 1;
                }
                if (cls.isInstance(obj)) {
                    return 2;
                }
                if (cls.isPrimitive()) {
                    if (cls == Character.TYPE) {
                        return 3;
                    }
                    if (cls != Boolean.TYPE) {
                        return 4;
                    }
                }
                return 99;
            case 5:
                if (cls == ScriptRuntime.ClassClass) {
                    return 1;
                }
                if (cls == ScriptRuntime.ObjectClass) {
                    return 3;
                }
                if (cls == ScriptRuntime.StringClass) {
                    return 4;
                }
                return 99;
            case 6:
            case 7:
                if (obj instanceof Wrapper) {
                    obj = ((Wrapper) obj).unwrap();
                }
                if (cls.isInstance(obj)) {
                    return 0;
                }
                if (cls == ScriptRuntime.StringClass) {
                    return 2;
                }
                if (!cls.isPrimitive() || cls == Boolean.TYPE || jSTypeCode == 7) {
                    return 99;
                }
                return getSizeRank(cls) + 2;
            case 8:
                Class<?> cls2 = ScriptRuntime.ObjectClass;
                if (cls != cls2 && cls.isInstance(obj)) {
                    return 1;
                }
                if (cls.isArray()) {
                    if (obj instanceof NativeArray) {
                        return 2;
                    }
                } else {
                    if (cls == cls2) {
                        return 3;
                    }
                    if (cls == ScriptRuntime.StringClass) {
                        return 4;
                    }
                    if (cls == ScriptRuntime.DateClass) {
                        if (obj instanceof NativeDate) {
                            return 1;
                        }
                    } else {
                        if (cls.isInterface()) {
                            if (obj instanceof NativeFunction) {
                                return 1;
                            }
                            return obj instanceof NativeObject ? 2 : 12;
                        }
                        if (cls.isPrimitive() && cls != Boolean.TYPE) {
                            return getSizeRank(cls) + 4;
                        }
                    }
                }
                return 99;
            default:
                return 99;
        }
    }

    private static int getJSTypeCode(Object obj) {
        if (obj == null) {
            return 1;
        }
        if (obj == Undefined.instance) {
            return 0;
        }
        if (obj instanceof CharSequence) {
            return 4;
        }
        if (obj instanceof BigInteger) {
            return 9;
        }
        if (obj instanceof Number) {
            return 3;
        }
        if (obj instanceof Boolean) {
            return 2;
        }
        if (!(obj instanceof Scriptable)) {
            if (obj instanceof Class) {
                return 5;
            }
            return obj.getClass().isArray() ? 7 : 6;
        }
        if (obj instanceof NativeJavaClass) {
            return 5;
        }
        if (obj instanceof NativeJavaArray) {
            return 7;
        }
        return obj instanceof Wrapper ? 6 : 8;
    }

    static int getSizeRank(Class<?> cls) {
        if (cls == Double.TYPE) {
            return 1;
        }
        if (cls == Float.TYPE) {
            return 2;
        }
        if (cls == Long.TYPE) {
            return 3;
        }
        if (cls == Integer.TYPE) {
            return 4;
        }
        if (cls == Short.TYPE) {
            return 5;
        }
        if (cls == Character.TYPE) {
            return 6;
        }
        if (cls == Byte.TYPE) {
            return 7;
        }
        return cls == Boolean.TYPE ? 99 : 8;
    }

    static void init(ScriptableObject scriptableObject, boolean z) {
        JavaIterableIterator.init(scriptableObject, z);
    }

    static /* synthetic */ Object lambda$static$0(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (!(scriptable2 instanceof NativeJavaObject)) {
            throw ScriptRuntime.typeErrorById("msg.incompat.call", SymbolKey.ITERATOR);
        }
        Object obj = ((NativeJavaObject) scriptable2).javaObject;
        if (obj instanceof Iterable) {
            return new JavaIterableIterator(scriptable, (Iterable) obj);
        }
        throw ScriptRuntime.typeErrorById("msg.incompat.call", SymbolKey.ITERATOR);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        boolean z = objectInputStream.readBoolean();
        this.isAdapter = z;
        if (z) {
            Method method = adapter_readAdapterObject;
            if (method == null) {
                throw new ClassNotFoundException();
            }
            try {
                this.javaObject = method.invoke(null, this, objectInputStream);
            } catch (Exception unused) {
                throw new IOException();
            }
        } else {
            this.javaObject = objectInputStream.readObject();
        }
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.staticType = Class.forName(str);
        } else {
            this.staticType = null;
        }
        initMembers();
    }

    static void reportConversionError(Object obj, Class<?> cls) {
        throw Context.reportRuntimeErrorById("msg.conversion.not.allowed", String.valueOf(obj), JavaMembers.javaSignature(cls));
    }

    private static double toDouble(Object obj) {
        Method method;
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            return ScriptRuntime.toNumber((String) obj);
        }
        if (obj instanceof Scriptable) {
            return obj instanceof Wrapper ? toDouble(((Wrapper) obj).unwrap()) : ScriptRuntime.toNumber(obj);
        }
        try {
            method = obj.getClass().getMethod("doubleValue", null);
        } catch (NoSuchMethodException | SecurityException unused) {
            method = null;
        }
        if (method != null) {
            try {
                return ((Number) method.invoke(obj, null)).doubleValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                reportConversionError(obj, Double.TYPE);
            }
        }
        return ScriptRuntime.toNumber(obj.toString());
    }

    private static long toInteger(Object obj, Class<?> cls, double d, double d2) {
        double d3 = toDouble(obj);
        if (Double.isInfinite(d3) || Double.isNaN(d3)) {
            reportConversionError(ScriptRuntime.toString(obj), cls);
        }
        double dFloor = d3 > 0.0d ? Math.floor(d3) : Math.ceil(d3);
        if (dFloor < d || dFloor > d2) {
            reportConversionError(ScriptRuntime.toString(obj), cls);
        }
        return (long) dFloor;
    }

    @Deprecated
    public static Object wrap(Scriptable scriptable, Object obj, Class<?> cls) {
        Context context = Context.getContext();
        return context.getWrapFactory().wrap(context, scriptable, obj, cls);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeBoolean(this.isAdapter);
        if (this.isAdapter) {
            Method method = adapter_writeAdapterObject;
            if (method == null) {
                throw new IOException();
            }
            try {
                method.invoke(null, this.javaObject, objectOutputStream);
            } catch (Exception unused) {
                throw new IOException();
            }
        } else {
            objectOutputStream.writeObject(this.javaObject);
        }
        Class<?> cls = this.staticType;
        if (cls != null) {
            objectOutputStream.writeObject(cls.getName());
        } else {
            objectOutputStream.writeObject(null);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void delete(int i) {
    }

    public void delete(Symbol symbol) {
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void delete(String str) {
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass().equals(getClass()) && Objects.equals(((NativeJavaObject) obj).javaObject, this.javaObject);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object get(int i, Scriptable scriptable) {
        throw this.members.reportMemberNotFound(Integer.toString(i));
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public String getClassName() {
        return "JavaObject";
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object getDefaultValue(Class<?> cls) {
        String str;
        if (cls == null) {
            Object obj = this.javaObject;
            if (obj instanceof Boolean) {
                cls = ScriptRuntime.BooleanClass;
            }
            if (obj instanceof Number) {
                cls = ScriptRuntime.NumberClass;
            }
        }
        if (cls != null && cls != ScriptRuntime.StringClass) {
            if (cls == ScriptRuntime.BooleanClass) {
                str = "booleanValue";
            } else {
                if (cls != ScriptRuntime.NumberClass) {
                    throw Context.reportRuntimeErrorById("msg.default.value", new Object[0]);
                }
                str = "doubleValue";
            }
            Object obj2 = get(str, this);
            if (obj2 instanceof Function) {
                Function function = (Function) obj2;
                return function.call(Context.getContext(), function.getParentScope(), this, ScriptRuntime.emptyArgs);
            }
            if (cls == ScriptRuntime.NumberClass) {
                Object obj3 = this.javaObject;
                if (obj3 instanceof Boolean) {
                    return ((Boolean) obj3).booleanValue() ? ScriptRuntime.wrapNumber(1.0d) : ScriptRuntime.zeroObj;
                }
            }
        }
        return this.javaObject.toString();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object[] getIds() {
        return this.members.getIds(false);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Scriptable getParentScope() {
        return this.parent;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Scriptable getPrototype() {
        Scriptable scriptable = this.prototype;
        return (scriptable == null && (this.javaObject instanceof String)) ? TopLevel.getBuiltinPrototype(ScriptableObject.getTopLevelScope(this.parent), TopLevel.Builtins.String) : scriptable;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public boolean has(int i, Scriptable scriptable) {
        return false;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public boolean hasInstance(Scriptable scriptable) {
        return false;
    }

    public int hashCode() {
        Object obj = this.javaObject;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    protected void initMembers() {
        Object obj = this.javaObject;
        JavaMembers javaMembersLookupClass = JavaMembers.lookupClass(this.parent, obj != null ? obj.getClass() : this.staticType, this.staticType, this.isAdapter);
        this.members = javaMembersLookupClass;
        this.fieldAndMethods = javaMembersLookupClass.getFieldAndMethodsObjects(this, this.javaObject, false);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void put(int i, Scriptable scriptable, Object obj) {
        throw this.members.reportMemberNotFound(Integer.toString(i));
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void setParentScope(Scriptable scriptable) {
        this.parent = scriptable;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void setPrototype(Scriptable scriptable) {
        this.prototype = scriptable;
    }

    public Object unwrap() {
        return this.javaObject;
    }

    public NativeJavaObject(Scriptable scriptable, Object obj, Class<?> cls, boolean z) {
        this.parent = scriptable;
        this.javaObject = obj;
        this.staticType = cls;
        this.isAdapter = z;
        initMembers();
    }

    public Object get(Symbol symbol, Scriptable scriptable) {
        return (SymbolKey.ITERATOR.equals(symbol) && (this.javaObject instanceof Iterable)) ? symbol_iterator : Scriptable.NOT_FOUND;
    }

    public boolean has(Symbol symbol, Scriptable scriptable) {
        return SymbolKey.ITERATOR.equals(symbol) && (this.javaObject instanceof Iterable);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SymbolScriptable
    public void put(Symbol symbol, Scriptable scriptable, Object obj) {
        String string = symbol.toString();
        if (this.prototype == null || this.members.has(string, false)) {
            this.members.put(this, string, this.javaObject, obj, false);
            return;
        }
        Scriptable scriptable2 = this.prototype;
        if (scriptable2 instanceof SymbolScriptable) {
            ((SymbolScriptable) scriptable2).put(symbol, scriptable2, obj);
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public Object get(String str, Scriptable scriptable) {
        FieldAndMethods fieldAndMethods;
        Map<String, FieldAndMethods> map = this.fieldAndMethods;
        return (map == null || (fieldAndMethods = map.get(str)) == null) ? this.members.get(this, str, this.javaObject, false) : fieldAndMethods;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public boolean has(String str, Scriptable scriptable) {
        return this.members.has(str, false);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
    public void put(String str, Scriptable scriptable, Object obj) {
        if (this.prototype == null || this.members.has(str, false)) {
            this.members.put(this, str, this.javaObject, obj, false);
        } else {
            Scriptable scriptable2 = this.prototype;
            scriptable2.put(str, scriptable2, obj);
        }
    }
}
