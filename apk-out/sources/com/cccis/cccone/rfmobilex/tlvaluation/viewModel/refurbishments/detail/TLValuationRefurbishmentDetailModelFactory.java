package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatter;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModelFactory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "refurbishments", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "refurbishment", "claimInfo", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "isReadOnly", "", "vehicleTypeCode", "", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentDetailModelFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ TLValuationRefurbishmentDetailModel createInstance$default(TLValuationRefurbishmentDetailModelFactory tLValuationRefurbishmentDetailModelFactory, List list, TLValuationRefurbishmentModel tLValuationRefurbishmentModel, TLValuationClaimModel tLValuationClaimModel, boolean z, String str, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        return tLValuationRefurbishmentDetailModelFactory.createInstance(list, tLValuationRefurbishmentModel, tLValuationClaimModel, z, str);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0046  */
    public final TLValuationRefurbishmentDetailModel createInstance(List<TLValuationRefurbishmentModel> refurbishments, TLValuationRefurbishmentModel refurbishment, TLValuationClaimModel claimInfo, boolean isReadOnly, String vehicleTypeCode) {
        String str;
        Object next;
        Object next2;
        String standardDateString$default;
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(refurbishments, "refurbishments");
        Intrinsics.checkNotNullParameter(refurbishment, "refurbishment");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Companion companion = INSTANCE;
        List refurbishmentCategories = companion.getRefurbishmentCategories(refurbishments, refurbishment, vehicleTypeCode);
        List<PickerItem<Integer>> refurbishmentTypes$tlvaluation = companion.getRefurbishmentTypes$tlvaluation(refurbishment.getCategory(), refurbishment);
        Integer price = refurbishment.getPrice();
        if (price != null) {
            str = new DecimalFormatter().format(price.intValue(), 0, 0, true);
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String id = refurbishment.getId();
        boolean zIsNew = refurbishment.isNew();
        Iterator it = refurbishmentCategories.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((PickerItem) next).isSelected());
        DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("category", "Refurbishment", (PickerItem) next, "Select...", refurbishmentCategories, true, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, 1792, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty = new FormFieldProperty(FirebaseAnalytics.Param.PRICE, "Price $", (Object) refurbishment.getPrice(), str, (String) null, true, (Integer) null, (Object) null, (Object) 999999, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 125136, (DefaultConstructorMarker) null);
        Iterator<T> it2 = refurbishmentTypes$tlvaluation.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!((PickerItem) next2).isSelected());
        DropDownFieldProperty dropDownFieldProperty2 = new DropDownFieldProperty("type", "Type", (PickerItem) next2, "Select...", (List) refurbishmentTypes$tlvaluation, true, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, 1280, (DefaultConstructorMarker) null);
        Integer mileage = refurbishment.getMileage();
        Integer mileage2 = refurbishment.getMileage();
        FormFieldProperty formFieldProperty2 = new FormFieldProperty("mileage", "Mileage since rebuild", (Object) mileage, (mileage2 == null || (strValueOf2 = String.valueOf(mileage2.intValue())) == null) ? "" : strValueOf2, (String) null, true, (Integer) null, (Object) null, (Object) 999999, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 125136, (DefaultConstructorMarker) null);
        Short numberOfTires = refurbishment.getNumberOfTires();
        Short numberOfTires2 = refurbishment.getNumberOfTires();
        FormFieldProperty formFieldProperty3 = new FormFieldProperty("numberOfTires", "No. of Tires", (Object) numberOfTires, (numberOfTires2 == null || (strValueOf = String.valueOf((int) numberOfTires2.shortValue())) == null) ? "" : strValueOf, (String) null, false, (Integer) null, (Object) null, (Object) (short) 20, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 125168, (DefaultConstructorMarker) null);
        LocalDateTime date = refurbishment.getDate();
        LocalDateTime date2 = refurbishment.getDate();
        FormFieldProperty formFieldProperty4 = new FormFieldProperty("date", "Date", (Object) date, (date2 == null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(date2, false, 1, null)) == null) ? "" : standardDateString$default, (String) null, true, (Integer) null, (Object) null, (Object) null, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 125392, (DefaultConstructorMarker) null);
        String description = refurbishment.getDescription();
        String description2 = refurbishment.getDescription();
        return new TLValuationRefurbishmentDetailModel(id, zIsNew, isReadOnly, claimInfo, dropDownFieldProperty, formFieldProperty, dropDownFieldProperty2, formFieldProperty2, formFieldProperty3, formFieldProperty4, new FormFieldProperty("description", "Description", (Object) description, description2 == null ? "" : description2, (String) null, true, (Integer) 50, (Object) null, (Object) null, !isReadOnly, isReadOnly, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 125328, (DefaultConstructorMarker) null), (FormFieldValidationError) null, (FormFieldValidationError) null, 6144, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailModelFactory.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J-\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00060\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModelFactory$Companion;", "", "<init>", "()V", "getRefurbishmentCategories", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "refurbishments", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "refurbishment", "vehicleTypeCode", "", "getRefurbishmentTypes", "", "category", "getRefurbishmentTypes$tlvaluation", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: TLValuationRefurbishmentDetailModelFactory.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TLValuationRefurbishmentCategory.values().length];
                try {
                    iArr[TLValuationRefurbishmentCategory.RebuiltEngine.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TLValuationRefurbishmentCategory.NewPaint.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TLValuationRefurbishmentCategory.ReconditionedInterior.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<PickerItem<TLValuationRefurbishmentCategory>> getRefurbishmentCategories(List<TLValuationRefurbishmentModel> refurbishments, TLValuationRefurbishmentModel refurbishment, String vehicleTypeCode) {
            List<TLValuationRefurbishmentCategory> listAvailableRefurbishmentCategories = TLValuationRefurbishmentCategoryKt.availableRefurbishmentCategories(vehicleTypeCode);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAvailableRefurbishmentCategories) {
                TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory = (TLValuationRefurbishmentCategory) obj;
                List<TLValuationRefurbishmentModel> list = refurbishments;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            TLValuationRefurbishmentModel tLValuationRefurbishmentModel = (TLValuationRefurbishmentModel) it.next();
                            if (tLValuationRefurbishmentModel.getCategory() == tLValuationRefurbishmentCategory && !tLValuationRefurbishmentModel.isStub()) {
                                if (refurbishment.getCategory() != tLValuationRefurbishmentCategory) {
                                    break;
                                }
                            }
                        }
                    }
                }
                arrayList.add(obj);
            }
            ArrayList<TLValuationRefurbishmentCategory> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory2 : arrayList2) {
                arrayList3.add(new PickerItem(tLValuationRefurbishmentCategory2.name(), tLValuationRefurbishmentCategory2.getDescription(), tLValuationRefurbishmentCategory2, refurbishment.getCategory() == tLValuationRefurbishmentCategory2));
            }
            return arrayList3;
        }

        public final List<PickerItem<Integer>> getRefurbishmentTypes$tlvaluation(TLValuationRefurbishmentCategory category, TLValuationRefurbishmentModel refurbishment) {
            TotalLossRefurbEngineType engineType;
            TotalLossRefurbPaintType paintType;
            TotalLossRefurbInteriorType interiorType;
            if (category == null) {
                return CollectionsKt.emptyList();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[category.ordinal()];
            if (i == 1) {
                List<TotalLossRefurbEngineType> listListOf = CollectionsKt.listOf((Object[]) new TotalLossRefurbEngineType[]{TotalLossRefurbEngineType.Gas, TotalLossRefurbEngineType.Diesel});
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
                for (TotalLossRefurbEngineType totalLossRefurbEngineType : listListOf) {
                    arrayList.add(new PickerItem(totalLossRefurbEngineType.name(), totalLossRefurbEngineType.getDescription(), totalLossRefurbEngineType.getRawValue(), (refurbishment == null || (engineType = refurbishment.getEngineType()) == null || engineType.getRawValue().intValue() != totalLossRefurbEngineType.getRawValue().intValue()) ? false : true));
                }
                return arrayList;
            }
            if (i == 2) {
                List<TotalLossRefurbPaintType> listListOf2 = CollectionsKt.listOf((Object[]) new TotalLossRefurbPaintType[]{TotalLossRefurbPaintType.Basic, TotalLossRefurbPaintType.Standard, TotalLossRefurbPaintType.Custom});
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
                for (TotalLossRefurbPaintType totalLossRefurbPaintType : listListOf2) {
                    arrayList2.add(new PickerItem(totalLossRefurbPaintType.name(), totalLossRefurbPaintType.getDescription(), totalLossRefurbPaintType.getRawValue(), (refurbishment == null || (paintType = refurbishment.getPaintType()) == null || paintType.getRawValue().intValue() != totalLossRefurbPaintType.getRawValue().intValue()) ? false : true));
                }
                return arrayList2;
            }
            if (i == 3) {
                List<TotalLossRefurbInteriorType> listListOf3 = CollectionsKt.listOf((Object[]) new TotalLossRefurbInteriorType[]{TotalLossRefurbInteriorType.Leather, TotalLossRefurbInteriorType.Cloth, TotalLossRefurbInteriorType.Vinyl});
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf3, 10));
                for (TotalLossRefurbInteriorType totalLossRefurbInteriorType : listListOf3) {
                    arrayList3.add(new PickerItem(totalLossRefurbInteriorType.name(), totalLossRefurbInteriorType.getDescription(), totalLossRefurbInteriorType.getRawValue(), (refurbishment == null || (interiorType = refurbishment.getInteriorType()) == null || interiorType.getRawValue().intValue() != totalLossRefurbInteriorType.getRawValue().intValue()) ? false : true));
                }
                return arrayList3;
            }
            return CollectionsKt.emptyList();
        }
    }
}
