package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import com.cccis.cccone.views.workFile.areas.tlValuation.common.ITLValuationPromptingKt;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.framework.ui.android.ApplicationDialog;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1", f = "TLValuationRefurbishmentDetailView.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"ex"}, nl = {103}, s = {"L$0"}, v = 2)
final class TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationRefurbishmentDetailViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Context context, Continuation<? super TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationRefurbishmentDetailViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1(this.$viewModel, this.$isNavigating, this.$navController, this.$appDialog, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                this.$viewModel.onDismissed();
                ComposeNavigationUtilsKt.dismiss(this.$isNavigating, this.$navController);
            } catch (Exception e) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 1;
                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(this.$appDialog, KMPErrorFactory.INSTANCE.createError(e), "Failed to update Refurbishment", null, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                final Context context = this.$context;
                final TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel = this.$viewModel;
                final MutableState<Boolean> mutableState = this.$isNavigating;
                final NavHostController navHostController = this.$navController;
                final ApplicationDialog applicationDialog = this.$appDialog;
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1.invokeSuspend$lambda$0(tLValuationRefurbishmentDetailViewModel, mutableState, navHostController, applicationDialog, context);
                    }
                };
                final MutableState<Boolean> mutableState2 = this.$isNavigating;
                final NavHostController navHostController2 = this.$navController;
                ITLValuationPromptingKt.displaySaveErrorPrompt(context, function0, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1.invokeSuspend$lambda$1(mutableState2, navHostController2);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final Context context2 = this.$context;
        final TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel2 = this.$viewModel;
        final MutableState mutableState3 = this.$isNavigating;
        final NavHostController navHostController3 = this.$navController;
        final ApplicationDialog applicationDialog2 = this.$appDialog;
        Function0 function1 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1.invokeSuspend$lambda$0(tLValuationRefurbishmentDetailViewModel2, mutableState3, navHostController3, applicationDialog2, context2);
            }
        };
        final MutableState mutableState4 = this.$isNavigating;
        final NavHostController navHostController4 = this.$navController;
        ITLValuationPromptingKt.displaySaveErrorPrompt(context2, function1, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1.invokeSuspend$lambda$1(mutableState4, navHostController4);
            }
        });
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Context context) {
        TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$onDismissed(tLValuationRefurbishmentDetailViewModel, mutableState, navHostController, applicationDialog, context);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(MutableState mutableState, NavHostController navHostController) {
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }
}
