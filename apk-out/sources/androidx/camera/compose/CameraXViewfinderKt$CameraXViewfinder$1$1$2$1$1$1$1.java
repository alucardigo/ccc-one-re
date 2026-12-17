package androidx.camera.compose;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1", f = "CameraXViewfinder.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ ViewfinderSurfaceSessionScope $$this$onSurfaceSession;
    final /* synthetic */ Job $cancellationWatcherJob;
    final /* synthetic */ SurfaceRequest $surfaceRequest;
    final /* synthetic */ SurfaceRequestScope $this_with;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1(SurfaceRequestScope surfaceRequestScope, SurfaceRequest surfaceRequest, ViewfinderSurfaceSessionScope viewfinderSurfaceSessionScope, Job job, Continuation<? super CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$this_with = surfaceRequestScope;
        this.$surfaceRequest = surfaceRequest;
        this.$$this$onSurfaceSession = viewfinderSurfaceSessionScope;
        this.$cancellationWatcherJob = job;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1(this.$this_with, this.$surfaceRequest, this.$$this$onSurfaceSession, this.$cancellationWatcherJob, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$this_with.provideSurfaceAndWaitForCompletion(this.$surfaceRequest, this.$$this$onSurfaceSession.getSurface(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Job.cancel$default(this.$cancellationWatcherJob, (CancellationException) null, 1, (Object) null);
        return ((SurfaceRequest.Result) obj).getResultCode() == 3 ? Boxing.boxBoolean(this.$surfaceRequest.invalidate()) : Unit.INSTANCE;
    }
}
