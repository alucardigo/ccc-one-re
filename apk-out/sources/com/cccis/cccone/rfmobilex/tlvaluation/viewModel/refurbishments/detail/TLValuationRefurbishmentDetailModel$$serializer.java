package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError$$serializer;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TLValuationRefurbishmentDetailModel$$serializer implements GeneratedSerializer<TLValuationRefurbishmentDetailModel> {
    public static final TLValuationRefurbishmentDetailModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TLValuationRefurbishmentDetailModel$$serializer tLValuationRefurbishmentDetailModel$$serializer = new TLValuationRefurbishmentDetailModel$$serializer();
        INSTANCE = tLValuationRefurbishmentDetailModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel", tLValuationRefurbishmentDetailModel$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("refurbishmentId", false);
        pluginGeneratedSerialDescriptor.addElement("isNew", false);
        pluginGeneratedSerialDescriptor.addElement("isReadOnly", false);
        pluginGeneratedSerialDescriptor.addElement("claimInfo", false);
        pluginGeneratedSerialDescriptor.addElement("refurbishmentCategory", false);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.PRICE, false);
        pluginGeneratedSerialDescriptor.addElement("refurbishmentType", false);
        pluginGeneratedSerialDescriptor.addElement("mileage", false);
        pluginGeneratedSerialDescriptor.addElement("numberOfTires", false);
        pluginGeneratedSerialDescriptor.addElement("refurbishmentDate", false);
        pluginGeneratedSerialDescriptor.addElement("refurbishmentDescription", false);
        pluginGeneratedSerialDescriptor.addElement("instantValuationWarning", true);
        pluginGeneratedSerialDescriptor.addElement("restoredVehiclePriceWarning", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TLValuationRefurbishmentDetailModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TLValuationRefurbishmentDetailModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, TLValuationClaimModel$$serializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), lazyArr[10].getValue(), BuiltinSerializersKt.getNullable(FormFieldValidationError$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FormFieldValidationError$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TLValuationRefurbishmentDetailModel deserialize(Decoder decoder) {
        DropDownFieldProperty dropDownFieldProperty;
        String str;
        FormFieldProperty formFieldProperty;
        TLValuationClaimModel tLValuationClaimModel;
        FormFieldProperty formFieldProperty2;
        FormFieldValidationError formFieldValidationError;
        FormFieldValidationError formFieldValidationError2;
        FormFieldProperty formFieldProperty3;
        DropDownFieldProperty dropDownFieldProperty2;
        boolean z;
        boolean z2;
        FormFieldProperty formFieldProperty4;
        FormFieldProperty formFieldProperty5;
        int i;
        Lazy[] lazyArr;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr2 = TLValuationRefurbishmentDetailModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
            TLValuationClaimModel tLValuationClaimModel2 = (TLValuationClaimModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, TLValuationClaimModel$$serializer.INSTANCE, null);
            DropDownFieldProperty dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr2[4].getValue(), null);
            formFieldProperty5 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr2[5].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty4 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr2[6].getValue(), null);
            FormFieldProperty formFieldProperty6 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr2[7].getValue(), null);
            FormFieldProperty formFieldProperty7 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr2[8].getValue(), null);
            FormFieldProperty formFieldProperty8 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr2[9].getValue(), null);
            FormFieldProperty formFieldProperty9 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr2[10].getValue(), null);
            FormFieldValidationError formFieldValidationError3 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, FormFieldValidationError$$serializer.INSTANCE, null);
            formFieldProperty3 = formFieldProperty9;
            formFieldValidationError = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, FormFieldValidationError$$serializer.INSTANCE, null);
            formFieldValidationError2 = formFieldValidationError3;
            formFieldProperty = formFieldProperty8;
            formFieldProperty2 = formFieldProperty7;
            z2 = zDecodeBooleanElement;
            z = zDecodeBooleanElement2;
            dropDownFieldProperty2 = dropDownFieldProperty4;
            dropDownFieldProperty = dropDownFieldProperty3;
            str = strDecodeStringElement;
            formFieldProperty4 = formFieldProperty6;
            tLValuationClaimModel = tLValuationClaimModel2;
            i = 8191;
        } else {
            int i2 = 0;
            boolean zDecodeBooleanElement3 = false;
            FormFieldProperty formFieldProperty10 = null;
            DropDownFieldProperty dropDownFieldProperty5 = null;
            String strDecodeStringElement2 = null;
            int i3 = 10;
            int i4 = 9;
            int i5 = 7;
            int i6 = 6;
            int i7 = 5;
            int i8 = 8;
            int i9 = 4;
            boolean z3 = true;
            boolean zDecodeBooleanElement4 = false;
            FormFieldValidationError formFieldValidationError4 = null;
            FormFieldValidationError formFieldValidationError5 = null;
            FormFieldProperty formFieldProperty11 = null;
            FormFieldProperty formFieldProperty12 = null;
            FormFieldProperty formFieldProperty13 = null;
            FormFieldProperty formFieldProperty14 = null;
            DropDownFieldProperty dropDownFieldProperty6 = null;
            TLValuationClaimModel tLValuationClaimModel3 = null;
            while (z3) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        lazyArr2 = lazyArr2;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 0:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 |= 1;
                        lazyArr2 = lazyArr2;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 1:
                        i2 |= 2;
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        lazyArr2 = lazyArr2;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 2:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                        i2 |= 4;
                        lazyArr2 = lazyArr2;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 3:
                        tLValuationClaimModel3 = (TLValuationClaimModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, TLValuationClaimModel$$serializer.INSTANCE, tLValuationClaimModel3);
                        i2 |= 8;
                        lazyArr2 = lazyArr2;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 4:
                        Lazy[] lazyArr3 = lazyArr2;
                        dropDownFieldProperty5 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr3[i9].getValue(), dropDownFieldProperty5);
                        i2 |= 16;
                        lazyArr2 = lazyArr3;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 5:
                        Lazy[] lazyArr4 = lazyArr2;
                        formFieldProperty10 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr4[i7].getValue(), formFieldProperty10);
                        i2 |= 32;
                        lazyArr2 = lazyArr4;
                        i6 = 6;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 6:
                        Lazy[] lazyArr5 = lazyArr2;
                        dropDownFieldProperty6 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr5[i6].getValue(), dropDownFieldProperty6);
                        i2 |= 64;
                        lazyArr2 = lazyArr5;
                        i5 = 7;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 7:
                        Lazy[] lazyArr6 = lazyArr2;
                        formFieldProperty13 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr6[i5].getValue(), formFieldProperty13);
                        i2 |= 128;
                        lazyArr2 = lazyArr6;
                        i8 = 8;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 8:
                        Lazy[] lazyArr7 = lazyArr2;
                        formFieldProperty12 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr7[i8].getValue(), formFieldProperty12);
                        i2 |= 256;
                        lazyArr2 = lazyArr7;
                        i4 = 9;
                        i3 = 10;
                        break;
                    case 9:
                        Lazy[] lazyArr8 = lazyArr2;
                        formFieldProperty11 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr8[i4].getValue(), formFieldProperty11);
                        i2 |= 512;
                        lazyArr2 = lazyArr8;
                        i3 = 10;
                        break;
                    case 10:
                        lazyArr = lazyArr2;
                        formFieldProperty14 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), formFieldProperty14);
                        i2 |= 1024;
                        lazyArr2 = lazyArr;
                        break;
                    case 11:
                        lazyArr = lazyArr2;
                        formFieldValidationError5 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, FormFieldValidationError$$serializer.INSTANCE, formFieldValidationError5);
                        i2 |= 2048;
                        lazyArr2 = lazyArr;
                        break;
                    case 12:
                        formFieldValidationError4 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, FormFieldValidationError$$serializer.INSTANCE, formFieldValidationError4);
                        i2 |= 4096;
                        lazyArr2 = lazyArr2;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            FormFieldProperty formFieldProperty15 = formFieldProperty12;
            dropDownFieldProperty = dropDownFieldProperty5;
            str = strDecodeStringElement2;
            formFieldProperty = formFieldProperty11;
            tLValuationClaimModel = tLValuationClaimModel3;
            formFieldProperty2 = formFieldProperty15;
            formFieldValidationError = formFieldValidationError4;
            formFieldValidationError2 = formFieldValidationError5;
            formFieldProperty3 = formFieldProperty14;
            dropDownFieldProperty2 = dropDownFieldProperty6;
            z = zDecodeBooleanElement3;
            z2 = zDecodeBooleanElement4;
            formFieldProperty4 = formFieldProperty13;
            formFieldProperty5 = formFieldProperty10;
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TLValuationRefurbishmentDetailModel(i, str, z2, z, tLValuationClaimModel, dropDownFieldProperty, formFieldProperty5, dropDownFieldProperty2, formFieldProperty4, formFieldProperty2, formFieldProperty, formFieldProperty3, formFieldValidationError2, formFieldValidationError, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TLValuationRefurbishmentDetailModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TLValuationRefurbishmentDetailModel.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
