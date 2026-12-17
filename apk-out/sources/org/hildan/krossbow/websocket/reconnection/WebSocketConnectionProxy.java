package org.hildan.krossbow.websocket.reconnection;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.hildan.krossbow.websocket.WebSocketClient;
import org.hildan.krossbow.websocket.WebSocketConnection;
import org.hildan.krossbow.websocket.WebSocketFrame;

/* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u001a\u001a\u00020\u00012\n\u0010\u001b\u001a\u00060\u001cj\u0002`\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0096@¢\u0006\u0002\u0010&J \u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/WebSocketConnectionProxy;", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "baseClient", "Lorg/hildan/krossbow/websocket/WebSocketClient;", "reconnectConfig", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "currentConnection", "<init>", "(Lorg/hildan/krossbow/websocket/WebSocketClient;Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;Lorg/hildan/krossbow/websocket/WebSocketConnection;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", ImagesContract.URL, "", "getUrl", "()Ljava/lang/String;", "canSend", "", "getCanSend", "()Z", "_frames", "Lkotlinx/coroutines/channels/Channel;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "incomingFrames", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getIncomingFrames", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "reconnect", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendText", "", "frameText", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBinary", "frameData", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "code", "", "reason", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class WebSocketConnectionProxy implements WebSocketConnection {
    private final Channel<WebSocketFrame> _frames;
    private final WebSocketClient baseClient;
    private WebSocketConnection currentConnection;
    private final ReconnectConfig reconnectConfig;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy", f = "ReconnectingWebSocketClient.kt", i = {0, 0}, l = {132}, m = "close", n = {"reason", "code"}, nl = {133}, s = {"L$0", "I$0"}, v = 2)
    static final class C16061 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16061(Continuation<? super C16061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketConnectionProxy.this.close(0, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy$reconnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy", f = "ReconnectingWebSocketClient.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {112, 113}, m = "reconnect", n = {"cause", "lastAttemptException", "attempt", "$i$a$-repeat-WebSocketConnectionProxy$reconnect$2", "cause", "lastAttemptException", "attempt", "$i$a$-repeat-WebSocketConnectionProxy$reconnect$2"}, nl = {113, 114}, s = {"L$0", "L$1", "I$2", "I$3", "L$0", "L$1", "I$2", "I$3"}, v = 2)
    static final class C16071 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16071(Continuation<? super C16071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketConnectionProxy.this.reconnect(null, this);
        }
    }

    public WebSocketConnectionProxy(WebSocketClient baseClient, ReconnectConfig reconnectConfig, WebSocketConnection currentConnection) {
        Intrinsics.checkNotNullParameter(baseClient, "baseClient");
        Intrinsics.checkNotNullParameter(reconnectConfig, "reconnectConfig");
        Intrinsics.checkNotNullParameter(currentConnection, "currentConnection");
        this.baseClient = baseClient;
        this.reconnectConfig = reconnectConfig;
        this.currentConnection = currentConnection;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("krossbow-reconnection-watcher"));
        this.scope = CoroutineScope;
        this._frames = ChannelKt.Channel$default(0, null, null, 7, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(null), 1, null);
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public /* bridge */ String getHost() {
        return super.getHost();
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public String getUrl() {
        return this.currentConnection.getUrl();
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public boolean getCanSend() {
        return this.currentConnection.getCanSend();
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public ReceiveChannel<WebSocketFrame> getIncomingFrames() {
        return this._frames;
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy$1", f = "ReconnectingWebSocketClient.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {89, 90, 96, 97}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "f", "$this$launch", "e", "$this$launch", "e"}, nl = {90, 92, 97, 98}, s = {"L$0", "L$0", "L$2", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WebSocketConnectionProxy.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0044  */
        /* JADX WARN: Code duplicated, block: B:32:0x0079  */
        /* JADX WARN: Code duplicated, block: B:33:0x007a  */
        /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: Exception -> 0x004e, CancellationException -> 0x00ef, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x00ef, Exception -> 0x004e, blocks: (B:29:0x005a, B:30:0x0068, B:34:0x007d, B:36:0x0085, B:19:0x0041, B:22:0x004a), top: B:50:0x000f, outer: #2 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0083 -> B:27:0x0054). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e0 -> B:27:0x0054). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r14v0, types: [T, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:37:0x00d1
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final java.lang.Object reconnect(java.lang.Exception r14, kotlin.coroutines.Continuation<? super org.hildan.krossbow.websocket.WebSocketConnection> r15) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.websocket.reconnection.WebSocketConnectionProxy.reconnect(java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public Object sendText(String str, Continuation<? super Unit> continuation) {
        Object objSendText = this.currentConnection.sendText(str, continuation);
        return objSendText == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendText : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public Object sendBinary(byte[] bArr, Continuation<? super Unit> continuation) {
        Object objSendBinary = this.currentConnection.sendBinary(bArr, continuation);
        return objSendBinary == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendBinary : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public Object close(int i, String str, Continuation<? super Unit> continuation) {
        C16061 c16061;
        if (continuation instanceof C16061) {
            c16061 = (C16061) continuation;
            if ((c16061.label & Integer.MIN_VALUE) != 0) {
                c16061.label -= Integer.MIN_VALUE;
            } else {
                c16061 = new C16061(continuation);
            }
        } else {
            c16061 = new C16061(continuation);
        }
        Object obj = c16061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            WebSocketConnection webSocketConnection = this.currentConnection;
            c16061.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c16061.I$0 = i;
            c16061.label = 1;
            if (webSocketConnection.close(i, str, c16061) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c16061.I$0;
            ResultKt.throwOnFailure(obj);
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        return Unit.INSTANCE;
    }
}
