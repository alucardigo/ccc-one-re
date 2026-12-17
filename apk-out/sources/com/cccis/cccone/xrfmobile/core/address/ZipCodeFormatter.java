package com.cccis.cccone.xrfmobile.core.address;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ZipCodeFormatter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/address/ZipCodeFormatter;", "", "<init>", "()V", "format", "", "input", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ZipCodeFormatter {
    public final String format(String input) throws IOException {
        String str = input;
        if (str == null || StringsKt.isBlank(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return "";
        }
        String strTake = StringsKt.take(string, 5);
        String strTake2 = StringsKt.take(StringsKt.drop(string, 5), 4);
        if (strTake2.length() == 0) {
            return strTake;
        }
        return strTake + "-" + strTake2;
    }
}
