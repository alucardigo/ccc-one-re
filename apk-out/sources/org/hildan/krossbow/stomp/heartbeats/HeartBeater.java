package org.hildan.krossbow.stomp.heartbeats;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.hildan.krossbow.stomp.config.HeartBeat;
import org.hildan.krossbow.stomp.config.HeartBeatTolerance;

/* JADX INFO: compiled from: HeatBeater.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\u0006\u0010\u0017\u001a\u00020\tJ\u0006\u0010\u0018\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR&\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lorg/hildan/krossbow/stomp/heartbeats/HeartBeater;", "", "heartBeat", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "tolerance", "Lorg/hildan/krossbow/stomp/config/HeartBeatTolerance;", "sendHeartBeat", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onMissingHeartBeat", "<init>", "(Lorg/hildan/krossbow/stomp/config/HeartBeat;Lorg/hildan/krossbow/stomp/config/HeartBeatTolerance;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "outgoingTicker", "Lorg/hildan/krossbow/stomp/heartbeats/Ticker;", "incomingTicker", "startIn", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "createIncomingHeartBeatsTicker", "createOutgoingHeartBeatsTicker", "notifyMsgSent", "notifyMsgReceived", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeartBeater {
    private final HeartBeat heartBeat;
    private final Ticker incomingTicker;
    private final Function1<Continuation<? super Unit>, Object> onMissingHeartBeat;
    private final Ticker outgoingTicker;
    private final Function1<Continuation<? super Unit>, Object> sendHeartBeat;
    private final HeartBeatTolerance tolerance;

    /* JADX WARN: Multi-variable type inference failed */
    public HeartBeater(HeartBeat heartBeat, HeartBeatTolerance tolerance, Function1<? super Continuation<? super Unit>, ? extends Object> sendHeartBeat, Function1<? super Continuation<? super Unit>, ? extends Object> onMissingHeartBeat) {
        Intrinsics.checkNotNullParameter(heartBeat, "heartBeat");
        Intrinsics.checkNotNullParameter(tolerance, "tolerance");
        Intrinsics.checkNotNullParameter(sendHeartBeat, "sendHeartBeat");
        Intrinsics.checkNotNullParameter(onMissingHeartBeat, "onMissingHeartBeat");
        this.heartBeat = heartBeat;
        this.tolerance = tolerance;
        this.sendHeartBeat = sendHeartBeat;
        this.onMissingHeartBeat = onMissingHeartBeat;
        this.outgoingTicker = createOutgoingHeartBeatsTicker();
        this.incomingTicker = createIncomingHeartBeatsTicker();
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.heartbeats.HeartBeater$startIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: HeatBeater.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.heartbeats.HeartBeater$startIn$1", f = "HeatBeater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HeartBeater.this.new AnonymousClass1(continuation);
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (HeartBeater.this.heartBeat.getMinSendPeriodMillis() > 0) {
                    HeartBeater.this.outgoingTicker.startIn(CoroutineScopeKt.plus(coroutineScope, new CoroutineName("stomp-heart-beat-outgoing")));
                }
                if (HeartBeater.this.heartBeat.getExpectedPeriodMillis() > 0) {
                    HeartBeater.this.incomingTicker.startIn(CoroutineScopeKt.plus(coroutineScope, new CoroutineName("stomp-heart-beat-incoming")));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Job startIn(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return BuildersKt__Builders_commonKt.launch$default(scope, new CoroutineName("stomp-heart-beat"), null, new AnonymousClass1(null), 2, null);
    }

    private final Ticker createIncomingHeartBeatsTicker() {
        return new Ticker(this.heartBeat.getExpectedPeriodMillis() + this.tolerance.getIncomingMarginMillis(), this.onMissingHeartBeat);
    }

    private final Ticker createOutgoingHeartBeatsTicker() {
        return new Ticker(this.heartBeat.getMinSendPeriodMillis() - this.tolerance.getOutgoingMarginMillis(), this.sendHeartBeat);
    }

    public final void notifyMsgSent() {
        this.outgoingTicker.reset();
    }

    public final void notifyMsgReceived() {
        this.incomingTicker.reset();
    }
}
