package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0015\u001a\u00020\u0006H\u0094@¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\u0006\u0010\u001b\u001a\u00020\u0006J\b\u0010\u001c\u001a\u00020\u0006H\u0014R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "onModelUpdated", "Lkotlin/Function1;", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;Lkotlin/jvm/functions/Function1;)V", "getOnModelUpdated", "()Lkotlin/jvm/functions/Function1;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "timerScope", "Lkotlinx/coroutines/CoroutineScope;", "timerJob", "Lkotlinx/coroutines/Job;", "onActivated", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTimer", "tickerFlow", "Lkotlinx/coroutines/flow/Flow;", "onTick", "endTimer", "onCleared", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TimeClockContentViewModelBase extends CCCSharedViewModelBase {
    private final MutableStateFlow<ITimeClockContentBaseModel> _model;
    private final StateFlow<ITimeClockContentBaseModel> model;
    private final Function1<ITimeClockContentBaseModel, Unit> onModelUpdated;
    private Job timerJob;
    private final CoroutineScope timerScope;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase", f = "ClockedInContentViewModel.kt", i = {0}, l = {89}, m = "onActivated$suspendImpl", n = {"$this"}, nl = {90}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockContentViewModelBase.onActivated$suspendImpl(TimeClockContentViewModelBase.this, (Continuation<? super Unit>) this);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        return onActivated$suspendImpl(this, continuation);
    }

    public void onTick() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeClockContentViewModelBase(ITimeClockContentBaseModel initialState, Function1<? super ITimeClockContentBaseModel, Unit> onModelUpdated) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(onModelUpdated, "onModelUpdated");
        this.onModelUpdated = onModelUpdated;
        MutableStateFlow<ITimeClockContentBaseModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.timerScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
    }

    public Function1<ITimeClockContentBaseModel, Unit> getOnModelUpdated() {
        return this.onModelUpdated;
    }

    public StateFlow<ITimeClockContentBaseModel> getModel() {
        return this.model;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object onActivated$suspendImpl(TimeClockContentViewModelBase timeClockContentViewModelBase, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = timeClockContentViewModelBase.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = timeClockContentViewModelBase.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = timeClockContentViewModelBase;
            anonymousClass1.label = 1;
            if (super.onActivated(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            timeClockContentViewModelBase = (TimeClockContentViewModelBase) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        timeClockContentViewModelBase.startTimer();
        return Unit.INSTANCE;
    }

    public final void startTimer() {
        Job job = this.timerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerJob = BuildersKt__Builders_commonKt.launch$default(this.timerScope, null, null, new C09231(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase$startTimer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase$startTimer$1", f = "ClockedInContentViewModel.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, nl = {101}, s = {}, v = 2)
    static final class C09231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09231(Continuation<? super C09231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockContentViewModelBase.this.new C09231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowTickerFlow = TimeClockContentViewModelBase.this.tickerFlow();
                final TimeClockContentViewModelBase timeClockContentViewModelBase = TimeClockContentViewModelBase.this;
                this.label = 1;
                if (flowTickerFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase.startTimer.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        timeClockContentViewModelBase.onTick();
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase$tickerFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase$tickerFlow$1", f = "ClockedInContentViewModel.kt", i = {0, 1}, l = {106, 107}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {107, -1}, s = {"L$0", "L$0"}, v = 2)
    static final class C09241 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C09241(Continuation<? super C09241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09241 c09241 = new C09241(continuation);
            c09241.L$0 = obj;
            return c09241;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C09241) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        /* JADX WARN: Code duplicated, block: B:14:0x0032  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003f -> B:11:0x0022). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L1f
                if (r2 == r4) goto L1b
                if (r2 != r3) goto L13
                goto L1f
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L32
            L1f:
                kotlin.ResultKt.throwOnFailure(r8)
            L22:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                r2 = r7
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r7.L$0 = r0
                r7.label = r4
                java.lang.Object r8 = r0.emit(r8, r2)
                if (r8 != r1) goto L32
                goto L41
            L32:
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.L$0 = r0
                r7.label = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                if (r8 != r1) goto L22
            L41:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase.C09241.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Unit> tickerFlow() {
        return FlowKt.flow(new C09241(null));
    }

    public final void endTimer() {
        Job job = this.timerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        Job job = this.timerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
