package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAIClassificationIndicatorView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1", f = "FusionAIClassificationIndicatorView.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, nl = {146}, s = {}, v = 2)
final class FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $activeSegmentIndex;
    final /* synthetic */ MutableState<Boolean> $isBlinking$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1(Integer num, MutableState<Boolean> mutableState, Continuation<? super FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1> continuation) {
        super(2, continuation);
        this.$activeSegmentIndex = num;
        this.$isBlinking$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1(this.$activeSegmentIndex, this.$isBlinking$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0035 -> B:16:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0037
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L38
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Integer r6 = r5.$activeSegmentIndex
            androidx.compose.runtime.MutableState<java.lang.Boolean> r1 = r5.$isBlinking$delegate
            if (r6 != 0) goto L27
            r5 = 0
            com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt.access$SegmentedCircleBorder_vfSGFXk$lambda$2(r1, r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L27:
            com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt.access$SegmentedCircleBorder_vfSGFXk$lambda$2(r1, r2)
        L2a:
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            r3 = 400(0x190, double:1.976E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L38
            return r0
        L38:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r6 = r5.$isBlinking$delegate
            boolean r1 = com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt.access$SegmentedCircleBorder_vfSGFXk$lambda$1(r6)
            r1 = r1 ^ r2
            com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt.access$SegmentedCircleBorder_vfSGFXk$lambda$2(r6, r1)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
