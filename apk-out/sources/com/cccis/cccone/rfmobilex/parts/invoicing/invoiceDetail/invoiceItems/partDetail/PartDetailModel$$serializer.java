package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel$$serializer;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PartDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class PartDetailModel$$serializer implements GeneratedSerializer<PartDetailModel> {
    public static final PartDetailModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PartDetailModel$$serializer partDetailModel$$serializer = new PartDetailModel$$serializer();
        INSTANCE = partDetailModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel", partDetailModel$$serializer, 19);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("partType", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderPartItemModel", false);
        pluginGeneratedSerialDescriptor.addElement("partNumber", false);
        pluginGeneratedSerialDescriptor.addElement("partDescription", false);
        pluginGeneratedSerialDescriptor.addElement("account", false);
        pluginGeneratedSerialDescriptor.addElement("receiveQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", false);
        pluginGeneratedSerialDescriptor.addElement("unitCost", false);
        pluginGeneratedSerialDescriptor.addElement("extendedCost", false);
        pluginGeneratedSerialDescriptor.addElement("discountPercentage", false);
        pluginGeneratedSerialDescriptor.addElement("marginCost", false);
        pluginGeneratedSerialDescriptor.addElement("expectedReceiveQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("expectedUnitListPrice", false);
        pluginGeneratedSerialDescriptor.addElement("expectedUnitCost", false);
        pluginGeneratedSerialDescriptor.addElement("expectedExtendedCost", false);
        pluginGeneratedSerialDescriptor.addElement("expectedDiscountPercentage", false);
        pluginGeneratedSerialDescriptor.addElement("expectedMarginCost", false);
        pluginGeneratedSerialDescriptor.addElement("flagReason", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PartDetailModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = PartDetailModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(RepairOrderPartItemModel$$serializer.INSTANCE), lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), lazyArr[10].getValue(), lazyArr[11].getValue(), lazyArr[12].getValue(), lazyArr[13].getValue(), lazyArr[14].getValue(), lazyArr[15].getValue(), lazyArr[16].getValue(), lazyArr[17].getValue(), lazyArr[18].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final PartDetailModel deserialize(Decoder decoder) {
        int i;
        FormFieldProperty formFieldProperty;
        FormFieldProperty formFieldProperty2;
        FormFieldProperty formFieldProperty3;
        FormFieldProperty formFieldProperty4;
        FormFieldProperty formFieldProperty5;
        FormFieldProperty formFieldProperty6;
        FormFieldProperty formFieldProperty7;
        FormFieldProperty formFieldProperty8;
        FormFieldProperty formFieldProperty9;
        DropDownFieldProperty dropDownFieldProperty;
        FormFieldProperty formFieldProperty10;
        FormFieldProperty formFieldProperty11;
        DropDownFieldProperty dropDownFieldProperty2;
        FormFieldProperty formFieldProperty12;
        FormFieldProperty formFieldProperty13;
        FormFieldProperty formFieldProperty14;
        String str;
        String str2;
        RepairOrderPartItemModel repairOrderPartItemModel;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = PartDetailModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            RepairOrderPartItemModel repairOrderPartItemModel2 = (RepairOrderPartItemModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, RepairOrderPartItemModel$$serializer.INSTANCE, null);
            FormFieldProperty formFieldProperty15 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            FormFieldProperty formFieldProperty16 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            FormFieldProperty formFieldProperty17 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            FormFieldProperty formFieldProperty18 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            FormFieldProperty formFieldProperty19 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            FormFieldProperty formFieldProperty20 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            FormFieldProperty formFieldProperty21 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            FormFieldProperty formFieldProperty22 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            FormFieldProperty formFieldProperty23 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            FormFieldProperty formFieldProperty24 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            FormFieldProperty formFieldProperty25 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            FormFieldProperty formFieldProperty26 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            FormFieldProperty formFieldProperty27 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), null);
            i = 524287;
            formFieldProperty4 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), null);
            repairOrderPartItemModel = repairOrderPartItemModel2;
            dropDownFieldProperty = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 18, (DeserializationStrategy) lazyArr[18].getValue(), null);
            formFieldProperty12 = formFieldProperty21;
            formFieldProperty = formFieldProperty20;
            formFieldProperty5 = formFieldProperty26;
            formFieldProperty3 = formFieldProperty27;
            formFieldProperty6 = formFieldProperty25;
            formFieldProperty7 = formFieldProperty24;
            formFieldProperty8 = formFieldProperty23;
            formFieldProperty2 = formFieldProperty22;
            formFieldProperty10 = formFieldProperty17;
            str = strDecodeStringElement;
            dropDownFieldProperty2 = dropDownFieldProperty3;
            formFieldProperty9 = formFieldProperty15;
            formFieldProperty13 = formFieldProperty19;
            formFieldProperty11 = formFieldProperty16;
            formFieldProperty14 = formFieldProperty18;
            str2 = str3;
        } else {
            int i2 = 18;
            int i3 = 5;
            int i4 = 3;
            int i5 = 8;
            int i6 = 4;
            boolean z = true;
            DropDownFieldProperty dropDownFieldProperty4 = null;
            FormFieldProperty formFieldProperty28 = null;
            FormFieldProperty formFieldProperty29 = null;
            FormFieldProperty formFieldProperty30 = null;
            FormFieldProperty formFieldProperty31 = null;
            DropDownFieldProperty dropDownFieldProperty5 = null;
            RepairOrderPartItemModel repairOrderPartItemModel3 = null;
            FormFieldProperty formFieldProperty32 = null;
            FormFieldProperty formFieldProperty33 = null;
            FormFieldProperty formFieldProperty34 = null;
            FormFieldProperty formFieldProperty35 = null;
            FormFieldProperty formFieldProperty36 = null;
            FormFieldProperty formFieldProperty37 = null;
            String strDecodeStringElement2 = null;
            int i7 = 10;
            int i8 = 9;
            int i9 = 7;
            int i10 = 6;
            i = 0;
            String str4 = null;
            FormFieldProperty formFieldProperty38 = null;
            FormFieldProperty formFieldProperty39 = null;
            FormFieldProperty formFieldProperty40 = null;
            FormFieldProperty formFieldProperty41 = null;
            while (z) {
                int i11 = i2;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        str4 = str4;
                        formFieldProperty28 = formFieldProperty28;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        i2 = 18;
                        i4 = 3;
                        i6 = 4;
                        i3 = 5;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 0:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        str4 = str4;
                        formFieldProperty28 = formFieldProperty28;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        i2 = 18;
                        i4 = 3;
                        i6 = 4;
                        i3 = 5;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 1:
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        formFieldProperty28 = formFieldProperty28;
                        str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str4);
                        i |= 2;
                        formFieldProperty28 = formFieldProperty28;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        i2 = 18;
                        i4 = 3;
                        i6 = 4;
                        i3 = 5;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 2:
                        repairOrderPartItemModel3 = (RepairOrderPartItemModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, RepairOrderPartItemModel$$serializer.INSTANCE, repairOrderPartItemModel3);
                        i |= 4;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i4 = 3;
                        i6 = 4;
                        i3 = 5;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 3:
                        formFieldProperty28 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), formFieldProperty28);
                        i |= 8;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i6 = 4;
                        i3 = 5;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 4:
                        formFieldProperty30 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), formFieldProperty30);
                        i |= 16;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i3 = 5;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 5:
                        dropDownFieldProperty5 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), dropDownFieldProperty5);
                        i |= 32;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i10 = 6;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 6:
                        formFieldProperty29 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), formFieldProperty29);
                        i |= 64;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i9 = 7;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 7:
                        formFieldProperty41 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), formFieldProperty41);
                        i |= 128;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i5 = 8;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 8:
                        formFieldProperty40 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), formFieldProperty40);
                        i |= 256;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i8 = 9;
                        i7 = 10;
                        break;
                    case 9:
                        formFieldProperty31 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), formFieldProperty31);
                        i |= 512;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        i7 = 10;
                        break;
                    case 10:
                        formFieldProperty39 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), formFieldProperty39);
                        i |= 1024;
                        formFieldProperty32 = formFieldProperty32;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 11:
                        formFieldProperty38 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), formFieldProperty38);
                        i |= 2048;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 12:
                        formFieldProperty32 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), formFieldProperty32);
                        i |= 4096;
                        formFieldProperty33 = formFieldProperty33;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 13:
                        formFieldProperty33 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), formFieldProperty33);
                        i |= 8192;
                        formFieldProperty34 = formFieldProperty34;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 14:
                        formFieldProperty34 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), formFieldProperty34);
                        i |= 16384;
                        formFieldProperty35 = formFieldProperty35;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 15:
                        formFieldProperty35 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), formFieldProperty35);
                        i |= 32768;
                        formFieldProperty36 = formFieldProperty36;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 16:
                        formFieldProperty36 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), formFieldProperty36);
                        i |= 65536;
                        formFieldProperty37 = formFieldProperty37;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 17:
                        formFieldProperty37 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), formFieldProperty37);
                        i |= 131072;
                        dropDownFieldProperty4 = dropDownFieldProperty4;
                        str4 = str4;
                        i2 = 18;
                        break;
                    case 18:
                        dropDownFieldProperty4 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), dropDownFieldProperty4);
                        i |= 262144;
                        i2 = i11;
                        str4 = str4;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            formFieldProperty = formFieldProperty31;
            formFieldProperty2 = formFieldProperty38;
            formFieldProperty3 = formFieldProperty36;
            formFieldProperty4 = formFieldProperty37;
            formFieldProperty5 = formFieldProperty35;
            formFieldProperty6 = formFieldProperty34;
            formFieldProperty7 = formFieldProperty33;
            formFieldProperty8 = formFieldProperty32;
            formFieldProperty9 = formFieldProperty28;
            dropDownFieldProperty = dropDownFieldProperty4;
            formFieldProperty10 = formFieldProperty29;
            formFieldProperty11 = formFieldProperty30;
            dropDownFieldProperty2 = dropDownFieldProperty5;
            formFieldProperty12 = formFieldProperty39;
            formFieldProperty13 = formFieldProperty40;
            formFieldProperty14 = formFieldProperty41;
            str = strDecodeStringElement2;
            str2 = str4;
            repairOrderPartItemModel = repairOrderPartItemModel3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new PartDetailModel(i, str, str2, repairOrderPartItemModel, formFieldProperty9, formFieldProperty11, dropDownFieldProperty2, formFieldProperty10, formFieldProperty14, formFieldProperty13, formFieldProperty, formFieldProperty12, formFieldProperty2, formFieldProperty8, formFieldProperty7, formFieldProperty6, formFieldProperty5, formFieldProperty3, formFieldProperty4, dropDownFieldProperty, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PartDetailModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        PartDetailModel.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
