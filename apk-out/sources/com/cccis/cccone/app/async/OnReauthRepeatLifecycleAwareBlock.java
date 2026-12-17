package com.cccis.cccone.app.async;

import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.async.LifecycleAwareBlock;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReauthAwareBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/app/async/OnReauthRepeatLifecycleAwareBlock;", "T", "Lcom/cccis/cccone/app/async/OnReauthRepeatBlock;", "eventBus", "Lcom/squareup/otto/Bus;", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "innerBlock", "Lcom/cccis/framework/core/android/async/LifecycleAwareBlock;", "<init>", "(Lcom/squareup/otto/Bus;Lcom/cccis/framework/core/android/async/Dispatcher;Lcom/cccis/framework/core/android/async/LifecycleAwareBlock;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OnReauthRepeatLifecycleAwareBlock<T> extends OnReauthRepeatBlock<T> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnReauthRepeatLifecycleAwareBlock(Bus eventBus, Dispatcher dispatcher, final LifecycleAwareBlock<T> innerBlock) {
        super(eventBus, dispatcher, new Function0() { // from class: com.cccis.cccone.app.async.OnReauthRepeatLifecycleAwareBlock$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return innerBlock.invoke();
            }
        });
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(innerBlock, "innerBlock");
    }
}
