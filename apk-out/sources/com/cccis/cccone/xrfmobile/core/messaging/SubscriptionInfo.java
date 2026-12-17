package com.cccis.cccone.xrfmobile.core.messaging;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: EventBus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BC\u0012\u0012\b\u0002\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JK\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u001b\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/messaging/SubscriptionInfo;", "T", "", "methods", "", "Lkotlin/reflect/KFunction;", "messageType", "Lkotlin/reflect/KClass;", "callback", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "getMethods", "()Ljava/util/List;", "getMessageType", "()Lkotlin/reflect/KClass;", "getCallback", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class SubscriptionInfo<T> {
    private final Function1<Object, Unit> callback;
    private final KClass<?> messageType;
    private final List<KFunction<?>> methods;

    public SubscriptionInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionInfo copy$default(SubscriptionInfo subscriptionInfo, List list, KClass kClass, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            list = subscriptionInfo.methods;
        }
        if ((i & 2) != 0) {
            kClass = subscriptionInfo.messageType;
        }
        if ((i & 4) != 0) {
            function1 = subscriptionInfo.callback;
        }
        return subscriptionInfo.copy(list, kClass, function1);
    }

    public final List<KFunction<?>> component1() {
        return this.methods;
    }

    public final KClass<?> component2() {
        return this.messageType;
    }

    public final Function1<Object, Unit> component3() {
        return this.callback;
    }

    public final SubscriptionInfo<T> copy(List<? extends KFunction<?>> methods, KClass<?> messageType, Function1<Object, Unit> callback) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        return new SubscriptionInfo<>(methods, messageType, callback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionInfo)) {
            return false;
        }
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) other;
        return Intrinsics.areEqual(this.methods, subscriptionInfo.methods) && Intrinsics.areEqual(this.messageType, subscriptionInfo.messageType) && Intrinsics.areEqual(this.callback, subscriptionInfo.callback);
    }

    public int hashCode() {
        int iHashCode = this.methods.hashCode() * 31;
        KClass<?> kClass = this.messageType;
        int iHashCode2 = (iHashCode + (kClass == null ? 0 : kClass.hashCode())) * 31;
        Function1<Object, Unit> function1 = this.callback;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionInfo(methods=" + this.methods + ", messageType=" + this.messageType + ", callback=" + this.callback + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscriptionInfo(List<? extends KFunction<?>> methods, KClass<?> kClass, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.methods = methods;
        this.messageType = kClass;
        this.callback = function1;
    }

    public /* synthetic */ SubscriptionInfo(List list, KClass kClass, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : kClass, (i & 4) != 0 ? null : function1);
    }

    public final List<KFunction<?>> getMethods() {
        return this.methods;
    }

    public final KClass<?> getMessageType() {
        return this.messageType;
    }

    public final Function1<Object, Unit> getCallback() {
        return this.callback;
    }
}
