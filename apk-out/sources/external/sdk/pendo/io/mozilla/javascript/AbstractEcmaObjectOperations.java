package external.sdk.pendo.io.mozilla.javascript;

/* JADX INFO: loaded from: classes9.dex */
class AbstractEcmaObjectOperations {

    enum INTEGRITY_LEVEL {
        FROZEN,
        SEALED
    }

    AbstractEcmaObjectOperations() {
    }

    static boolean hasOwnProperty(Context context, Object obj, Object obj2) {
        Scriptable scriptableEnsureScriptable = ScriptableObject.ensureScriptable(obj);
        if (obj2 instanceof Symbol) {
            return ScriptableObject.ensureSymbolScriptable(obj).has((Symbol) obj2, scriptableEnsureScriptable);
        }
        ScriptRuntime.StringIdOrIndex stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(obj2);
        String str = stringIdOrIndex.stringId;
        return str == null ? scriptableEnsureScriptable.has(stringIdOrIndex.index, scriptableEnsureScriptable) : scriptableEnsureScriptable.has(str, scriptableEnsureScriptable);
    }

    static void put(Context context, Scriptable scriptable, int i, Object obj, boolean z) {
        Scriptable base = ScriptableObject.getBase(scriptable, i);
        if (base == null) {
            base = scriptable;
        }
        if (!(base instanceof ScriptableObject)) {
            base.put(i, scriptable, obj);
        } else {
            if (((ScriptableObject) base).putImpl(null, i, scriptable, obj, z)) {
                return;
            }
            scriptable.put(i, scriptable, obj);
        }
    }

    static boolean setIntegrityLevel(Context context, Object obj, INTEGRITY_LEVEL integrity_level) {
        ScriptableObject scriptableObjectEnsureScriptableObject = ScriptableObject.ensureScriptableObject(obj);
        scriptableObjectEnsureScriptableObject.preventExtensions();
        for (Object obj2 : scriptableObjectEnsureScriptableObject.getIds(true, true)) {
            ScriptableObject ownPropertyDescriptor = scriptableObjectEnsureScriptableObject.getOwnPropertyDescriptor(context, obj2);
            if (integrity_level == INTEGRITY_LEVEL.SEALED) {
                if (Boolean.TRUE.equals(ownPropertyDescriptor.get("configurable"))) {
                }
            } else {
                if (ScriptableObject.isDataDescriptor(ownPropertyDescriptor) && Boolean.TRUE.equals(ownPropertyDescriptor.get("writable"))) {
                    ownPropertyDescriptor.put("writable", ownPropertyDescriptor, Boolean.FALSE);
                }
                if (Boolean.TRUE.equals(ownPropertyDescriptor.get("configurable"))) {
                }
                scriptableObjectEnsureScriptableObject.defineOwnProperty(context, obj2, ownPropertyDescriptor, false);
            }
            ownPropertyDescriptor.put("configurable", ownPropertyDescriptor, Boolean.FALSE);
            scriptableObjectEnsureScriptableObject.defineOwnProperty(context, obj2, ownPropertyDescriptor, false);
        }
        return true;
    }

    static Constructable speciesConstructor(Context context, Scriptable scriptable, Constructable constructable) {
        Object property = ScriptableObject.getProperty(scriptable, "constructor");
        Object obj = Scriptable.NOT_FOUND;
        if (property != obj && !Undefined.isUndefined(property)) {
            if (!ScriptRuntime.isObject(property)) {
                throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(property));
            }
            Object property2 = ScriptableObject.getProperty((Scriptable) property, SymbolKey.SPECIES);
            if (property2 != obj && property2 != null && !Undefined.isUndefined(property2)) {
                if (property2 instanceof Constructable) {
                    return (Constructable) property2;
                }
                throw ScriptRuntime.typeErrorById("msg.not.ctor", ScriptRuntime.typeof(property2));
            }
        }
        return constructable;
    }

    static boolean testIntegrityLevel(Context context, Object obj, INTEGRITY_LEVEL integrity_level) {
        ScriptableObject scriptableObjectEnsureScriptableObject = ScriptableObject.ensureScriptableObject(obj);
        if (scriptableObjectEnsureScriptableObject.isExtensible()) {
            return false;
        }
        for (Object obj2 : scriptableObjectEnsureScriptableObject.getIds(true, true)) {
            ScriptableObject ownPropertyDescriptor = scriptableObjectEnsureScriptableObject.getOwnPropertyDescriptor(context, obj2);
            Boolean bool = Boolean.TRUE;
            if (bool.equals(ownPropertyDescriptor.get("configurable"))) {
                return false;
            }
            if (integrity_level == INTEGRITY_LEVEL.FROZEN && ScriptableObject.isDataDescriptor(ownPropertyDescriptor) && bool.equals(ownPropertyDescriptor.get("writable"))) {
                return false;
            }
        }
        return true;
    }

    static void put(Context context, Scriptable scriptable, String str, Object obj, boolean z) {
        Scriptable base = ScriptableObject.getBase(scriptable, str);
        if (base == null) {
            base = scriptable;
        }
        if (!(base instanceof ScriptableObject)) {
            base.put(str, scriptable, obj);
        } else {
            if (((ScriptableObject) base).putImpl(str, 0, scriptable, obj, z)) {
                return;
            }
            scriptable.put(str, scriptable, obj);
        }
    }
}
