package com.cccis.cccone.domainObjects.rfcloud.workfile;

import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactCommunicationType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactCommunicationTypeSerializer;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhone;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhone$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactTypeSerializer;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactVehicleOwnerType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactVehicleOwnerTypeSerializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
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

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class WorkfileContact$$serializer implements GeneratedSerializer<WorkfileContact> {
    public static final WorkfileContact$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WorkfileContact$$serializer workfileContact$$serializer = new WorkfileContact$$serializer();
        INSTANCE = workfileContact$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact", workfileContact$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("isIndividual", true);
        pluginGeneratedSerialDescriptor.addElement("firstName", true);
        pluginGeneratedSerialDescriptor.addElement("lastName", true);
        pluginGeneratedSerialDescriptor.addElement("companyName", true);
        pluginGeneratedSerialDescriptor.addElement("email", true);
        pluginGeneratedSerialDescriptor.addElement("contactType", true);
        pluginGeneratedSerialDescriptor.addElement("primaryPhone", true);
        pluginGeneratedSerialDescriptor.addElement("primaryAddress", true);
        pluginGeneratedSerialDescriptor.addElement("secondaryPhone", true);
        pluginGeneratedSerialDescriptor.addElement("isPrimaryCustomer", true);
        pluginGeneratedSerialDescriptor.addElement("commPrefType", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleOwnerType", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private WorkfileContact$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactTypeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactPhone$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactAddress$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactPhone$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactCommunicationTypeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ContactVehicleOwnerTypeSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WorkfileContact deserialize(Decoder decoder) {
        int i;
        ContactCommunicationType contactCommunicationType;
        ContactAddress contactAddress;
        ContactPhone contactPhone;
        String str;
        Boolean bool;
        ContactType contactType;
        String str2;
        Integer num;
        String str3;
        boolean z;
        String str4;
        ContactVehicleOwnerType contactVehicleOwnerType;
        ContactPhone contactPhone2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Integer num2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            ContactType contactType2 = (ContactType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, ContactTypeSerializer.INSTANCE, null);
            ContactPhone contactPhone3 = (ContactPhone) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, ContactPhone$$serializer.INSTANCE, null);
            ContactAddress contactAddress2 = (ContactAddress) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, ContactAddress$$serializer.INSTANCE, null);
            ContactPhone contactPhone4 = (ContactPhone) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, ContactPhone$$serializer.INSTANCE, null);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, BooleanSerializer.INSTANCE, null);
            ContactCommunicationType contactCommunicationType2 = (ContactCommunicationType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, ContactCommunicationTypeSerializer.INSTANCE, null);
            z = zDecodeBooleanElement;
            num = num3;
            contactVehicleOwnerType = (ContactVehicleOwnerType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ContactVehicleOwnerTypeSerializer.INSTANCE, null);
            contactCommunicationType = contactCommunicationType2;
            bool = bool2;
            contactPhone2 = contactPhone4;
            contactPhone = contactPhone3;
            contactType = contactType2;
            str = str8;
            str4 = str6;
            contactAddress = contactAddress2;
            str2 = str7;
            str3 = str5;
            i = 8191;
        } else {
            boolean z2 = true;
            String str9 = null;
            ContactVehicleOwnerType contactVehicleOwnerType2 = null;
            ContactCommunicationType contactCommunicationType3 = null;
            ContactPhone contactPhone5 = null;
            ContactAddress contactAddress3 = null;
            ContactPhone contactPhone6 = null;
            String str10 = null;
            Boolean bool3 = null;
            ContactType contactType3 = null;
            String str11 = null;
            int i2 = 0;
            boolean zDecodeBooleanElement2 = false;
            String str12 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        str9 = str9;
                        break;
                    case 0:
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, num2);
                        i2 |= 1;
                        str9 = str9;
                        break;
                    case 1:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i2 |= 2;
                        num2 = num2;
                        break;
                    case 2:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str12);
                        i2 |= 4;
                        num2 = num2;
                        break;
                    case 3:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str9);
                        i2 |= 8;
                        num2 = num2;
                        break;
                    case 4:
                        str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str11);
                        i2 |= 16;
                        num2 = num2;
                        break;
                    case 5:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str10);
                        i2 |= 32;
                        num2 = num2;
                        break;
                    case 6:
                        contactType3 = (ContactType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, ContactTypeSerializer.INSTANCE, contactType3);
                        i2 |= 64;
                        num2 = num2;
                        break;
                    case 7:
                        contactPhone6 = (ContactPhone) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, ContactPhone$$serializer.INSTANCE, contactPhone6);
                        i2 |= 128;
                        num2 = num2;
                        break;
                    case 8:
                        contactAddress3 = (ContactAddress) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, ContactAddress$$serializer.INSTANCE, contactAddress3);
                        i2 |= 256;
                        num2 = num2;
                        break;
                    case 9:
                        contactPhone5 = (ContactPhone) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, ContactPhone$$serializer.INSTANCE, contactPhone5);
                        i2 |= 512;
                        num2 = num2;
                        break;
                    case 10:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, BooleanSerializer.INSTANCE, bool3);
                        i2 |= 1024;
                        num2 = num2;
                        break;
                    case 11:
                        contactCommunicationType3 = (ContactCommunicationType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, ContactCommunicationTypeSerializer.INSTANCE, contactCommunicationType3);
                        i2 |= 2048;
                        num2 = num2;
                        break;
                    case 12:
                        contactVehicleOwnerType2 = (ContactVehicleOwnerType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ContactVehicleOwnerTypeSerializer.INSTANCE, contactVehicleOwnerType2);
                        i2 |= 4096;
                        num2 = num2;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i2;
            contactCommunicationType = contactCommunicationType3;
            contactAddress = contactAddress3;
            contactPhone = contactPhone6;
            str = str10;
            bool = bool3;
            contactType = contactType3;
            str2 = str11;
            num = num2;
            str3 = str12;
            z = zDecodeBooleanElement2;
            str4 = str9;
            contactVehicleOwnerType = contactVehicleOwnerType2;
            contactPhone2 = contactPhone5;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WorkfileContact(i, num, z, str3, str4, str2, str, contactType, contactPhone, contactAddress, contactPhone2, bool, contactCommunicationType, contactVehicleOwnerType, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WorkfileContact value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WorkfileContact.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
