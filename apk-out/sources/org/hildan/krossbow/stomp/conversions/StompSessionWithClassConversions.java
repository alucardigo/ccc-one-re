package org.hildan.krossbow.stomp.conversions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;
import org.hildan.krossbow.stomp.StompReceipt;
import org.hildan.krossbow.stomp.StompSession;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;

/* JADX INFO: compiled from: StompSessionWithClassConversions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u0004\u0018\u00010\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u0001H\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH¦@¢\u0006\u0002\u0010\u000bJ4\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00040\r\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH¦@¢\u0006\u0002\u0010\u0010J6\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00040\r\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;", "Lorg/hildan/krossbow/stomp/StompSession;", "convertAndSend", "Lorg/hildan/krossbow/stomp/StompReceipt;", "T", "", "headers", "Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "body", "bodyType", "Lkotlin/reflect/KClass;", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Ljava/lang/Object;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "clazz", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeOptional", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StompSessionWithClassConversions extends StompSession {
    <T> Object convertAndSend(StompSendHeaders stompSendHeaders, T t, KClass<T> kClass, Continuation<? super StompReceipt> continuation);

    <T> Object subscribe(StompSubscribeHeaders stompSubscribeHeaders, KClass<T> kClass, Continuation<? super Flow<? extends T>> continuation);

    <T> Object subscribeOptional(StompSubscribeHeaders stompSubscribeHeaders, KClass<T> kClass, Continuation<? super Flow<? extends T>> continuation);

    /* JADX INFO: compiled from: StompSessionWithClassConversions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object convertAndSend$default(StompSessionWithClassConversions stompSessionWithClassConversions, StompSendHeaders stompSendHeaders, Object obj, KClass kClass, Continuation continuation, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertAndSend");
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return stompSessionWithClassConversions.convertAndSend(stompSendHeaders, obj, kClass, continuation);
    }
}
