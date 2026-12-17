package com.cccis.cccone.views.myPay.paySheet.paysheetView.totals;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaysheetTotalsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"roundHalfUpTo2Decimals", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetTotalsViewModelKt {
    public static final double roundHalfUpTo2Decimals(double d) {
        return new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
