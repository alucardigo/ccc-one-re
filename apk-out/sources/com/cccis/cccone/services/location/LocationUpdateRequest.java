package com.cccis.cccone.services.location;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ILocationBasedDataUpdateService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/location/LocationUpdateRequest;", "", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "<init>", "(Lcom/cccis/cccone/domainobjects/RepairFacility;)V", "getRepairFacility", "()Lcom/cccis/cccone/domainobjects/RepairFacility;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationUpdateRequest {
    public static final int $stable = 8;
    private final RepairFacility repairFacility;

    public LocationUpdateRequest(RepairFacility repairFacility) {
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        this.repairFacility = repairFacility;
    }

    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }
}
