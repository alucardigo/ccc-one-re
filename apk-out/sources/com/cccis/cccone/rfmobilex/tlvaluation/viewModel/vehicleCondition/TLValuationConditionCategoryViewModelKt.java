package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.ECA;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating;
import kotlin.Metadata;

/* JADX INFO: compiled from: TLValuationConditionCategoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toECA", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationConditionCategoryViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ECA toECA(VehicleConditionDetailModel vehicleConditionDetailModel) {
        String conditionCode = vehicleConditionDetailModel.getConditionCode();
        VehicleConditionRating rating = vehicleConditionDetailModel.getRating();
        return new ECA(conditionCode, rating != null ? Integer.valueOf(rating.getRawValue().byteValue()) : null, null, vehicleConditionDetailModel.getNotes().getValue());
    }
}
