package com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate;

import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;

/* JADX INFO: compiled from: LicensePlateExpirationParser.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH\u0002J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH\u0002J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateExpirationParser;", "", "<init>", "()V", "parse", "Lkotlinx/datetime/LocalDateTime;", "textLines", "", "", "parseLine", "line", "parseAcrossLines", "tokenizeWords", "extractMonthToken", "extractYearToken", "parseMonthNameThenYear", "parseYearThenMonthName", "parseNumericMonthYear", "parseNumericYearMonth", "toLocalDateTime", "monthToken", "yearToken", "monthNumber", "", "token", "(Ljava/lang/String;)Ljava/lang/Integer;", "normalizeYear", "parseNumericMonthToken", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LicensePlateExpirationParser {
    public final LocalDateTime parse(List<String> textLines) {
        Intrinsics.checkNotNullParameter(textLines, "textLines");
        LocalDateTime localDateTime = (LocalDateTime) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(textLines), new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateExpirationParser$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LicensePlateExpirationParser.parse$lambda$0(this.f$0, (String) obj);
            }
        }));
        if (localDateTime != null) {
            return localDateTime;
        }
        LocalDateTime acrossLines = parseAcrossLines(textLines);
        if (acrossLines != null) {
            return acrossLines;
        }
        return null;
    }

    static final LocalDateTime parse$lambda$0(LicensePlateExpirationParser licensePlateExpirationParser, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return licensePlateExpirationParser.parseLine(it);
    }

    private final LocalDateTime parseLine(String line) {
        String upperCase = line.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        LocalDateTime monthNameThenYear = parseMonthNameThenYear(upperCase);
        return (monthNameThenYear == null && (monthNameThenYear = parseYearThenMonthName(upperCase)) == null && (monthNameThenYear = parseNumericMonthYear(upperCase)) == null) ? parseNumericYearMonth(upperCase) : monthNameThenYear;
    }

    private final LocalDateTime parseAcrossLines(List<String> textLines) {
        Object next;
        List<String> list = textLines;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            arrayList.add(StringsKt.trim((CharSequence) upperCase).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            Pair pair = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next2;
            String strExtractMonthToken = extractMonthToken(str);
            if (strExtractMonthToken != null) {
                boolean z = parseNumericMonthToken(strExtractMonthToken) != null;
                boolean zContainsMatchIn = new Regex("\\b\\d{1,2}:\\d{2}\\b").containsMatchIn(str);
                if (!z || !zContainsMatchIn) {
                    pair = TuplesKt.to(Integer.valueOf(i2), strExtractMonthToken);
                }
            }
            if (pair != null) {
                arrayList4.add(pair);
            }
            i2 = i3;
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList3) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String strExtractYearToken = extractYearToken((String) obj2);
            Pair pair2 = strExtractYearToken != null ? TuplesKt.to(Integer.valueOf(i), strExtractYearToken) : null;
            if (pair2 != null) {
                arrayList6.add(pair2);
            }
            i = i4;
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            if (((String) ((Pair) obj3).component2()).length() == 4) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = arrayList8;
        if (!arrayList9.isEmpty()) {
            arrayList7 = arrayList9;
        }
        final ArrayList arrayList10 = arrayList7;
        if (arrayList5.isEmpty() || arrayList10.isEmpty()) {
            return null;
        }
        Iterator it3 = SequencesKt.flatMap(CollectionsKt.asSequence(arrayList5), new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateExpirationParser$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return LicensePlateExpirationParser.parseAcrossLines$lambda$6(arrayList10, (Pair) obj4);
            }
        }).iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                Pair pair3 = (Pair) next;
                int iAbs = Math.abs(((Number) ((Pair) pair3.component1()).getFirst()).intValue() - ((Number) ((Pair) pair3.component2()).getFirst()).intValue());
                do {
                    Object next3 = it3.next();
                    Pair pair4 = (Pair) next3;
                    int iAbs2 = Math.abs(((Number) ((Pair) pair4.component1()).getFirst()).intValue() - ((Number) ((Pair) pair4.component2()).getFirst()).intValue());
                    if (iAbs > iAbs2) {
                        next = next3;
                        iAbs = iAbs2;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        Pair pair5 = (Pair) next;
        if (pair5 == null) {
            return null;
        }
        return toLocalDateTime((String) ((Pair) pair5.getFirst()).getSecond(), (String) ((Pair) pair5.getSecond()).getSecond());
    }

    static final Sequence parseAcrossLines$lambda$6(List list, final Pair month) {
        Intrinsics.checkNotNullParameter(month, "month");
        return SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(list), new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateExpirationParser$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LicensePlateExpirationParser.parseAcrossLines$lambda$6$0(month, (Pair) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateExpirationParser$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LicensePlateExpirationParser.parseAcrossLines$lambda$6$1(month, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseAcrossLines$lambda$6$0(Pair pair, Pair year) {
        Intrinsics.checkNotNullParameter(year, "year");
        return ((Number) year.getFirst()).intValue() != ((Number) pair.getFirst()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parseAcrossLines$lambda$6$1(Pair pair, Pair year) {
        Intrinsics.checkNotNullParameter(year, "year");
        return TuplesKt.to(pair, year);
    }

    private final List<String> tokenizeWords(String line) {
        String upperCase = line.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        List<String> listSplit = new Regex("[^A-Z0-9]+").split(upperCase, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
        Iterator<T> it = listSplit.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final String extractMonthToken(String line) {
        Object next;
        Iterator<T> it = tokenizeWords(line).iterator();
        while (it.hasNext()) {
            next = it.next();
            String str = (String) next;
            if (monthNumber(str) != null || parseNumericMonthToken(str) != null) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    private final String extractYearToken(String line) {
        Object obj;
        Object next;
        Integer numNormalizeYear;
        int iIntValue;
        Integer numNormalizeYear2;
        int iIntValue2;
        List<String> list = tokenizeWords(line);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String str = (String) obj2;
            String str2 = str;
            int i = 0;
            while (true) {
                if (i >= str2.length()) {
                    if (str.length() != 2 && str.length() != 4) {
                        break;
                    }
                    arrayList.add(obj2);
                    break;
                }
                if (!Character.isDigit(str2.charAt(i))) {
                    break;
                }
                i++;
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = (String) next;
            if (str3.length() == 4 && (numNormalizeYear2 = normalizeYear(str3)) != null && 2000 <= (iIntValue2 = numNormalizeYear2.intValue()) && iIntValue2 < 2100) {
                break;
            }
        }
        String str4 = (String) next;
        if (str4 != null) {
            return str4;
        }
        for (Object obj3 : arrayList2) {
            String str5 = (String) obj3;
            if (str5.length() == 2 && (numNormalizeYear = normalizeYear(str5)) != null && 2000 <= (iIntValue = numNormalizeYear.intValue()) && iIntValue < 2100) {
                obj = obj3;
                break;
            }
        }
        return (String) obj;
    }

    private final LocalDateTime parseMonthNameThenYear(String line) {
        String str;
        String str2;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("\\b(JAN|JANUARY|FEB|FEBRUARY|MAR|MARCH|APR|APRIL|MAY|JUN|JUNE|JUL|JULY|AUG|AUGUST|SEP|SEPT|SEPTEMBER|OCT|OCTOBER|NOV|NOVEMBER|DEC|DECEMBER)[\\s\\-\\./,]*([0-9]{2,4})\\b"), line, 0, 2, null);
        if (matchResultFind$default == null || (str = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 1)) == null || (str2 = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 2)) == null) {
            return null;
        }
        return toLocalDateTime(str, str2);
    }

    private final LocalDateTime parseYearThenMonthName(String line) {
        String str;
        String str2;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("\\b([0-9]{2,4})[\\s\\-\\./,]*(JAN|JANUARY|FEB|FEBRUARY|MAR|MARCH|APR|APRIL|MAY|JUN|JUNE|JUL|JULY|AUG|AUGUST|SEP|SEPT|SEPTEMBER|OCT|OCTOBER|NOV|NOVEMBER|DEC|DECEMBER)\\b"), line, 0, 2, null);
        if (matchResultFind$default == null || (str = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 1)) == null || (str2 = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 2)) == null) {
            return null;
        }
        return toLocalDateTime(str2, str);
    }

    private final LocalDateTime parseNumericMonthYear(String line) {
        String str;
        String str2;
        Integer intOrNull;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("\\b(0?[1-9]|1[0-2])[\\s\\-\\./](\\d{2,4})\\b"), line, 0, 2, null);
        if (matchResultFind$default != null && (str = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 1)) != null && (str2 = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 2)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            int iIntValue = intOrNull.intValue();
            Integer numNormalizeYear = normalizeYear(str2);
            if (numNormalizeYear != null) {
                return LocalDateTimeKt.LocalDateTime(numNormalizeYear.intValue(), iIntValue, 1, 0, 0, 0, 0);
            }
        }
        return null;
    }

    private final LocalDateTime parseNumericYearMonth(String line) {
        String str;
        String str2;
        Integer intOrNull;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("\\b(\\d{2,4})[\\s\\-\\./](0?[1-9]|1[0-2])\\b"), line, 0, 2, null);
        if (matchResultFind$default != null && (str = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 1)) != null && (str2 = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 2)) != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            int iIntValue = intOrNull.intValue();
            Integer numNormalizeYear = normalizeYear(str);
            if (numNormalizeYear != null) {
                return LocalDateTimeKt.LocalDateTime(numNormalizeYear.intValue(), iIntValue, 1, 0, 0, 0, 0);
            }
        }
        return null;
    }

    private final LocalDateTime toLocalDateTime(String monthToken, String yearToken) {
        int iIntValue;
        Integer numMonthNumber = monthNumber(monthToken);
        if (numMonthNumber == null) {
            Integer numericMonthToken = parseNumericMonthToken(monthToken);
            if (numericMonthToken != null) {
                iIntValue = numericMonthToken.intValue();
            }
            return null;
        }
        iIntValue = numMonthNumber.intValue();
        int i = iIntValue;
        Integer numNormalizeYear = normalizeYear(yearToken);
        if (numNormalizeYear != null) {
            return LocalDateTimeKt.LocalDateTime(numNormalizeYear.intValue(), i, 1, 0, 0, 0, 0);
        }
        return null;
    }

    private final Integer monthNumber(String token) {
        String upperCase = token.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (StringsKt.startsWith$default(upperCase, "JAN", false, 2, (Object) null)) {
            return 1;
        }
        if (StringsKt.startsWith$default(upperCase, "FEB", false, 2, (Object) null)) {
            return 2;
        }
        if (StringsKt.startsWith$default(upperCase, "MAR", false, 2, (Object) null)) {
            return 3;
        }
        if (StringsKt.startsWith$default(upperCase, "APR", false, 2, (Object) null)) {
            return 4;
        }
        if (StringsKt.startsWith$default(upperCase, "MAY", false, 2, (Object) null)) {
            return 5;
        }
        if (StringsKt.startsWith$default(upperCase, "JUN", false, 2, (Object) null)) {
            return 6;
        }
        if (StringsKt.startsWith$default(upperCase, "JUL", false, 2, (Object) null)) {
            return 7;
        }
        if (StringsKt.startsWith$default(upperCase, "AUG", false, 2, (Object) null)) {
            return 8;
        }
        if (StringsKt.startsWith$default(upperCase, "SEP", false, 2, (Object) null)) {
            return 9;
        }
        if (StringsKt.startsWith$default(upperCase, "OCT", false, 2, (Object) null)) {
            return 10;
        }
        if (StringsKt.startsWith$default(upperCase, "NOV", false, 2, (Object) null)) {
            return 11;
        }
        return StringsKt.startsWith$default(upperCase, "DEC", false, 2, (Object) null) ? 12 : null;
    }

    private final Integer normalizeYear(String token) {
        Integer intOrNull = StringsKt.toIntOrNull(token);
        if (intOrNull == null) {
            return null;
        }
        int iIntValue = intOrNull.intValue();
        int length = token.length();
        if (length == 2) {
            return Integer.valueOf(iIntValue + Constants.MAX_URL_LENGTH);
        }
        if (length != 4) {
            return null;
        }
        return intOrNull;
    }

    private final Integer parseNumericMonthToken(String token) {
        String str = token;
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return null;
            }
        }
        Integer intOrNull = StringsKt.toIntOrNull(token);
        if (intOrNull != null) {
            intOrNull.intValue();
            int iIntValue = intOrNull.intValue();
            if (1 <= iIntValue && iIntValue < 13) {
                return intOrNull;
            }
        }
        return null;
    }
}
