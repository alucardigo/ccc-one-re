package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactAddress+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedContactAddress", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;", "Lcom/cccis/cccone/domainobjects/ContactAddress;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContactAddress_ExtKt {
    public static final ContactAddress toSharedContactAddress(com.cccis.cccone.p002domainobjects.ContactAddress contactAddress) {
        Intrinsics.checkNotNullParameter(contactAddress, "<this>");
        return new ContactAddress(contactAddress.getStreetAddress(), contactAddress.getStreetAddress2(), contactAddress.getCity(), contactAddress.getStateCode(), contactAddress.getZip(), contactAddress.getZipExtension());
    }
}
