package com.cccis.cccone.services.calendar;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.CalendarEvent;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: CalendarService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/calendar/CalendarService;", "Lcom/cccis/cccone/services/calendar/ICalendarService;", "calendarRestApi", "Lcom/cccis/cccone/services/calendar/CalendarRestApi;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/services/calendar/CalendarRestApi;Lcom/cccis/cccone/app/AppViewModel;)V", "cachedCalendarEvents", "", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "repairFacilityId", "", "getRepairFacilityId", "()Ljava/lang/Integer;", "setRepairFacilityId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCachedCalendarEvents", "", "getCalendarAsync", "Lcom/cccis/cccone/services/calendar/CalendarEventsResult;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CalendarService implements ICalendarService {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private List<CalendarEvent> cachedCalendarEvents;
    private final CalendarRestApi calendarRestApi;
    private Integer repairFacilityId;

    /* JADX INFO: renamed from: com.cccis.cccone.services.calendar.CalendarService$getCalendarAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: CalendarService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.calendar.CalendarService", f = "CalendarService.kt", i = {0}, l = {43}, m = "getCalendarAsync", n = {"repairFacilityId"}, nl = {44}, s = {"I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CalendarService.this.getCalendarAsync(0, this);
        }
    }

    @Inject
    public CalendarService(CalendarRestApi calendarRestApi, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(calendarRestApi, "calendarRestApi");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.calendarRestApi = calendarRestApi;
        this.appViewModel = appViewModel;
        this.cachedCalendarEvents = new ArrayList();
    }

    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final void setRepairFacilityId(Integer num) {
        this.repairFacilityId = num;
    }

    @Override // com.cccis.cccone.services.calendar.ICalendarService
    public List<CalendarEvent> getCachedCalendarEvents(int repairFacilityId) {
        Integer num = this.repairFacilityId;
        return (num != null && num.intValue() == repairFacilityId) ? this.cachedCalendarEvents : CollectionsKt.emptyList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // com.cccis.cccone.services.calendar.ICalendarService
    public Object getCalendarAsync(int i, Continuation<? super CalendarEventsResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object next;
        String str;
        int i2 = i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object calendarAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(calendarAsync);
                if (i2 == 0) {
                    List<RepairFacilityViewModel> repairFacilities = this.appViewModel.getRepairFacilities();
                    Intrinsics.checkNotNullExpressionValue(repairFacilities, "getRepairFacilities(...)");
                    Iterator<T> it = repairFacilities.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((RepairFacilityViewModel) next).getId() != i2);
                    RepairFacilityViewModel repairFacilityViewModel = (RepairFacilityViewModel) next;
                    if (repairFacilityViewModel == null || (str = repairFacilityViewModel.name) == null) {
                        str = "<not found>";
                    }
                    return new CalendarEventsResult(null, new CalendarEventsError(CalendarErrorType.Generic, new CCCBusinessLogicException("Repair Facility ID cannot be 0 for " + str, 0), null, 4, null), 1, null);
                }
                CalendarRestApi calendarRestApi = this.calendarRestApi;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 1;
                calendarAsync = calendarRestApi.getCalendarAsync(i2, anonymousClass1);
                if (calendarAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(calendarAsync);
            }
            ApiResult apiResult = (ApiResult) calendarAsync;
            TResponse tresponse = apiResult.response;
            List list = TypeIntrinsics.isMutableList(tresponse) ? (List) tresponse : null;
            if (apiResult.hasError() || !(list instanceof List)) {
                throw new CCCBusinessLogicException("calendar-API fails to provide a domain object of type List<CalendarEvent>. Object type is " + apiResult + ".response", apiResult.getErrorCode());
            }
            this.cachedCalendarEvents.clear();
            this.cachedCalendarEvents.addAll(list);
            this.repairFacilityId = Boxing.boxInt(i2);
            return new CalendarEventsResult(list, null, 2, null);
        } catch (Exception e) {
            return new CalendarEventsResult(null, new CalendarEventsError(CalendarErrorType.Generic, new CCCBusinessLogicException("Failed to get calendar data", e, 0, 4, null), null, 4, null), 1, null);
        }
    }
}
