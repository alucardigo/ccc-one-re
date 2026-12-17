package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import android.graphics.Bitmap;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel;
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

/* JADX INFO: compiled from: InvoicePageCaptureView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1", f = "InvoicePageCaptureView.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, nl = {103}, s = {}, v = 2)
final class InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Function0<Unit> $onAddPage;
    final /* synthetic */ Function2<Bitmap, InvoicePageViewModel, Unit> $onImageCaptured;
    final /* synthetic */ PhotoPicker $photoPicker;
    final /* synthetic */ InvoicePageViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1(Function0<Unit> function0, InvoicePageViewModel invoicePageViewModel, ApplicationDialog applicationDialog, PhotoPicker photoPicker, Function2<? super Bitmap, ? super InvoicePageViewModel, Unit> function2, Continuation<? super InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1> continuation) {
        super(2, continuation);
        this.$onAddPage = function0;
        this.$viewModel = invoicePageViewModel;
        this.$appDialog = applicationDialog;
        this.$photoPicker = photoPicker;
        this.$onImageCaptured = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1(this.$onAddPage, this.$viewModel, this.$appDialog, this.$photoPicker, this.$onImageCaptured, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$onAddPage.invoke();
            if (this.$viewModel.isMaxPageCountReached()) {
                InvoicePageCaptureViewKt.onMaxPhotosReached(this.$appDialog);
            } else {
                this.label = 1;
                if (InvoicePageCaptureViewKt.onCapturePhoto(null, this.$photoPicker, this.$onImageCaptured, this) == coroutine_suspended) {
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
