package org.hildan.krossbow.stomp.conversions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.StompSession;

/* JADX INFO: compiled from: StompSessionWithClassToTextConversions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"withTextConversions", "Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;", "Lorg/hildan/krossbow/stomp/StompSession;", "converter", "Lorg/hildan/krossbow/stomp/conversions/TextMessageConverter;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompSessionWithClassToTextConversionsKt {
    public static final StompSessionWithClassConversions withTextConversions(StompSession stompSession, TextMessageConverter converter) {
        Intrinsics.checkNotNullParameter(stompSession, "<this>");
        Intrinsics.checkNotNullParameter(converter, "converter");
        return new StompSessionWithClassToTextConversions(stompSession, converter);
    }
}
