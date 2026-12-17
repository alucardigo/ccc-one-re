package androidx.camera.compose;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.camera.viewfinder.core.TransformationInfo;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroidx/camera/compose/ViewfinderArgs;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1", f = "CameraXViewfinder.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1 extends SuspendLambda implements Function2<ProduceStateScope<ViewfinderArgs>, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ImplementationMode> $currentImplementationMode$delegate;
    final /* synthetic */ SurfaceRequest $surfaceRequest;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(SurfaceRequest surfaceRequest, State<? extends ImplementationMode> state, Continuation<? super CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1> continuation) {
        super(2, continuation);
        this.$surfaceRequest = surfaceRequest;
        this.$currentImplementationMode$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1 cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1 = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(this.$surfaceRequest, this.$currentImplementationMode$delegate, continuation);
        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1.L$0 = obj;
        return cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<ViewfinderArgs> produceStateScope, Continuation<? super Unit> continuation) {
        return ((CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
            this.$surfaceRequest.addRequestCancellationListener(new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$$ExternalSyntheticLambda0(), new Runnable() { // from class: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CoroutineScopeKt.cancel$default(produceStateScope, null, 1, null);
                }
            });
            final MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
            this.$surfaceRequest.setTransformationInfoListener(new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$$ExternalSyntheticLambda0(), new SurfaceRequest.TransformationInfoListener() { // from class: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$$ExternalSyntheticLambda2
                @Override // androidx.camera.core.SurfaceRequest.TransformationInfoListener
                public final void onTransformationInfoUpdate(SurfaceRequest.TransformationInfo transformationInfo) {
                    MutableStateFlow.setValue(transformationInfo);
                }
            });
            StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final State<ImplementationMode> state = this.$currentImplementationMode$delegate;
            Flow flowTakeWhile = FlowKt.takeWhile(FlowKt.flowCombine(SnapshotStateKt.snapshotFlow(new Function0() { // from class: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CameraXViewfinderKt.CameraXViewfinder$lambda$0(state);
                }
            }), FlowKt.filterNotNull(stateFlowAsStateFlow), new AnonymousClass4(null)), new AnonymousClass5(objectRef, this.$surfaceRequest, null));
            final SurfaceRequest surfaceRequest = this.$surfaceRequest;
            this.label = 1;
            if (flowTakeWhile.collect(new FlowCollector() { // from class: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1.6
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Pair<? extends ImplementationMode, ? extends SurfaceRequest.TransformationInfo>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Pair<? extends ImplementationMode, ? extends SurfaceRequest.TransformationInfo> pair, Continuation<? super Unit> continuation) {
                    ImplementationMode implementationModeComponent1 = pair.component1();
                    SurfaceRequest.TransformationInfo transformationInfoComponent2 = pair.component2();
                    produceStateScope.setValue(new ViewfinderArgs(surfaceRequest, implementationModeComponent1, new TransformationInfo(transformationInfoComponent2.getRotationDegrees(), transformationInfoComponent2.isMirroring(), false, transformationInfoComponent2.getCropRect().left, transformationInfoComponent2.getCropRect().top, transformationInfoComponent2.getCropRect().right, transformationInfoComponent2.getCropRect().bottom)));
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: CameraXViewfinder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Landroidx/camera/viewfinder/core/ImplementationMode;", "Landroidx/camera/core/SurfaceRequest$TransformationInfo;", "implMode", "transformInfo"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$4", f = "CameraXViewfinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function3<ImplementationMode, SurfaceRequest.TransformationInfo, Continuation<? super Pair<? extends ImplementationMode, ? extends SurfaceRequest.TransformationInfo>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ImplementationMode implementationMode, SurfaceRequest.TransformationInfo transformationInfo, Continuation<? super Pair<? extends ImplementationMode, ? extends SurfaceRequest.TransformationInfo>> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = implementationMode;
            anonymousClass4.L$1 = transformationInfo;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Pair((ImplementationMode) this.L$0, (SurfaceRequest.TransformationInfo) this.L$1);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: CameraXViewfinder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Landroidx/camera/viewfinder/core/ImplementationMode;", "Landroidx/camera/core/SurfaceRequest$TransformationInfo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1$5", f = "CameraXViewfinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Pair<? extends ImplementationMode, ? extends SurfaceRequest.TransformationInfo>, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Ref.ObjectRef<ImplementationMode> $snapshotImplementationMode;
        final /* synthetic */ SurfaceRequest $surfaceRequest;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Ref.ObjectRef<ImplementationMode> objectRef, SurfaceRequest surfaceRequest, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$snapshotImplementationMode = objectRef;
            this.$surfaceRequest = surfaceRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$snapshotImplementationMode, this.$surfaceRequest, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<? extends ImplementationMode, ? extends SurfaceRequest.TransformationInfo> pair, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass5) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r3v5, types: [T, androidx.camera.viewfinder.core.ImplementationMode] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ?? r3 = (ImplementationMode) ((Pair) this.L$0).component1();
            boolean z = (this.$snapshotImplementationMode.element == null || r3 == this.$snapshotImplementationMode.element) ? false : true;
            if (z) {
                Boxing.boxBoolean(this.$surfaceRequest.invalidate());
            } else {
                this.$snapshotImplementationMode.element = r3;
            }
            return Boxing.boxBoolean(!z);
        }
    }
}
