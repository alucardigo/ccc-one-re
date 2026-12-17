package com.cccis.cccone.views.workFile.photoCapture.controller;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotoMetaData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$processImage$1$attachment$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class WorkfilePhotoCaptureController$processImage$1$attachment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkFileAttachment>, Object> {
    final /* synthetic */ WorkfilePhotoMetaData $metaData;
    int label;
    final /* synthetic */ WorkfilePhotoCaptureController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfilePhotoCaptureController$processImage$1$attachment$1(WorkfilePhotoCaptureController workfilePhotoCaptureController, WorkfilePhotoMetaData workfilePhotoMetaData, Continuation<? super WorkfilePhotoCaptureController$processImage$1$attachment$1> continuation) {
        super(2, continuation);
        this.this$0 = workfilePhotoCaptureController;
        this.$metaData = workfilePhotoMetaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfilePhotoCaptureController$processImage$1$attachment$1(this.this$0, this.$metaData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkFileAttachment> continuation) {
        return ((WorkfilePhotoCaptureController$processImage$1$attachment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object objCreateAttachmentAsync = this.this$0.photosController.createAttachmentAsync(this.$metaData, this);
        return objCreateAttachmentAsync == coroutine_suspended ? coroutine_suspended : objCreateAttachmentAsync;
    }
}
