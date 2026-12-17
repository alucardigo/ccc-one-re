package com.cccis.cccone.xrfmobile.services.aiModelPackage;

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

/* JADX INFO: compiled from: ModelPackageService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/io/files/Path;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$modelsRoot$1", f = "ModelPackageService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ModelPackageService$downloadModelBytes$modelsRoot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Path>, Object> {
    int label;
    final /* synthetic */ ModelPackageService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelPackageService$downloadModelBytes$modelsRoot$1(ModelPackageService modelPackageService, Continuation<? super ModelPackageService$downloadModelBytes$modelsRoot$1> continuation) {
        super(2, continuation);
        this.this$0 = modelPackageService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelPackageService$downloadModelBytes$modelsRoot$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Path> continuation) {
        return ((ModelPackageService$downloadModelBytes$modelsRoot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.ensureModelsRoot();
    }
}
