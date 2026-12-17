package org.hildan.krossbow.websocket.okhttp;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import org.hildan.krossbow.websocket.WebSocketClient;
import org.hildan.krossbow.websocket.WebSocketConnection;
import org.hildan.krossbow.websocket.WebSocketListenerChannelAdapter;

/* JADX INFO: compiled from: OkHttpWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lorg/hildan/krossbow/websocket/okhttp/OkHttpWebSocketClient;", "Lorg/hildan/krossbow/websocket/WebSocketClient;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "connect", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", ImagesContract.URL, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OkHttpWebSocketClient implements WebSocketClient {
    private final OkHttpClient client;

    /* JADX WARN: Multi-variable type inference failed */
    public OkHttpWebSocketClient() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OkHttpWebSocketClient(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    public /* synthetic */ OkHttpWebSocketClient(OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new OkHttpClient() : okHttpClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.hildan.krossbow.websocket.WebSocketClient
    public Object connect(String str, Continuation<? super WebSocketConnection> continuation) {
        Request requestBuild = new Request.Builder().url(str).build();
        WebSocketListenerChannelAdapter webSocketListenerChannelAdapter = new WebSocketListenerChannelAdapter(0, null, 3, 0 == true ? 1 : 0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        KrossbowToOkHttpListenerAdapter krossbowToOkHttpListenerAdapter = new KrossbowToOkHttpListenerAdapter(cancellableContinuationImpl2, webSocketListenerChannelAdapter);
        krossbowToOkHttpListenerAdapter.setConnecting(true);
        final WebSocket webSocketNewWebSocket = this.client.newWebSocket(requestBuild, krossbowToOkHttpListenerAdapter);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: org.hildan.krossbow.websocket.okhttp.OkHttpWebSocketClient$connect$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                webSocketNewWebSocket.cancel();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
