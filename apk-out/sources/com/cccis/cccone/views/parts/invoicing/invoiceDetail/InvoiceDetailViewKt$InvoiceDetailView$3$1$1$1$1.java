package com.cccis.cccone.views.parts.invoicing.invoiceDetail;

import android.content.Context;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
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

/* JADX INFO: compiled from: InvoiceDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1", f = "InvoiceDetailView.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, nl = {140}, s = {}, v = 2)
final class InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ InvoiceDetailViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1(Context context, InvoiceDetailViewModel invoiceDetailViewModel, NavHostController navHostController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController, Continuation<? super InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$viewModel = invoiceDetailViewModel;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
        this.$loadingView = loadingViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1(this.$context, this.$viewModel, this.$navController, this.$appDialog, this.$loadingView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (InvoiceDetailViewKt.save$default(this.$context, true, this.$viewModel, this.$navController, this.$appDialog, this.$loadingView, null, this, 64, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
