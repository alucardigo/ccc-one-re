package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/LaborTypeFilterModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RepairOrderFilterModel;", "laborType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;)V", "getLaborType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;", "name", "", "getName", "()Ljava/lang/String;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaborTypeFilterModel extends RepairOrderFilterModel {
    private final TimecardLaborType laborType;
    private final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaborTypeFilterModel(TimecardLaborType laborType) {
        super("laborType");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        this.laborType = laborType;
        this.name = laborType.name();
    }

    public final TimecardLaborType getLaborType() {
        return this.laborType;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.RepairOrderFilterModel
    public String getName() {
        return this.name;
    }
}
