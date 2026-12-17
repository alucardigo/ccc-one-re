package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1", f = "WorkfileFusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<WorkfileFusionAICameraModel> $model$delegate;
    final /* synthetic */ MutableState<SharedWorkfilePhotoViewerModel> $photoViewerModel$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(State<WorkfileFusionAICameraModel> state, MutableState<SharedWorkfilePhotoViewerModel> mutableState, Continuation<? super WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1> continuation) {
        super(2, continuation);
        this.$model$delegate = state;
        this.$photoViewerModel$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(this.$model$delegate, this.$photoViewerModel$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zIsPhotoViewerShowing = WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$0(this.$model$delegate).isPhotoViewerShowing();
            MutableState<SharedWorkfilePhotoViewerModel> mutableState = this.$photoViewerModel$delegate;
            if (!zIsPhotoViewerShowing) {
                if (WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$3(mutableState) != null) {
                    this.$photoViewerModel$delegate.setValue(null);
                }
            } else {
                mutableState.setValue(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$0(this.$model$delegate).getPhotoViewerModel());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
