package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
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

/* JADX INFO: compiled from: TLValuationRequestStatusCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestStatusCardViewKt$TLValuationRequestStatusCardView$1$1$1$1$1", f = "TLValuationRequestStatusCardView.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, nl = {95}, s = {}, v = 2)
final class TLValuationRequestStatusCardViewKt$TLValuationRequestStatusCardView$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ PDFViewModel $pdfViewModel;
    final /* synthetic */ TLValuationRequestViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRequestStatusCardViewKt$TLValuationRequestStatusCardView$1$1$1$1$1(TLValuationRequestViewModel tLValuationRequestViewModel, PDFViewModel pDFViewModel, ApplicationDialog applicationDialog, Continuation<? super TLValuationRequestStatusCardViewKt$TLValuationRequestStatusCardView$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationRequestViewModel;
        this.$pdfViewModel = pDFViewModel;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRequestStatusCardViewKt$TLValuationRequestStatusCardView$1$1$1$1$1(this.$viewModel, this.$pdfViewModel, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRequestStatusCardViewKt$TLValuationRequestStatusCardView$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object objOnViewReportTapped = this.$viewModel.onViewReportTapped(this.$pdfViewModel, this);
                this = objOnViewReportTapped;
                if (objOnViewReportTapped == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Exception e) {
            this.$appDialog.displayError(KMPErrorFactory.INSTANCE.createError(e), "An error occurred viewing the report.");
        }
        return Unit.INSTANCE;
    }
}
