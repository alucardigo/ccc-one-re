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
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 T2\u00020\u0001:\u0002STB¡\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018B\u009b\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001cJ\u000e\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0005J\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u00109\u001a\u00020\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003J¨\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010FJ\u0014\u0010G\u001a\u00020\u00052\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010I\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010J\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020QH\u0001¢\u0006\u0002\bRR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010.\u001a\u0004\b\u0012\u0010-R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\"R\u0011\u00107\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010 ¨\u0006U"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "", "id", "", "isIndividual", "", "firstName", "", "lastName", "companyName", "email", "contactType", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactType;", "primaryPhone", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;", "primaryAddress", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;", "secondaryPhone", "isPrimaryCustomer", "commPrefType", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactCommunicationType;", "vehicleOwnerType", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactVehicleOwnerType;", "<init>", "(Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactType;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;Ljava/lang/Boolean;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactCommunicationType;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactVehicleOwnerType;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactType;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;Ljava/lang/Boolean;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactCommunicationType;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactVehicleOwnerType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getFirstName", "()Ljava/lang/String;", "getLastName", "getCompanyName", "getEmail", "getContactType", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactType;", "getPrimaryPhone", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;", "getPrimaryAddress", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;", "getSecondaryPhone", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCommPrefType", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactCommunicationType;", "getVehicleOwnerType", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactVehicleOwnerType;", "getDisplayName", "hidePII", "individualDisplayName", "getIndividualDisplayName", "isVehicleOwnerOrInsured", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactType;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;Ljava/lang/Boolean;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactCommunicationType;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactVehicleOwnerType;)Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileContact {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ContactCommunicationType commPrefType;
    private final String companyName;
    private final ContactType contactType;
    private final String email;
    private final String firstName;
    private final Integer id;
    private final boolean isIndividual;
    private final Boolean isPrimaryCustomer;
    private final String lastName;
    private final ContactAddress primaryAddress;
    private final ContactPhone primaryPhone;
    private final ContactPhone secondaryPhone;
    private final ContactVehicleOwnerType vehicleOwnerType;

    public WorkfileContact() {
        this((Integer) null, false, (String) null, (String) null, (String) null, (String) null, (ContactType) null, (ContactPhone) null, (ContactAddress) null, (ContactPhone) null, (Boolean) null, (ContactCommunicationType) null, (ContactVehicleOwnerType) null, 8191, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WorkfileContact copy$default(WorkfileContact workfileContact, Integer num, boolean z, String str, String str2, String str3, String str4, ContactType contactType, ContactPhone contactPhone, ContactAddress contactAddress, ContactPhone contactPhone2, Boolean bool, ContactCommunicationType contactCommunicationType, ContactVehicleOwnerType contactVehicleOwnerType, int i, Object obj) {
        if ((i & 1) != 0) {
            num = workfileContact.id;
        }
        return workfileContact.copy(num, (i & 2) != 0 ? workfileContact.isIndividual : z, (i & 4) != 0 ? workfileContact.firstName : str, (i & 8) != 0 ? workfileContact.lastName : str2, (i & 16) != 0 ? workfileContact.companyName : str3, (i & 32) != 0 ? workfileContact.email : str4, (i & 64) != 0 ? workfileContact.contactType : contactType, (i & 128) != 0 ? workfileContact.primaryPhone : contactPhone, (i & 256) != 0 ? workfileContact.primaryAddress : contactAddress, (i & 512) != 0 ? workfileContact.secondaryPhone : contactPhone2, (i & 1024) != 0 ? workfileContact.isPrimaryCustomer : bool, (i & 2048) != 0 ? workfileContact.commPrefType : contactCommunicationType, (i & 4096) != 0 ? workfileContact.vehicleOwnerType : contactVehicleOwnerType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ContactPhone getSecondaryPhone() {
        return this.secondaryPhone;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsPrimaryCustomer() {
        return this.isPrimaryCustomer;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ContactCommunicationType getCommPrefType() {
        return this.commPrefType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ContactVehicleOwnerType getVehicleOwnerType() {
        return this.vehicleOwnerType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ContactType getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ContactPhone getPrimaryPhone() {
        return this.primaryPhone;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ContactAddress getPrimaryAddress() {
        return this.primaryAddress;
    }

    public final WorkfileContact copy(Integer id, boolean isIndividual, String firstName, String lastName, String companyName, String email, ContactType contactType, ContactPhone primaryPhone, ContactAddress primaryAddress, ContactPhone secondaryPhone, Boolean isPrimaryCustomer, ContactCommunicationType commPrefType, ContactVehicleOwnerType vehicleOwnerType) {
        return new WorkfileContact(id, isIndividual, firstName, lastName, companyName, email, contactType, primaryPhone, primaryAddress, secondaryPhone, isPrimaryCustomer, commPrefType, vehicleOwnerType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileContact)) {
            return false;
        }
        WorkfileContact workfileContact = (WorkfileContact) other;
        return Intrinsics.areEqual(this.id, workfileContact.id) && this.isIndividual == workfileContact.isIndividual && Intrinsics.areEqual(this.firstName, workfileContact.firstName) && Intrinsics.areEqual(this.lastName, workfileContact.lastName) && Intrinsics.areEqual(this.companyName, workfileContact.companyName) && Intrinsics.areEqual(this.email, workfileContact.email) && this.contactType == workfileContact.contactType && Intrinsics.areEqual(this.primaryPhone, workfileContact.primaryPhone) && Intrinsics.areEqual(this.primaryAddress, workfileContact.primaryAddress) && Intrinsics.areEqual(this.secondaryPhone, workfileContact.secondaryPhone) && Intrinsics.areEqual(this.isPrimaryCustomer, workfileContact.isPrimaryCustomer) && this.commPrefType == workfileContact.commPrefType && this.vehicleOwnerType == workfileContact.vehicleOwnerType;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.isIndividual)) * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.companyName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ContactType contactType = this.contactType;
        int iHashCode6 = (iHashCode5 + (contactType == null ? 0 : contactType.hashCode())) * 31;
        ContactPhone contactPhone = this.primaryPhone;
        int iHashCode7 = (iHashCode6 + (contactPhone == null ? 0 : contactPhone.hashCode())) * 31;
        ContactAddress contactAddress = this.primaryAddress;
        int iHashCode8 = (iHashCode7 + (contactAddress == null ? 0 : contactAddress.hashCode())) * 31;
        ContactPhone contactPhone2 = this.secondaryPhone;
        int iHashCode9 = (iHashCode8 + (contactPhone2 == null ? 0 : contactPhone2.hashCode())) * 31;
        Boolean bool = this.isPrimaryCustomer;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        ContactCommunicationType contactCommunicationType = this.commPrefType;
        int iHashCode11 = (iHashCode10 + (contactCommunicationType == null ? 0 : contactCommunicationType.hashCode())) * 31;
        ContactVehicleOwnerType contactVehicleOwnerType = this.vehicleOwnerType;
        return iHashCode11 + (contactVehicleOwnerType != null ? contactVehicleOwnerType.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileContact(id=" + this.id + ", isIndividual=" + this.isIndividual + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", companyName=" + this.companyName + ", email=" + this.email + ", contactType=" + this.contactType + ", primaryPhone=" + this.primaryPhone + ", primaryAddress=" + this.primaryAddress + ", secondaryPhone=" + this.secondaryPhone + ", isPrimaryCustomer=" + this.isPrimaryCustomer + ", commPrefType=" + this.commPrefType + ", vehicleOwnerType=" + this.vehicleOwnerType + ")";
    }

    /* JADX INFO: compiled from: WorkfileContact.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileContact> serializer() {
            return WorkfileContact$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkfileContact(int i, Integer num, boolean z, String str, String str2, String str3, String str4, ContactType contactType, ContactPhone contactPhone, ContactAddress contactAddress, ContactPhone contactPhone2, Boolean bool, ContactCommunicationType contactCommunicationType, ContactVehicleOwnerType contactVehicleOwnerType, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = num;
        }
        if ((i & 2) == 0) {
            this.isIndividual = false;
        } else {
            this.isIndividual = z;
        }
        if ((i & 4) == 0) {
            this.firstName = null;
        } else {
            this.firstName = str;
        }
        if ((i & 8) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str2;
        }
        if ((i & 16) == 0) {
            this.companyName = null;
        } else {
            this.companyName = str3;
        }
        if ((i & 32) == 0) {
            this.email = null;
        } else {
            this.email = str4;
        }
        if ((i & 64) == 0) {
            this.contactType = null;
        } else {
            this.contactType = contactType;
        }
        if ((i & 128) == 0) {
            this.primaryPhone = null;
        } else {
            this.primaryPhone = contactPhone;
        }
        if ((i & 256) == 0) {
            this.primaryAddress = null;
        } else {
            this.primaryAddress = contactAddress;
        }
        if ((i & 512) == 0) {
            this.secondaryPhone = null;
        } else {
            this.secondaryPhone = contactPhone2;
        }
        if ((i & 1024) == 0) {
            this.isPrimaryCustomer = null;
        } else {
            this.isPrimaryCustomer = bool;
        }
        if ((i & 2048) == 0) {
            this.commPrefType = null;
        } else {
            this.commPrefType = contactCommunicationType;
        }
        if ((i & 4096) == 0) {
            this.vehicleOwnerType = null;
        } else {
            this.vehicleOwnerType = contactVehicleOwnerType;
        }
    }

    public WorkfileContact(Integer num, boolean z, String str, String str2, String str3, String str4, ContactType contactType, ContactPhone contactPhone, ContactAddress contactAddress, ContactPhone contactPhone2, Boolean bool, ContactCommunicationType contactCommunicationType, ContactVehicleOwnerType contactVehicleOwnerType) {
        this.id = num;
        this.isIndividual = z;
        this.firstName = str;
        this.lastName = str2;
        this.companyName = str3;
        this.email = str4;
        this.contactType = contactType;
        this.primaryPhone = contactPhone;
        this.primaryAddress = contactAddress;
        this.secondaryPhone = contactPhone2;
        this.isPrimaryCustomer = bool;
        this.commPrefType = contactCommunicationType;
        this.vehicleOwnerType = contactVehicleOwnerType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(WorkfileContact self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isIndividual) {
            output.encodeBooleanElement(serialDesc, 1, self.isIndividual);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.firstName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.firstName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.lastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.lastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.companyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.companyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.email != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.email);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.contactType != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, ContactTypeSerializer.INSTANCE, self.contactType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.primaryPhone != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, ContactPhone$$serializer.INSTANCE, self.primaryPhone);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.primaryAddress != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, ContactAddress$$serializer.INSTANCE, self.primaryAddress);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.secondaryPhone != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, ContactPhone$$serializer.INSTANCE, self.secondaryPhone);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isPrimaryCustomer != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, BooleanSerializer.INSTANCE, self.isPrimaryCustomer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.commPrefType != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, ContactCommunicationTypeSerializer.INSTANCE, self.commPrefType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.vehicleOwnerType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 12, ContactVehicleOwnerTypeSerializer.INSTANCE, self.vehicleOwnerType);
    }

    public /* synthetic */ WorkfileContact(Integer num, boolean z, String str, String str2, String str3, String str4, ContactType contactType, ContactPhone contactPhone, ContactAddress contactAddress, ContactPhone contactPhone2, Boolean bool, ContactCommunicationType contactCommunicationType, ContactVehicleOwnerType contactVehicleOwnerType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : contactType, (i & 128) != 0 ? null : contactPhone, (i & 256) != 0 ? null : contactAddress, (i & 512) != 0 ? null : contactPhone2, (i & 1024) != 0 ? null : bool, (i & 2048) != 0 ? null : contactCommunicationType, (i & 4096) != 0 ? null : contactVehicleOwnerType);
    }

    public final Integer getId() {
        return this.id;
    }

    public final boolean isIndividual() {
        return this.isIndividual;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final ContactType getContactType() {
        return this.contactType;
    }

    public final ContactPhone getPrimaryPhone() {
        return this.primaryPhone;
    }

    public final ContactAddress getPrimaryAddress() {
        return this.primaryAddress;
    }

    public final ContactPhone getSecondaryPhone() {
        return this.secondaryPhone;
    }

    public final Boolean isPrimaryCustomer() {
        return this.isPrimaryCustomer;
    }

    public final ContactCommunicationType getCommPrefType() {
        return this.commPrefType;
    }

    public final ContactVehicleOwnerType getVehicleOwnerType() {
        return this.vehicleOwnerType;
    }

    public final String getDisplayName(boolean hidePII) {
        String string;
        if (!this.isIndividual) {
            String str = this.companyName;
            return (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) ? "" : string;
        }
        if (!hidePII) {
            return getIndividualDisplayName();
        }
        String str2 = this.lastName;
        return str2 == null ? "" : str2;
    }

    private final String getIndividualDisplayName() {
        String str = this.firstName;
        if (str == null || str.length() == 0) {
            String str2 = this.lastName;
            if (str2 == null) {
                str2 = "";
            }
            return StringsKt.trim((CharSequence) str2).toString();
        }
        return StringsKt.trim((CharSequence) (this.firstName + ServerSentEventKt.SPACE + this.lastName)).toString();
    }

    public final boolean isVehicleOwnerOrInsured() {
        if (this.contactType != ContactType.Insured) {
            return this.contactType == ContactType.VehicleOwner && this.vehicleOwnerType == ContactVehicleOwnerType.Insured;
        }
        return true;
    }
}
