package androidx.camera.compose;

import androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/camera/viewfinder/core/ViewfinderSurfaceSessionScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1", f = "CameraXViewfinder.kt", i = {0, 0, 1, 1}, l = {212, 229}, m = "invokeSuspend", n = {"$this$onSurfaceSession", "$this$invokeSuspend_u24lambda_u240", "$this$onSurfaceSession", "$this$invokeSuspend_u24lambda_u240"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
final class CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1 extends SuspendLambda implements Function2<ViewfinderSurfaceSessionScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SurfaceRequestScope $scope;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1(SurfaceRequestScope surfaceRequestScope, Continuation<? super CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$scope = surfaceRequestScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1 cameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1 = new CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1(this.$scope, continuation);
        cameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1.L$0 = obj;
        return cameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ViewfinderSurfaceSessionScope viewfinderSurfaceSessionScope, Continuation<? super Unit> continuation) {
        return ((CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1) create(viewfinderSurfaceSessionScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a4  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.isActive(r2) == false) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a4 -> B:22:0x00a7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L2e
            if (r2 != r3) goto L26
            java.lang.Object r2 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.L$1
            androidx.camera.compose.SurfaceRequestScope r5 = (androidx.camera.compose.SurfaceRequestScope) r5
            java.lang.Object r6 = r0.L$0
            androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope r6 = (androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope) r6
            kotlin.ResultKt.throwOnFailure(r20)
            r18 = r6
            r6 = r2
            r2 = r18
            goto La7
        L26:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2e:
            java.lang.Object r2 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.L$1
            androidx.camera.compose.SurfaceRequestScope r5 = (androidx.camera.compose.SurfaceRequestScope) r5
            java.lang.Object r6 = r0.L$0
            androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope r6 = (androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope) r6
            kotlin.ResultKt.throwOnFailure(r20)
            r7 = r20
            r11 = r6
        L40:
            r9 = r5
            goto L65
        L42:
            kotlin.ResultKt.throwOnFailure(r20)
            java.lang.Object r2 = r0.L$0
            androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope r2 = (androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope) r2
            androidx.camera.compose.SurfaceRequestScope r5 = r0.$scope
            kotlinx.coroutines.channels.Channel r6 = r5.getRequestChannel()
            kotlinx.coroutines.channels.ChannelIterator r6 = r6.iterator()
        L53:
            r0.L$0 = r2
            r0.L$1 = r5
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r7 = r6.hasNext(r0)
            if (r7 != r1) goto L62
            goto La3
        L62:
            r11 = r2
            r2 = r6
            goto L40
        L65:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
            if (r5 == 0) goto Lb0
            java.lang.Object r5 = r2.next()
            r10 = r5
            androidx.camera.core.SurfaceRequest r10 = (androidx.camera.core.SurfaceRequest) r10
            r12 = r11
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$cancellationWatcherJob$1 r5 = new androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$cancellationWatcherJob$1
            r6 = 0
            r5.<init>(r10, r6)
            r15 = r5
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r16 = 3
            r17 = 0
            r13 = 0
            r14 = 0
            kotlinx.coroutines.Job r12 = kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
            kotlinx.coroutines.NonCancellable r5 = kotlinx.coroutines.NonCancellable.INSTANCE
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1 r8 = new androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1$1$1
            r8.<init>(r9, r10, r11, r12, r13)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r0.L$0 = r11
            r0.L$1 = r9
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r8, r0)
            if (r5 != r1) goto La4
        La3:
            return r1
        La4:
            r6 = r2
            r5 = r9
            r2 = r11
        La7:
            r7 = r2
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r7)
            if (r7 != 0) goto L53
        Lb0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
