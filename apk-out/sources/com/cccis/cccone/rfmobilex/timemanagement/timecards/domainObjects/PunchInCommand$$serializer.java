package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import java.util.List;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PunchInCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class PunchInCommand$$serializer implements GeneratedSerializer<PunchInCommand> {
    public static final PunchInCommand$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PunchInCommand$$serializer punchInCommand$$serializer = new PunchInCommand$$serializer();
        INSTANCE = punchInCommand$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand", punchInCommand$$serializer, 12);
        pluginGeneratedSerialDescriptor.addElement("timecardId", true);
        pluginGeneratedSerialDescriptor.addElement("workerId", true);
        pluginGeneratedSerialDescriptor.addElement("repairFacilityId", true);
        pluginGeneratedSerialDescriptor.addElement("punchInDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("timecardPunchTypeId", true);
        pluginGeneratedSerialDescriptor.addElement("categorySettingId", true);
        pluginGeneratedSerialDescriptor.addElement("timecardPunchSourceId", true);
        pluginGeneratedSerialDescriptor.addElement("teams", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrders", false);
        pluginGeneratedSerialDescriptor.addElement("notes", true);
        pluginGeneratedSerialDescriptor.addElement("latitude", true);
        pluginGeneratedSerialDescriptor.addElement("longitude", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PunchInCommand$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = PunchInCommand.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), lazyArr[7].getValue(), lazyArr[8].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final PunchInCommand deserialize(Decoder decoder) {
        List list;
        Integer num;
        String str;
        PunchType punchType;
        String str2;
        Double d;
        PunchSource punchSource;
        Long l;
        Integer num2;
        List list2;
        Double d2;
        int i;
        Long l2;
        int i2;
        Lazy[] lazyArr;
        Lazy[] lazyArr2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr3 = PunchInCommand.$childSerializers;
        Long l3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Long l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, IntSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            PunchType punchType2 = (PunchType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr3[4].getValue(), null);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, null);
            PunchSource punchSource2 = (PunchSource) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr3[6].getValue(), null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr3[7].getValue(), null);
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr3[8].getValue(), null);
            String str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            Double d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, DoubleSerializer.INSTANCE, null);
            str2 = strDecodeStringElement;
            num2 = num4;
            list = list3;
            punchType = punchType2;
            d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, null);
            d = d3;
            str = str3;
            i = 4095;
            l2 = l4;
            punchSource = punchSource2;
            l = l5;
            num = num3;
            list2 = list4;
        } else {
            Double d4 = null;
            List list5 = null;
            Long l6 = null;
            PunchType punchType3 = null;
            String strDecodeStringElement2 = null;
            int i3 = 7;
            int i4 = 6;
            int i5 = 8;
            int i6 = 4;
            boolean z = true;
            int i7 = 0;
            String str4 = null;
            List list6 = null;
            Double d5 = null;
            PunchSource punchSource3 = null;
            Integer num5 = null;
            Integer num6 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i7 = i7;
                        i6 = 4;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 0:
                        l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, l3);
                        i2 = i7 | 1;
                        i7 = i2;
                        lazyArr3 = lazyArr3;
                        i6 = 4;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 1:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, IntSerializer.INSTANCE, num6);
                        i2 = i7 | 2;
                        i7 = i2;
                        lazyArr3 = lazyArr3;
                        i6 = 4;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 2:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num5);
                        i2 = i7 | 4;
                        i7 = i2;
                        lazyArr3 = lazyArr3;
                        i6 = 4;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 3:
                        lazyArr = lazyArr3;
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i7 |= 8;
                        lazyArr3 = lazyArr;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 4:
                        lazyArr = lazyArr3;
                        punchType3 = (PunchType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), punchType3);
                        i7 |= 16;
                        lazyArr3 = lazyArr;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 5:
                        lazyArr = lazyArr3;
                        l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, l6);
                        i7 |= 32;
                        lazyArr3 = lazyArr;
                        i4 = 6;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 6:
                        Lazy[] lazyArr4 = lazyArr3;
                        punchSource3 = (PunchSource) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr4[i4].getValue(), punchSource3);
                        i7 |= 64;
                        lazyArr3 = lazyArr4;
                        i3 = 7;
                        i5 = 8;
                        break;
                    case 7:
                        Lazy[] lazyArr5 = lazyArr3;
                        list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr5[i3].getValue(), list5);
                        i7 |= 128;
                        lazyArr3 = lazyArr5;
                        i5 = 8;
                        break;
                    case 8:
                        lazyArr2 = lazyArr3;
                        list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr2[i5].getValue(), list6);
                        i7 |= 256;
                        lazyArr3 = lazyArr2;
                        break;
                    case 9:
                        lazyArr2 = lazyArr3;
                        str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str4);
                        i7 |= 512;
                        lazyArr3 = lazyArr2;
                        break;
                    case 10:
                        lazyArr2 = lazyArr3;
                        d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, DoubleSerializer.INSTANCE, d5);
                        i7 |= 1024;
                        lazyArr3 = lazyArr2;
                        break;
                    case 11:
                        d4 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, d4);
                        i7 |= 2048;
                        lazyArr3 = lazyArr3;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            int i8 = i7;
            PunchSource punchSource4 = punchSource3;
            list = list5;
            num = num6;
            str = str4;
            punchType = punchType3;
            str2 = strDecodeStringElement2;
            d = d5;
            punchSource = punchSource4;
            List list7 = list6;
            l = l6;
            num2 = num5;
            list2 = list7;
            d2 = d4;
            i = i8;
            l2 = l3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new PunchInCommand(i, l2, num, num2, str2, punchType, l, punchSource, list, list2, str, d, d2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PunchInCommand value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        PunchInCommand.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
