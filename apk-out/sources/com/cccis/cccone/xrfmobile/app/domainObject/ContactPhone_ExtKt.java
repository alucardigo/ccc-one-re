package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhone;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhoneType;
import com.cccis.cccone.p002domainobjects.RFAppWorkfileContactPhoneType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactPhone+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedContactPhone", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhone;", "Lcom/cccis/cccone/domainobjects/ContactPhone;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContactPhone_ExtKt {
    public static final ContactPhone toSharedContactPhone(com.cccis.cccone.p002domainobjects.ContactPhone contactPhone) {
        Intrinsics.checkNotNullParameter(contactPhone, "<this>");
        String number = contactPhone.getNumber();
        String extension = contactPhone.getExtension();
        ContactPhoneType.Companion companion = ContactPhoneType.INSTANCE;
        RFAppWorkfileContactPhoneType phoneType = contactPhone.getPhoneType();
        return new ContactPhone(number, extension, companion.fromName(phoneType != null ? phoneType.name() : null));
    }
}
