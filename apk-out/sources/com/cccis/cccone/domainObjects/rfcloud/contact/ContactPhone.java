package com.cccis.cccone.domainObjects.rfcloud.contact;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: ContactPhone.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;", "", ConditionData.NUMBER_VALUE, "", "extension", "phoneType", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNumber", "()Ljava/lang/String;", "getExtension", "getPhoneType", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ContactPhone {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String extension;
    private final String number;
    private final ContactPhoneType phoneType;

    public ContactPhone() {
        this((String) null, (String) null, (ContactPhoneType) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ContactPhone copy$default(ContactPhone contactPhone, String str, String str2, ContactPhoneType contactPhoneType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contactPhone.number;
        }
        if ((i & 2) != 0) {
            str2 = contactPhone.extension;
        }
        if ((i & 4) != 0) {
            contactPhoneType = contactPhone.phoneType;
        }
        return contactPhone.copy(str, str2, contactPhoneType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContactPhoneType getPhoneType() {
        return this.phoneType;
    }

    public final ContactPhone copy(String number, String extension, ContactPhoneType phoneType) {
        return new ContactPhone(number, extension, phoneType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactPhone)) {
            return false;
        }
        ContactPhone contactPhone = (ContactPhone) other;
        return Intrinsics.areEqual(this.number, contactPhone.number) && Intrinsics.areEqual(this.extension, contactPhone.extension) && this.phoneType == contactPhone.phoneType;
    }

    public int hashCode() {
        String str = this.number;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.extension;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ContactPhoneType contactPhoneType = this.phoneType;
        return iHashCode2 + (contactPhoneType != null ? contactPhoneType.hashCode() : 0);
    }

    public String toString() {
        return "ContactPhone(number=" + this.number + ", extension=" + this.extension + ", phoneType=" + this.phoneType + ")";
    }

    /* JADX INFO: compiled from: ContactPhone.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ContactPhone> serializer() {
            return ContactPhone$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ContactPhone(int i, String str, String str2, ContactPhoneType contactPhoneType, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.number = null;
        } else {
            this.number = str;
        }
        if ((i & 2) == 0) {
            this.extension = null;
        } else {
            this.extension = str2;
        }
        if ((i & 4) == 0) {
            this.phoneType = null;
        } else {
            this.phoneType = contactPhoneType;
        }
    }

    public ContactPhone(String str, String str2, ContactPhoneType contactPhoneType) {
        this.number = str;
        this.extension = str2;
        this.phoneType = contactPhoneType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(ContactPhone self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.number != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.number);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.extension != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.extension);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.phoneType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, ContactPhoneTypeSerializer.INSTANCE, self.phoneType);
    }

    public /* synthetic */ ContactPhone(String str, String str2, ContactPhoneType contactPhoneType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : contactPhoneType);
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final ContactPhoneType getPhoneType() {
        return this.phoneType;
    }
}
