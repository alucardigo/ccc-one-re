package androidx.camera.viewfinder.compose;

import androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceCoroutineScope;
import androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceHolder;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Viewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceCoroutineScope;", "viewfinderSurfaceHolder", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceHolder;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.camera.viewfinder.compose.ViewfinderKt$Viewfinder$1$2$1$1", f = "Viewfinder.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ViewfinderKt$Viewfinder$1$2$1$1 extends SuspendLambda implements Function3<ViewfinderSurfaceCoroutineScope, ViewfinderSurfaceHolder, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $canTransformSurface$delegate;
    final /* synthetic */ ViewfinderInitScopeImpl $viewfinderInitScope;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewfinderKt$Viewfinder$1$2$1$1(ViewfinderInitScopeImpl viewfinderInitScopeImpl, MutableState<Boolean> mutableState, Continuation<? super ViewfinderKt$Viewfinder$1$2$1$1> continuation) {
        super(3, continuation);
        this.$viewfinderInitScope = viewfinderInitScopeImpl;
        this.$canTransformSurface$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(ViewfinderSurfaceCoroutineScope viewfinderSurfaceCoroutineScope, ViewfinderSurfaceHolder viewfinderSurfaceHolder, Continuation<? super Unit> continuation) {
        ViewfinderKt$Viewfinder$1$2$1$1 viewfinderKt$Viewfinder$1$2$1$1 = new ViewfinderKt$Viewfinder$1$2$1$1(this.$viewfinderInitScope, this.$canTransformSurface$delegate, continuation);
        viewfinderKt$Viewfinder$1$2$1$1.L$0 = viewfinderSurfaceHolder;
        return viewfinderKt$Viewfinder$1$2$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewfinderSurfaceHolder viewfinderSurfaceHolder = (ViewfinderSurfaceHolder) this.L$0;
            ViewfinderKt.Viewfinder$lambda$0$3(this.$canTransformSurface$delegate, true);
            this.label = 1;
            if (this.$viewfinderInitScope.dispatchOnSurfaceSession(viewfinderSurfaceHolder.getRefCountedSurface(), this) == coroutine_suspended) {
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
