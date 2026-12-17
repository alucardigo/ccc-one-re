package com.cccis.cccone.views.parts.invoicing.invoiceDetail;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoiceDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1", f = "InvoiceDetailView.kt", i = {2}, l = {305, 306, 309}, m = "invokeSuspend", n = {"ex"}, nl = {306, 307, 310}, s = {"L$0"}, v = 2)
final class InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ InvoiceDetailViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1(LoadingViewController loadingViewController, InvoiceDetailViewModel invoiceDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, Function0<Unit> function0, ApplicationDialog applicationDialog, Continuation<? super InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$viewModel = invoiceDetailViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$onClose = function0;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1(this.$loadingView, this.$viewModel, this.$isNavigating, this.$navController, this.$onClose, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$loadingView.show();
                this.label = 1;
                if (this.$viewModel.onDeleteInvoiceScan(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.$appDialog.displayError(KMPErrorFactory.INSTANCE.createError(exc), "Failed to delete invoice");
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ComposeNavigationUtilsKt.dismissOnClosed(this.$isNavigating, this.$navController, this.$onClose);
            return Unit.INSTANCE;
            this.label = 2;
            if (this.$loadingView.hideAsync(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ComposeNavigationUtilsKt.dismissOnClosed(this.$isNavigating, this.$navController, this.$onClose);
        } catch (Exception e) {
            this.L$0 = e;
            this.label = 3;
            if (this.$loadingView.hideAsync(this) != coroutine_suspended) {
                exc = e;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
