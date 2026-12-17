package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import android.content.Context;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationRequestView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1", f = "TLValuationRequestView.kt", i = {1, 2, 3}, l = {123, 133, 137, 147}, m = "invokeSuspend", n = {"<unused var>", "validationEx", "ex"}, nl = {131, 135, 141, 150}, s = {"L$0", "L$0", "L$0"}, v = 2)
final class TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ TLValuationRequestViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1(TLValuationRequestViewModel tLValuationRequestViewModel, LoadingViewController loadingViewController, Context context, ApplicationDialog applicationDialog, Continuation<? super TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationRequestViewModel;
        this.$loadingView = loadingViewController;
        this.$context = context;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1(this.$viewModel, this.$loadingView, this.$context, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r8 == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
    
        if (r8.$loadingView.hideAsync(r8) == r0) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(LoadingViewController loadingViewController) {
        LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        return Unit.INSTANCE;
    }
}
