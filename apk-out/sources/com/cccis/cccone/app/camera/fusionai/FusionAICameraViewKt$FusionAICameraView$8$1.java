package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$8$1", f = "FusionAICameraView.kt", i = {0, 0}, l = {319}, m = "invokeSuspend", n = {Constants.IPC_BUNDLE_KEY_SEND_ERROR, "$i$a$-let-FusionAICameraViewKt$FusionAICameraView$8$1$1"}, nl = {324}, s = {"L$1", "I$0"}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<CameraPresentationError> $pendingCameraError$delegate;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewKt$FusionAICameraView$8$1(MutableState<CameraPresentationError> mutableState, ApplicationDialog applicationDialog, Continuation<? super FusionAICameraViewKt$FusionAICameraView$8$1> continuation) {
        super(2, continuation);
        this.$pendingCameraError$delegate = mutableState;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewKt$FusionAICameraView$8$1(this.$pendingCameraError$delegate, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<CameraPresentationError> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CameraPresentationError cameraPresentationErrorFusionAICameraView$lambda$32 = FusionAICameraViewKt.FusionAICameraView$lambda$32(this.$pendingCameraError$delegate);
            if (cameraPresentationErrorFusionAICameraView$lambda$32 != null) {
                ApplicationDialog applicationDialog = this.$appDialog;
                MutableState<CameraPresentationError> mutableState2 = this.$pendingCameraError$delegate;
                Throwable throwable = cameraPresentationErrorFusionAICameraView$lambda$32.getThrowable();
                String message = cameraPresentationErrorFusionAICameraView$lambda$32.getMessage();
                String title = cameraPresentationErrorFusionAICameraView$lambda$32.getTitle();
                this.L$0 = mutableState2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(cameraPresentationErrorFusionAICameraView$lambda$32);
                this.I$0 = 0;
                this.label = 1;
                if (ApplicationDialog_AsyncKt.displayErrorAsync(applicationDialog, throwable, message, title, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState = mutableState2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState = (MutableState) this.L$0;
        ResultKt.throwOnFailure(obj);
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }
}
