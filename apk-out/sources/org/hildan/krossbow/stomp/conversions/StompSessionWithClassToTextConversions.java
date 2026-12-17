package org.hildan.krossbow.stomp.conversions;

import androidx.core.app.NotificationCompat;
import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.hildan.krossbow.stomp.StompReceipt;
import org.hildan.krossbow.stomp.StompSession;
import org.hildan.krossbow.stomp.charsets.CharsetsJvmKt;
import org.hildan.krossbow.stomp.charsets.CharsetsKt;
import org.hildan.krossbow.stomp.frame.FrameBody;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;

/* JADX INFO: compiled from: StompSessionWithClassToTextConversions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\r\u001a\u0004\u0018\u00010\u000e\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u0001H\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J4\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u001c\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0015H\u0096@¢\u0006\u0002\u0010\u001fJ6\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000f0\u001c\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0015H\u0096@¢\u0006\u0002\u0010\u001fJ/\u0010!\u001a\u0004\u0018\u0001H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\"\u001a\u00020#2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0015H\u0002¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001aH\u0096A¢\u0006\u0002\u0010(J \u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u001aH\u0096A¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001aH\u0096A¢\u0006\u0002\u0010(J\u0016\u0010-\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001aH\u0096A¢\u0006\u0002\u0010(J\u000e\u0010.\u001a\u00020&H\u0096A¢\u0006\u0002\u0010/J \u00100\u001a\u00020&2\u0006\u0010*\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u001aH\u0096A¢\u0006\u0002\u0010+J\"\u00101\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0018H\u0096A¢\u0006\u0002\u00102J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020#0\u001c2\u0006\u0010\u0011\u001a\u00020\u001dH\u0096A¢\u0006\u0002\u00103R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassToTextConversions;", "Lorg/hildan/krossbow/stomp/StompSession;", "Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;", HeaderNames.SESSION, "converter", "Lorg/hildan/krossbow/stomp/conversions/TextMessageConverter;", "<init>", "(Lorg/hildan/krossbow/stomp/StompSession;Lorg/hildan/krossbow/stomp/conversions/TextMessageConverter;)V", HttpAuthHeader.Parameters.Charset, "Ljava/nio/charset/Charset;", "Lorg/hildan/krossbow/stomp/charsets/Charset;", "sendBinaryFrames", "", "convertAndSend", "Lorg/hildan/krossbow/stomp/StompReceipt;", "T", "", "headers", "Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "body", "bodyType", "Lkotlin/reflect/KClass;", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Ljava/lang/Object;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBody", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "bodyText", "", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "clazz", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeOptional", "convertOrNull", NotificationCompat.CATEGORY_MESSAGE, "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "(Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "abort", "", "transactionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HeaderNames.ACK, "ackId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", "commit", "disconnect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nack", "send", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompSessionWithClassToTextConversions implements StompSession, StompSessionWithClassConversions {
    private final Charset charset;
    private final TextMessageConverter converter;
    private final boolean sendBinaryFrames;
    private final StompSession session;

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: StompSessionWithClassToTextConversions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions", f = "StompSessionWithClassToTextConversions.kt", i = {0, 0}, l = {77}, m = "subscribe", n = {"headers", "clazz"}, nl = {94}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSessionWithClassToTextConversions.this.subscribe(null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribeOptional$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSessionWithClassToTextConversions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions", f = "StompSessionWithClassToTextConversions.kt", i = {0, 0}, l = {83}, m = "subscribeOptional", n = {"headers", "clazz"}, nl = {94}, s = {"L$0", "L$1"}, v = 2)
    static final class C15991<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15991(Continuation<? super C15991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSessionWithClassToTextConversions.this.subscribeOptional(null, null, this);
        }
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object abort(String str, Continuation<? super Unit> continuation) {
        return this.session.abort(str, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object ack(String str, String str2, Continuation<? super Unit> continuation) {
        return this.session.ack(str, str2, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object begin(String str, Continuation<? super Unit> continuation) {
        return this.session.begin(str, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object commit(String str, Continuation<? super Unit> continuation) {
        return this.session.commit(str, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object disconnect(Continuation<? super Unit> continuation) {
        return this.session.disconnect(continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object nack(String str, String str2, Continuation<? super Unit> continuation) {
        return this.session.nack(str, str2, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object send(StompSendHeaders stompSendHeaders, FrameBody frameBody, Continuation<? super StompReceipt> continuation) {
        return this.session.send(stompSendHeaders, frameBody, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object subscribe(StompSubscribeHeaders stompSubscribeHeaders, Continuation<? super Flow<StompFrame.Message>> continuation) {
        return this.session.subscribe(stompSubscribeHeaders, continuation);
    }

    public StompSessionWithClassToTextConversions(StompSession session, TextMessageConverter converter) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.session = session;
        this.converter = converter;
        Charset charsetExtractCharset = CharsetsKt.extractCharset(converter.getMimeType());
        charsetExtractCharset = charsetExtractCharset == null ? Charsets.UTF_8 : charsetExtractCharset;
        this.charset = charsetExtractCharset;
        this.sendBinaryFrames = !Intrinsics.areEqual(charsetExtractCharset, Charsets.UTF_8);
    }

    @Override // org.hildan.krossbow.stomp.conversions.StompSessionWithClassConversions
    public <T> Object convertAndSend(StompSendHeaders stompSendHeaders, T t, KClass<T> kClass, Continuation<? super StompReceipt> continuation) {
        if (stompSendHeaders.getContentType() == null) {
            stompSendHeaders.setContentType(this.converter.getMimeType());
        }
        String strConvertToString = t != null ? this.converter.convertToString(t, kClass) : null;
        return send(stompSendHeaders, strConvertToString != null ? createBody(strConvertToString) : null, continuation);
    }

    private final FrameBody createBody(String bodyText) {
        if (this.sendBinaryFrames) {
            CharsetEncoder charsetEncoderNewEncoder = this.charset.newEncoder();
            Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
            return new FrameBody.Binary(CharsetsJvmKt.encode(charsetEncoderNewEncoder, bodyText));
        }
        return new FrameBody.Text(bodyText);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.conversions.StompSessionWithClassConversions
    public <T> Object subscribe(StompSubscribeHeaders stompSubscribeHeaders, final KClass<T> kClass, Continuation<? super Flow<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objSubscribe = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSubscribe);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(stompSubscribeHeaders);
            anonymousClass1.L$1 = kClass;
            anonymousClass1.label = 1;
            objSubscribe = subscribe(stompSubscribeHeaders, anonymousClass1);
            if (objSubscribe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kClass = (KClass) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objSubscribe);
        }
        final Flow flow = (Flow) objSubscribe;
        return new Flow<T>() { // from class: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribe$$inlined$map$1

            /* JADX INFO: renamed from: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribe$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ KClass $clazz$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ StompSessionWithClassToTextConversions this$0;

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribe$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribe$$inlined$map$1$2", f = "StompSessionWithClassToTextConversions.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, StompSessionWithClassToTextConversions stompSessionWithClassToTextConversions, KClass kClass) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = stompSessionWithClassToTextConversions;
                    this.$clazz$inlined = kClass;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Object objConvertOrNull = this.this$0.convertOrNull((StompFrame.Message) obj, this.$clazz$inlined);
                        if (objConvertOrNull != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(objConvertOrNull, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            throw new IllegalStateException("Empty bodies are not allowed in this subscription, please use subscribeOptional instead".toString());
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this, kClass), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.conversions.StompSessionWithClassConversions
    public <T> Object subscribeOptional(StompSubscribeHeaders stompSubscribeHeaders, final KClass<T> kClass, Continuation<? super Flow<? extends T>> continuation) {
        C15991 c15991;
        if (continuation instanceof C15991) {
            c15991 = (C15991) continuation;
            if ((c15991.label & Integer.MIN_VALUE) != 0) {
                c15991.label -= Integer.MIN_VALUE;
            } else {
                c15991 = new C15991(continuation);
            }
        } else {
            c15991 = new C15991(continuation);
        }
        Object objSubscribe = c15991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15991.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSubscribe);
            c15991.L$0 = SpillingKt.nullOutSpilledVariable(stompSubscribeHeaders);
            c15991.L$1 = kClass;
            c15991.label = 1;
            objSubscribe = subscribe(stompSubscribeHeaders, c15991);
            if (objSubscribe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kClass = (KClass) c15991.L$1;
            ResultKt.throwOnFailure(objSubscribe);
        }
        final Flow flow = (Flow) objSubscribe;
        return new Flow<T>() { // from class: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribeOptional$$inlined$map$1

            /* JADX INFO: renamed from: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribeOptional$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ KClass $clazz$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ StompSessionWithClassToTextConversions this$0;

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribeOptional$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "org.hildan.krossbow.stomp.conversions.StompSessionWithClassToTextConversions$subscribeOptional$$inlined$map$1$2", f = "StompSessionWithClassToTextConversions.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, StompSessionWithClassToTextConversions stompSessionWithClassToTextConversions, KClass kClass) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = stompSessionWithClassToTextConversions;
                    this.$clazz$inlined = kClass;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Object objConvertOrNull = this.this$0.convertOrNull((StompFrame.Message) obj, this.$clazz$inlined);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(objConvertOrNull, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this, kClass), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T convertOrNull(StompFrame.Message msg, KClass<T> clazz) {
        String bodyAsText = msg.getBodyAsText();
        if (bodyAsText.length() == 0) {
            return null;
        }
        return (T) this.converter.convertFromString(bodyAsText, clazz);
    }
}
