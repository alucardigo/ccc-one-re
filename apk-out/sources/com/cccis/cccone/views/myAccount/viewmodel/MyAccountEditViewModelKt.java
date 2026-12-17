package com.cccis.cccone.views.myAccount.viewmodel;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountEditViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"ensureCCCPhoneFormat", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountEditViewModelKt {
    public static final String ensureCCCPhoneFormat(String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String str2 = str;
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str2.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return "";
        }
        if (string.length() > 10) {
            String strSubstring = string.substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = string.substring(10);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String string2 = new StringBuilder(strSubstring).insert(0, "(").insert(4, ") ").insert(9, "-").toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2 + " x" + strSubstring2;
        }
        String string3 = new StringBuilder(string).insert(0, "(").insert(4, ") ").insert(9, "-").toString();
        Intrinsics.checkNotNull(string3);
        return string3;
    }
}
