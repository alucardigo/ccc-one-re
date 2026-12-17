package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: OmniTagPredictionResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class OmniTagPredictionResult$$serializer implements GeneratedSerializer<OmniTagPredictionResult> {
    public static final OmniTagPredictionResult$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        OmniTagPredictionResult$$serializer omniTagPredictionResult$$serializer = new OmniTagPredictionResult$$serializer();
        INSTANCE = omniTagPredictionResult$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult", omniTagPredictionResult$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("heads", true);
        pluginGeneratedSerialDescriptor.addElement("rawLocationTop1", true);
        pluginGeneratedSerialDescriptor.addElement("rawVehicleInfoTop1", true);
        pluginGeneratedSerialDescriptor.addElement("rawVehicleInfoAll", true);
        pluginGeneratedSerialDescriptor.addElement("panelSegAreas", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private OmniTagPredictionResult$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = OmniTagPredictionResult.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), BuiltinSerializersKt.getNullable(OmniTagClassProbability$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(OmniTagClassProbability$$serializer.INSTANCE), lazyArr[3].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final OmniTagPredictionResult deserialize(Decoder decoder) {
        int i;
        List list;
        OmniTagClassProbability omniTagClassProbability;
        OmniTagClassProbability omniTagClassProbability2;
        List list2;
        Map map;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = OmniTagPredictionResult.$childSerializers;
        int i2 = 0;
        List list3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            OmniTagClassProbability omniTagClassProbability3 = (OmniTagClassProbability) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, OmniTagClassProbability$$serializer.INSTANCE, null);
            OmniTagClassProbability omniTagClassProbability4 = (OmniTagClassProbability) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, OmniTagClassProbability$$serializer.INSTANCE, null);
            List list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            map = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            list = list4;
            omniTagClassProbability2 = omniTagClassProbability4;
            list2 = list5;
            i = 31;
            omniTagClassProbability = omniTagClassProbability3;
        } else {
            int i3 = 1;
            int i4 = 0;
            OmniTagClassProbability omniTagClassProbability5 = null;
            OmniTagClassProbability omniTagClassProbability6 = null;
            List list6 = null;
            Map map2 = null;
            while (i3 != 0) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                int i5 = i2;
                if (iDecodeElementIndex == -1) {
                    i2 = i5;
                    i3 = i2;
                } else if (iDecodeElementIndex != 0) {
                    if (iDecodeElementIndex == 1) {
                        omniTagClassProbability5 = (OmniTagClassProbability) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, OmniTagClassProbability$$serializer.INSTANCE, omniTagClassProbability5);
                        i4 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        omniTagClassProbability6 = (OmniTagClassProbability) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, OmniTagClassProbability$$serializer.INSTANCE, omniTagClassProbability6);
                        i4 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), list6);
                        i4 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        map2 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), map2);
                        i4 |= 16;
                    }
                    i2 = i5;
                } else {
                    list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list3);
                    i4 |= 1;
                    i2 = i5;
                }
            }
            i = i4;
            list = list3;
            omniTagClassProbability = omniTagClassProbability5;
            omniTagClassProbability2 = omniTagClassProbability6;
            list2 = list6;
            map = map2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new OmniTagPredictionResult(i, list, omniTagClassProbability, omniTagClassProbability2, list2, map, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, OmniTagPredictionResult value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        OmniTagPredictionResult.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
