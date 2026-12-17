package com.cccis.cccone.services.calendar;

import com.cccis.cccone.services.workfile.WorkfileError;
import com.cccis.cccone.services.workfile.WorkfileErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/calendar/CalendarEventsError;", "Lcom/cccis/cccone/services/workfile/WorkfileError;", "type", "Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "throwable", "", "info", "", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkfileErrorType;Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CalendarEventsError extends WorkfileError {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarEventsError(WorkfileErrorType type, Throwable th, String str) {
        super(type, th, str);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public /* synthetic */ CalendarEventsError(WorkfileErrorType workfileErrorType, Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileErrorType, (i & 2) != 0 ? null : th, (i & 4) != 0 ? null : str);
    }
}
