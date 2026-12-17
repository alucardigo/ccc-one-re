package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: TaskAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskCancelled;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEvent;", "label", "", "<init>", "(Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TaskCancelled extends TaskEvent {
    public static final int $stable = 8;

    public TaskCancelled(String str) {
        super(EventNames.EVENT_NAME_TASK_CANCELLED, str, null);
    }
}
