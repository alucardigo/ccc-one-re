package com.cccis.cccone.app.camera.fusionai;

import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ContentType.Image.TYPE, ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1", f = "WorkfileFusionAICameraView.kt", i = {0}, l = {155}, m = "invokeSuspend", n = {ContentType.Image.TYPE}, nl = {156}, s = {"L$0"}, v = 2)
final class WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkfileFusionAICameraViewModel $viewModel;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, Continuation<? super WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1> continuation) {
        super(2, continuation);
        this.$viewModel = workfileFusionAICameraViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(this.$viewModel, continuation);
        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1.L$0 = obj;
        return workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(byte[] bArr, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArr = (byte[]) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
            this.label = 1;
            if (this.$viewModel.onDataDetectorFrame(bArr, this) == coroutine_suspended) {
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
