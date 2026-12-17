package org.hildan.krossbow.stomp;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.hildan.krossbow.stomp.frame.FrameBody;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;
import org.hildan.krossbow.utils.UtilsKt;

/* JADX INFO: compiled from: StompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\u0007\u001a&\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\t\u001a\u001c\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000b\u001a \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000b\u001a \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\r*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000b\u001a \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\r*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000b\u001aV\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u0012*\u00020\u00022<\u0010\u0013\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0014¢\u0006\u0002\b\u001aH\u0086@¢\u0006\u0002\u0010\u001b\u001a6\u0010\u001c\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001e*\u00020\u0002\"\u0004\b\u0001\u0010\u001d*\u0002H\u001e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u0002H\u001d0\u001fH\u0086H¢\u0006\u0002\u0010 ¨\u0006!"}, d2 = {"sendBinary", "Lorg/hildan/krossbow/stomp/StompReceipt;", "Lorg/hildan/krossbow/stomp/StompSession;", "destination", "", "body", "", "(Lorg/hildan/krossbow/stomp/StompSession;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendText", "(Lorg/hildan/krossbow/stomp/StompSession;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmptyMsg", "(Lorg/hildan/krossbow/stomp/StompSession;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "subscribeText", "subscribeBinary", "withTransaction", "T", "block", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "transactionId", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lorg/hildan/krossbow/stomp/StompSession;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "use", "R", "S", "Lkotlin/Function1;", "(Lorg/hildan/krossbow/stomp/StompSession;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompSessionKt {

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$subscribeBinary$1, reason: invalid class name */
    /* JADX INFO: compiled from: StompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSessionKt", f = "StompSession.kt", i = {0, 0}, l = {254}, m = "subscribeBinary", n = {"$this$subscribeBinary", "destination"}, nl = {292}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return StompSessionKt.subscribeBinary(null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$subscribeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSessionKt", f = "StompSession.kt", i = {0, 0}, l = {241}, m = "subscribeText", n = {"$this$subscribeText", "destination"}, nl = {292}, s = {"L$0", "L$1"}, v = 2)
    static final class C15921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15921(Continuation<? super C15921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSessionKt.subscribeText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$use$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSessionKt", f = "StompSession.kt", i = {0, 0, 0, 1, 1, 1}, l = {288, 288}, m = "use", n = {"$this$use", "block", "$i$f$use", "$this$use", "block", "$i$f$use"}, nl = {286, -1}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 2)
    static final class C15931<S extends StompSession, R> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15931(Continuation<? super C15931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSessionKt.use(null, null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$withTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSessionKt", f = "StompSession.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {269, 271, 272, 275}, m = "withTransaction", n = {"$this$withTransaction", "block", "transactionId", "$this$withTransaction", "block", "transactionId", "$this$withTransaction", "block", "transactionId", "result", "$this$withTransaction", "block", "transactionId", "e"}, nl = {270, 272, 273, 276}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C15941<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15941(Continuation<? super C15941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompSessionKt.withTransaction(null, null, this);
        }
    }

    public static final Object sendBinary(StompSession stompSession, String str, byte[] bArr, Continuation<? super StompReceipt> continuation) {
        return stompSession.send(new StompSendHeaders(str, null, null, null, 14, null), bArr != null ? new FrameBody.Binary(bArr) : null, continuation);
    }

    public static final Object sendText(StompSession stompSession, String str, String str2, Continuation<? super StompReceipt> continuation) {
        return stompSession.send(new StompSendHeaders(str, null, null, null, 14, null), str2 != null ? new FrameBody.Text(str2) : null, continuation);
    }

    public static final Object sendEmptyMsg(StompSession stompSession, String str, Continuation<? super StompReceipt> continuation) {
        return stompSession.send(new StompSendHeaders(str, null, null, null, 14, null), null, continuation);
    }

    public static final Object subscribe(StompSession stompSession, String str, Continuation<? super Flow<StompFrame.Message>> continuation) {
        return stompSession.subscribe(new StompSubscribeHeaders(str, null, null, null, null, 30, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object subscribeText(StompSession stompSession, String str, Continuation<? super Flow<String>> continuation) {
        C15921 c15921;
        if (continuation instanceof C15921) {
            c15921 = (C15921) continuation;
            if ((c15921.label & Integer.MIN_VALUE) != 0) {
                c15921.label -= Integer.MIN_VALUE;
            } else {
                c15921 = new C15921(continuation);
            }
        } else {
            c15921 = new C15921(continuation);
        }
        Object objSubscribe = c15921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15921.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSubscribe);
            c15921.L$0 = SpillingKt.nullOutSpilledVariable(stompSession);
            c15921.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c15921.label = 1;
            objSubscribe = subscribe(stompSession, str, c15921);
            if (objSubscribe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSubscribe);
        }
        final Flow flow = (Flow) objSubscribe;
        return new Flow<String>() { // from class: org.hildan.krossbow.stomp.StompSessionKt$subscribeText$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$subscribeText$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$subscribeText$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSessionKt$subscribeText$$inlined$map$1$2", f = "StompSession.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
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
                        String bodyAsText = ((StompFrame.Message) obj).getBodyAsText();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(bodyAsText, anonymousClass1) == coroutine_suspended) {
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
        };
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object subscribeBinary(StompSession stompSession, String str, Continuation<? super Flow<byte[]>> continuation) {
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
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(stompSession);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objSubscribe = subscribe(stompSession, str, anonymousClass1);
            if (objSubscribe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSubscribe);
        }
        final Flow flow = (Flow) objSubscribe;
        return new Flow<byte[]>() { // from class: org.hildan.krossbow.stomp.StompSessionKt$subscribeBinary$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super byte[]> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$subscribeBinary$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.StompSessionKt$subscribeBinary$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "org.hildan.krossbow.stomp.StompSessionKt$subscribeBinary$$inlined$map$1$2", f = "StompSession.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    byte[] bytes;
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
                        FrameBody body = ((StompFrame.Message) obj).getBody();
                        if (body == null || (bytes = body.getBytes()) == null) {
                            bytes = new byte[0];
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(bytes, anonymousClass1) == coroutine_suspended) {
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
        };
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object withTransaction(StompSession stompSession, Function3<? super StompSession, ? super String, ? super Continuation<? super T>, ? extends Object> function3, Continuation<? super T> continuation) throws Exception {
        C15941 c15941;
        String strGenerateUuid;
        StompSession stompSession2;
        Exception e;
        Function3<? super StompSession, ? super String, ? super Continuation<? super T>, ? extends Object> function4;
        String str;
        if (continuation instanceof C15941) {
            c15941 = (C15941) continuation;
            if ((c15941.label & Integer.MIN_VALUE) != 0) {
                c15941.label -= Integer.MIN_VALUE;
            } else {
                c15941 = new C15941(continuation);
            }
        } else {
            c15941 = new C15941(continuation);
        }
        Object obj = c15941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15941.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                strGenerateUuid = UtilsKt.generateUuid();
                c15941.L$0 = stompSession;
                c15941.L$1 = function3;
                c15941.L$2 = strGenerateUuid;
                c15941.label = 1;
                if (stompSession.begin(strGenerateUuid, c15941) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                String str2 = (String) c15941.L$2;
                function3 = (Function3) c15941.L$1;
                StompSession stompSession3 = (StompSession) c15941.L$0;
                ResultKt.throwOnFailure(obj);
                strGenerateUuid = str2;
                stompSession = stompSession3;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Exception exc = (Exception) c15941.L$3;
                        ResultKt.throwOnFailure(obj);
                        throw exc;
                    }
                    Object obj2 = c15941.L$3;
                    str = (String) c15941.L$2;
                    function4 = (Function3) c15941.L$1;
                    stompSession2 = (StompSession) c15941.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        return obj2;
                    } catch (Exception e2) {
                        e = e2;
                        c15941.L$0 = SpillingKt.nullOutSpilledVariable(stompSession2);
                        c15941.L$1 = SpillingKt.nullOutSpilledVariable(function4);
                        c15941.L$2 = SpillingKt.nullOutSpilledVariable(str);
                        c15941.L$3 = e;
                        c15941.label = 4;
                        if (stompSession2.abort(str, c15941) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw e;
                    }
                }
                str = (String) c15941.L$2;
                function4 = (Function3) c15941.L$1;
                stompSession = (StompSession) c15941.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    c15941.L$0 = stompSession;
                    c15941.L$1 = SpillingKt.nullOutSpilledVariable(function4);
                    c15941.L$2 = str;
                    c15941.L$3 = obj;
                    c15941.label = 3;
                    if (stompSession.commit(str, c15941) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return obj;
                } catch (Exception e3) {
                    stompSession2 = stompSession;
                    e = e3;
                    c15941.L$0 = SpillingKt.nullOutSpilledVariable(stompSession2);
                    c15941.L$1 = SpillingKt.nullOutSpilledVariable(function4);
                    c15941.L$2 = SpillingKt.nullOutSpilledVariable(str);
                    c15941.L$3 = e;
                    c15941.label = 4;
                    if (stompSession2.abort(str, c15941) == coroutine_suspended) {
                        throw e;
                    }
                }
            }
            TransactionStompSession transactionStompSession = new TransactionStompSession(stompSession, strGenerateUuid);
            c15941.L$0 = stompSession;
            c15941.L$1 = SpillingKt.nullOutSpilledVariable(function3);
            c15941.L$2 = strGenerateUuid;
            c15941.label = 2;
            Object objInvoke = function3.invoke(transactionStompSession, strGenerateUuid, c15941);
            if (objInvoke != coroutine_suspended) {
                function4 = function3;
                str = strGenerateUuid;
                obj = objInvoke;
                c15941.L$0 = stompSession;
                c15941.L$1 = SpillingKt.nullOutSpilledVariable(function4);
                c15941.L$2 = str;
                c15941.L$3 = obj;
                c15941.label = 3;
                if (stompSession.commit(str, c15941) != coroutine_suspended) {
                    return obj;
                }
            }
        } catch (Exception e4) {
            stompSession2 = stompSession;
            e = e4;
            function4 = function3;
            str = strGenerateUuid;
            c15941.L$0 = SpillingKt.nullOutSpilledVariable(stompSession2);
            c15941.L$1 = SpillingKt.nullOutSpilledVariable(function4);
            c15941.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c15941.L$3 = e;
            c15941.label = 4;
            if (stompSession2.abort(str, c15941) == coroutine_suspended) {
                throw e;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <S extends StompSession, R> Object use(S s, Function1<? super S, ? extends R> function1, Continuation<? super R> continuation) throws Throwable {
        C15931 c15931;
        if (continuation instanceof C15931) {
            c15931 = (C15931) continuation;
            if ((c15931.label & Integer.MIN_VALUE) != 0) {
                c15931.label -= Integer.MIN_VALUE;
            } else {
                c15931 = new C15931(continuation);
            }
        } else {
            c15931 = new C15931(continuation);
        }
        Object obj = c15931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15931.label;
        if (i != 0) {
            if (i == 1) {
                int i2 = c15931.I$0;
                Object obj2 = c15931.L$2;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c15931.I$0;
            Throwable th = (Throwable) c15931.L$2;
            ResultKt.throwOnFailure(obj);
            throw th;
        }
        ResultKt.throwOnFailure(obj);
        try {
            R rInvoke = function1.invoke(s);
            c15931.L$0 = SpillingKt.nullOutSpilledVariable(s);
            c15931.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            c15931.L$2 = rInvoke;
            c15931.I$0 = 0;
            c15931.label = 1;
            if (s.disconnect(c15931) != coroutine_suspended) {
                return rInvoke;
            }
        } catch (Throwable th2) {
            c15931.L$0 = SpillingKt.nullOutSpilledVariable(s);
            c15931.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            c15931.L$2 = th2;
            c15931.I$0 = 0;
            c15931.label = 2;
            if (s.disconnect(c15931) != coroutine_suspended) {
                throw th2;
            }
        }
        return coroutine_suspended;
    }

    private static final <S extends StompSession, R> Object use$$forInline(S s, Function1<? super S, ? extends R> function1, Continuation<? super R> continuation) {
        try {
            return function1.invoke(s);
        } finally {
            s.disconnect(continuation);
        }
    }
}
