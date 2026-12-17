package com.cccis.cccone.xrfmobile.core.serialization;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.lang.Enum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElementKt;

/* JADX INFO: compiled from: IntEnumSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004¢\u0006\u0002\u0010\u0018J\n\u0010\u0019\u001a\u00020\u0005H\u0096\u0080\u0004R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0015\u0010\u000b\u001a\u00020\fX\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/serialization/IntEnumSerializer;", "T", "", "Lkotlinx/serialization/KSerializer;", "serialName", "", "values", "", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "[Ljava/lang/Enum;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Enum;)V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Enum;", "toString", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class IntEnumSerializer<T extends Enum<T>> implements KSerializer<T> {
    private final SerialDescriptor descriptor;
    private final T[] values;

    public IntEnumSerializer(String serialName, T[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
        this.descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor(serialName, PrimitiveKind.INT.INSTANCE);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeInt(((Number) ((RawRepresentable) value).getRawValue()).intValue());
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public T deserialize(Decoder decoder) throws CCCException {
        T t;
        T t2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (!(decoder instanceof JsonDecoder)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = JsonElementKt.getInt(JsonElementKt.getJsonPrimitive(((JsonDecoder) decoder).decodeJsonElement()));
        T[] tArr = this.values;
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                t = null;
                break;
            }
            t = tArr[i3];
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.cccis.cccone.xrfmobile.core.enum.RawRepresentable<kotlin.Int>");
            if (((Number) ((RawRepresentable) t).getRawValue()).intValue() == -1) {
                break;
            }
            i3++;
        }
        T[] tArr2 = this.values;
        int length2 = tArr2.length;
        while (true) {
            if (i2 >= length2) {
                t2 = null;
                break;
            }
            t2 = tArr2[i2];
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.cccis.cccone.xrfmobile.core.enum.RawRepresentable<kotlin.Int>");
            if (((Number) ((RawRepresentable) t2).getRawValue()).intValue() == i) {
                break;
            }
            i2++;
        }
        if (t2 != null) {
            return t2;
        }
        TracerKt.getTracerX().traceError("Unsupported Enum Type encountered.", new CCCException("Enum value (" + i + ") not found for Type (" + this + ")", null, 2, null));
        if (t != null) {
            return t;
        }
        throw new CCCException("Enum value (" + i + ") not found for Type (" + this + ").  Add support for UnsupportedType(-1) to avoid this exception", null, 2, null);
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().getSerialName() + ">";
    }
}
