package com.cccis.cccone.services.workfile.events;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileEvents.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/services/workfile/events/WorkfileSearchResultUpdatedEvent;", "", "locationId", "", "<init>", "(I)V", "repairFacilityId", "getRepairFacilityId", "()I", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchResultUpdatedEvent {
    public static final int $stable = 0;
    private final int repairFacilityId;

    public WorkfileSearchResultUpdatedEvent(int i) {
        this.repairFacilityId = i;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }
}
