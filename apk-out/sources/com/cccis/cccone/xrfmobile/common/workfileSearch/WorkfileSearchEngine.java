package com.cccis.cccone.xrfmobile.common.workfileSearch;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.time.Clock;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;

/* JADX INFO: compiled from: WorkfileSearchEngine.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J8\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u001e\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f0\u0005*\u00020\u0006H\u0002J\u0014\u0010\u0011\u001a\u00020\r*\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchEngine;", "", "<init>", "()V", FirebaseAnalytics.Event.SEARCH, "", "Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;", "workfiles", FirebaseAnalytics.Param.TERM, "", "parse", "isPredefinedSearch", "Lkotlin/Pair;", "", "termComponents", "workFiles", "searchableElementValues", "match", "getSearchMatchKeys", "item", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchEngine {
    public static final WorkfileSearchEngine INSTANCE = new WorkfileSearchEngine();

    private WorkfileSearchEngine() {
    }

    public final List<WorkfileSearchItemModel> search(List<WorkfileSearchItemModel> workfiles, String term) throws IOException {
        Intrinsics.checkNotNullParameter(workfiles, "workfiles");
        Intrinsics.checkNotNullParameter(term, "term");
        List<String> list = parse(term);
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Pair<Boolean, List<WorkfileSearchItemModel>> pairIsPredefinedSearch = isPredefinedSearch(list, workfiles);
        if (pairIsPredefinedSearch.getFirst().booleanValue()) {
            List<WorkfileSearchItemModel> second = pairIsPredefinedSearch.getSecond();
            return second == null ? CollectionsKt.emptyList() : second;
        }
        List<WorkfileSearchItemModel> list2 = CollectionsKt.toList(workfiles);
        for (String str : list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (INSTANCE.match((WorkfileSearchItemModel) obj, str)) {
                    arrayList.add(obj);
                }
            }
            list2 = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchEngine$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WorkfileSearchEngine.search$lambda$1((WorkfileSearchItemModel) obj2);
                }
            }, new Function1() { // from class: com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchEngine$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WorkfileSearchEngine.search$lambda$2((WorkfileSearchItemModel) obj2);
                }
            }));
        }
        return list2;
    }

    static final Comparable search$lambda$1(WorkfileSearchItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLastNameOrCompany();
    }

    static final Comparable search$lambda$2(WorkfileSearchItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirstName();
    }

    private final List<String> parse(String term) throws IOException {
        String lowerCase = term.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\'' || cCharAt == '-' || cCharAt == '/' || cCharAt == '\\' || cCharAt == '_' || cCharAt == '|') {
                cCharAt = ' ';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        StringBuilder sb = new StringBuilder();
        int length = strJoinToString$default.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt2 = strJoinToString$default.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt2) || CharsKt.isWhitespace(cCharAt2)) {
                sb.append(cCharAt2);
            }
        }
        List listSplit$default = StringsKt.split$default((CharSequence) sb.toString(), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final Pair<Boolean, List<WorkfileSearchItemModel>> isPredefinedSearch(List<String> termComponents, List<WorkfileSearchItemModel> workFiles) {
        boolean z;
        ArrayList arrayList;
        String strJoinToString$default = CollectionsKt.joinToString$default(termComponents, ServerSentEventKt.SPACE, null, null, 0, null, null, 62, null);
        LocalDate date = TimeZoneKt.toLocalDateTime(Clock.System.INSTANCE.now(), TimeZone.INSTANCE.currentSystemDefault()).getDate();
        String lowerCase = QuickSearchId.MY_WORKFILES.getRawValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(strJoinToString$default, lowerCase)) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : workFiles) {
                if (((WorkfileSearchItemModel) obj).isEstimator()) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
            z = true;
        } else {
            z = false;
            arrayList = null;
        }
        String lowerCase2 = QuickSearchId.ARRIVED_TODAY.getRawValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(strJoinToString$default, lowerCase2)) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : workFiles) {
                LocalDateTime vehicleInDateTime = ((WorkfileSearchItemModel) obj2).getVehicleInDateTime();
                if (Intrinsics.areEqual(vehicleInDateTime != null ? vehicleInDateTime.getDate() : null, date)) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = arrayList3;
            z = true;
        }
        String lowerCase3 = QuickSearchId.SCHEDULED_OUT.getRawValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (Intrinsics.areEqual(strJoinToString$default, lowerCase3)) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : workFiles) {
                LocalDateTime vehicleOutDateTime = ((WorkfileSearchItemModel) obj3).getVehicleOutDateTime();
                if (Intrinsics.areEqual(vehicleOutDateTime != null ? vehicleOutDateTime.getDate() : null, date)) {
                    arrayList4.add(obj3);
                }
            }
            arrayList = arrayList4;
            z = true;
        }
        String lowerCase4 = QuickSearchId.ON_SITE.getRawValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        if (Intrinsics.areEqual(strJoinToString$default, lowerCase4)) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : workFiles) {
                WorkfileSearchItemModel workfileSearchItemModel = (WorkfileSearchItemModel) obj4;
                if (Intrinsics.areEqual((Object) workfileSearchItemModel.isVehicleIn(), (Object) true) && Intrinsics.areEqual((Object) workfileSearchItemModel.isVehicleOut(), (Object) false)) {
                    arrayList5.add(obj4);
                }
            }
            arrayList = arrayList5;
            z = true;
        }
        String lowerCase5 = QuickSearchId.ALL_WORKFILES.getRawValue().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
        if (Intrinsics.areEqual(strJoinToString$default, lowerCase5)) {
            return new Pair<>(true, workFiles);
        }
        return new Pair<>(Boolean.valueOf(z), arrayList != null ? CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchEngine$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return WorkfileSearchEngine.isPredefinedSearch$lambda$4((WorkfileSearchItemModel) obj5);
            }
        }, new Function1() { // from class: com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchEngine$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return WorkfileSearchEngine.isPredefinedSearch$lambda$5((WorkfileSearchItemModel) obj5);
            }
        })) : null);
    }

    static final Comparable isPredefinedSearch$lambda$4(WorkfileSearchItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLastNameOrCompany();
    }

    static final Comparable isPredefinedSearch$lambda$5(WorkfileSearchItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirstName();
    }

    private final List<Pair<String, String>> searchableElementValues(WorkfileSearchItemModel workfileSearchItemModel) {
        ArrayList arrayList = new ArrayList();
        Integer vehicleYear = workfileSearchItemModel.getVehicleYear();
        if (vehicleYear != null) {
            arrayList.add(TuplesKt.to(String.valueOf(vehicleYear.intValue()), "Vehicle Year"));
        }
        searchableElementValues$add(arrayList, workfileSearchItemModel.getRepairOrderNumber(), "RO Number");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getRawJobNumber(), "Job Number");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getCompanyName(), "Company Name");
        String firstName = workfileSearchItemModel.getFirstName();
        if (firstName.length() <= 0) {
            firstName = null;
        }
        searchableElementValues$add(arrayList, firstName, "First Name");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getLastName(), "Last Name");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getVehicleMakeName(), "Vehicle Make");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getVehicleModelName(), "Vehicle Model");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getVehicleMakeCode(), "Vehicle Make Code");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getVehicleModelCode(), "Vehicle Model Code");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getPhoneNumber(), "Phone Number");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getVehicleVin(), "Vin Number");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getVehicleLicensePlateNumber(), "License Plate Number");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getServiceWriterDisplayName(), "Service Writer");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getInsuranceClaimNumber(), "Claim Number");
        searchableElementValues$add(arrayList, workfileSearchItemModel.getInsuranceCompanyName(), "Insurance Company Name");
        return arrayList;
    }

    private static final void searchableElementValues$add(List<Pair<String, String>> list, String str, String str2) {
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            list.add(TuplesKt.to(lowerCase, str2));
        }
    }

    private final boolean match(WorkfileSearchItemModel workfileSearchItemModel, String str) {
        List<Pair<String, String>> listSearchableElementValues = searchableElementValues(workfileSearchItemModel);
        if ((listSearchableElementValues instanceof Collection) && listSearchableElementValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = listSearchableElementValues.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) ((Pair) it.next()).component1(), (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final List<String> getSearchMatchKeys(WorkfileSearchItemModel item, String term) throws IOException {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(term, "term");
        List<String> list = parse(term);
        if (isPredefinedSearch(list, CollectionsKt.listOf(item)).getFirst().booleanValue()) {
            return null;
        }
        List<Pair<String, String>> listSearchableElementValues = searchableElementValues(item);
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Iterator<T> it = listSearchableElementValues.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.contains$default((CharSequence) ((Pair) next).component1(), (CharSequence) str, false, 2, (Object) null));
            Pair pair = (Pair) next;
            String str2 = pair != null ? (String) pair.getSecond() : null;
            if (str2 != null && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }
}
