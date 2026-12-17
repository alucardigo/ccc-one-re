package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$$serializer;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: InvoiceDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class InvoiceDetailModel$$serializer implements GeneratedSerializer<InvoiceDetailModel> {
    public static final InvoiceDetailModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InvoiceDetailModel$$serializer invoiceDetailModel$$serializer = new InvoiceDetailModel$$serializer();
        INSTANCE = invoiceDetailModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel", invoiceDetailModel$$serializer, 17);
        pluginGeneratedSerialDescriptor.addElement("invoiceScan", false);
        pluginGeneratedSerialDescriptor.addElement("invoice", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceId", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceExtractId", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanId", true);
        pluginGeneratedSerialDescriptor.addElement("roDetails", false);
        pluginGeneratedSerialDescriptor.addElement("vendor", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceNumber", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceDate", false);
        pluginGeneratedSerialDescriptor.addElement("paymentType", false);
        pluginGeneratedSerialDescriptor.addElement("checkNumber", false);
        pluginGeneratedSerialDescriptor.addElement("taxAmount", false);
        pluginGeneratedSerialDescriptor.addElement("freightAmount", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceTotal", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceItems", false);
        pluginGeneratedSerialDescriptor.addElement("actionButtonType", true);
        pluginGeneratedSerialDescriptor.addElement("pdfAttachment", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InvoiceDetailModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = InvoiceDetailModel.$childSerializers;
        return new KSerializer[]{InvoiceScan$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(WorkfileInvoiceDetail$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), lazyArr[10].getValue(), lazyArr[11].getValue(), lazyArr[12].getValue(), lazyArr[13].getValue(), InvoiceItemsModel$$serializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[15].getValue()), BuiltinSerializersKt.getNullable(PDFModel$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final InvoiceDetailModel deserialize(Decoder decoder) {
        FormFieldProperty formFieldProperty;
        int i;
        FormFieldProperty formFieldProperty2;
        FormFieldProperty formFieldProperty3;
        Long l;
        FormFieldProperty formFieldProperty4;
        FormFieldProperty formFieldProperty5;
        FormFieldProperty formFieldProperty6;
        DropDownFieldProperty dropDownFieldProperty;
        InvoiceDetailActionButtonType invoiceDetailActionButtonType;
        InvoiceItemsModel invoiceItemsModel;
        WorkfileInvoiceDetail workfileInvoiceDetail;
        long j;
        PDFModel pDFModel;
        FormFieldProperty formFieldProperty7;
        InvoiceScan invoiceScan;
        FormFieldProperty formFieldProperty8;
        Long l2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = InvoiceDetailModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            InvoiceScan invoiceScan2 = (InvoiceScan) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, InvoiceScan$$serializer.INSTANCE, null);
            WorkfileInvoiceDetail workfileInvoiceDetail2 = (WorkfileInvoiceDetail) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, null);
            Long l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
            Long l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            FormFieldProperty formFieldProperty9 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            FormFieldProperty formFieldProperty10 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            formFieldProperty = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            FormFieldProperty formFieldProperty11 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty2 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            FormFieldProperty formFieldProperty12 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            FormFieldProperty formFieldProperty13 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            FormFieldProperty formFieldProperty14 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            FormFieldProperty formFieldProperty15 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            InvoiceItemsModel invoiceItemsModel2 = (InvoiceItemsModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, InvoiceItemsModel$$serializer.INSTANCE, null);
            i = 131071;
            dropDownFieldProperty = dropDownFieldProperty2;
            invoiceDetailActionButtonType = (InvoiceDetailActionButtonType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            formFieldProperty2 = formFieldProperty11;
            l = l4;
            workfileInvoiceDetail = workfileInvoiceDetail2;
            pDFModel = (PDFModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, PDFModel$$serializer.INSTANCE, null);
            formFieldProperty7 = formFieldProperty12;
            formFieldProperty6 = formFieldProperty13;
            invoiceItemsModel = invoiceItemsModel2;
            formFieldProperty4 = formFieldProperty15;
            formFieldProperty5 = formFieldProperty14;
            j = jDecodeLongElement;
            invoiceScan = invoiceScan2;
            formFieldProperty3 = formFieldProperty10;
            formFieldProperty8 = formFieldProperty9;
            l2 = l3;
        } else {
            int i2 = 8;
            int i3 = 6;
            int i4 = 5;
            boolean z = true;
            PDFModel pDFModel2 = null;
            FormFieldProperty formFieldProperty16 = null;
            FormFieldProperty formFieldProperty17 = null;
            FormFieldProperty formFieldProperty18 = null;
            FormFieldProperty formFieldProperty19 = null;
            Long l5 = null;
            formFieldProperty = null;
            Long l6 = null;
            FormFieldProperty formFieldProperty20 = null;
            InvoiceItemsModel invoiceItemsModel3 = null;
            InvoiceDetailActionButtonType invoiceDetailActionButtonType2 = null;
            InvoiceScan invoiceScan3 = null;
            int i5 = 10;
            int i6 = 9;
            int i7 = 7;
            long jDecodeLongElement2 = 0;
            i = 0;
            WorkfileInvoiceDetail workfileInvoiceDetail3 = null;
            FormFieldProperty formFieldProperty21 = null;
            FormFieldProperty formFieldProperty22 = null;
            DropDownFieldProperty dropDownFieldProperty3 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        formFieldProperty16 = formFieldProperty16;
                        i4 = 5;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 0:
                        invoiceScan3 = (InvoiceScan) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, InvoiceScan$$serializer.INSTANCE, invoiceScan3);
                        i |= 1;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        formFieldProperty16 = formFieldProperty16;
                        i4 = 5;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 1:
                        workfileInvoiceDetail3 = (WorkfileInvoiceDetail) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, workfileInvoiceDetail3);
                        i |= 2;
                        formFieldProperty16 = formFieldProperty16;
                        i4 = 5;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 2:
                        l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l6);
                        i |= 4;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i4 = 5;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 3:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
                        i |= 8;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i4 = 5;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 4:
                        l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l5);
                        i |= 16;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i4 = 5;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 5:
                        formFieldProperty17 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), formFieldProperty17);
                        i |= 32;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i3 = 6;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 6:
                        formFieldProperty19 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), formFieldProperty19);
                        i |= 64;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i7 = 7;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 7:
                        formFieldProperty = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), formFieldProperty);
                        i |= 128;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i2 = 8;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 8:
                        formFieldProperty18 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), formFieldProperty18);
                        i |= 256;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i6 = 9;
                        i5 = 10;
                        break;
                    case 9:
                        dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), dropDownFieldProperty3);
                        i |= 512;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        i5 = 10;
                        break;
                    case 10:
                        formFieldProperty16 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), formFieldProperty16);
                        i |= 1024;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    case 11:
                        formFieldProperty22 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), formFieldProperty22);
                        i |= 2048;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    case 12:
                        formFieldProperty21 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), formFieldProperty21);
                        i |= 4096;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    case 13:
                        formFieldProperty20 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), formFieldProperty20);
                        i |= 8192;
                        invoiceItemsModel3 = invoiceItemsModel3;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    case 14:
                        invoiceItemsModel3 = (InvoiceItemsModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, InvoiceItemsModel$$serializer.INSTANCE, invoiceItemsModel3);
                        i |= 16384;
                        invoiceDetailActionButtonType2 = invoiceDetailActionButtonType2;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    case 15:
                        invoiceDetailActionButtonType2 = (InvoiceDetailActionButtonType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), invoiceDetailActionButtonType2);
                        i |= 32768;
                        pDFModel2 = pDFModel2;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    case 16:
                        pDFModel2 = (PDFModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, PDFModel$$serializer.INSTANCE, pDFModel2);
                        i |= 65536;
                        workfileInvoiceDetail3 = workfileInvoiceDetail3;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            formFieldProperty2 = formFieldProperty18;
            formFieldProperty3 = formFieldProperty19;
            l = l5;
            formFieldProperty4 = formFieldProperty20;
            formFieldProperty5 = formFieldProperty21;
            formFieldProperty6 = formFieldProperty22;
            dropDownFieldProperty = dropDownFieldProperty3;
            invoiceDetailActionButtonType = invoiceDetailActionButtonType2;
            invoiceItemsModel = invoiceItemsModel3;
            workfileInvoiceDetail = workfileInvoiceDetail3;
            j = jDecodeLongElement2;
            pDFModel = pDFModel2;
            formFieldProperty7 = formFieldProperty16;
            invoiceScan = invoiceScan3;
            formFieldProperty8 = formFieldProperty17;
            l2 = l6;
        }
        int i8 = i;
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new InvoiceDetailModel(i8, invoiceScan, workfileInvoiceDetail, l2, j, l, formFieldProperty8, formFieldProperty3, formFieldProperty, formFieldProperty2, dropDownFieldProperty, formFieldProperty7, formFieldProperty6, formFieldProperty5, formFieldProperty4, invoiceItemsModel, invoiceDetailActionButtonType, pDFModel, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InvoiceDetailModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        InvoiceDetailModel.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
