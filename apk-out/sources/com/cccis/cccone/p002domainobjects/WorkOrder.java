package com.cccis.cccone.p002domainobjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001e\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010)\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R \u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b3\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkOrder;", "", "<init>", "()V", "laborAssignmentId", "", "getLaborAssignmentId", "()J", "setLaborAssignmentId", "(J)V", "abstractWorkerId", "", "getAbstractWorkerId", "()I", "setAbstractWorkerId", "(I)V", "workerName", "", "getWorkerName", "()Ljava/lang/String;", "setWorkerName", "(Ljava/lang/String;)V", "workerType", "getWorkerType", "setWorkerType", "teamType", "getTeamType", "()Ljava/lang/Integer;", "setTeamType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "payType", "getPayType", "setPayType", "assignedHoursTotal", "", "getAssignedHoursTotal", "()Ljava/lang/Double;", "setAssignedHoursTotal", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "clockedHoursTotal", "getClockedHoursTotal", "setClockedHoursTotal", "hoursBreakdown", "", "Lcom/cccis/cccone/domainobjects/LaborHours;", "getHoursBreakdown", "()Ljava/util/List;", "setHoursBreakdown", "(Ljava/util/List;)V", "isTeamMember", "", "()Ljava/lang/Boolean;", "setTeamMember", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrder {
    private int abstractWorkerId;
    private Double assignedHoursTotal;
    private Double clockedHoursTotal;
    public List<LaborHours> hoursBreakdown;
    private Boolean isTeamMember;
    private long laborAssignmentId;
    private Integer payType;
    private Integer teamType;
    public String workerName;
    private int workerType;

    public final long getLaborAssignmentId() {
        return this.laborAssignmentId;
    }

    public final void setLaborAssignmentId(long j) {
        this.laborAssignmentId = j;
    }

    public final int getAbstractWorkerId() {
        return this.abstractWorkerId;
    }

    public final void setAbstractWorkerId(int i) {
        this.abstractWorkerId = i;
    }

    public final String getWorkerName() {
        String str = this.workerName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workerName");
        return null;
    }

    public final void setWorkerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workerName = str;
    }

    public final int getWorkerType() {
        return this.workerType;
    }

    public final void setWorkerType(int i) {
        this.workerType = i;
    }

    public final Integer getTeamType() {
        return this.teamType;
    }

    public final void setTeamType(Integer num) {
        this.teamType = num;
    }

    public final Integer getPayType() {
        return this.payType;
    }

    public final void setPayType(Integer num) {
        this.payType = num;
    }

    public final Double getAssignedHoursTotal() {
        return this.assignedHoursTotal;
    }

    public final void setAssignedHoursTotal(Double d) {
        this.assignedHoursTotal = d;
    }

    public final Double getClockedHoursTotal() {
        return this.clockedHoursTotal;
    }

    public final void setClockedHoursTotal(Double d) {
        this.clockedHoursTotal = d;
    }

    public final List<LaborHours> getHoursBreakdown() {
        List<LaborHours> list = this.hoursBreakdown;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hoursBreakdown");
        return null;
    }

    public final void setHoursBreakdown(List<LaborHours> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hoursBreakdown = list;
    }

    /* JADX INFO: renamed from: isTeamMember, reason: from getter */
    public final Boolean getIsTeamMember() {
        return this.isTeamMember;
    }

    public final void setTeamMember(Boolean bool) {
        this.isTeamMember = bool;
    }
}
