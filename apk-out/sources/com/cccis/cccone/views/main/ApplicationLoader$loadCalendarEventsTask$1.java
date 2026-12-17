package com.cccis.cccone.views.main;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.services.calendar.CalendarEventsResult;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ApplicationLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/calendar/CalendarEventsResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.main.ApplicationLoader$loadCalendarEventsTask$1", f = "ApplicationLoader.kt", i = {0}, l = {Token.YIELD_STAR}, m = "invokeSuspend", n = {"repairFacility"}, nl = {170}, s = {"L$0"}, v = 2)
final class ApplicationLoader$loadCalendarEventsTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CalendarEventsResult>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ApplicationLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplicationLoader$loadCalendarEventsTask$1(ApplicationLoader applicationLoader, Continuation<? super ApplicationLoader$loadCalendarEventsTask$1> continuation) {
        super(2, continuation);
        this.this$0 = applicationLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplicationLoader$loadCalendarEventsTask$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CalendarEventsResult> continuation) {
        return ((ApplicationLoader$loadCalendarEventsTask$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CCCException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RepairFacility repairFacility = this.this$0.getRepairFacility();
            this.L$0 = SpillingKt.nullOutSpilledVariable(repairFacility);
            this.label = 1;
            Object calendarAsync = this.this$0.calendarService.getCalendarAsync(repairFacility.id, this);
            return calendarAsync == coroutine_suspended ? coroutine_suspended : calendarAsync;
        } catch (CCCBusinessLogicException e) {
            Tracer.traceError(e, "failed to get calendar events", new Object[0]);
            throw e;
        }
    }
}
