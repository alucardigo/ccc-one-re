package com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationConditionCategoryView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1", f = "TLValuationConditionCategoryView.kt", i = {2, 3, 4}, l = {89, 90, 97, 104, 105}, m = "invokeSuspend", n = {"<unused var>", "ex", "ex"}, nl = {90, 91, 98, 105, 110}, s = {"L$0", "L$0", "L$0"}, v = 2)
final class TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationConditionCategoryViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1(LoadingViewController loadingViewController, TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Context context, Continuation<? super TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$viewModel = tLValuationConditionCategoryViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1(this.$loadingView, this.$viewModel, this.$isNavigating, this.$navController, this.$appDialog, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to save conditions", null, r10, 4, null) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
    
        if (r10.$loadingView.hideAsync(r10) == r1) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Context context) {
        TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$onSave(tLValuationConditionCategoryViewModel, loadingViewController, mutableState, navHostController, applicationDialog, context);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, MutableState mutableState, NavHostController navHostController) {
        tLValuationConditionCategoryViewModel.onResetAndDismiss();
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }
}
