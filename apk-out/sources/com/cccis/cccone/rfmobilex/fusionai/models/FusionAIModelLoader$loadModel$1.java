package com.cccis.cccone.rfmobilex.fusionai.models;

import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader", f = "FusionAIModelLoader.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {191, TypedValues.CycleType.TYPE_VISIBILITY, ComposerKt.providerValuesKey, 227, 249, 302}, m = "loadModel$fusionai", n = {"packageId", "localFilePath", "modelsRoot", "dir", "outputFile", "downloadedModelPath", "downloadedModelExists", "skipDownload", "$this$loadModel_u24lambda_u240", "deleteLocalFileAfterDecrypt", "modelLoadStart", "$i$a$-runCatching-FusionAIModelLoader$loadModel$modelDir$1", "packageId", "localFilePath", "modelsRoot", "dir", "outputFile", "downloadedModelPath", "downloadedModelExists", "skipDownload", "$this$loadModel_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "deleteLocalFileAfterDecrypt", "modelLoadStart", "$i$a$-runCatching-FusionAIModelLoader$loadModel$modelDir$1", "$i$f$withLock", "packageId", "localFilePath", "modelsRoot", "dir", "outputFile", "downloadedModelPath", "downloadedModelExists", "skipDownload", "$this$loadModel_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "modelPackageKey", "downloadedFile", "deleteLocalFileAfterDecrypt", "modelLoadStart", "$i$a$-runCatching-FusionAIModelLoader$loadModel$modelDir$1", "$i$f$withLock", "$i$a$-withLock$default-FusionAIModelLoader$loadModel$modelDir$1$1", "attempt", "packageId", "localFilePath", "modelsRoot", "dir", "outputFile", "downloadedModelPath", "downloadedModelExists", "skipDownload", "$this$loadModel_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "modelPackageKey", "downloadedFile", "inputFile", "deleteLocalFileAfterDecrypt", "modelLoadStart", "$i$a$-runCatching-FusionAIModelLoader$loadModel$modelDir$1", "$i$f$withLock", "$i$a$-withLock$default-FusionAIModelLoader$loadModel$modelDir$1$1", "attempt", "packageId", "localFilePath", "modelsRoot", "dir", "outputFile", "downloadedModelPath", "downloadedModelExists", "skipDownload", "$this$loadModel_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "outputFileExt", "deleteLocalFileAfterDecrypt", "modelLoadStart", "$i$a$-runCatching-FusionAIModelLoader$loadModel$modelDir$1", "$i$f$withLock", "$i$a$-withLock$default-FusionAIModelLoader$loadModel$modelDir$1$1", "packageId", "localFilePath", "modelsRoot", "dir", "outputFile", "downloadedModelPath", "downloadedModelExists", "skipDownload", "modelDir", "deleteLocalFileAfterDecrypt", "modelLoadStart"}, nl = {398, TypedValues.CycleType.TYPE_ALPHA, 216, 228, 279, 311}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "J$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "Z$0", "J$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0", "J$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0"}, v = 2)
final class FusionAIModelLoader$loadModel$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FusionAIModelLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIModelLoader$loadModel$1(FusionAIModelLoader fusionAIModelLoader, Continuation<? super FusionAIModelLoader$loadModel$1> continuation) {
        super(continuation);
        this.this$0 = fusionAIModelLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadModel$fusionai(null, null, false, this);
    }
}
