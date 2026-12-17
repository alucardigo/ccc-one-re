package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: FusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel", f = "FusionAICameraViewModel.kt", i = {}, l = {435}, m = "refreshAIModelEngineReadiness$fusionai", n = {}, nl = {436}, s = {}, v = 2)
final class FusionAICameraViewModel$refreshAIModelEngineReadiness$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FusionAICameraViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewModel$refreshAIModelEngineReadiness$1(FusionAICameraViewModel fusionAICameraViewModel, Continuation<? super FusionAICameraViewModel$refreshAIModelEngineReadiness$1> continuation) {
        super(continuation);
        this.this$0 = fusionAICameraViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshAIModelEngineReadiness$fusionai(this);
    }
}
