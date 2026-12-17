package com.okta.authfoundation.events;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventCoordinator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0007R.\u0010\u0005\u001a\"\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00030\u00030\bj\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00030\u0003`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/okta/authfoundation/events/EventCoordinator;", "", "eventHandler", "Lcom/okta/authfoundation/events/EventHandler;", "(Lcom/okta/authfoundation/events/EventHandler;)V", "eventHandlers", "", "(Ljava/util/List;)V", "Ljava/util/ArrayList;", "kotlin.jvm.PlatformType", "Lkotlin/collections/ArrayList;", "sendEvent", "", "event", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EventCoordinator {
    private final ArrayList<EventHandler> eventHandlers;

    public EventCoordinator(List<? extends EventHandler> eventHandlers) {
        Intrinsics.checkNotNullParameter(eventHandlers, "eventHandlers");
        this.eventHandlers = new ArrayList<>(eventHandlers);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventCoordinator(EventHandler eventHandler) {
        this((List<? extends EventHandler>) CollectionsKt.listOf(eventHandler));
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
    }

    public final void sendEvent(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<EventHandler> it = this.eventHandlers.iterator();
        while (it.hasNext()) {
            it.next().onEvent(event);
        }
    }
}
