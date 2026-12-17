package com.cccis.cccone.xrfmobile.core.number;

import androidx.autofill.HintConstants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: PhoneNumberFormatter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/number/PhoneNumberFormatter;", "", "<init>", "()V", "format", "", "input", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneNumberFormatter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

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
        String strTake = StringsKt.take(string, 3);
        String strTake2 = StringsKt.take(StringsKt.drop(string, 3), 3);
        String strTake3 = StringsKt.take(StringsKt.drop(string, 6), 4);
        String strTake4 = StringsKt.take(StringsKt.drop(string, 10), 8);
        StringBuilder sb2 = new StringBuilder();
        if (strTake.length() > 0) {
            sb2.append('(');
            sb2.append(strTake);
            if (string.length() > 3) {
                sb2.append(')');
            }
        }
        if (strTake2.length() > 0) {
            if (string.length() > 3) {
                sb2.append(' ');
            }
            sb2.append(strTake2);
        }
        if (strTake3.length() > 0) {
            sb2.append('-');
            sb2.append(strTake3);
        }
        if (strTake4.length() > 0) {
            sb2.append(" x");
            sb2.append(strTake4);
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: compiled from: PhoneNumberFormatter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/number/PhoneNumberFormatter$Companion;", "", "<init>", "()V", "getNumberAndExtension", "Lkotlin/Pair;", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumberUnformatted", ConditionData.NUMBER_VALUE, "extension", "isValidPhoneNumber", "", "value", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Pair<String, String> getNumberAndExtension(String phoneNumber) throws IOException {
            String str = phoneNumber;
            if (str == null || str.length() == 0) {
                return new Pair<>(null, null);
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
            return new Pair<>(StringsKt.take(string, 10), string.length() > 10 ? StringsKt.take(StringsKt.drop(string, 10), 8) : "");
        }

        public final String getPhoneNumberUnformatted(String number, String extension) {
            String str;
            String str2 = number;
            if ((str2 == null || str2.length() == 0) && ((str = extension) == null || str.length() == 0)) {
                return null;
            }
            String str3 = extension;
            if (str3 == null || str3.length() == 0) {
                return number;
            }
            if (str2 == null || str2.length() == 0) {
                return null;
            }
            return number + extension;
        }

        public final boolean isValidPhoneNumber(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            String str = value;
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (Character.isDigit(str.charAt(i2))) {
                    i++;
                }
            }
            return 10 <= i && i <= 18;
        }
    }
}
