package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModel;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onSkipLeft$1$1", f = "FastPhotoCameraFragment.kt", i = {0, 0}, l = {442}, m = "invokeSuspend", n = {"prevItem", "$i$a$-let-FastPhotoCameraFragment$onSkipLeft$1$1$1"}, nl = {443}, s = {"L$1", "I$0"}, v = 2)
final class FastPhotoCameraFragment$onSkipLeft$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isManual;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FastPhotoCameraFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FastPhotoCameraFragment$onSkipLeft$1$1(FastPhotoCameraFragment fastPhotoCameraFragment, boolean z, Continuation<? super FastPhotoCameraFragment$onSkipLeft$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fastPhotoCameraFragment;
        this.$isManual = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FastPhotoCameraFragment$onSkipLeft$1$1(this.this$0, this.$isManual, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FastPhotoCameraFragment$onSkipLeft$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FastPhotoCameraFragment fastPhotoCameraFragment;
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FastPhotoCaptureViewModel fastPhotoCaptureViewModel2 = this.this$0.viewModel;
            if (fastPhotoCaptureViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fastPhotoCaptureViewModel2 = null;
            }
            FastPhotoCaptureItemModel fastPhotoCaptureItemModelMoveToPreviousItem$default = FastPhotoCaptureViewModel.moveToPreviousItem$default(fastPhotoCaptureViewModel2, false, 1, null);
            if (fastPhotoCaptureItemModelMoveToPreviousItem$default != null) {
                FastPhotoCameraFragment fastPhotoCameraFragment2 = this.this$0;
                this.L$0 = fastPhotoCameraFragment2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(fastPhotoCaptureItemModelMoveToPreviousItem$default);
                this.I$0 = 0;
                this.label = 1;
                if (fastPhotoCameraFragment2.renderUI(fastPhotoCaptureItemModelMoveToPreviousItem$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fastPhotoCameraFragment = fastPhotoCameraFragment2;
            }
            if (this.$isManual) {
                this.this$0.getAnalytics().mo11316track(FastPhotoManualBackward.INSTANCE);
            }
            fastPhotoCaptureViewModel = this.this$0.viewModel;
            if (fastPhotoCaptureViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fastPhotoCaptureViewModel = null;
            }
            FastPhotoCaptureItemModel value = fastPhotoCaptureViewModel.getCurrentItem().getValue();
            Tracer.traceDebug("Skipping to previous photo.  " + (value != null ? value.getLabel() : null), new Object[0]);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fastPhotoCameraFragment = (FastPhotoCameraFragment) this.L$0;
        ResultKt.throwOnFailure(obj);
        fastPhotoCameraFragment.shutterReleasedCount = 0;
        if (this.$isManual) {
            this.this$0.getAnalytics().mo11316track(FastPhotoManualBackward.INSTANCE);
        }
        fastPhotoCaptureViewModel = this.this$0.viewModel;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        FastPhotoCaptureItemModel value2 = fastPhotoCaptureViewModel.getCurrentItem().getValue();
        if (value2 != null) {
        }
        Tracer.traceDebug("Skipping to previous photo.  " + (value2 != null ? value2.getLabel() : null), new Object[0]);
        return Unit.INSTANCE;
    }
}
