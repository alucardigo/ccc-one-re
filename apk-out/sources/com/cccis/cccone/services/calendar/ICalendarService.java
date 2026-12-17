package com.cccis.cccone.services.calendar;

import com.cccis.cccone.p002domainobjects.CalendarEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CalendarService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/calendar/ICalendarService;", "", "getCalendarAsync", "Lcom/cccis/cccone/services/calendar/CalendarEventsResult;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedCalendarEvents", "", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICalendarService {
    List<CalendarEvent> getCachedCalendarEvents(int repairFacilityId);

    Object getCalendarAsync(int i, Continuation<? super CalendarEventsResult> continuation);
}
