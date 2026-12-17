package sdk.pendo.io.u7;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.constants.Strings;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import sdk.pendo.io.l7.p;
import sdk.pendo.io.l7.q;
import sdk.pendo.io.l7.w;
import sdk.pendo.io.l7.x;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.SessionData;
import sdk.pendo.io.z6.c;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 M2\u00020\u0001:\u0001\u001eB=\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!\u0012\b\b\u0002\u0010(\u001a\u00020%\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010-¢\u0006\u0004\bK\u0010LJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0013\u0010\u0004\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\nJ\u001b\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\fJ\u001b\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u000fJ\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0013J!\u0010\u0004\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b2\u00103\u0012\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010H\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P²\u0006\f\u0010O\u001a\u00020N8\nX\u008a\u0084\u0002"}, d2 = {"Lsdk/pendo/io/u7/b;", "Lsdk/pendo/io/u7/a;", "", "b", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "Lsdk/pendo/io/q7/c;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entity", "(Lsdk/pendo/io/q7/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/l7/q;", "envelope", "(Lsdk/pendo/io/l7/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/models/SessionData;", "sessionData", "Lsdk/pendo/io/l7/p;", "(Lsdk/pendo/io/models/SessionData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/l7/w;", "events", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/p7/a;", "Lsdk/pendo/io/p7/a;", "remoteDataSource", "Lsdk/pendo/io/o7/a;", "Lsdk/pendo/io/o7/a;", "localDataSource", "Lsdk/pendo/io/f6/e;", "c", "Lsdk/pendo/io/f6/e;", "connectivityMonitor", "Lsdk/pendo/io/z6/c;", "d", "Lsdk/pendo/io/z6/c;", "foregroundMonitor", "Lsdk/pendo/io/z6/b;", "e", "Lsdk/pendo/io/z6/b;", "dispatcherProvider", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "f", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineScope;", "g", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineDispatcher;", "h", "Lkotlinx/coroutines/CoroutineDispatcher;", "getSingleThreadDispatcher$annotations", "()V", "singleThreadDispatcher", "Lkotlinx/coroutines/Job;", "i", "Lkotlinx/coroutines/Job;", "drainJob", "", "j", "Ljava/lang/Boolean;", "previousOnlineState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lsdk/pendo/io/l7/k;", "k", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_transportMode", "", "l", "J", "offlineStorageMaxBytes", "()Z", "canTransmitSR", "externalScope", "<init>", "(Lsdk/pendo/io/p7/a;Lsdk/pendo/io/o7/a;Lsdk/pendo/io/f6/e;Lsdk/pendo/io/z6/c;Lsdk/pendo/io/z6/b;Lkotlinx/coroutines/CoroutineScope;)V", "m", "Lorg/json/JSONArray;", "jsonArray", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b implements sdk.pendo.io.u7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final sdk.pendo.io.p7.a remoteDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final sdk.pendo.io.o7.a localDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final sdk.pendo.io.f6.e connectivityMonitor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final c foregroundMonitor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final sdk.pendo.io.z6.b dispatcherProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CoroutineExceptionHandler coroutineExceptionHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final CoroutineDispatcher singleThreadDispatcher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile Job drainJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private volatile Boolean previousOnlineState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableStateFlow<sdk.pendo.io.l7.k> _transportMode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private volatile long offlineStorageMaxBytes;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$1", f = "SRRepository.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        /* JADX INFO: renamed from: sdk.pendo.io.u7.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "isOnline", "", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
        static final class C0377a<T> implements FlowCollector {
            final /* synthetic */ b a;

            C0377a(b bVar) {
                this.a = bVar;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                Boolean bool = this.a.previousOnlineState;
                this.a.previousOnlineState = Boxing.boxBoolean(z);
                if (bool != null) {
                    sdk.pendo.io.w7.d.a(z);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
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
            return b.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowD = b.this.connectivityMonitor.d();
                C0377a c0377a = new C0377a(b.this);
                this.a = 1;
                if (stateFlowD.collect(c0377a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.u7.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$2", f = "SRRepository.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C0378b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        /* JADX INFO: renamed from: sdk.pendo.io.u7.b$b$a */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous parameter 0>", "<anonymous parameter 1>", "Lsdk/pendo/io/l7/k;", "<anonymous parameter 2>", "<anonymous parameter 3>", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$2$1", f = "SRRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function5<Boolean, Boolean, sdk.pendo.io.l7.k, Boolean, Continuation<? super Unit>, Object> {
            int a;

            a(Continuation<? super a> continuation) {
                super(5, continuation);
            }

            public final Object a(boolean z, boolean z2, sdk.pendo.io.l7.k kVar, boolean z3, Continuation<? super Unit> continuation) {
                return new a(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, sdk.pendo.io.l7.k kVar, Boolean bool3, Continuation<? super Unit> continuation) {
                return a(bool.booleanValue(), bool2.booleanValue(), kVar, bool3.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.u7.b$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
        static final class C0379b<T> implements FlowCollector {
            final /* synthetic */ b a;

            C0379b(b bVar) {
                this.a = bVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                if (this.a.a()) {
                    PendoLogger.d("SRRepository", "canTransmitSR=true, triggering drain");
                    this.a.b();
                }
                return Unit.INSTANCE;
            }
        }

        C0378b(Continuation<? super C0378b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C0378b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0378b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(b.this.connectivityMonitor.d(), b.this.connectivityMonitor.c(), b.this._transportMode, b.this.foregroundMonitor.a(), new a(null));
                C0379b c0379b = new C0379b(b.this);
                this.a = 1;
                if (flowCombine.collect(c0379b, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository", f = "SRRepository.kt", i = {0, 1, 2, 2, 3, 3, 4}, l = {157, Token.COMMENT, Token.ARROW, 176, 187}, m = "executeDrain", n = {"this", "this", "this", "currentlySending", "this", "entity", "this"}, s = {"L$0", "L$0", "L$0", "I$0", "L$0", "L$2", "L$0"})
    static final class d extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        int d;
        /* synthetic */ Object e;
        int g;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$executeDrain$2$1", f = "SRRepository.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;
        final /* synthetic */ sdk.pendo.io.q7.c c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(sdk.pendo.io.q7.c cVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.c = cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new e(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                sdk.pendo.io.q7.c cVar = this.c;
                this.a = 1;
                if (bVar.a(cVar, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lsdk/pendo/io/l7/p;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$getConfigurations$2", f = "SRRepository.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super p>, Object> {
        int a;
        final /* synthetic */ SessionData c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(SessionData sessionData, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = sessionData;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super p> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new f(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    sdk.pendo.io.p7.a aVar = b.this.remoteDataSource;
                    SessionData sessionData = this.c;
                    this.a = 1;
                    obj = aVar.a(sessionData, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                p pVar = (p) obj;
                if (pVar == null) {
                    return null;
                }
                b bVar = b.this;
                PendoLogger.d("SRRepository", "Applying config: transportMode=" + pVar.d() + ", offlineStorageLimit=" + pVar.e());
                MutableStateFlow mutableStateFlow = bVar._transportMode;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, pVar.d()));
                bVar.offlineStorageMaxBytes = pVar.e();
                return pVar;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                PendoLogger.d("SRRepository", "getConfigurations: failed " + e2.getMessage());
                return null;
            }
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository", f = "SRRepository.kt", i = {0, 0}, l = {193, 196}, m = "readBatch", n = {"this", "limit"}, s = {"L$0", "I$0"})
    static final class g extends ContinuationImpl {
        Object a;
        int b;
        /* synthetic */ Object c;
        int e;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return b.this.a(0, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$sendDataToDebugger$2", f = "SRRepository.kt", i = {0}, l = {238}, m = "invokeSuspend", n = {"jsonArray$delegate"}, s = {"L$0"})
    static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object a;
        int b;
        final /* synthetic */ List<w> d;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lorg/json/JSONArray;", "a", "()Lorg/json/JSONArray;"}, k = 3, mv = {1, 9, 0})
        static final class a extends Lambda implements Function0<JSONArray> {
            final /* synthetic */ List<w> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends w> list) {
                super(0);
                this.a = list;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JSONArray invoke() {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((w) it.next()).a());
                }
                return jSONArray;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(List<? extends w> list, Continuation<? super h> continuation) {
            super(2, continuation);
            this.d = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new h(this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Lazy lazy;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lazy lazy2 = LazyKt.lazy(new a(this.d));
                    if ((b.this.remoteDataSource instanceof sdk.pendo.io.p7.b) && x.a.k()) {
                        sdk.pendo.io.p7.b bVar = (sdk.pendo.io.p7.b) b.this.remoteDataSource;
                        String string = a(lazy2).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        this.a = lazy2;
                        this.b = 1;
                        if (bVar.b(string, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    lazy = lazy2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    lazy = (Lazy) this.a;
                    ResultKt.throwOnFailure(obj);
                }
                if (x.a.f()) {
                    sdk.pendo.io.p6.b.a(sdk.pendo.io.m6.a.EVENT_DEBUG_MODE_RECORDING_EVENT.b(), a(lazy));
                }
            } catch (Exception e) {
                PendoLogger.d("SRRepository", "sendDataToDebugger: failed to send data to debugger " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        private static final JSONArray a(Lazy<? extends JSONArray> lazy) {
            return lazy.getValue();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository", f = "SRRepository.kt", i = {0, 0, 1, 1}, l = {ComposerKt.compositionLocalMapKey, ComposerKt.providerValuesKey, 208}, m = "sendEntity", n = {"this", "entity", "this", "entity"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class i extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return b.this.a((sdk.pendo.io.q7.c) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$sendEnvelope$2", f = "SRRepository.kt", i = {0}, l = {118, 128, 131}, m = "invokeSuspend", n = {"json"}, s = {"L$0"})
    static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object a;
        int b;
        final /* synthetic */ q c;
        final /* synthetic */ b d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(q qVar, b bVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.c = qVar;
            this.d = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.c, this.d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b4, code lost:
        
            if (r13.a(r1, r12) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00c5, code lost:
        
            if (r13.a(r1, r12) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException, sdk.pendo.io.y5.k {
            /*
                Method dump skipped, instruction units count: 240
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.u7.b.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0})
    public static final class k extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public k(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            String name;
            CoroutineName coroutineName = (CoroutineName) context.get(CoroutineName.INSTANCE);
            if (coroutineName == null || (name = coroutineName.getName()) == null) {
                name = Strings.UNKNOWN_STRING;
            }
            PendoLogger.e("SRRepository", "Uncaught exception in " + name, exception);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.repositories.SRRepository$startDrain$1", f = "SRRepository.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new l(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PendoLogger.d("SRRepository", "Drain started");
                    b bVar = b.this;
                    this.a = 1;
                    if (bVar.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                PendoLogger.d("SRRepository", "Drain cancelled");
                throw e;
            } catch (Exception e2) {
                PendoLogger.e("SRRepository", "Drain failed with unexpected error", e2);
            }
            PendoLogger.d("SRRepository", "Drain finished");
            return Unit.INSTANCE;
        }
    }

    public b(sdk.pendo.io.p7.a remoteDataSource, sdk.pendo.io.o7.a localDataSource, sdk.pendo.io.f6.e connectivityMonitor, c foregroundMonitor, sdk.pendo.io.z6.b dispatcherProvider, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        Intrinsics.checkNotNullParameter(foregroundMonitor, "foregroundMonitor");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.remoteDataSource = remoteDataSource;
        this.localDataSource = localDataSource;
        this.connectivityMonitor = connectivityMonitor;
        this.foregroundMonitor = foregroundMonitor;
        this.dispatcherProvider = dispatcherProvider;
        k kVar = new k(CoroutineExceptionHandler.INSTANCE);
        this.coroutineExceptionHandler = kVar;
        CoroutineScope CoroutineScope = coroutineScope == null ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(kVar).plus(dispatcherProvider.a()).plus(new CoroutineName("SRRepository"))) : coroutineScope;
        this.coroutineScope = CoroutineScope;
        this.singleThreadDispatcher = dispatcherProvider.a().limitedParallelism(1);
        this._transportMode = StateFlowKt.MutableStateFlow(sdk.pendo.io.l7.k.WIFI_ONLY);
        this.offlineStorageMaxBytes = 262144000L;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, new CoroutineName("srConnectivityAnalytics"), null, new a(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, new CoroutineName("srTransmissionGate"), null, new C0378b(null), 2, null);
    }

    public /* synthetic */ b(sdk.pendo.io.p7.a aVar, sdk.pendo.io.o7.a aVar2, sdk.pendo.io.f6.e eVar, c cVar, sdk.pendo.io.z6.b bVar, CoroutineScope coroutineScope, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, eVar, cVar, (i2 & 16) != 0 ? sdk.pendo.io.z6.a.a : bVar, (i2 & 32) != 0 ? null : coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Job job = this.drainJob;
        if (job == null || !job.isActive()) {
            this.drainJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, new CoroutineName("srDrain"), null, new l(null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[PHI: r0 r1
  0x0063: PHI (r0v9 sdk.pendo.io.u7.b) = (r0v13 sdk.pendo.io.u7.b), (r0v28 sdk.pendo.io.u7.b) binds: [B:32:0x0098, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r1v6 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:32:0x0098, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[PHI: r0
  0x007e: PHI (r0v13 sdk.pendo.io.u7.b) = (r0v0 sdk.pendo.io.u7.b), (r0v16 sdk.pendo.io.u7.b), (r0v26 sdk.pendo.io.u7.b) binds: [B:26:0x007a, B:59:0x016a, B:24:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016a -> B:28:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.u7.b.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a() {
        if (this.connectivityMonitor.d().getValue().booleanValue() && this.foregroundMonitor.a().getValue().booleanValue()) {
            return this._transportMode.getValue() == sdk.pendo.io.l7.k.WIFI_AND_CELLULAR || !this.connectivityMonitor.c().getValue().booleanValue();
        }
        return false;
    }

    @Override // sdk.pendo.io.u7.a
    public Object a(SessionData sessionData, Continuation<? super p> continuation) {
        return BuildersKt.withContext(this.dispatcherProvider.a(), new f(sessionData, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r7 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r6, kotlin.coroutines.Continuation<? super java.util.List<sdk.pendo.io.q7.c>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof sdk.pendo.io.u7.b.g
            if (r0 == 0) goto L13
            r0 = r7
            sdk.pendo.io.u7.b$g r0 = (sdk.pendo.io.u7.b.g) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            sdk.pendo.io.u7.b$g r0 = new sdk.pendo.io.u7.b$g
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            int r6 = r0.b
            java.lang.Object r5 = r0.a
            sdk.pendo.io.u7.b r5 = (sdk.pendo.io.u7.b) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            goto L50
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            sdk.pendo.io.o7.a r7 = r5.localDataSource     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            r0.a = r5     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            r0.b = r6     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            r0.e = r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            java.lang.Object r7 = r7.a(r6, r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            if (r7 != r1) goto L50
            goto L6b
        L50:
            java.util.List r7 = (java.util.List) r7     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L53
            return r7
        L53:
            java.lang.String r7 = "Oversized row in batch, salvaging the largest pending row in chunks"
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r2 = "SRRepository"
            sdk.pendo.io.logging.PendoLogger.d(r2, r7)
            sdk.pendo.io.o7.a r5 = r5.localDataSource
            r7 = 0
            r0.a = r7
            r0.e = r3
            java.lang.Object r7 = r5.b(r6, r0)
            if (r7 != r1) goto L6c
        L6b:
            return r1
        L6c:
            java.util.List r5 = kotlin.collections.CollectionsKt.listOfNotNull(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.u7.b.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // sdk.pendo.io.u7.a
    public Object a(List<? extends w> list, Continuation<? super Unit> continuation) {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, this.singleThreadDispatcher.plus(new CoroutineName("srSendDataToDebugger")), null, new h(list, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        if (r9.a(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        if (r7.a(r8, false, r0) == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(sdk.pendo.io.q7.c r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof sdk.pendo.io.u7.b.i
            if (r0 == 0) goto L13
            r0 = r9
            sdk.pendo.io.u7.b$i r0 = (sdk.pendo.io.u7.b.i) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            sdk.pendo.io.u7.b$i r0 = new sdk.pendo.io.u7.b$i
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L52
            if (r2 == r5) goto L45
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto La8
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r7 = r0.b
            r8 = r7
            sdk.pendo.io.q7.c r8 = (sdk.pendo.io.q7.c) r8
            java.lang.Object r7 = r0.a
            sdk.pendo.io.u7.b r7 = (sdk.pendo.io.u7.b) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            goto La8
        L45:
            java.lang.Object r7 = r0.b
            r8 = r7
            sdk.pendo.io.q7.c r8 = (sdk.pendo.io.q7.c) r8
            java.lang.Object r7 = r0.a
            sdk.pendo.io.u7.b r7 = (sdk.pendo.io.u7.b) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            goto L68
        L52:
            kotlin.ResultKt.throwOnFailure(r9)
            sdk.pendo.io.p7.a r9 = r7.remoteDataSource     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            java.lang.String r2 = r8.getPayload()     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            r0.a = r7     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            r0.b = r8     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            r0.e = r5     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            java.lang.Object r9 = r9.a(r2, r0)     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            if (r9 != r1) goto L68
            goto La7
        L68:
            sdk.pendo.io.o7.a r9 = r7.localDataSource     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            long r5 = r8.getId()     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            r0.a = r7     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            r0.b = r8     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            r0.e = r4     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            java.lang.Object r7 = r9.a(r5, r0)     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> Lab
            if (r7 != r1) goto La8
            goto La7
        L7b:
            r9 = move-exception
            long r4 = r8.getId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "SRRepository | Failed to send envelope "
            r2.<init>(r6)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            sdk.pendo.io.logging.PendoLogger.d(r9, r2, r5)
            sdk.pendo.io.o7.a r7 = r7.localDataSource
            long r8 = r8.getId()
            r2 = 0
            r0.a = r2
            r0.b = r2
            r0.e = r3
            java.lang.Object r7 = r7.a(r8, r4, r0)
            if (r7 != r1) goto La8
        La7:
            return r1
        La8:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lab:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.u7.b.a(sdk.pendo.io.q7.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // sdk.pendo.io.u7.a
    public Object a(q qVar, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.singleThreadDispatcher, new j(qVar, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
