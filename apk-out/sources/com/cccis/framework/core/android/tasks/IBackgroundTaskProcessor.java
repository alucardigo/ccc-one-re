package com.cccis.framework.core.android.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public interface IBackgroundTaskProcessor<TTask, TResult> extends Callable<TResult> {
    void setBackgroundTask(TTask ttask);
}
