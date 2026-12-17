package com.cccis.cccone.views.home.timeclock.punchFlow;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TimeClockVinMatcher.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0000\u001aB\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u0002H\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000eH\u0000\u001a\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\nH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"MIN_MATCHABLE_VIN_LENGTH", "", "VIN_LENGTH", "normalizeVin", "", "vin", "scannedVinForms", "", "scannedVin", "matchCandidatesByVin", "", "T", "candidates", "vinOf", "Lkotlin/Function1;", "classifyVinMatches", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification;", "matches", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockVinMatcherKt {
    private static final int MIN_MATCHABLE_VIN_LENGTH = 11;
    private static final int VIN_LENGTH = 17;

    public static final String normalizeVin(String str) throws IOException {
        if (str == null) {
            str = "";
        }
        String str2 = str;
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str2.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String upperCase = sb.toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() >= 11) {
            return upperCase;
        }
        return null;
    }

    public static final Set<String> scannedVinForms(String str) throws IOException {
        String strNormalizeVin = normalizeVin(str);
        if (strNormalizeVin == null) {
            return SetsKt.emptySet();
        }
        return strNormalizeVin.length() <= 17 ? SetsKt.setOf(strNormalizeVin) : SetsKt.setOf((Object[]) new String[]{strNormalizeVin, StringsKt.take(strNormalizeVin, 17), StringsKt.takeLast(strNormalizeVin, 17)});
    }

    public static final <T> List<T> matchCandidatesByVin(String str, List<? extends T> candidates, Function1<? super T, String> vinOf) throws IOException {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(vinOf, "vinOf");
        Set<String> setScannedVinForms = scannedVinForms(str);
        if (setScannedVinForms.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (T t : candidates) {
            String strNormalizeVin = normalizeVin(vinOf.invoke(t));
            if (strNormalizeVin != null && setScannedVinForms.contains(strNormalizeVin)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static final VinMatchClassification classifyVinMatches(List<TimeClockRepairOrderModel> matches) {
        Intrinsics.checkNotNullParameter(matches, "matches");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : matches) {
            if (hashSet.add(Long.valueOf(((TimeClockRepairOrderModel) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        if (size == 0) {
            return VinMatchClassification.None.INSTANCE;
        }
        if (size == 1) {
            return new VinMatchClassification.Single(((TimeClockRepairOrderModel) CollectionsKt.single((List) arrayList2)).getId());
        }
        return new VinMatchClassification.Many(arrayList2);
    }
}
