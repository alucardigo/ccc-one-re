package com.cccis.cccone.modules.error;

import com.cccis.cccone.modules.error.domainObjects.ErrorReport;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ErrorReportUploadBackgroundTaskProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/modules/error/domainObjects/ErrorReport;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.modules.error.ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1", f = "ErrorReportUploadBackgroundTaskProcessor.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<ErrorReport>>, Object> {
    final /* synthetic */ ErrorReportUploadBackgroundTask $task;
    int label;
    final /* synthetic */ ErrorReportUploadBackgroundTaskProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1(ErrorReportUploadBackgroundTaskProcessor errorReportUploadBackgroundTaskProcessor, ErrorReportUploadBackgroundTask errorReportUploadBackgroundTask, Continuation<? super ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1> continuation) {
        super(2, continuation);
        this.this$0 = errorReportUploadBackgroundTaskProcessor;
        this.$task = errorReportUploadBackgroundTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<ErrorReport>> continuation) {
        return ((ErrorReportUploadBackgroundTaskProcessor$onExecute$errorReport$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Tracer.traceDebugC("CrashReporter", "Uploading error report...", new Object[0]);
        this.label = 1;
        Object objUploadErrorReportAsync = this.this$0.errorReportingRestApi.uploadErrorReportAsync(this.$task.getErrorReport(), this);
        return objUploadErrorReportAsync == coroutine_suspended ? coroutine_suspended : objUploadErrorReportAsync;
    }
}
