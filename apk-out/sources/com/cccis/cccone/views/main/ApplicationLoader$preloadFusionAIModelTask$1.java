package com.cccis.cccone.views.main;

import com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ApplicationLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.main.ApplicationLoader$preloadFusionAIModelTask$1", f = "ApplicationLoader.kt", i = {0}, l = {125}, m = "invokeSuspend", n = {"fusionAIModelLoader"}, nl = {126}, s = {"L$0"}, v = 2)
final class ApplicationLoader$preloadFusionAIModelTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ApplicationLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplicationLoader$preloadFusionAIModelTask$1(ApplicationLoader applicationLoader, Continuation<? super ApplicationLoader$preloadFusionAIModelTask$1> continuation) {
        super(2, continuation);
        this.this$0 = applicationLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplicationLoader$preloadFusionAIModelTask$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ApplicationLoader$preloadFusionAIModelTask$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Scope rootScope;
        Class<FusionAIModelLoader> cls;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KoinComponent koinComponent = this.this$0;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    cls = FusionAIModelLoader.class;
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    cls = FusionAIModelLoader.class;
                }
                FusionAIModelLoader fusionAIModelLoader = (FusionAIModelLoader) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(fusionAIModelLoader);
                this.label = 1;
                if (fusionAIModelLoader.downloadPendingModels(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("Failed to preload Fusion AI models", KMPErrorFactory.INSTANCE.createError(e));
        }
        return Unit.INSTANCE;
    }
}
