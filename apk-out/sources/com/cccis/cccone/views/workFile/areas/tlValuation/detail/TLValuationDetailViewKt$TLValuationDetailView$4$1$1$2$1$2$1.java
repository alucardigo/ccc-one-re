package com.cccis.cccone.views.workFile.areas.tlValuation.detail;

import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.framework.ui.android.ApplicationDialog;
import io.ktor.http.LinkHeader;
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
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1", f = "TLValuationDetailView.kt", i = {1, 1, 1, 1}, l = {264, 274}, m = "invokeSuspend", n = {"e", "message", LinkHeader.Parameters.Title, "$i$a$-let-TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1$1"}, nl = {266, 279}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
final class TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Exception $error;
    final /* synthetic */ LoadingViewController $loadingView;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1(LoadingViewController loadingViewController, Exception exc, ApplicationDialog applicationDialog, Continuation<? super TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$error = exc;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1(this.$loadingView, this.$error, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r1, r5, r3, r4, r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            java.lang.Object r0 = r7.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r7.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.L$0
            java.lang.Exception r7 = (java.lang.Exception) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L79
        L1e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3b
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r8 = r7.$loadingView
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r3
            java.lang.Object r8 = r8.hideAsync(r1)
            if (r8 != r0) goto L3b
            goto L78
        L3b:
            java.lang.Exception r8 = r7.$error
            if (r8 == 0) goto L79
            com.cccis.framework.ui.android.ApplicationDialog r1 = r7.$appDialog
            boolean r3 = r8 instanceof com.cccis.cccone.xrfmobile.core.exceptions.ValidationException
            if (r3 == 0) goto L4f
            r3 = r8
            com.cccis.cccone.xrfmobile.core.exceptions.ValidationException r3 = (com.cccis.cccone.xrfmobile.core.exceptions.ValidationException) r3
            java.lang.String r3 = r3.getMessage()
            java.lang.String r4 = "Error"
            goto L52
        L4f:
            java.lang.String r3 = "Failed to change valuation user"
            r4 = 0
        L52:
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r5 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r6 = r8
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Throwable r5 = r5.createError(r6)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r7.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r7.L$2 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r2
            java.lang.Object r7 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r1, r5, r3, r4, r7)
            if (r7 != r0) goto L79
        L78:
            return r0
        L79:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
