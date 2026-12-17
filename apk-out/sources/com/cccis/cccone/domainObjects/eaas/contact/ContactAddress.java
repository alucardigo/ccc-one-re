package com.cccis.cccone.domainObjects.eaas.contact;

import androidx.autofill.HintConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ContactAddress.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fB\u007f\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u007f\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0005HÖ\u0081\u0004J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u0006;"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;", "", "type", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddressType;", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "", "streetAddress2", "city", "stateCode", "zip", "zipExtension", "county", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "<init>", "(Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddressType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/eaas/contact/ContactAddressType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddressType;", "getStreetAddress", "()Ljava/lang/String;", "getStreetAddress2", "getCity", "getStateCode", "getZip", "getZipExtension", "getCounty", "getCountryCode", "getEmailAddress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ContactAddress {
    private final String city;
    private final String countryCode;
    private final String county;
    private final String emailAddress;
    private final String stateCode;
    private final String streetAddress;
    private final String streetAddress2;
    private final ContactAddressType type;
    private final String zip;
    private final String zipExtension;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.ContactAddress$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactAddress._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null};

    public ContactAddress() {
        this((ContactAddressType) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ContactAddressType.INSTANCE.serializer();
    }

    public static /* synthetic */ ContactAddress copy$default(ContactAddress contactAddress, ContactAddressType contactAddressType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            contactAddressType = contactAddress.type;
        }
        if ((i & 2) != 0) {
            str = contactAddress.streetAddress;
        }
        if ((i & 4) != 0) {
            str2 = contactAddress.streetAddress2;
        }
        if ((i & 8) != 0) {
            str3 = contactAddress.city;
        }
        if ((i & 16) != 0) {
            str4 = contactAddress.stateCode;
        }
        if ((i & 32) != 0) {
            str5 = contactAddress.zip;
        }
        if ((i & 64) != 0) {
            str6 = contactAddress.zipExtension;
        }
        if ((i & 128) != 0) {
            str7 = contactAddress.county;
        }
        if ((i & 256) != 0) {
            str8 = contactAddress.countryCode;
        }
        if ((i & 512) != 0) {
            str9 = contactAddress.emailAddress;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str4;
        String str15 = str5;
        return contactAddress.copy(contactAddressType, str, str2, str3, str14, str15, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContactAddressType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStreetAddress() {
        return this.streetAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStreetAddress2() {
        return this.streetAddress2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getZip() {
        return this.zip;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getZipExtension() {
        return this.zipExtension;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCounty() {
        return this.county;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final ContactAddress copy(ContactAddressType type, String streetAddress, String streetAddress2, String city, String stateCode, String zip, String zipExtension, String county, String countryCode, String emailAddress) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ContactAddress(type, streetAddress, streetAddress2, city, stateCode, zip, zipExtension, county, countryCode, emailAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactAddress)) {
            return false;
        }
        ContactAddress contactAddress = (ContactAddress) other;
        return this.type == contactAddress.type && Intrinsics.areEqual(this.streetAddress, contactAddress.streetAddress) && Intrinsics.areEqual(this.streetAddress2, contactAddress.streetAddress2) && Intrinsics.areEqual(this.city, contactAddress.city) && Intrinsics.areEqual(this.stateCode, contactAddress.stateCode) && Intrinsics.areEqual(this.zip, contactAddress.zip) && Intrinsics.areEqual(this.zipExtension, contactAddress.zipExtension) && Intrinsics.areEqual(this.county, contactAddress.county) && Intrinsics.areEqual(this.countryCode, contactAddress.countryCode) && Intrinsics.areEqual(this.emailAddress, contactAddress.emailAddress);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.streetAddress;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.streetAddress2;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stateCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.zip;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zipExtension;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.county;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.countryCode;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.emailAddress;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ContactAddress(type=" + this.type + ", streetAddress=" + this.streetAddress + ", streetAddress2=" + this.streetAddress2 + ", city=" + this.city + ", stateCode=" + this.stateCode + ", zip=" + this.zip + ", zipExtension=" + this.zipExtension + ", county=" + this.county + ", countryCode=" + this.countryCode + ", emailAddress=" + this.emailAddress + ")";
    }

    /* JADX INFO: compiled from: ContactAddress.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ContactAddress> serializer() {
            return ContactAddress$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ContactAddress(int i, ContactAddressType contactAddressType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, SerializationConstructorMarker serializationConstructorMarker) {
        this.type = (i & 1) == 0 ? ContactAddressType.HOME : contactAddressType;
        if ((i & 2) == 0) {
            this.streetAddress = null;
        } else {
            this.streetAddress = str;
        }
        if ((i & 4) == 0) {
            this.streetAddress2 = null;
        } else {
            this.streetAddress2 = str2;
        }
        if ((i & 8) == 0) {
            this.city = null;
        } else {
            this.city = str3;
        }
        if ((i & 16) == 0) {
            this.stateCode = null;
        } else {
            this.stateCode = str4;
        }
        if ((i & 32) == 0) {
            this.zip = null;
        } else {
            this.zip = str5;
        }
        if ((i & 64) == 0) {
            this.zipExtension = null;
        } else {
            this.zipExtension = str6;
        }
        if ((i & 128) == 0) {
            this.county = null;
        } else {
            this.county = str7;
        }
        if ((i & 256) == 0) {
            this.countryCode = null;
        } else {
            this.countryCode = str8;
        }
        if ((i & 512) == 0) {
            this.emailAddress = null;
        } else {
            this.emailAddress = str9;
        }
    }

    public ContactAddress(ContactAddressType type, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.streetAddress = str;
        this.streetAddress2 = str2;
        this.city = str3;
        this.stateCode = str4;
        this.zip = str5;
        this.zipExtension = str6;
        this.county = str7;
        this.countryCode = str8;
        this.emailAddress = str9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(ContactAddress self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != ContactAddressType.HOME) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.streetAddress != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.streetAddress);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.streetAddress2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.streetAddress2);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.city != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.city);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.stateCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.stateCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.zip != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.zip);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.zipExtension != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.zipExtension);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.county != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.county);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.countryCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.countryCode);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.emailAddress == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.emailAddress);
    }

    public /* synthetic */ ContactAddress(ContactAddressType contactAddressType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ContactAddressType.HOME : contactAddressType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9);
    }

    public final ContactAddressType getType() {
        return this.type;
    }

    public final String getStreetAddress() {
        return this.streetAddress;
    }

    public final String getStreetAddress2() {
        return this.streetAddress2;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final String getZip() {
        return this.zip;
    }

    public final String getZipExtension() {
        return this.zipExtension;
    }

    public final String getCounty() {
        return this.county;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }
}
