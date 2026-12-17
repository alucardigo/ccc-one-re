package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkOrders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u001a\f\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0002¨\u0006\t"}, d2 = {"asWorkerType", "Lcom/cccis/cccone/domainobjects/WorkerType;", "", "asWagePayType", "Lcom/cccis/cccone/domainobjects/WagePayType;", "asTeamType", "Lcom/cccis/cccone/domainobjects/TeamType;", "asLaborType", "Lcom/cccis/cccone/domainobjects/LaborType;", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkOrdersKt {
    public static final WorkerType asWorkerType(int i) {
        for (WorkerType workerType : WorkerType.values()) {
            if (i == workerType.getValue()) {
                return workerType;
            }
        }
        return null;
    }

    public static final WagePayType asWagePayType(int i) {
        for (WagePayType wagePayType : WagePayType.values()) {
            if (i == wagePayType.getValue()) {
                return wagePayType;
            }
        }
        return null;
    }

    public static final TeamType asTeamType(int i) {
        for (TeamType teamType : TeamType.values()) {
            if (i == teamType.getValue()) {
                return teamType;
            }
        }
        return null;
    }

    public static final LaborType asLaborType(int i) {
        for (LaborType laborType : LaborType.values()) {
            if (i == laborType.getValue()) {
                return laborType;
            }
        }
        return null;
    }
}
