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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TimecardPunch$$serializer implements GeneratedSerializer<TimecardPunch> {
    public static final TimecardPunch$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TimecardPunch$$serializer timecardPunch$$serializer = new TimecardPunch$$serializer();
        INSTANCE = timecardPunch$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch", timecardPunch$$serializer, 24);
        pluginGeneratedSerialDescriptor.addElement("timecardPunchId", false);
        pluginGeneratedSerialDescriptor.addElement("punchInDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("punchOutDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("durationSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("breakAllowedDurationSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("hours", true);
        pluginGeneratedSerialDescriptor.addElement("timecardPunchType", false);
        pluginGeneratedSerialDescriptor.addElement("allocatedToSettingId", true);
        pluginGeneratedSerialDescriptor.addElement("allocatedToSettingName", true);
        pluginGeneratedSerialDescriptor.addElement("timecardPunchSource", false);
        pluginGeneratedSerialDescriptor.addElement("paidType", false);
        pluginGeneratedSerialDescriptor.addElement("punchInNote", true);
        pluginGeneratedSerialDescriptor.addElement("punchOutNote", true);
        pluginGeneratedSerialDescriptor.addElement("managerNote", true);
        pluginGeneratedSerialDescriptor.addElement("alerts", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrders", false);
        pluginGeneratedSerialDescriptor.addElement("teams", false);
        pluginGeneratedSerialDescriptor.addElement("createdDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("createdByUserId", false);
        pluginGeneratedSerialDescriptor.addElement("modifiedDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("modifiedByUserId", false);
        pluginGeneratedSerialDescriptor.addElement("isRevised", false);
        pluginGeneratedSerialDescriptor.addElement("isVoided", false);
        pluginGeneratedSerialDescriptor.addElement("voidReason", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TimecardPunch$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TimecardPunch.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), lazyArr[6].getValue(), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[9].getValue(), lazyArr[10].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[14].getValue(), lazyArr[15].getValue(), lazyArr[16].getValue(), StringSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[23].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TimecardPunch deserialize(Decoder decoder) {
        Long l;
        String str;
        Long l2;
        Double d;
        List list;
        List list2;
        PunchVoidReasonType punchVoidReasonType;
        String str2;
        boolean z;
        String str3;
        int i;
        String str4;
        int i2;
        boolean z2;
        String str5;
        PayStatus payStatus;
        String str6;
        String str7;
        PunchType punchType;
        PunchSource punchSource;
        String str8;
        long j;
        int i3;
        List list3;
        Long l3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TimecardPunch.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            Long l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, null);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            Double d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, DoubleSerializer.INSTANCE, null);
            PunchType punchType2 = (PunchType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, LongSerializer.INSTANCE, null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            PunchSource punchSource2 = (PunchSource) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            PayStatus payStatus2 = (PayStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            List list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            List list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 17);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 18);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 19);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 20);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 21);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
            str4 = strDecodeStringElement3;
            punchVoidReasonType = (PunchVoidReasonType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 23, (DeserializationStrategy) lazyArr[23].getValue(), null);
            i = iDecodeIntElement;
            str3 = strDecodeStringElement2;
            i2 = iDecodeIntElement2;
            list3 = list5;
            list2 = list4;
            z2 = zDecodeBooleanElement;
            l = l4;
            z = zDecodeBooleanElement2;
            punchSource = punchSource2;
            punchType = punchType2;
            l3 = l6;
            d = d2;
            str = str11;
            list = list6;
            str5 = str9;
            i3 = 16777215;
            l2 = l5;
            j = jDecodeLongElement;
            str2 = str13;
            str6 = str12;
            payStatus = payStatus2;
            str7 = str10;
            str8 = strDecodeStringElement;
        } else {
            int i6 = 0;
            PunchVoidReasonType punchVoidReasonType2 = null;
            int i7 = 23;
            boolean z3 = true;
            boolean zDecodeBooleanElement3 = false;
            int iDecodeIntElement3 = 0;
            int iDecodeIntElement4 = 0;
            int i8 = 9;
            int i9 = 6;
            int i10 = 10;
            String str14 = null;
            PayStatus payStatus3 = null;
            Long l7 = null;
            String str15 = null;
            String str16 = null;
            PunchType punchType3 = null;
            Long l8 = null;
            PunchSource punchSource3 = null;
            Double d3 = null;
            l = null;
            String strDecodeStringElement4 = null;
            String str17 = null;
            String str18 = null;
            List list7 = null;
            List list8 = null;
            List list9 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            long jDecodeLongElement2 = 0;
            boolean zDecodeBooleanElement4 = false;
            while (z3) {
                int i11 = i7;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i6 |= 1;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 1:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i6 |= 2;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 2:
                        str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str14);
                        i6 |= 4;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 3:
                        l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, l);
                        i6 |= 8;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 4:
                        l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l8);
                        i6 |= 16;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 5:
                        d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, DoubleSerializer.INSTANCE, d3);
                        i6 |= 32;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i9 = 6;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 6:
                        punchType3 = (PunchType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), punchType3);
                        i6 |= 64;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 7:
                        l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, LongSerializer.INSTANCE, l7);
                        i6 |= 128;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 8:
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str16);
                        i6 |= 256;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i8 = 9;
                        i10 = 10;
                        break;
                    case 9:
                        punchSource3 = (PunchSource) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), punchSource3);
                        i6 |= 512;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        i10 = 10;
                        break;
                    case 10:
                        payStatus3 = (PayStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), payStatus3);
                        i6 |= 1024;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 11:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str15);
                        i6 |= 2048;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 12:
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str17);
                        i6 |= 4096;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        str18 = str18;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 13:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str18);
                        i6 |= 8192;
                        list7 = list7;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 14:
                        list7 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), list7);
                        i6 |= 16384;
                        list8 = list8;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 15:
                        list8 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), list8);
                        i6 |= 32768;
                        list9 = list9;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 16:
                        list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), list9);
                        i6 |= 65536;
                        punchVoidReasonType2 = punchVoidReasonType2;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 17:
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 17);
                        i6 |= 131072;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 18:
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 18);
                        i6 |= 262144;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i7 = 23;
                        break;
                    case 19:
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        i4 = i11;
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 19);
                        i6 |= 524288;
                        i7 = i4;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        break;
                    case 20:
                        i4 = i11;
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 20);
                        i5 = 1048576;
                        i6 |= i5;
                        i7 = i4;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        break;
                    case 21:
                        i6 |= 2097152;
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 21);
                        i7 = i11;
                        break;
                    case 22:
                        i4 = i11;
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
                        i5 = 4194304;
                        i6 |= i5;
                        i7 = i4;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        break;
                    case 23:
                        i4 = i11;
                        punchVoidReasonType2 = (PunchVoidReasonType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i11].getValue(), punchVoidReasonType2);
                        i5 = 8388608;
                        i6 |= i5;
                        i7 = i4;
                        zDecodeBooleanElement3 = zDecodeBooleanElement3;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str15;
            l2 = l8;
            d = d3;
            list = list9;
            list2 = list7;
            punchVoidReasonType = punchVoidReasonType2;
            str2 = str18;
            z = zDecodeBooleanElement4;
            str3 = strDecodeStringElement5;
            i = iDecodeIntElement3;
            str4 = strDecodeStringElement6;
            i2 = iDecodeIntElement4;
            z2 = zDecodeBooleanElement3;
            str5 = str14;
            payStatus = payStatus3;
            str6 = str17;
            str7 = str16;
            punchType = punchType3;
            punchSource = punchSource3;
            str8 = strDecodeStringElement4;
            j = jDecodeLongElement2;
            i3 = i6;
            list3 = list8;
            l3 = l7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TimecardPunch(i3, j, str8, str5, l, l2, d, punchType, l3, str7, punchSource, payStatus, str, str6, str2, list2, list3, list, str3, i, str4, i2, z2, z, punchVoidReasonType, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TimecardPunch value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TimecardPunch.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
