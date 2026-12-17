package org.hildan.krossbow.stomp.conversions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;
import org.hildan.krossbow.stomp.StompReceipt;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;

/* JADX INFO: compiled from: StompSessionWithClassConversions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a@\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u0001H\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086@¢\u0006\u0002\u0010\n\u001a2\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u0001H\u0002H\u0086H¢\u0006\u0002\u0010\u000b\u001a8\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\r\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086@¢\u0006\u0002\u0010\u000f\u001a:\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\r\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086@¢\u0006\u0002\u0010\u000f\u001a,\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\r\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086H¢\u0006\u0002\u0010\u0011\u001a.\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\r\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086H¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"convertAndSend", "Lorg/hildan/krossbow/stomp/StompReceipt;", "T", "", "Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;", "destination", "", "body", "bodyType", "Lkotlin/reflect/KClass;", "(Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;Ljava/lang/String;Ljava/lang/Object;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "clazz", "(Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;Ljava/lang/String;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeOptional", "(Lorg/hildan/krossbow/stomp/conversions/StompSessionWithClassConversions;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StompSessionWithClassConversionsKt {
    public static /* synthetic */ Object convertAndSend$default(StompSessionWithClassConversions stompSessionWithClassConversions, String str, Object obj, KClass kClass, Continuation continuation, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return convertAndSend(stompSessionWithClassConversions, str, obj, kClass, continuation);
    }

    public static final <T> Object convertAndSend(StompSessionWithClassConversions stompSessionWithClassConversions, String str, T t, KClass<T> kClass, Continuation<? super StompReceipt> continuation) {
        return stompSessionWithClassConversions.convertAndSend(new StompSendHeaders(str, null, null, null, 14, null), t, kClass, continuation);
    }

    public static final /* synthetic */ <T> Object convertAndSend(StompSessionWithClassConversions stompSessionWithClassConversions, String str, T t, Continuation<? super StompReceipt> continuation) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return convertAndSend(stompSessionWithClassConversions, str, t, Reflection.getOrCreateKotlinClass(Object.class), continuation);
    }

    public static final <T> Object subscribe(StompSessionWithClassConversions stompSessionWithClassConversions, String str, KClass<T> kClass, Continuation<? super Flow<? extends T>> continuation) {
        return stompSessionWithClassConversions.subscribe(new StompSubscribeHeaders(str, null, null, null, null, 30, null), kClass, continuation);
    }

    public static final <T> Object subscribeOptional(StompSessionWithClassConversions stompSessionWithClassConversions, String str, KClass<T> kClass, Continuation<? super Flow<? extends T>> continuation) {
        return stompSessionWithClassConversions.subscribeOptional(new StompSubscribeHeaders(str, null, null, null, null, 30, null), kClass, continuation);
    }

    public static final /* synthetic */ <T> Object subscribe(StompSessionWithClassConversions stompSessionWithClassConversions, String str, Continuation<? super Flow<? extends T>> continuation) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return subscribe(stompSessionWithClassConversions, str, Reflection.getOrCreateKotlinClass(Object.class), continuation);
    }

    public static final /* synthetic */ <T> Object subscribeOptional(StompSessionWithClassConversions stompSessionWithClassConversions, String str, Continuation<? super Flow<? extends T>> continuation) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return subscribeOptional(stompSessionWithClassConversions, str, Reflection.getOrCreateKotlinClass(Object.class), continuation);
    }
}
