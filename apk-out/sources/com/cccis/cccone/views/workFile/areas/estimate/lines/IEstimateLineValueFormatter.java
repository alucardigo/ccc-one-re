package com.cccis.cccone.views.workFile.areas.estimate.lines;

import kotlin.Metadata;

/* JADX INFO: compiled from: EstimateLineValueFormatter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;", "", "decimalString", "", "value", "", "useDefault", "", "currencyString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEstimateLineValueFormatter {
    String currencyString(Number value, boolean useDefault);

    String decimalString(Number value, boolean useDefault);

    /* JADX INFO: compiled from: EstimateLineValueFormatter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String decimalString$default(IEstimateLineValueFormatter iEstimateLineValueFormatter, Number number, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decimalString");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return iEstimateLineValueFormatter.decimalString(number, z);
    }

    static /* synthetic */ String currencyString$default(IEstimateLineValueFormatter iEstimateLineValueFormatter, Number number, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: currencyString");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return iEstimateLineValueFormatter.currencyString(number, z);
    }
}
