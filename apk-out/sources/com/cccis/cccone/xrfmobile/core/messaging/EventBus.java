package com.cccis.cccone.xrfmobile.core.messaging;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: EventBus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001J \u0010\u0011\u001a\u00020\u000e\"\b\b\u0000\u0010\u0012*\u00020\u00012\u0006\u0010\u0013\u001a\u0002H\u0012H\u0086@¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u000e\"\b\b\u0000\u0010\u0012*\u00020\u00012\u0006\u0010\u0013\u001a\u0002H\u0012¢\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00120\f\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0019J>\u0010\u0017\u001a\u00020\u000e\"\b\b\u0000\u0010\u0012*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00192\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001cJ,\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u00070\u001e\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0019H\u0002J\u001a\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0\u001e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002R>\u0010\u0004\u001a2\u0012\u0004\u0012\u00020\u0001\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0005j\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "", "<init>", "()V", "subscriptions", "Ljava/util/HashMap;", "", "Lcom/cccis/cccone/xrfmobile/core/messaging/SubscriptionInfo;", "Lkotlin/collections/HashMap;", "eventChannel", "Lkotlinx/coroutines/channels/Channel;", "eventFlow", "Lkotlinx/coroutines/flow/Flow;", "register", "", "instance", "unregister", "publishAsync", "T", "message", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "(Ljava/lang/Object;)V", "subscribe", "messageType", "Lkotlin/reflect/KClass;", "subscriber", "callback", "Lkotlin/Function1;", "findSubscribers", "", "getSubscriptionMethods", "Lkotlin/reflect/KFunction;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EventBus {
    private final HashMap<Object, List<SubscriptionInfo<?>>> subscriptions = new HashMap<>();
    private final Channel<Object> eventChannel = ChannelKt.Channel$default(0, null, null, 7, null);
    private final Flow<Object> eventFlow = FlowKt.channelFlow(new EventBus$eventFlow$1(this, null));

    public final void register(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.subscriptions.put(instance, new ArrayList());
    }

    public final void unregister(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.subscriptions.remove(instance);
    }

    public final <T> Object publishAsync(T t, Continuation<? super Unit> continuation) {
        Object objSend = this.eventChannel.send(t, continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    public final <T> void publish(T message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<T> it = findSubscribers(Reflection.getOrCreateKotlinClass(message.getClass())).iterator();
        while (it.hasNext()) {
            Function1<Object, Unit> callback = ((SubscriptionInfo) it.next()).getCallback();
            if (callback != null) {
                callback.invoke(message);
            }
        }
    }

    public final <T> Flow<T> subscribe(final KClass<T> messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        final Flow<Object> flow = this.eventFlow;
        return (Flow) new Flow<Object>() { // from class: com.cccis.cccone.xrfmobile.core.messaging.EventBus$subscribe$$inlined$filter$1

            /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.core.messaging.EventBus$subscribe$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ KClass $messageType$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.core.messaging.EventBus$subscribe$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.cccis.cccone.xrfmobile.core.messaging.EventBus$subscribe$$inlined$filter$1$2", f = "EventBus.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {220}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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

                public AnonymousClass2(FlowCollector flowCollector, KClass kClass) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$messageType$inlined = kClass;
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
                        if (this.$messageType$inlined.isInstance(obj)) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, messageType), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public static /* synthetic */ void subscribe$default(EventBus eventBus, Object obj, KClass kClass, Function1 function1, int i, Object obj2) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        eventBus.subscribe(obj, kClass, function1);
    }

    public final <T> void subscribe(Object subscriber, KClass<T> messageType, final Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        if (this.subscriptions.get(subscriber) == null) {
            throw new CCCException("Subscriber is not registered with this EventBus.", null, 2, null);
        }
        List<SubscriptionInfo<?>> list = this.subscriptions.get(subscriber);
        Intrinsics.checkNotNull(list);
        list.add(new SubscriptionInfo<>(null, messageType, new Function1() { // from class: com.cccis.cccone.xrfmobile.core.messaging.EventBus$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventBus.subscribe$lambda$1(callback, obj);
            }
        }, 1, null));
    }

    static final Unit subscribe$lambda$1(Function1 function1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    private final <T> List<SubscriptionInfo<T>> findSubscribers(KClass<T> messageType) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Object, List<SubscriptionInfo<?>>>> it = this.subscriptions.entrySet().iterator();
        while (it.hasNext()) {
            List<SubscriptionInfo<?>> value = it.next().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (T t : value) {
                if (Intrinsics.areEqual(((SubscriptionInfo) t).getMessageType(), messageType)) {
                    arrayList2.add(t);
                }
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    private final List<KFunction<?>> getSubscriptionMethods(Object instance) {
        return CollectionsKt.emptyList();
    }
}
