package com.cccis.cccone.app.camera.fusionai.models;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.models.ModelFileHelper$Companion", f = "AndroidAutoLabelAIModel.kt", i = {0}, l = {36}, m = "processBundledModel", n = {"modelPackageService"}, nl = {41}, s = {"L$0"}, v = 2)
final class ModelFileHelper$Companion$processBundledModel$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ModelFileHelper.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelFileHelper$Companion$processBundledModel$1(ModelFileHelper.Companion companion, Continuation<? super ModelFileHelper$Companion$processBundledModel$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.processBundledModel(this);
    }
}
