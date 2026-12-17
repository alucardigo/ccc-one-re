package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SavedStateSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005J(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002J\u0019\u0010\f\u001a\u00020\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Landroidx/savedstate/serialization/serializers/SavedStateValueConverter;", "", "<init>", "()V", "wrapMap", "", "", "Landroidx/savedstate/serialization/serializers/SerializableValue;", "from", "unwrapMap", "wrap", "value", "wrapArray", "", "([Ljava/lang/Object;)Landroidx/savedstate/serialization/serializers/SerializableValue;", "wrapList", "", "unwrap", "savedstate"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SavedStateValueConverter {
    public static final SavedStateValueConverter INSTANCE = new SavedStateValueConverter();

    private SavedStateValueConverter() {
    }

    public final Map<String, SerializableValue> wrapMap(Map<String, ? extends Object> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder(from.size());
        for (Map.Entry<String, ? extends Object> entry : from.entrySet()) {
            mapCreateMapBuilder.put(entry.getKey(), INSTANCE.wrap(entry.getValue()));
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final Map<String, Object> unwrapMap(Map<String, ? extends SerializableValue> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder(from.size());
        for (Map.Entry<String, ? extends SerializableValue> entry : from.entrySet()) {
            mapCreateMapBuilder.put(entry.getKey(), INSTANCE.unwrap(entry.getValue()));
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    private final SerializableValue wrap(Object value) {
        if (value == null) {
            return NullValue.INSTANCE;
        }
        if (value instanceof Boolean) {
            return new BooleanValue(((Boolean) value).booleanValue());
        }
        if (value instanceof Character) {
            return new CharValue(((Character) value).charValue());
        }
        if (value instanceof Double) {
            return new DoubleValue(((Number) value).doubleValue());
        }
        if (value instanceof Float) {
            return new FloatValue(((Number) value).floatValue());
        }
        if (value instanceof Integer) {
            return new IntValue(((Number) value).intValue());
        }
        if (value instanceof Long) {
            return new LongValue(((Number) value).longValue());
        }
        if (value instanceof String) {
            return new StringValue((String) value);
        }
        if (value instanceof CharSequence) {
            return new CharSequenceValue(value.toString());
        }
        if (value instanceof boolean[]) {
            return new BooleanArrayValue((boolean[]) value);
        }
        if (value instanceof char[]) {
            return new CharArrayValue((char[]) value);
        }
        if (value instanceof double[]) {
            return new DoubleArrayValue((double[]) value);
        }
        if (value instanceof float[]) {
            return new FloatArrayValue((float[]) value);
        }
        if (value instanceof int[]) {
            return new IntArrayValue((int[]) value);
        }
        if (value instanceof long[]) {
            return new LongArrayValue((long[]) value);
        }
        if (value instanceof Object[]) {
            return wrapArray((Object[]) value);
        }
        if (value instanceof List) {
            return wrapList((List) value);
        }
        if (value instanceof Bundle) {
            return new SavedStateValue((Bundle) value);
        }
        throw new IllegalArgumentException("Unsupported type in SavedState: " + Reflection.getOrCreateKotlinClass(value.getClass()));
    }

    private final SerializableValue wrapArray(Object[] value) {
        if (value.length == 0) {
            return new StringArrayValue(new String[0]);
        }
        Object objFirst = ArraysKt.first(value);
        if (objFirst instanceof Integer) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.IntArray");
            return new IntArrayValue((int[]) value);
        }
        if (objFirst instanceof String) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            return new StringArrayValue((String[]) value);
        }
        if (!(objFirst instanceof CharSequence)) {
            if (objFirst instanceof Bundle) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<android.os.Bundle>");
                return new SavedStateListValue((List) value);
            }
            StringBuilder sb = new StringBuilder("Unsupported Array type: ");
            Intrinsics.checkNotNull(objFirst);
            sb.append(Reflection.getOrCreateKotlinClass(objFirst.getClass()));
            throw new IllegalArgumentException(sb.toString());
        }
        ArrayList arrayList = new ArrayList(value.length);
        for (Object obj : value) {
            arrayList.add(String.valueOf(obj));
        }
        return new CharSequenceListValue(arrayList);
    }

    private final SerializableValue wrapList(List<?> value) {
        if (value.isEmpty()) {
            return new StringListValue(CollectionsKt.emptyList());
        }
        Object objFirst = CollectionsKt.first((List<? extends Object>) value);
        if (objFirst instanceof Integer) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            return new IntListValue(value);
        }
        if (objFirst instanceof String) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return new StringListValue(value);
        }
        if (objFirst instanceof CharSequence) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.CharSequence>");
            List<?> list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CharSequence) it.next()).toString());
            }
            return new CharSequenceListValue(arrayList);
        }
        if (objFirst instanceof Bundle) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<android.os.Bundle>");
            return new SavedStateListValue(value);
        }
        StringBuilder sb = new StringBuilder("Unsupported List type: ");
        Intrinsics.checkNotNull(objFirst);
        sb.append(Reflection.getOrCreateKotlinClass(objFirst.getClass()));
        throw new IllegalArgumentException(sb.toString());
    }

    private final Object unwrap(SerializableValue value) {
        if (value instanceof BooleanValue) {
            return Boolean.valueOf(((BooleanValue) value).getValue());
        }
        if (value instanceof CharValue) {
            return Character.valueOf(((CharValue) value).getValue());
        }
        if (value instanceof DoubleValue) {
            return Double.valueOf(((DoubleValue) value).getValue());
        }
        if (value instanceof FloatValue) {
            return Float.valueOf(((FloatValue) value).getValue());
        }
        if (value instanceof IntValue) {
            return Integer.valueOf(((IntValue) value).getValue());
        }
        if (value instanceof LongValue) {
            return Long.valueOf(((LongValue) value).getValue());
        }
        if (Intrinsics.areEqual(value, NullValue.INSTANCE)) {
            return null;
        }
        if (value instanceof StringValue) {
            return ((StringValue) value).getValue();
        }
        if (value instanceof CharSequenceValue) {
            return ((CharSequenceValue) value).getValue();
        }
        if (value instanceof BooleanArrayValue) {
            return ((BooleanArrayValue) value).getValue();
        }
        if (value instanceof CharArrayValue) {
            return ((CharArrayValue) value).getValue();
        }
        if (value instanceof DoubleArrayValue) {
            return ((DoubleArrayValue) value).getValue();
        }
        if (value instanceof FloatArrayValue) {
            return ((FloatArrayValue) value).getValue();
        }
        if (value instanceof IntArrayValue) {
            return ((IntArrayValue) value).getValue();
        }
        if (value instanceof LongArrayValue) {
            return ((LongArrayValue) value).getValue();
        }
        if (value instanceof StringArrayValue) {
            return ((StringArrayValue) value).getValue();
        }
        if (value instanceof CharSequenceArrayValue) {
            return ((CharSequenceArrayValue) value).getValue();
        }
        if (value instanceof SavedStateArrayValue) {
            return ((SavedStateArrayValue) value).getValue();
        }
        if (value instanceof IntListValue) {
            return ((IntListValue) value).getValue();
        }
        if (value instanceof StringListValue) {
            return ((StringListValue) value).getValue();
        }
        if (value instanceof CharSequenceListValue) {
            return ((CharSequenceListValue) value).getValue();
        }
        if (value instanceof SavedStateListValue) {
            return ((SavedStateListValue) value).getValue();
        }
        if (value instanceof SavedStateValue) {
            return ((SavedStateValue) value).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }
}
