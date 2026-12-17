package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import androidx.compose.runtime.State;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicePreviewView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1", f = "InvoicePreviewView.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, nl = {115}, s = {}, v = 2)
final class InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ Function1<Long, Unit> $onInvoiceUploaded;
    final /* synthetic */ State<List<InvoicePageViewModel>> $pages;
    final /* synthetic */ InvoicePreviewViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1(InvoicePreviewViewModel invoicePreviewViewModel, LoadingViewController loadingViewController, State<? extends List<InvoicePageViewModel>> state, NavHostController navHostController, ApplicationDialog applicationDialog, Function1<? super Long, Unit> function1, Continuation<? super InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoicePreviewViewModel;
        this.$loadingView = loadingViewController;
        this.$pages = state;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
        this.$onInvoiceUploaded = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1(this.$viewModel, this.$loadingView, this.$pages, this.$navController, this.$appDialog, this.$onInvoiceUploaded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$viewModel.onDonePressed();
            this.label = 1;
            if (InvoicePreviewViewKt.uploadInvoice(this.$loadingView, this.$pages, this.$viewModel, this.$navController, true, this.$appDialog, this.$onInvoiceUploaded, (128 & 128) != 0, this) == coroutine_suspended) {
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
