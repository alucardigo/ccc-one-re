package com.cccis.cccone.xrfmobile.core.currency;

import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrencyFormatter.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/currency/CurrencyFormatter;", "", "<init>", "()V", "format", "", "value", "", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CurrencyFormatter {
    public final String format(double value) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
        currencyInstance.setRoundingMode(RoundingMode.HALF_UP);
        currencyInstance.setMinimumFractionDigits(2);
        currencyInstance.setMinimumIntegerDigits(1);
        String str = currencyInstance.format(value);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
