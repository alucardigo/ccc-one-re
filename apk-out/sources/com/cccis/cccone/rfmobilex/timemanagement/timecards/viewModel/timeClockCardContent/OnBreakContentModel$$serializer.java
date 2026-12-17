package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: OnBreakContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class OnBreakContentModel$$serializer implements GeneratedSerializer<OnBreakContentModel> {
    public static final OnBreakContentModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        OnBreakContentModel$$serializer onBreakContentModel$$serializer = new OnBreakContentModel$$serializer();
        INSTANCE = onBreakContentModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.OnBreakContentModel", onBreakContentModel$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("timeCardId", false);
        pluginGeneratedSerialDescriptor.addElement("punchTypeItem", false);
        pluginGeneratedSerialDescriptor.addElement("previousPunchTypeItem", true);
        pluginGeneratedSerialDescriptor.addElement("timerText", true);
        pluginGeneratedSerialDescriptor.addElement("durationText", true);
        pluginGeneratedSerialDescriptor.addElement("isDurationExceeded", true);
        pluginGeneratedSerialDescriptor.addElement("duration", true);
        pluginGeneratedSerialDescriptor.addElement("remainingTimeInSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("exceededTimeInSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("elapsedTimeInSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("progress", true);
        pluginGeneratedSerialDescriptor.addElement("punchInDateTime", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private OnBreakContentModel$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, LongSerializer.INSTANCE, PunchTypeItem$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(PunchTypeItem$$serializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, LongSerializer.INSTANCE, LongSerializer.INSTANCE, LongSerializer.INSTANCE, LongSerializer.INSTANCE, DoubleSerializer.INSTANCE, LocalDateTimeSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final OnBreakContentModel deserialize(Decoder decoder) {
        int i;
        PunchTypeItem punchTypeItem;
        String str;
        long j;
        String str2;
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        double d;
        LocalDateTime localDateTime;
        PunchTypeItem punchTypeItem2;
        String str3;
        String str4;
        char c;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 10;
        int i3 = 9;
        char c2 = 4;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 2);
            PunchTypeItem punchTypeItem3 = (PunchTypeItem) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, PunchTypeItem$$serializer.INSTANCE, null);
            PunchTypeItem punchTypeItem4 = (PunchTypeItem) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, PunchTypeItem$$serializer.INSTANCE, null);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            long jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 8);
            long jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 9);
            long jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 10);
            long jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 11);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
            i = 16383;
            localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, LocalDateTimeSerializer.INSTANCE, null);
            j2 = jDecodeLongElement4;
            j = jDecodeLongElement;
            j4 = jDecodeLongElement3;
            j5 = jDecodeLongElement5;
            d = dDecodeDoubleElement;
            str4 = strDecodeStringElement2;
            str3 = strDecodeStringElement;
            punchTypeItem = punchTypeItem3;
            z = zDecodeBooleanElement;
            str = strDecodeStringElement4;
            str2 = strDecodeStringElement3;
            punchTypeItem2 = punchTypeItem4;
            j3 = jDecodeLongElement2;
        } else {
            boolean zDecodeBooleanElement2 = false;
            LocalDateTime localDateTime2 = null;
            String strDecodeStringElement5 = null;
            long jDecodeLongElement6 = 0;
            long jDecodeLongElement7 = 0;
            long jDecodeLongElement8 = 0;
            long jDecodeLongElement9 = 0;
            long jDecodeLongElement10 = 0;
            boolean z2 = true;
            double dDecodeDoubleElement2 = 0.0d;
            i = 0;
            PunchTypeItem punchTypeItem5 = null;
            String strDecodeStringElement6 = null;
            String strDecodeStringElement7 = null;
            PunchTypeItem punchTypeItem6 = null;
            String strDecodeStringElement8 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        c2 = 4;
                        break;
                    case 0:
                        i |= 1;
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 = 10;
                        i3 = 9;
                        c2 = 4;
                        break;
                    case 1:
                        i |= 2;
                        strDecodeStringElement7 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 = 10;
                        i3 = 9;
                        c2 = 4;
                        break;
                    case 2:
                        c = 3;
                        jDecodeLongElement8 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 2);
                        i |= 4;
                        i2 = 10;
                        i3 = 9;
                        c2 = 4;
                        break;
                    case 3:
                        c = 3;
                        punchTypeItem5 = (PunchTypeItem) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, PunchTypeItem$$serializer.INSTANCE, punchTypeItem5);
                        i |= 8;
                        i2 = 10;
                        i3 = 9;
                        c2 = 4;
                        break;
                    case 4:
                        punchTypeItem6 = (PunchTypeItem) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, PunchTypeItem$$serializer.INSTANCE, punchTypeItem6);
                        i |= 16;
                        c2 = 4;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 5:
                        strDecodeStringElement8 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
                        i |= 32;
                        c2 = 4;
                        break;
                    case 6:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 6);
                        i |= 64;
                        c2 = 4;
                        break;
                    case 7:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i |= 128;
                        c2 = 4;
                        break;
                    case 8:
                        jDecodeLongElement7 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 8);
                        i |= 256;
                        c2 = 4;
                        break;
                    case 9:
                        jDecodeLongElement9 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, i3);
                        i |= 512;
                        c2 = 4;
                        break;
                    case 10:
                        jDecodeLongElement6 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, i2);
                        i |= 1024;
                        c2 = 4;
                        break;
                    case 11:
                        jDecodeLongElement10 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 11);
                        i |= 2048;
                        c2 = 4;
                        break;
                    case 12:
                        dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
                        i |= 4096;
                        c2 = 4;
                        break;
                    case 13:
                        localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, LocalDateTimeSerializer.INSTANCE, localDateTime2);
                        i |= 8192;
                        c2 = 4;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            punchTypeItem = punchTypeItem5;
            str = strDecodeStringElement5;
            j = jDecodeLongElement8;
            str2 = strDecodeStringElement8;
            j2 = jDecodeLongElement6;
            z = zDecodeBooleanElement2;
            j3 = jDecodeLongElement7;
            j4 = jDecodeLongElement9;
            j5 = jDecodeLongElement10;
            d = dDecodeDoubleElement2;
            localDateTime = localDateTime2;
            punchTypeItem2 = punchTypeItem6;
            str3 = strDecodeStringElement6;
            str4 = strDecodeStringElement7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new OnBreakContentModel(i, str3, str4, j, punchTypeItem, punchTypeItem2, str2, str, z, j3, j4, j2, j5, d, localDateTime, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, OnBreakContentModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        OnBreakContentModel.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
