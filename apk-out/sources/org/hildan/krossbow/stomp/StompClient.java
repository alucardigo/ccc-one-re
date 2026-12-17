package org.hildan.krossbow.stomp;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;
import org.hildan.krossbow.stomp.config.StompConfig;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.websocket.DefaultJvmClientKt;
import org.hildan.krossbow.websocket.WebSocketClient;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: StompClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B.\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0006\u0010\fJP\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lorg/hildan/krossbow/stomp/StompClient;", "", "webSocketClient", "Lorg/hildan/krossbow/websocket/WebSocketClient;", "config", "Lorg/hildan/krossbow/stomp/config/StompConfig;", "<init>", "(Lorg/hildan/krossbow/websocket/WebSocketClient;Lorg/hildan/krossbow/stomp/config/StompConfig;)V", "configure", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lorg/hildan/krossbow/websocket/WebSocketClient;Lkotlin/jvm/functions/Function1;)V", "connect", "Lorg/hildan/krossbow/stomp/StompSession;", ImagesContract.URL, "", "login", HeaderNames.PASSCODE, HeaderNames.HOST, "customStompConnectHeaders", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webSocketConnect", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompClient {
    private final StompConfig config;
    private final WebSocketClient webSocketClient;

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompClient$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: StompClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompClient", f = "StompClient.kt", i = {0, 0, 0, 0, 0}, l = {59}, m = "connect", n = {ImagesContract.URL, "login", HeaderNames.PASSCODE, HeaderNames.HOST, "customStompConnectHeaders"}, nl = {70}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompClient.this.connect(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompClient$webSocketConnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompClient", f = "StompClient.kt", i = {0}, l = {75}, m = "webSocketConnect", n = {ImagesContract.URL}, nl = {76}, s = {"L$0"}, v = 2)
    static final class C15911 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15911(Continuation<? super C15911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompClient.this.webSocketConnect(null, this);
        }
    }

    public StompClient(WebSocketClient webSocketClient, StompConfig config) {
        Intrinsics.checkNotNullParameter(webSocketClient, "webSocketClient");
        Intrinsics.checkNotNullParameter(config, "config");
        this.webSocketClient = webSocketClient;
        this.config = config;
    }

    public /* synthetic */ StompClient(WebSocketClient webSocketClient, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DefaultJvmClientKt.m13920default(WebSocketClient.INSTANCE) : webSocketClient, (Function1<? super StompConfig, Unit>) ((i & 2) != 0 ? new Function1() { // from class: org.hildan.krossbow.stomp.StompClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StompClient._init_$lambda$0((StompConfig) obj);
            }
        } : function1));
    }

    static final Unit _init_$lambda$0(StompConfig stompConfig) {
        Intrinsics.checkNotNullParameter(stompConfig, "<this>");
        return Unit.INSTANCE;
    }

    public StompClient(WebSocketClient webSocketClient, Function1<? super StompConfig, Unit> configure) {
        Intrinsics.checkNotNullParameter(webSocketClient, "webSocketClient");
        Intrinsics.checkNotNullParameter(configure, "configure");
        StompConfig stompConfig = new StompConfig();
        configure.invoke(stompConfig);
        Unit unit = Unit.INSTANCE;
        this(webSocketClient, stompConfig);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object connect(String str, String str2, String str3, String str4, Map<String, String> map, Continuation<? super StompSession> continuation) throws ConnectionTimeout {
        AnonymousClass1 anonymousClass1;
        String str5;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long connectionTimeoutMillis = this.config.getConnectionTimeoutMillis();
            StompClient$connect$session$1 stompClient$connect$session$1 = new StompClient$connect$session$1(this, str, str4, str2, str3, map, null);
            anonymousClass2.L$0 = str;
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(map);
            anonymousClass2.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(connectionTimeoutMillis, stompClient$connect$session$1, anonymousClass2);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            str5 = str;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str5 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        StompSession stompSession = (StompSession) objWithTimeoutOrNull;
        if (stompSession != null) {
            return stompSession;
        }
        throw new ConnectionTimeout(str5, this.config.getConnectionTimeoutMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object connect$default(StompClient stompClient, String str, String str2, String str3, String str4, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = StompClientKt.extractHost(str);
        }
        if ((i & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        return stompClient.connect(str, str2, str3, str4, map, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object webSocketConnect(String str, Continuation<? super WebSocketConnection> continuation) throws WebSocketConnectionException {
        C15911 c15911;
        if (continuation instanceof C15911) {
            c15911 = (C15911) continuation;
            if ((c15911.label & Integer.MIN_VALUE) != 0) {
                c15911.label -= Integer.MIN_VALUE;
            } else {
                c15911 = new C15911(continuation);
            }
        } else {
            c15911 = new C15911(continuation);
        }
        Object obj = c15911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15911.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            WebSocketClient webSocketClient = this.webSocketClient;
            c15911.L$0 = str;
            c15911.label = 1;
            Object objConnect = webSocketClient.connect(str, c15911);
            return objConnect == coroutine_suspended ? coroutine_suspended : objConnect;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            throw new WebSocketConnectionException(str, e2);
        }
    }
}
