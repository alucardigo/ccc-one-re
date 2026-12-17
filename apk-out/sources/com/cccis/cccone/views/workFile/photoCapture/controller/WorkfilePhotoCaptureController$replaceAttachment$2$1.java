package com.cccis.cccone.views.workFile.photoCapture.controller;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$replaceAttachment$2$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, nl = {274}, s = {}, v = 2)
final class WorkfilePhotoCaptureController$replaceAttachment$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkFileAttachment $attachment;
    final /* synthetic */ String $imageGuid;
    int label;
    final /* synthetic */ WorkfilePhotoCaptureController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfilePhotoCaptureController$replaceAttachment$2$1(WorkfilePhotoCaptureController workfilePhotoCaptureController, String str, WorkFileAttachment workFileAttachment, Continuation<? super WorkfilePhotoCaptureController$replaceAttachment$2$1> continuation) {
        super(2, continuation);
        this.this$0 = workfilePhotoCaptureController;
        this.$imageGuid = str;
        this.$attachment = workFileAttachment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfilePhotoCaptureController$replaceAttachment$2$1(this.this$0, this.$imageGuid, this.$attachment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfilePhotoCaptureController$replaceAttachment$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Tracer.traceInfo("Session has been regained.  Re-attempting to replace attachment again...", new Object[0]);
            this.label = 1;
            obj = this.this$0.replaceAttachment(this.$imageGuid, this.$attachment, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.endSession(CollectionsKt.listOf(this.$attachment));
        }
        return Unit.INSTANCE;
    }
}
