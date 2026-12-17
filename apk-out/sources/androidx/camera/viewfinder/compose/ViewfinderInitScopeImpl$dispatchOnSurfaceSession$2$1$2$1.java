package androidx.camera.viewfinder.compose;

import androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope;
import androidx.camera.viewfinder.core.impl.ViewfinderSurfaceSessionImpl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Viewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.camera.viewfinder.compose.ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1", f = "Viewfinder.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ViewfinderSurfaceSessionScope, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ ViewfinderSurfaceSessionImpl $surfaceSession;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1(Function2<? super ViewfinderSurfaceSessionScope, ? super Continuation<? super Unit>, ? extends Object> function2, ViewfinderSurfaceSessionImpl viewfinderSurfaceSessionImpl, Continuation<? super ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$surfaceSession = viewfinderSurfaceSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1 viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1 = new ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1(this.$block, this.$surfaceSession, continuation);
        viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1.L$0 = obj;
        return viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1$receiver$1 viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1$receiver$1 = new ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1$receiver$1((CoroutineScope) this.L$0, this.$surfaceSession);
            Function2<ViewfinderSurfaceSessionScope, Continuation<? super Unit>, Object> function2 = this.$block;
            this.label = 1;
            if (function2.invoke(viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1$receiver$1, this) == coroutine_suspended) {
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
