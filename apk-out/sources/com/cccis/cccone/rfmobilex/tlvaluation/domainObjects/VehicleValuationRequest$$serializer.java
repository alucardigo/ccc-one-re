package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: VehicleValuationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class VehicleValuationRequest$$serializer implements GeneratedSerializer<VehicleValuationRequest> {
    public static final VehicleValuationRequest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        VehicleValuationRequest$$serializer vehicleValuationRequest$$serializer = new VehicleValuationRequest$$serializer();
        INSTANCE = vehicleValuationRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest", vehicleValuationRequest$$serializer, 29);
        pluginGeneratedSerialDescriptor.addElement("userProfile", true);
        pluginGeneratedSerialDescriptor.addElement("zip", true);
        pluginGeneratedSerialDescriptor.addElement("salvageName", true);
        pluginGeneratedSerialDescriptor.addElement("isPriceTrends", true);
        pluginGeneratedSerialDescriptor.addElement("priceTrendsSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("isVehicleHistory", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleHistorySpecified", true);
        pluginGeneratedSerialDescriptor.addElement("isRecallInfo", true);
        pluginGeneratedSerialDescriptor.addElement("recallInfoSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("instructions", true);
        pluginGeneratedSerialDescriptor.addElement("quickCommNoteText", true);
        pluginGeneratedSerialDescriptor.addElement("vehValNumber", true);
        pluginGeneratedSerialDescriptor.addElement("vehValDate", true);
        pluginGeneratedSerialDescriptor.addElement("vehValDateSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("valueResponseIndicator", true);
        pluginGeneratedSerialDescriptor.addElement("responseIndicatorSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("isSubmitted", true);
        pluginGeneratedSerialDescriptor.addElement("submittedSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("isLeasedVehicle", true);
        pluginGeneratedSerialDescriptor.addElement("leasedVehicleSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("isThirdParty", true);
        pluginGeneratedSerialDescriptor.addElement("isSendWFforTL", true);
        pluginGeneratedSerialDescriptor.addElement("sendWFforTLSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("isSendDeductible", true);
        pluginGeneratedSerialDescriptor.addElement("sendDeductibleSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("userTax", true);
        pluginGeneratedSerialDescriptor.addElement("isUserTaxOverride", true);
        pluginGeneratedSerialDescriptor.addElement("userTaxOverrideSpecified", true);
        pluginGeneratedSerialDescriptor.addElement("valuationUniqueReferenceId", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private VehicleValuationRequest$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(TotalLossUserProfile$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) VehicleValuationRequest.$childSerializers[12].getValue()), BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final VehicleValuationRequest deserialize(Decoder decoder) {
        int i;
        LocalDateTime localDateTime;
        String str;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        String str4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str5;
        String str6;
        boolean z11;
        boolean z12;
        boolean z13;
        TotalLossUserProfile totalLossUserProfile;
        boolean z14;
        String str7;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = VehicleValuationRequest.$childSerializers;
        int i4 = 10;
        char c = '\t';
        boolean zDecodeBooleanElement = false;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            TotalLossUserProfile totalLossUserProfile2 = (TotalLossUserProfile) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, TotalLossUserProfile$$serializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            boolean zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 14);
            boolean zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            boolean zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
            boolean zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
            boolean zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
            boolean zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
            boolean zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
            boolean zDecodeBooleanElement15 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 21);
            boolean zDecodeBooleanElement16 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
            boolean zDecodeBooleanElement17 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 23);
            boolean zDecodeBooleanElement18 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 24);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 25, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement19 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 26);
            boolean zDecodeBooleanElement20 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 27);
            i = 536870911;
            str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 28, StringSerializer.INSTANCE, null);
            z2 = zDecodeBooleanElement20;
            z19 = zDecodeBooleanElement9;
            z11 = zDecodeBooleanElement16;
            z8 = zDecodeBooleanElement17;
            totalLossUserProfile = totalLossUserProfile2;
            z16 = zDecodeBooleanElement18;
            z7 = zDecodeBooleanElement19;
            str7 = str13;
            z9 = zDecodeBooleanElement14;
            z12 = zDecodeBooleanElement13;
            i2 = iDecodeIntElement;
            str3 = str10;
            z10 = zDecodeBooleanElement11;
            z13 = zDecodeBooleanElement10;
            localDateTime = localDateTime2;
            str5 = str8;
            z14 = zDecodeBooleanElement2;
            z = zDecodeBooleanElement7;
            str = str11;
            z4 = zDecodeBooleanElement6;
            z18 = zDecodeBooleanElement12;
            z3 = zDecodeBooleanElement5;
            z6 = zDecodeBooleanElement3;
            str6 = str9;
            z17 = zDecodeBooleanElement15;
            str2 = str12;
            z5 = zDecodeBooleanElement8;
            z15 = zDecodeBooleanElement4;
        } else {
            i = 0;
            boolean z20 = true;
            boolean zDecodeBooleanElement21 = false;
            boolean zDecodeBooleanElement22 = false;
            boolean zDecodeBooleanElement23 = false;
            boolean zDecodeBooleanElement24 = false;
            boolean zDecodeBooleanElement25 = false;
            boolean zDecodeBooleanElement26 = false;
            boolean zDecodeBooleanElement27 = false;
            boolean zDecodeBooleanElement28 = false;
            boolean zDecodeBooleanElement29 = false;
            boolean zDecodeBooleanElement30 = false;
            boolean zDecodeBooleanElement31 = false;
            boolean zDecodeBooleanElement32 = false;
            boolean zDecodeBooleanElement33 = false;
            boolean zDecodeBooleanElement34 = false;
            boolean zDecodeBooleanElement35 = false;
            int iDecodeIntElement2 = 0;
            boolean zDecodeBooleanElement36 = false;
            boolean zDecodeBooleanElement37 = false;
            String str14 = null;
            LocalDateTime localDateTime3 = null;
            String str15 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            String str19 = null;
            TotalLossUserProfile totalLossUserProfile3 = null;
            String str20 = null;
            boolean zDecodeBooleanElement38 = false;
            while (z20) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z20 = false;
                        str14 = str14;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 0:
                        totalLossUserProfile3 = (TotalLossUserProfile) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, TotalLossUserProfile$$serializer.INSTANCE, totalLossUserProfile3);
                        i |= 1;
                        str14 = str14;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 1:
                        i |= 2;
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str20);
                        i4 = 10;
                        c = '\t';
                        break;
                    case 2:
                        str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str14);
                        i |= 4;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 3:
                        zDecodeBooleanElement31 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i |= 8;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 4:
                        zDecodeBooleanElement32 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i |= 16;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 5:
                        zDecodeBooleanElement30 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i |= 32;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 6:
                        zDecodeBooleanElement35 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                        i |= 64;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 7:
                        zDecodeBooleanElement36 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i |= 128;
                        i4 = 10;
                        c = '\t';
                        break;
                    case 8:
                        zDecodeBooleanElement33 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i |= 256;
                        c = c;
                        i4 = 10;
                        break;
                    case 9:
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str17);
                        i |= 512;
                        c = '\t';
                        i4 = 10;
                        break;
                    case 10:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, StringSerializer.INSTANCE, str15);
                        i |= 1024;
                        c = '\t';
                        break;
                    case 11:
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str16);
                        i |= 2048;
                        c = '\t';
                        break;
                    case 12:
                        localDateTime3 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), localDateTime3);
                        i |= 4096;
                        c = '\t';
                        break;
                    case 13:
                        zDecodeBooleanElement37 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
                        i |= 8192;
                        c = '\t';
                        break;
                    case 14:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 14);
                        i |= 16384;
                        c = '\t';
                        break;
                    case 15:
                        i |= 32768;
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        c = '\t';
                        break;
                    case 16:
                        i |= 65536;
                        zDecodeBooleanElement38 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
                        c = '\t';
                        break;
                    case 17:
                        i |= 131072;
                        zDecodeBooleanElement21 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 17);
                        c = '\t';
                        break;
                    case 18:
                        zDecodeBooleanElement22 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
                        i |= 262144;
                        c = '\t';
                        break;
                    case 19:
                        zDecodeBooleanElement23 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
                        i |= 524288;
                        c = '\t';
                        break;
                    case 20:
                        zDecodeBooleanElement24 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
                        i3 = 1048576;
                        i |= i3;
                        c = '\t';
                        break;
                    case 21:
                        zDecodeBooleanElement25 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 21);
                        i3 = 2097152;
                        i |= i3;
                        c = '\t';
                        break;
                    case 22:
                        zDecodeBooleanElement26 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 22);
                        i3 = 4194304;
                        i |= i3;
                        c = '\t';
                        break;
                    case 23:
                        zDecodeBooleanElement27 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 23);
                        i3 = 8388608;
                        i |= i3;
                        c = '\t';
                        break;
                    case 24:
                        zDecodeBooleanElement28 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 24);
                        i3 = 16777216;
                        i |= i3;
                        c = '\t';
                        break;
                    case 25:
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 25, StringSerializer.INSTANCE, str19);
                        i3 = GroupFlagsKt.HasAuxSlotFlag;
                        i |= i3;
                        c = '\t';
                        break;
                    case 26:
                        zDecodeBooleanElement29 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 26);
                        i3 = 67108864;
                        i |= i3;
                        c = '\t';
                        break;
                    case 27:
                        zDecodeBooleanElement34 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 27);
                        i3 = GroupFlagsKt.HasRecompositionRequiredFlag;
                        i |= i3;
                        c = '\t';
                        break;
                    case 28:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 28, StringSerializer.INSTANCE, str18);
                        i3 = 268435456;
                        i |= i3;
                        c = '\t';
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            localDateTime = localDateTime3;
            str = str15;
            str2 = str16;
            str3 = str17;
            z = zDecodeBooleanElement33;
            z2 = zDecodeBooleanElement34;
            z3 = zDecodeBooleanElement35;
            i2 = iDecodeIntElement2;
            z4 = zDecodeBooleanElement36;
            z5 = zDecodeBooleanElement37;
            str4 = str18;
            z6 = zDecodeBooleanElement32;
            z7 = zDecodeBooleanElement29;
            z8 = zDecodeBooleanElement27;
            z9 = zDecodeBooleanElement24;
            z10 = zDecodeBooleanElement21;
            str5 = str20;
            str6 = str14;
            z11 = zDecodeBooleanElement26;
            z12 = zDecodeBooleanElement23;
            z13 = zDecodeBooleanElement38;
            totalLossUserProfile = totalLossUserProfile3;
            z14 = zDecodeBooleanElement31;
            str7 = str19;
            z15 = zDecodeBooleanElement30;
            z16 = zDecodeBooleanElement28;
            z17 = zDecodeBooleanElement25;
            z18 = zDecodeBooleanElement22;
            z19 = zDecodeBooleanElement;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new VehicleValuationRequest(i, totalLossUserProfile, str5, str6, z14, z6, z15, z3, z4, z, str3, str, str2, localDateTime, z5, i2, z19, z13, z10, z18, z12, z9, z17, z11, z8, z16, str7, z7, z2, str4, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, VehicleValuationRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        VehicleValuationRequest.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
