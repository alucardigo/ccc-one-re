package com.cccis.cccone.views.workFile.areas.tlValuation.detail;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.BuildConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1", f = "TLValuationDetailView.kt", i = {1}, l = {218, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {"ex"}, nl = {220, 230}, s = {"L$0"}, v = 2)
final class TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationDetailViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1(TLValuationDetailViewModel tLValuationDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Continuation<? super TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationDetailViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1(this.$viewModel, this.$isNavigating, this.$navController, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to dismiss detail view", null, r10, 4, null) == r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L25
            if (r0 == r3) goto L1e
            if (r0 != r2) goto L16
            java.lang.Object r10 = r10.L$0
            java.lang.Exception r10 = (java.lang.Exception) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L62
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L22
            goto L36
        L22:
            r0 = move-exception
            r11 = r0
            goto L40
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
            com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel r11 = r10.$viewModel     // Catch: java.lang.Exception -> L22
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L22
            r10.label = r3     // Catch: java.lang.Exception -> L22
            java.lang.Object r11 = r11.onDismissed(r0)     // Catch: java.lang.Exception -> L22
            if (r11 != r1) goto L36
            goto L61
        L36:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r11 = r10.$isNavigating     // Catch: java.lang.Exception -> L22
            androidx.navigation.NavHostController r0 = r10.$navController     // Catch: java.lang.Exception -> L22
            com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt.dismiss(r11, r0)     // Catch: java.lang.Exception -> L22
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L22
            return r10
        L40:
            com.cccis.framework.ui.android.ApplicationDialog r3 = r10.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r0 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r4 = r11
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r4 = r0.createError(r4)
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r10.label = r2
            java.lang.String r5 = "Failed to dismiss detail view"
            r6 = 0
            r8 = 4
            r9 = 0
            java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
