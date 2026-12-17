package com.cccis.cccone.xrfmobile.core.number;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecimalFormatter.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/number/DecimalFormatter;", "", "<init>", "()V", "format", "", "double", "", "minDecimalPlaces", "", "maxDecimalPlaces", "isGrouping", "", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DecimalFormatter {
    public static /* synthetic */ String format$default(DecimalFormatter decimalFormatter, double d, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        return decimalFormatter.format(d, i, i2, z);
    }

    public final String format(double d, int minDecimalPlaces, int maxDecimalPlaces, boolean isGrouping) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setGroupingUsed(isGrouping);
        decimalFormat.setMinimumFractionDigits(minDecimalPlaces);
        decimalFormat.setMaximumFractionDigits(maxDecimalPlaces);
        decimalFormat.setDecimalSeparatorAlwaysShown(minDecimalPlaces > 0);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        String str = decimalFormat.format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
