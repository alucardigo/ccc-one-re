package com.cccis.cccone.views.workFile.areas.parts;

import com.cccis.cccone.p002domainobjects.ItemAccountType;
import com.cccis.cccone.p002domainobjects.PartLineItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: PartsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toAccountType", "Lcom/cccis/cccone/domainobjects/ItemAccountType;", "Lcom/cccis/cccone/domainobjects/PartLineItem;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartsViewModelKt {
    public static final ItemAccountType toAccountType(PartLineItem partLineItem) {
        Integer accountType;
        if (partLineItem != null && (accountType = partLineItem.getAccountType()) != null) {
            int iIntValue = accountType.intValue();
            if (iIntValue == ItemAccountType.PartAccount.getValue()) {
                return ItemAccountType.PartAccount;
            }
            if (iIntValue == ItemAccountType.LaborAccount.getValue()) {
                return ItemAccountType.LaborAccount;
            }
            if (iIntValue == ItemAccountType.MiscAccount.getValue()) {
                return ItemAccountType.MiscAccount;
            }
        }
        return null;
    }
}
