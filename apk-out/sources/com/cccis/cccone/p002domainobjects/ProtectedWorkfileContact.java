package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtectedWorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR*\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/domainobjects/ProtectedWorkfileContact;", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "hidePII", "", "<init>", "(Z)V", "value", "", "firstName", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "email", "getEmail", "setEmail", "Lcom/cccis/cccone/domainobjects/ContactPhone;", "primaryPhone", "getPrimaryPhone", "()Lcom/cccis/cccone/domainobjects/ContactPhone;", "setPrimaryPhone", "(Lcom/cccis/cccone/domainobjects/ContactPhone;)V", "secondaryPhone", "getSecondaryPhone", "setSecondaryPhone", "Factory", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProtectedWorkfileContact extends WorkfileContact {
    private String email;
    private String firstName;
    private final boolean hidePII;
    private ContactPhone primaryPhone;
    private ContactPhone secondaryPhone;

    public /* synthetic */ ProtectedWorkfileContact(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private ProtectedWorkfileContact(boolean z) {
        super(null, false, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        this.hidePII = z;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public String getFirstName() {
        if (this.hidePII) {
            return null;
        }
        return this.firstName;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public void setFirstName(String str) {
        if (this.hidePII) {
            return;
        }
        this.firstName = str;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public String getEmail() {
        if (this.hidePII) {
            return null;
        }
        return this.email;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public void setEmail(String str) {
        if (this.hidePII) {
            return;
        }
        this.email = str;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public ContactPhone getPrimaryPhone() {
        if (this.hidePII) {
            return null;
        }
        return this.primaryPhone;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public void setPrimaryPhone(ContactPhone contactPhone) {
        if (this.hidePII) {
            return;
        }
        this.primaryPhone = contactPhone;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public ContactPhone getSecondaryPhone() {
        if (this.hidePII) {
            return null;
        }
        return this.secondaryPhone;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileContact
    public void setSecondaryPhone(ContactPhone contactPhone) {
        if (this.hidePII) {
            return;
        }
        this.secondaryPhone = contactPhone;
    }

    /* JADX INFO: compiled from: ProtectedWorkfileContact.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainobjects/ProtectedWorkfileContact$Factory;", "", "hidePII", "", "<init>", "(Z)V", "create", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileContact;", "contact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        private final boolean hidePII;

        public Factory(boolean z) {
            this.hidePII = z;
        }

        public final ProtectedWorkfileContact create(WorkfileContact contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
            ProtectedWorkfileContact protectedWorkfileContact = new ProtectedWorkfileContact(this.hidePII, null);
            protectedWorkfileContact.setId(contact.getId());
            protectedWorkfileContact.setIndividual(contact.getIsIndividual());
            protectedWorkfileContact.setLastName(contact.getLastName());
            protectedWorkfileContact.setCompanyName(contact.getCompanyName());
            protectedWorkfileContact.setContactType(contact.getContactType());
            protectedWorkfileContact.setPrimaryCustomer(contact.getIsPrimaryCustomer());
            protectedWorkfileContact.setCommPrefType(contact.getCommPrefType());
            protectedWorkfileContact.setVehicleOwnerType(contact.getVehicleOwnerType());
            if (!protectedWorkfileContact.hidePII) {
                protectedWorkfileContact.setFirstName(contact.getFirstName());
                protectedWorkfileContact.setEmail(contact.getEmail());
                protectedWorkfileContact.setPrimaryPhone(contact.getPrimaryPhone());
                protectedWorkfileContact.setSecondaryPhone(contact.getSecondaryPhone());
                protectedWorkfileContact.setPrimaryAddress(contact.getPrimaryAddress());
            }
            return protectedWorkfileContact;
        }
    }
}
