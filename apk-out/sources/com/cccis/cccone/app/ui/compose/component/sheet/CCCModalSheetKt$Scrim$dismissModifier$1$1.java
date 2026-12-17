package com.cccis.cccone.app.ui.compose.component.sheet;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class CCCModalSheetKt$Scrim$dismissModifier$1$1 implements PointerInputEventHandler {
    final /* synthetic */ State<Function0<Unit>> $currentOnDismiss$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    CCCModalSheetKt$Scrim$dismissModifier$1$1(State<? extends Function0<Unit>> state) {
        this.$currentOnDismiss$delegate = state;
    }

    static final Unit invoke$lambda$0(State state, Offset offset) {
        Function0 function0Scrim_KTwxG1Y$lambda$0 = CCCModalSheetKt.Scrim_KTwxG1Y$lambda$0(state);
        if (function0Scrim_KTwxG1Y$lambda$0 != null) {
            function0Scrim_KTwxG1Y$lambda$0.invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final State<Function0<Unit>> state = this.$currentOnDismiss$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$Scrim$dismissModifier$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCModalSheetKt$Scrim$dismissModifier$1$1.invoke$lambda$0(state, (Offset) obj);
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
