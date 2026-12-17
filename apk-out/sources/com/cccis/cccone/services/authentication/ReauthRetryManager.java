package com.cccis.cccone.services.authentication;

import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.objectmodel.Action;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class ReauthRetryManager implements IDisposable {
    public static final int MAX_RETRIES = 1;
    protected Object anonymousEventSubscriber;
    protected final AtomicInteger authFails;
    protected final Bus eventBus;
    protected boolean isDisposed;
    protected final AtomicBoolean isRegistered;
    protected final int maxRetries;
    protected final Action onReauthAction;
    protected final AtomicInteger retryAttempts;

    public ReauthRetryManager(Bus bus, Action action, int i) {
        this.retryAttempts = new AtomicInteger(0);
        this.authFails = new AtomicInteger(0);
        this.isDisposed = false;
        this.isRegistered = new AtomicBoolean(false);
        this.eventBus = bus;
        this.maxRetries = i;
        this.onReauthAction = action;
    }

    public ReauthRetryManager(Bus bus, Action action) {
        this(bus, action, 1);
    }

    public void authFailed() {
        this.authFails.incrementAndGet();
        registerSubscriber();
    }

    public boolean isExceededMaxRetry() {
        return this.retryAttempts.get() >= this.maxRetries;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed */
    public boolean getIsDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        unregisterSubscriber();
        this.isDisposed = true;
    }

    protected void registerSubscriber() {
        if (this.anonymousEventSubscriber != null) {
            return;
        }
        Object obj = new Object() { // from class: com.cccis.cccone.services.authentication.ReauthRetryManager.1
            @Subscribe
            public void onUserReauthenticated(UserReauthenticatedEvent userReauthenticatedEvent) {
                int iIncrementAndGet = ReauthRetryManager.this.retryAttempts.incrementAndGet();
                int i = ReauthRetryManager.this.maxRetries;
                ReauthRetryManager reauthRetryManager = ReauthRetryManager.this;
                if (iIncrementAndGet <= i) {
                    reauthRetryManager.onReauthAction.invoke();
                } else {
                    reauthRetryManager.unregisterSubscriber();
                }
            }
        };
        this.anonymousEventSubscriber = obj;
        this.eventBus.register(obj);
        this.isRegistered.set(true);
    }

    protected void unregisterSubscriber() {
        if (this.anonymousEventSubscriber == null || this.isRegistered.get()) {
            return;
        }
        this.eventBus.unregister(this.anonymousEventSubscriber);
        this.isRegistered.set(false);
    }
}
