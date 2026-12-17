package com.cccis.cccone.rfmobilex.fusionai.viewModels;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: FusionAIViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel$uploadArtifact$2", f = "FusionAIViewModel.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, nl = {120}, s = {}, v = 2)
final class FusionAIViewModel$uploadArtifact$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionAIArtifact $artifact;
    int label;
    final /* synthetic */ FusionAIViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIViewModel$uploadArtifact$2(FusionAIArtifact fusionAIArtifact, FusionAIViewModel fusionAIViewModel, Continuation<? super FusionAIViewModel$uploadArtifact$2> continuation) {
        super(2, continuation);
        this.$artifact = fusionAIArtifact;
        this.this$0 = fusionAIViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIViewModel$uploadArtifact$2(this.$artifact, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIViewModel$uploadArtifact$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] byteData = this.$artifact.getByteData();
            if (byteData != null) {
                this.this$0.getFileSystemCache().setBytes(this.$artifact.getId(), byteData);
            }
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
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
