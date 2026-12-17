package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.framework.core.common.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TaskAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEvent;", "Lcom/cccis/framework/core/common/analytics/AnalyticsEvent;", "action", "", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getLabel", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskButtonSelected;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskCancelled;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskChanged;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskCompleted;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskCompletedFromTile;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskCreated;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskReOpened;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TaskEvent extends AnalyticsEvent {
    public static final int $stable = 8;
    private final String action;
    private final String label;

    public /* synthetic */ TaskEvent(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public /* synthetic */ TaskEvent(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, null);
    }

    @Override // com.cccis.framework.core.common.analytics.AnalyticsEvent
    public String getAction() {
        return this.action;
    }

    @Override // com.cccis.framework.core.common.analytics.AnalyticsEvent
    public String getLabel() {
        return this.label;
    }

    private TaskEvent(String str, String str2) {
        super(TaskCategory.INSTANCE, str, str2);
        this.action = str;
        this.label = str2;
    }
}
