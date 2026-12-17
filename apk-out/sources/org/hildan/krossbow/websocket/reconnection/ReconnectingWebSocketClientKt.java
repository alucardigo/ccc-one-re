package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.WebSocketClient;

/* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"withAutoReconnect", "Lorg/hildan/krossbow/websocket/WebSocketClient;", "config", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "configure", "Lkotlin/Function1;", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfigBuilder;", "", "Lkotlin/ExtensionFunctionType;", "maxAttempts", "", "delayStrategy", "Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReconnectingWebSocketClientKt {
    public static final WebSocketClient withAutoReconnect(WebSocketClient webSocketClient, ReconnectConfig config) {
        Intrinsics.checkNotNullParameter(webSocketClient, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        return webSocketClient instanceof ReconnectingWebSocketClient ? new ReconnectingWebSocketClient(((ReconnectingWebSocketClient) webSocketClient).getBaseClient(), config) : new ReconnectingWebSocketClient(webSocketClient, config);
    }

    public static final WebSocketClient withAutoReconnect(WebSocketClient webSocketClient, Function1<? super ReconnectConfigBuilder, Unit> configure) {
        Intrinsics.checkNotNullParameter(webSocketClient, "<this>");
        Intrinsics.checkNotNullParameter(configure, "configure");
        return withAutoReconnect(webSocketClient, ReconnectConfigKt.reconnectConfig(configure));
    }

    public static /* synthetic */ WebSocketClient withAutoReconnect$default(WebSocketClient webSocketClient, int i, RetryDelayStrategy retryDelayStrategy, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5;
        }
        if ((i2 & 2) != 0) {
            retryDelayStrategy = ReconnectConfigKt.getDEFAULT_DELAY_STRATEGY();
        }
        return withAutoReconnect(webSocketClient, i, retryDelayStrategy);
    }

    public static final WebSocketClient withAutoReconnect(WebSocketClient webSocketClient, final int i, final RetryDelayStrategy delayStrategy) {
        Intrinsics.checkNotNullParameter(webSocketClient, "<this>");
        Intrinsics.checkNotNullParameter(delayStrategy, "delayStrategy");
        return withAutoReconnect(webSocketClient, (Function1<? super ReconnectConfigBuilder, Unit>) new Function1() { // from class: org.hildan.krossbow.websocket.reconnection.ReconnectingWebSocketClientKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReconnectingWebSocketClientKt.withAutoReconnect$lambda$0(i, delayStrategy, (ReconnectConfigBuilder) obj);
            }
        });
    }

    static final Unit withAutoReconnect$lambda$0(int i, RetryDelayStrategy retryDelayStrategy, ReconnectConfigBuilder withAutoReconnect) {
        Intrinsics.checkNotNullParameter(withAutoReconnect, "$this$withAutoReconnect");
        withAutoReconnect.setMaxAttempts(i);
        withAutoReconnect.setDelayStrategy(retryDelayStrategy);
        return Unit.INSTANCE;
    }
}
