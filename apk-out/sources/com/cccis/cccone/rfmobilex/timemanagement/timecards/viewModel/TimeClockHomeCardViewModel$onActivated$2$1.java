package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel;

import com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onActivated$2$1", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, nl = {85}, s = {}, v = 2)
final class TimeClockHomeCardViewModel$onActivated$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocationChangedEvent $event;
    int label;
    final /* synthetic */ TimeClockHomeCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockHomeCardViewModel$onActivated$2$1(TimeClockHomeCardViewModel timeClockHomeCardViewModel, LocationChangedEvent locationChangedEvent, Continuation<? super TimeClockHomeCardViewModel$onActivated$2$1> continuation) {
        super(2, continuation);
        this.this$0 = timeClockHomeCardViewModel;
        this.$event = locationChangedEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockHomeCardViewModel$onActivated$2$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockHomeCardViewModel$onActivated$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.this$0.refreshTimeClockData(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.lastRefreshRepairFacilityId = Boxing.boxInt(this.$event.getRepairFacilityId());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            TracerKt.getTracerX().traceError("Failed to refresh timecard after location change", e2);
        }
        return Unit.INSTANCE;
    }
}
