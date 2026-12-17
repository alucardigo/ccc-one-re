package com.cccis.core.android.tasks;

import java.util.Comparator;

/* JADX INFO: compiled from: BackgroundTaskService.java */
/* JADX INFO: loaded from: classes7.dex */
class TaskComparator implements Comparator<BackgroundTask> {
    TaskComparator() {
    }

    @Override // java.util.Comparator
    public int compare(BackgroundTask backgroundTask, BackgroundTask backgroundTask2) {
        return Integer.compare(backgroundTask2.priority.ordinal(), backgroundTask.priority.ordinal());
    }
}
