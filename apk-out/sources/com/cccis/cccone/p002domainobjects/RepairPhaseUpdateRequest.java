package com.cccis.cccone.p002domainobjects;

import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public final class RepairPhaseUpdateRequest {
    public Date completedDateTime;
    public final long id;
    public boolean isComplete;
    public boolean isMilestone;
    public final long repairOrderID;

    public RepairPhaseUpdateRequest(long j, long j2) {
        this.id = j;
        this.repairOrderID = j2;
    }
}
