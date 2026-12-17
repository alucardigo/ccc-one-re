package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeCardDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$TimeCardDetailView$2$1", f = "TimeCardDetailView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class TimeCardDetailViewKt$TimeCardDetailView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Job> $dateChangeJob$delegate;
    final /* synthetic */ MutableState<Boolean> $isDateLoading$delegate;
    final /* synthetic */ LocalDateTime $restoreDate;
    final /* synthetic */ MutableState<Boolean> $restoreDateConsumed$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ TimeCardDetailViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeCardDetailViewKt$TimeCardDetailView$2$1(LocalDateTime localDateTime, MutableState<Boolean> mutableState, CoroutineScope coroutineScope, MutableState<Job> mutableState2, TimeCardDetailViewModel timeCardDetailViewModel, ApplicationDialog applicationDialog, MutableState<Boolean> mutableState3, Continuation<? super TimeCardDetailViewKt$TimeCardDetailView$2$1> continuation) {
        super(2, continuation);
        this.$restoreDate = localDateTime;
        this.$restoreDateConsumed$delegate = mutableState;
        this.$scope = coroutineScope;
        this.$dateChangeJob$delegate = mutableState2;
        this.$viewModel = timeCardDetailViewModel;
        this.$appDialog = applicationDialog;
        this.$isDateLoading$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeCardDetailViewKt$TimeCardDetailView$2$1(this.$restoreDate, this.$restoreDateConsumed$delegate, this.$scope, this.$dateChangeJob$delegate, this.$viewModel, this.$appDialog, this.$isDateLoading$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeCardDetailViewKt$TimeCardDetailView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!TimeCardDetailViewKt.TimeCardDetailView$lambda$20(this.$restoreDateConsumed$delegate)) {
                LocalDateTime localDateTime = this.$restoreDate;
                if (localDateTime != null) {
                    TimeCardDetailViewKt.TimeCardDetailView$onDateSelected(this.$scope, this.$dateChangeJob$delegate, this.$viewModel, this.$appDialog, this.$isDateLoading$delegate, localDateTime);
                }
                TimeCardDetailViewKt.TimeCardDetailView$lambda$21(this.$restoreDateConsumed$delegate, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
