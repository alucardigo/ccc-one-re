package com.cccis.cccone.onecore.domainObjects.attachment;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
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
import sdk.pendo.io.models.SessionData;

/* JADX INFO: compiled from: AttachmentHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class AttachmentHeader$$serializer implements GeneratedSerializer<AttachmentHeader> {
    public static final AttachmentHeader$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        AttachmentHeader$$serializer attachmentHeader$$serializer = new AttachmentHeader$$serializer();
        INSTANCE = attachmentHeader$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader", attachmentHeader$$serializer, 23);
        pluginGeneratedSerialDescriptor.addElement("isSentExternally", true);
        pluginGeneratedSerialDescriptor.addElement("repairPhaseName", true);
        pluginGeneratedSerialDescriptor.addElement("label", true);
        pluginGeneratedSerialDescriptor.addElement("isVisibleCustomer", true);
        pluginGeneratedSerialDescriptor.addElement("classification", true);
        pluginGeneratedSerialDescriptor.addElement("tagType", true);
        pluginGeneratedSerialDescriptor.addElement("internalAttachmentTypeCode", true);
        pluginGeneratedSerialDescriptor.addElement("workFileID", true);
        pluginGeneratedSerialDescriptor.addElement(SessionData.INIT_METADATA, true);
        pluginGeneratedSerialDescriptor.addElement("attachmentSizeKB", true);
        pluginGeneratedSerialDescriptor.addElement("extension", true);
        pluginGeneratedSerialDescriptor.addElement("createDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("guid", false);
        pluginGeneratedSerialDescriptor.addElement("isPrimary", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceID", true);
        pluginGeneratedSerialDescriptor.addElement("notes", true);
        pluginGeneratedSerialDescriptor.addElement("description", true);
        pluginGeneratedSerialDescriptor.addElement("parts", true);
        pluginGeneratedSerialDescriptor.addElement("isPhoto", true);
        pluginGeneratedSerialDescriptor.addElement("isPdfDocument", true);
        pluginGeneratedSerialDescriptor.addElement("isDocumentAttachment", true);
        pluginGeneratedSerialDescriptor.addElement("originalFileName", true);
        pluginGeneratedSerialDescriptor.addElement("isDirty", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AttachmentHeader$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = AttachmentHeader.$childSerializers;
        return new KSerializer[]{BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[11].getValue()), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[17].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final AttachmentHeader deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        String str;
        int i;
        String str2;
        String str3;
        LocalDateTime localDateTime;
        String str4;
        String str5;
        String str6;
        AttachmentClassificationType attachmentClassificationType;
        AttachmentHeaderTagType attachmentHeaderTagType;
        List list;
        String str7;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str8;
        String str9;
        Integer num;
        boolean zDecodeBooleanElement2;
        Long l;
        Long l2;
        Boolean bool;
        int i2;
        AttachmentHeaderTagType attachmentHeaderTagType2;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = AttachmentHeader.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            AttachmentClassificationType attachmentClassificationType2 = (AttachmentClassificationType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            AttachmentHeaderTagType attachmentHeaderTagType3 = (AttachmentHeaderTagType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            Long l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, LongSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 12);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, BooleanSerializer.INSTANCE, null);
            Long l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LongSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            List list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), null);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
            list = list2;
            str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, StringSerializer.INSTANCE, null);
            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
            z3 = zDecodeBooleanElement6;
            str4 = str13;
            str8 = str14;
            num = num2;
            l2 = l3;
            str2 = str12;
            str7 = strDecodeStringElement;
            z2 = zDecodeBooleanElement5;
            str3 = str16;
            str6 = str15;
            l = l4;
            bool = bool2;
            localDateTime = localDateTime2;
            str5 = str11;
            attachmentHeaderTagType = attachmentHeaderTagType3;
            str = str10;
            i = 8388607;
            z4 = zDecodeBooleanElement4;
            z = zDecodeBooleanElement3;
            attachmentClassificationType = attachmentClassificationType2;
        } else {
            String str17 = null;
            int i4 = 0;
            boolean zDecodeBooleanElement7 = false;
            zDecodeBooleanElement = false;
            boolean zDecodeBooleanElement8 = false;
            boolean zDecodeBooleanElement9 = false;
            boolean zDecodeBooleanElement10 = false;
            boolean zDecodeBooleanElement11 = false;
            int i5 = 5;
            int i6 = 4;
            boolean z5 = true;
            List list3 = null;
            Long l5 = null;
            String str18 = null;
            String str19 = null;
            Long l6 = null;
            String str20 = null;
            String str21 = null;
            Boolean bool3 = null;
            LocalDateTime localDateTime3 = null;
            Integer num3 = null;
            String str22 = null;
            AttachmentHeaderTagType attachmentHeaderTagType4 = null;
            String strDecodeStringElement2 = null;
            String str23 = null;
            String str24 = null;
            AttachmentClassificationType attachmentClassificationType3 = null;
            while (z5) {
                AttachmentHeaderTagType attachmentHeaderTagType5 = attachmentHeaderTagType4;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z5 = false;
                        str18 = str18;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        l5 = l5;
                        list3 = list3;
                        i6 = 4;
                        i5 = 5;
                        break;
                    case 0:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                        i4 |= 1;
                        str18 = str18;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        l5 = l5;
                        list3 = list3;
                        i6 = 4;
                        i5 = 5;
                        break;
                    case 1:
                        str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str23);
                        i4 |= 2;
                        str18 = str18;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        l5 = l5;
                        list3 = list3;
                        i6 = 4;
                        i5 = 5;
                        break;
                    case 2:
                        list3 = list3;
                        l5 = l5;
                        attachmentHeaderTagType5 = attachmentHeaderTagType5;
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str24);
                        i4 |= 4;
                        attachmentClassificationType3 = attachmentClassificationType3;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        l5 = l5;
                        list3 = list3;
                        i6 = 4;
                        i5 = 5;
                        break;
                    case 3:
                        i2 = i6;
                        attachmentHeaderTagType2 = attachmentHeaderTagType5;
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i4 |= 8;
                        attachmentHeaderTagType4 = attachmentHeaderTagType2;
                        l5 = l5;
                        i5 = 5;
                        i6 = i2;
                        list3 = list3;
                        break;
                    case 4:
                        DeserializationStrategy deserializationStrategy = (DeserializationStrategy) lazyArr[i6].getValue();
                        int i7 = i6;
                        attachmentHeaderTagType2 = attachmentHeaderTagType5;
                        i2 = i7;
                        attachmentClassificationType3 = (AttachmentClassificationType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, deserializationStrategy, attachmentClassificationType3);
                        i4 |= 16;
                        attachmentHeaderTagType4 = attachmentHeaderTagType2;
                        l5 = l5;
                        i5 = 5;
                        i6 = i2;
                        list3 = list3;
                        break;
                    case 5:
                        list3 = list3;
                        DeserializationStrategy deserializationStrategy2 = (DeserializationStrategy) lazyArr[i5].getValue();
                        int i8 = i5;
                        attachmentHeaderTagType4 = (AttachmentHeaderTagType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i8, deserializationStrategy2, attachmentHeaderTagType5);
                        i4 |= 32;
                        i5 = i8;
                        l5 = l5;
                        list3 = list3;
                        break;
                    case 6:
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str20);
                        i4 |= 64;
                        list3 = list3;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        break;
                    case 7:
                        str20 = str20;
                        l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, LongSerializer.INSTANCE, l6);
                        i4 |= 128;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 8:
                        str20 = str20;
                        str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str22);
                        i4 |= 256;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 9:
                        str20 = str20;
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, num3);
                        i4 |= 512;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 10:
                        str20 = str20;
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str19);
                        i4 |= 1024;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 11:
                        str20 = str20;
                        localDateTime3 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), localDateTime3);
                        i4 |= 2048;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 12:
                        str20 = str20;
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 12);
                        i4 |= 4096;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 13:
                        str20 = str20;
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, BooleanSerializer.INSTANCE, bool3);
                        i4 |= 8192;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 14:
                        str20 = str20;
                        l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LongSerializer.INSTANCE, l5);
                        i4 |= 16384;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 15:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str18);
                        i3 = 32768;
                        i4 |= i3;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 16:
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str17);
                        i3 = 65536;
                        i4 |= i3;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 17:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), list3);
                        i3 = 131072;
                        i4 |= i3;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 18:
                        str20 = str20;
                        zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
                        i4 |= 262144;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 19:
                        str20 = str20;
                        zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
                        i4 |= 524288;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 20:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
                        i3 = 1048576;
                        i4 |= i3;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 21:
                        str20 = str20;
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, StringSerializer.INSTANCE, str21);
                        i4 |= 2097152;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        str20 = str20;
                        break;
                    case 22:
                        zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
                        i4 |= 4194304;
                        attachmentHeaderTagType4 = attachmentHeaderTagType5;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str23;
            i = i4;
            str2 = str20;
            str3 = str17;
            localDateTime = localDateTime3;
            str4 = str22;
            str5 = str24;
            str6 = str18;
            attachmentClassificationType = attachmentClassificationType3;
            attachmentHeaderTagType = attachmentHeaderTagType4;
            list = list3;
            str7 = strDecodeStringElement2;
            z = zDecodeBooleanElement8;
            z2 = zDecodeBooleanElement9;
            z3 = zDecodeBooleanElement10;
            z4 = zDecodeBooleanElement11;
            str8 = str19;
            str9 = str21;
            num = num3;
            zDecodeBooleanElement2 = zDecodeBooleanElement7;
            l = l5;
            l2 = l6;
            bool = bool3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new AttachmentHeader(i, z, str, str5, z4, attachmentClassificationType, attachmentHeaderTagType, str2, l2, str4, num, str8, localDateTime, str7, bool, l, str6, str3, list, z2, z3, zDecodeBooleanElement, str9, zDecodeBooleanElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, AttachmentHeader value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        AttachmentHeader.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
