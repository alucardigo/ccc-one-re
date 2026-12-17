package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.app.p000enum.EnumUnsupportedException;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.repairer.PartAccount;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.p002domainobjects.referenceData.VendorReferenceData;
import com.cccis.cccone.p002domainobjects.repairer.RFAppPartAccount;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReferenceDataServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"toPartAccount", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount;", "Lcom/cccis/cccone/domainobjects/repairer/RFAppPartAccount;", "toVendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "Lcom/cccis/cccone/domainobjects/referenceData/VendorReferenceData;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReferenceDataServiceWrapperKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final PartAccount toPartAccount(RFAppPartAccount rFAppPartAccount) {
        return new PartAccount(rFAppPartAccount.getPartType(), rFAppPartAccount.getAccountTypeDefinitionName(), rFAppPartAccount.getAccountDefinitionID(), rFAppPartAccount.getAccountType(), rFAppPartAccount.getName(), rFAppPartAccount.isActive(), rFAppPartAccount.isCustom(), rFAppPartAccount.getAccountID(), rFAppPartAccount.getSequence(), rFAppPartAccount.getGrossProfitGoalPercent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vendor toVendor(VendorReferenceData vendorReferenceData) throws EnumUnsupportedException {
        InvoicePaymentType invoicePaymentTypeFromRawValue = InvoicePaymentType.INSTANCE.fromRawValue(vendorReferenceData.getDefaultInvoicePaymentType().getValue());
        if (invoicePaymentTypeFromRawValue == null) {
            throw new EnumUnsupportedException("InvoicePaymentType", Integer.valueOf(vendorReferenceData.getDefaultInvoicePaymentType().getValue()));
        }
        long vendorID = vendorReferenceData.getVendorID();
        String vendorName = vendorReferenceData.getVendorName();
        int averageDeliveryDays = vendorReferenceData.getAverageDeliveryDays();
        double dDoubleValue = vendorReferenceData.getDiscountPercent().doubleValue();
        double dDoubleValue2 = vendorReferenceData.getRebatePercent().doubleValue();
        boolean zIsPartOrSubletVendor = vendorReferenceData.isPartOrSubletVendor();
        boolean zIsPartVendor = vendorReferenceData.isPartVendor();
        boolean zIsSubletVendor = vendorReferenceData.isSubletVendor();
        boolean zIsRentalVendor = vendorReferenceData.isRentalVendor();
        boolean zIsTowVendor = vendorReferenceData.isTowVendor();
        Boolean boolIsPreferredVendor = vendorReferenceData.isPreferredVendor();
        boolean zBooleanValue = boolIsPreferredVendor != null ? boolIsPreferredVendor.booleanValue() : false;
        Boolean boolIsOemVendor = vendorReferenceData.isOemVendor();
        boolean zBooleanValue2 = boolIsOemVendor != null ? boolIsOemVendor.booleanValue() : false;
        boolean allowElectronicOrdering = vendorReferenceData.getAllowElectronicOrdering();
        Long masterVendorID = vendorReferenceData.getMasterVendorID();
        Integer numValueOf = Integer.valueOf(masterVendorID != null ? (int) masterVendorID.longValue() : 0);
        Long masterVendorLocationID = vendorReferenceData.getMasterVendorLocationID();
        return new Vendor(vendorID, vendorName, null, null, null, 0, averageDeliveryDays, dDoubleValue, dDoubleValue2, null, 0.0d, 0.0d, invoicePaymentTypeFromRawValue, zIsPartOrSubletVendor, zIsPartVendor, zIsSubletVendor, zIsRentalVendor, zIsTowVendor, false, false, zBooleanValue, false, zBooleanValue2, null, null, false, null, null, null, null, allowElectronicOrdering, "", numValueOf, Integer.valueOf(masterVendorLocationID != null ? (int) masterVendorLocationID.longValue() : 0), 0, false);
    }
}
