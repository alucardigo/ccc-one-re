package org.hildan.krossbow.stomp;

import com.google.android.gms.common.internal.ImagesContract;
import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.hildan.krossbow.stomp.config.StompConfig;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.stomp.headers.StompConnectHeaders;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: StompClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aT\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH\u0086@¢\u0006\u0002\u0010\u000b\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u000e\u001a\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¨\u0006\u0011"}, d2 = {"stomp", "Lorg/hildan/krossbow/stomp/StompSession;", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "config", "Lorg/hildan/krossbow/stomp/config/StompConfig;", HeaderNames.HOST, "", "login", HeaderNames.PASSCODE, "customHeaders", "", "(Lorg/hildan/krossbow/websocket/WebSocketConnection;Lorg/hildan/krossbow/stomp/config/StompConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "(Lorg/hildan/krossbow/websocket/WebSocketConnection;Lorg/hildan/krossbow/stomp/config/StompConfig;Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractHost", ImagesContract.URL, "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompClientKt {

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompClientKt$stomp$1, reason: invalid class name */
    /* JADX INFO: compiled from: StompClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompClientKt", f = "StompClient.kt", i = {0, 0, 0, 0, 0, 0}, l = {104}, m = "stomp", n = {"$this$stomp", "config", HeaderNames.HOST, "login", HeaderNames.PASSCODE, "customHeaders"}, nl = {114}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompClientKt.stomp(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompClientKt$stomp$2, reason: invalid class name */
    /* JADX INFO: compiled from: StompClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompClientKt", f = "StompClient.kt", i = {0, 0, 0, 0}, l = {120}, m = "stomp", n = {"$this$stomp", "config", "headers", "stompSession"}, nl = {121}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompClientKt.stomp(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object stomp(WebSocketConnection webSocketConnection, StompConfig stompConfig, String str, String str2, String str3, Map<String, String> map, Continuation<? super StompSession> continuation) throws ConnectionTimeout {
        AnonymousClass1 anonymousClass1;
        StompConfig stompConfig2;
        String str4;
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long connectionTimeoutMillis = stompConfig.getConnectionTimeoutMillis();
            stompConfig2 = stompConfig;
            StompClientKt$stomp$session$1 stompClientKt$stomp$session$1 = new StompClientKt$stomp$session$1(str, str2, str3, stompConfig2, map, webSocketConnection, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(webSocketConnection);
            anonymousClass1.L$1 = stompConfig2;
            anonymousClass1.L$2 = str;
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(map);
            anonymousClass1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(connectionTimeoutMillis, stompClientKt$stomp$session$1, anonymousClass1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) anonymousClass1.L$2;
            StompConfig stompConfig3 = (StompConfig) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            stompConfig2 = stompConfig3;
        }
        StompSession stompSession = (StompSession) objWithTimeoutOrNull;
        if (stompSession != null) {
            return stompSession;
        }
        if (str4 == null) {
            str4 = AbstractJsonLexerKt.NULL;
        }
        throw new ConnectionTimeout(str4, stompConfig2.getConnectionTimeoutMillis());
    }

    public static /* synthetic */ Object stomp$default(WebSocketConnection webSocketConnection, StompConfig stompConfig, String str, String str2, String str3, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = webSocketConnection.getHost();
        }
        String str4 = str;
        String str5 = (i & 4) != 0 ? null : str2;
        String str6 = (i & 8) != 0 ? null : str3;
        if ((i & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        return stomp(webSocketConnection, stompConfig, str4, str5, str6, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object stomp(WebSocketConnection webSocketConnection, StompConfig stompConfig, StompConnectHeaders stompConnectHeaders, Continuation<? super StompSession> continuation) {
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                BaseStompSession baseStompSession = (BaseStompSession) anonymousClass2.L$3;
                ResultKt.throwOnFailure(obj);
                return baseStompSession;
            }
            ResultKt.throwOnFailure(obj);
            BaseStompSession baseStompSession2 = new BaseStompSession(stompConfig, new StompSocket(webSocketConnection, stompConfig, anonymousClass2.getContext()));
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(webSocketConnection);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(stompConfig);
            anonymousClass2.L$2 = stompConnectHeaders;
            anonymousClass2.L$3 = baseStompSession2;
            anonymousClass2.label = 1;
            return baseStompSession2.connect$FrameworkStompClient(stompConnectHeaders, anonymousClass2) == coroutine_suspended ? coroutine_suspended : baseStompSession2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            throw new StompConnectionException(stompConnectHeaders.getHost(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractHost(String str) {
        return StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(str, "://", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null), ServerSentEventKt.COLON, (String) null, 2, (Object) null);
    }
}
