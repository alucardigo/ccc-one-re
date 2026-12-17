package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PunchSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class PunchSelectRepairOrderViewKt$PunchSelectRepairOrderView$1$1 implements PointerInputEventHandler {
    public static final PunchSelectRepairOrderViewKt$PunchSelectRepairOrderView$1$1 INSTANCE = new PunchSelectRepairOrderViewKt$PunchSelectRepairOrderView$1$1();

    PunchSelectRepairOrderViewKt$PunchSelectRepairOrderView$1$1() {
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.PunchSelectRepairOrderViewKt$PunchSelectRepairOrderView$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Unit.INSTANCE;
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
