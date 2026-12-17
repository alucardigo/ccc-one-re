package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$7$1", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<PhotoClassificationResult> $photoClassificationResult$delegate;
    final /* synthetic */ State<PhotoClassificationResult> $viewModelPhotoClassificationResult$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewKt$FusionAICameraView$7$1(State<PhotoClassificationResult> state, MutableState<PhotoClassificationResult> mutableState, Continuation<? super FusionAICameraViewKt$FusionAICameraView$7$1> continuation) {
        super(2, continuation);
        this.$viewModelPhotoClassificationResult$delegate = state;
        this.$photoClassificationResult$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewKt$FusionAICameraView$7$1(this.$viewModelPhotoClassificationResult$delegate, this.$photoClassificationResult$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$photoClassificationResult$delegate.setValue(FusionAICameraViewKt.FusionAICameraView$lambda$63(this.$viewModelPhotoClassificationResult$delegate));
        return Unit.INSTANCE;
    }
}
