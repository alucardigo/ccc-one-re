package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDataDetectorOrchestrator;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.RealTimeDetectionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/RealTimeDetectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1", f = "FusionAICameraViewModel.kt", i = {}, l = {756}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RealTimeDetectionState>, Object> {
    final /* synthetic */ DetectionContext $detectionContext;
    final /* synthetic */ FusionAICameraViewModel $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1(FusionAICameraViewModel fusionAICameraViewModel, DetectionContext detectionContext, Continuation<? super FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = fusionAICameraViewModel;
        this.$detectionContext = detectionContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1(this.$this_runCatching, this.$detectionContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RealTimeDetectionState> continuation) {
        return ((FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object objDetect$default = FusionAIDataDetectorOrchestrator.detect$default(this.$this_runCatching.getDataDetectorOrchestrator(), this.$detectionContext, this.$this_runCatching.realTimeDetectionState, 0L, this, 4, null);
        return objDetect$default == coroutine_suspended ? coroutine_suspended : objDetect$default;
    }
}
