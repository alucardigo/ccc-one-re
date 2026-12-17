package external.sdk.pendo.io.mozilla.javascript;

import androidx.collection.SieveCacheKt;
import external.sdk.pendo.io.mozilla.javascript.json.JsonParser;
import external.sdk.pendo.io.mozilla.javascript.xml.XMLObject;
import io.ktor.sse.ServerSentEventKt;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: loaded from: classes9.dex */
public final class NativeJSON extends ScriptableObject {
    private static final String JSON_TAG = "JSON";
    private static final int MAX_STRINGIFY_GAP_LENGTH = 10;
    private static final long serialVersionUID = -4567599697595654984L;

    private static class StringifyState {
        Context cx;
        String gap;
        String indent;
        Object[] propertyList;
        Callable replacer;
        Scriptable scope;
        Stack<Object> stack = new Stack<>();

        StringifyState(Context context, Scriptable scriptable, String str, String str2, Callable callable, Object[] objArr) {
            this.cx = context;
            this.scope = scriptable;
            this.indent = str;
            this.gap = str2;
            this.replacer = callable;
            this.propertyList = objArr;
        }
    }

    private NativeJSON() {
    }

    static void init(Scriptable scriptable, boolean z) {
        NativeJSON nativeJSON = new NativeJSON();
        nativeJSON.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeJSON.setParentScope(scriptable);
        nativeJSON.defineProperty(scriptable, "parse", 2, new Callable() { // from class: external.sdk.pendo.io.mozilla.javascript.NativeJSON$$ExternalSyntheticLambda0
            @Override // external.sdk.pendo.io.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                return NativeJSON.parse(context, scriptable2, scriptable3, objArr);
            }
        }, 2, 3);
        nativeJSON.defineProperty(scriptable, "stringify", 3, new Callable() { // from class: external.sdk.pendo.io.mozilla.javascript.NativeJSON$$ExternalSyntheticLambda1
            @Override // external.sdk.pendo.io.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                return NativeJSON.stringify(context, scriptable2, scriptable3, objArr);
            }
        }, 2, 3);
        nativeJSON.defineProperty("toSource", JSON_TAG, 7);
        nativeJSON.defineProperty(SymbolKey.TO_STRING_TAG, JSON_TAG, 3);
        ScriptableObject.defineProperty(scriptable, JSON_TAG, nativeJSON, 2);
        if (z) {
            nativeJSON.sealObject();
        }
    }

    private static boolean isObjectArrayLike(Object obj) {
        if (obj instanceof NativeArray) {
            return true;
        }
        if (!(obj instanceof NativeJavaObject)) {
            return false;
        }
        Object objUnwrap = ((NativeJavaObject) obj).unwrap();
        return (objUnwrap instanceof Collection) || objUnwrap.getClass().isArray();
    }

    private static String ja(Scriptable scriptable, StringifyState stringifyState) {
        Object objUnwrap;
        Object obj;
        String str;
        Object[] objArr = null;
        if (scriptable instanceof Wrapper) {
            objUnwrap = ((Wrapper) scriptable).unwrap();
            obj = objUnwrap;
        } else {
            objUnwrap = scriptable;
            obj = null;
        }
        if (stringifyState.stack.search(objUnwrap) != -1) {
            throw ScriptRuntime.typeErrorById("msg.cyclic.value", objUnwrap.getClass().getName());
        }
        stringifyState.stack.push(objUnwrap);
        String str2 = stringifyState.indent;
        stringifyState.indent += stringifyState.gap;
        LinkedList linkedList = new LinkedList();
        if (obj != null) {
            int i = 0;
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                Object[] objArr2 = new Object[length];
                while (i < length) {
                    objArr2[i] = Context.javaToJS(Array.get(obj, i), stringifyState.scope, stringifyState.cx);
                    i++;
                }
                objArr = objArr2;
            } else if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                objArr = new Object[collection.size()];
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    objArr[i] = Context.javaToJS(it.next(), stringifyState.scope, stringifyState.cx);
                    i++;
                }
            }
            if (objArr != null) {
                scriptable = stringifyState.cx.newArray(stringifyState.scope, objArr);
            }
        }
        long length2 = ((NativeArray) scriptable).getLength();
        long j = 0;
        while (j < length2) {
            Object objStr = str(j > SieveCacheKt.NodeLinkMask ? Long.toString(j) : Integer.valueOf((int) j), scriptable, stringifyState);
            if (objStr == Undefined.instance) {
                objStr = AbstractJsonLexerKt.NULL;
            }
            linkedList.add(objStr);
            j++;
        }
        if (linkedList.isEmpty()) {
            str = _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
        } else if (stringifyState.gap.length() == 0) {
            str = "[" + join(linkedList, ",") + AbstractJsonLexerKt.END_LIST;
        } else {
            str = "[\n" + stringifyState.indent + join(linkedList, ",\n" + stringifyState.indent) + '\n' + str2 + AbstractJsonLexerKt.END_LIST;
        }
        stringifyState.stack.pop();
        stringifyState.indent = str2;
        return str;
    }

    private static Object javaToJSON(Object obj, StringifyState stringifyState) {
        Object objJavaToJS = Context.javaToJS(stringifyState.cx.getJavaToJSONConverter().apply(obj), stringifyState.scope, stringifyState.cx);
        NativeObject nativeObject = new NativeObject();
        nativeObject.setParentScope(stringifyState.scope);
        nativeObject.setPrototype(ScriptableObject.getObjectPrototype(stringifyState.scope));
        nativeObject.defineProperty("", objJavaToJS, 0);
        return str("", nativeObject, stringifyState);
    }

    private static String jo(Scriptable scriptable, StringifyState stringifyState) {
        Object obj;
        Object objUnwrap;
        String str;
        String string;
        int i;
        if (scriptable instanceof Wrapper) {
            objUnwrap = ((Wrapper) scriptable).unwrap();
            obj = objUnwrap;
        } else {
            obj = null;
            objUnwrap = scriptable;
        }
        if (stringifyState.stack.search(objUnwrap) != -1) {
            throw ScriptRuntime.typeErrorById("msg.cyclic.value", objUnwrap.getClass().getName());
        }
        stringifyState.stack.push(objUnwrap);
        if (obj instanceof Map) {
            scriptable = stringifyState.cx.newObject(stringifyState.scope);
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (!(entry.getKey() instanceof Symbol)) {
                    Object objJavaToJS = Context.javaToJS(entry.getValue(), stringifyState.scope, stringifyState.cx);
                    boolean z = entry.getKey() instanceof String;
                    Object key = entry.getKey();
                    if (z) {
                        string = (String) key;
                        i = 5;
                    } else {
                        string = key.toString();
                        i = 0;
                    }
                    try {
                        ScriptableObject.defineProperty(scriptable, string, objJavaToJS, i);
                    } catch (EcmaError unused) {
                    }
                }
            }
        }
        String str2 = stringifyState.indent;
        stringifyState.indent += stringifyState.gap;
        Object[] ids = stringifyState.propertyList;
        if (ids == null) {
            ids = scriptable.getIds();
        }
        LinkedList linkedList = new LinkedList();
        for (Object obj2 : ids) {
            Object objStr = str(obj2, scriptable, stringifyState);
            if (objStr != Undefined.instance) {
                String str3 = quote(obj2.toString()) + ServerSentEventKt.COLON;
                if (stringifyState.gap.length() > 0) {
                    str3 = str3 + ServerSentEventKt.SPACE;
                }
                linkedList.add(str3 + objStr);
            }
        }
        if (linkedList.isEmpty()) {
            str = "{}";
        } else if (stringifyState.gap.length() == 0) {
            str = "{" + join(linkedList, ",") + AbstractJsonLexerKt.END_OBJ;
        } else {
            str = "{\n" + stringifyState.indent + join(linkedList, ",\n" + stringifyState.indent) + '\n' + str2 + AbstractJsonLexerKt.END_OBJ;
        }
        stringifyState.stack.pop();
        stringifyState.indent = str2;
        return str;
    }

    private static String join(Collection<Object> collection, String str) {
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        Iterator<Object> it = collection.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(it.next().toString());
        while (it.hasNext()) {
            sb.append(str);
            sb.append(it.next());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object parse(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        String string = ScriptRuntime.toString(objArr, 0);
        Object obj = objArr.length > 1 ? objArr[1] : null;
        return obj instanceof Callable ? parse(context, scriptable, string, (Callable) obj) : parse(context, scriptable, string);
    }

    private static String quote(String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                str2 = "\\f";
            } else if (cCharAt == '\r') {
                str2 = "\\r";
            } else if (cCharAt == '\"') {
                str2 = "\\\"";
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        str2 = "\\b";
                        break;
                    case '\t':
                        str2 = "\\t";
                        break;
                    case '\n':
                        str2 = "\\n";
                        break;
                    default:
                        if (cCharAt < ' ') {
                            sb.append("\\u");
                            str2 = String.format("%04x", Integer.valueOf(cCharAt));
                        } else {
                            sb.append(cCharAt);
                        }
                        break;
                }
            } else {
                str2 = "\\\\";
            }
            sb.append(str2);
        }
        sb.append('\"');
        return sb.toString();
    }

    private static String repeat(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    private static Object str(Object obj, Scriptable scriptable, StringifyState stringifyState) {
        int iIntValue;
        Object property;
        String string;
        Scriptable object;
        Object obj2 = null;
        if (obj instanceof String) {
            string = (String) obj;
            property = ScriptableObject.getProperty(scriptable, string);
            iIntValue = 0;
        } else {
            iIntValue = ((Number) obj).intValue();
            property = ScriptableObject.getProperty(scriptable, iIntValue);
            string = null;
        }
        if (property instanceof Scriptable) {
            Scriptable scriptable2 = (Scriptable) property;
            if (ScriptableObject.hasProperty(scriptable2, "toJSON")) {
                if (ScriptableObject.getProperty(scriptable2, "toJSON") instanceof Callable) {
                    Context context = stringifyState.cx;
                    if (string == null) {
                        string = Integer.toString(iIntValue);
                    }
                    property = ScriptableObject.callMethod(context, scriptable2, "toJSON", new Object[]{string});
                }
            } else if (property instanceof BigInteger) {
                object = ScriptRuntime.toObject(stringifyState.cx, stringifyState.scope, property);
                if (ScriptableObject.hasProperty(object, "toJSON") && (ScriptableObject.getProperty(object, "toJSON") instanceof Callable)) {
                    Context context2 = stringifyState.cx;
                    if (string == null) {
                        string = Integer.toString(iIntValue);
                    }
                    property = ScriptableObject.callMethod(context2, object, "toJSON", new Object[]{string});
                }
            }
        } else if (property instanceof BigInteger) {
            object = ScriptRuntime.toObject(stringifyState.cx, stringifyState.scope, property);
            if (ScriptableObject.hasProperty(object, "toJSON")) {
                Context context3 = stringifyState.cx;
                if (string == null) {
                    string = Integer.toString(iIntValue);
                }
                property = ScriptableObject.callMethod(context3, object, "toJSON", new Object[]{string});
            }
        }
        Callable callable = stringifyState.replacer;
        if (callable != null) {
            property = callable.call(stringifyState.cx, stringifyState.scope, scriptable, new Object[]{obj, property});
        }
        if (ScriptRuntime.isSymbol(property)) {
            return Undefined.instance;
        }
        if (property instanceof NativeNumber) {
            property = Double.valueOf(ScriptRuntime.toNumber(property));
        } else if (property instanceof NativeString) {
            property = ScriptRuntime.toString(property);
        } else if (property instanceof NativeBoolean) {
            property = ((NativeBoolean) property).getDefaultValue(ScriptRuntime.BooleanClass);
        } else if (stringifyState.cx.getLanguageVersion() >= 200 && (property instanceof NativeBigInt)) {
            property = ((NativeBigInt) property).getDefaultValue(ScriptRuntime.BigIntegerClass);
        } else if (property instanceof NativeJavaObject) {
            Object objUnwrap = ((NativeJavaObject) property).unwrap();
            if (!(objUnwrap instanceof Map) && !(objUnwrap instanceof Collection) && !objUnwrap.getClass().isArray()) {
                obj2 = objUnwrap;
                property = obj2;
            }
        } else if (property instanceof XMLObject) {
            property = property.toString();
        }
        if (property == null) {
            return AbstractJsonLexerKt.NULL;
        }
        if (property.equals(Boolean.TRUE)) {
            return "true";
        }
        if (property.equals(Boolean.FALSE)) {
            return "false";
        }
        if (property instanceof CharSequence) {
            return quote(property.toString());
        }
        if (property instanceof Number) {
            if (property instanceof BigInteger) {
                throw ScriptRuntime.typeErrorById("msg.json.cant.serialize", "BigInt");
            }
            double dDoubleValue = ((Number) property).doubleValue();
            return (Double.isNaN(dDoubleValue) || dDoubleValue == Double.POSITIVE_INFINITY || dDoubleValue == Double.NEGATIVE_INFINITY) ? AbstractJsonLexerKt.NULL : ScriptRuntime.toString(property);
        }
        if (obj2 != null) {
            return javaToJSON(property, stringifyState);
        }
        if (!(property instanceof Scriptable) || (property instanceof Callable)) {
            return Undefined.instance;
        }
        boolean zIsObjectArrayLike = isObjectArrayLike(property);
        Scriptable scriptable3 = (Scriptable) property;
        return zIsObjectArrayLike ? ja(scriptable3, stringifyState) : jo(scriptable3, stringifyState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0018 A[PHI: r6
  0x0018: PHI (r6v2 java.lang.Object) = (r6v1 java.lang.Object), (r6v5 java.lang.Object) binds: [B:3:0x0004, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public static Object stringify(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Object obj;
        Object obj2 = Undefined.instance;
        Object obj3 = null;
        if (objArr.length > 0) {
            obj2 = objArr[0];
            if (objArr.length > 1) {
                Object obj4 = objArr[1];
                obj = objArr.length > 2 ? objArr[2] : null;
                obj3 = obj4;
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        return stringify(context, scriptable, obj2, obj3, obj);
    }

    private static Object walk(Context context, Scriptable scriptable, Callable callable, Scriptable scriptable2, Object obj) {
        Object obj2 = obj instanceof Number ? scriptable2.get(((Number) obj).intValue(), scriptable2) : scriptable2.get((String) obj, scriptable2);
        if (obj2 instanceof Scriptable) {
            Scriptable scriptable3 = (Scriptable) obj2;
            if (scriptable3 instanceof NativeArray) {
                long length = ((NativeArray) scriptable3).getLength();
                for (long j = 0; j < length; j++) {
                    if (j > SieveCacheKt.NodeLinkMask) {
                        String string = Long.toString(j);
                        Object objWalk = walk(context, scriptable, callable, scriptable3, string);
                        if (objWalk == Undefined.instance) {
                            scriptable3.delete(string);
                        } else {
                            scriptable3.put(string, scriptable3, objWalk);
                        }
                    } else {
                        int i = (int) j;
                        Object objWalk2 = walk(context, scriptable, callable, scriptable3, Integer.valueOf(i));
                        if (objWalk2 == Undefined.instance) {
                            scriptable3.delete(i);
                        } else {
                            scriptable3.put(i, scriptable3, objWalk2);
                        }
                    }
                }
            } else {
                for (Object obj3 : scriptable3.getIds()) {
                    Object objWalk3 = walk(context, scriptable, callable, scriptable3, obj3);
                    if (objWalk3 == Undefined.instance) {
                        if (obj3 instanceof Number) {
                            scriptable3.delete(((Number) obj3).intValue());
                        } else {
                            scriptable3.delete((String) obj3);
                        }
                    } else if (obj3 instanceof Number) {
                        scriptable3.put(((Number) obj3).intValue(), scriptable3, objWalk3);
                    } else {
                        scriptable3.put((String) obj3, scriptable3, objWalk3);
                    }
                }
            }
        }
        return callable.call(context, scriptable, scriptable2, new Object[]{obj, obj2});
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ScriptableObject, external.sdk.pendo.io.mozilla.javascript.Scriptable
    public String getClassName() {
        return JSON_TAG;
    }

    private static Object parse(Context context, Scriptable scriptable, String str) {
        try {
            return new JsonParser(context, scriptable).parseValue(str);
        } catch (JsonParser.ParseException e) {
            throw ScriptRuntime.constructError("SyntaxError", e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    public static Object stringify(Context context, Scriptable scriptable, Object obj, Object obj2, Object obj3) {
        Callable callable;
        Object[] objArr;
        Object string;
        String strSubstring;
        String str;
        if (obj2 instanceof Callable) {
            callable = (Callable) obj2;
            objArr = null;
        } else if (obj2 instanceof NativeArray) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NativeArray nativeArray = (NativeArray) obj2;
            Iterator<Integer> it = nativeArray.getIndexIds().iterator();
            while (it.hasNext()) {
                Object string2 = nativeArray.get(it.next().intValue(), nativeArray);
                if (!(string2 instanceof String)) {
                    if ((string2 instanceof Number) || (string2 instanceof NativeString) || (string2 instanceof NativeNumber)) {
                        string2 = ScriptRuntime.toString(string2);
                    }
                }
                linkedHashSet.add(string2);
            }
            Object[] objArr2 = new Object[linkedHashSet.size()];
            Iterator it2 = linkedHashSet.iterator();
            int i = 0;
            while (it2.hasNext()) {
                ScriptRuntime.StringIdOrIndex stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(it2.next());
                int i2 = i + 1;
                Object objValueOf = stringIdOrIndex.stringId;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(stringIdOrIndex.index);
                }
                objArr2[i] = objValueOf;
                i = i2;
            }
            objArr = objArr2;
            callable = null;
        } else {
            callable = null;
            objArr = null;
        }
        if (obj3 instanceof NativeNumber) {
            string = Double.valueOf(ScriptRuntime.toNumber(obj3));
        } else {
            string = obj3 instanceof NativeString ? ScriptRuntime.toString(obj3) : obj3;
        }
        if (string instanceof Number) {
            int iMin = Math.min(10, (int) ScriptRuntime.toInteger(string));
            if (iMin > 0) {
                strSubstring = repeat(' ', iMin);
                str = strSubstring;
            } else {
                str = "";
            }
        } else if (string instanceof String) {
            strSubstring = (String) string;
            if (strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
            }
            str = strSubstring;
        } else {
            str = "";
        }
        StringifyState stringifyState = new StringifyState(context, scriptable, "", str, callable, objArr);
        NativeObject nativeObject = new NativeObject();
        nativeObject.setParentScope(scriptable);
        nativeObject.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeObject.defineProperty("", obj, 0);
        return str("", nativeObject, stringifyState);
    }

    public static Object parse(Context context, Scriptable scriptable, String str, Callable callable) {
        Object obj = parse(context, scriptable, str);
        Scriptable scriptableNewObject = context.newObject(scriptable);
        scriptableNewObject.put("", scriptableNewObject, obj);
        return walk(context, scriptable, callable, scriptableNewObject, "");
    }
}
