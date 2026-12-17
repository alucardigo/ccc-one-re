package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ActiveClockedOutContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ActiveClockedOutContentModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ActiveClockedOutContentModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class ActiveClockedOutContentModel$$serializer implements GeneratedSerializer<ActiveClockedOutContentModel> {
    public static final ActiveClockedOutContentModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ActiveClockedOutContentModel$$serializer activeClockedOutContentModel$$serializer = new ActiveClockedOutContentModel$$serializer();
        INSTANCE = activeClockedOutContentModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ActiveClockedOutContentModel", activeClockedOutContentModel$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("totalTime", false);
        pluginGeneratedSerialDescriptor.addElement("totalWorkedTime", false);
        pluginGeneratedSerialDescriptor.addElement("totalPaidBreakTime", false);
        pluginGeneratedSerialDescriptor.addElement("totalUnpaidBreakTime", false);
        pluginGeneratedSerialDescriptor.addElement("workedTimeFraction", false);
        pluginGeneratedSerialDescriptor.addElement("paidBreakTimeFraction", false);
        pluginGeneratedSerialDescriptor.addElement("unpaidBreakTimeFraction", false);
        pluginGeneratedSerialDescriptor.addElement("clockedOutDateTime", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ActiveClockedOutContentModel$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ActiveClockedOutContentModel deserialize(Decoder decoder) {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        String strDecodeStringElement = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 3);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 4);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 5);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 6);
            double dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 7);
            double dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            d = dDecodeDoubleElement5;
            d6 = dDecodeDoubleElement3;
            d2 = dDecodeDoubleElement6;
            i = 1023;
            d5 = dDecodeDoubleElement4;
            d4 = dDecodeDoubleElement2;
            str4 = strDecodeStringElement4;
            d3 = dDecodeDoubleElement;
            str2 = strDecodeStringElement2;
            str3 = strDecodeStringElement3;
        } else {
            double dDecodeDoubleElement7 = 0.0d;
            boolean z = true;
            int i2 = 0;
            String str5 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            double dDecodeDoubleElement8 = 0.0d;
            double dDecodeDoubleElement9 = 0.0d;
            double dDecodeDoubleElement10 = 0.0d;
            double dDecodeDoubleElement11 = 0.0d;
            double dDecodeDoubleElement12 = 0.0d;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        i2 |= 1;
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        continue;
                    case 1:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 |= 2;
                        continue;
                    case 2:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        dDecodeDoubleElement10 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        dDecodeDoubleElement11 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        dDecodeDoubleElement12 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 6);
                        i2 |= 64;
                        break;
                    case 7:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 7);
                        i2 |= 128;
                        break;
                    case 8:
                        dDecodeDoubleElement9 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i2 |= 256;
                        break;
                    case 9:
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str5);
                        i2 |= 512;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str5;
            String str6 = strDecodeStringElement;
            i = i2;
            double d7 = dDecodeDoubleElement7;
            str2 = str6;
            str3 = strDecodeStringElement5;
            double d8 = dDecodeDoubleElement8;
            str4 = strDecodeStringElement6;
            d = d7;
            d2 = dDecodeDoubleElement9;
            d3 = dDecodeDoubleElement10;
            d4 = dDecodeDoubleElement11;
            d5 = dDecodeDoubleElement12;
            d6 = d8;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new ActiveClockedOutContentModel(i, str2, str3, str4, d3, d4, d6, d5, d, d2, str, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ActiveClockedOutContentModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        ActiveClockedOutContentModel.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
