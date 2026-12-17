package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.NavHostController;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onBuildEstimateFailed$1$1", f = "JumpstartActivity.kt", i = {}, l = {TypedValues.PositionType.TYPE_SIZE_PERCENT}, m = "invokeSuspend", n = {}, nl = {TypedValues.PositionType.TYPE_PERCENT_Y}, s = {}, v = 2)
final class JumpstartActivity$onBuildEstimateFailed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $closeSession;
    final /* synthetic */ Exception $ex;
    final /* synthetic */ NavHostController $navController;
    int label;
    final /* synthetic */ JumpstartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JumpstartActivity$onBuildEstimateFailed$1$1(Exception exc, NavHostController navHostController, JumpstartActivity jumpstartActivity, boolean z, Continuation<? super JumpstartActivity$onBuildEstimateFailed$1$1> continuation) {
        super(2, continuation);
        this.$ex = exc;
        this.$navController = navHostController;
        this.this$0 = jumpstartActivity;
        this.$closeSession = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JumpstartActivity$onBuildEstimateFailed$1$1(this.$ex, this.$navController, this.this$0, this.$closeSession, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JumpstartActivity$onBuildEstimateFailed$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(this.$ex)) {
                Boxing.boxBoolean(this.$navController.popBackStack());
            } else {
                this.label = 1;
                if (JumpstartActivity.dismissJumpstart$default(this.this$0, false, false, null, this.$closeSession, this, 6, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
