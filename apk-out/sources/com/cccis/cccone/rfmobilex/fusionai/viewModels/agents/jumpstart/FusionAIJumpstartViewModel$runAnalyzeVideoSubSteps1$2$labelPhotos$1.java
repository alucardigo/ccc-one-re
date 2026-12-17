package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {250, 254, 255}, m = "invokeSuspend", n = {}, nl = {254, 255, 260}, s = {}, v = 2)
final class FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FusionAIJumpstartViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1(FusionAIJumpstartViewModel fusionAIJumpstartViewModel, Continuation<? super FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1> continuation) {
        super(2, continuation);
        this.this$0 = fusionAIJumpstartViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.updateWorkflowStep$default(r12.this$0, com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId.LabelPhotos.getId(), com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus.Completed, null, r12, 4, null) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r13)
            goto L72
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1d:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L59
        L21:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4b
        L25:
            kotlin.ResultKt.throwOnFailure(r13)
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r13 = r12.this$0
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId r1 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId.LabelPhotos
            boolean r13 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.access$isWorkflowStepCompleted(r13, r1)
            if (r13 != 0) goto L72
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r5 = r12.this$0
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId r13 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId.LabelPhotos
            java.lang.String r6 = r13.getId()
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus r7 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus.Started
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.label = r4
            r8 = 0
            r10 = 4
            r11 = 0
            java.lang.Object r13 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.updateWorkflowStep$default(r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L4b
            goto L71
        L4b:
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.label = r3
            r3 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r3, r13)
            if (r13 != r0) goto L59
            goto L71
        L59:
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r3 = r12.this$0
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId r13 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId.LabelPhotos
            java.lang.String r4 = r13.getId()
            com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus r5 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus.Completed
            r7 = r12
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r12.label = r2
            r6 = 0
            r8 = 4
            r9 = 0
            java.lang.Object r12 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.updateWorkflowStep$default(r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L72
        L71:
            return r0
        L72:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
