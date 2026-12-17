package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceItemModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModelFactory;", "", "<init>", "()V", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceItemModelFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: InvoiceItemModelFactory.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\nJ+\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModelFactory$Companion;", "", "<init>", "()V", "fromInvoiceScanItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "scanItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "repairOrderItem", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "fromInvoiceScanItem$parts", "isScanPartMatched", "", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "partNumber", "", "isScanPartMatched$parts", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvoiceItemModel fromInvoiceScanItem$parts(InvoiceScanItem scanItem, RepairOrderPartInfo repairOrderItem) {
            String partDescription;
            Intrinsics.checkNotNullParameter(scanItem, "scanItem");
            Long invoiceScanItemID = scanItem.getInvoiceScanItemID();
            Long invoiceScanID = scanItem.getInvoiceScanID();
            Long repairOrderItemID = scanItem.getRepairOrderItemID();
            String partNumber = scanItem.getPartNumber();
            String partType = scanItem.getPartType();
            String partDescription2 = scanItem.getPartDescription();
            if (repairOrderItem == null || (partDescription = repairOrderItem.getPartDescription()) == null) {
                partDescription = InvoiceItemViewModel.notFoundOnRepairOrderText;
            }
            String str = partDescription;
            boolean z = !isScanPartMatched$parts(scanItem.getAccount(), scanItem.getPartNumber(), repairOrderItem);
            return new InvoiceItemModel((String) null, invoiceScanItemID, invoiceScanID, repairOrderItemID, (Long) null, (Long) null, scanItem.getAccount(), partNumber, partType, partDescription2, str, scanItem.getReceiveQuantity(), scanItem.getUnitListPrice(), scanItem.getUnitCost(), scanItem.getExtendedCost(), scanItem.getDiscountPercent(), scanItem.getVendorDiscountPercent(), scanItem.getPurchaseOrderItemID(), scanItem.getLineNumber(), scanItem.getMarginCost(), scanItem.getFlagReasonID() != null, scanItem.getFlagReasonID(), scanItem.getInvoiceScanItemStatus(), z, scanItem.isReceived(), scanItem.getRepairOrderItemID() == null, scanItem.getRepairOrderItemID() != null, 1, (DefaultConstructorMarker) null);
        }

        public final boolean isScanPartMatched$parts(Account account, String partNumber, RepairOrderPartInfo repairOrderItem) throws IOException {
            String string;
            if (repairOrderItem == null) {
                return false;
            }
            String partNumber2 = repairOrderItem.getPartNumber();
            StringBuilder sb = new StringBuilder();
            int length = partNumber2.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = partNumber2.charAt(i);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            String lowerCase = null;
            if (partNumber != null) {
                String str = partNumber;
                StringBuilder sb2 = new StringBuilder();
                int length2 = str.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (Character.isLetterOrDigit(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                }
                string = sb2.toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(repairOrderItem.getAccount().getId(), account != null ? account.getId() : null)) {
                return false;
            }
            String lowerCase2 = string2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (string != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            return Intrinsics.areEqual(lowerCase2, lowerCase);
        }
    }
}
