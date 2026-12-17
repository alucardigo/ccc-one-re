package com.cccis.cccone.services.location;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ILocationBasedDataUpdateService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/services/location/LocationBasedDataUpdatedEvent;", "", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "oldLocationId", "", "<init>", "(Lcom/cccis/cccone/domainobjects/RepairFacility;Ljava/lang/Integer;)V", "getRepairFacility", "()Lcom/cccis/cccone/domainobjects/RepairFacility;", "getOldLocationId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationBasedDataUpdatedEvent {
    public static final int $stable = 8;
    private final Integer oldLocationId;
    private final RepairFacility repairFacility;

    public LocationBasedDataUpdatedEvent(RepairFacility repairFacility, Integer num) {
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        this.repairFacility = repairFacility;
        this.oldLocationId = num;
    }

    public final Integer getOldLocationId() {
        return this.oldLocationId;
    }

    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }
}
