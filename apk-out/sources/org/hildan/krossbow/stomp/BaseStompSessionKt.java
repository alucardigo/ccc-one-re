package org.hildan.krossbow.stomp;

import java.util.HashMap;
import kotlin.Metadata;
import org.hildan.krossbow.stomp.headers.StompHeadersKt;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;
import org.hildan.krossbow.utils.UtilsKt;

/* JADX INFO: compiled from: BaseStompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"withId", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BaseStompSessionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final StompSubscribeHeaders withId(StompSubscribeHeaders stompSubscribeHeaders) {
        if (((String) stompSubscribeHeaders.get("id")) != null) {
            return stompSubscribeHeaders;
        }
        HashMap map = new HashMap(stompSubscribeHeaders);
        map.put("id", UtilsKt.generateUuid());
        return new StompSubscribeHeaders(StompHeadersKt.asStompHeaders(map));
    }
}
