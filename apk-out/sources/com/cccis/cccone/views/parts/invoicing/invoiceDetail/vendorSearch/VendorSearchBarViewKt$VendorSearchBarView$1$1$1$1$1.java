package com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch;

import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.focus.FocusRequester;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VendorSearchBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchBarViewKt$VendorSearchBarView$1$1$1$1$1", f = "VendorSearchBarView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VendorSearchBarViewKt$VendorSearchBarView$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ FocusRequester $focusRequester;
    final /* synthetic */ VendorSearchBarViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorSearchBarViewKt$VendorSearchBarView$1$1$1$1$1(FocusRequester focusRequester, VendorSearchBarViewModel vendorSearchBarViewModel, Context context, Continuation<? super VendorSearchBarViewKt$VendorSearchBarView$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$focusRequester = focusRequester;
        this.$viewModel = vendorSearchBarViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VendorSearchBarViewKt$VendorSearchBarView$1$1$1$1$1(this.$focusRequester, this.$viewModel, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VendorSearchBarViewKt$VendorSearchBarView$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$focusRequester.freeFocus();
        this.$viewModel.endEdit();
        Context context = this.$context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hideAndClearFocus((Activity) context);
        return Unit.INSTANCE;
    }
}
