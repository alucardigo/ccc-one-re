package com.cccis.cccone.views.parts.invoicing;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicesView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$3$1$1$1", f = "InvoicesView.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, nl = {83}, s = {}, v = 2)
final class InvoicesViewKt$InvoicesView$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $capturedInvoiceGUID;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ PhotoPicker $photoPicker;
    final /* synthetic */ InvoicesViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoicesViewKt$InvoicesView$3$1$1$1(InvoicesViewModel invoicesViewModel, PhotoPicker photoPicker, MutableState<String> mutableState, NavHostController navHostController, Continuation<? super InvoicesViewKt$InvoicesView$3$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoicesViewModel;
        this.$photoPicker = photoPicker;
        this.$capturedInvoiceGUID = mutableState;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicesViewKt$InvoicesView$3$1$1$1(this.$viewModel, this.$photoPicker, this.$capturedInvoiceGUID, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicesViewKt$InvoicesView$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$viewModel.onScanInvoicePressed();
            this.label = 1;
            if (InvoicesViewKt.showInvoiceScanner(this.$photoPicker, this.$capturedInvoiceGUID, this.$navController, this) == coroutine_suspended) {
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
