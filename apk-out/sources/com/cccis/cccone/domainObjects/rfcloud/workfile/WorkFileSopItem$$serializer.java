package com.cccis.cccone.domainObjects.rfcloud.workfile;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkFileSopItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class WorkFileSopItem$$serializer implements GeneratedSerializer<WorkFileSopItem> {
    public static final WorkFileSopItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WorkFileSopItem$$serializer workFileSopItem$$serializer = new WorkFileSopItem$$serializer();
        INSTANCE = workFileSopItem$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem", workFileSopItem$$serializer, 22);
        pluginGeneratedSerialDescriptor.addElement("workfileID", false);
        pluginGeneratedSerialDescriptor.addElement("sopItemID", false);
        pluginGeneratedSerialDescriptor.addElement("sopID", false);
        pluginGeneratedSerialDescriptor.addElement("sopPhaseID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderSopItemID", false);
        pluginGeneratedSerialDescriptor.addElement("sopItemName", false);
        pluginGeneratedSerialDescriptor.addElement("sopItemName2", true);
        pluginGeneratedSerialDescriptor.addElement("sopItemDescription", true);
        pluginGeneratedSerialDescriptor.addElement("sopItemDescription2", true);
        pluginGeneratedSerialDescriptor.addElement("sopItemType", false);
        pluginGeneratedSerialDescriptor.addElement("sopItemStatus", false);
        pluginGeneratedSerialDescriptor.addElement("sequence", false);
        pluginGeneratedSerialDescriptor.addElement("trainingUrl", true);
        pluginGeneratedSerialDescriptor.addElement("requiredRoleID", true);
        pluginGeneratedSerialDescriptor.addElement("isMandatory", true);
        pluginGeneratedSerialDescriptor.addElement("createdDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("modifiedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderSopItemCreatedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("createdByUserDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("createdByUserID", true);
        pluginGeneratedSerialDescriptor.addElement("sopItemTriggerType", false);
        pluginGeneratedSerialDescriptor.addElement("historyItems", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private WorkFileSopItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = WorkFileSopItem.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, LongSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[9].getValue(), lazyArr[10].getValue(), IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BooleanSerializer.INSTANCE, LocalDateTimeSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), lazyArr[20].getValue(), lazyArr[21].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WorkFileSopItem deserialize(Decoder decoder) {
        String str;
        SopItemType sopItemType;
        LocalDateTime localDateTime;
        LocalDateTime localDateTime2;
        String str2;
        String str3;
        WorkFileSopItemStatusType workFileSopItemStatusType;
        String str4;
        String str5;
        LocalDateTime localDateTime3;
        int i;
        List list;
        int i2;
        String str6;
        Integer num;
        int i3;
        long j;
        int i4;
        long j2;
        boolean z;
        SopItemTriggerType sopItemTriggerType;
        Integer num2;
        int i5;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = WorkFileSopItem.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 2);
            int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 3);
            long jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 4);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            SopItemType sopItemType2 = (SopItemType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            WorkFileSopItemStatusType workFileSopItemStatusType2 = (WorkFileSopItemStatusType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            int iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 11);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, IntSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
            LocalDateTime localDateTime4 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, LocalDateTimeSerializer.INSTANCE, null);
            LocalDateTime localDateTime5 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, LocalDateTimeSerializer.INSTANCE, null);
            LocalDateTime localDateTime6 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LocalDateTimeSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, StringSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, IntSerializer.INSTANCE, null);
            localDateTime = localDateTime6;
            localDateTime2 = localDateTime5;
            sopItemTriggerType = (SopItemTriggerType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 20, (DeserializationStrategy) lazyArr[20].getValue(), null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), null);
            localDateTime3 = localDateTime4;
            str3 = str10;
            str = str11;
            num = num4;
            str4 = str9;
            j = jDecodeLongElement2;
            z = zDecodeBooleanElement;
            num2 = num3;
            i3 = iDecodeIntElement;
            sopItemType = sopItemType2;
            i = iDecodeIntElement2;
            str5 = str8;
            str2 = str7;
            j2 = jDecodeLongElement;
            workFileSopItemStatusType = workFileSopItemStatusType2;
            i5 = 4194303;
            i4 = iDecodeIntElement4;
            i2 = iDecodeIntElement3;
            str6 = strDecodeStringElement;
        } else {
            int i8 = 0;
            int i9 = 21;
            int iDecodeIntElement5 = 0;
            int iDecodeIntElement6 = 0;
            int iDecodeIntElement7 = 0;
            int i10 = 10;
            int i11 = 9;
            boolean z2 = true;
            List list2 = null;
            SopItemType sopItemType3 = null;
            LocalDateTime localDateTime7 = null;
            LocalDateTime localDateTime8 = null;
            String str12 = null;
            Integer num5 = null;
            String str13 = null;
            WorkFileSopItemStatusType workFileSopItemStatusType3 = null;
            String str14 = null;
            String str15 = null;
            LocalDateTime localDateTime9 = null;
            String strDecodeStringElement2 = null;
            String str16 = null;
            Integer num6 = null;
            SopItemTriggerType sopItemTriggerType2 = null;
            long jDecodeLongElement3 = 0;
            long jDecodeLongElement4 = 0;
            boolean zDecodeBooleanElement2 = false;
            int iDecodeIntElement8 = 0;
            while (z2) {
                int i12 = i9;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        list2 = list2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 0:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i8 |= 1;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 1:
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i8 |= 2;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 2:
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 2);
                        i8 |= 4;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 3:
                        iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 3);
                        i8 |= 8;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 4:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 4);
                        i8 |= 16;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 5:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
                        i8 |= 32;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 6:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str12);
                        i8 |= 64;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 7:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str15);
                        i8 |= 128;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 8:
                        str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str14);
                        i8 |= 256;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i11 = 9;
                        i10 = 10;
                        break;
                    case 9:
                        sopItemType3 = (SopItemType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), sopItemType3);
                        i8 |= 512;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        i10 = 10;
                        break;
                    case 10:
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        workFileSopItemStatusType3 = (WorkFileSopItemStatusType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), workFileSopItemStatusType3);
                        i8 |= 1024;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 11:
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 11);
                        i8 |= 2048;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 12:
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str13);
                        i8 |= 4096;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 13:
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, IntSerializer.INSTANCE, num5);
                        i8 |= 8192;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 14:
                        i8 |= 16384;
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
                        list2 = list2;
                        i9 = 21;
                        break;
                    case 15:
                        localDateTime9 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, LocalDateTimeSerializer.INSTANCE, localDateTime9);
                        i6 = 32768;
                        i8 |= i6;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 16:
                        localDateTime8 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, LocalDateTimeSerializer.INSTANCE, localDateTime8);
                        i6 = 65536;
                        i8 |= i6;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 17:
                        localDateTime7 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LocalDateTimeSerializer.INSTANCE, localDateTime7);
                        i6 = 131072;
                        i8 |= i6;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 18:
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, StringSerializer.INSTANCE, str16);
                        i7 = 262144;
                        i8 |= i7;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 19:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, IntSerializer.INSTANCE, num6);
                        i8 |= 524288;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        sopItemTriggerType2 = sopItemTriggerType2;
                        i9 = 21;
                        break;
                    case 20:
                        sopItemTriggerType2 = (SopItemTriggerType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 20, (DeserializationStrategy) lazyArr[20].getValue(), sopItemTriggerType2);
                        i7 = 1048576;
                        i8 |= i7;
                        list2 = list2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i9 = 21;
                        break;
                    case 21:
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i12, (DeserializationStrategy) lazyArr[i12].getValue(), list2);
                        i8 |= 2097152;
                        i9 = i12;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str16;
            sopItemType = sopItemType3;
            localDateTime = localDateTime7;
            localDateTime2 = localDateTime8;
            str2 = str12;
            str3 = str13;
            workFileSopItemStatusType = workFileSopItemStatusType3;
            str4 = str14;
            str5 = str15;
            localDateTime3 = localDateTime9;
            i = iDecodeIntElement5;
            list = list2;
            i2 = iDecodeIntElement8;
            str6 = strDecodeStringElement2;
            num = num6;
            i3 = iDecodeIntElement6;
            j = jDecodeLongElement3;
            i4 = iDecodeIntElement7;
            j2 = jDecodeLongElement4;
            z = zDecodeBooleanElement2;
            sopItemTriggerType = sopItemTriggerType2;
            num2 = num5;
            i5 = i8;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WorkFileSopItem(i5, j2, i3, i, i2, j, str6, str2, str5, str4, sopItemType, workFileSopItemStatusType, i4, str3, num2, z, localDateTime3, localDateTime2, localDateTime, str, num, sopItemTriggerType, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WorkFileSopItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WorkFileSopItem.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
