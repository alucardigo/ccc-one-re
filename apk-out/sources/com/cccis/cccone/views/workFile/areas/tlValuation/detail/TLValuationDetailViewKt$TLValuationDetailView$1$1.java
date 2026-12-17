package com.cccis.cccone.views.workFile.areas.tlValuation.detail;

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
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$1$1", f = "TLValuationDetailView.kt", i = {1}, l = {187, 189}, m = "invokeSuspend", n = {"ex"}, nl = {188, 196}, s = {"L$0"}, v = 2)
final class TLValuationDetailViewKt$TLValuationDetailView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ TLValuationDetailViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationDetailViewKt$TLValuationDetailView$1$1(TLValuationDetailViewModel tLValuationDetailViewModel, ApplicationDialog applicationDialog, Continuation<? super TLValuationDetailViewKt$TLValuationDetailView$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationDetailViewModel;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationDetailViewKt$TLValuationDetailView$1$1(this.$viewModel, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationDetailViewKt$TLValuationDetailView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r5 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r5.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r6), "Failed to initialize Valuation detail view", com.cccis.cccone.constants.EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, r5) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        r5 = r5;
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r5 = r5.L$0
            java.lang.Exception r5 = (java.lang.Exception) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L68
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L22
            goto L68
        L22:
            r6 = move-exception
            goto L47
        L24:
            kotlin.ResultKt.throwOnFailure(r6)
            com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel r6 = r5.$viewModel
            kotlinx.coroutines.flow.StateFlow r6 = r6.isActivated()
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L68
            com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel r6 = r5.$viewModel     // Catch: java.lang.Exception -> L22
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L22
            r5.label = r3     // Catch: java.lang.Exception -> L22
            java.lang.Object r5 = r6.activate(r1)     // Catch: java.lang.Exception -> L22
            if (r5 != r0) goto L68
            goto L67
        L47:
            com.cccis.framework.ui.android.ApplicationDialog r1 = r5.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r3 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r4 = r6
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r3 = r3.createError(r4)
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r6
            r5.label = r2
            java.lang.String r5 = "Failed to initialize Valuation detail view"
            java.lang.String r6 = "Error"
            java.lang.Object r5 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r1, r3, r5, r6, r4)
            if (r5 != r0) goto L68
        L67:
            return r0
        L68:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
