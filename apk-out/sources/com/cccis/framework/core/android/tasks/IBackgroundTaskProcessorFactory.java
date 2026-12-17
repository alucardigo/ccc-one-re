package com.cccis.framework.core.android.tasks;

/* JADX INFO: loaded from: classes7.dex */
public interface IBackgroundTaskProcessorFactory {
    IBackgroundTaskProcessor<?, ?> createInstance(BackgroundTask backgroundTask);

    void registerProcessorTypeForBackgroundTaskType(Class<?> cls, Class<?> cls2);
}
