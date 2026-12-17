package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import android.content.Context;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoiceItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1", f = "InvoiceItemsView.kt", i = {}, l = {Token.WITHEXPR}, m = "invokeSuspend", n = {}, nl = {Token.DEBUGGER}, s = {}, v = 2)
final class InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ LoadingViewController $savingDialog;
    final /* synthetic */ InvoiceItemsViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1(InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, NavHostController navHostController, Context context, LoadingViewController loadingViewController, LoadingViewController loadingViewController2, Continuation<? super InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoiceItemsViewModel;
        this.$appDialog = applicationDialog;
        this.$navController = navHostController;
        this.$context = context;
        this.$loadingView = loadingViewController;
        this.$savingDialog = loadingViewController2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1(this.$viewModel, this.$appDialog, this.$navController, this.$context, this.$loadingView, this.$savingDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (InvoiceItemsViewKt.onFinishPressed(this.$viewModel, this.$appDialog, this.$navController, this.$context, this.$loadingView, this.$savingDialog, this) == coroutine_suspended) {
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
