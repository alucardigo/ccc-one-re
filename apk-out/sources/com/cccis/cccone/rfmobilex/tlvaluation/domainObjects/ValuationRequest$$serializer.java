package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ValuationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class ValuationRequest$$serializer implements GeneratedSerializer<ValuationRequest> {
    public static final ValuationRequest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ValuationRequest$$serializer valuationRequest$$serializer = new ValuationRequest$$serializer();
        INSTANCE = valuationRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationRequest", valuationRequest$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("vehicleValuationRequest", false);
        pluginGeneratedSerialDescriptor.addElement("vehicleValuationResponse", true);
        pluginGeneratedSerialDescriptor.addElement("totalLossStatus", true);
        pluginGeneratedSerialDescriptor.addElement("submittedTaxableAdjustmentAmount", true);
        pluginGeneratedSerialDescriptor.addElement("submittedNonTaxableAdjustmentAmount", true);
        pluginGeneratedSerialDescriptor.addElement("supplementalPreTaxAdjustment", true);
        pluginGeneratedSerialDescriptor.addElement("supplementalPostTaxAdjustment", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ValuationRequest$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{VehicleValuationRequest$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(VehicleValuationResponse$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) ValuationRequest.$childSerializers[2].getValue()), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ValuationRequest deserialize(Decoder decoder) {
        VehicleValuationResponse vehicleValuationResponse;
        TotalLossStatus totalLossStatus;
        Double d;
        Double d2;
        Double d3;
        Double d4;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = ValuationRequest.$childSerializers;
        int i2 = 6;
        int i3 = 2;
        VehicleValuationRequest vehicleValuationRequest = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            VehicleValuationRequest vehicleValuationRequest2 = (VehicleValuationRequest) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, VehicleValuationRequest$$serializer.INSTANCE, null);
            VehicleValuationResponse vehicleValuationResponse2 = (VehicleValuationResponse) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, VehicleValuationResponse$$serializer.INSTANCE, null);
            TotalLossStatus totalLossStatus2 = (TotalLossStatus) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            Double d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, DoubleSerializer.INSTANCE, null);
            Double d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, DoubleSerializer.INSTANCE, null);
            Double d7 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, DoubleSerializer.INSTANCE, null);
            totalLossStatus = totalLossStatus2;
            vehicleValuationRequest = vehicleValuationRequest2;
            d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, DoubleSerializer.INSTANCE, null);
            d4 = d7;
            d = d5;
            d2 = d6;
            i = 127;
            vehicleValuationResponse = vehicleValuationResponse2;
        } else {
            boolean z = true;
            int i4 = 0;
            Double d8 = null;
            Double d9 = null;
            vehicleValuationResponse = null;
            totalLossStatus = null;
            d = null;
            d2 = null;
            while (z) {
                int i5 = i3;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 6;
                        i3 = 2;
                        break;
                    case 0:
                        vehicleValuationRequest = (VehicleValuationRequest) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, VehicleValuationRequest$$serializer.INSTANCE, vehicleValuationRequest);
                        i4 |= 1;
                        i2 = 6;
                        i3 = 2;
                        break;
                    case 1:
                        vehicleValuationResponse = (VehicleValuationResponse) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, VehicleValuationResponse$$serializer.INSTANCE, vehicleValuationResponse);
                        i4 |= 2;
                        i2 = 6;
                        i3 = 2;
                        break;
                    case 2:
                        totalLossStatus = (TotalLossStatus) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), totalLossStatus);
                        i4 |= 4;
                        i3 = i5;
                        i2 = 6;
                        break;
                    case 3:
                        d = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, DoubleSerializer.INSTANCE, d);
                        i4 |= 8;
                        i3 = i5;
                        break;
                    case 4:
                        d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, DoubleSerializer.INSTANCE, d2);
                        i4 |= 16;
                        i3 = i5;
                        break;
                    case 5:
                        d9 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, DoubleSerializer.INSTANCE, d9);
                        i4 |= 32;
                        i3 = i5;
                        break;
                    case 6:
                        d8 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, DoubleSerializer.INSTANCE, d8);
                        i4 |= 64;
                        i3 = i5;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            d3 = d8;
            d4 = d9;
            i = i4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new ValuationRequest(i, vehicleValuationRequest, vehicleValuationResponse, totalLossStatus, d, d2, d4, d3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ValuationRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        ValuationRequest.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
