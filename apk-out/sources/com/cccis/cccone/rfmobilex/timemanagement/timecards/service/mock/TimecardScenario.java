package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TimecardScenario.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/TimecardScenario;", "", "<init>", "(Ljava/lang/String;I)V", "CLOCKED_OUT_ZERO", "CLOCKED_IN_WORK", "CLOCKED_IN_TEAM", "CLOCKED_IN_MULTI_RO_OVER_12H", "ON_BREAK_PAID", "ON_BREAK_UNPAID", "ON_BREAK_APPROACHING", "ON_BREAK_AT_LIMIT", "ON_BREAK_OVER_LIMIT", "ACTIVE_CLOCKED_OUT_SUMMARY", "DETAIL_FULL_DAY", "DETAIL_ALERTS_AND_NOTES", "DETAIL_INCONSISTENT", "ERROR", "PAST_TIMECARD_FORGOT_CLOCKOUT", "PAST_TIMECARD_WITHIN_8H", "CLOCKED_IN_SINGLE_RO", "CLOCKED_IN_MULTI_RO", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TimecardScenario {
    CLOCKED_OUT_ZERO,
    CLOCKED_IN_WORK,
    CLOCKED_IN_TEAM,
    CLOCKED_IN_MULTI_RO_OVER_12H,
    ON_BREAK_PAID,
    ON_BREAK_UNPAID,
    ON_BREAK_APPROACHING,
    ON_BREAK_AT_LIMIT,
    ON_BREAK_OVER_LIMIT,
    ACTIVE_CLOCKED_OUT_SUMMARY,
    DETAIL_FULL_DAY,
    DETAIL_ALERTS_AND_NOTES,
    DETAIL_INCONSISTENT,
    ERROR,
    PAST_TIMECARD_FORGOT_CLOCKOUT,
    PAST_TIMECARD_WITHIN_8H,
    CLOCKED_IN_SINGLE_RO,
    CLOCKED_IN_MULTI_RO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<TimecardScenario> getEntries() {
        return $ENTRIES;
    }
}
