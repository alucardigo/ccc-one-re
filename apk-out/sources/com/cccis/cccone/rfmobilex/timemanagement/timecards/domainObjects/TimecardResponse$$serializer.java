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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TimecardResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TimecardResponse$$serializer implements GeneratedSerializer<TimecardResponse> {
    public static final TimecardResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TimecardResponse$$serializer timecardResponse$$serializer = new TimecardResponse$$serializer();
        INSTANCE = timecardResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse", timecardResponse$$serializer, 20);
        pluginGeneratedSerialDescriptor.addElement("timecardId", false);
        pluginGeneratedSerialDescriptor.addElement("workerId", false);
        pluginGeneratedSerialDescriptor.addElement("workerName", false);
        pluginGeneratedSerialDescriptor.addElement("workerWageType", false);
        pluginGeneratedSerialDescriptor.addElement("repairFacilityId", false);
        pluginGeneratedSerialDescriptor.addElement("clockInDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("clockOutDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("totalHours", true);
        pluginGeneratedSerialDescriptor.addElement("workedHours", true);
        pluginGeneratedSerialDescriptor.addElement("paidBreakHours", true);
        pluginGeneratedSerialDescriptor.addElement("unpaidBreakHours", true);
        pluginGeneratedSerialDescriptor.addElement("timecardPunchStatus", false);
        pluginGeneratedSerialDescriptor.addElement("timecardPayStatus", true);
        pluginGeneratedSerialDescriptor.addElement("createdDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("createdByUserId", false);
        pluginGeneratedSerialDescriptor.addElement("modifiedDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("modifiedByUserId", false);
        pluginGeneratedSerialDescriptor.addElement("isVoided", false);
        pluginGeneratedSerialDescriptor.addElement("timecardPunches", false);
        pluginGeneratedSerialDescriptor.addElement("alerts", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TimecardResponse$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TimecardResponse.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[3].getValue(), IntSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), lazyArr[11].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[12].getValue()), StringSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[18].getValue(), lazyArr[19].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TimecardResponse deserialize(Decoder decoder) {
        Double d;
        Double d2;
        int i;
        PunchStatus punchStatus;
        Double d3;
        boolean zDecodeBooleanElement;
        List list;
        Double d4;
        int i2;
        List list2;
        String str;
        String str2;
        String str3;
        int i3;
        String str4;
        int i4;
        int i5;
        String str5;
        WagePayType wagePayType;
        PayStatus payStatus;
        long j;
        int i6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TimecardResponse.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            WagePayType wagePayType2 = (WagePayType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            Double d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, DoubleSerializer.INSTANCE, null);
            Double d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, DoubleSerializer.INSTANCE, null);
            Double d7 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, DoubleSerializer.INSTANCE, null);
            Double d8 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, DoubleSerializer.INSTANCE, null);
            PunchStatus punchStatus2 = (PunchStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            PayStatus payStatus2 = (PayStatus) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 13);
            int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 14);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 15);
            int iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 16);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
            i5 = iDecodeIntElement4;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 18, (DeserializationStrategy) lazyArr[18].getValue(), null);
            list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), null);
            str = strDecodeStringElement;
            i3 = iDecodeIntElement3;
            str2 = strDecodeStringElement2;
            punchStatus = punchStatus2;
            str4 = strDecodeStringElement4;
            i2 = iDecodeIntElement;
            wagePayType = wagePayType2;
            d4 = d7;
            d = d5;
            i = 1048575;
            d3 = d8;
            str5 = str6;
            j = jDecodeLongElement;
            str3 = strDecodeStringElement3;
            payStatus = payStatus2;
            i4 = iDecodeIntElement2;
            d2 = d6;
        } else {
            int i7 = 19;
            boolean z = true;
            int iDecodeIntElement5 = 0;
            int i8 = 0;
            int iDecodeIntElement6 = 0;
            int iDecodeIntElement7 = 0;
            int iDecodeIntElement8 = 0;
            String str7 = null;
            Double d9 = null;
            Double d10 = null;
            List list3 = null;
            PayStatus payStatus3 = null;
            PunchStatus punchStatus3 = null;
            Double d11 = null;
            List list4 = null;
            Double d12 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            String strDecodeStringElement7 = null;
            long jDecodeLongElement2 = 0;
            boolean zDecodeBooleanElement2 = false;
            WagePayType wagePayType3 = null;
            String strDecodeStringElement8 = null;
            while (z) {
                int i9 = i7;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        iDecodeIntElement5 = iDecodeIntElement5;
                        z = false;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i8 |= 1;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 1:
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i8 |= 2;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 2:
                        strDecodeStringElement8 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i8 |= 4;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 3:
                        wagePayType3 = (WagePayType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), wagePayType3);
                        i8 |= 8;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 4:
                        iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
                        i8 |= 16;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 5:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
                        i8 |= 32;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 6:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str7);
                        i8 |= 64;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 7:
                        d9 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, DoubleSerializer.INSTANCE, d9);
                        i8 |= 128;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 8:
                        d10 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, DoubleSerializer.INSTANCE, d10);
                        i8 |= 256;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 9:
                        d12 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, DoubleSerializer.INSTANCE, d12);
                        i8 |= 512;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 10:
                        d11 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, DoubleSerializer.INSTANCE, d11);
                        i8 |= 1024;
                        list3 = list3;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 11:
                        iDecodeIntElement5 = iDecodeIntElement5;
                        punchStatus3 = (PunchStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), punchStatus3);
                        i8 |= 2048;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 12:
                        iDecodeIntElement5 = iDecodeIntElement5;
                        payStatus3 = (PayStatus) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), payStatus3);
                        i8 |= 4096;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 13:
                        iDecodeIntElement5 = iDecodeIntElement5;
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 13);
                        i8 |= 8192;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 14:
                        iDecodeIntElement5 = iDecodeIntElement5;
                        iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 14);
                        i8 |= 16384;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 15:
                        strDecodeStringElement7 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 15);
                        i6 = 32768;
                        i8 |= i6;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 16:
                        i8 |= 65536;
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 16);
                        i7 = 19;
                        break;
                    case 17:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
                        i6 = 131072;
                        i8 |= i6;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 18:
                        iDecodeIntElement5 = iDecodeIntElement5;
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 18, (DeserializationStrategy) lazyArr[18].getValue(), list4);
                        i8 |= 262144;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        i7 = 19;
                        break;
                    case 19:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), list3);
                        i8 |= 524288;
                        i7 = i9;
                        iDecodeIntElement5 = iDecodeIntElement5;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            List list5 = list3;
            d = d9;
            d2 = d10;
            i = i8;
            punchStatus = punchStatus3;
            d3 = d11;
            zDecodeBooleanElement = zDecodeBooleanElement2;
            list = list4;
            d4 = d12;
            i2 = iDecodeIntElement6;
            list2 = list5;
            str = strDecodeStringElement8;
            str2 = strDecodeStringElement5;
            str3 = strDecodeStringElement6;
            i3 = iDecodeIntElement7;
            str4 = strDecodeStringElement7;
            i4 = iDecodeIntElement8;
            i5 = iDecodeIntElement5;
            str5 = str7;
            wagePayType = wagePayType3;
            payStatus = payStatus3;
            j = jDecodeLongElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TimecardResponse(i, j, i2, str, wagePayType, i4, str2, str5, d, d2, d4, d3, punchStatus, payStatus, str3, i3, str4, i5, zDecodeBooleanElement, list, list2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TimecardResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TimecardResponse.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
