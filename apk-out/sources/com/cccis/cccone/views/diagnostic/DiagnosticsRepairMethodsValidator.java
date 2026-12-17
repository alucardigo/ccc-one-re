package com.cccis.cccone.views.diagnostic;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.repairMethods.RepairMethodsValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsRepairMethodsValidator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/DiagnosticsRepairMethodsValidator;", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsValidator;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "validateVehicle", "", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsRepairMethodsValidator extends RepairMethodsValidator {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsRepairMethodsValidator(ReferenceDataService referenceDataService) {
        super(referenceDataService, null, 2, null);
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
    }

    @Override // com.cccis.cccone.views.repairMethods.RepairMethodsValidator
    protected boolean validateVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        if (vehicle.year != null && vehicle.makeCode != null) {
            String str = vehicle.vin;
            if ((str != null ? str.length() : 0) >= 17) {
                return true;
            }
        }
        return false;
    }
}
