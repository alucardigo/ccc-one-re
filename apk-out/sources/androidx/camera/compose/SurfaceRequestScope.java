package androidx.camera.compose;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.camera.viewfinder.core.ViewfinderSurfaceRequest;
import androidx.core.util.Consumer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\r\u001a\u00020\u000e*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Landroidx/camera/compose/SurfaceRequestScope;", "", "viewfinderSurfaceRequest", "Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;", "<init>", "(Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;)V", "getViewfinderSurfaceRequest", "()Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;", "requestChannel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/camera/core/SurfaceRequest;", "getRequestChannel", "()Lkotlinx/coroutines/channels/Channel;", "provideSurfaceAndWaitForCompletion", "Landroidx/camera/core/SurfaceRequest$Result;", "surface", "Landroid/view/Surface;", "(Landroidx/camera/core/SurfaceRequest;Landroid/view/Surface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "", "canSupport", "", "surfaceRequest", "implementationMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "Companion", "camera-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SurfaceRequestScope {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Channel<SurfaceRequest> requestChannel = ChannelKt.Channel$default(0, null, new Function1() { // from class: androidx.camera.compose.SurfaceRequestScope$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SurfaceRequestScope.requestChannel$lambda$0((SurfaceRequest) obj);
        }
    }, 2, null);
    private final ViewfinderSurfaceRequest viewfinderSurfaceRequest;

    public SurfaceRequestScope(ViewfinderSurfaceRequest viewfinderSurfaceRequest) {
        this.viewfinderSurfaceRequest = viewfinderSurfaceRequest;
    }

    public final ViewfinderSurfaceRequest getViewfinderSurfaceRequest() {
        return this.viewfinderSurfaceRequest;
    }

    public final Channel<SurfaceRequest> getRequestChannel() {
        return this.requestChannel;
    }

    static final Unit requestChannel$lambda$0(SurfaceRequest surfaceRequest) {
        surfaceRequest.willNotProvideSurface();
        return Unit.INSTANCE;
    }

    public final void complete() {
        SendChannel.close$default(this.requestChannel, null, 1, null);
    }

    public final boolean canSupport(SurfaceRequest surfaceRequest, ImplementationMode implementationMode) {
        return this.viewfinderSurfaceRequest.getWidth() == surfaceRequest.getResolution().getWidth() && this.viewfinderSurfaceRequest.getHeight() == surfaceRequest.getResolution().getHeight() && this.viewfinderSurfaceRequest.getImplementationMode() == implementationMode;
    }

    /* JADX INFO: compiled from: CameraXViewfinder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Landroidx/camera/compose/SurfaceRequestScope$Companion;", "", "<init>", "()V", "createFrom", "Landroidx/camera/compose/SurfaceRequestScope;", "surfaceRequest", "Landroidx/camera/core/SurfaceRequest;", "implementationMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "camera-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SurfaceRequestScope createFrom(SurfaceRequest surfaceRequest, ImplementationMode implementationMode) {
            int width = surfaceRequest.getResolution().getWidth();
            int height = surfaceRequest.getResolution().getHeight();
            StringBuilder sb = new StringBuilder("CXSurfaceRequest-");
            String str = String.format("%x", Arrays.copyOf(new Object[]{Integer.valueOf(surfaceRequest.hashCode())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            return new SurfaceRequestScope(new ViewfinderSurfaceRequest(width, height, implementationMode, sb.toString()));
        }
    }

    public final Object provideSurfaceAndWaitForCompletion(SurfaceRequest surfaceRequest, Surface surface, Continuation<? super SurfaceRequest.Result> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        surfaceRequest.provideSurface(surface, new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$$ExternalSyntheticLambda0(), new Consumer() { // from class: androidx.camera.compose.SurfaceRequestScope$provideSurfaceAndWaitForCompletion$2$2
            @Override // androidx.core.util.Consumer
            public final void accept(SurfaceRequest.Result result) {
                CancellableContinuation<SurfaceRequest.Result> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m12054constructorimpl(result));
            }
        });
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: androidx.camera.compose.SurfaceRequestScope$provideSurfaceAndWaitForCompletion$2$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
