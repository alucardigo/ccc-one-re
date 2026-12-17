package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldProperty$$serializer;
import io.ktor.http.LinkHeader;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TLValuationDetailModel$$serializer implements GeneratedSerializer<TLValuationDetailModel> {
    public static final TLValuationDetailModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TLValuationDetailModel$$serializer tLValuationDetailModel$$serializer = new TLValuationDetailModel$$serializer();
        INSTANCE = tLValuationDetailModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel", tLValuationDetailModel$$serializer, 15);
        pluginGeneratedSerialDescriptor.addElement(LinkHeader.Parameters.Title, true);
        pluginGeneratedSerialDescriptor.addElement("zipWhereGaraged", false);
        pluginGeneratedSerialDescriptor.addElement("taxType", false);
        pluginGeneratedSerialDescriptor.addElement("taxRate", false);
        pluginGeneratedSerialDescriptor.addElement("isLeasedVehicle", false);
        pluginGeneratedSerialDescriptor.addElement("isThirdParty", false);
        pluginGeneratedSerialDescriptor.addElement("sendDeductibleAsAdjustment", false);
        pluginGeneratedSerialDescriptor.addElement("valuationRequestNotes", false);
        pluginGeneratedSerialDescriptor.addElement("specialInstructionsToCCC", false);
        pluginGeneratedSerialDescriptor.addElement("valuationUserId", false);
        pluginGeneratedSerialDescriptor.addElement("isCompleted", true);
        pluginGeneratedSerialDescriptor.addElement("showDisclaimer", true);
        pluginGeneratedSerialDescriptor.addElement("valuationDataExists", true);
        pluginGeneratedSerialDescriptor.addElement("disclaimer", true);
        pluginGeneratedSerialDescriptor.addElement("claimInfoName", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TLValuationDetailModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TLValuationDetailModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, lazyArr[1].getValue(), lazyArr[2].getValue(), lazyArr[3].getValue(), ToggleSwitchFormFieldProperty$$serializer.INSTANCE, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TLValuationDetailModel deserialize(Decoder decoder) {
        FormFieldProperty formFieldProperty;
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty;
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty2;
        int i;
        FormFieldProperty formFieldProperty2;
        DropDownFieldProperty dropDownFieldProperty;
        boolean z;
        String str;
        String strDecodeStringElement;
        boolean z2;
        boolean z3;
        FormFieldProperty formFieldProperty3;
        DropDownFieldProperty dropDownFieldProperty2;
        String str2;
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty3;
        NumericFormFieldProperty numericFormFieldProperty;
        Lazy[] lazyArr;
        Lazy[] lazyArr2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr3 = TLValuationDetailModel.$childSerializers;
        String strDecodeStringElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            FormFieldProperty formFieldProperty4 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr3[1].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr3[2].getValue(), null);
            NumericFormFieldProperty numericFormFieldProperty2 = (NumericFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr3[3].getValue(), null);
            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty4 = (ToggleSwitchFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, null);
            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty5 = (ToggleSwitchFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, null);
            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty6 = (ToggleSwitchFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, null);
            FormFieldProperty formFieldProperty5 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr3[7].getValue(), null);
            FormFieldProperty formFieldProperty6 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr3[8].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty4 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr3[9].getValue(), null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 13);
            toggleSwitchFormFieldProperty2 = toggleSwitchFormFieldProperty5;
            i = 32767;
            dropDownFieldProperty = dropDownFieldProperty4;
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 14);
            z = zDecodeBooleanElement;
            z2 = zDecodeBooleanElement2;
            toggleSwitchFormFieldProperty = toggleSwitchFormFieldProperty6;
            z3 = zDecodeBooleanElement3;
            formFieldProperty = formFieldProperty5;
            formFieldProperty2 = formFieldProperty6;
            str = strDecodeStringElement4;
            numericFormFieldProperty = numericFormFieldProperty2;
            dropDownFieldProperty2 = dropDownFieldProperty3;
            formFieldProperty3 = formFieldProperty4;
            toggleSwitchFormFieldProperty3 = toggleSwitchFormFieldProperty4;
            str2 = strDecodeStringElement3;
        } else {
            int i2 = 14;
            boolean zDecodeBooleanElement4 = false;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            int i3 = 2;
            boolean z4 = true;
            NumericFormFieldProperty numericFormFieldProperty3 = null;
            DropDownFieldProperty dropDownFieldProperty5 = null;
            FormFieldProperty formFieldProperty7 = null;
            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty7 = null;
            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty8 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            int i4 = 9;
            int i5 = 7;
            int i6 = 3;
            int i7 = 8;
            int i8 = 0;
            FormFieldProperty formFieldProperty8 = null;
            FormFieldProperty formFieldProperty9 = null;
            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty9 = null;
            DropDownFieldProperty dropDownFieldProperty6 = null;
            while (z4) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z4 = false;
                        i2 = 14;
                        i3 = 2;
                        i6 = 3;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 0:
                        lazyArr = lazyArr3;
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i8 |= 1;
                        lazyArr3 = lazyArr;
                        i2 = 14;
                        i3 = 2;
                        i6 = 3;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 1:
                        lazyArr = lazyArr3;
                        formFieldProperty8 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), formFieldProperty8);
                        i8 |= 2;
                        lazyArr3 = lazyArr;
                        i2 = 14;
                        i3 = 2;
                        i6 = 3;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 2:
                        Lazy[] lazyArr4 = lazyArr3;
                        dropDownFieldProperty5 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr4[i3].getValue(), dropDownFieldProperty5);
                        i8 |= 4;
                        lazyArr3 = lazyArr4;
                        i2 = 14;
                        i6 = 3;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 3:
                        lazyArr2 = lazyArr3;
                        numericFormFieldProperty3 = (NumericFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr2[i6].getValue(), numericFormFieldProperty3);
                        i8 |= 8;
                        lazyArr3 = lazyArr2;
                        i2 = 14;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 4:
                        lazyArr2 = lazyArr3;
                        toggleSwitchFormFieldProperty9 = (ToggleSwitchFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, toggleSwitchFormFieldProperty9);
                        i8 |= 16;
                        lazyArr3 = lazyArr2;
                        i2 = 14;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 5:
                        lazyArr2 = lazyArr3;
                        toggleSwitchFormFieldProperty8 = (ToggleSwitchFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, toggleSwitchFormFieldProperty8);
                        i8 |= 32;
                        lazyArr3 = lazyArr2;
                        i2 = 14;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 6:
                        lazyArr2 = lazyArr3;
                        toggleSwitchFormFieldProperty7 = (ToggleSwitchFormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, toggleSwitchFormFieldProperty7);
                        i8 |= 64;
                        lazyArr3 = lazyArr2;
                        i2 = 14;
                        i5 = 7;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 7:
                        Lazy[] lazyArr5 = lazyArr3;
                        formFieldProperty7 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr5[i5].getValue(), formFieldProperty7);
                        i8 |= 128;
                        lazyArr3 = lazyArr5;
                        i2 = 14;
                        i7 = 8;
                        i4 = 9;
                        break;
                    case 8:
                        Lazy[] lazyArr6 = lazyArr3;
                        formFieldProperty9 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr6[i7].getValue(), formFieldProperty9);
                        i8 |= 256;
                        lazyArr3 = lazyArr6;
                        i2 = 14;
                        i4 = 9;
                        break;
                    case 9:
                        dropDownFieldProperty6 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr3[i4].getValue(), dropDownFieldProperty6);
                        i8 |= 512;
                        lazyArr3 = lazyArr3;
                        i2 = 14;
                        break;
                    case 10:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
                        i8 |= 1024;
                        i2 = 14;
                        break;
                    case 11:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i8 |= 2048;
                        i2 = 14;
                        break;
                    case 12:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
                        i8 |= 4096;
                        i2 = 14;
                        break;
                    case 13:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 13);
                        i8 |= 8192;
                        break;
                    case 14:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, i2);
                        i8 |= 16384;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            formFieldProperty = formFieldProperty7;
            toggleSwitchFormFieldProperty = toggleSwitchFormFieldProperty7;
            toggleSwitchFormFieldProperty2 = toggleSwitchFormFieldProperty8;
            i = i8;
            formFieldProperty2 = formFieldProperty9;
            dropDownFieldProperty = dropDownFieldProperty6;
            z = zDecodeBooleanElement4;
            str = strDecodeStringElement5;
            strDecodeStringElement = strDecodeStringElement6;
            z2 = zDecodeBooleanElement5;
            z3 = zDecodeBooleanElement6;
            formFieldProperty3 = formFieldProperty8;
            dropDownFieldProperty2 = dropDownFieldProperty5;
            str2 = strDecodeStringElement2;
            toggleSwitchFormFieldProperty3 = toggleSwitchFormFieldProperty9;
            numericFormFieldProperty = numericFormFieldProperty3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TLValuationDetailModel(i, str2, formFieldProperty3, dropDownFieldProperty2, numericFormFieldProperty, toggleSwitchFormFieldProperty3, toggleSwitchFormFieldProperty2, toggleSwitchFormFieldProperty, formFieldProperty, formFieldProperty2, dropDownFieldProperty, z, z2, z3, str, strDecodeStringElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TLValuationDetailModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TLValuationDetailModel.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
