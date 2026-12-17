package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel;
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

/* JADX INFO: compiled from: PartDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$4$1$1$1$1", f = "PartDetailView.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, nl = {143}, s = {}, v = 2)
final class PartDetailViewKt$PartDetailView$4$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ PartDetailViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PartDetailViewKt$PartDetailView$4$1$1$1$1(PartDetailViewModel partDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Continuation<? super PartDetailViewKt$PartDetailView$4$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = partDetailViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PartDetailViewKt$PartDetailView$4$1$1$1$1(this.$viewModel, this.$isNavigating, this.$navController, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PartDetailViewKt$PartDetailView$4$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$viewModel.onSavePressed(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                PartDetailViewKt.dismiss$default(this.$isNavigating, this.$navController, null, 4, null);
            }
        } catch (Exception e) {
            this.$appDialog.displayError(KMPErrorFactory.INSTANCE.createError(e), "Failed to add part");
        }
        return Unit.INSTANCE;
    }
}
