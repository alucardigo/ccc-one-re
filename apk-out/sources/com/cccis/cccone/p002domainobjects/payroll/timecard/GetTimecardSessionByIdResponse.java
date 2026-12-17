package com.cccis.cccone.p002domainobjects.payroll.timecard;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetTimecardSessionByIdResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/timecard/GetTimecardSessionByIdResponse;", "", "timecardSession", "Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;Lcom/cccis/cccone/domainobjects/RepairFacility;)V", "getTimecardSession", "()Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;", "setTimecardSession", "(Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;)V", "getRepairFacility", "()Lcom/cccis/cccone/domainobjects/RepairFacility;", "setRepairFacility", "(Lcom/cccis/cccone/domainobjects/RepairFacility;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetTimecardSessionByIdResponse {
    private RepairFacility repairFacility;
    private TimeCardSession timecardSession;

    public static /* synthetic */ GetTimecardSessionByIdResponse copy$default(GetTimecardSessionByIdResponse getTimecardSessionByIdResponse, TimeCardSession timeCardSession, RepairFacility repairFacility, int i, Object obj) {
        if ((i & 1) != 0) {
            timeCardSession = getTimecardSessionByIdResponse.timecardSession;
        }
        if ((i & 2) != 0) {
            repairFacility = getTimecardSessionByIdResponse.repairFacility;
        }
        return getTimecardSessionByIdResponse.copy(timeCardSession, repairFacility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TimeCardSession getTimecardSession() {
        return this.timecardSession;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }

    public final GetTimecardSessionByIdResponse copy(TimeCardSession timecardSession, RepairFacility repairFacility) {
        Intrinsics.checkNotNullParameter(timecardSession, "timecardSession");
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        return new GetTimecardSessionByIdResponse(timecardSession, repairFacility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTimecardSessionByIdResponse)) {
            return false;
        }
        GetTimecardSessionByIdResponse getTimecardSessionByIdResponse = (GetTimecardSessionByIdResponse) other;
        return Intrinsics.areEqual(this.timecardSession, getTimecardSessionByIdResponse.timecardSession) && Intrinsics.areEqual(this.repairFacility, getTimecardSessionByIdResponse.repairFacility);
    }

    public int hashCode() {
        return (this.timecardSession.hashCode() * 31) + this.repairFacility.hashCode();
    }

    public String toString() {
        return "GetTimecardSessionByIdResponse(timecardSession=" + this.timecardSession + ", repairFacility=" + this.repairFacility + ")";
    }

    public GetTimecardSessionByIdResponse(TimeCardSession timecardSession, RepairFacility repairFacility) {
        Intrinsics.checkNotNullParameter(timecardSession, "timecardSession");
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        this.timecardSession = timecardSession;
        this.repairFacility = repairFacility;
    }

    public final TimeCardSession getTimecardSession() {
        return this.timecardSession;
    }

    public final void setTimecardSession(TimeCardSession timeCardSession) {
        Intrinsics.checkNotNullParameter(timeCardSession, "<set-?>");
        this.timecardSession = timeCardSession;
    }

    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }

    public final void setRepairFacility(RepairFacility repairFacility) {
        Intrinsics.checkNotNullParameter(repairFacility, "<set-?>");
        this.repairFacility = repairFacility;
    }
}
