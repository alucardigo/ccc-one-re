package com.cccis.core.android.tasks;

import com.cccis.core.android.tasks.BackgroundTask;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BackgroundTaskProcessor<TTask extends BackgroundTask, TResult> implements IBackgroundTaskProcessor<TTask, TResult> {
    protected TTask task;

    protected abstract TResult onExecute() throws Exception;

    @Override // com.cccis.core.android.tasks.IBackgroundTaskProcessor
    public void setBackgroundTask(TTask ttask) {
        this.task = ttask;
        ttask.setActive(true);
    }

    @Override // java.util.concurrent.Callable
    public TResult call() throws Exception {
        BackgroundTask backgroundTaskRequireBackgroundTask = requireBackgroundTask();
        if (!backgroundTaskRequireBackgroundTask.isActive()) {
            Tracer.traceDebug("%s backgroundTask has been deactivated.", getClass().getSimpleName());
            return null;
        }
        try {
            try {
                backgroundTaskRequireBackgroundTask.setIsExecuting(true);
                Tracer.traceDebug("%s backgroundTask is now executing...", getClass().getSimpleName());
                TResult tresultOnExecute = onExecute();
                Tracer.traceDebug("%s backgroundTask executed successfully.", getClass().getSimpleName());
                backgroundTaskRequireBackgroundTask.setIsExecuting(false);
                backgroundTaskRequireBackgroundTask.setActive(false);
                return tresultOnExecute;
            } catch (Exception e) {
                if (backgroundTaskRequireBackgroundTask.retryCount >= 11) {
                    Tracer.traceError(new BackgroundTaskRetryExceededException("BackgroundTask retry count exceeded", e), "failed to process backgroundTask '%s'.  RetryCount=%d", backgroundTaskRequireBackgroundTask.getClass().getSimpleName(), Byte.valueOf(backgroundTaskRequireBackgroundTask.retryCount));
                }
                throw e;
            }
        } catch (Throwable th) {
            backgroundTaskRequireBackgroundTask.setIsExecuting(false);
            backgroundTaskRequireBackgroundTask.setActive(false);
            throw th;
        }
    }

    @Override // com.cccis.core.android.tasks.IBackgroundTaskProcessor
    public TTask requireBackgroundTask() {
        return (TTask) ContractUtils.requireNotNull(this.task, "background task is null in " + getClass().getSimpleName());
    }
}
