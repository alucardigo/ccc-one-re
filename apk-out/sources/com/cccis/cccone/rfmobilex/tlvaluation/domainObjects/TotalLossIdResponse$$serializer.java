package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TotalLossIdResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TotalLossIdResponse$$serializer implements GeneratedSerializer<TotalLossIdResponse> {
    public static final TotalLossIdResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TotalLossIdResponse$$serializer totalLossIdResponse$$serializer = new TotalLossIdResponse$$serializer();
        INSTANCE = totalLossIdResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse", totalLossIdResponse$$serializer, 17);
        pluginGeneratedSerialDescriptor.addElement("totalLossId", false);
        pluginGeneratedSerialDescriptor.addElement("productType", true);
        pluginGeneratedSerialDescriptor.addElement("officeShortName", true);
        pluginGeneratedSerialDescriptor.addElement("optionSuperGroupCars", true);
        pluginGeneratedSerialDescriptor.addElement("optionSuperGroupTrucks", true);
        pluginGeneratedSerialDescriptor.addElement("taxCalcType", true);
        pluginGeneratedSerialDescriptor.addElement("conditionFlag", true);
        pluginGeneratedSerialDescriptor.addElement("refurbishmentsFlag", true);
        pluginGeneratedSerialDescriptor.addElement("conditionDescFlag", true);
        pluginGeneratedSerialDescriptor.addElement("conditionCommentFlag", false);
        pluginGeneratedSerialDescriptor.addElement("ecaCategoryType", true);
        pluginGeneratedSerialDescriptor.addElement("ecaRatingType", true);
        pluginGeneratedSerialDescriptor.addElement("isDefault", true);
        pluginGeneratedSerialDescriptor.addElement("returnValuation", true);
        pluginGeneratedSerialDescriptor.addElement("lastUpdated", true);
        pluginGeneratedSerialDescriptor.addElement("isActive", true);
        pluginGeneratedSerialDescriptor.addElement("notes", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TotalLossIdResponse$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TotalLossIdResponse.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[1].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), lazyArr[9].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[14].getValue()), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TotalLossIdResponse deserialize(Decoder decoder) {
        int i;
        String str;
        String str2;
        TotalLossConditionCommentsType totalLossConditionCommentsType;
        String str3;
        LocalDateTime localDateTime;
        String str4;
        boolean z;
        boolean z2;
        boolean z3;
        String str5;
        Boolean bool;
        String str6;
        String str7;
        String str8;
        CompanyProfileValuationClaimType companyProfileValuationClaimType;
        String str9;
        String str10;
        char c;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TotalLossIdResponse.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            CompanyProfileValuationClaimType companyProfileValuationClaimType2 = (CompanyProfileValuationClaimType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, null);
            TotalLossConditionCommentsType totalLossConditionCommentsType2 = (TotalLossConditionCommentsType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            str6 = str15;
            str10 = str11;
            bool = bool2;
            str8 = str14;
            str7 = str12;
            str = str13;
            localDateTime = localDateTime2;
            str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            z2 = zDecodeBooleanElement3;
            z = zDecodeBooleanElement2;
            z3 = zDecodeBooleanElement;
            i = 131071;
            str9 = str16;
            companyProfileValuationClaimType = companyProfileValuationClaimType2;
            str2 = str18;
            str5 = str17;
            str4 = strDecodeStringElement;
            totalLossConditionCommentsType = totalLossConditionCommentsType2;
        } else {
            String str19 = null;
            boolean z4 = true;
            i = 0;
            boolean zDecodeBooleanElement4 = false;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            int i2 = 9;
            String str20 = null;
            CompanyProfileValuationClaimType companyProfileValuationClaimType3 = null;
            String str21 = null;
            String str22 = null;
            Boolean bool3 = null;
            String str23 = null;
            String str24 = null;
            str = null;
            String str25 = null;
            TotalLossConditionCommentsType totalLossConditionCommentsType3 = null;
            String str26 = null;
            String strDecodeStringElement2 = null;
            LocalDateTime localDateTime3 = null;
            while (z4) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z4 = false;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        str19 = str19;
                        i2 = 9;
                        break;
                    case 0:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        str19 = str19;
                        i2 = 9;
                        break;
                    case 1:
                        str19 = str19;
                        companyProfileValuationClaimType3 = (CompanyProfileValuationClaimType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), companyProfileValuationClaimType3);
                        i |= 2;
                        str19 = str19;
                        i2 = 9;
                        break;
                    case 2:
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str20);
                        i |= 4;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 3:
                        str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str25);
                        i |= 8;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 4:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str);
                        i |= 16;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 5:
                        str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str26);
                        i |= 32;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 6:
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str24);
                        i |= 64;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 7:
                        str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str23);
                        i |= 128;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 8:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, bool3);
                        i |= 256;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        i2 = 9;
                        break;
                    case 9:
                        totalLossConditionCommentsType3 = (TotalLossConditionCommentsType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), totalLossConditionCommentsType3);
                        i |= 512;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 10:
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str21);
                        i |= 1024;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 11:
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str22);
                        i |= 2048;
                        str19 = str19;
                        localDateTime3 = localDateTime3;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 12:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
                        i |= 4096;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 13:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
                        i |= 8192;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 14:
                        localDateTime3 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), localDateTime3);
                        i |= 16384;
                        str19 = str19;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 15:
                        c = 16;
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        i |= 32768;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    case 16:
                        c = 16;
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str19);
                        i |= 65536;
                        companyProfileValuationClaimType3 = companyProfileValuationClaimType3;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str2 = str22;
            totalLossConditionCommentsType = totalLossConditionCommentsType3;
            str3 = str19;
            localDateTime = localDateTime3;
            str4 = strDecodeStringElement2;
            z = zDecodeBooleanElement4;
            z2 = zDecodeBooleanElement5;
            z3 = zDecodeBooleanElement6;
            str5 = str21;
            bool = bool3;
            str6 = str24;
            str7 = str25;
            str8 = str26;
            companyProfileValuationClaimType = companyProfileValuationClaimType3;
            str9 = str23;
            str10 = str20;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TotalLossIdResponse(i, str4, companyProfileValuationClaimType, str10, str7, str, str8, str6, str9, bool, totalLossConditionCommentsType, str5, str2, z3, z, localDateTime, z2, str3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TotalLossIdResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TotalLossIdResponse.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
