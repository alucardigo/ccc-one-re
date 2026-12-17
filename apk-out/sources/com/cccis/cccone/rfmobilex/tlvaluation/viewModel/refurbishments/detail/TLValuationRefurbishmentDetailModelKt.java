package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toRefurbishmentModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentDetailModelKt {
    public static final TLValuationRefurbishmentModel toRefurbishmentModel(TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel) {
        TotalLossRefurbEngineType totalLossRefurbEngineTypeFromRawValue;
        TotalLossRefurbInteriorType totalLossRefurbInteriorTypeFromRawValue;
        TotalLossRefurbPaintType totalLossRefurbPaintTypeFromRawValue;
        Intrinsics.checkNotNullParameter(tLValuationRefurbishmentDetailModel, "<this>");
        PickerItem<TLValuationRefurbishmentCategory> selectedItem = tLValuationRefurbishmentDetailModel.getRefurbishmentCategory().getSelectedItem();
        if ((selectedItem != null ? selectedItem.getValue() : null) == TLValuationRefurbishmentCategory.RebuiltEngine) {
            TotalLossRefurbEngineType.Companion companion = TotalLossRefurbEngineType.INSTANCE;
            PickerItem<Integer> selectedItem2 = tLValuationRefurbishmentDetailModel.getRefurbishmentType().getSelectedItem();
            totalLossRefurbEngineTypeFromRawValue = companion.fromRawValue(selectedItem2 != null ? selectedItem2.getValue().intValue() : 0);
            if (totalLossRefurbEngineTypeFromRawValue == null) {
                totalLossRefurbEngineTypeFromRawValue = TotalLossRefurbEngineType.FuelNone;
            }
        } else {
            totalLossRefurbEngineTypeFromRawValue = TotalLossRefurbEngineType.FuelNone;
        }
        TotalLossRefurbEngineType totalLossRefurbEngineType = totalLossRefurbEngineTypeFromRawValue;
        PickerItem<TLValuationRefurbishmentCategory> selectedItem3 = tLValuationRefurbishmentDetailModel.getRefurbishmentCategory().getSelectedItem();
        if ((selectedItem3 != null ? selectedItem3.getValue() : null) == TLValuationRefurbishmentCategory.ReconditionedInterior) {
            TotalLossRefurbInteriorType.Companion companion2 = TotalLossRefurbInteriorType.INSTANCE;
            PickerItem<Integer> selectedItem4 = tLValuationRefurbishmentDetailModel.getRefurbishmentType().getSelectedItem();
            totalLossRefurbInteriorTypeFromRawValue = companion2.fromRawValue(selectedItem4 != null ? selectedItem4.getValue().intValue() : 0);
            if (totalLossRefurbInteriorTypeFromRawValue == null) {
                totalLossRefurbInteriorTypeFromRawValue = TotalLossRefurbInteriorType.None;
            }
        } else {
            totalLossRefurbInteriorTypeFromRawValue = TotalLossRefurbInteriorType.None;
        }
        TotalLossRefurbInteriorType totalLossRefurbInteriorType = totalLossRefurbInteriorTypeFromRawValue;
        PickerItem<TLValuationRefurbishmentCategory> selectedItem5 = tLValuationRefurbishmentDetailModel.getRefurbishmentCategory().getSelectedItem();
        if ((selectedItem5 != null ? selectedItem5.getValue() : null) == TLValuationRefurbishmentCategory.NewPaint) {
            TotalLossRefurbPaintType.Companion companion3 = TotalLossRefurbPaintType.INSTANCE;
            PickerItem<Integer> selectedItem6 = tLValuationRefurbishmentDetailModel.getRefurbishmentType().getSelectedItem();
            totalLossRefurbPaintTypeFromRawValue = companion3.fromRawValue(selectedItem6 != null ? selectedItem6.getValue().intValue() : 0);
            if (totalLossRefurbPaintTypeFromRawValue == null) {
                totalLossRefurbPaintTypeFromRawValue = TotalLossRefurbPaintType.None;
            }
        } else {
            totalLossRefurbPaintTypeFromRawValue = TotalLossRefurbPaintType.None;
        }
        TotalLossRefurbPaintType totalLossRefurbPaintType = totalLossRefurbPaintTypeFromRawValue;
        String refurbishmentId = tLValuationRefurbishmentDetailModel.getRefurbishmentId();
        PickerItem<TLValuationRefurbishmentCategory> selectedItem7 = tLValuationRefurbishmentDetailModel.getRefurbishmentCategory().getSelectedItem();
        return new TLValuationRefurbishmentModel(refurbishmentId, false, selectedItem7 != null ? selectedItem7.getValue() : null, totalLossRefurbEngineType, totalLossRefurbInteriorType, totalLossRefurbPaintType, tLValuationRefurbishmentDetailModel.getPrice().getValue(), tLValuationRefurbishmentDetailModel.getRefurbishmentDate().getValue(), null, tLValuationRefurbishmentDetailModel.getNumberOfTires().getValue(), tLValuationRefurbishmentDetailModel.getMileage().getValue(), tLValuationRefurbishmentDetailModel.getRefurbishmentDescription().getValue(), false, 258, null);
    }
}
