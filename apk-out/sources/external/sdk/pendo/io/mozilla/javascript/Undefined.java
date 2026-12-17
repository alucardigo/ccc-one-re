package external.sdk.pendo.io.mozilla.javascript;

import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
public class Undefined implements Serializable {
    public static final Scriptable SCRIPTABLE_UNDEFINED;
    public static final Object instance;
    private static final int instanceHash;
    private static final long serialVersionUID = 9195680630202616767L;

    static {
        Undefined undefined = new Undefined();
        instance = undefined;
        instanceHash = System.identityHashCode(undefined);
        SCRIPTABLE_UNDEFINED = new Scriptable() { // from class: external.sdk.pendo.io.mozilla.javascript.Undefined.1
            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public void delete(int i) {
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public void delete(String str) {
            }

            public boolean equals(Object obj) {
                return Undefined.isUndefined(obj) || super.equals(obj);
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public Object get(int i, Scriptable scriptable) {
                return Scriptable.NOT_FOUND;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public String getClassName() {
                return "undefined";
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public Object getDefaultValue(Class<?> cls) {
                if (cls == null || cls == ScriptRuntime.StringClass) {
                    return toString();
                }
                return null;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public Object[] getIds() {
                return ScriptRuntime.emptyArgs;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public Scriptable getParentScope() {
                return null;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public Scriptable getPrototype() {
                return null;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public boolean has(int i, Scriptable scriptable) {
                return false;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public boolean has(String str, Scriptable scriptable) {
                return false;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public boolean hasInstance(Scriptable scriptable) {
                return false;
            }

            public int hashCode() {
                return Undefined.instanceHash;
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public void put(int i, Scriptable scriptable, Object obj) {
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public void put(String str, Scriptable scriptable, Object obj) {
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public void setParentScope(Scriptable scriptable) {
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public void setPrototype(Scriptable scriptable) {
            }

            public String toString() {
                return "undefined";
            }

            @Override // external.sdk.pendo.io.mozilla.javascript.Scriptable
            public Object get(String str, Scriptable scriptable) {
                return Scriptable.NOT_FOUND;
            }
        };
    }

    private Undefined() {
    }

    public static boolean isUndefined(Object obj) {
        return instance == obj || SCRIPTABLE_UNDEFINED == obj;
    }

    public boolean equals(Object obj) {
        return isUndefined(obj) || super.equals(obj);
    }

    public int hashCode() {
        return instanceHash;
    }

    public Object readResolve() {
        return instance;
    }
}
