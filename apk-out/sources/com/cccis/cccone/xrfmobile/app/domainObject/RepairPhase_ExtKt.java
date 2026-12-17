package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: RepairPhase+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedRepairPhase", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "Lcom/cccis/cccone/domainobjects/RepairPhase;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RepairPhase_ExtKt {
    public static final RepairPhase toSharedRepairPhase(com.cccis.cccone.p002domainobjects.RepairPhase repairPhase) {
        Intrinsics.checkNotNullParameter(repairPhase, "<this>");
        long j = repairPhase.id;
        String name = repairPhase.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        Date date = repairPhase.originalStartDateTime;
        LocalDateTime localDateTime = date != null ? WorkfileSearchServiceWrapperKt.toLocalDateTime(date) : null;
        Date date2 = repairPhase.scheduledCompleteDateTime;
        LocalDateTime localDateTime2 = date2 != null ? WorkfileSearchServiceWrapperKt.toLocalDateTime(date2) : null;
        Date date3 = repairPhase.completedDateTime;
        return new RepairPhase(j, name, localDateTime, localDateTime2, date3 != null ? WorkfileSearchServiceWrapperKt.toLocalDateTime(date3) : null, repairPhase.isComplete, repairPhase.isMilestone);
    }
}
