package com.cccis.cccone.domainObjects.rfcloud.vendor;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Vendor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/vendor/Vendor.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Vendor$$serializer implements GeneratedSerializer<Vendor> {
    public static final Vendor$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Vendor$$serializer vendor$$serializer = new Vendor$$serializer();
        INSTANCE = vendor$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor", vendor$$serializer, 36);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("webAddress", false);
        pluginGeneratedSerialDescriptor.addElement(HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, false);
        pluginGeneratedSerialDescriptor.addElement("accountNumber", false);
        pluginGeneratedSerialDescriptor.addElement("paymentTermDays", false);
        pluginGeneratedSerialDescriptor.addElement("averageDeliveryDays", false);
        pluginGeneratedSerialDescriptor.addElement("discountPercent", false);
        pluginGeneratedSerialDescriptor.addElement("rebatePercent", false);
        pluginGeneratedSerialDescriptor.addElement("purchaseOrderFooter", false);
        pluginGeneratedSerialDescriptor.addElement("restockChargePercent", false);
        pluginGeneratedSerialDescriptor.addElement("restockFlatFee", false);
        pluginGeneratedSerialDescriptor.addElement("defaultInvoicePaymentType", false);
        pluginGeneratedSerialDescriptor.addElement("isPartOrSubletVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isPartVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isSubletVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isRentalVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isTowVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isOtherVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isFaxNotified", false);
        pluginGeneratedSerialDescriptor.addElement("isPreferredVendor", false);
        pluginGeneratedSerialDescriptor.addElement("isPrimaryDealer", false);
        pluginGeneratedSerialDescriptor.addElement("isElectronicOemVendor", false);
        pluginGeneratedSerialDescriptor.addElement("notificationFaxNumber", false);
        pluginGeneratedSerialDescriptor.addElement("notificationFaxExtension", false);
        pluginGeneratedSerialDescriptor.addElement("isEmailNotified", false);
        pluginGeneratedSerialDescriptor.addElement("notificationEmail", false);
        pluginGeneratedSerialDescriptor.addElement("notificationEmail2", false);
        pluginGeneratedSerialDescriptor.addElement("notificationEmail3", false);
        pluginGeneratedSerialDescriptor.addElement("notes", false);
        pluginGeneratedSerialDescriptor.addElement("allowElectronicOrdering", false);
        pluginGeneratedSerialDescriptor.addElement("masterVendorLocationName", false);
        pluginGeneratedSerialDescriptor.addElement("masterVendorID", false);
        pluginGeneratedSerialDescriptor.addElement("masterVendorLocationID", false);
        pluginGeneratedSerialDescriptor.addElement("repairerID", false);
        pluginGeneratedSerialDescriptor.addElement("isPreferredOemConfigured", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Vendor$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE, IntSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, Vendor.$childSerializers[12].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), IntSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Vendor deserialize(Decoder decoder) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        boolean z2;
        int i;
        String str7;
        String str8;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        double d;
        boolean z6;
        boolean z7;
        long j;
        int i3;
        Integer num;
        Integer num2;
        String str9;
        boolean z8;
        int iDecodeIntElement;
        boolean zDecodeBooleanElement;
        InvoicePaymentType invoicePaymentType;
        int i4;
        boolean z9;
        boolean z10;
        double d2;
        String str10;
        boolean z11;
        boolean z12;
        double d3;
        double d4;
        String str11;
        String str12;
        int i5;
        int i6;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = Vendor.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
            int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 6);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 7);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
            InvoicePaymentType invoicePaymentType2 = (InvoicePaymentType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
            boolean zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
            boolean zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
            boolean zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 21);
            boolean zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 23, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 24, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 25);
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 26, StringSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 27, StringSerializer.INSTANCE, null);
            String str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 28, StringSerializer.INSTANCE, null);
            String str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 29, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 30);
            String str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 31, StringSerializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 32, IntSerializer.INSTANCE, null);
            num = num3;
            num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 33, IntSerializer.INSTANCE, null);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 34);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 35);
            i2 = iDecodeIntElement3;
            str6 = str20;
            str2 = str21;
            z12 = zDecodeBooleanElement13;
            str9 = str22;
            str10 = str23;
            z8 = zDecodeBooleanElement10;
            str5 = str17;
            z = zDecodeBooleanElement11;
            z2 = zDecodeBooleanElement12;
            str4 = str18;
            z4 = zDecodeBooleanElement7;
            z6 = zDecodeBooleanElement5;
            z9 = zDecodeBooleanElement8;
            z7 = zDecodeBooleanElement4;
            str8 = str14;
            i = iDecodeIntElement2;
            str = str15;
            z3 = zDecodeBooleanElement6;
            z10 = zDecodeBooleanElement2;
            z5 = zDecodeBooleanElement3;
            j = jDecodeLongElement;
            i4 = -1;
            str11 = str16;
            str3 = str19;
            i3 = 15;
            z11 = zDecodeBooleanElement9;
            d = dDecodeDoubleElement;
            str7 = strDecodeStringElement;
            d3 = dDecodeDoubleElement2;
            d2 = dDecodeDoubleElement3;
            d4 = dDecodeDoubleElement4;
            str12 = str13;
            invoicePaymentType = invoicePaymentType2;
        } else {
            int i9 = 0;
            Integer num4 = null;
            boolean zDecodeBooleanElement14 = false;
            int iDecodeIntElement4 = 0;
            boolean zDecodeBooleanElement15 = false;
            int iDecodeIntElement5 = 0;
            boolean zDecodeBooleanElement16 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean zDecodeBooleanElement17 = false;
            boolean zDecodeBooleanElement18 = false;
            int iDecodeIntElement6 = 0;
            boolean zDecodeBooleanElement19 = false;
            boolean zDecodeBooleanElement20 = false;
            int i10 = 0;
            String str24 = null;
            InvoicePaymentType invoicePaymentType3 = null;
            String str25 = null;
            Integer num5 = null;
            String str26 = null;
            String str27 = null;
            String str28 = null;
            String str29 = null;
            String str30 = null;
            String str31 = null;
            String str32 = null;
            String strDecodeStringElement2 = null;
            String str33 = null;
            boolean z15 = true;
            long jDecodeLongElement2 = 0;
            double dDecodeDoubleElement5 = 0.0d;
            double dDecodeDoubleElement6 = 0.0d;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            boolean zDecodeBooleanElement21 = false;
            boolean zDecodeBooleanElement22 = false;
            boolean zDecodeBooleanElement23 = false;
            boolean zDecodeBooleanElement24 = false;
            String str34 = null;
            while (z15) {
                String str35 = str34;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        str24 = str24;
                        str35 = str35;
                        Unit unit = Unit.INSTANCE;
                        z15 = false;
                        str33 = str33;
                        invoicePaymentType3 = invoicePaymentType3;
                        i5 = i9;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i5 = i9 | 1;
                        Unit unit2 = Unit.INSTANCE;
                        str33 = str33;
                        invoicePaymentType3 = invoicePaymentType3;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 1:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        Unit unit3 = Unit.INSTANCE;
                        i5 = i9 | 2;
                        str33 = str33;
                        invoicePaymentType3 = invoicePaymentType3;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 2:
                        str35 = str35;
                        String str36 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str33);
                        Unit unit4 = Unit.INSTANCE;
                        str33 = str36;
                        i5 = i9 | 4;
                        invoicePaymentType3 = invoicePaymentType3;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 3:
                        str24 = str24;
                        String str37 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str35);
                        Unit unit5 = Unit.INSTANCE;
                        str35 = str37;
                        i5 = i9 | 8;
                        invoicePaymentType3 = invoicePaymentType3;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 4:
                        String str38 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str25);
                        Unit unit6 = Unit.INSTANCE;
                        i5 = i9 | 16;
                        str33 = str33;
                        str35 = str35;
                        str25 = str38;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 5:
                        str25 = str25;
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                        i6 = i9 | 32;
                        Unit unit7 = Unit.INSTANCE;
                        i5 = i6;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 6:
                        str25 = str25;
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 6);
                        i6 = i9 | 64;
                        Unit unit8 = Unit.INSTANCE;
                        i5 = i6;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 7:
                        str25 = str25;
                        dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 7);
                        i6 = i9 | 128;
                        Unit unit9 = Unit.INSTANCE;
                        i5 = i6;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 8:
                        str25 = str25;
                        dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i6 = i9 | 256;
                        Unit unit10 = Unit.INSTANCE;
                        i5 = i6;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 9:
                        str25 = str25;
                        str24 = str24;
                        String str39 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str31);
                        Unit unit11 = Unit.INSTANCE;
                        i5 = i9 | 512;
                        str31 = str39;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 10:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
                        i6 = i9 | 1024;
                        Unit unit12 = Unit.INSTANCE;
                        i5 = i6;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 11:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
                        i6 = i9 | 2048;
                        Unit unit13 = Unit.INSTANCE;
                        i5 = i6;
                        str35 = str35;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 12:
                        str25 = str25;
                        invoicePaymentType3 = (InvoicePaymentType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), invoicePaymentType3);
                        i9 |= 4096;
                        Unit unit14 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 13:
                        str25 = str25;
                        zDecodeBooleanElement17 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
                        i9 |= 8192;
                        Unit unit15 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 14:
                        str25 = str25;
                        zDecodeBooleanElement18 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
                        i9 |= 16384;
                        Unit unit16 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 15:
                        zDecodeBooleanElement20 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        i7 = 32768;
                        i9 |= i7;
                        Unit unit17 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 16:
                        zDecodeBooleanElement19 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
                        i7 = 65536;
                        i9 |= i7;
                        Unit unit18 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 17:
                        zDecodeBooleanElement16 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
                        i7 = 131072;
                        i9 |= i7;
                        Unit unit19 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 18:
                        str25 = str25;
                        boolean zDecodeBooleanElement25 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
                        Unit unit20 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9 | 262144;
                        z13 = zDecodeBooleanElement25;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 19:
                        str25 = str25;
                        boolean zDecodeBooleanElement26 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
                        Unit unit21 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9 | 524288;
                        z14 = zDecodeBooleanElement26;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 20:
                        zDecodeBooleanElement21 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
                        i8 = 1048576;
                        i9 |= i8;
                        Unit unit22 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 21:
                        zDecodeBooleanElement22 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 21);
                        i8 = 2097152;
                        i9 |= i8;
                        Unit unit23 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 22:
                        zDecodeBooleanElement23 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
                        i8 = 4194304;
                        i9 |= i8;
                        Unit unit24 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 23:
                        str25 = str25;
                        String str40 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 23, StringSerializer.INSTANCE, str30);
                        Unit unit25 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9 | 8388608;
                        str30 = str40;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 24:
                        str25 = str25;
                        String str41 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 24, StringSerializer.INSTANCE, str29);
                        Unit unit26 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9 | 16777216;
                        str29 = str41;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 25:
                        zDecodeBooleanElement24 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 25);
                        i8 = GroupFlagsKt.HasAuxSlotFlag;
                        i9 |= i8;
                        Unit unit27 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 26:
                        str25 = str25;
                        String str42 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 26, StringSerializer.INSTANCE, str28);
                        Unit unit28 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9 | 67108864;
                        str28 = str42;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 27:
                        str25 = str25;
                        String str43 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 27, StringSerializer.INSTANCE, str32);
                        int i11 = i9 | GroupFlagsKt.HasRecompositionRequiredFlag;
                        Unit unit29 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i11;
                        str32 = str43;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 28:
                        str25 = str25;
                        String str44 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 28, StringSerializer.INSTANCE, str27);
                        Unit unit30 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9 | 268435456;
                        str27 = str44;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 29:
                        str25 = str25;
                        String str45 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 29, StringSerializer.INSTANCE, str26);
                        int i12 = i9 | GroupFlagsKt.HasMovableContentFlag;
                        Unit unit31 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i12;
                        str26 = str45;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 30:
                        zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 30);
                        i8 = 1073741824;
                        i9 |= i8;
                        Unit unit210 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 31:
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 31, StringSerializer.INSTANCE, str24);
                        i8 = Integer.MIN_VALUE;
                        i9 |= i8;
                        Unit unit211 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 32:
                        str25 = str25;
                        num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 32, IntSerializer.INSTANCE, num4);
                        i10 |= 1;
                        Unit unit212 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 33:
                        str25 = str25;
                        Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 33, IntSerializer.INSTANCE, num5);
                        i10 |= 2;
                        Unit unit32 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        num5 = num6;
                        str25 = str25;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 34:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 34);
                        i10 |= 4;
                        Unit unit33 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    case 35:
                        zDecodeBooleanElement15 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 35);
                        i10 |= 8;
                        Unit unit34 = Unit.INSTANCE;
                        str24 = str24;
                        i5 = i9;
                        str24 = str24;
                        i9 = i5;
                        str33 = str33;
                        str34 = str35;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str25;
            str2 = str27;
            str3 = str28;
            str4 = str29;
            str5 = str30;
            str6 = str32;
            z = zDecodeBooleanElement23;
            z2 = zDecodeBooleanElement24;
            i = iDecodeIntElement5;
            str7 = strDecodeStringElement2;
            str8 = str34;
            z3 = zDecodeBooleanElement16;
            z4 = z13;
            z5 = zDecodeBooleanElement18;
            i2 = iDecodeIntElement6;
            d = dDecodeDoubleElement5;
            z6 = zDecodeBooleanElement19;
            z7 = zDecodeBooleanElement20;
            j = jDecodeLongElement2;
            i3 = i10;
            num = num4;
            num2 = num5;
            str9 = str26;
            z8 = zDecodeBooleanElement22;
            iDecodeIntElement = iDecodeIntElement4;
            zDecodeBooleanElement = zDecodeBooleanElement15;
            invoicePaymentType = invoicePaymentType3;
            i4 = i9;
            z9 = z14;
            z10 = zDecodeBooleanElement17;
            d2 = dDecodeDoubleElement7;
            str10 = str24;
            z11 = zDecodeBooleanElement21;
            z12 = zDecodeBooleanElement14;
            d3 = dDecodeDoubleElement6;
            d4 = dDecodeDoubleElement8;
            str11 = str31;
            str12 = str33;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Vendor(i4, i3, j, str7, str12, str8, str, i, i2, d, d3, str11, d2, d4, invoicePaymentType, z10, z5, z7, z6, z3, z4, z9, z11, z8, z, str5, str4, z2, str3, str6, str2, str9, z12, str10, num, num2, iDecodeIntElement, zDecodeBooleanElement, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Vendor value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Vendor.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
