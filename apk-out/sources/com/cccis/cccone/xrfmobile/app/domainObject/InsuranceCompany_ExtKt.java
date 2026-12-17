package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.ContactAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InsuranceCompany+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedInsuranceCompany", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;", "Lcom/cccis/cccone/domainobjects/InsuranceCompany;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InsuranceCompany_ExtKt {
    public static final InsuranceCompany toSharedInsuranceCompany(com.cccis.cccone.p002domainobjects.InsuranceCompany insuranceCompany) {
        Intrinsics.checkNotNullParameter(insuranceCompany, "<this>");
        String str = insuranceCompany.carrierCode;
        String str2 = insuranceCompany.carrierName;
        String str3 = insuranceCompany.claimOfficeName;
        ContactAddress claimOfficeAddress = insuranceCompany.claimOfficeAddress;
        Intrinsics.checkNotNullExpressionValue(claimOfficeAddress, "claimOfficeAddress");
        return new InsuranceCompany(str, str2, str3, ContactAddress_ExtKt.toSharedContactAddress(claimOfficeAddress));
    }
}
