package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetTimeCardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateJvmKt;
import kotlinx.datetime.LocalDateKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: IMockTimecardStore.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/StaticTimecardStore;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/IMockTimecardStore;", "matrix", "", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/TimecardScenario;", "todayScenario", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/ScenarioProvider;", "<init>", "(Ljava/util/Map;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/ScenarioProvider;)V", "timecardFor", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "dayIso", "Lkotlinx/datetime/LocalDate;", "now", "Lkotlinx/datetime/LocalDateTime;", "punchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "command", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "punchOut", "", "timecardPunchId", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StaticTimecardStore implements IMockTimecardStore {
    private final Map<Integer, TimecardScenario> matrix;
    private final ScenarioProvider todayScenario;

    /* JADX WARN: Multi-variable type inference failed */
    public StaticTimecardStore() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.IMockTimecardStore
    public void punchOut(long timecardPunchId, PunchOutCommand command, LocalDateTime now) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(now, "now");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StaticTimecardStore(Map<Integer, ? extends TimecardScenario> matrix, ScenarioProvider scenarioProvider) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        this.matrix = matrix;
        this.todayScenario = scenarioProvider;
    }

    public /* synthetic */ StaticTimecardStore(Map map, ScenarioProvider scenarioProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TimecardFixturesKt.getDEFAULT_MATRIX() : map, (i & 2) != 0 ? null : scenarioProvider);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.IMockTimecardStore
    public GetTimeCardResponse timecardFor(LocalDate dayIso, LocalDateTime now) {
        TimecardScenario timecardScenarioActive;
        ScenarioProvider scenarioProvider;
        Intrinsics.checkNotNullParameter(dayIso, "dayIso");
        Intrinsics.checkNotNullParameter(now, "now");
        int iDaysUntil = LocalDateJvmKt.daysUntil(LocalDateTime_ExtKt.toUtc(now).getDate(), dayIso);
        if (iDaysUntil != 0 || (scenarioProvider = this.todayScenario) == null || (timecardScenarioActive = scenarioProvider.active()) == null) {
            timecardScenarioActive = this.matrix.get(Integer.valueOf(iDaysUntil));
        }
        if (timecardScenarioActive == null) {
            return new GetTimeCardResponse((TimecardResponse) null, false, 2, (DefaultConstructorMarker) null);
        }
        return TimecardFixtures.INSTANCE.timecard(timecardScenarioActive, new LocalDateTime(LocalDateKt.plus(now.getDate(), iDaysUntil, DateTimeUnit.INSTANCE.getDAY()), now.getTime()));
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.IMockTimecardStore
    public PunchInResponse punchIn(PunchInCommand command, LocalDateTime now) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(now, "now");
        return TimecardFixtures.INSTANCE.punchInResponse();
    }
}
