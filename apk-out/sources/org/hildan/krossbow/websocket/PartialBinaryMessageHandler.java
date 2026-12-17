package org.hildan.krossbow.websocket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* JADX INFO: compiled from: PartialMessageHandlers.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\"\u0010\u0002\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0006R,\u0010\u0002\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/websocket/PartialBinaryMessageHandler;", "", "onMessageComplete", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "buffer", "Lokio/Buffer;", "processMessage", "bytes", "isLast", "", "([BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartialBinaryMessageHandler {
    private final Buffer buffer;
    private final Function2<byte[], Continuation<? super Unit>, Object> onMessageComplete;

    /* JADX WARN: Multi-variable type inference failed */
    public PartialBinaryMessageHandler(Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> onMessageComplete) {
        Intrinsics.checkNotNullParameter(onMessageComplete, "onMessageComplete");
        this.onMessageComplete = onMessageComplete;
        this.buffer = new Buffer();
    }

    public static /* synthetic */ Object processMessage$default(PartialBinaryMessageHandler partialBinaryMessageHandler, byte[] bArr, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return partialBinaryMessageHandler.processMessage(bArr, z, continuation);
    }

    public final Object processMessage(byte[] bArr, boolean z, Continuation<? super Unit> continuation) {
        if (!this.buffer.exhausted() || !z) {
            this.buffer.write(bArr);
            if (z) {
                Object objInvoke = this.onMessageComplete.invoke(this.buffer.readByteArray(), continuation);
                if (objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objInvoke;
                }
            }
        } else {
            Object objInvoke2 = this.onMessageComplete.invoke(bArr, continuation);
            if (objInvoke2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objInvoke2;
            }
        }
        return Unit.INSTANCE;
    }

    public final void close() {
        this.buffer.close();
    }
}
