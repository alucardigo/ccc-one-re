package org.hildan.krossbow.stomp.headers;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.hildan.krossbow.stomp.config.HeartBeat;

/* JADX INFO: compiled from: StompHeaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0000\u001aS\u0010\u0004\u001a\u00020\u00012.\u0010\u0005\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00070\u0006\"\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u0000¢\u0006\u0002\u0010\n\u001a\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\fH\u0002\u001a\u0010\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fH\u0002\u001a\f\u0010\u0010\u001a\u00020\u000f*\u00020\u0003H\u0002\u001a\f\u0010\u0011\u001a\u00020\u0003*\u00020\u000fH\u0002¨\u0006\u0012"}, d2 = {"asStompHeaders", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "", "", "headersOf", "pairs", "", "Lkotlin/Pair;", "customHeaders", "", "([Lkotlin/Pair;Ljava/util/Map;)Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "acceptVersionHeader", "Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "", "heartBeatHeader", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "toHeartBeat", "formatAsHeaderValue", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompHeadersKt {
    public static final StompHeaders asStompHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return new SimpleStompHeaders(map);
    }

    public static /* synthetic */ StompHeaders headersOf$default(Pair[] pairArr, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return headersOf(pairArr, map);
    }

    public static final StompHeaders headersOf(Pair<String, String>[] pairs, Map<String, String> customHeaders) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Intrinsics.checkNotNullParameter(customHeaders, "customHeaders");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair<String, String> pair : pairs) {
            String strComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            if (strComponent2 != null) {
                linkedHashMap.put(strComponent1, strComponent2);
            }
        }
        linkedHashMap.putAll(customHeaders);
        return asStompHeaders(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HeartBeat toHeartBeat(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        return new HeartBeat(Integer.parseInt((String) listSplit$default.get(0)), Integer.parseInt((String) listSplit$default.get(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatAsHeaderValue(HeartBeat heartBeat) {
        return heartBeat.getMinSendPeriodMillis() + "," + heartBeat.getExpectedPeriodMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HeaderDelegate<List<String>> acceptVersionHeader() {
        return new HeaderDelegate<>(HeaderNames.ACCEPT_VERSION, new Function2<String, String, List<? extends String>>() { // from class: org.hildan.krossbow.stomp.headers.StompHeadersKt$acceptVersionHeader$$inlined$header$1
            @Override // kotlin.jvm.functions.Function2
            public final List<? extends String> invoke(String str, String key) {
                List<? extends String> listSplit$default;
                Intrinsics.checkNotNullParameter(key, "key");
                if (str != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null)) != null) {
                    return listSplit$default;
                }
                throw new IllegalStateException("missing required header '" + key + "'");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HeaderDelegate<HeartBeat> heartBeatHeader() {
        final Object obj = null;
        return new HeaderDelegate<>(HeaderNames.HEART_BEAT, new Function2<String, String, HeartBeat>() { // from class: org.hildan.krossbow.stomp.headers.StompHeadersKt$heartBeatHeader$$inlined$optionalHeader$1
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.hildan.krossbow.stomp.config.HeartBeat] */
            @Override // kotlin.jvm.functions.Function2
            public final HeartBeat invoke(String str, String str2) {
                HeartBeat heartBeat;
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                return (str == null || (heartBeat = StompHeadersKt.toHeartBeat(str)) == null) ? obj : heartBeat;
            }
        });
    }
}
