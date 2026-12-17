package com.cccis.cccone.services.applicationMigration.steps;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u000e\u0010#\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/BackgroundTask;", "Ljava/io/Serializable;", "<init>", "()V", "isExecuting", "", "value", "isCanceled", "()Z", "isActive", "setActive", "(Z)V", "isQueuedForExecution", "setQueuedForExecution", "taskId", "", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "nextAttemptDate", "Ljava/util/Date;", "getNextAttemptDate", "()Ljava/util/Date;", "setNextAttemptDate", "(Ljava/util/Date;)V", "retryCount", "", "getRetryCount", "()B", "setRetryCount", "(B)V", "reset", "", "cancel", "setIsExecuting", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BackgroundTask implements Serializable {
    private static final long serialVersionUID = 6648211424068495595L;
    private boolean isActive;
    private boolean isCanceled;
    private transient boolean isExecuting;
    private boolean isQueuedForExecution;
    private Date nextAttemptDate;
    private byte retryCount;
    private String taskId;
    public static final int $stable = 8;

    public BackgroundTask() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.taskId = string;
    }

    /* JADX INFO: renamed from: isCanceled, reason: from getter */
    public final boolean getIsCanceled() {
        return this.isCanceled;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    /* JADX INFO: renamed from: isQueuedForExecution, reason: from getter */
    public final boolean getIsQueuedForExecution() {
        return this.isQueuedForExecution;
    }

    public final void setQueuedForExecution(boolean z) {
        this.isQueuedForExecution = z;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final void setTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public final Date getNextAttemptDate() {
        return this.nextAttemptDate;
    }

    public final void setNextAttemptDate(Date date) {
        this.nextAttemptDate = date;
    }

    public final byte getRetryCount() {
        return this.retryCount;
    }

    public final void setRetryCount(byte b) {
        this.retryCount = b;
    }

    public final void reset() {
        this.isCanceled = false;
        this.isExecuting = false;
        this.isQueuedForExecution = false;
    }

    public final void cancel() {
        this.isCanceled = true;
    }

    public final void setIsExecuting(boolean isExecuting) {
        this.isExecuting = isExecuting;
    }
}
