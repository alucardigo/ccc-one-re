package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1", f = "TimeClockSelectRepairOrderView.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, nl = {388}, s = {}, v = 2)
final class TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $bytes;
    final /* synthetic */ String $guid;
    final /* synthetic */ MutableState<ImageBitmap> $photo$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1(String str, byte[] bArr, MutableState<ImageBitmap> mutableState, Continuation<? super TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1> continuation) {
        super(2, continuation);
        this.$guid = str;
        this.$bytes = bArr;
        this.$photo$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1(this.$guid, this.$bytes, this.$photo$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getDefault(), new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1$bmp$1(this.$bytes, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ImageBitmap imageBitmap = (ImageBitmap) obj;
        if (imageBitmap != null) {
            TimeClockSelectRepairOrderViewKt.imageCache.put(this.$guid, imageBitmap);
        }
        this.$photo$delegate.setValue(imageBitmap);
        return Unit.INSTANCE;
    }
}
