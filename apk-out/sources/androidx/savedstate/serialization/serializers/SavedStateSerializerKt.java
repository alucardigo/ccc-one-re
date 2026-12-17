package androidx.savedstate.serialization.serializers;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: SavedStateSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\" \u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"FALLBACK_SERIALIZER", "Lkotlinx/serialization/KSerializer;", "", "", "Landroidx/savedstate/serialization/serializers/SerializableValue;", "savedstate"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SavedStateSerializerKt {
    private static final KSerializer<Map<String, SerializableValue>> FALLBACK_SERIALIZER = BuiltinSerializersKt.MapSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE), SerializableValue.INSTANCE.serializer());
}
