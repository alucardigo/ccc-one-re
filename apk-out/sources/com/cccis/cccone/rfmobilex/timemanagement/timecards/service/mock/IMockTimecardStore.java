package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetTimeCardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand;
import kotlin.Metadata;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: IMockTimecardStore.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/IMockTimecardStore;", "", "timecardFor", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "dayIso", "Lkotlinx/datetime/LocalDate;", "now", "Lkotlinx/datetime/LocalDateTime;", "punchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "command", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "punchOut", "", "timecardPunchId", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMockTimecardStore {
    PunchInResponse punchIn(PunchInCommand command, LocalDateTime now);

    void punchOut(long timecardPunchId, PunchOutCommand command, LocalDateTime now);

    GetTimeCardResponse timecardFor(LocalDate dayIso, LocalDateTime now);
}
