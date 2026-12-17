package com.cccis.cccone.services.authentication;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.objectmodel.Action;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleAwareReauthRetryManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000fJ\b\u0010\u0010\u001a\u00020\nH\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/services/authentication/LifecycleAwareReauthRetryManager;", "Lcom/cccis/cccone/services/authentication/ReauthRetryManager;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "bus", "Lcom/squareup/otto/Bus;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "onReauthAction", "Lkotlin/Function0;", "", "retries", "", "<init>", "(Lcom/squareup/otto/Bus;Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function0;I)V", "(Lcom/squareup/otto/Bus;Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function0;)V", "registerSubscriber", "isDisposed", "", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LifecycleAwareReauthRetryManager extends ReauthRetryManager implements LifecycleObserver, IDisposable {
    public static final int $stable = 8;
    private final Lifecycle lifecycle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleAwareReauthRetryManager(Bus bus, Lifecycle lifecycle, final Function0<Unit> onReauthAction, int i) {
        super(bus, new Action() { // from class: com.cccis.cccone.services.authentication.LifecycleAwareReauthRetryManager$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                onReauthAction.invoke();
            }
        }, i);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(onReauthAction, "onReauthAction");
        this.lifecycle = lifecycle;
        lifecycle.addObserver(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifecycleAwareReauthRetryManager(Bus bus, Lifecycle lifecycle, Function0<Unit> onReauthAction) {
        this(bus, lifecycle, onReauthAction, 1);
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(onReauthAction, "onReauthAction");
    }

    @Override // com.cccis.cccone.services.authentication.ReauthRetryManager
    protected void registerSubscriber() {
        if (this.anonymousEventSubscriber != null) {
            return;
        }
        this.anonymousEventSubscriber = new Object() { // from class: com.cccis.cccone.services.authentication.LifecycleAwareReauthRetryManager.registerSubscriber.1
            @Subscribe
            public final void onUserReauthenticated(UserReauthenticatedEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                int iIncrementAndGet = LifecycleAwareReauthRetryManager.this.retryAttempts.incrementAndGet();
                int i = LifecycleAwareReauthRetryManager.this.maxRetries;
                LifecycleAwareReauthRetryManager lifecycleAwareReauthRetryManager = LifecycleAwareReauthRetryManager.this;
                if (iIncrementAndGet <= i) {
                    if (lifecycleAwareReauthRetryManager.lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
                        LifecycleAwareReauthRetryManager.this.onReauthAction.invoke();
                        return;
                    }
                    return;
                }
                lifecycleAwareReauthRetryManager.unregisterSubscriber();
            }
        };
        this.eventBus.register(this.anonymousEventSubscriber);
        this.isRegistered.set(true);
    }

    @Override // com.cccis.cccone.services.authentication.ReauthRetryManager, com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed */
    public boolean getDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.cccone.services.authentication.ReauthRetryManager, com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        unregisterSubscriber();
        this.lifecycle.removeObserver(this);
        this.isDisposed = true;
    }
}
