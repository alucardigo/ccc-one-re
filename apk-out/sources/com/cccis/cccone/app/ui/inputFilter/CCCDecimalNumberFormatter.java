package com.cccis.cccone.app.ui.inputFilter;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CCCDecimalNumberFormatter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/ui/inputFilter/CCCDecimalNumberFormatter;", "", "maximumIntegerDigits", "", "maximumFractionDigits", "<init>", "(II)V", "getMaximumIntegerDigits", "()I", "setMaximumIntegerDigits", "(I)V", "getMaximumFractionDigits", "setMaximumFractionDigits", "format", "", "newText", "originalText", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCDecimalNumberFormatter {
    public static final int $stable = 8;
    private int maximumFractionDigits;
    private int maximumIntegerDigits;

    /* JADX WARN: Illegal instructions before constructor call */
    public CCCDecimalNumberFormatter() {
        int i = 0;
        this(i, i, 3, null);
    }

    public CCCDecimalNumberFormatter(int i, int i2) {
        this.maximumIntegerDigits = i;
        this.maximumFractionDigits = i2;
    }

    public /* synthetic */ CCCDecimalNumberFormatter(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Integer.MAX_VALUE : i, (i3 & 2) != 0 ? Integer.MAX_VALUE : i2);
    }

    public final int getMaximumIntegerDigits() {
        return this.maximumIntegerDigits;
    }

    public final void setMaximumIntegerDigits(int i) {
        this.maximumIntegerDigits = i;
    }

    public final int getMaximumFractionDigits() {
        return this.maximumFractionDigits;
    }

    public final void setMaximumFractionDigits(int i) {
        this.maximumFractionDigits = i;
    }

    public final String format(String newText, String originalText) {
        if (newText == null) {
            return null;
        }
        if (Intrinsics.areEqual(newText, originalText)) {
            return originalText;
        }
        if (originalText != null) {
            if (newText.length() < originalText.length()) {
                Character chLastOrNull = StringsKt.lastOrNull(newText);
                if (chLastOrNull != null && chLastOrNull.charValue() == '.') {
                    return StringsKt.trimEnd(newText, '.');
                }
            } else if (newText.length() > this.maximumIntegerDigits && !StringsKt.contains$default((CharSequence) newText, '.', false, 2, (Object) null)) {
                int length = newText.length() - 1;
                StringBuilder sb = new StringBuilder(newText);
                sb.insert(length, '.');
                return sb.toString();
            }
            List listSplit$default = StringsKt.split$default((CharSequence) newText, new char[]{'.'}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 1) {
                String str = (String) listSplit$default.get(1);
                if (str.length() > this.maximumFractionDigits) {
                    String strDropLast = StringsKt.dropLast(str, 1);
                    return listSplit$default.get(0) + "." + strDropLast;
                }
            }
        }
        return newText;
    }
}
