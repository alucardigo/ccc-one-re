package com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationVehicleConditionDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1 implements PointerInputEventHandler {
    final /* synthetic */ Context $context;
    final /* synthetic */ FocusManager $focusManager;

    TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1(Context context, FocusManager focusManager) {
        this.$context = context;
        this.$focusManager = focusManager;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final Context context = this.$context;
        final FocusManager focusManager = this.$focusManager;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1.invoke$lambda$0(context, focusManager, (Offset) obj);
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(Context context, FocusManager focusManager, Offset offset) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hide((Activity) context);
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }
}
