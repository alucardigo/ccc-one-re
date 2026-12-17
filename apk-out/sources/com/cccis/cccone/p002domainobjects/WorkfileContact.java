package com.cccis.cccone.p002domainobjects;

import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\b\u0016\u0018\u00002\u00020\u0001B¡\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0005J\u0014\u0010I\u001a\u00020\u00052\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010K\u001a\u00020\u0003H\u0096\u0080\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b\u0012\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\"¨\u0006L"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileContact;", "", "id", "", "isIndividual", "", "firstName", "", "lastName", "companyName", "email", "contactType", "Lcom/cccis/cccone/domainobjects/ContactType;", "primaryPhone", "Lcom/cccis/cccone/domainobjects/ContactPhone;", "primaryAddress", "Lcom/cccis/cccone/domainobjects/ContactAddress;", "secondaryPhone", "isPrimaryCustomer", "commPrefType", "Lcom/cccis/cccone/domainobjects/ContactCommunicationType;", "vehicleOwnerType", "Lcom/cccis/cccone/domainobjects/ContactVehicleOwnerType;", "<init>", "(Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/ContactType;Lcom/cccis/cccone/domainobjects/ContactPhone;Lcom/cccis/cccone/domainobjects/ContactAddress;Lcom/cccis/cccone/domainobjects/ContactPhone;Ljava/lang/Boolean;Lcom/cccis/cccone/domainobjects/ContactCommunicationType;Lcom/cccis/cccone/domainobjects/ContactVehicleOwnerType;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Z", "setIndividual", "(Z)V", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "getCompanyName", "setCompanyName", "getEmail", "setEmail", "getContactType", "()Lcom/cccis/cccone/domainobjects/ContactType;", "setContactType", "(Lcom/cccis/cccone/domainobjects/ContactType;)V", "getPrimaryPhone", "()Lcom/cccis/cccone/domainobjects/ContactPhone;", "setPrimaryPhone", "(Lcom/cccis/cccone/domainobjects/ContactPhone;)V", "getPrimaryAddress", "()Lcom/cccis/cccone/domainobjects/ContactAddress;", "setPrimaryAddress", "(Lcom/cccis/cccone/domainobjects/ContactAddress;)V", "getSecondaryPhone", "setSecondaryPhone", "()Ljava/lang/Boolean;", "setPrimaryCustomer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCommPrefType", "()Lcom/cccis/cccone/domainobjects/ContactCommunicationType;", "setCommPrefType", "(Lcom/cccis/cccone/domainobjects/ContactCommunicationType;)V", "getVehicleOwnerType", "()Lcom/cccis/cccone/domainobjects/ContactVehicleOwnerType;", "setVehicleOwnerType", "(Lcom/cccis/cccone/domainobjects/ContactVehicleOwnerType;)V", "getDisplayName", "hidePII", "individualDisplayName", "getIndividualDisplayName", "equals", "other", "hashCode", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileContact {
    private ContactCommunicationType commPrefType;
    private String companyName;
    private ContactType contactType;
    private String email;
    private String firstName;
    private Integer id;
    private boolean isIndividual;
    private Boolean isPrimaryCustomer;
    private String lastName;
    private ContactAddress primaryAddress;
    private ContactPhone primaryPhone;
    private ContactPhone secondaryPhone;
    private ContactVehicleOwnerType vehicleOwnerType;

    public WorkfileContact() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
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

    public /* synthetic */ WorkfileContact(Integer num, boolean z, String str, String str2, String str3, String str4, ContactType contactType, ContactPhone contactPhone, ContactAddress contactAddress, ContactPhone contactPhone2, Boolean bool, ContactCommunicationType contactCommunicationType, ContactVehicleOwnerType contactVehicleOwnerType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : contactType, (i & 128) != 0 ? null : contactPhone, (i & 256) != 0 ? null : contactAddress, (i & 512) != 0 ? null : contactPhone2, (i & 1024) != 0 ? null : bool, (i & 2048) != 0 ? null : contactCommunicationType, (i & 4096) != 0 ? null : contactVehicleOwnerType);
    }

    public final Integer getId() {
        return this.id;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    /* JADX INFO: renamed from: isIndividual, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    public final void setIndividual(boolean z) {
        this.isIndividual = z;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final void setCompanyName(String str) {
        this.companyName = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public final ContactType getContactType() {
        return this.contactType;
    }

    public final void setContactType(ContactType contactType) {
        this.contactType = contactType;
    }

    public ContactPhone getPrimaryPhone() {
        return this.primaryPhone;
    }

    public void setPrimaryPhone(ContactPhone contactPhone) {
        this.primaryPhone = contactPhone;
    }

    public ContactAddress getPrimaryAddress() {
        return this.primaryAddress;
    }

    public void setPrimaryAddress(ContactAddress contactAddress) {
        this.primaryAddress = contactAddress;
    }

    public ContactPhone getSecondaryPhone() {
        return this.secondaryPhone;
    }

    public void setSecondaryPhone(ContactPhone contactPhone) {
        this.secondaryPhone = contactPhone;
    }

    /* JADX INFO: renamed from: isPrimaryCustomer, reason: from getter */
    public final Boolean getIsPrimaryCustomer() {
        return this.isPrimaryCustomer;
    }

    public final void setPrimaryCustomer(Boolean bool) {
        this.isPrimaryCustomer = bool;
    }

    public final ContactCommunicationType getCommPrefType() {
        return this.commPrefType;
    }

    public final void setCommPrefType(ContactCommunicationType contactCommunicationType) {
        this.commPrefType = contactCommunicationType;
    }

    public final ContactVehicleOwnerType getVehicleOwnerType() {
        return this.vehicleOwnerType;
    }

    public final void setVehicleOwnerType(ContactVehicleOwnerType contactVehicleOwnerType) {
        this.vehicleOwnerType = contactVehicleOwnerType;
    }

    public final String getDisplayName(boolean hidePII) {
        if (this.isIndividual) {
            if (!hidePII) {
                return getIndividualDisplayName();
            }
            String str = this.lastName;
            return str == null ? "" : str;
        }
        String str2 = this.companyName;
        if (str2 != null) {
            String str3 = str2;
            int length = str3.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str3.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string = str3.subSequence(i, length + 1).toString();
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    private final String getIndividualDisplayName() {
        String firstName = getFirstName();
        if (firstName == null || firstName.length() == 0) {
            String strValueOf = String.valueOf(this.lastName);
            int length = strValueOf.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) strValueOf.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            return strValueOf.subSequence(i, length + 1).toString();
        }
        String str = getFirstName() + ServerSentEventKt.SPACE + this.lastName;
        int length2 = str.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length2) {
            boolean z4 = Intrinsics.compare((int) str.charAt(!z3 ? i2 : length2), 32) <= 0;
            if (z3) {
                if (!z4) {
                    break;
                }
                length2--;
            } else if (z4) {
                i2++;
            } else {
                z3 = true;
            }
        }
        return str.subSequence(i2, length2 + 1).toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileContact)) {
            return false;
        }
        WorkfileContact workfileContact = (WorkfileContact) other;
        return Intrinsics.areEqual(this.id, workfileContact.id) && this.isIndividual == workfileContact.isIndividual && Intrinsics.areEqual(getFirstName(), workfileContact.getFirstName()) && Intrinsics.areEqual(this.lastName, workfileContact.lastName) && Intrinsics.areEqual(this.companyName, workfileContact.companyName) && Intrinsics.areEqual(getEmail(), workfileContact.getEmail()) && this.contactType == workfileContact.contactType && Intrinsics.areEqual(getPrimaryPhone(), workfileContact.getPrimaryPhone()) && Intrinsics.areEqual(getPrimaryAddress(), workfileContact.getPrimaryAddress()) && Intrinsics.areEqual(getSecondaryPhone(), workfileContact.getSecondaryPhone()) && Intrinsics.areEqual(this.isPrimaryCustomer, workfileContact.isPrimaryCustomer) && this.commPrefType == workfileContact.commPrefType && this.vehicleOwnerType == workfileContact.vehicleOwnerType;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((num != null ? Integer.hashCode(num.intValue()) : 0) * 31) + Boolean.hashCode(this.isIndividual)) * 31;
        String firstName = getFirstName();
        int iHashCode2 = (iHashCode + (firstName != null ? firstName.hashCode() : 0)) * 31;
        String str = this.lastName;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.companyName;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String email = getEmail();
        int iHashCode5 = (iHashCode4 + (email != null ? email.hashCode() : 0)) * 31;
        ContactType contactType = this.contactType;
        int iHashCode6 = (iHashCode5 + (contactType != null ? contactType.hashCode() : 0)) * 31;
        ContactPhone primaryPhone = getPrimaryPhone();
        int iHashCode7 = (iHashCode6 + (primaryPhone != null ? primaryPhone.hashCode() : 0)) * 31;
        ContactAddress primaryAddress = getPrimaryAddress();
        int iHashCode8 = (iHashCode7 + (primaryAddress != null ? primaryAddress.hashCode() : 0)) * 31;
        ContactPhone secondaryPhone = getSecondaryPhone();
        int iHashCode9 = (iHashCode8 + (secondaryPhone != null ? secondaryPhone.hashCode() : 0)) * 31;
        Boolean bool = this.isPrimaryCustomer;
        int iHashCode10 = (iHashCode9 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        ContactCommunicationType contactCommunicationType = this.commPrefType;
        int iHashCode11 = (iHashCode10 + (contactCommunicationType != null ? contactCommunicationType.hashCode() : 0)) * 31;
        ContactVehicleOwnerType contactVehicleOwnerType = this.vehicleOwnerType;
        return iHashCode11 + (contactVehicleOwnerType != null ? contactVehicleOwnerType.hashCode() : 0);
    }
}
