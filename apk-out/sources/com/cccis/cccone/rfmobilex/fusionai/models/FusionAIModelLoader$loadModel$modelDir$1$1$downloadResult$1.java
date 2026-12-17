package com.cccis.cccone.rfmobilex.fusionai.models;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.xrfmobile.core.exceptions.ExceptionUtilKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "Lkotlinx/io/files/Path;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$loadModel$modelDir$1$1$downloadResult$1", f = "FusionAIModelLoader.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, nl = {ComposerKt.referenceKey}, s = {}, v = 2)
final class FusionAIModelLoader$loadModel$modelDir$1$1$downloadResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends Path, ? extends String, ? extends String>>, Object> {
    final /* synthetic */ String $packageId;
    final /* synthetic */ Ref.BooleanRef $skipDownload;
    final /* synthetic */ FusionAIModelLoader $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIModelLoader$loadModel$modelDir$1$1$downloadResult$1(FusionAIModelLoader fusionAIModelLoader, String str, Ref.BooleanRef booleanRef, Continuation<? super FusionAIModelLoader$loadModel$modelDir$1$1$downloadResult$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = fusionAIModelLoader;
        this.$packageId = str;
        this.$skipDownload = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIModelLoader$loadModel$modelDir$1$1$downloadResult$1(this.$this_runCatching, this.$packageId, this.$skipDownload, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends Path, ? extends String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<Path, String, String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<Path, String, String>> continuation) {
        return ((FusionAIModelLoader$loadModel$modelDir$1$1$downloadResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws FusionAIModelLoadError.DownloadFailed {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$this_runCatching.downloadModel(this.$packageId, this.$skipDownload.element, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Triple) obj;
        } catch (Throwable th) {
            if (ExceptionUtilKt.isCancellationError(th)) {
                throw th;
            }
            throw new FusionAIModelLoadError.DownloadFailed("Failed to download model package " + this.$packageId + " from network", th);
        }
    }
}
