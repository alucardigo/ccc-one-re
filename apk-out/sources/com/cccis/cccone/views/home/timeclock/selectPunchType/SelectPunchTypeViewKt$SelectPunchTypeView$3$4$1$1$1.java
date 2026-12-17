package com.cccis.cccone.views.home.timeclock.selectPunchType;

import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SelectPunchTypeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1", f = "SelectPunchTypeView.kt", i = {}, l = {ComposerKt.providerValuesKey}, m = "invokeSuspend", n = {}, nl = {212}, s = {}, v = 2)
final class SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Boolean> $isLoadingRepairOrders$delegate;
    final /* synthetic */ LoadingViewController $loadingVC;
    final /* synthetic */ Function1<SelectPunchTypeViewModel, Unit> $onNavigateToRepairFlow;
    final /* synthetic */ SelectPunchTypeViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1(LoadingViewController loadingViewController, ApplicationDialog applicationDialog, Function1<? super SelectPunchTypeViewModel, Unit> function1, SelectPunchTypeViewModel selectPunchTypeViewModel, MutableState<Boolean> mutableState, Continuation<? super SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1> continuation) {
        super(2, continuation);
        this.$loadingVC = loadingViewController;
        this.$appDialog = applicationDialog;
        this.$onNavigateToRepairFlow = function1;
        this.$viewModel = selectPunchTypeViewModel;
        this.$isLoadingRepairOrders$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1(this.$loadingVC, this.$appDialog, this.$onNavigateToRepairFlow, this.$viewModel, this.$isLoadingRepairOrders$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = TimeClockLoadingRunnerKt.runWithLoading$default(this.$loadingVC, this.$appDialog, "Loading repair orders...", "Unable to load repair orders.", "Loading repair orders...", null, new SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1(this.$viewModel, null), this, 32, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Unit) obj) != null) {
                this.$onNavigateToRepairFlow.invoke(this.$viewModel);
            }
            SelectPunchTypeViewKt.SelectPunchTypeView$lambda$3(this.$isLoadingRepairOrders$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            SelectPunchTypeViewKt.SelectPunchTypeView$lambda$3(this.$isLoadingRepairOrders$delegate, false);
            throw th;
        }
    }
}
