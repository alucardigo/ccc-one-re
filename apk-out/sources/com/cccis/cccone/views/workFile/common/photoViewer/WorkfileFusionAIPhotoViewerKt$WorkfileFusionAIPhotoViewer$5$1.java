package com.cccis.cccone.views.workFile.common.photoViewer;

import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<SharedWorkfilePhotoViewerModel> $model$delegate;
    final /* synthetic */ Function1<Boolean, Unit> $onCameraVisibilityChanged;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(Function1<? super Boolean, Unit> function1, State<SharedWorkfilePhotoViewerModel> state, Continuation<? super WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1> continuation) {
        super(2, continuation);
        this.$onCameraVisibilityChanged = function1;
        this.$model$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(this.$onCameraVisibilityChanged, this.$model$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$onCameraVisibilityChanged.invoke(Boxing.boxBoolean(WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$1(this.$model$delegate).getShowCamera()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
