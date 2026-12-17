package com.cccis.cccone.services.applicationMigration.steps.backgroundTask.v1;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: BackgroundTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 '2\u00020\u0001:\u0001'B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010%\u001a\u00020#H\u0016J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u0006¨\u0006("}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/backgroundTask/v1/BackgroundTask;", "Ljava/io/Serializable;", "<init>", "()V", "isNetworkDependent", "", "(Z)V", "isExecuting", "isCanceled", "isActive", "isQueuedForExecution", "()Z", "setQueuedForExecution", "taskId", "", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "nextAttemptDate", "Ljava/util/Date;", "getNextAttemptDate", "()Ljava/util/Date;", "setNextAttemptDate", "(Ljava/util/Date;)V", "retryCount", "", "getRetryCount", "()B", "setRetryCount", "(B)V", "requiresNetwork", "getRequiresNetwork", "setRequiresNetwork", "reset", "", "setActive", "cancel", "setIsExecuting", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BackgroundTask implements Serializable {
    private static final long serialVersionUID = -5651646812794897945L;
    private boolean isActive;
    private boolean isCanceled;
    private transient boolean isExecuting;
    private boolean isQueuedForExecution;
    private Date nextAttemptDate;
    private boolean requiresNetwork;
    private byte retryCount;
    private String taskId;
    public static final int $stable = 8;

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

    public final boolean getRequiresNetwork() {
        return this.requiresNetwork;
    }

    public final void setRequiresNetwork(boolean z) {
        this.requiresNetwork = z;
    }

    public BackgroundTask() {
        this.taskId = UUID.randomUUID().toString();
        this.isActive = true;
    }

    public BackgroundTask(boolean z) {
        this();
        this.requiresNetwork = z;
    }

    public void reset() {
        this.isCanceled = false;
        this.isExecuting = false;
        this.isQueuedForExecution = false;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public boolean getIsActive() {
        return this.isActive;
    }

    public void cancel() {
        this.isCanceled = true;
    }

    public void setIsExecuting(boolean isExecuting) {
        this.isExecuting = isExecuting;
    }

    /* JADX INFO: renamed from: isCanceled, reason: from getter */
    public boolean getIsCanceled() {
        return this.isCanceled;
    }
}
