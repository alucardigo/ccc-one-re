package com.cccis.cccone.xrfmobile.services.vendor;

import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VendorSearchResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toVendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "Lcom/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult;", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VendorSearchResultKt {
    public static final Vendor toVendor(VendorSearchResult vendorSearchResult) {
        Intrinsics.checkNotNullParameter(vendorSearchResult, "<this>");
        return new Vendor(vendorSearchResult.getId(), vendorSearchResult.getName(), vendorSearchResult.getWebAddress(), vendorSearchResult.getEmailAddress(), vendorSearchResult.getAccountNumber(), vendorSearchResult.getPaymentTermDays(), vendorSearchResult.getAverageDeliveryDays(), vendorSearchResult.getDiscountPercent(), vendorSearchResult.getRebatePercent(), vendorSearchResult.getPurchaseOrderFooter(), vendorSearchResult.getRestockChargePercent(), vendorSearchResult.getRestockFlatFee(), vendorSearchResult.getDefaultInvoicePaymentType(), vendorSearchResult.isPartOrSubletVendor(), vendorSearchResult.isPartVendor(), vendorSearchResult.isSubletVendor(), vendorSearchResult.isRentalVendor(), vendorSearchResult.isTowVendor(), vendorSearchResult.isOtherVendor(), vendorSearchResult.isFaxNotified(), vendorSearchResult.isPreferredVendor(), false, false, vendorSearchResult.getNotificationFaxNumber(), vendorSearchResult.getNotificationFaxExtension(), vendorSearchResult.isEmailNotified(), vendorSearchResult.getNotificationEmail(), vendorSearchResult.getNotificationEmail2(), vendorSearchResult.getNotificationEmail3(), vendorSearchResult.getNotes(), vendorSearchResult.getAllowElectronicOrdering(), vendorSearchResult.getMasterVendorLocationName(), vendorSearchResult.getMasterVendorID(), vendorSearchResult.getMasterVendorLocationID(), 0, false);
    }
}
