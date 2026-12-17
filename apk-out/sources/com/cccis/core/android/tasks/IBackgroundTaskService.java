package com.cccis.core.android.tasks;

import com.cccis.framework.core.common.caching.FileSystemCache;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface IBackgroundTaskService {
    List<BackgroundTask> exposeTaskList();

    Object exposeTaskLock();

    void initialize(IBackgroundTaskProcessorFactory iBackgroundTaskProcessorFactory, FileSystemCache<?> fileSystemCache);

    void save() throws Exception;

    void start() throws Exception;

    void stop() throws Exception;

    boolean submitTask(BackgroundTask backgroundTask);
}
