package org.hildan.krossbow.stomp.heartbeats;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: HeatBeater.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR)\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lorg/hildan/krossbow/stomp/heartbeats/Ticker;", "", "periodMillis", "", "onTick", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(JLkotlin/jvm/functions/Function1;)V", "getPeriodMillis", "()J", "getOnTick", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "resetEvents", "Lkotlinx/coroutines/channels/Channel;", "startIn", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "reset", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class Ticker {
    private final Function1<Continuation<? super Unit>, Object> onTick;
    private final long periodMillis;
    private final Channel<Unit> resetEvents;

    /* JADX WARN: Multi-variable type inference failed */
    public Ticker(long j, Function1<? super Continuation<? super Unit>, ? extends Object> onTick) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        this.periodMillis = j;
        this.onTick = onTick;
        this.resetEvents = ChannelKt.Channel$default(0, null, null, 7, null);
    }

    public final long getPeriodMillis() {
        return this.periodMillis;
    }

    public final Function1<Continuation<? super Unit>, Object> getOnTick() {
        return this.onTick;
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.heartbeats.Ticker$startIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: HeatBeater.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.heartbeats.Ticker$startIn$1", f = "HeatBeater.kt", i = {0, 0, 0, 0}, l = {80}, m = "invokeSuspend", n = {"$this$launch", "$this$select_u24lambda_u240$iv", "$i$f$select", "$i$a$-run-SelectKt$select$2$iv"}, nl = {76}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = Ticker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                Ticker ticker = Ticker.this;
                SelectImplementation selectImplementation = new SelectImplementation(getContext());
                SelectImplementation selectImplementation2 = selectImplementation;
                selectImplementation2.invoke((SelectClause1) ticker.resetEvents.getOnReceive(), (Function2) new Ticker$startIn$1$1$1(null));
                OnTimeoutKt.onTimeout(selectImplementation2, ticker.getPeriodMillis(), new Ticker$startIn$1$1$2(ticker, null));
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(selectImplementation);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (selectImplementation.doSelect(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Job startIn(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void reset() {
        this.resetEvents.mo11935trySendJP2dKIU(Unit.INSTANCE);
    }
}
