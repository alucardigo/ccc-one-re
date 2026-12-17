package com.cccis.cccone.rfmobilex.fusionai.viewModels;

import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: FusionAIModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIModelFactory$load$2", f = "FusionAIModelFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FusionAIModelFactory$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FusionAIModel>, Object> {
    int label;
    final /* synthetic */ FusionAIModelFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIModelFactory$load$2(FusionAIModelFactory fusionAIModelFactory, Continuation<? super FusionAIModelFactory$load$2> continuation) {
        super(2, continuation);
        this.this$0 = fusionAIModelFactory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIModelFactory$load$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FusionAIModel> continuation) {
        return ((FusionAIModelFactory$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Scope rootScope;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        KoinComponent koinComponent = this.this$0;
        if (koinComponent instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) koinComponent).getScope();
        } else {
            rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
        }
        return ((ISecureFileSystemCache) rootScope.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), null, null)).get(FusionAIViewModelKt.getFusionAIStateKey(), FusionAIModel.INSTANCE.serializer());
    }
}
