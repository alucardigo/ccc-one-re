package com.cccis.cccone.xrfmobile.core.string;

import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: String+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"toTitleCase", "", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class String_ExtKt {
    public static final String toTitleCase(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String str2 = str;
        if (StringsKt.isBlank(str2)) {
            return str;
        }
        return CollectionsKt.joinToString$default(new Regex("\\s+").split(StringsKt.trim((CharSequence) str2).toString(), 0), ServerSentEventKt.SPACE, null, null, 0, null, new Function1() { // from class: com.cccis.cccone.xrfmobile.core.string.String_ExtKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return String_ExtKt.toTitleCase$lambda$0((String) obj);
            }
        }, 30, null);
    }

    static final CharSequence toTitleCase$lambda$0(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        String lowerCase = word.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = lowerCase.charAt(0);
            sb.append((Object) (Character.isLowerCase(cCharAt) ? CharsKt.titlecase(cCharAt) : String.valueOf(cCharAt)));
            String strSubstring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            lowerCase = sb.toString();
        }
        return lowerCase;
    }
}
