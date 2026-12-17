package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo$$serializer;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RepairOrderPartItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class RepairOrderPartItemModel$$serializer implements GeneratedSerializer<RepairOrderPartItemModel> {
    public static final RepairOrderPartItemModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        RepairOrderPartItemModel$$serializer repairOrderPartItemModel$$serializer = new RepairOrderPartItemModel$$serializer();
        INSTANCE = repairOrderPartItemModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel", repairOrderPartItemModel$$serializer, 16);
        pluginGeneratedSerialDescriptor.addElement("roPartInfo", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderItemID", true);
        pluginGeneratedSerialDescriptor.addElement("lineNumber", true);
        pluginGeneratedSerialDescriptor.addElement("partNumber", false);
        pluginGeneratedSerialDescriptor.addElement("partDescription", false);
        pluginGeneratedSerialDescriptor.addElement("account", false);
        pluginGeneratedSerialDescriptor.addElement("receiveQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", false);
        pluginGeneratedSerialDescriptor.addElement("unitCost", false);
        pluginGeneratedSerialDescriptor.addElement("extendedCost", false);
        pluginGeneratedSerialDescriptor.addElement("marginCost", false);
        pluginGeneratedSerialDescriptor.addElement("vendorDiscountPercentage", false);
        pluginGeneratedSerialDescriptor.addElement("isFlagged", true);
        pluginGeneratedSerialDescriptor.addElement("isError", true);
        pluginGeneratedSerialDescriptor.addElement("isReceived", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private RepairOrderPartItemModel$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{RepairOrderPartInfo$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, Account$$serializer.INSTANCE, ShortSerializer.INSTANCE, ShortSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final RepairOrderPartItemModel deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        RepairOrderPartInfo repairOrderPartInfo;
        int i;
        String str;
        short s;
        Long l;
        Account account;
        Integer num;
        String str2;
        boolean z;
        boolean z2;
        short s2;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 11;
        int i3 = 10;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            RepairOrderPartInfo repairOrderPartInfo2 = (RepairOrderPartInfo) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, RepairOrderPartInfo$$serializer.INSTANCE, null);
            Long l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 4);
            Account account2 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Account$$serializer.INSTANCE, null);
            short sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 6);
            short sDecodeShortElement2 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 7);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
            double dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            z = zDecodeBooleanElement2;
            d5 = dDecodeDoubleElement3;
            s2 = sDecodeShortElement2;
            s = sDecodeShortElement;
            z2 = zDecodeBooleanElement3;
            d = dDecodeDoubleElement;
            i = 65535;
            d2 = dDecodeDoubleElement2;
            d3 = dDecodeDoubleElement4;
            d4 = dDecodeDoubleElement5;
            str = strDecodeStringElement;
            repairOrderPartInfo = repairOrderPartInfo2;
            num = num2;
            l = l2;
            account = account2;
            str2 = strDecodeStringElement2;
        } else {
            int i4 = 15;
            int i5 = 0;
            boolean zDecodeBooleanElement4 = false;
            short sDecodeShortElement3 = 0;
            short sDecodeShortElement4 = 0;
            boolean zDecodeBooleanElement5 = false;
            boolean z3 = true;
            Account account3 = null;
            Integer num3 = null;
            String strDecodeStringElement3 = null;
            RepairOrderPartInfo repairOrderPartInfo3 = null;
            double dDecodeDoubleElement6 = 0.0d;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            double dDecodeDoubleElement9 = 0.0d;
            double dDecodeDoubleElement10 = 0.0d;
            boolean zDecodeBooleanElement6 = false;
            Long l3 = null;
            String strDecodeStringElement4 = null;
            while (z3) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i2 = 11;
                        i3 = 10;
                        break;
                    case 0:
                        repairOrderPartInfo3 = (RepairOrderPartInfo) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, RepairOrderPartInfo$$serializer.INSTANCE, repairOrderPartInfo3);
                        i5 |= 1;
                        i4 = 15;
                        i2 = 11;
                        i3 = 10;
                        break;
                    case 1:
                        l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l3);
                        i5 |= 2;
                        i4 = 15;
                        i2 = 11;
                        break;
                    case 2:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num3);
                        i5 |= 4;
                        i4 = 15;
                        i2 = 11;
                        break;
                    case 3:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i5 |= 8;
                        i4 = 15;
                        break;
                    case 4:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 4);
                        i5 |= 16;
                        i4 = 15;
                        break;
                    case 5:
                        account3 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Account$$serializer.INSTANCE, account3);
                        i5 |= 32;
                        i4 = 15;
                        break;
                    case 6:
                        sDecodeShortElement4 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 6);
                        i5 |= 64;
                        i4 = 15;
                        break;
                    case 7:
                        sDecodeShortElement3 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 7);
                        i5 |= 128;
                        i4 = 15;
                        break;
                    case 8:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i5 |= 256;
                        i4 = 15;
                        break;
                    case 9:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
                        i5 |= 512;
                        i4 = 15;
                        break;
                    case 10:
                        dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, i3);
                        i5 |= 1024;
                        i4 = 15;
                        break;
                    case 11:
                        dDecodeDoubleElement9 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, i2);
                        i5 |= 2048;
                        i4 = 15;
                        break;
                    case 12:
                        dDecodeDoubleElement10 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
                        i5 |= 4096;
                        i4 = 15;
                        break;
                    case 13:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
                        i5 |= 8192;
                        i4 = 15;
                        break;
                    case 14:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
                        i5 |= 16384;
                        break;
                    case 15:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i5 |= 32768;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            zDecodeBooleanElement = zDecodeBooleanElement6;
            repairOrderPartInfo = repairOrderPartInfo3;
            i = i5;
            str = strDecodeStringElement4;
            s = sDecodeShortElement4;
            l = l3;
            short s3 = sDecodeShortElement3;
            account = account3;
            String str3 = strDecodeStringElement3;
            num = num3;
            boolean z4 = zDecodeBooleanElement4;
            str2 = str3;
            double d6 = dDecodeDoubleElement10;
            z = z4;
            z2 = zDecodeBooleanElement5;
            double d7 = dDecodeDoubleElement6;
            s2 = s3;
            d = dDecodeDoubleElement7;
            d2 = dDecodeDoubleElement8;
            d3 = dDecodeDoubleElement9;
            d4 = d6;
            d5 = d7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new RepairOrderPartItemModel(i, repairOrderPartInfo, l, num, str, str2, account, s, s2, d, d2, d5, d3, d4, z, z2, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, RepairOrderPartItemModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        RepairOrderPartItemModel.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
