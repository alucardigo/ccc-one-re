package com.cccis.cccone.rfmobilex.fusionai.models;

import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$loadModel$2", f = "FusionAIModelLoader.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, nl = {305}, s = {}, v = 2)
final class FusionAIModelLoader$loadModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Path $downloadedModelPath;
    final /* synthetic */ Path $localFilePath;
    int label;
    final /* synthetic */ FusionAIModelLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIModelLoader$loadModel$2(FusionAIModelLoader fusionAIModelLoader, Path path, Path path2, Continuation<? super FusionAIModelLoader$loadModel$2> continuation) {
        super(2, continuation);
        this.this$0 = fusionAIModelLoader;
        this.$localFilePath = path;
        this.$downloadedModelPath = path2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIModelLoader$loadModel$2(this.this$0, this.$localFilePath, this.$downloadedModelPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIModelLoader$loadModel$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object objCacheLocalModel$default = FusionAIModelLoader.cacheLocalModel$default(this.this$0, this.$localFilePath, this.$downloadedModelPath, false, this, 4, null);
                this = objCacheLocalModel$default;
                if (objCacheLocalModel$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("Failed to cache local model bytes to " + this.$downloadedModelPath, e);
        }
        return Unit.INSTANCE;
    }
}
