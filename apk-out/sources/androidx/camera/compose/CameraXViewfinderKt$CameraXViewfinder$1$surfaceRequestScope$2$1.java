package androidx.camera.compose;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroidx/camera/compose/SurfaceRequestScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1", f = "CameraXViewfinder.kt", i = {}, l = {Token.TEMPLATE_LITERAL_SUBST}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1 extends SuspendLambda implements Function2<ProduceStateScope<SurfaceRequestScope>, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ViewfinderArgs> $currentArgs$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(State<ViewfinderArgs> state, Continuation<? super CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1> continuation) {
        super(2, continuation);
        this.$currentArgs$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1 cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1 = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(this.$currentArgs$delegate, continuation);
        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1.L$0 = obj;
        return cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<SurfaceRequestScope> produceStateScope, Continuation<? super Unit> continuation) {
        return ((CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
            final State<ViewfinderArgs> state = this.$currentArgs$delegate;
            this.label = 1;
            if (FlowKt.collectLatest(SnapshotStateKt.snapshotFlow(new Function0() { // from class: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1.invokeSuspend$lambda$0(state);
                }
            }), new AnonymousClass2(produceStateScope, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: CameraXViewfinder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Landroidx/camera/core/SurfaceRequest;", "Landroidx/camera/viewfinder/core/ImplementationMode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1$2", f = "CameraXViewfinder.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends SurfaceRequest, ? extends ImplementationMode>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProduceStateScope<SurfaceRequestScope> $$this$produceState;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ProduceStateScope<SurfaceRequestScope> produceStateScope, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$$this$produceState = produceStateScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$$this$produceState, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends SurfaceRequest, ? extends ImplementationMode> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<SurfaceRequest, ? extends ImplementationMode>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<SurfaceRequest, ? extends ImplementationMode> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    SurfaceRequest surfaceRequest = (SurfaceRequest) pair.component1();
                    ImplementationMode implementationMode = (ImplementationMode) pair.component2();
                    if (!CameraXViewfinderKt.canSupport(this.$$this$produceState.getValue(), surfaceRequest, implementationMode)) {
                        this.$$this$produceState.setValue(SurfaceRequestScope.INSTANCE.createFrom(surfaceRequest, implementationMode));
                    }
                    SurfaceRequestScope value = this.$$this$produceState.getValue();
                    Channel<SurfaceRequest> requestChannel = value != null ? value.getRequestChannel() : null;
                    if (requestChannel == null) {
                        throw new IllegalStateException("Surface request channel should not be null".toString());
                    }
                    this.label = 1;
                    if (requestChannel.send(surfaceRequest, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (ClosedSendChannelException unused) {
            }
            return Unit.INSTANCE;
        }
    }

    static final Pair invokeSuspend$lambda$0(State state) {
        return new Pair(CameraXViewfinderKt.CameraXViewfinder$lambda$3$0(state).getSurfaceRequest(), CameraXViewfinderKt.CameraXViewfinder$lambda$3$0(state).getImplementationMode());
    }
}
