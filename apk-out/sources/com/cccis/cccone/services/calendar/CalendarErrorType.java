package com.cccis.cccone.services.calendar;

import com.cccis.cccone.services.workfile.WorkfileErrorType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CalendarService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/services/calendar/CalendarErrorType;", "Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Generic", "NoCalendars", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CalendarErrorType implements WorkfileErrorType {
    Generic,
    NoCalendars;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<CalendarErrorType> getEntries() {
        return $ENTRIES;
    }
}
