package org.hildan.krossbow.stomp.instrumentation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.websocket.WebSocketFrame;

/* JADX INFO: compiled from: KrossbowInstrumentation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0011\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0001H\u0096\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentationChain;", "Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentation;", "instrumentations", "", "<init>", "(Ljava/util/List;)V", "onWebSocketFrameReceived", "", TypedValues.AttributesType.S_FRAME, "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "(Lorg/hildan/krossbow/websocket/WebSocketFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFrameDecoded", "originalFrame", "decodedFrame", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "(Lorg/hildan/krossbow/websocket/WebSocketFrame;Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStompFrameSent", "(Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWebSocketClosed", "cause", "", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWebSocketClientError", "exception", "plus", "instrumentation", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class KrossbowInstrumentationChain implements KrossbowInstrumentation {
    private final List<KrossbowInstrumentation> instrumentations;

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain$onFrameDecoded$1, reason: invalid class name */
    /* JADX INFO: compiled from: KrossbowInstrumentation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain", f = "KrossbowInstrumentation.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {65}, m = "onFrameDecoded", n = {"originalFrame", "decodedFrame", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-KrossbowInstrumentationChain$onFrameDecoded$2"}, nl = {85}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return KrossbowInstrumentationChain.this.onFrameDecoded(null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain$onStompFrameSent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KrossbowInstrumentation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain", f = "KrossbowInstrumentation.kt", i = {0, 0, 0, 0, 0, 0}, l = {69}, m = "onStompFrameSent", n = {TypedValues.AttributesType.S_FRAME, "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-KrossbowInstrumentationChain$onStompFrameSent$2"}, nl = {85}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C16011 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16011(Continuation<? super C16011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KrossbowInstrumentationChain.this.onStompFrameSent(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain$onWebSocketClientError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KrossbowInstrumentation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain", f = "KrossbowInstrumentation.kt", i = {0, 0, 0, 0, 0, 0}, l = {77}, m = "onWebSocketClientError", n = {"exception", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-KrossbowInstrumentationChain$onWebSocketClientError$2"}, nl = {85}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C16021 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16021(Continuation<? super C16021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KrossbowInstrumentationChain.this.onWebSocketClientError(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain$onWebSocketClosed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KrossbowInstrumentation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain", f = "KrossbowInstrumentation.kt", i = {0, 0, 0, 0, 0, 0}, l = {73}, m = "onWebSocketClosed", n = {"cause", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-KrossbowInstrumentationChain$onWebSocketClosed$2"}, nl = {85}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C16031 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16031(Continuation<? super C16031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KrossbowInstrumentationChain.this.onWebSocketClosed(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain$onWebSocketFrameReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KrossbowInstrumentation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentationChain", f = "KrossbowInstrumentation.kt", i = {0, 0, 0, 0, 0, 0}, l = {61}, m = "onWebSocketFrameReceived", n = {TypedValues.AttributesType.S_FRAME, "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-KrossbowInstrumentationChain$onWebSocketFrameReceived$2"}, nl = {85}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C16041 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16041(Continuation<? super C16041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KrossbowInstrumentationChain.this.onWebSocketFrameReceived(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KrossbowInstrumentationChain(List<? extends KrossbowInstrumentation> instrumentations) {
        Intrinsics.checkNotNullParameter(instrumentations, "instrumentations");
        this.instrumentations = instrumentations;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
    public Object onWebSocketFrameReceived(WebSocketFrame webSocketFrame, Continuation<? super Unit> continuation) {
        C16041 c16041;
        WebSocketFrame webSocketFrame2;
        Iterator it;
        Iterable iterable;
        int i;
        if (continuation instanceof C16041) {
            c16041 = (C16041) continuation;
            if ((c16041.label & Integer.MIN_VALUE) != 0) {
                c16041.label -= Integer.MIN_VALUE;
            } else {
                c16041 = new C16041(continuation);
            }
        } else {
            c16041 = new C16041(continuation);
        }
        Object obj = c16041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<KrossbowInstrumentation> list = this.instrumentations;
            webSocketFrame2 = webSocketFrame;
            it = list.iterator();
            iterable = list;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c16041.I$1;
            i = c16041.I$0;
            Object obj2 = c16041.L$3;
            it = (Iterator) c16041.L$2;
            iterable = (Iterable) c16041.L$1;
            WebSocketFrame webSocketFrame3 = (WebSocketFrame) c16041.L$0;
            ResultKt.throwOnFailure(obj);
            webSocketFrame2 = webSocketFrame3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            KrossbowInstrumentation krossbowInstrumentation = (KrossbowInstrumentation) next;
            c16041.L$0 = webSocketFrame2;
            c16041.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
            c16041.L$2 = it;
            c16041.L$3 = SpillingKt.nullOutSpilledVariable(next);
            c16041.L$4 = SpillingKt.nullOutSpilledVariable(krossbowInstrumentation);
            c16041.I$0 = i;
            c16041.I$1 = 0;
            c16041.label = 1;
            if (krossbowInstrumentation.onWebSocketFrameReceived(webSocketFrame2, c16041) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
    public Object onFrameDecoded(WebSocketFrame webSocketFrame, StompFrame stompFrame, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        WebSocketFrame webSocketFrame2;
        Iterator it;
        StompFrame stompFrame2;
        Iterable iterable;
        int i;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<KrossbowInstrumentation> list = this.instrumentations;
            webSocketFrame2 = webSocketFrame;
            it = list.iterator();
            stompFrame2 = stompFrame;
            iterable = list;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            Object obj2 = anonymousClass1.L$4;
            it = (Iterator) anonymousClass1.L$3;
            Iterable iterable2 = (Iterable) anonymousClass1.L$2;
            StompFrame stompFrame3 = (StompFrame) anonymousClass1.L$1;
            WebSocketFrame webSocketFrame3 = (WebSocketFrame) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            stompFrame2 = stompFrame3;
            iterable = iterable2;
            webSocketFrame2 = webSocketFrame3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            KrossbowInstrumentation krossbowInstrumentation = (KrossbowInstrumentation) next;
            anonymousClass1.L$0 = webSocketFrame2;
            anonymousClass1.L$1 = stompFrame2;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(iterable);
            anonymousClass1.L$3 = it;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(next);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(krossbowInstrumentation);
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = 0;
            anonymousClass1.label = 1;
            if (krossbowInstrumentation.onFrameDecoded(webSocketFrame2, stompFrame2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
    public Object onStompFrameSent(StompFrame stompFrame, Continuation<? super Unit> continuation) {
        C16011 c16011;
        StompFrame stompFrame2;
        Iterator it;
        Iterable iterable;
        int i;
        if (continuation instanceof C16011) {
            c16011 = (C16011) continuation;
            if ((c16011.label & Integer.MIN_VALUE) != 0) {
                c16011.label -= Integer.MIN_VALUE;
            } else {
                c16011 = new C16011(continuation);
            }
        } else {
            c16011 = new C16011(continuation);
        }
        Object obj = c16011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16011.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<KrossbowInstrumentation> list = this.instrumentations;
            stompFrame2 = stompFrame;
            it = list.iterator();
            iterable = list;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c16011.I$1;
            i = c16011.I$0;
            Object obj2 = c16011.L$3;
            it = (Iterator) c16011.L$2;
            iterable = (Iterable) c16011.L$1;
            StompFrame stompFrame3 = (StompFrame) c16011.L$0;
            ResultKt.throwOnFailure(obj);
            stompFrame2 = stompFrame3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            KrossbowInstrumentation krossbowInstrumentation = (KrossbowInstrumentation) next;
            c16011.L$0 = stompFrame2;
            c16011.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
            c16011.L$2 = it;
            c16011.L$3 = SpillingKt.nullOutSpilledVariable(next);
            c16011.L$4 = SpillingKt.nullOutSpilledVariable(krossbowInstrumentation);
            c16011.I$0 = i;
            c16011.I$1 = 0;
            c16011.label = 1;
            if (krossbowInstrumentation.onStompFrameSent(stompFrame2, c16011) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
    public Object onWebSocketClosed(Throwable th, Continuation<? super Unit> continuation) {
        C16031 c16031;
        Throwable th2;
        Iterator it;
        Iterable iterable;
        int i;
        if (continuation instanceof C16031) {
            c16031 = (C16031) continuation;
            if ((c16031.label & Integer.MIN_VALUE) != 0) {
                c16031.label -= Integer.MIN_VALUE;
            } else {
                c16031 = new C16031(continuation);
            }
        } else {
            c16031 = new C16031(continuation);
        }
        Object obj = c16031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16031.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<KrossbowInstrumentation> list = this.instrumentations;
            th2 = th;
            it = list.iterator();
            iterable = list;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c16031.I$1;
            i = c16031.I$0;
            Object obj2 = c16031.L$3;
            it = (Iterator) c16031.L$2;
            iterable = (Iterable) c16031.L$1;
            Throwable th3 = (Throwable) c16031.L$0;
            ResultKt.throwOnFailure(obj);
            th2 = th3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            KrossbowInstrumentation krossbowInstrumentation = (KrossbowInstrumentation) next;
            c16031.L$0 = th2;
            c16031.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
            c16031.L$2 = it;
            c16031.L$3 = SpillingKt.nullOutSpilledVariable(next);
            c16031.L$4 = SpillingKt.nullOutSpilledVariable(krossbowInstrumentation);
            c16031.I$0 = i;
            c16031.I$1 = 0;
            c16031.label = 1;
            if (krossbowInstrumentation.onWebSocketClosed(th2, c16031) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
    public Object onWebSocketClientError(Throwable th, Continuation<? super Unit> continuation) {
        C16021 c16021;
        Throwable th2;
        Iterator it;
        Iterable iterable;
        int i;
        if (continuation instanceof C16021) {
            c16021 = (C16021) continuation;
            if ((c16021.label & Integer.MIN_VALUE) != 0) {
                c16021.label -= Integer.MIN_VALUE;
            } else {
                c16021 = new C16021(continuation);
            }
        } else {
            c16021 = new C16021(continuation);
        }
        Object obj = c16021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<KrossbowInstrumentation> list = this.instrumentations;
            th2 = th;
            it = list.iterator();
            iterable = list;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c16021.I$1;
            i = c16021.I$0;
            Object obj2 = c16021.L$3;
            it = (Iterator) c16021.L$2;
            iterable = (Iterable) c16021.L$1;
            Throwable th3 = (Throwable) c16021.L$0;
            ResultKt.throwOnFailure(obj);
            th2 = th3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            KrossbowInstrumentation krossbowInstrumentation = (KrossbowInstrumentation) next;
            c16021.L$0 = th2;
            c16021.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
            c16021.L$2 = it;
            c16021.L$3 = SpillingKt.nullOutSpilledVariable(next);
            c16021.L$4 = SpillingKt.nullOutSpilledVariable(krossbowInstrumentation);
            c16021.I$0 = i;
            c16021.I$1 = 0;
            c16021.label = 1;
            if (krossbowInstrumentation.onWebSocketClientError(th2, c16021) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
    public KrossbowInstrumentation plus(KrossbowInstrumentation instrumentation) {
        Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
        return new KrossbowInstrumentationChain(CollectionsKt.plus((Collection<? extends KrossbowInstrumentation>) this.instrumentations, instrumentation));
    }
}
