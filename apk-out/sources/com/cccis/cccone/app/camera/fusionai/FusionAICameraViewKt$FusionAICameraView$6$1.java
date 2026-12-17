package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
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

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$6$1", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionAIDataDetectorFrameHandler $detectorFrameHandler;
    final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
    final /* synthetic */ State<FusionAICameraHUDModel> $hudModel$delegate;
    final /* synthetic */ MutableState<Boolean> $isDataDetectorFrameHandlerActive$delegate;
    final /* synthetic */ State<FusionAICameraModel> $model$delegate;
    final /* synthetic */ Function2<byte[], Continuation<? super Unit>, Object> $onDataDetectorFrame;
    final /* synthetic */ Function0<Unit> $onDataDetectorInactive;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FusionAICameraViewKt$FusionAICameraView$6$1(State<FusionAICameraModel> state, FusionAICameraFrameHandler fusionAICameraFrameHandler, State<FusionAICameraHUDModel> state2, Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> function2, FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, Function0<Unit> function0, MutableState<Boolean> mutableState, Continuation<? super FusionAICameraViewKt$FusionAICameraView$6$1> continuation) {
        super(2, continuation);
        this.$model$delegate = state;
        this.$frameHandler = fusionAICameraFrameHandler;
        this.$hudModel$delegate = state2;
        this.$onDataDetectorFrame = function2;
        this.$detectorFrameHandler = fusionAIDataDetectorFrameHandler;
        this.$onDataDetectorInactive = function0;
        this.$isDataDetectorFrameHandlerActive$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewKt$FusionAICameraView$6$1(this.$model$delegate, this.$frameHandler, this.$hudModel$delegate, this.$onDataDetectorFrame, this.$detectorFrameHandler, this.$onDataDetectorInactive, this.$isDataDetectorFrameHandlerActive$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FusionAICameraViewKt.FusionAICameraView$updateAutoLabelFrameHandlerState(this.$frameHandler, FusionAICameraViewKt.FusionAICameraView$lambda$61(this.$model$delegate));
            FusionAICameraViewKt.FusionAICameraView$updateDataDetectorFrameHandlerState(this.$onDataDetectorFrame, this.$detectorFrameHandler, this.$onDataDetectorInactive, this.$isDataDetectorFrameHandlerActive$delegate, FusionAICameraViewKt.FusionAICameraView$lambda$61(this.$model$delegate), FusionAICameraViewKt.FusionAICameraView$lambda$62(this.$hudModel$delegate));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
