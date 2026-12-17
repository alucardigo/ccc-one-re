package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class PayChangeRequestViewKt$PayChangeRequestView$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Context $context;
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ PayChangeRequestViewModel $vm;

    PayChangeRequestViewKt$PayChangeRequestView$1$1(PayChangeRequestViewModel payChangeRequestViewModel, Context context, FocusManager focusManager) {
        this.$vm = payChangeRequestViewModel;
        this.$context = context;
        this.$focusManager = focusManager;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final PayChangeRequestViewModel payChangeRequestViewModel = this.$vm;
        final Context context = this.$context;
        final FocusManager focusManager = this.$focusManager;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$PayChangeRequestView$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PayChangeRequestViewKt$PayChangeRequestView$1$1.invoke$lambda$0(payChangeRequestViewModel, context, focusManager, (Offset) obj);
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(PayChangeRequestViewModel payChangeRequestViewModel, Context context, FocusManager focusManager, Offset offset) {
        payChangeRequestViewModel.resetFieldsFocus();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hide((Activity) context);
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }
}
