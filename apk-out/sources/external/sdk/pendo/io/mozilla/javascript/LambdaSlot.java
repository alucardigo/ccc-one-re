package external.sdk.pendo.io.mozilla.javascript;

import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes9.dex */
public class LambdaSlot extends Slot {
    private static final long serialVersionUID = -3046681698806493052L;
    transient Supplier<Object> getter;
    transient Consumer<Object> setter;

    LambdaSlot(Slot slot) {
        super(slot);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    ScriptableObject getPropertyDescriptor(Context context, Scriptable scriptable) {
        ScriptableObject scriptableObject = (ScriptableObject) context.newObject(scriptable);
        Supplier<Object> supplier = this.getter;
        scriptableObject.defineProperty("value", supplier != null ? supplier.get() : this.value, 0);
        scriptableObject.setCommonDescriptorProperties(getAttributes(), true);
        return scriptableObject;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    public Object getValue(Scriptable scriptable) {
        Supplier<Object> supplier = this.getter;
        return supplier != null ? supplier.get() : super.getValue(scriptable);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    boolean isSetterSlot() {
        return false;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    boolean isValueSlot() {
        return false;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    public boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2, boolean z) {
        Consumer<Object> consumer = this.setter;
        if (consumer == null) {
            return super.setValue(obj, scriptable, scriptable2, z);
        }
        if (scriptable != scriptable2) {
            return false;
        }
        consumer.accept(obj);
        return true;
    }
}
