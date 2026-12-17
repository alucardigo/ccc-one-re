package com.cccis.framework.core.android.base;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppLifecycleObserver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u000f\u001a\u00020\rH\u0007J\b\u0010\u0010\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\n\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/core/android/base/AppLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "appIsStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "appIsResumed", "isStarted", "", "()Z", "isResumed", "isInForeground", "onStart", "", "onStop", "onPause", "onResume", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppLifecycleObserver implements LifecycleObserver {
    private final AtomicBoolean appIsStarted = new AtomicBoolean(false);
    private final AtomicBoolean appIsResumed = new AtomicBoolean(false);

    public final boolean isStarted() {
        return this.appIsStarted.get();
    }

    public final boolean isResumed() {
        return this.appIsResumed.get();
    }

    public final boolean isInForeground() {
        return isStarted() && isResumed();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        this.appIsStarted.set(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.appIsStarted.set(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.appIsResumed.set(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.appIsResumed.set(true);
    }
}
