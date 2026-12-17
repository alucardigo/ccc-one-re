package com.cccis.cccone.services.calendar;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.p002domainobjects.CalendarEvent;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/services/calendar/CalendarEventsResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/calendar/CalendarEventsError;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/services/calendar/CalendarEventsError;)V", "getResult", "()Ljava/util/List;", "getError", "()Lcom/cccis/cccone/services/calendar/CalendarEventsError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CalendarEventsResult extends ResultXor<List<? extends CalendarEvent>> {
    public static final int $stable = 8;
    private final CalendarEventsError error;
    private final List<CalendarEvent> result;

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarEventsResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarEventsResult copy$default(CalendarEventsResult calendarEventsResult, List list, CalendarEventsError calendarEventsError, int i, Object obj) {
        if ((i & 1) != 0) {
            list = calendarEventsResult.result;
        }
        if ((i & 2) != 0) {
            calendarEventsError = calendarEventsResult.error;
        }
        return calendarEventsResult.copy(list, calendarEventsError);
    }

    public final List<CalendarEvent> component1() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CalendarEventsError getError() {
        return this.error;
    }

    public final CalendarEventsResult copy(List<CalendarEvent> result, CalendarEventsError error) {
        return new CalendarEventsResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarEventsResult)) {
            return false;
        }
        CalendarEventsResult calendarEventsResult = (CalendarEventsResult) other;
        return Intrinsics.areEqual(this.result, calendarEventsResult.result) && Intrinsics.areEqual(this.error, calendarEventsResult.error);
    }

    public int hashCode() {
        List<CalendarEvent> list = this.result;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        CalendarEventsError calendarEventsError = this.error;
        return iHashCode + (calendarEventsError != null ? calendarEventsError.hashCode() : 0);
    }

    public String toString() {
        return "CalendarEventsResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ CalendarEventsResult(List list, CalendarEventsError calendarEventsError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : calendarEventsError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public List<CalendarEvent> getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public CalendarEventsError getError() {
        return this.error;
    }

    public CalendarEventsResult(List<CalendarEvent> list, CalendarEventsError calendarEventsError) {
        super(list, calendarEventsError);
        this.result = list;
        this.error = calendarEventsError;
    }
}
