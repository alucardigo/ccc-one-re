package androidx.savedstate.serialization.serializers;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;

/* JADX INFO: compiled from: SavedStateSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bs\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0017\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/savedstate/serialization/serializers/SerializableValue;", "", "Companion", "Landroidx/savedstate/serialization/serializers/BooleanArrayValue;", "Landroidx/savedstate/serialization/serializers/BooleanValue;", "Landroidx/savedstate/serialization/serializers/CharArrayValue;", "Landroidx/savedstate/serialization/serializers/CharSequenceArrayValue;", "Landroidx/savedstate/serialization/serializers/CharSequenceListValue;", "Landroidx/savedstate/serialization/serializers/CharSequenceValue;", "Landroidx/savedstate/serialization/serializers/CharValue;", "Landroidx/savedstate/serialization/serializers/DoubleArrayValue;", "Landroidx/savedstate/serialization/serializers/DoubleValue;", "Landroidx/savedstate/serialization/serializers/FloatArrayValue;", "Landroidx/savedstate/serialization/serializers/FloatValue;", "Landroidx/savedstate/serialization/serializers/IntArrayValue;", "Landroidx/savedstate/serialization/serializers/IntListValue;", "Landroidx/savedstate/serialization/serializers/IntValue;", "Landroidx/savedstate/serialization/serializers/LongArrayValue;", "Landroidx/savedstate/serialization/serializers/LongValue;", "Landroidx/savedstate/serialization/serializers/NullValue;", "Landroidx/savedstate/serialization/serializers/SavedStateArrayValue;", "Landroidx/savedstate/serialization/serializers/SavedStateListValue;", "Landroidx/savedstate/serialization/serializers/SavedStateValue;", "Landroidx/savedstate/serialization/serializers/StringArrayValue;", "Landroidx/savedstate/serialization/serializers/StringListValue;", "Landroidx/savedstate/serialization/serializers/StringValue;", "savedstate"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
interface SerializableValue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: SavedStateSerializer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Landroidx/savedstate/serialization/serializers/SerializableValue$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Landroidx/savedstate/serialization/serializers/SerializableValue;", "savedstate"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<SerializableValue> serializer() {
            return new SealedClassSerializer("androidx.savedstate.serialization.serializers.SerializableValue", Reflection.getOrCreateKotlinClass(SerializableValue.class), new KClass[]{Reflection.getOrCreateKotlinClass(BooleanArrayValue.class), Reflection.getOrCreateKotlinClass(BooleanValue.class), Reflection.getOrCreateKotlinClass(CharArrayValue.class), Reflection.getOrCreateKotlinClass(CharSequenceArrayValue.class), Reflection.getOrCreateKotlinClass(CharSequenceListValue.class), Reflection.getOrCreateKotlinClass(CharSequenceValue.class), Reflection.getOrCreateKotlinClass(CharValue.class), Reflection.getOrCreateKotlinClass(DoubleArrayValue.class), Reflection.getOrCreateKotlinClass(DoubleValue.class), Reflection.getOrCreateKotlinClass(FloatArrayValue.class), Reflection.getOrCreateKotlinClass(FloatValue.class), Reflection.getOrCreateKotlinClass(IntArrayValue.class), Reflection.getOrCreateKotlinClass(IntListValue.class), Reflection.getOrCreateKotlinClass(IntValue.class), Reflection.getOrCreateKotlinClass(LongArrayValue.class), Reflection.getOrCreateKotlinClass(LongValue.class), Reflection.getOrCreateKotlinClass(NullValue.class), Reflection.getOrCreateKotlinClass(SavedStateArrayValue.class), Reflection.getOrCreateKotlinClass(SavedStateListValue.class), Reflection.getOrCreateKotlinClass(SavedStateValue.class), Reflection.getOrCreateKotlinClass(StringArrayValue.class), Reflection.getOrCreateKotlinClass(StringListValue.class), Reflection.getOrCreateKotlinClass(StringValue.class)}, new KSerializer[]{BooleanArrayValue$$serializer.INSTANCE, BooleanValue$$serializer.INSTANCE, CharArrayValue$$serializer.INSTANCE, CharSequenceArrayValue$$serializer.INSTANCE, CharSequenceListValue$$serializer.INSTANCE, CharSequenceValue$$serializer.INSTANCE, CharValue$$serializer.INSTANCE, DoubleArrayValue$$serializer.INSTANCE, DoubleValue$$serializer.INSTANCE, FloatArrayValue$$serializer.INSTANCE, FloatValue$$serializer.INSTANCE, IntArrayValue$$serializer.INSTANCE, IntListValue$$serializer.INSTANCE, IntValue$$serializer.INSTANCE, LongArrayValue$$serializer.INSTANCE, LongValue$$serializer.INSTANCE, new ObjectSerializer("androidx.savedstate.serialization.serializers.NullValue", NullValue.INSTANCE, new Annotation[0]), SavedStateArrayValue$$serializer.INSTANCE, SavedStateListValue$$serializer.INSTANCE, SavedStateValue$$serializer.INSTANCE, StringArrayValue$$serializer.INSTANCE, StringListValue$$serializer.INSTANCE, StringValue$$serializer.INSTANCE}, new Annotation[0]);
        }
    }
}
