package org.hildan.krossbow.websocket;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WebSocketListenerChannelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "org.hildan.krossbow.websocket.WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1", f = "WebSocketListenerChannelAdapter.kt", i = {0}, l = {32}, m = "invokeSuspend", n = {"it"}, nl = {33}, s = {"L$0"}, v = 2)
final class WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebSocketListenerChannelAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1(WebSocketListenerChannelAdapter webSocketListenerChannelAdapter, Continuation<? super WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1> continuation) {
        super(2, continuation);
        this.this$0 = webSocketListenerChannelAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1 webSocketListenerChannelAdapter$partialBinaryMessageHandler$1 = new WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1(this.this$0, continuation);
        webSocketListenerChannelAdapter$partialBinaryMessageHandler$1.L$0 = obj;
        return webSocketListenerChannelAdapter$partialBinaryMessageHandler$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(byte[] bArr, Continuation<? super Unit> continuation) {
        return ((WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArr = (byte[]) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
            this.label = 1;
            if (this.this$0.frames.send(new WebSocketFrame.Binary(bArr), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
