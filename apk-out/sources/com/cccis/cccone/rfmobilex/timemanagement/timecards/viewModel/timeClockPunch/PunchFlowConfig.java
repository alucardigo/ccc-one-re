package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockPunchModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/PunchFlowConfig;", "", "teams", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "isRepairOrderEligible", "", "multipleRoAndTeamClockingEnabled", "lastPunchRepairOrderIds", "", "<init>", "(Ljava/util/List;ZZLjava/util/List;)V", "getTeams", "()Ljava/util/List;", "()Z", "getMultipleRoAndTeamClockingEnabled", "getLastPunchRepairOrderIds", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PunchFlowConfig {
    private final boolean isRepairOrderEligible;
    private final List<Long> lastPunchRepairOrderIds;
    private final boolean multipleRoAndTeamClockingEnabled;
    private final List<EligibleTeam> teams;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PunchFlowConfig copy$default(PunchFlowConfig punchFlowConfig, List list, boolean z, boolean z2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = punchFlowConfig.teams;
        }
        if ((i & 2) != 0) {
            z = punchFlowConfig.isRepairOrderEligible;
        }
        if ((i & 4) != 0) {
            z2 = punchFlowConfig.multipleRoAndTeamClockingEnabled;
        }
        if ((i & 8) != 0) {
            list2 = punchFlowConfig.lastPunchRepairOrderIds;
        }
        return punchFlowConfig.copy(list, z, z2, list2);
    }

    public final List<EligibleTeam> component1() {
        return this.teams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final List<Long> component4() {
        return this.lastPunchRepairOrderIds;
    }

    public final PunchFlowConfig copy(List<EligibleTeam> teams, boolean isRepairOrderEligible, boolean multipleRoAndTeamClockingEnabled, List<Long> lastPunchRepairOrderIds) {
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        return new PunchFlowConfig(teams, isRepairOrderEligible, multipleRoAndTeamClockingEnabled, lastPunchRepairOrderIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchFlowConfig)) {
            return false;
        }
        PunchFlowConfig punchFlowConfig = (PunchFlowConfig) other;
        return Intrinsics.areEqual(this.teams, punchFlowConfig.teams) && this.isRepairOrderEligible == punchFlowConfig.isRepairOrderEligible && this.multipleRoAndTeamClockingEnabled == punchFlowConfig.multipleRoAndTeamClockingEnabled && Intrinsics.areEqual(this.lastPunchRepairOrderIds, punchFlowConfig.lastPunchRepairOrderIds);
    }

    public int hashCode() {
        return (((((this.teams.hashCode() * 31) + Boolean.hashCode(this.isRepairOrderEligible)) * 31) + Boolean.hashCode(this.multipleRoAndTeamClockingEnabled)) * 31) + this.lastPunchRepairOrderIds.hashCode();
    }

    public String toString() {
        return "PunchFlowConfig(teams=" + this.teams + ", isRepairOrderEligible=" + this.isRepairOrderEligible + ", multipleRoAndTeamClockingEnabled=" + this.multipleRoAndTeamClockingEnabled + ", lastPunchRepairOrderIds=" + this.lastPunchRepairOrderIds + ")";
    }

    public PunchFlowConfig(List<EligibleTeam> teams, boolean z, boolean z2, List<Long> lastPunchRepairOrderIds) {
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        this.teams = teams;
        this.isRepairOrderEligible = z;
        this.multipleRoAndTeamClockingEnabled = z2;
        this.lastPunchRepairOrderIds = lastPunchRepairOrderIds;
    }

    public final List<EligibleTeam> getTeams() {
        return this.teams;
    }

    public final boolean isRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final List<Long> getLastPunchRepairOrderIds() {
        return this.lastPunchRepairOrderIds;
    }
}
