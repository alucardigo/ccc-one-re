package org.hildan.krossbow.stomp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.hildan.krossbow.stomp.config.HeartBeat;
import org.hildan.krossbow.stomp.config.StompConfig;
import org.hildan.krossbow.stomp.frame.StompDecoder;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.heartbeats.HeartBeater;
import org.hildan.krossbow.stomp.heartbeats.HeartBeatsKt;
import org.hildan.krossbow.stomp.heartbeats.WebSocketHeartBeatsKt;
import org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation;
import org.hildan.krossbow.websocket.WebSocketConnection;
import org.hildan.krossbow.websocket.WebSocketFrame;

/* JADX INFO: compiled from: StompSocket.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0016\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010%J\u001a\u0010&\u001a\u00020\u00162\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0012\u0010(\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u00010\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lorg/hildan/krossbow/stomp/StompSocket;", "", "webSocketConnection", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "config", "Lorg/hildan/krossbow/stomp/config/StompConfig;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lorg/hildan/krossbow/websocket/WebSocketConnection;Lorg/hildan/krossbow/stomp/config/StompConfig;Lkotlin/coroutines/CoroutineContext;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "heartBeater", "Lorg/hildan/krossbow/stomp/heartbeats/HeartBeater;", "_stompFrames", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "stompFramesFlow", "Lkotlinx/coroutines/flow/Flow;", "getStompFramesFlow", "()Lkotlinx/coroutines/flow/Flow;", "processUpstreamWebsocketException", "", "ex", "", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processWebSocketFrame", "wsFrame", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "(Lorg/hildan/krossbow/websocket/WebSocketFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeFrame", "f", "initHeartBeats", "serverHeartBeat", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "sendStompFrame", TypedValues.AttributesType.S_FRAME, "(Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "cause", "closeCodeFor", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompSocket {
    private final MutableSharedFlow<StompFrame> _stompFrames;
    private final StompConfig config;
    private HeartBeater heartBeater;
    private final CoroutineScope scope;
    private final Flow<StompFrame> stompFramesFlow;
    private final WebSocketConnection webSocketConnection;

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSocket.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket", f = "StompSocket.kt", i = {0, 1}, l = {133, 139}, m = "close", n = {"cause", "cause"}, nl = {139, 144}, s = {"L$0", "L$0"}, v = 2)
    static final class C15951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15951(Continuation<? super C15951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSocket.this.close(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$processWebSocketFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSocket.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket", f = "StompSocket.kt", i = {0, 1, 1, 2, 2}, l = {78, 83, 90}, m = "processWebSocketFrame", n = {"wsFrame", "wsFrame", "f", "wsFrame", "f"}, nl = {79, 84, 91}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C15971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15971(Continuation<? super C15971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSocket.this.processWebSocketFrame(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$sendStompFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSocket.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket", f = "StompSocket.kt", i = {0, 1, 2}, l = {116, 120, 123}, m = "sendStompFrame", n = {TypedValues.AttributesType.S_FRAME, TypedValues.AttributesType.S_FRAME, TypedValues.AttributesType.S_FRAME}, nl = {120, 122, 124}, s = {"L$0", "L$0", "L$0"}, v = 2)
    static final class C15981 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15981(Continuation<? super C15981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSocket.this.sendStompFrame(null, this);
        }
    }

    public StompSocket(WebSocketConnection webSocketConnection, StompConfig config, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(webSocketConnection, "webSocketConnection");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.webSocketConnection = webSocketConnection;
        this.config = config;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineContext.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)).plus(new CoroutineName("stomp-socket")));
        this.scope = CoroutineScope;
        MutableSharedFlow<StompFrame> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._stompFrames = mutableSharedFlowMutableSharedFlow$default;
        this.stompFramesFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, new CoroutineName("stomp-frame-decoder"), null, new AnonymousClass1(null), 2, null);
    }

    public /* synthetic */ StompSocket(WebSocketConnection webSocketConnection, StompConfig stompConfig, EmptyCoroutineContext emptyCoroutineContext, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webSocketConnection, stompConfig, (i & 4) != 0 ? EmptyCoroutineContext.INSTANCE : emptyCoroutineContext);
    }

    public final Flow<StompFrame> getStompFramesFlow() {
        return this.stompFramesFlow;
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$1, reason: invalid class name */
    /* JADX INFO: compiled from: StompSocket.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket$1", f = "StompSocket.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, nl = {67}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StompSocket.this.new AnonymousClass1(continuation);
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
                if (FlowKt.collect(FlowKt.m13600catch(FlowKt.onEach(FlowKt.m13600catch(FlowKt.consumeAsFlow(StompSocket.this.webSocketConnection.getIncomingFrames()), new C02191(StompSocket.this, null)), new AnonymousClass2(StompSocket.this, null)), new AnonymousClass3(StompSocket.this, null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: StompSocket.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket$1$1", f = "StompSocket.kt", i = {0}, l = {63}, m = "invokeSuspend", n = {"it"}, nl = {-1}, s = {"L$0"}, v = 2)
        static final class C02191 extends SuspendLambda implements Function3<FlowCollector<? super WebSocketFrame>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ StompSocket this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02191(StompSocket stompSocket, Continuation<? super C02191> continuation) {
                super(3, continuation);
                this.this$0 = stompSocket;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super WebSocketFrame> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C02191 c02191 = new C02191(this.this$0, continuation);
                c02191.L$0 = th;
                return c02191.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (this.this$0.processUpstreamWebsocketException(th, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: StompSocket.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lorg/hildan/krossbow/websocket/WebSocketFrame;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket$1$2", f = "StompSocket.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"it"}, nl = {-1}, s = {"L$0"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<WebSocketFrame, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ StompSocket this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(StompSocket stompSocket, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = stompSocket;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(WebSocketFrame webSocketFrame, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(webSocketFrame, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                WebSocketFrame webSocketFrame = (WebSocketFrame) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(webSocketFrame);
                    this.label = 1;
                    if (this.this$0.processWebSocketFrame(webSocketFrame, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: StompSocket.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket$1$3", f = "StompSocket.kt", i = {0}, l = {65}, m = "invokeSuspend", n = {"it"}, nl = {-1}, s = {"L$0"}, v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super WebSocketFrame>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ StompSocket this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(StompSocket stompSocket, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.this$0 = stompSocket;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super WebSocketFrame> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = th;
                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (this.this$0.close(th, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processUpstreamWebsocketException(Throwable th, Continuation<? super Unit> continuation) {
        KrossbowInstrumentation instrumentation = this.config.getInstrumentation();
        if (instrumentation == null) {
            return Unit.INSTANCE;
        }
        Object objOnWebSocketClientError = instrumentation.onWebSocketClientError(th, continuation);
        return objOnWebSocketClientError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnWebSocketClientError : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cb, code lost:
    
        if (r6.emit(r8, r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processWebSocketFrame(org.hildan.krossbow.websocket.WebSocketFrame r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws org.hildan.krossbow.stomp.WebSocketClosedUnexpectedly, org.hildan.krossbow.stomp.StompErrorFrameReceived {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.stomp.StompSocket.processWebSocketFrame(org.hildan.krossbow.websocket.WebSocketFrame, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final StompFrame decodeFrame(WebSocketFrame f) throws WebSocketClosedUnexpectedly {
        if (f instanceof WebSocketFrame.Text) {
            return StompDecoder.INSTANCE.decode(((WebSocketFrame.Text) f).getText());
        }
        if (f instanceof WebSocketFrame.Binary) {
            return StompDecoder.INSTANCE.decode(((WebSocketFrame.Binary) f).getBytes());
        }
        if ((f instanceof WebSocketFrame.Ping) || (f instanceof WebSocketFrame.Pong)) {
            return null;
        }
        if (!(f instanceof WebSocketFrame.Close)) {
            throw new NoWhenBranchMatchedException();
        }
        WebSocketFrame.Close close = (WebSocketFrame.Close) f;
        throw new WebSocketClosedUnexpectedly(close.getCode(), close.getReason());
    }

    private final void initHeartBeats(HeartBeat serverHeartBeat) {
        HeartBeat heartBeatNegotiated = HeartBeatsKt.negotiated(this.config.getHeartBeat(), serverHeartBeat);
        if (Intrinsics.areEqual(heartBeatNegotiated, HeartBeatsKt.getNO_HEART_BEATS())) {
            return;
        }
        HeartBeater heartBeater = new HeartBeater(heartBeatNegotiated, this.config.getHeartBeatTolerance(), new C15961(null), new AnonymousClass2(heartBeatNegotiated, null));
        this.heartBeater = heartBeater;
        heartBeater.startIn(this.scope);
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$initHeartBeats$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSocket.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket$initHeartBeats$1", f = "StompSocket.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C15961 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C15961(Continuation<? super C15961> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return StompSocket.this.new C15961(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C15961) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebSocketHeartBeatsKt.sendHeartBeat(StompSocket.this.webSocketConnection, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSocket$initHeartBeats$2, reason: invalid class name */
    /* JADX INFO: compiled from: StompSocket.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSocket$initHeartBeats$2", f = "StompSocket.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ HeartBeat $negotiatedHeartBeat;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HeartBeat heartBeat, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$negotiatedHeartBeat = heartBeat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return StompSocket.this.new AnonymousClass2(this.$negotiatedHeartBeat, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (StompSocket.this.close(new MissingHeartBeatException(this.$negotiatedHeartBeat.getExpectedPeriodMillis()), this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        if (r6.onStompFrameSent(r7, r0) == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendStompFrame(org.hildan.krossbow.stomp.frame.StompFrame r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.io.IOException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof org.hildan.krossbow.stomp.StompSocket.C15981
            if (r0 == 0) goto L14
            r0 = r8
            org.hildan.krossbow.stomp.StompSocket$sendStompFrame$1 r0 = (org.hildan.krossbow.stomp.StompSocket.C15981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            org.hildan.krossbow.stomp.StompSocket$sendStompFrame$1 r0 = new org.hildan.krossbow.stomp.StompSocket$sendStompFrame$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$0
            org.hildan.krossbow.stomp.frame.StompFrame r6 = (org.hildan.krossbow.stomp.frame.StompFrame) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8d
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r7 = r0.L$0
            org.hildan.krossbow.stomp.frame.StompFrame r7 = (org.hildan.krossbow.stomp.frame.StompFrame) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6f
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            org.hildan.krossbow.stomp.frame.FrameBody r8 = r7.getBody()
            boolean r8 = r8 instanceof org.hildan.krossbow.stomp.frame.FrameBody.Binary
            org.hildan.krossbow.websocket.WebSocketConnection r2 = r6.webSocketConnection
            if (r8 == 0) goto L60
            byte[] r8 = org.hildan.krossbow.stomp.frame.StompEncoderKt.encodeToBytes(r7)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r2.sendBinary(r8, r0)
            if (r8 != r1) goto L6f
            goto L8c
        L60:
            java.lang.String r8 = org.hildan.krossbow.stomp.frame.StompEncoderKt.encodeToText(r7)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r2.sendText(r8, r0)
            if (r8 != r1) goto L6f
            goto L8c
        L6f:
            org.hildan.krossbow.stomp.heartbeats.HeartBeater r8 = r6.heartBeater
            if (r8 == 0) goto L76
            r8.notifyMsgSent()
        L76:
            org.hildan.krossbow.stomp.config.StompConfig r6 = r6.config
            org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation r6 = r6.getInstrumentation()
            if (r6 == 0) goto L90
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r6 = r6.onStompFrameSent(r7, r0)
            if (r6 != r1) goto L8d
        L8c:
            return r1
        L8d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L90:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.stomp.StompSocket.sendStompFrame(org.hildan.krossbow.stomp.frame.StompFrame, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object close$default(StompSocket stompSocket, Throwable th, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        return stompSocket.close(th, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        if (r9.onWebSocketClosed(r8, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object close(java.lang.Throwable r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof org.hildan.krossbow.stomp.StompSocket.C15951
            if (r0 == 0) goto L14
            r0 = r9
            org.hildan.krossbow.stomp.StompSocket$close$1 r0 = (org.hildan.krossbow.stomp.StompSocket.C15951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            org.hildan.krossbow.stomp.StompSocket$close$1 r0 = new org.hildan.krossbow.stomp.StompSocket$close$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r8 = r0.L$0
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7b
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r8 = r0.L$0
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r8 instanceof org.hildan.krossbow.stomp.WebSocketClosedUnexpectedly
            if (r9 != 0) goto L68
            org.hildan.krossbow.websocket.WebSocketConnection r9 = r7.webSocketConnection
            int r2 = r7.closeCodeFor(r8)
            if (r8 == 0) goto L5c
            java.lang.String r6 = r8.getMessage()
            if (r6 == 0) goto L5c
            java.lang.String r6 = org.hildan.krossbow.websocket.WebSocketCloseReasonUtilsKt.truncateToCloseFrameReasonLength(r6)
            goto L5d
        L5c:
            r6 = r3
        L5d:
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.close(r2, r6, r0)
            if (r9 != r1) goto L68
            goto L7a
        L68:
            org.hildan.krossbow.stomp.config.StompConfig r9 = r7.config
            org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation r9 = r9.getInstrumentation()
            if (r9 == 0) goto L7b
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.onWebSocketClosed(r8, r0)
            if (r9 != r1) goto L7b
        L7a:
            return r1
        L7b:
            kotlinx.coroutines.CoroutineScope r7 = r7.scope
            if (r8 == 0) goto L83
            java.lang.String r3 = r8.getMessage()
        L83:
            java.util.concurrent.CancellationException r8 = kotlinx.coroutines.ExceptionsKt.CancellationException(r3, r8)
            kotlinx.coroutines.CoroutineScopeKt.cancel(r7, r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.stomp.StompSocket.close(java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final int closeCodeFor(Throwable cause) {
        if (cause == null) {
            return 1000;
        }
        return cause instanceof MissingHeartBeatException ? 3002 : 3001;
    }
}
