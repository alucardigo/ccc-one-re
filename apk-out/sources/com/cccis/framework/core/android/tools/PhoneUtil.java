package com.cccis.framework.core.android.tools;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: PhoneUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/android/tools/PhoneUtil;", "", "<init>", "()V", "getUnformattedPhoneNumber", "", "formattedNumber", "getPhoneInfo", "", "unformattedPhone", "(Ljava/lang/String;)[Ljava/lang/String;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneUtil {
    public static final PhoneUtil INSTANCE = new PhoneUtil();

    private PhoneUtil() {
    }

    @JvmStatic
    public static final String getUnformattedPhoneNumber(String formattedNumber) {
        Intrinsics.checkNotNullParameter(formattedNumber, "formattedNumber");
        return new Regex("[^0-9]").replace(formattedNumber, "");
    }

    @JvmStatic
    public static final String[] getPhoneInfo(String unformattedPhone) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(unformattedPhone, "unformattedPhone");
        String strSubstring2 = unformattedPhone.substring(0, unformattedPhone.length() > 9 ? 10 : unformattedPhone.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        int length = unformattedPhone.length();
        if (11 > length || length >= 19) {
            strSubstring = "";
        } else {
            strSubstring = unformattedPhone.substring(10, unformattedPhone.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return new String[]{strSubstring2, strSubstring};
    }
}
