package external.sdk.pendo.io.mozilla.javascript;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class HashSlotMap implements SlotMap {
    private final LinkedHashMap<Object, Slot> map = new LinkedHashMap<>();

    private Slot createSlot(Object obj, int i, int i2) {
        Slot slot = new Slot(obj, i, i2);
        add(slot);
        return slot;
    }

    private Object makeKey(Slot slot) {
        Object obj = slot.name;
        return obj == null ? String.valueOf(slot.indexOrHash) : obj;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public void add(Slot slot) {
        this.map.put(makeKey(slot), slot);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Slot> iterator() {
        return this.map.values().iterator();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public Slot modify(Object obj, int i, int i2) {
        Slot slot = this.map.get(makeKey(obj, i));
        return slot != null ? slot : createSlot(obj, i, i2);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public Slot query(Object obj, int i) {
        return this.map.get(makeKey(obj, i));
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public void remove(Object obj, int i) {
        Object objMakeKey = makeKey(obj, i);
        Slot slot = this.map.get(objMakeKey);
        if (slot != null) {
            if ((slot.getAttributes() & 4) == 0) {
                this.map.remove(objMakeKey);
            } else if (Context.getContext().isStrictMode()) {
                throw ScriptRuntime.typeErrorById("msg.delete.property.with.configurable.false", obj);
            }
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public void replace(Slot slot, Slot slot2) {
        this.map.put(makeKey(slot), slot2);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.SlotMap
    public int size() {
        return this.map.size();
    }

    private Object makeKey(Object obj, int i) {
        return obj == null ? String.valueOf(i) : obj;
    }
}
