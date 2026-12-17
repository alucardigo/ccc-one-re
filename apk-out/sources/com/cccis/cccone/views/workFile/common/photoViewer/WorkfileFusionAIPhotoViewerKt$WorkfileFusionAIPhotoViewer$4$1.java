package com.cccis.cccone.views.workFile.common.photoViewer;

import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<SharedWorkfilePhotoViewerModel> $model$delegate;
    final /* synthetic */ Function0<Unit> $onDismissed;
    final /* synthetic */ SharedWorkfilePhotoViewerViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Function0<Unit> function0, State<SharedWorkfilePhotoViewerModel> state, Continuation<? super WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1> continuation) {
        super(2, continuation);
        this.$viewModel = sharedWorkfilePhotoViewerViewModel;
        this.$onDismissed = function0;
        this.$model$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(this.$viewModel, this.$onDismissed, this.$model$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$1(this.$model$delegate).getDismissPhotoViewer()) {
                this.$viewModel.onDismissed();
                this.$onDismissed.invoke();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
