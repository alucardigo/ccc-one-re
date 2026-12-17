package com.cccis.cccone.views.workFile.areas.vehicle.claimOffice;

import android.content.res.AssetManager;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.framework.core.common.api.Tracer;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ClaimOfficeImpactPointRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\bJ\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002J\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "", "assetManager", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "labelsByCarrier", "", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "getLabelsByCarrier", "()Ljava/util/Map;", "labelsByCarrier$delegate", "Lkotlin/Lazy;", "labelsFor", "carrierCode", "load", "toEntry", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/PoiEntry;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRow;", "readRows", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClaimOfficeImpactPointRepository {
    private static final Map<Integer, String> LABEL_OVERRIDES;
    private static final Map<Integer, PointOfImpact> POI_BY_ID;
    private final AssetManager assetManager;

    /* JADX INFO: renamed from: labelsByCarrier$delegate, reason: from kotlin metadata */
    private final Lazy labelsByCarrier;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ClaimOfficeImpactPointRepository(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.assetManager = assetManager;
        this.labelsByCarrier = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.load();
            }
        });
    }

    private final Map<String, ClaimOfficePoiLabels> getLabelsByCarrier() {
        return (Map) this.labelsByCarrier.getValue();
    }

    public final ClaimOfficePoiLabels labelsFor(String carrierCode) {
        String string;
        if (carrierCode != null && (string = StringsKt.trim((CharSequence) carrierCode).toString()) != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String upperCase = string.toUpperCase(US);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase != null) {
                if (upperCase.length() <= 0) {
                    upperCase = null;
                }
                if (upperCase != null) {
                    return getLabelsByCarrier().get(upperCase);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    public final Map<String, ClaimOfficePoiLabels> load() {
        Pair pair;
        String string;
        List<ClaimOfficeImpactPointRow> rows = readRows();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = rows.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String carrierCode = ((ClaimOfficeImpactPointRow) next).getCarrierCode();
            if (carrierCode != null && (string = StringsKt.trim((CharSequence) carrierCode).toString()) != null) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String upperCase = string.toUpperCase(US);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase != null && upperCase.length() > 0) {
                    str = upperCase;
                }
            }
            Object obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(str, obj);
            }
            ((List) obj).add(next);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (str2 == null) {
                pair = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    PoiEntry entry2 = toEntry((ClaimOfficeImpactPointRow) it2.next());
                    if (entry2 != null) {
                        arrayList2.add(entry2);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (hashSet.add(((PoiEntry) obj2).getPoi())) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                if (arrayList4.isEmpty()) {
                    pair = null;
                } else {
                    pair = TuplesKt.to(str2, new ClaimOfficePoiLabels(arrayList4));
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    private final PoiEntry toEntry(ClaimOfficeImpactPointRow claimOfficeImpactPointRow) {
        Integer ciecaCode = claimOfficeImpactPointRow.getCiecaCode();
        PoiEntry poiEntry = null;
        if (ciecaCode != null) {
            int iIntValue = ciecaCode.intValue();
            String descriptionText = claimOfficeImpactPointRow.getDescriptionText();
            if (descriptionText != null) {
                if (StringsKt.isBlank(descriptionText)) {
                    descriptionText = null;
                }
                if (descriptionText != null) {
                    PointOfImpact pointOfImpact = POI_BY_ID.get(Integer.valueOf(iIntValue + 1));
                    if (pointOfImpact == null) {
                        return null;
                    }
                    String str = LABEL_OVERRIDES.get(ciecaCode);
                    if (str != null) {
                        descriptionText = str;
                    }
                    poiEntry = new PoiEntry(pointOfImpact, descriptionText);
                }
            }
        }
        return poiEntry;
    }

    private final List<ClaimOfficeImpactPointRow> readRows() {
        try {
            InputStream inputStreamOpen = this.assetManager.open(ClaimOfficeImpactPointRepositoryKt.CLAIM_OFFICE_IMPACT_POINTS_ASSET);
            try {
                InputStream inputStream = inputStreamOpen;
                Type type = new TypeToken<List<? extends ClaimOfficeImpactPointRow>>() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository$readRows$1$type$1
                }.getType();
                Gson gson = new Gson();
                Intrinsics.checkNotNull(inputStream);
                List<ClaimOfficeImpactPointRow> listEmptyList = (List) gson.fromJson(new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8), type);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                CloseableKt.closeFinally(inputStreamOpen, null);
                return listEmptyList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Unable to read ClaimOfficeImpactPoints.json", new Object[0]);
            return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: compiled from: ClaimOfficeImpactPointRepository.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository$Companion;", "", "<init>", "()V", "POI_BY_ID", "", "", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getPOI_BY_ID", "()Ljava/util/Map;", "LABEL_OVERRIDES", "", "getLABEL_OVERRIDES", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<Integer, PointOfImpact> getPOI_BY_ID() {
            return ClaimOfficeImpactPointRepository.POI_BY_ID;
        }

        public final Map<Integer, String> getLABEL_OVERRIDES() {
            return ClaimOfficeImpactPointRepository.LABEL_OVERRIDES;
        }
    }

    static {
        PointOfImpact[] pointOfImpactArrValues = PointOfImpact.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(pointOfImpactArrValues.length), 16));
        for (PointOfImpact pointOfImpact : pointOfImpactArrValues) {
            Integer value = pointOfImpact.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getId(...)");
            linkedHashMap.put(Integer.valueOf(value.intValue()), pointOfImpact);
        }
        POI_BY_ID = linkedHashMap;
        LABEL_OVERRIDES = MapsKt.mapOf(TuplesKt.to(14, Strings.UNKNOWN_STRING));
    }
}
