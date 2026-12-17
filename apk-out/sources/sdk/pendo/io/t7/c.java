package sdk.pendo.io.t7;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.constants.Strings;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONArray;
import org.json.JSONException;
import sdk.pendo.io.l7.p;
import sdk.pendo.io.l7.q;
import sdk.pendo.io.l7.r;
import sdk.pendo.io.l7.w;
import sdk.pendo.io.l7.x;
import sdk.pendo.io.l7.y;
import sdk.pendo.io.l7.z;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.w7.r0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 _2\u00020\u00012\u00020\u0002:\u0001\u000eB9\u0012\u0006\u0010 \u001a\u00020\u001a\u0012\u0006\u0010\"\u001a\u00020\u001a\u0012\u0006\u0010#\u001a\u00020\u001a\u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010*\u001a\u00020(\u0012\b\b\u0002\u0010-\u001a\u00020+¢\u0006\u0004\b]\u0010^J\u001b\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\nJ\u001b\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0013\u0010\u0011\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0018\u0010\u0006\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u001b\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0018J\u001b\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0018J\b\u0010\u000e\u001a\u00020\u001aH\u0002J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u001cH\u0016J\u0010\u0010\u0006\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0014H\u0016R\u0017\u0010 \u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0014\u0010#\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0016\u0010/\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001dR\u0016\u00101\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001dR\u0016\u00104\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010=\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b%\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010<R\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010MR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006`"}, d2 = {"Lsdk/pendo/io/t7/c;", "", "Lsdk/pendo/io/r7/a;", "Lsdk/pendo/io/l7/z;", "snapshotEvent", "", "a", "(Lsdk/pendo/io/l7/z;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/l7/f;", "fullSnapshotData", "(Lsdk/pendo/io/l7/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/l7/i;", "incrementalSnapshotData", "(Lsdk/pendo/io/l7/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "c", "", "recordingSize", "", "lastActivity", "now", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleForMs", "", "snapshotData", "Lsdk/pendo/io/l7/y;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "sessionVisitorId", "getSessionAccountId", "sessionAccountId", "tabId", "Lsdk/pendo/io/l7/p;", "d", "Lsdk/pendo/io/l7/p;", "configurations", "Lsdk/pendo/io/u7/a;", "Lsdk/pendo/io/u7/a;", "repository", "Lsdk/pendo/io/z6/b;", "Lsdk/pendo/io/z6/b;", "dispatcherProvider", "g", "recordingSessionId", "h", "recordingId", "i", "Lsdk/pendo/io/l7/y;", "analyticsData", "Lsdk/pendo/io/l7/q;", "j", "Lsdk/pendo/io/l7/q;", "currentEnvelope", "k", "previousEnvelope", "l", "J", "recentlySentRecordingsBytes", "Lorg/json/JSONArray;", "m", "Lorg/json/JSONArray;", "currentChildNodesJsonArray", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "n", "Lkotlin/Lazy;", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineScope;", "o", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/Job;", "p", "Lkotlinx/coroutines/Job;", "delayedSendJob", "q", "bufferSize", "Lkotlinx/coroutines/channels/Channel;", "r", "Lkotlinx/coroutines/channels/Channel;", "snapshotsChannel", "s", "snapshotsCollectorJob", "Lkotlinx/coroutines/sync/Mutex;", "t", "Lkotlinx/coroutines/sync/Mutex;", "stateMutex", "u", "lastActivityAtMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsdk/pendo/io/l7/p;Lsdk/pendo/io/u7/a;Lsdk/pendo/io/z6/b;)V", "v", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c implements sdk.pendo.io.r7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String sessionVisitorId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String sessionAccountId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String tabId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p configurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final sdk.pendo.io.u7.a repository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final sdk.pendo.io.z6.b dispatcherProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String recordingSessionId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String recordingId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile y analyticsData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private q currentEnvelope;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private q previousEnvelope;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long recentlySentRecordingsBytes;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private JSONArray currentChildNodesJsonArray;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy coroutineExceptionHandler;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Job delayedSendJob;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final long bufferSize;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Channel<z> snapshotsChannel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Job snapshotsCollectorJob;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Mutex stateMutex;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private volatile long lastActivityAtMs;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager$1", f = "RecordingsManager.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        /* JADX INFO: renamed from: sdk.pendo.io.t7.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsdk/pendo/io/l7/z;", "snapshotEvent", "", "a", "(Lsdk/pendo/io/l7/z;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
        static final class C0370a<T> implements FlowCollector {
            final /* synthetic */ c a;

            /* JADX INFO: renamed from: sdk.pendo.io.t7.c$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager$1$1", f = "RecordingsManager.kt", i = {0, 0, 1, 1}, l = {352, 115}, m = "emit", n = {"snapshotEvent", "$this$withLock_u24default$iv", "snapshotEvent", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
            static final class C0371a extends ContinuationImpl {
                Object a;
                Object b;
                Object c;
                /* synthetic */ Object d;
                final /* synthetic */ C0370a<T> e;
                int f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0371a(C0370a<? super T> c0370a, Continuation<? super C0371a> continuation) {
                    super(continuation);
                    this.e = c0370a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.d = obj;
                    this.f |= Integer.MIN_VALUE;
                    return this.e.emit(null, this);
                }
            }

            C0370a(c cVar) {
                this.a = cVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(z zVar, Continuation<? super Unit> continuation) throws Throwable {
                C0371a c0371a;
                z zVar2;
                Mutex mutex;
                c cVar;
                Mutex mutex2;
                if (continuation instanceof C0371a) {
                    c0371a = (C0371a) continuation;
                    int i = c0371a.f;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0371a.f = i - Integer.MIN_VALUE;
                    } else {
                        c0371a = new C0371a(this, continuation);
                    }
                } else {
                    c0371a = new C0371a(this, continuation);
                }
                Object obj = c0371a.d;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0371a.f;
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj);
                                mutex = this.a.stateMutex;
                                cVar = this.a;
                                c0371a.a = zVar;
                                c0371a.b = mutex;
                                c0371a.c = cVar;
                                c0371a.f = 1;
                                if (mutex.lock(null, c0371a) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                mutex2 = (Mutex) c0371a.b;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    Unit unit = Unit.INSTANCE;
                                    mutex2.unlock(null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th) {
                                    mutex = mutex2;
                                    th = th;
                                    mutex.unlock(null);
                                    throw th;
                                }
                            }
                            cVar = (c) c0371a.c;
                            Mutex mutex3 = (Mutex) c0371a.b;
                            zVar2 = (z) c0371a.a;
                            try {
                                ResultKt.throwOnFailure(obj);
                                mutex = mutex3;
                                zVar = zVar2;
                            } catch (Exception e) {
                                e = e;
                                PendoLogger.e("RecordingsManager", "snapshotsCollector -> failed to process " + zVar2, e);
                            }
                            c0371a.a = zVar;
                            c0371a.b = mutex;
                            c0371a.c = null;
                            c0371a.f = 2;
                            if (cVar.a(zVar, c0371a) != coroutine_suspended) {
                                mutex2 = mutex;
                                Unit unit2 = Unit.INSTANCE;
                                mutex2.unlock(null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex.unlock(null);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        zVar2 = zVar;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                }
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowConsumeAsFlow = FlowKt.consumeAsFlow(c.this.snapshotsChannel);
                C0370a c0370a = new C0370a(c.this);
                this.a = 1;
                if (flowConsumeAsFlow.collect(c0370a, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: sdk.pendo.io.t7.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager", f = "RecordingsManager.kt", i = {0, 0}, l = {315}, m = "checkIdleAndMaybeRoll", n = {"this", "now"}, s = {"L$0", "J$0"})
    static final class C0372c extends ContinuationImpl {
        Object a;
        long b;
        /* synthetic */ Object c;
        int e;

        C0372c(Continuation<? super C0372c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return c.this.a(0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/CoroutineExceptionHandler;", "a", "()Lkotlinx/coroutines/CoroutineExceptionHandler;"}, k = 3, mv = {1, 9, 0})
    static final class d extends Lambda implements Function0<CoroutineExceptionHandler> {
        public static final d a = new d();

        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0})
        public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
            public a(CoroutineExceptionHandler.Companion companion) {
                super(companion);
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public void handleException(CoroutineContext context, Throwable exception) {
                String name;
                CoroutineName coroutineName = (CoroutineName) context.get(CoroutineName.INSTANCE);
                if (coroutineName == null || (name = coroutineName.getName()) == null) {
                    name = Strings.UNKNOWN_STRING;
                }
                PendoLogger.e("RecordingsManager", "Uncaught exception in " + name, exception);
            }
        }

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineExceptionHandler invoke() {
            return new a(CoroutineExceptionHandler.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager$forceFlush$1", f = "RecordingsManager.kt", i = {1, 2}, l = {141, 352, 144}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object a;
        Object b;
        int c;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new e(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0079  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            c cVar;
            Mutex mutex;
            Throwable th;
            Mutex mutex2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SendChannel.close$default(c.this.snapshotsChannel, null, 1, null);
                Job job = c.this.snapshotsCollectorJob;
                if (job != null) {
                    this.c = 1;
                    if (job.join(this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.a;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex = mutex2;
                        mutex.unlock(null);
                        throw th;
                    }
                }
                cVar = (c) this.b;
                mutex = (Mutex) this.a;
                ResultKt.throwOnFailure(obj);
                try {
                    this.a = mutex;
                    this.b = null;
                    this.c = 3;
                    if (cVar.a(this) != coroutine_suspended) {
                        mutex2 = mutex;
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    mutex.unlock(null);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            c.this.snapshotsCollectorJob = null;
            Mutex mutex3 = c.this.stateMutex;
            cVar = c.this;
            this.a = mutex3;
            this.b = cVar;
            this.c = 2;
            if (mutex3.lock(null, this) != coroutine_suspended) {
                mutex = mutex3;
                this.a = mutex;
                this.b = null;
                this.c = 3;
                if (cVar.a(this) != coroutine_suspended) {
                    mutex2 = mutex;
                    Unit unit3 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager", f = "RecordingsManager.kt", i = {0, 0, 0, 1, 1, 2, 2, 2, 2}, l = {175, 178, 187}, m = "handleFullSnapshotEvent", n = {"this", "fullSnapshotData", "diffed", "this", "fullSnapshotData", "this", "screenId", "recordingPayloadData", "timestamp"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "J$0"})
    static final class f extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        long d;
        /* synthetic */ Object e;
        int g;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return c.this.a((sdk.pendo.io.l7.f) null, (Continuation<? super Unit>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager", f = "RecordingsManager.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {ComposerKt.reuseKey, 210, 215}, m = "handleIncrementalSnapshotEvent", n = {"this", "incrementalSnapshotData", "this", "incrementalSnapshotData", "recordingPayloadData", "this", "incrementalSnapshotData", "recordingPayloadData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class g extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        /* synthetic */ Object d;
        int f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return c.this.a((sdk.pendo.io.l7.i) null, (Continuation<? super Unit>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager", f = "RecordingsManager.kt", i = {0, 1}, l = {157, 161}, m = "handleSnapshotEvent", n = {"logStartTime", "logStartTime"}, s = {"J$0", "J$0"})
    static final class h extends ContinuationImpl {
        long a;
        /* synthetic */ Object b;
        int d;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return c.this.a((z) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager", f = "RecordingsManager.kt", i = {0, 0}, l = {324}, m = "rotateSessionLocked", n = {"this", "idleForMs"}, s = {"L$0", "J$0"})
    static final class i extends ContinuationImpl {
        Object a;
        long b;
        /* synthetic */ Object c;
        int e;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return c.this.b(0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager$sendImmediateEnvelop$2", f = "RecordingsManager.kt", i = {0}, l = {272}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
    static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object a;
        Object b;
        int c;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            q qVar;
            c cVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    qVar = c.this.currentEnvelope;
                    if (qVar != null) {
                        c cVar2 = c.this;
                        try {
                            sdk.pendo.io.u7.a aVar = cVar2.repository;
                            this.a = cVar2;
                            this.b = qVar;
                            this.c = 1;
                            if (aVar.a(qVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            cVar = cVar2;
                            cVar.a(qVar.c());
                            cVar.previousEnvelope = new q("", "", "", "", "", "", null, qVar.getRecordingPayloadCount(), 0L, false, qVar.getLastKeyFrame(), qVar.getSequence(), 64, null);
                        } catch (sdk.pendo.io.y5.k unused) {
                            cVar = cVar2;
                            PendoLogger.d("RecordingsManager", "Buffer limit reached — envelope dropped");
                        } catch (Exception e) {
                            e = e;
                            cVar = cVar2;
                            PendoLogger.e("RecordingsManager", "Failed to persist envelope", e);
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qVar = (q) this.b;
                    cVar = (c) this.a;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (sdk.pendo.io.y5.k unused2) {
                        PendoLogger.d("RecordingsManager", "Buffer limit reached — envelope dropped");
                    } catch (Exception e2) {
                        e = e2;
                        PendoLogger.e("RecordingsManager", "Failed to persist envelope", e);
                    }
                    cVar.a(qVar.c());
                    cVar.previousEnvelope = new q("", "", "", "", "", "", null, qVar.getRecordingPayloadCount(), 0L, false, qVar.getLastKeyFrame(), qVar.getSequence(), 64, null);
                }
                c.this.currentEnvelope = null;
                return Unit.INSTANCE;
            } catch (CancellationException e3) {
                throw e3;
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.network.RecordingsManager$startDelayedEnvelopSend$1", f = "RecordingsManager.kt", i = {1, 2}, l = {259, 352, 261}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object a;
        Object b;
        int c;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new k(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0071  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            c cVar;
            Mutex mutex2;
            c cVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long recordingPayloadSendingFrequencyTimeMS = c.this.configurations.getRecordingPayloadSendingFrequencyTimeMS();
                this.c = 1;
                if (DelayKt.delay(recordingPayloadSendingFrequencyTimeMS, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cVar2 = (c) this.b;
                    mutex2 = (Mutex) this.a;
                    try {
                        ResultKt.throwOnFailure(obj);
                        cVar2.delayedSendJob = null;
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        mutex = mutex2;
                        th = th;
                        mutex.unlock(null);
                        throw th;
                    }
                }
                cVar = (c) this.b;
                Mutex mutex3 = (Mutex) this.a;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                try {
                    this.a = mutex;
                    this.b = cVar;
                    this.c = 3;
                    if (cVar.c(this) != coroutine_suspended) {
                        mutex2 = mutex;
                        cVar2 = cVar;
                        cVar2.delayedSendJob = null;
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    mutex.unlock(null);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            mutex = c.this.stateMutex;
            cVar = c.this;
            this.a = mutex;
            this.b = cVar;
            this.c = 2;
            if (mutex.lock(null, this) != coroutine_suspended) {
                this.a = mutex;
                this.b = cVar;
                this.c = 3;
                if (cVar.c(this) != coroutine_suspended) {
                    mutex2 = mutex;
                    cVar2 = cVar;
                    cVar2.delayedSendJob = null;
                    Unit unit3 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
    }

    public c(String sessionVisitorId, String sessionAccountId, String tabId, p configurations, sdk.pendo.io.u7.a repository, sdk.pendo.io.z6.b dispatcherProvider) {
        Intrinsics.checkNotNullParameter(sessionVisitorId, "sessionVisitorId");
        Intrinsics.checkNotNullParameter(sessionAccountId, "sessionAccountId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.sessionVisitorId = sessionVisitorId;
        this.sessionAccountId = sessionAccountId;
        this.tabId = tabId;
        this.configurations = configurations;
        this.repository = repository;
        this.dispatcherProvider = dispatcherProvider;
        this.coroutineExceptionHandler = LazyKt.lazy(d.a);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(d()).plus(dispatcherProvider.c()));
        this.coroutineScope = CoroutineScope;
        long jH = x.a.h();
        if (jH <= 0) {
            PendoLogger.w("RecordingsManager", "scanDebounceMs was " + jH + "; coercing to 1 for buffer sizing");
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(2000 / RangesKt.coerceAtLeast(jH, 1L), 1L);
        this.bufferSize = jCoerceAtLeast;
        this.snapshotsChannel = ChannelKt.Channel$default((int) jCoerceAtLeast, null, null, 6, null);
        this.stateMutex = MutexKt.Mutex$default(false, 1, null);
        this.lastActivityAtMs = Long.MIN_VALUE;
        String strB = b();
        this.recordingSessionId = strB;
        this.recordingId = strB;
        this.analyticsData = new y(strB, strB);
        this.snapshotsCollectorJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, dispatcherProvider.a().plus(new CoroutineName("snapshotsFlowCollector")), null, new a(null), 2, null);
    }

    @Override // sdk.pendo.io.v2.a
    public sdk.pendo.io.u2.a getKoin() {
        return sdk.pendo.io.r7.a.C0337a.a(this);
    }

    private final CoroutineExceptionHandler d() {
        return (CoroutineExceptionHandler) this.coroutineExceptionHandler.getValue();
    }

    private final void f() {
        this.delayedSendJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, this.dispatcherProvider.a().plus(new CoroutineName("delayedSend")), null, new k(null), 2, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public y getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSessionVisitorId() {
        return this.sessionVisitorId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcherProvider.a(), new j(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final Object b(Continuation<? super Unit> continuation) {
        Object objA;
        q qVar = this.currentEnvelope;
        return (qVar == null || ((long) qVar.getRecordingPayloadCount()) < this.configurations.getRecordingPayloadSendingFrequencyEvents() || (objA = a(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objA;
    }

    private final String b() {
        return r0.INSTANCE.a(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j2, Continuation<? super Unit> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.e = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object obj = iVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            iVar.a = this;
            iVar.b = j2;
            iVar.e = 1;
            if (a(iVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = iVar.b;
            this = (c) iVar.a;
            ResultKt.throwOnFailure(obj);
        }
        String str = this.recordingSessionId;
        this.recentlySentRecordingsBytes = 0L;
        this.currentChildNodesJsonArray = null;
        this.recordingId = this.b();
        this.recordingSessionId = this.b();
        this.analyticsData = this.analyticsData.a(this.recordingId, this.recordingSessionId);
        PendoLogger.i("RecordingsManager", "Idle roll: idle for " + j2 + "ms (threshold " + this.configurations.c() + "ms), recordingSessionId " + str + " -> " + this.recordingSessionId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(Continuation<? super Unit> continuation) {
        Job job = this.delayedSendJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            this.delayedSendJob = null;
            Object objC = c(continuation);
            if (objC == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objC;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j2, Continuation<? super Unit> continuation) {
        C0372c c0372c;
        if (continuation instanceof C0372c) {
            c0372c = (C0372c) continuation;
            int i2 = c0372c.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0372c.e = i2 - Integer.MIN_VALUE;
            } else {
                c0372c = new C0372c(continuation);
            }
        } else {
            c0372c = new C0372c(continuation);
        }
        Object obj = c0372c.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0372c.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (a(this.lastActivityAtMs, j2)) {
                long j3 = j2 - this.lastActivityAtMs;
                c0372c.a = this;
                c0372c.b = j2;
                c0372c.e = 1;
                if (b(j3, c0372c) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c0372c.b;
            this = (c) c0372c.a;
            ResultKt.throwOnFailure(obj);
        }
        this.lastActivityAtMs = j2;
        return Unit.INSTANCE;
    }

    public void a() {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, this.dispatcherProvider.a().plus(new CoroutineName("forceFlush")), null, new e(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(sdk.pendo.io.l7.f fVar, Continuation<? super Unit> continuation) throws JSONException {
        f fVar2;
        JSONArray jSONArrayA;
        c cVar;
        sdk.pendo.io.l7.f fVar3;
        long timestamp;
        String retroactiveScreenId;
        List<? extends w> listListOf;
        sdk.pendo.io.u7.a aVar;
        List<? extends w> list;
        c cVar2;
        long j2;
        c cVar3 = this;
        sdk.pendo.io.l7.f fVar4 = fVar;
        if (continuation instanceof f) {
            fVar2 = (f) continuation;
            int i2 = fVar2.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar2.g = i2 - Integer.MIN_VALUE;
            } else {
                fVar2 = cVar3.new f(continuation);
            }
        } else {
            fVar2 = cVar3.new f(continuation);
        }
        Object obj = fVar2.e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar2.g;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            jSONArrayA = fVar4.a(cVar3.currentChildNodesJsonArray);
            if (jSONArrayA == null) {
                return Unit.INSTANCE;
            }
            long activityAtMs = fVar4.getActivityAtMs();
            fVar2.a = cVar3;
            fVar2.b = fVar4;
            fVar2.c = jSONArrayA;
            fVar2.g = 1;
            if (cVar3.a(activityAtMs, fVar2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            JSONArray jSONArray = (JSONArray) fVar2.c;
            fVar4 = (sdk.pendo.io.l7.f) fVar2.b;
            c cVar4 = (c) fVar2.a;
            ResultKt.throwOnFailure(obj);
            jSONArrayA = jSONArray;
            cVar3 = cVar4;
        } else {
            if (i3 == 2) {
                fVar3 = (sdk.pendo.io.l7.f) fVar2.b;
                cVar = (c) fVar2.a;
                ResultKt.throwOnFailure(obj);
                timestamp = fVar3.getTimestamp();
                retroactiveScreenId = fVar3.getRetroactiveScreenId();
                listListOf = CollectionsKt.listOf((Object[]) new z[]{new sdk.pendo.io.l7.j(timestamp, retroactiveScreenId, fVar3.getDisplayData()), fVar3});
                aVar = cVar.repository;
                fVar2.a = cVar;
                fVar2.b = retroactiveScreenId;
                fVar2.c = listListOf;
                fVar2.d = timestamp;
                fVar2.g = 3;
                if (aVar.a(listListOf, fVar2) != coroutine_suspended) {
                    list = listListOf;
                    cVar2 = cVar;
                    j2 = timestamp;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = fVar2.d;
            list = (List) fVar2.c;
            retroactiveScreenId = (String) fVar2.b;
            cVar2 = (c) fVar2.a;
            ResultKt.throwOnFailure(obj);
            j2 = j3;
        }
        cVar2.currentEnvelope = new q(cVar2.sessionVisitorId, cVar2.sessionAccountId, cVar2.recordingId, cVar2.recordingSessionId, retroactiveScreenId, cVar2.tabId, new r(list), 0, j2, true, j2, 0, 128, null);
        cVar2.f();
        return Unit.INSTANCE;
        cVar3.currentChildNodesJsonArray = jSONArrayA;
        fVar2.a = cVar3;
        fVar2.b = fVar4;
        fVar2.c = null;
        fVar2.g = 2;
        if (cVar3.a(fVar2) != coroutine_suspended) {
            sdk.pendo.io.l7.f fVar5 = fVar4;
            cVar = cVar3;
            fVar3 = fVar5;
            timestamp = fVar3.getTimestamp();
            retroactiveScreenId = fVar3.getRetroactiveScreenId();
            listListOf = CollectionsKt.listOf((Object[]) new z[]{new sdk.pendo.io.l7.j(timestamp, retroactiveScreenId, fVar3.getDisplayData()), fVar3});
            aVar = cVar.repository;
            fVar2.a = cVar;
            fVar2.b = retroactiveScreenId;
            fVar2.c = listListOf;
            fVar2.d = timestamp;
            fVar2.g = 3;
            if (aVar.a(listListOf, fVar2) != coroutine_suspended) {
                list = listListOf;
                cVar2 = cVar;
                j2 = timestamp;
                cVar2.currentEnvelope = new q(cVar2.sessionVisitorId, cVar2.sessionAccountId, cVar2.recordingId, cVar2.recordingSessionId, retroactiveScreenId, cVar2.tabId, new r(list), 0, j2, true, j2, 0, 128, null);
                cVar2.f();
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(sdk.pendo.io.l7.i iVar, Continuation<? super Unit> continuation) {
        g gVar;
        sdk.pendo.io.l7.i iVar2;
        c cVar;
        List<? extends w> list;
        q qVar;
        sdk.pendo.io.l7.i iVar3;
        Unit unit;
        c cVar2;
        q qVar2;
        c cVar3 = this;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.f = i2 - Integer.MIN_VALUE;
            } else {
                gVar = cVar3.new g(continuation);
            }
        } else {
            gVar = cVar3.new g(continuation);
        }
        Object obj = gVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            long activityAtMs = iVar.getActivityAtMs();
            gVar.a = cVar3;
            iVar2 = iVar;
            gVar.b = iVar2;
            gVar.f = 1;
            if (cVar3.a(activityAtMs, gVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            sdk.pendo.io.l7.i iVar4 = (sdk.pendo.io.l7.i) gVar.b;
            c cVar4 = (c) gVar.a;
            ResultKt.throwOnFailure(obj);
            iVar2 = iVar4;
            cVar3 = cVar4;
        } else {
            if (i3 == 2) {
                list = (List) gVar.c;
                sdk.pendo.io.l7.i iVar5 = (sdk.pendo.io.l7.i) gVar.b;
                cVar = (c) gVar.a;
                ResultKt.throwOnFailure(obj);
                iVar2 = iVar5;
                qVar = cVar.currentEnvelope;
                if (qVar != null) {
                    qVar.a(list);
                    gVar.a = cVar;
                    gVar.b = iVar2;
                    gVar.c = list;
                    gVar.f = 3;
                    if (cVar.b(gVar) != coroutine_suspended) {
                        iVar3 = iVar2;
                        cVar2 = cVar;
                    }
                    return coroutine_suspended;
                }
                iVar3 = iVar2;
                unit = null;
                if (unit == null) {
                    qVar2 = cVar.previousEnvelope;
                    if (qVar2 != null) {
                        cVar.currentEnvelope = new q(cVar.sessionVisitorId, cVar.sessionAccountId, cVar.recordingId, cVar.recordingSessionId, iVar3.getRetroactiveScreenId(), cVar.tabId, new r(list), 0, iVar3.getTimestamp(), false, qVar2.getLastKeyFrame(), qVar2.getRecordingPayloadCount() + qVar2.getSequence(), 128, null);
                    }
                    cVar.f();
                }
                return Unit.INSTANCE;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) gVar.c;
            iVar3 = (sdk.pendo.io.l7.i) gVar.b;
            cVar2 = (c) gVar.a;
            ResultKt.throwOnFailure(obj);
        }
        unit = Unit.INSTANCE;
        cVar = cVar2;
        if (unit == null) {
            qVar2 = cVar.previousEnvelope;
            if (qVar2 != null) {
                cVar.currentEnvelope = new q(cVar.sessionVisitorId, cVar.sessionAccountId, cVar.recordingId, cVar.recordingSessionId, iVar3.getRetroactiveScreenId(), cVar.tabId, new r(list), 0, iVar3.getTimestamp(), false, qVar2.getLastKeyFrame(), qVar2.getRecordingPayloadCount() + qVar2.getSequence(), 128, null);
            }
            cVar.f();
        }
        return Unit.INSTANCE;
        List<? extends w> listListOf = CollectionsKt.listOf(iVar2);
        sdk.pendo.io.u7.a aVar = cVar3.repository;
        gVar.a = cVar3;
        gVar.b = iVar2;
        gVar.c = listListOf;
        gVar.f = 2;
        if (aVar.a(listListOf, gVar) != coroutine_suspended) {
            cVar = cVar3;
            list = listListOf;
            qVar = cVar.currentEnvelope;
            if (qVar != null) {
                qVar.a(list);
                gVar.a = cVar;
                gVar.b = iVar2;
                gVar.c = list;
                gVar.f = 3;
                if (cVar.b(gVar) != coroutine_suspended) {
                    iVar3 = iVar2;
                    cVar2 = cVar;
                    unit = Unit.INSTANCE;
                    cVar = cVar2;
                }
            } else {
                iVar3 = iVar2;
                unit = null;
            }
            if (unit == null) {
                qVar2 = cVar.previousEnvelope;
                if (qVar2 != null) {
                    cVar.currentEnvelope = new q(cVar.sessionVisitorId, cVar.sessionAccountId, cVar.recordingId, cVar.recordingSessionId, iVar3.getRetroactiveScreenId(), cVar.tabId, new r(list), 0, iVar3.getTimestamp(), false, qVar2.getLastKeyFrame(), qVar2.getRecordingPayloadCount() + qVar2.getSequence(), 128, null);
                }
                cVar.f();
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (a((sdk.pendo.io.l7.f) r8, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (a((sdk.pendo.io.l7.i) r8, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(sdk.pendo.io.l7.z r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof sdk.pendo.io.t7.c.h
            if (r0 == 0) goto L13
            r0 = r9
            sdk.pendo.io.t7.c$h r0 = (sdk.pendo.io.t7.c.h) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            sdk.pendo.io.t7.c$h r0 = new sdk.pendo.io.t7.c$h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L29
            goto L31
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            long r7 = r0.a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L61
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            long r5 = java.lang.System.currentTimeMillis()
            boolean r9 = r8 instanceof sdk.pendo.io.l7.f
            if (r9 == 0) goto L4f
            sdk.pendo.io.l7.f r8 = (sdk.pendo.io.l7.f) r8
            r0.a = r5
            r0.d = r4
            java.lang.Object r7 = r7.a(r8, r0)
            if (r7 != r1) goto L60
            goto L5f
        L4f:
            boolean r9 = r8 instanceof sdk.pendo.io.l7.i
            if (r9 == 0) goto L60
            sdk.pendo.io.l7.i r8 = (sdk.pendo.io.l7.i) r8
            r0.a = r5
            r0.d = r3
            java.lang.Object r7 = r7.a(r8, r0)
            if (r7 != r1) goto L60
        L5f:
            return r1
        L60:
            r7 = r5
        L61:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "startSnapshotsCollector -> process of snapshotEvent took "
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "RecordingsManager"
            sdk.pendo.io.logging.PendoLogger.d(r8, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.t7.c.a(sdk.pendo.io.l7.z, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean a(long lastActivity, long now) {
        return lastActivity != Long.MIN_VALUE && now - lastActivity >= this.configurations.c();
    }

    public boolean a(long now) {
        return a(this.lastActivityAtMs, now);
    }

    public void a(z snapshotData) {
        Intrinsics.checkNotNullParameter(snapshotData, "snapshotData");
        Object obj = this.snapshotsChannel.mo11935trySendJP2dKIU(snapshotData);
        if (ChannelResult.m13590isFailureimpl(obj)) {
            PendoLogger.d("RecordingsManager", "recordSnapshot -> failed to add snapshotData to the buffer " + ChannelResult.m13592toStringimpl(obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int recordingSize) {
        long j2 = this.recentlySentRecordingsBytes + ((long) recordingSize);
        this.recentlySentRecordingsBytes = j2;
        if (j2 >= this.configurations.getRecordingSizeLimit()) {
            this.recentlySentRecordingsBytes = 0L;
            this.recordingId = b();
            this.analyticsData = y.a(this.analyticsData, this.recordingId, null, 2, null);
        }
    }
}
