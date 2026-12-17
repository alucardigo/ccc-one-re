package com.cccis.core.android.tasks;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundTaskExecutionException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/cccis/core/android/tasks/BackgroundTaskExecutionException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "task", "Lcom/cccis/core/android/tasks/BackgroundTask;", "innerException", "", "<init>", "(Lcom/cccis/core/android/tasks/BackgroundTask;Ljava/lang/Throwable;)V", "Companion", "libCCCAppKit"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BackgroundTaskExecutionException extends CCCException {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundTaskExecutionException(BackgroundTask task, Throwable innerException) {
        super(INSTANCE.createExceptionMessage(task), innerException);
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(innerException, "innerException");
    }

    /* JADX INFO: compiled from: BackgroundTaskExecutionException.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"Lcom/cccis/core/android/tasks/BackgroundTaskExecutionException$Companion;", "", "<init>", "()V", "createExceptionMessage", "", "task", "Lcom/cccis/core/android/tasks/BackgroundTask;", "libCCCAppKit"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String createExceptionMessage(BackgroundTask task) {
            return task.getClass().getSimpleName() + " failed execution with retryCount of " + ((int) task.retryCount);
        }
    }
}
