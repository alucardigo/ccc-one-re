package com.cccis.cccone.domainObjects.rfcloud.repairOrder;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RepairOrderPartInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class RepairOrderPartInfo$$serializer implements GeneratedSerializer<RepairOrderPartInfo> {
    public static final RepairOrderPartInfo$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        RepairOrderPartInfo$$serializer repairOrderPartInfo$$serializer = new RepairOrderPartInfo$$serializer();
        INSTANCE = repairOrderPartInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo", repairOrderPartInfo$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("partNumber", false);
        pluginGeneratedSerialDescriptor.addElement("partDescription", false);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", false);
        pluginGeneratedSerialDescriptor.addElement("unitCost", false);
        pluginGeneratedSerialDescriptor.addElement("estimateUniqueSequenceNumber", false);
        pluginGeneratedSerialDescriptor.addElement("account", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderItemID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("receivedQuantity", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private RepairOrderPartInfo$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), Account$$serializer.INSTANCE, LongSerializer.INSTANCE, ShortSerializer.INSTANCE, ShortSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final RepairOrderPartInfo deserialize(Decoder decoder) {
        short sDecodeShortElement;
        short sDecodeShortElement2;
        String str;
        Account account;
        Integer num;
        int i;
        String str2;
        long j;
        double d;
        double d2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 7;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 2);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 3);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, null);
            Account account2 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Account$$serializer.INSTANCE, null);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 6);
            str = strDecodeStringElement;
            sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 7);
            sDecodeShortElement2 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 8);
            account = account2;
            num = num2;
            i = 511;
            j = jDecodeLongElement;
            d2 = dDecodeDoubleElement2;
            d = dDecodeDoubleElement;
            str2 = strDecodeStringElement2;
        } else {
            long jDecodeLongElement2 = 0;
            boolean z = true;
            short sDecodeShortElement3 = 0;
            Account account3 = null;
            String strDecodeStringElement3 = null;
            double dDecodeDoubleElement3 = 0.0d;
            double dDecodeDoubleElement4 = 0.0d;
            short sDecodeShortElement4 = 0;
            int i3 = 0;
            Integer num3 = null;
            String strDecodeStringElement4 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        i3 |= 1;
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 = 7;
                        break;
                    case 1:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i3 |= 2;
                        i2 = 7;
                        break;
                    case 2:
                        dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, num3);
                        i3 |= 16;
                        break;
                    case 5:
                        account3 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Account$$serializer.INSTANCE, account3);
                        i3 |= 32;
                        break;
                    case 6:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        sDecodeShortElement3 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, i2);
                        i3 |= 128;
                        break;
                    case 8:
                        sDecodeShortElement4 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 8);
                        i3 |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            sDecodeShortElement = sDecodeShortElement3;
            sDecodeShortElement2 = sDecodeShortElement4;
            str = strDecodeStringElement4;
            double d3 = dDecodeDoubleElement3;
            account = account3;
            num = num3;
            i = i3;
            str2 = strDecodeStringElement3;
            double d4 = dDecodeDoubleElement4;
            j = jDecodeLongElement2;
            d = d3;
            d2 = d4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new RepairOrderPartInfo(i, str, str2, d, d2, num, account, j, sDecodeShortElement, sDecodeShortElement2, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, RepairOrderPartInfo value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        RepairOrderPartInfo.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
