package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onDismissed$1$1", f = "FusionAIJumpstartViewModel.kt", i = {0}, l = {68}, m = "invokeSuspend", n = {"json"}, nl = {69}, s = {"L$0"}, v = 2)
final class FusionAIJumpstartViewModel$onDismissed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $it;
    Object L$0;
    int label;
    final /* synthetic */ FusionAIJumpstartViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIJumpstartViewModel$onDismissed$1$1(FusionAIJumpstartViewModel fusionAIJumpstartViewModel, String str, Continuation<? super FusionAIJumpstartViewModel$onDismissed$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fusionAIJumpstartViewModel;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIJumpstartViewModel$onDismissed$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIJumpstartViewModel$onDismissed$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String json = this.this$0.getModel().getValue().toJson();
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Saving Jumpstart State: " + json, null, 2, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(json);
            this.label = 1;
            if (this.this$0.parent.saveFusionSession(this.$it, json, this) == coroutine_suspended) {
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
