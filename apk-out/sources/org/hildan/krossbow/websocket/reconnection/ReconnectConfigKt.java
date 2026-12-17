package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: ReconnectConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"DEFAULT_MAX_ATTEMPTS", "", "DEFAULT_DELAY_STRATEGY", "Lorg/hildan/krossbow/websocket/reconnection/FixedDelay;", "getDEFAULT_DELAY_STRATEGY$annotations", "()V", "getDEFAULT_DELAY_STRATEGY", "()Lorg/hildan/krossbow/websocket/reconnection/FixedDelay;", "reconnectConfig", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "configure", "Lkotlin/Function1;", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfigBuilder;", "", "Lkotlin/ExtensionFunctionType;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReconnectConfigKt {
    private static final FixedDelay DEFAULT_DELAY_STRATEGY;
    public static final int DEFAULT_MAX_ATTEMPTS = 5;

    public static /* synthetic */ void getDEFAULT_DELAY_STRATEGY$annotations() {
    }

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DEFAULT_DELAY_STRATEGY = new FixedDelay(DurationKt.toDuration(1, DurationUnit.SECONDS), null);
    }

    public static final FixedDelay getDEFAULT_DELAY_STRATEGY() {
        return DEFAULT_DELAY_STRATEGY;
    }

    public static final ReconnectConfig reconnectConfig(Function1<? super ReconnectConfigBuilder, Unit> configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        ReconnectConfigBuilder reconnectConfigBuilder = new ReconnectConfigBuilder();
        configure.invoke(reconnectConfigBuilder);
        return reconnectConfigBuilder.build$FrameworkStompClient();
    }
}
