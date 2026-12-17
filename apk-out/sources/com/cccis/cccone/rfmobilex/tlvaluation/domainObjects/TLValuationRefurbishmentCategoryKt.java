package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: TLValuationRefurbishmentCategory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u001a\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0004\"\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0012"}, d2 = {"additionalRefurbishmentOptions", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "getAdditionalRefurbishmentOptions", "()Ljava/util/List;", "vehicleTypesForAdditionalRefurbishments", "", "", "getVehicleTypesForAdditionalRefurbishments", "()Ljava/util/Set;", "doesVehicleTypeHaveAdditionalRefurbishments", "", "vehicleTypeCode", "availableRefurbishmentCategories", "factoryRefurbishmentOptions", "getFactoryRefurbishmentOptions", "purchaseDateRefurbishmentOptions", "getPurchaseDateRefurbishmentOptions", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentCategoryKt {
    private static final List<TLValuationRefurbishmentCategory> factoryRefurbishmentOptions;
    private static final List<TLValuationRefurbishmentCategory> purchaseDateRefurbishmentOptions;
    private static final List<TLValuationRefurbishmentCategory> additionalRefurbishmentOptions = CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.CamperShell, TLValuationRefurbishmentCategory.CarpetKit, TLValuationRefurbishmentCategory.GrillGuard, TLValuationRefurbishmentCategory.SuspensionLift});
    private static final Set<String> vehicleTypesForAdditionalRefurbishments = SetsKt.setOf((Object[]) new String[]{"P", "U", "V"});

    public static final List<TLValuationRefurbishmentCategory> getAdditionalRefurbishmentOptions() {
        return additionalRefurbishmentOptions;
    }

    static {
        List<TLValuationRefurbishmentCategory> listListOf = CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.AfterFactoryOption1, TLValuationRefurbishmentCategory.AfterFactoryOption2, TLValuationRefurbishmentCategory.AfterFactoryOption3, TLValuationRefurbishmentCategory.AfterFactoryOption4, TLValuationRefurbishmentCategory.AfterFactoryOption5, TLValuationRefurbishmentCategory.AfterFactoryOption6});
        factoryRefurbishmentOptions = listListOf;
        purchaseDateRefurbishmentOptions = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.NewPaint, TLValuationRefurbishmentCategory.ReconditionedInterior, TLValuationRefurbishmentCategory.MaintenanceItems, TLValuationRefurbishmentCategory.SpecialWheels, TLValuationRefurbishmentCategory.CamperShell, TLValuationRefurbishmentCategory.CarpetKit, TLValuationRefurbishmentCategory.GrillGuard, TLValuationRefurbishmentCategory.SuspensionLift}), (Iterable) listListOf);
    }

    public static final Set<String> getVehicleTypesForAdditionalRefurbishments() {
        return vehicleTypesForAdditionalRefurbishments;
    }

    public static final boolean doesVehicleTypeHaveAdditionalRefurbishments(String str) {
        return str != null && vehicleTypesForAdditionalRefurbishments.contains(str);
    }

    public static final List<TLValuationRefurbishmentCategory> availableRefurbishmentCategories(String str) {
        if (doesVehicleTypeHaveAdditionalRefurbishments(str)) {
            return TLValuationRefurbishmentCategory.getEntries();
        }
        EnumEntries<TLValuationRefurbishmentCategory> entries = TLValuationRefurbishmentCategory.getEntries();
        ArrayList arrayList = new ArrayList();
        for (TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory : entries) {
            if (!additionalRefurbishmentOptions.contains(tLValuationRefurbishmentCategory)) {
                arrayList.add(tLValuationRefurbishmentCategory);
            }
        }
        return arrayList;
    }

    public static final List<TLValuationRefurbishmentCategory> getFactoryRefurbishmentOptions() {
        return factoryRefurbishmentOptions;
    }

    public static final List<TLValuationRefurbishmentCategory> getPurchaseDateRefurbishmentOptions() {
        return purchaseDateRefurbishmentOptions;
    }
}
