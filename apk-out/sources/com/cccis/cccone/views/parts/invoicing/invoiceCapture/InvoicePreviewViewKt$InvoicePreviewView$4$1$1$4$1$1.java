package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import androidx.compose.runtime.State;
import androidx.navigation.NavHostController;
import com.cccis.cccone.BuildConfig;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicePreviewView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1", f = "InvoicePreviewView.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, nl = {BuildConfig.VERSION_CODE}, s = {}, v = 2)
final class InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ InvoicePageViewModel $pageToRemove;
    final /* synthetic */ State<List<InvoicePageViewModel>> $pages;
    final /* synthetic */ IAndroidPendoService $pendoService;
    final /* synthetic */ PhotoPicker $photoPicker;
    final /* synthetic */ InvoicePreviewViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1(InvoicePreviewViewModel invoicePreviewViewModel, InvoicePageViewModel invoicePageViewModel, State<? extends List<InvoicePageViewModel>> state, PhotoPicker photoPicker, IAndroidPendoService iAndroidPendoService, NavHostController navHostController, Continuation<? super InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoicePreviewViewModel;
        this.$pageToRemove = invoicePageViewModel;
        this.$pages = state;
        this.$photoPicker = photoPicker;
        this.$pendoService = iAndroidPendoService;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1(this.$viewModel, this.$pageToRemove, this.$pages, this.$photoPicker, this.$pendoService, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$viewModel.onRemovePagePressed(this.$pageToRemove);
            if (this.$pages.getValue().size() == 1) {
                this.label = 1;
                if (InvoicePreviewViewKt.showInvoiceScanner(this.$photoPicker, this.$pendoService, this.$navController, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
