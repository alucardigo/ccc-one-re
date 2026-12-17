package com.cccis.cccone.views.repairMethods;

import android.content.DialogInterface;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.repairMethods.RepairMethodsMakeData;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RepairMethodsValidator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsValidator;", "", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "getReferenceDataService", "()Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "validate", "", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "validateVehicle", "isVehicleSupported", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsValidationResult;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RepairMethodsValidator {
    public static final int $stable = 8;
    private final ApplicationDialog appDialog;
    private final ReferenceDataService referenceDataService;

    static final void validate$lambda$0(DialogInterface dialogInterface, int i) {
    }

    static final void validate$lambda$1(DialogInterface dialogInterface, int i) {
    }

    public RepairMethodsValidator(ReferenceDataService referenceDataService, ApplicationDialog applicationDialog) {
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.referenceDataService = referenceDataService;
        this.appDialog = applicationDialog;
    }

    public /* synthetic */ RepairMethodsValidator(ReferenceDataService referenceDataService, ApplicationDialog applicationDialog, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(referenceDataService, (i & 2) != 0 ? null : applicationDialog);
    }

    public final ReferenceDataService getReferenceDataService() {
        return this.referenceDataService;
    }

    public final ApplicationDialog getAppDialog() {
        return this.appDialog;
    }

    public final boolean validate(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }
        try {
            RepairMethodsValidationResult repairMethodsValidationResultIsVehicleSupported = isVehicleSupported(vehicle);
            if (repairMethodsValidationResultIsVehicleSupported.getIsMakeSupported()) {
                if (repairMethodsValidationResultIsVehicleSupported.getIsYearSupported()) {
                    return true;
                }
                ApplicationDialog applicationDialog = this.appDialog;
                if (applicationDialog != null) {
                    applicationDialog.displayPositiveDialog(R.string.repair_methods_validation_title, "Vehicle year is out of range.  There are no repair procedures to view.", R.string.okButton, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsValidator$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            RepairMethodsValidator.validate$lambda$0(dialogInterface, i);
                        }
                    });
                }
                return false;
            }
            ApplicationDialog applicationDialog2 = this.appDialog;
            if (applicationDialog2 != null) {
                applicationDialog2.displayPositiveDialog(R.string.repair_methods_validation_title, "Vehicle not yet supported.   Please check CCC ONE desktop to view repair procedures for this vehicle.", R.string.okButton, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsValidator$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        RepairMethodsValidator.validate$lambda$1(dialogInterface, i);
                    }
                });
            }
            return false;
        } catch (Exception e) {
            Tracer.traceError(e, "RepairMethodsError", "Failed to validate vehicle make/year");
            return false;
        }
    }

    protected boolean validateVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        return vehicle.isValid();
    }

    private final RepairMethodsValidationResult isVehicleSupported(Vehicle vehicle) {
        Object lowerCase;
        String string;
        boolean z = false;
        if (!validateVehicle(vehicle)) {
            return new RepairMethodsValidationResult(false, false);
        }
        List listMo10966getItemList = this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_METHODS_MAKE_DATA, true);
        if (listMo10966getItemList.isEmpty()) {
            throw new RepairMethodReferenceDataError();
        }
        Iterator it = listMo10966getItemList.iterator();
        while (true) {
            lowerCase = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            RepairMethodsMakeData repairMethodsMakeData = (RepairMethodsMakeData) next;
            if (repairMethodsMakeData.isActive()) {
                String lowerCase2 = StringsKt.trim((CharSequence) repairMethodsMakeData.getMakeCode()).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String str = vehicle.makeCode;
                if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                    lowerCase = next;
                    break;
                }
            }
        }
        RepairMethodsMakeData repairMethodsMakeData2 = (RepairMethodsMakeData) lowerCase;
        Integer num = vehicle.year;
        if (repairMethodsMakeData2 != null && num != null) {
            if (repairMethodsMakeData2.getEndYear() != null) {
                if (num.intValue() >= repairMethodsMakeData2.getBeginYear()) {
                    int iIntValue = num.intValue();
                    Integer endYear = repairMethodsMakeData2.getEndYear();
                    Intrinsics.checkNotNull(endYear);
                    if (iIntValue <= endYear.intValue()) {
                        z = true;
                    }
                }
                return new RepairMethodsValidationResult(true, z);
            }
            return new RepairMethodsValidationResult(true, num.intValue() >= repairMethodsMakeData2.getBeginYear());
        }
        return new RepairMethodsValidationResult(false, false);
    }
}
