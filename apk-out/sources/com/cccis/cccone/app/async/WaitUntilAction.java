package com.cccis.cccone.app.async;

import com.cccis.framework.core.android.async.BackgroundThreadExecutor;
import com.cccis.framework.core.common.objectmodel.Action1;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public final class WaitUntilAction<T> {
    private final Action1<T> action;
    long endTime;
    final long minWaitDurationMS;
    final long startTime = new Date().getTime();

    public WaitUntilAction(Action1<T> action1, long j) {
        this.action = action1;
        this.minWaitDurationMS = j;
    }

    public void invoke(final T t) {
        long time = new Date().getTime();
        this.endTime = time;
        long j = time - this.startTime;
        long j2 = this.minWaitDurationMS;
        long j3 = j < j2 ? j2 - j : 0L;
        if (j3 == 0) {
            this.action.invoke(t);
        } else {
            BackgroundThreadExecutor.executeDelayed(new Runnable() { // from class: com.cccis.cccone.app.async.WaitUntilAction$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$invoke$0(t);
                }
            }, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$invoke$0(Object obj) {
        this.action.invoke(obj);
    }
}
