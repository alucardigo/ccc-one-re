package com.cccis.cccone.modules.error;

import com.cccis.core.android.tasks.BackgroundTaskProcessor;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: ErrorReportUploadBackgroundTaskProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\f\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/modules/error/ErrorReportUploadBackgroundTaskProcessor;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/core/android/tasks/BackgroundTaskProcessor;", "Lcom/cccis/cccone/modules/error/ErrorReportUploadBackgroundTask;", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "errorReportingRestApi", "Lcom/cccis/cccone/modules/error/ErrorReportingRestApi;", "<init>", "(Lcom/cccis/cccone/modules/error/ErrorReportingRestApi;)V", "job", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "onExecute", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportUploadBackgroundTaskProcessor extends BackgroundTaskProcessor<ErrorReportUploadBackgroundTask, ApiResult<?>> implements CoroutineScope {
    public static final int $stable = 8;
    private final ErrorReportingRestApi errorReportingRestApi;
    private final CoroutineContext job;

    @Inject
    public ErrorReportUploadBackgroundTaskProcessor(ErrorReportingRestApi errorReportingRestApi) {
        Intrinsics.checkNotNullParameter(errorReportingRestApi, "errorReportingRestApi");
        Object objRequireNotNull = ContractUtils.requireNotNull(errorReportingRestApi, "errorReportingRestApi is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        this.errorReportingRestApi = (ErrorReportingRestApi) objRequireNotNull;
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault());
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public CoroutineContext getJob() {
        return this.job;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.core.android.tasks.BackgroundTaskProcessor
    public ApiResult<?> onExecute() throws Exception {
        ErrorReportUploadBackgroundTask errorReportUploadBackgroundTaskRequireBackgroundTask = requireBackgroundTask();
        Intrinsics.checkNotNullExpressionValue(errorReportUploadBackgroundTaskRequireBackgroundTask, "requireBackgroundTask(...)");
        ErrorReportUploadBackgroundTask errorReportUploadBackgroundTask = errorReportUploadBackgroundTaskRequireBackgroundTask;
        Tracer.traceDebugC("CrashReporter", "Sleeping execution of errorReport upload...", new Object[0]);
        Thread.sleep(500L);
        Tracer.traceDebug("Resuming execution...", new Object[0]);
        Tracer.traceDebugC("CrashReporter", "An error report was found by ID [" + errorReportUploadBackgroundTask.getErrorReport().getId() + "]", new Object[0]);
        ApiResult<?> apiResult = (ApiResult) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1(this, errorReportUploadBackgroundTask, null), 1, null);
        Tracer.traceDebugC("CrashReporter", "Upload of error report finished.", new Object[0]);
        return apiResult;
    }
}
