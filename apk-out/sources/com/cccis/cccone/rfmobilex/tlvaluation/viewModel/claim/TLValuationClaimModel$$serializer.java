package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim;

import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$serializer;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.LinkHeader;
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

/* JADX INFO: compiled from: TLValuationClaimModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TLValuationClaimModel$$serializer implements GeneratedSerializer<TLValuationClaimModel> {
    public static final TLValuationClaimModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TLValuationClaimModel$$serializer tLValuationClaimModel$$serializer = new TLValuationClaimModel$$serializer();
        INSTANCE = tLValuationClaimModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel", tLValuationClaimModel$$serializer, 17);
        pluginGeneratedSerialDescriptor.addElement(LinkHeader.Parameters.Title, true);
        pluginGeneratedSerialDescriptor.addElement("isCompleted", true);
        pluginGeneratedSerialDescriptor.addElement("insuranceCompany", false);
        pluginGeneratedSerialDescriptor.addElement("city", false);
        pluginGeneratedSerialDescriptor.addElement(RemoteConfigConstants.ResponseFieldKey.STATE, false);
        pluginGeneratedSerialDescriptor.addElement("zip", false);
        pluginGeneratedSerialDescriptor.addElement("claimNumber", false);
        pluginGeneratedSerialDescriptor.addElement("adjusterFirstName", false);
        pluginGeneratedSerialDescriptor.addElement("adjusterLastName", false);
        pluginGeneratedSerialDescriptor.addElement("adjusterEmail", false);
        pluginGeneratedSerialDescriptor.addElement("adjusterPhoneNumber", false);
        pluginGeneratedSerialDescriptor.addElement("phoneType", false);
        pluginGeneratedSerialDescriptor.addElement("lossType", false);
        pluginGeneratedSerialDescriptor.addElement("lossDate", false);
        pluginGeneratedSerialDescriptor.addElement("lossTime", false);
        pluginGeneratedSerialDescriptor.addElement("insuranceContact", false);
        pluginGeneratedSerialDescriptor.addElement("adjusterContact", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TLValuationClaimModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TLValuationClaimModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[2].getValue(), lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), lazyArr[10].getValue(), lazyArr[11].getValue(), lazyArr[12].getValue(), lazyArr[13].getValue(), lazyArr[14].getValue(), BuiltinSerializersKt.getNullable(InsuranceContact$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StandardContact$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TLValuationClaimModel deserialize(Decoder decoder) {
        int i;
        DropDownFieldProperty dropDownFieldProperty;
        FormFieldProperty formFieldProperty;
        FormFieldProperty formFieldProperty2;
        FormFieldProperty formFieldProperty3;
        InsuranceContact insuranceContact;
        FormFieldProperty formFieldProperty4;
        String str;
        FormFieldProperty formFieldProperty5;
        StandardContact standardContact;
        boolean z;
        FormFieldProperty formFieldProperty6;
        FormFieldProperty formFieldProperty7;
        FormFieldProperty formFieldProperty8;
        FormFieldProperty formFieldProperty9;
        FormFieldProperty formFieldProperty10;
        FormFieldProperty formFieldProperty11;
        FormFieldProperty formFieldProperty12;
        FormFieldProperty formFieldProperty13;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TLValuationClaimModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            FormFieldProperty formFieldProperty14 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            FormFieldProperty formFieldProperty15 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            FormFieldProperty formFieldProperty16 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            FormFieldProperty formFieldProperty17 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            FormFieldProperty formFieldProperty18 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            FormFieldProperty formFieldProperty19 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            FormFieldProperty formFieldProperty20 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            FormFieldProperty formFieldProperty21 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            FormFieldProperty formFieldProperty22 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty2 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            FormFieldProperty formFieldProperty23 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            FormFieldProperty formFieldProperty24 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            FormFieldProperty formFieldProperty25 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            i = 131071;
            insuranceContact = (InsuranceContact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, InsuranceContact$$serializer.INSTANCE, null);
            formFieldProperty12 = formFieldProperty16;
            standardContact = (StandardContact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StandardContact$$serializer.INSTANCE, null);
            formFieldProperty8 = formFieldProperty22;
            formFieldProperty = formFieldProperty21;
            formFieldProperty4 = formFieldProperty25;
            formFieldProperty5 = formFieldProperty24;
            formFieldProperty10 = formFieldProperty23;
            dropDownFieldProperty = dropDownFieldProperty2;
            str = strDecodeStringElement;
            formFieldProperty2 = formFieldProperty20;
            formFieldProperty3 = formFieldProperty19;
            formFieldProperty7 = formFieldProperty18;
            formFieldProperty11 = formFieldProperty17;
            formFieldProperty9 = formFieldProperty15;
            formFieldProperty6 = formFieldProperty14;
            z = zDecodeBooleanElement;
        } else {
            boolean zDecodeBooleanElement2 = false;
            int i3 = 4;
            int i4 = 8;
            int i5 = 2;
            boolean z2 = true;
            StandardContact standardContact2 = null;
            FormFieldProperty formFieldProperty26 = null;
            FormFieldProperty formFieldProperty27 = null;
            FormFieldProperty formFieldProperty28 = null;
            FormFieldProperty formFieldProperty29 = null;
            String strDecodeStringElement2 = null;
            FormFieldProperty formFieldProperty30 = null;
            FormFieldProperty formFieldProperty31 = null;
            InsuranceContact insuranceContact2 = null;
            int i6 = 10;
            int i7 = 9;
            int i8 = 7;
            int i9 = 6;
            int i10 = 5;
            int i11 = 3;
            i = 0;
            FormFieldProperty formFieldProperty32 = null;
            FormFieldProperty formFieldProperty33 = null;
            DropDownFieldProperty dropDownFieldProperty3 = null;
            FormFieldProperty formFieldProperty34 = null;
            FormFieldProperty formFieldProperty35 = null;
            FormFieldProperty formFieldProperty36 = null;
            FormFieldProperty formFieldProperty37 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        formFieldProperty32 = formFieldProperty32;
                        standardContact2 = standardContact2;
                        i5 = 2;
                        i11 = 3;
                        i3 = 4;
                        i10 = 5;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 0:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        formFieldProperty32 = formFieldProperty32;
                        standardContact2 = standardContact2;
                        i5 = 2;
                        i11 = 3;
                        i3 = 4;
                        i10 = 5;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 1:
                        formFieldProperty13 = formFieldProperty32;
                        i2 = i5;
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i |= 2;
                        i11 = 3;
                        i3 = 4;
                        i10 = 5;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        i5 = i2;
                        formFieldProperty32 = formFieldProperty13;
                        standardContact2 = standardContact2;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 2:
                        FormFieldProperty formFieldProperty38 = formFieldProperty32;
                        DeserializationStrategy deserializationStrategy = (DeserializationStrategy) lazyArr[i5].getValue();
                        i2 = i5;
                        formFieldProperty13 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, deserializationStrategy, formFieldProperty38);
                        i |= 4;
                        formFieldProperty30 = formFieldProperty30;
                        i11 = 3;
                        i3 = 4;
                        i10 = 5;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        i5 = i2;
                        formFieldProperty32 = formFieldProperty13;
                        standardContact2 = standardContact2;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 3:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty29 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), formFieldProperty29);
                        i |= 8;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i3 = 4;
                        i10 = 5;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 4:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty28 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), formFieldProperty28);
                        i |= 16;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i10 = 5;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 5:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty37 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), formFieldProperty37);
                        i |= 32;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i9 = 6;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 6:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty26 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), formFieldProperty26);
                        i |= 64;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i8 = 7;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 7:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty36 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), formFieldProperty36);
                        i |= 128;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i4 = 8;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 8:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty35 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), formFieldProperty35);
                        i |= 256;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i7 = 9;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 9:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty34 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), formFieldProperty34);
                        i |= 512;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        i6 = 10;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 10:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty27 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), formFieldProperty27);
                        i |= 1024;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 11:
                        insuranceContact2 = insuranceContact2;
                        dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), dropDownFieldProperty3);
                        i |= 2048;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 12:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty33 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), formFieldProperty33);
                        i |= 4096;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 13:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty30 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), formFieldProperty30);
                        i |= 8192;
                        formFieldProperty31 = formFieldProperty31;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 14:
                        insuranceContact2 = insuranceContact2;
                        formFieldProperty31 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), formFieldProperty31);
                        i |= 16384;
                        standardContact2 = standardContact2;
                        formFieldProperty32 = formFieldProperty32;
                        insuranceContact2 = insuranceContact2;
                        break;
                    case 15:
                        i |= 32768;
                        standardContact2 = standardContact2;
                        insuranceContact2 = (InsuranceContact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, InsuranceContact$$serializer.INSTANCE, insuranceContact2);
                        formFieldProperty32 = formFieldProperty32;
                        break;
                    case 16:
                        standardContact2 = (StandardContact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StandardContact$$serializer.INSTANCE, standardContact2);
                        i |= 65536;
                        formFieldProperty32 = formFieldProperty32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            dropDownFieldProperty = dropDownFieldProperty3;
            formFieldProperty = formFieldProperty34;
            formFieldProperty2 = formFieldProperty35;
            formFieldProperty3 = formFieldProperty36;
            insuranceContact = insuranceContact2;
            formFieldProperty4 = formFieldProperty31;
            str = strDecodeStringElement2;
            formFieldProperty5 = formFieldProperty30;
            standardContact = standardContact2;
            z = zDecodeBooleanElement2;
            formFieldProperty6 = formFieldProperty32;
            formFieldProperty7 = formFieldProperty26;
            formFieldProperty8 = formFieldProperty27;
            formFieldProperty9 = formFieldProperty29;
            formFieldProperty10 = formFieldProperty33;
            formFieldProperty11 = formFieldProperty37;
            formFieldProperty12 = formFieldProperty28;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TLValuationClaimModel(i, str, z, formFieldProperty6, formFieldProperty9, formFieldProperty12, formFieldProperty11, formFieldProperty7, formFieldProperty3, formFieldProperty2, formFieldProperty, formFieldProperty8, dropDownFieldProperty, formFieldProperty10, formFieldProperty5, formFieldProperty4, insuranceContact, standardContact, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TLValuationClaimModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TLValuationClaimModel.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
