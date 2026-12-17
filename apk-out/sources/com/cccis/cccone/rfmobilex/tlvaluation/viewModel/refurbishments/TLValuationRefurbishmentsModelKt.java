package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRefurbishmentsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toRefurb", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentsModelKt {
    public static final Refurb toRefurb(TLValuationRefurbishmentModel tLValuationRefurbishmentModel) {
        Short numberOfTires;
        Intrinsics.checkNotNullParameter(tLValuationRefurbishmentModel, "<this>");
        TLValuationRefurbishmentCategory category = tLValuationRefurbishmentModel.getCategory();
        String rawValue = category != null ? category.getRawValue() : null;
        TLValuationRefurbishmentCategory category2 = tLValuationRefurbishmentModel.getCategory();
        String description = category2 != null ? category2.getDescription() : null;
        Integer mileage = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.RebuiltTransmission, TLValuationRefurbishmentCategory.RebuiltEngine}), tLValuationRefurbishmentModel.getCategory()) ? tLValuationRefurbishmentModel.getMileage() : null;
        Integer numValueOf = (tLValuationRefurbishmentModel.getCategory() != TLValuationRefurbishmentCategory.NewTires || (numberOfTires = tLValuationRefurbishmentModel.getNumberOfTires()) == null) ? null : Integer.valueOf(numberOfTires.shortValue());
        TotalLossRefurbEngineType engineType = tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.RebuiltEngine ? tLValuationRefurbishmentModel.getEngineType() : null;
        TotalLossRefurbPaintType paintType = tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.NewPaint ? tLValuationRefurbishmentModel.getPaintType() : null;
        TotalLossRefurbInteriorType interiorType = tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.ReconditionedInterior ? tLValuationRefurbishmentModel.getInteriorType() : null;
        return new Refurb(rawValue, description, tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.RestoredVehicle ? null : tLValuationRefurbishmentModel.getPrice(), CollectionsKt.contains(TLValuationRefurbishmentCategoryKt.getPurchaseDateRefurbishmentOptions(), tLValuationRefurbishmentModel.getCategory()) ? tLValuationRefurbishmentModel.getDate() : null, Boolean.valueOf(tLValuationRefurbishmentModel.getDate() != null), mileage, engineType, paintType, numValueOf, (String) null, interiorType, tLValuationRefurbishmentModel.getDescription(), tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.RestoredVehicle ? tLValuationRefurbishmentModel.getPrice() : null, 512, (DefaultConstructorMarker) null);
    }
}
