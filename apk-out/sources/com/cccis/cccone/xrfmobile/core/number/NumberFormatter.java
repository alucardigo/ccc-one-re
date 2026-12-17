package com.cccis.cccone.xrfmobile.core.number;

import java.text.DecimalFormat;
import java.text.ParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: NumberFormatter.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/number/NumberFormatter;", "", "<init>", "()V", "symbolsRegex", "Lkotlin/text/Regex;", "format", "", "value", "", "maxLength", "", "parseNumberValue", "", "formatter", "Ljava/text/DecimalFormat;", "source", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NumberFormatter {
    private final Regex symbolsRegex = new Regex("[,.]");

    public static /* synthetic */ String format$default(NumberFormatter numberFormatter, double d, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return numberFormatter.format(d, str, i);
    }

    public final String format(double value, String format, int maxLength) {
        Intrinsics.checkNotNullParameter(format, "format");
        DecimalFormat decimalFormat = new DecimalFormat(format);
        String strReplace = this.symbolsRegex.replace(String.valueOf(value), "");
        if (strReplace.length() <= maxLength) {
            maxLength = strReplace.length();
        }
        String strSubstring = strReplace.substring(0, maxLength);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Number numberValue = parseNumberValue(decimalFormat, strSubstring);
        String str = numberValue != null ? decimalFormat.format(numberValue) : null;
        return str == null ? "" : str;
    }

    private final Number parseNumberValue(DecimalFormat formatter, String source) {
        try {
            return formatter.parse(source);
        } catch (NumberFormatException | ParseException unused) {
            return null;
        }
    }
}
