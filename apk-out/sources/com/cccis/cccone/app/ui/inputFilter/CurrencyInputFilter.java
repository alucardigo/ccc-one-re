package com.cccis.cccone.app.ui.inputFilter;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CurrencyInputFilter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/ui/inputFilter/CurrencyInputFilter;", "Lcom/cccis/cccone/app/ui/inputFilter/ITextInputFilter;", "minValue", "", "maxValue", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "Ljava/lang/Double;", "filter", "", "input", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CurrencyInputFilter implements ITextInputFilter {
    public static final int $stable = 0;
    private final Double maxValue;
    private final Double minValue;

    public CurrencyInputFilter(Double d, Double d2) {
        this.minValue = d;
        this.maxValue = d2;
    }

    @Override // com.cccis.cccone.app.ui.inputFilter.ITextInputFilter
    public boolean filter(String input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        String str = input;
        boolean z = false;
        if (StringsKt.isBlank(str)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        double d = Double.parseDouble(sb.toString());
        Double d2 = this.minValue;
        double dDoubleValue = d2 != null ? d2.doubleValue() : Double.NEGATIVE_INFINITY;
        Double d3 = this.maxValue;
        double dDoubleValue2 = d3 != null ? d3.doubleValue() : Double.POSITIVE_INFINITY;
        double d4 = d / 100.0d;
        if (dDoubleValue <= d4 && d4 <= dDoubleValue2) {
            z = true;
        }
        return !z;
    }
}
