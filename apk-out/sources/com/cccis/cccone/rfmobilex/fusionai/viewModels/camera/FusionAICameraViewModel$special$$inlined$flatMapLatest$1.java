package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$flatMapLatest$1", f = "FusionAICameraViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
public final class FusionAICameraViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super FusionAICameraHUDModel>, FusionAICameraMode, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FusionAICameraViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionAICameraViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, FusionAICameraViewModel fusionAICameraViewModel) {
        super(3, continuation);
        this.this$0 = fusionAICameraViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super FusionAICameraHUDModel> flowCollector, FusionAICameraMode fusionAICameraMode, Continuation<? super Unit> continuation) {
        FusionAICameraViewModel$special$$inlined$flatMapLatest$1 fusionAICameraViewModel$special$$inlined$flatMapLatest$1 = new FusionAICameraViewModel$special$$inlined$flatMapLatest$1(continuation, this.this$0);
        fusionAICameraViewModel$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        fusionAICameraViewModel$special$$inlined$flatMapLatest$1.L$1 = fusionAICameraMode;
        return fusionAICameraViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlowM13602sampleHG0u8IE;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FusionAICameraViewModel$special$$inlined$flatMapLatest$1 fusionAICameraViewModel$special$$inlined$flatMapLatest$1 = this;
            FusionAICameraMode fusionAICameraMode = (FusionAICameraMode) obj2;
            FusionAICameraMode fusionAICameraMode2 = FusionAICameraMode.AI;
            FusionAICameraViewModel fusionAICameraViewModel = this.this$0;
            if (fusionAICameraMode == fusionAICameraMode2) {
                MutableStateFlow mutableStateFlow = fusionAICameraViewModel._hudModel;
                Duration.Companion companion = Duration.INSTANCE;
                mutableStateFlowM13602sampleHG0u8IE = FlowKt.m13602sampleHG0u8IE(mutableStateFlow, DurationKt.toDuration(250L, DurationUnit.MILLISECONDS));
            } else {
                mutableStateFlowM13602sampleHG0u8IE = fusionAICameraViewModel._hudModel;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, mutableStateFlowM13602sampleHG0u8IE, fusionAICameraViewModel$special$$inlined$flatMapLatest$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
