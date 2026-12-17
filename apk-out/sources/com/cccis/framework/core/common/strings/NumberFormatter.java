package com.cccis.framework.core.common.strings;

import java.text.DecimalFormat;
import java.text.ParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: NumberFormatter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\n\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/core/common/strings/NumberFormatter;", "", "numberFormat", "", "maxDigitsLength", "", "<init>", "(Ljava/lang/String;I)V", "formatter", "Ljava/text/DecimalFormat;", "formatNumberValue", ConditionData.NUMBER_VALUE, "", "source", "parseNumberValue", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NumberFormatter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex symbolsRegex = new Regex("[,.]");
    private final DecimalFormat formatter;
    private final int maxDigitsLength;

    public NumberFormatter(String numberFormat, int i) {
        Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
        this.maxDigitsLength = i;
        this.formatter = new DecimalFormat(numberFormat);
    }

    public /* synthetic */ NumberFormatter(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? Integer.MAX_VALUE : i);
    }

    public final String formatNumberValue(Number number) {
        String numberValue = number != null ? formatNumberValue(number.toString()) : null;
        return numberValue == null ? "" : numberValue;
    }

    public final String formatNumberValue(String source) {
        if (source != null) {
            String strReplace = symbolsRegex.replace(source, "");
            int length = strReplace.length();
            int length2 = this.maxDigitsLength;
            if (length <= length2) {
                length2 = strReplace.length();
            }
            String strSubstring = strReplace.substring(0, length2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Number numberValue = parseNumberValue(strSubstring);
            String str = numberValue != null ? this.formatter.format(numberValue) : null;
            return str == null ? "" : str;
        }
        return "";
    }

    public final Number parseNumberValue(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            return this.formatter.parse(source);
        } catch (NumberFormatException | ParseException unused) {
            return null;
        }
    }

    /* JADX INFO: compiled from: NumberFormatter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/core/common/strings/NumberFormatter$Companion;", "", "<init>", "()V", "symbolsRegex", "Lkotlin/text/Regex;", "getSymbolsRegex", "()Lkotlin/text/Regex;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getSymbolsRegex() {
            return NumberFormatter.symbolsRegex;
        }
    }
}
