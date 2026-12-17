package org.hildan.krossbow.websocket;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PartialMessageHandlers.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ab\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\bH\u0082\b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"processPartialMessage", "", "T", NotificationCompat.CATEGORY_MESSAGE, "isLast", "", "isBufferEmpty", "appendToBuffer", "Lkotlin/Function1;", "readAndClearBuffer", "Lkotlin/Function0;", "onMessageComplete", "(Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartialMessageHandlersKt {
    private static final <T> void processPartialMessage(T t, boolean z, boolean z2, Function1<? super T, Unit> function1, Function0<? extends T> function0, Function1<? super T, Unit> function2) {
        if (z2 && z) {
            function2.invoke(t);
            return;
        }
        function1.invoke(t);
        if (z) {
            function2.invoke(function0.invoke());
        }
    }
}
