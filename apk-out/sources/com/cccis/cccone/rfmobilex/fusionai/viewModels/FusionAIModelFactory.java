package com.cccis.cccone.rfmobilex.fusionai.viewModels;

import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: FusionAIModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModelFactory;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "load", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel;", "load$fusionai", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInstance", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIModelFactory implements KoinComponent {

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIModelFactory", f = "FusionAIModelFactory.kt", i = {}, l = {22}, m = "createInstance", n = {}, nl = {24}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIModelFactory.this.createInstance(this);
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final Object load$fusionai(Continuation<? super FusionAIModel> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new FusionAIModelFactory$load$2(this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object createInstance(Continuation<? super FusionAIModel> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLoad$fusionai = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoad$fusionai);
            anonymousClass1.label = 1;
            objLoad$fusionai = load$fusionai(anonymousClass1);
            if (objLoad$fusionai == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLoad$fusionai);
        }
        FusionAIModel fusionAIModel = (FusionAIModel) objLoad$fusionai;
        return fusionAIModel == null ? new FusionAIModel(CollectionsKt.listOf((Object[]) new FusionAIAgentModel[]{new FusionAIAgentModel(FusionAIAgentType.JumpstartAgent, "Jumpstart a file", "from a video"), new FusionAIAgentModel(FusionAIAgentType.InvoiceAgent, "Scan an invoice", "to receive parts"), new FusionAIAgentModel(FusionAIAgentType.TasksAgent, "Show my tasks", "which are upcoming")}), CollectionsKt.emptyList(), (FusionAIAgentType) null, (String) null, 12, (DefaultConstructorMarker) null) : fusionAIModel;
    }
}
