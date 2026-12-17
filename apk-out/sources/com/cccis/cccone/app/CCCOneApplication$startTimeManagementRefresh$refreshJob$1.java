package com.cccis.cccone.app;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CCCOneApplication.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1", f = "CCCOneApplication.kt", i = {0, 1}, l = {615, 616}, m = "invokeSuspend", n = {"timeClockVm", "timeClockVm"}, nl = {616, 619}, s = {"L$0", "L$0"}, v = 2)
final class CCCOneApplication$startTimeManagementRefresh$refreshJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CCCOneApplication this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCOneApplication$startTimeManagementRefresh$refreshJob$1(CCCOneApplication cCCOneApplication, Continuation<? super CCCOneApplication$startTimeManagementRefresh$refreshJob$1> continuation) {
        super(2, continuation);
        this.this$0 = cCCOneApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CCCOneApplication$startTimeManagementRefresh$refreshJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CCCOneApplication$startTimeManagementRefresh$refreshJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1.AnonymousClass1(r1, null), r5) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r5 = r5.L$0
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel r5 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            goto L77
        L17:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1f:
            java.lang.Object r1 = r5.L$0
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel r1 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel) r1
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            goto L4d
        L27:
            kotlin.ResultKt.throwOnFailure(r6)
            com.cccis.cccone.app.CCCOneApplication r6 = r5.this$0     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            android.content.ComponentCallbacks r6 = (android.content.ComponentCallbacks) r6     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            org.koin.core.scope.Scope r6 = org.koin.android.ext.android.AndroidKoinScopeExtKt.getKoinScope(r6)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            java.lang.Class<com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel> r1 = com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            java.lang.Object r6 = r6.get(r1, r4, r4)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r1 = r6
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel r1 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel) r1     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r5.L$0 = r1     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r5.label = r3     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            java.lang.Object r6 = r1.activate(r6)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            if (r6 != r0) goto L4d
            goto L6b
        L4d:
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1$1 r3 = new com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1$1     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r3.<init>(r1, r4)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r5.L$0 = r1     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            r5.label = r2     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r3, r4)     // Catch: java.lang.Exception -> L6c java.util.concurrent.CancellationException -> L7a
            if (r5 != r0) goto L77
        L6b:
            return r0
        L6c:
            r5 = move-exception
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r0 = "Unable to load initial time clock data"
            com.cccis.framework.core.common.api.Tracer.traceError(r5, r0, r6)
        L77:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L7a:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCOneApplication.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication$startTimeManagementRefresh$refreshJob$1$1", f = "CCCOneApplication.kt", i = {}, l = {617}, m = "invokeSuspend", n = {}, nl = {618}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TimeClockHomeCardViewModel $timeClockVm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TimeClockHomeCardViewModel timeClockHomeCardViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timeClockVm = timeClockHomeCardViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$timeClockVm, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TimeClockHomeCardViewModel.refreshTimeClockData$default(this.$timeClockVm, false, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
