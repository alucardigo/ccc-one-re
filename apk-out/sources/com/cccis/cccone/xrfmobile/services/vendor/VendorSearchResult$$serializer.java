package com.cccis.cccone.xrfmobile.services.vendor;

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

/* JADX INFO: compiled from: VendorSearchResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class VendorSearchResult$$serializer implements GeneratedSerializer<VendorSearchResult> {
    public static final VendorSearchResult$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        VendorSearchResult$$serializer vendorSearchResult$$serializer = new VendorSearchResult$$serializer();
        INSTANCE = vendorSearchResult$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.services.vendor.VendorSearchResult", vendorSearchResult$$serializer, 32);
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
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private VendorSearchResult$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE, IntSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, VendorSearchResult.$childSerializers[12].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final VendorSearchResult deserialize(Decoder decoder) {
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        int i3;
        boolean z7;
        boolean z8;
        double d;
        double d2;
        boolean z9;
        long j;
        double d3;
        double d4;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        InvoicePaymentType invoicePaymentType;
        String str11;
        boolean z10;
        String str12;
        Integer num2;
        int i4;
        int i5;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = VendorSearchResult.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 6);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 7);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
            InvoicePaymentType invoicePaymentType2 = (InvoicePaymentType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
            boolean zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 22, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 23);
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 24, StringSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 25, StringSerializer.INSTANCE, null);
            String str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 26, StringSerializer.INSTANCE, null);
            String str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 27, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 28);
            String str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 29, StringSerializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 30, IntSerializer.INSTANCE, null);
            num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 31, IntSerializer.INSTANCE, null);
            z5 = zDecodeBooleanElement9;
            str = str19;
            str3 = str20;
            str2 = str21;
            z6 = zDecodeBooleanElement10;
            str5 = str22;
            str9 = str23;
            num2 = num3;
            z3 = zDecodeBooleanElement7;
            z2 = zDecodeBooleanElement6;
            z7 = zDecodeBooleanElement2;
            z = zDecodeBooleanElement5;
            z10 = zDecodeBooleanElement4;
            z4 = zDecodeBooleanElement8;
            i2 = iDecodeIntElement;
            d3 = dDecodeDoubleElement2;
            d4 = dDecodeDoubleElement4;
            str4 = str17;
            str10 = str18;
            str6 = str15;
            z9 = zDecodeBooleanElement;
            z8 = zDecodeBooleanElement3;
            invoicePaymentType = invoicePaymentType2;
            str12 = str14;
            i3 = iDecodeIntElement2;
            i = -1;
            str8 = str16;
            d = dDecodeDoubleElement3;
            j = jDecodeLongElement;
            str7 = str13;
            str11 = strDecodeStringElement;
            d2 = dDecodeDoubleElement;
        } else {
            int i8 = 0;
            String str24 = null;
            boolean zDecodeBooleanElement11 = false;
            boolean zDecodeBooleanElement12 = false;
            int iDecodeIntElement3 = 0;
            int iDecodeIntElement4 = 0;
            boolean zDecodeBooleanElement13 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean zDecodeBooleanElement14 = false;
            String str25 = null;
            String str26 = null;
            String str27 = null;
            String str28 = null;
            String str29 = null;
            Integer num4 = null;
            String str30 = null;
            String str31 = null;
            String str32 = null;
            String str33 = null;
            InvoicePaymentType invoicePaymentType3 = null;
            String strDecodeStringElement2 = null;
            String str34 = null;
            boolean z13 = true;
            long jDecodeLongElement2 = 0;
            double dDecodeDoubleElement5 = 0.0d;
            double dDecodeDoubleElement6 = 0.0d;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            boolean zDecodeBooleanElement15 = false;
            boolean zDecodeBooleanElement16 = false;
            boolean zDecodeBooleanElement17 = false;
            boolean zDecodeBooleanElement18 = false;
            Integer num5 = null;
            while (z13) {
                String str35 = str29;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        i4 = i8;
                        Unit unit = Unit.INSTANCE;
                        z13 = false;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i4 = i8 | 1;
                        Unit unit2 = Unit.INSTANCE;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 1:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i4 = i8 | 2;
                        Unit unit3 = Unit.INSTANCE;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 2:
                        String str36 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str34);
                        Unit unit4 = Unit.INSTANCE;
                        str34 = str36;
                        i4 = i8 | 4;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 3:
                        str25 = str25;
                        str26 = str26;
                        String str37 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str35);
                        i5 = i8 | 8;
                        Unit unit5 = Unit.INSTANCE;
                        str35 = str37;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 4:
                        str25 = str25;
                        String str38 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str26);
                        Unit unit6 = Unit.INSTANCE;
                        i4 = i8 | 16;
                        str26 = str38;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 5:
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                        i5 = i8 | 32;
                        Unit unit7 = Unit.INSTANCE;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 6:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 6);
                        i5 = i8 | 64;
                        Unit unit8 = Unit.INSTANCE;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 7:
                        dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 7);
                        i5 = i8 | 128;
                        Unit unit9 = Unit.INSTANCE;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 8:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i5 = i8 | 256;
                        Unit unit10 = Unit.INSTANCE;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 9:
                        str26 = str26;
                        str25 = str25;
                        String str39 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str27);
                        Unit unit11 = Unit.INSTANCE;
                        i4 = i8 | 512;
                        str27 = str39;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 10:
                        dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
                        i5 = i8 | 1024;
                        Unit unit12 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 11:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
                        i5 = i8 | 2048;
                        Unit unit13 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i5;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 12:
                        str26 = str26;
                        InvoicePaymentType invoicePaymentType4 = (InvoicePaymentType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), invoicePaymentType3);
                        Unit unit14 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | 4096;
                        invoicePaymentType3 = invoicePaymentType4;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 13:
                        zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
                        i6 = i8 | 8192;
                        Unit unit15 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 14:
                        zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
                        i6 = i8 | 16384;
                        Unit unit16 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 15:
                        boolean zDecodeBooleanElement19 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        Unit unit17 = Unit.INSTANCE;
                        i4 = i8 | 32768;
                        z11 = zDecodeBooleanElement19;
                        str26 = str26;
                        str25 = str25;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 16:
                        boolean zDecodeBooleanElement20 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
                        Unit unit18 = Unit.INSTANCE;
                        i4 = i8 | 65536;
                        z12 = zDecodeBooleanElement20;
                        str26 = str26;
                        str25 = str25;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 17:
                        str26 = str26;
                        zDecodeBooleanElement15 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
                        i6 = i8 | 131072;
                        Unit unit19 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 18:
                        str26 = str26;
                        zDecodeBooleanElement16 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
                        i6 = i8 | 262144;
                        Unit unit20 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 19:
                        str26 = str26;
                        zDecodeBooleanElement17 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
                        i6 = i8 | 524288;
                        Unit unit21 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 20:
                        zDecodeBooleanElement18 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
                        i7 = 1048576;
                        i6 = i8 | i7;
                        Unit unit22 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 21:
                        str26 = str26;
                        String str40 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, StringSerializer.INSTANCE, str33);
                        Unit unit23 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | 2097152;
                        str33 = str40;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 22:
                        str26 = str26;
                        String str41 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 22, StringSerializer.INSTANCE, str32);
                        Unit unit24 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | 4194304;
                        str32 = str41;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 23:
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 23);
                        i7 = 8388608;
                        i6 = i8 | i7;
                        Unit unit25 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 24:
                        str26 = str26;
                        String str42 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 24, StringSerializer.INSTANCE, str28);
                        Unit unit26 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | 16777216;
                        str28 = str42;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 25:
                        str26 = str26;
                        String str43 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 25, StringSerializer.INSTANCE, str31);
                        int i9 = i8 | GroupFlagsKt.HasAuxSlotFlag;
                        Unit unit27 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i9;
                        str31 = str43;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 26:
                        str26 = str26;
                        String str44 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 26, StringSerializer.INSTANCE, str30);
                        Unit unit28 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | 67108864;
                        str30 = str44;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 27:
                        str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 27, StringSerializer.INSTANCE, str25);
                        i7 = GroupFlagsKt.HasRecompositionRequiredFlag;
                        i6 = i8 | i7;
                        Unit unit29 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 28:
                        zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 28);
                        i7 = 268435456;
                        i6 = i8 | i7;
                        Unit unit210 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 29:
                        str26 = str26;
                        String str45 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 29, StringSerializer.INSTANCE, str24);
                        int i10 = i8 | GroupFlagsKt.HasMovableContentFlag;
                        Unit unit30 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i10;
                        str24 = str45;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 30:
                        str26 = str26;
                        Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 30, IntSerializer.INSTANCE, num4);
                        Unit unit31 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | 1073741824;
                        num4 = num6;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    case 31:
                        str26 = str26;
                        Integer num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 31, IntSerializer.INSTANCE, num5);
                        Unit unit32 = Unit.INSTANCE;
                        str25 = str25;
                        i4 = i8 | Integer.MIN_VALUE;
                        num5 = num7;
                        str26 = str26;
                        str25 = str25;
                        i8 = i4;
                        str29 = str35;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str46 = str26;
            String str47 = str34;
            str = str28;
            num = num5;
            str2 = str30;
            str3 = str31;
            str4 = str33;
            str5 = str25;
            i = i8;
            z = zDecodeBooleanElement15;
            z2 = zDecodeBooleanElement16;
            z3 = zDecodeBooleanElement17;
            z4 = zDecodeBooleanElement18;
            z5 = zDecodeBooleanElement11;
            z6 = zDecodeBooleanElement12;
            i2 = iDecodeIntElement3;
            i3 = iDecodeIntElement4;
            z7 = zDecodeBooleanElement13;
            z8 = z11;
            d = dDecodeDoubleElement5;
            d2 = dDecodeDoubleElement6;
            z9 = zDecodeBooleanElement14;
            j = jDecodeLongElement2;
            d3 = dDecodeDoubleElement7;
            d4 = dDecodeDoubleElement8;
            str6 = str46;
            str7 = str47;
            str8 = str27;
            str9 = str24;
            str10 = str32;
            invoicePaymentType = invoicePaymentType3;
            str11 = strDecodeStringElement2;
            z10 = z12;
            str12 = str29;
            num2 = num4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new VendorSearchResult(i, 0, j, str11, str7, str12, str6, i2, i3, d2, d3, str8, d, d4, invoicePaymentType, z9, z7, z8, z10, z, z2, z3, z4, str4, str10, z5, str, str3, str2, str5, z6, str9, num2, num, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, VendorSearchResult value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        VendorSearchResult.write$Self$services(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
