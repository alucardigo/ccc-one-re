package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.contact.ContactCommunicationType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactVehicleOwnerType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.p002domainobjects.ContactAddress;
import com.cccis.cccone.p002domainobjects.ContactPhone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileContact+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedWorkfileContact", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileContact_ExtKt {
    public static final WorkfileContact toSharedWorkfileContact(com.cccis.cccone.p002domainobjects.WorkfileContact workfileContact) {
        Intrinsics.checkNotNullParameter(workfileContact, "<this>");
        Integer id = workfileContact.getId();
        String firstName = workfileContact.getFirstName();
        String lastName = workfileContact.getLastName();
        String companyName = workfileContact.getCompanyName();
        String email = workfileContact.getEmail();
        boolean isIndividual = workfileContact.getIsIndividual();
        ContactType.Companion companion = ContactType.INSTANCE;
        com.cccis.cccone.p002domainobjects.ContactType contactType = workfileContact.getContactType();
        ContactType contactTypeFromRawValue = companion.fromRawValue(contactType != null ? contactType.getId() : -1);
        ContactPhone primaryPhone = workfileContact.getPrimaryPhone();
        com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhone sharedContactPhone = primaryPhone != null ? ContactPhone_ExtKt.toSharedContactPhone(primaryPhone) : null;
        ContactAddress primaryAddress = workfileContact.getPrimaryAddress();
        com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress sharedContactAddress = primaryAddress != null ? ContactAddress_ExtKt.toSharedContactAddress(primaryAddress) : null;
        ContactPhone secondaryPhone = workfileContact.getSecondaryPhone();
        com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhone sharedContactPhone2 = secondaryPhone != null ? ContactPhone_ExtKt.toSharedContactPhone(secondaryPhone) : null;
        Boolean isPrimaryCustomer = workfileContact.getIsPrimaryCustomer();
        ContactVehicleOwnerType.Companion companion2 = ContactVehicleOwnerType.INSTANCE;
        com.cccis.cccone.p002domainobjects.ContactVehicleOwnerType vehicleOwnerType = workfileContact.getVehicleOwnerType();
        ContactVehicleOwnerType contactVehicleOwnerTypeFromRawValue = companion2.fromRawValue(vehicleOwnerType != null ? vehicleOwnerType.getId() : -1);
        ContactCommunicationType.Companion companion3 = ContactCommunicationType.INSTANCE;
        com.cccis.cccone.p002domainobjects.ContactCommunicationType commPrefType = workfileContact.getCommPrefType();
        return new WorkfileContact(id, isIndividual, firstName, lastName, companyName, email, contactTypeFromRawValue, sharedContactPhone, sharedContactAddress, sharedContactPhone2, isPrimaryCustomer, companion3.fromRawValue(commPrefType != null ? commPrefType.getId() : -1), contactVehicleOwnerTypeFromRawValue);
    }
}
