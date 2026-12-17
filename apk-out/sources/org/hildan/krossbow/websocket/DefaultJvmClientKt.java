package org.hildan.krossbow.websocket;

import com.squareup.otto.Bus;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.okhttp.OkHttpWebSocketClient;

/* JADX INFO: compiled from: DefaultJvmClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"defaultWebSocketClient", "Lorg/hildan/krossbow/websocket/WebSocketClient;", Bus.DEFAULT_IDENTIFIER, "Lorg/hildan/krossbow/websocket/WebSocketClient$Companion;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DefaultJvmClientKt {
    @Deprecated(message = "This method pollutes the global namespace and will be removed in a future version. Please use WebSocketClient.default() factory function instead", replaceWith = @ReplaceWith(expression = "org.hildan.krossbow.websocket.WebSocketClient.default()", imports = {}))
    public static final WebSocketClient defaultWebSocketClient() {
        return m13920default(WebSocketClient.INSTANCE);
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public static final WebSocketClient m13920default(WebSocketClient.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new OkHttpWebSocketClient(null, 1, null);
    }
}
