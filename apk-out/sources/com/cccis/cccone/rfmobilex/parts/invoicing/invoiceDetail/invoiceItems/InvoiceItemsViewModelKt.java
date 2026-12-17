package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.repairer.PartAccount;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toAccount", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount;", "parts"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoiceItemsViewModelKt {
    public static final Account toAccount(PartAccount partAccount) {
        Intrinsics.checkNotNullParameter(partAccount, "<this>");
        return new Account(partAccount.getAccountType(), partAccount.getAccountTypeDefinitionName(), partAccount.isCustom(), partAccount.getGrossProfitGoalPercent(), partAccount.getAccountType(), partAccount.getName(), partAccount.getAccountDefinitionID(), String.valueOf(partAccount.getAccountID()), partAccount.getName(), Integer.valueOf(partAccount.getSequence()), partAccount.isActive());
    }
}
