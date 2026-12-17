package com.cccis.cccone.domainObjects.eaas.contact;

import java.util.List;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: StandardContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/eaas/contact/StandardContact.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class StandardContact$$serializer implements GeneratedSerializer<StandardContact> {
    public static final StandardContact$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        StandardContact$$serializer standardContact$$serializer = new StandardContact$$serializer();
        INSTANCE = standardContact$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.eaas.contact.StandardContact", standardContact$$serializer, 19);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("contactType", true);
        pluginGeneratedSerialDescriptor.addElement("isPreferred", true);
        pluginGeneratedSerialDescriptor.addElement("clientId", true);
        pluginGeneratedSerialDescriptor.addElement("companyName", true);
        pluginGeneratedSerialDescriptor.addElement("firstName", true);
        pluginGeneratedSerialDescriptor.addElement("lastName", true);
        pluginGeneratedSerialDescriptor.addElement("salutation", true);
        pluginGeneratedSerialDescriptor.addElement("email", true);
        pluginGeneratedSerialDescriptor.addElement("note", true);
        pluginGeneratedSerialDescriptor.addElement("addresses", true);
        pluginGeneratedSerialDescriptor.addElement("primaryPhoneNumber", true);
        pluginGeneratedSerialDescriptor.addElement("alternatePhoneNumber1", true);
        pluginGeneratedSerialDescriptor.addElement("alternatePhoneNumber2", true);
        pluginGeneratedSerialDescriptor.addElement("alternatePhoneNumber3", true);
        pluginGeneratedSerialDescriptor.addElement("callPlanId", true);
        pluginGeneratedSerialDescriptor.addElement("commPreferenceType", true);
        pluginGeneratedSerialDescriptor.addElement("consentNewlyGivenForTextMessages", true);
        pluginGeneratedSerialDescriptor.addElement("commPreferencePhoneIndex", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private StandardContact$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = StandardContact.$childSerializers;
        return new KSerializer[]{IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[1].getValue()), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[10].getValue(), BuiltinSerializersKt.getNullable(ContactPhoneInformation$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactPhoneInformation$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactPhoneInformation$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactPhoneInformation$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[16].getValue()), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final StandardContact deserialize(Decoder decoder) {
        String str;
        String str2;
        CommPreferenceType commPreferenceType;
        Integer num;
        ContactPhoneInformation contactPhoneInformation;
        Integer num2;
        List list;
        ContactPhoneInformation contactPhoneInformation2;
        ContactType contactType;
        ContactPhoneInformation contactPhoneInformation3;
        String str3;
        String str4;
        String str5;
        int i;
        String str6;
        int i2;
        Boolean bool;
        ContactPhoneInformation contactPhoneInformation4;
        String str7;
        boolean z;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = StandardContact.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
            ContactType contactType2 = (ContactType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            List list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            ContactPhoneInformation contactPhoneInformation5 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, ContactPhoneInformation$$serializer.INSTANCE, null);
            ContactPhoneInformation contactPhoneInformation6 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ContactPhoneInformation$$serializer.INSTANCE, null);
            ContactPhoneInformation contactPhoneInformation7 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ContactPhoneInformation$$serializer.INSTANCE, null);
            ContactPhoneInformation contactPhoneInformation8 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, ContactPhoneInformation$$serializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, IntSerializer.INSTANCE, null);
            CommPreferenceType commPreferenceType2 = (CommPreferenceType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), null);
            str4 = str9;
            i2 = 524287;
            str2 = str12;
            str6 = str11;
            bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, BooleanSerializer.INSTANCE, null);
            num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, IntSerializer.INSTANCE, null);
            str5 = str14;
            str3 = str10;
            commPreferenceType = commPreferenceType2;
            str7 = str8;
            str = str13;
            contactPhoneInformation4 = contactPhoneInformation7;
            contactPhoneInformation2 = contactPhoneInformation6;
            contactPhoneInformation = contactPhoneInformation8;
            contactPhoneInformation3 = contactPhoneInformation5;
            num = num3;
            list = list2;
            contactType = contactType2;
            z = zDecodeBooleanElement;
            i = iDecodeIntElement;
        } else {
            int i3 = 0;
            int iDecodeIntElement2 = 0;
            int i4 = 10;
            boolean z2 = true;
            Integer num4 = null;
            List list3 = null;
            String str15 = null;
            String str16 = null;
            ContactPhoneInformation contactPhoneInformation9 = null;
            String str17 = null;
            ContactPhoneInformation contactPhoneInformation10 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            ContactType contactType3 = null;
            ContactPhoneInformation contactPhoneInformation11 = null;
            ContactPhoneInformation contactPhoneInformation12 = null;
            Integer num5 = null;
            CommPreferenceType commPreferenceType3 = null;
            Boolean bool2 = null;
            boolean zDecodeBooleanElement2 = false;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        num4 = num4;
                        i4 = 10;
                        contactType3 = contactType3;
                        bool2 = bool2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        break;
                    case 0:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
                        i3 |= 1;
                        num4 = num4;
                        i4 = 10;
                        contactType3 = contactType3;
                        bool2 = bool2;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        break;
                    case 1:
                        contactType3 = (ContactType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), contactType3);
                        i3 |= 2;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 2:
                        bool2 = bool2;
                        i3 |= 4;
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                        num4 = num4;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 3:
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str17);
                        i3 |= 8;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 4:
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str16);
                        i3 |= 16;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 5:
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str21);
                        i3 |= 32;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 6:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str15);
                        i3 |= 64;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 7:
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str20);
                        i3 |= 128;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 8:
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str19);
                        i3 |= 256;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 9:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str18);
                        i3 |= 512;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        i4 = 10;
                        bool2 = bool2;
                        break;
                    case 10:
                        bool2 = bool2;
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), list3);
                        i3 |= 1024;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 11:
                        bool2 = bool2;
                        contactPhoneInformation10 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, ContactPhoneInformation$$serializer.INSTANCE, contactPhoneInformation10);
                        i3 |= 2048;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 12:
                        bool2 = bool2;
                        contactPhoneInformation9 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ContactPhoneInformation$$serializer.INSTANCE, contactPhoneInformation9);
                        i3 |= 4096;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 13:
                        bool2 = bool2;
                        contactPhoneInformation11 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ContactPhoneInformation$$serializer.INSTANCE, contactPhoneInformation11);
                        i3 |= 8192;
                        contactPhoneInformation12 = contactPhoneInformation12;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 14:
                        bool2 = bool2;
                        contactPhoneInformation12 = (ContactPhoneInformation) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, ContactPhoneInformation$$serializer.INSTANCE, contactPhoneInformation12);
                        i3 |= 16384;
                        num5 = num5;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 15:
                        bool2 = bool2;
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, IntSerializer.INSTANCE, num5);
                        i3 |= 32768;
                        commPreferenceType3 = commPreferenceType3;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 16:
                        bool2 = bool2;
                        commPreferenceType3 = (CommPreferenceType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), commPreferenceType3);
                        i3 |= 65536;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = bool2;
                        break;
                    case 17:
                        i3 |= 131072;
                        num4 = num4;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, BooleanSerializer.INSTANCE, bool2);
                        break;
                    case 18:
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, IntSerializer.INSTANCE, num4);
                        i3 |= 262144;
                        zDecodeBooleanElement2 = zDecodeBooleanElement2;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            boolean z3 = zDecodeBooleanElement2;
            String str22 = str20;
            str = str19;
            str2 = str22;
            commPreferenceType = commPreferenceType3;
            num = num5;
            contactPhoneInformation = contactPhoneInformation12;
            num2 = num4;
            list = list3;
            contactPhoneInformation2 = contactPhoneInformation9;
            contactType = contactType3;
            contactPhoneInformation3 = contactPhoneInformation10;
            str3 = str21;
            str4 = str16;
            str5 = str18;
            i = iDecodeIntElement2;
            str6 = str15;
            i2 = i3;
            bool = bool2;
            contactPhoneInformation4 = contactPhoneInformation11;
            str7 = str17;
            z = z3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new StandardContact(i2, i, contactType, z, str7, str4, str3, str6, str2, str, str5, list, contactPhoneInformation3, contactPhoneInformation2, contactPhoneInformation4, contactPhoneInformation, num, commPreferenceType, bool, num2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, StandardContact value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        StandardContact.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
