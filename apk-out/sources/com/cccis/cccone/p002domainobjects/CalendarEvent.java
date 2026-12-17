package com.cccis.cccone.p002domainobjects;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/domainobjects/CalendarEvent;", "", "<init>", "()V", "startDateTime", "Ljava/util/Date;", "getStartDateTime", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "durationMinutes", "", "getDurationMinutes", "()I", "setDurationMinutes", "(I)V", "eventType", "", "getEventType", "()Ljava/lang/String;", "setEventType", "(Ljava/lang/String;)V", "estimatorTimeType", "getEstimatorTimeType", "setEstimatorTimeType", "workerTask", "Lcom/cccis/cccone/domainobjects/CalendarWorkerTask;", "getWorkerTask", "()Lcom/cccis/cccone/domainobjects/CalendarWorkerTask;", "setWorkerTask", "(Lcom/cccis/cccone/domainobjects/CalendarWorkerTask;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CalendarEvent {
    private int durationMinutes;
    private Date startDateTime;
    private CalendarWorkerTask workerTask;
    private String eventType = "";
    private String estimatorTimeType = "";

    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    public final void setStartDateTime(Date date) {
        this.startDateTime = date;
    }

    public final int getDurationMinutes() {
        return this.durationMinutes;
    }

    public final void setDurationMinutes(int i) {
        this.durationMinutes = i;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final void setEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventType = str;
    }

    public final String getEstimatorTimeType() {
        return this.estimatorTimeType;
    }

    public final void setEstimatorTimeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estimatorTimeType = str;
    }

    public final CalendarWorkerTask getWorkerTask() {
        return this.workerTask;
    }

    public final void setWorkerTask(CalendarWorkerTask calendarWorkerTask) {
        this.workerTask = calendarWorkerTask;
    }
}
