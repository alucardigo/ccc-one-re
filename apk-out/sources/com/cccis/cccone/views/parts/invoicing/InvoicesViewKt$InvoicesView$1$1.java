package com.cccis.cccone.views.parts.invoicing;

import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicesView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$1$1", f = "InvoicesView.kt", i = {}, l = {60, 65, 65, 65}, m = "invokeSuspend", n = {}, nl = {61, 66, 66, 67}, s = {}, v = 2)
final class InvoicesViewKt$InvoicesView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ IAndroidPendoService $pendoService;
    final /* synthetic */ InvoicesViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoicesViewKt$InvoicesView$1$1(InvoicesViewModel invoicesViewModel, LoadingViewController loadingViewController, IAndroidPendoService iAndroidPendoService, ApplicationDialog applicationDialog, Continuation<? super InvoicesViewKt$InvoicesView$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoicesViewModel;
        this.$loadingView = loadingViewController;
        this.$pendoService = iAndroidPendoService;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicesViewKt$InvoicesView$1$1(this.$viewModel, this.$loadingView, this.$pendoService, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicesViewKt$InvoicesView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r6.$loadingView.hideAsync(r6) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        if (r6.$loadingView.hideAsync(r6) == r0) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L31
            if (r1 == r5) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            java.lang.Object r6 = r6.L$0
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto La2
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8e
        L29:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            goto L5c
        L2d:
            r7 = move-exception
            goto L91
        L2f:
            r7 = move-exception
            goto L71
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel r7 = r6.$viewModel
            kotlinx.coroutines.flow.StateFlow r7 = r7.isActivated()
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L49
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L49:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r7 = r6.$loadingView
            r7.show()
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel r7 = r6.$viewModel     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r6.label = r5     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.Object r7 = r7.activate(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r7 != r0) goto L5c
            goto La0
        L5c:
            com.cccis.cccone.app.pendo.IAndroidPendoService r7 = r6.$pendoService     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r1 = "Invoice-scan-invoices-screen"
            r7.trackPage(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r7 = r6.$loadingView
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r4
            java.lang.Object r6 = r7.hideAsync(r1)
            if (r6 != r0) goto L8e
            goto La0
        L71:
            com.cccis.framework.ui.android.ApplicationDialog r1 = r6.$appDialog     // Catch: java.lang.Throwable -> L2d
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r4 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE     // Catch: java.lang.Throwable -> L2d
            java.lang.Throwable r7 = (java.lang.Throwable) r7     // Catch: java.lang.Throwable -> L2d
            java.lang.Throwable r7 = r4.createError(r7)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r4 = "Failed to load invoices"
            r1.displayError(r7, r4)     // Catch: java.lang.Throwable -> L2d
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r7 = r6.$loadingView
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.Object r6 = r7.hideAsync(r1)
            if (r6 != r0) goto L8e
            goto La0
        L8e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L91:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r1 = r6.$loadingView
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = r1.hideAsync(r3)
            if (r6 != r0) goto La1
        La0:
            return r0
        La1:
            r6 = r7
        La2:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
