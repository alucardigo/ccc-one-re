package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "imageBytes", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1", f = "FusionAICameraView.kt", i = {0}, l = {254}, m = "invokeSuspend", n = {"imageBytes"}, nl = {269}, s = {"L$0"}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
    final /* synthetic */ State<FusionAICameraHUDModel> $currentHudModelState;
    final /* synthetic */ State<FusionAICameraModel> $currentModelState;
    final /* synthetic */ State<Function2<byte[], Continuation<? super Unit>, Object>> $currentOnDataDetectorFrameState;
    final /* synthetic */ FusionAIDataDetectorFrameProcessor $dataDetectorFrameProcessor;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1(FusionAIDataDetectorFrameProcessor fusionAIDataDetectorFrameProcessor, State<FusionAICameraModel> state, State<FusionAICameraHUDModel> state2, State<? extends Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object>> state3, Continuation<? super FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1> continuation) {
        super(2, continuation);
        this.$dataDetectorFrameProcessor = fusionAIDataDetectorFrameProcessor;
        this.$currentModelState = state;
        this.$currentHudModelState = state2;
        this.$currentOnDataDetectorFrameState = state3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1 fusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1 = new FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1(this.$dataDetectorFrameProcessor, this.$currentModelState, this.$currentHudModelState, this.$currentOnDataDetectorFrameState, continuation);
        fusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1.L$0 = obj;
        return fusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(byte[] bArr, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArr = (byte[]) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FusionAIDataDetectorFrameProcessor fusionAIDataDetectorFrameProcessor = this.$dataDetectorFrameProcessor;
            final State<FusionAICameraModel> state = this.$currentModelState;
            final State<FusionAICameraHUDModel> state2 = this.$currentHudModelState;
            final State<Function2<byte[], Continuation<? super Unit>, Object>> state3 = this.$currentOnDataDetectorFrameState;
            this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
            this.label = 1;
            if (fusionAIDataDetectorFrameProcessor.onSubmit(bArr, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1.invokeSuspend$lambda$0(state, state2, state3));
                }
            }, new AnonymousClass2(this.$currentOnDataDetectorFrameState, null), this) == coroutine_suspended) {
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

    static final boolean invokeSuspend$lambda$0(State state, State state2, State state3) {
        FusionAICameraModel fusionAICameraModel = (FusionAICameraModel) state.getValue();
        return (fusionAICameraModel.resolveDataDetectorClassifications(fusionAICameraModel.detectorTriggerClassification((FusionAICameraHUDModel) state2.getValue()), (FusionAICameraHUDModel) state2.getValue()).isEmpty() || !((FusionAICameraModel) state.getValue()).isPreviewing() || ((FusionAICameraModel) state.getValue()).isRetakeMode() || state3.getValue() == null) ? false : true;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "frameBytes", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$detectorFrameHandler$1$1$2", f = "FusionAICameraView.kt", i = {0}, l = {267}, m = "invokeSuspend", n = {"frameBytes"}, nl = {268}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
        final /* synthetic */ State<Function2<byte[], Continuation<? super Unit>, Object>> $currentOnDataDetectorFrameState;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(State<? extends Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object>> state, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$currentOnDataDetectorFrameState = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$currentOnDataDetectorFrameState, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(byte[] bArr, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte[] bArr = (byte[]) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<byte[], Continuation<? super Unit>, Object> value = this.$currentOnDataDetectorFrameState.getValue();
                if (value != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                    this.label = 1;
                    if (value.invoke(bArr, this) == coroutine_suspended) {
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
}
