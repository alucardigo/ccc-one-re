package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.ImageBitmap;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1", f = "TimeClockSelectRepairOrderView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $guid;
    final /* synthetic */ MutableState<ImageBitmap> $photo$delegate;
    final /* synthetic */ TimeClockRepairOrderViewModel $rowViewModel;
    final /* synthetic */ CoroutineScope $scope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1(String str, TimeClockRepairOrderViewModel timeClockRepairOrderViewModel, MutableState<ImageBitmap> mutableState, CoroutineScope coroutineScope, Continuation<? super TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1> continuation) {
        super(2, continuation);
        this.$guid = str;
        this.$rowViewModel = timeClockRepairOrderViewModel;
        this.$photo$delegate = mutableState;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1(this.$guid, this.$rowViewModel, this.$photo$delegate, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$2(this.$photo$delegate) == null && (str = this.$guid) != null) {
                TimeClockRepairOrderViewModel timeClockRepairOrderViewModel = this.$rowViewModel;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<ImageBitmap> mutableState = this.$photo$delegate;
                timeClockRepairOrderViewModel.loadImage(new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1.invokeSuspend$lambda$0(coroutineScope, str, mutableState, (byte[]) obj2);
                    }
                }, new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Unit.INSTANCE;
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static final Unit invokeSuspend$lambda$0(CoroutineScope coroutineScope, String str, MutableState mutableState, byte[] bArr) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1$1$1(str, bArr, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }
}
