package org.hildan.krossbow.websocket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PartialMessageHandlers.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B+\u0012\"\u0010\u0002\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R,\u0010\u0002\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0012\u0010\n\u001a\u00060\u000bj\u0002`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/websocket/PartialTextMessageHandler;", "", "onMessageComplete", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "textBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "processMessage", "text", "isLast", "", "(Ljava/lang/CharSequence;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartialTextMessageHandler {
    private final Function2<CharSequence, Continuation<? super Unit>, Object> onMessageComplete;
    private final StringBuilder textBuilder;

    /* JADX WARN: Multi-variable type inference failed */
    public PartialTextMessageHandler(Function2<? super CharSequence, ? super Continuation<? super Unit>, ? extends Object> onMessageComplete) {
        Intrinsics.checkNotNullParameter(onMessageComplete, "onMessageComplete");
        this.onMessageComplete = onMessageComplete;
        this.textBuilder = new StringBuilder();
    }

    public static /* synthetic */ Object processMessage$default(PartialTextMessageHandler partialTextMessageHandler, CharSequence charSequence, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return partialTextMessageHandler.processMessage(charSequence, z, continuation);
    }

    public final Object processMessage(CharSequence charSequence, boolean z, Continuation<? super Unit> continuation) {
        if (!(this.textBuilder.length() == 0) || !z) {
            this.textBuilder.append(charSequence);
            if (z) {
                String string = this.textBuilder.toString();
                StringsKt.clear(this.textBuilder);
                Intrinsics.checkNotNullExpressionValue(string, "also(...)");
                Object objInvoke = this.onMessageComplete.invoke(string, continuation);
                if (objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objInvoke;
                }
            }
        } else {
            Object objInvoke2 = this.onMessageComplete.invoke(charSequence, continuation);
            if (objInvoke2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objInvoke2;
            }
        }
        return Unit.INSTANCE;
    }
}
