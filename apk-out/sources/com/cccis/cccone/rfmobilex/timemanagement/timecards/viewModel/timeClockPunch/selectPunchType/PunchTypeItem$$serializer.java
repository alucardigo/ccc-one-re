package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SelectPunchTypeModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class PunchTypeItem$$serializer implements GeneratedSerializer<PunchTypeItem> {
    public static final PunchTypeItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PunchTypeItem$$serializer punchTypeItem$$serializer = new PunchTypeItem$$serializer();
        INSTANCE = punchTypeItem$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem", punchTypeItem$$serializer, 18);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("punchId", true);
        pluginGeneratedSerialDescriptor.addElement("categoryId", true);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("durationInSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("breakDurationInSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("selectedRepairOrders", true);
        pluginGeneratedSerialDescriptor.addElement("team", true);
        pluginGeneratedSerialDescriptor.addElement("isSelected", true);
        pluginGeneratedSerialDescriptor.addElement("isPaid", true);
        pluginGeneratedSerialDescriptor.addElement("isActive", true);
        pluginGeneratedSerialDescriptor.addElement("isVoided", true);
        pluginGeneratedSerialDescriptor.addElement("voidReason", true);
        pluginGeneratedSerialDescriptor.addElement("alerts", true);
        pluginGeneratedSerialDescriptor.addElement("punchInDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("punchOutDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("preDefinedPunchType", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PunchTypeItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = PunchTypeItem.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), StringSerializer.INSTANCE, lazyArr[4].getValue(), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), lazyArr[7].getValue(), BuiltinSerializersKt.getNullable(EligibleTeam$$serializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[13].getValue()), lazyArr[14].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[17].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final PunchTypeItem deserialize(Decoder decoder) {
        PunchType punchType;
        int i;
        Long l;
        PreDefinedPunchType preDefinedPunchType;
        String str;
        String str2;
        List list;
        Long l2;
        Long l3;
        PunchVoidReasonType punchVoidReasonType;
        String str3;
        boolean z;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        Long l4;
        EligibleTeam eligibleTeam;
        List list2;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = PunchTypeItem.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            punchType = (PunchType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, null);
            Long l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, LongSerializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            EligibleTeam eligibleTeam2 = (EligibleTeam) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, EligibleTeam$$serializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            PunchVoidReasonType punchVoidReasonType2 = (PunchVoidReasonType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            i = 262143;
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            preDefinedPunchType = (PreDefinedPunchType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), null);
            list = list3;
            z = zDecodeBooleanElement4;
            z2 = zDecodeBooleanElement2;
            z3 = zDecodeBooleanElement;
            l3 = l8;
            eligibleTeam = eligibleTeam2;
            z4 = zDecodeBooleanElement3;
            str2 = str5;
            list2 = list4;
            l = l5;
            str4 = strDecodeStringElement;
            punchVoidReasonType = punchVoidReasonType2;
            l4 = l6;
            l2 = l7;
            str3 = strDecodeStringElement2;
        } else {
            int i3 = 17;
            boolean z5 = true;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            boolean zDecodeBooleanElement7 = false;
            boolean zDecodeBooleanElement8 = false;
            int i4 = 7;
            Long l9 = null;
            PunchVoidReasonType punchVoidReasonType3 = null;
            PreDefinedPunchType preDefinedPunchType2 = null;
            String str6 = null;
            String str7 = null;
            EligibleTeam eligibleTeam3 = null;
            List list5 = null;
            Long l10 = null;
            List list6 = null;
            punchType = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            int i5 = 4;
            i = 0;
            Long l11 = null;
            Long l12 = null;
            while (z5) {
                int i6 = i3;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z5 = false;
                        l11 = l11;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        i3 = 17;
                        i5 = 4;
                        i4 = 7;
                        break;
                    case 0:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        l11 = l11;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l9 = l9;
                        i3 = 17;
                        i5 = 4;
                        i4 = 7;
                        break;
                    case 1:
                        l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l11);
                        i |= 2;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l9 = l9;
                        i3 = 17;
                        i5 = 4;
                        i4 = 7;
                        break;
                    case 2:
                        l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l9);
                        i |= 4;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        i5 = 4;
                        i4 = 7;
                        break;
                    case 3:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i |= 8;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        i4 = 7;
                        break;
                    case 4:
                        punchType = (PunchType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), punchType);
                        i |= 16;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        i4 = 7;
                        break;
                    case 5:
                        l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, l10);
                        i |= 32;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        i4 = 7;
                        break;
                    case 6:
                        l12 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, LongSerializer.INSTANCE, l12);
                        i |= 64;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        i4 = 7;
                        break;
                    case 7:
                        list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), list5);
                        i |= 128;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 8:
                        eligibleTeam3 = (EligibleTeam) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, EligibleTeam$$serializer.INSTANCE, eligibleTeam3);
                        i |= 256;
                        punchVoidReasonType3 = punchVoidReasonType3;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 9:
                        l11 = l11;
                        zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
                        i |= 512;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 10:
                        l11 = l11;
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
                        i |= 1024;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 11:
                        l11 = l11;
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i |= 2048;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 12:
                        l11 = l11;
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
                        i |= 4096;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 13:
                        l11 = l11;
                        punchVoidReasonType3 = (PunchVoidReasonType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), punchVoidReasonType3);
                        i |= 8192;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 14:
                        l11 = l11;
                        list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), list6);
                        i |= 16384;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 15:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str7);
                        i2 = 32768;
                        i |= i2;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 16:
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str6);
                        i2 = 65536;
                        i |= i2;
                        l11 = l11;
                        i3 = 17;
                        break;
                    case 17:
                        preDefinedPunchType2 = (PreDefinedPunchType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), preDefinedPunchType2);
                        i |= 131072;
                        i3 = i6;
                        l11 = l11;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            l = l11;
            preDefinedPunchType = preDefinedPunchType2;
            str = str6;
            str2 = str7;
            list = list5;
            l2 = l10;
            l3 = l12;
            punchVoidReasonType = punchVoidReasonType3;
            str3 = strDecodeStringElement3;
            z = zDecodeBooleanElement5;
            str4 = strDecodeStringElement4;
            z2 = zDecodeBooleanElement6;
            z3 = zDecodeBooleanElement7;
            z4 = zDecodeBooleanElement8;
            l4 = l9;
            eligibleTeam = eligibleTeam3;
            list2 = list6;
        }
        PunchType punchType2 = punchType;
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new PunchTypeItem(i, str4, l, l4, str3, punchType2, l2, l3, list, eligibleTeam, z3, z2, z4, z, punchVoidReasonType, list2, str2, str, preDefinedPunchType, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PunchTypeItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        PunchTypeItem.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
