package com.cccis.cccone.views.workFile.photoCapture.API;

import com.cccis.cccone.p002domainobjects.AttachmentBatchAddHeadersResponse;
import com.cccis.cccone.p002domainobjects.AttachmentRequests;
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

/* JADX INFO: compiled from: WorkfilePhotosController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachments$apiResult$1", f = "WorkfilePhotosController.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class WorkfilePhotosController$addAttachments$apiResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>>, Object> {
    final /* synthetic */ AttachmentRequests $request;
    int label;
    final /* synthetic */ WorkfilePhotosController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfilePhotosController$addAttachments$apiResult$1(WorkfilePhotosController workfilePhotosController, AttachmentRequests attachmentRequests, Continuation<? super WorkfilePhotosController$addAttachments$apiResult$1> continuation) {
        super(2, continuation);
        this.this$0 = workfilePhotosController;
        this.$request = attachmentRequests;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfilePhotosController$addAttachments$apiResult$1(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>> continuation) {
        return ((WorkfilePhotosController$addAttachments$apiResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        this.label = 1;
        Object objImportPhotosAsync = this.this$0.attachmentService.importPhotosAsync(this.$request, this);
        return objImportPhotosAsync == coroutine_suspended ? coroutine_suspended : objImportPhotosAsync;
    }
}
