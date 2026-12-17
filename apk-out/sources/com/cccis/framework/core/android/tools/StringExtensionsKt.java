package com.cccis.framework.core.android.tools;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0015\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\u0012\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\n\u0010\u0005\u001a\u00020\u0003*\u00020\u0003\u001a\u0012\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003\u001a\u0014\u0010\b\u001a\u00020\u0003*\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0001\u001a\u000e\u0010\n\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u0003\u001a\u0010\u0010\u000b\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00030\f\u001a\u0016\u0010\r\u001a\u00020\u000e*\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u001a\u0016\u0010\u0010\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110\u0012\u001a\u0018\u0010\u0013\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0011*\n\u0012\u0004\u0012\u0002H\u0011\u0018\u00010\u0012\u001a\f\u0010\u0013\u001a\u00020\u0003*\u0004\u0018\u00010\u0014\u001a\u001d\u0010\u0013\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0011*\n\u0012\u0004\u0012\u0002H\u0011\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"INDEX_NOT_FOUND", "", "countMatches", "", "substring", "reversed", "removeStart", "prefix", "ellipsize", "trimmedLength", "nullIfBlank", "joinByNewline", "", "equalsIgnoreCase", "", "otherString", "stringifyIterable", "T", "", "stringify", "", "", "([Ljava/lang/Object;)Ljava/lang/String;", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringExtensionsKt {
    public static final int INDEX_NOT_FOUND = -1;

    public static final int countMatches(String str, String substring) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(substring, "substring");
        String str2 = str;
        int i = 0;
        if (str2.length() == 0 || substring.length() == 0) {
            return 0;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, substring, 0, false, 4, (Object) null);
        while (iIndexOf$default != -1) {
            i++;
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, substring, iIndexOf$default + substring.length(), false, 4, (Object) null);
        }
        return i;
    }

    public static final String reversed(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String string = new StringBuilder(str).reverse().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String removeStart(String str, String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (str.length() == 0 || prefix.length() == 0 || !StringsKt.startsWith$default(str, prefix, false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String ellipsize(String str, int i) {
        if (str == null) {
            return "";
        }
        if (str.length() < i) {
            return str;
        }
        String strSubstring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "...";
    }

    public static final String nullIfBlank(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static final String joinByNewline(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        if (size == 0) {
            return "";
        }
        if (size == 1) {
            return list.get(0);
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final boolean equalsIgnoreCase(String str, String str2) {
        return StringsKt.equals(str, str2, true);
    }

    public static final <T> String stringifyIterable(Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(String.valueOf(it.next()));
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final <T> String stringify(Iterable<? extends T> iterable) {
        String strStringifyIterable;
        return (iterable == null || (strStringifyIterable = stringifyIterable(iterable)) == null) ? AbstractJsonLexerKt.NULL : strStringifyIterable;
    }

    public static final String stringify(int[] iArr) {
        Iterable<Integer> iterableAsIterable;
        String strStringifyIterable;
        return (iArr == null || (iterableAsIterable = ArraysKt.asIterable(iArr)) == null || (strStringifyIterable = stringifyIterable(iterableAsIterable)) == null) ? AbstractJsonLexerKt.NULL : strStringifyIterable;
    }

    public static final <T> String stringify(T[] tArr) {
        Iterable iterableAsIterable;
        String strStringifyIterable;
        return (tArr == null || (iterableAsIterable = ArraysKt.asIterable(tArr)) == null || (strStringifyIterable = stringifyIterable(iterableAsIterable)) == null) ? AbstractJsonLexerKt.NULL : strStringifyIterable;
    }
}
