package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.compose.runtime.State;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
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

/* JADX INFO: compiled from: InvoiceItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1", f = "InvoiceItemsView.kt", i = {}, l = {PaddleTextPredictor.INPUT_WIDTH}, m = "invokeSuspend", n = {}, nl = {322}, s = {}, v = 2)
final class InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ State<InvoiceItemsModel> $model$delegate;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ InvoiceItemsViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1(InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, State<InvoiceItemsModel> state, NavHostController navHostController, Continuation<? super InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoiceItemsViewModel;
        this.$appDialog = applicationDialog;
        this.$model$delegate = state;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1(this.$viewModel, this.$appDialog, this.$model$delegate, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$viewModel.onAddNewPartPressed(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PartDetailModel selectedPart = InvoiceItemsViewKt.InvoiceItemsView$lambda$0(this.$model$delegate).getSelectedPart();
            if (selectedPart != null) {
                NavController.navigate$default(this.$navController, new NavigationRoutes.InvoicePartDetail(selectedPart.toJson(), true, this.$viewModel.getInvoiceDetailViewModel().getScopeId()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            }
        } catch (Exception e) {
            this.$appDialog.displayError(KMPErrorFactory.INSTANCE.createError(e), "Failed to display add new part screen");
        }
        return Unit.INSTANCE;
    }
}
