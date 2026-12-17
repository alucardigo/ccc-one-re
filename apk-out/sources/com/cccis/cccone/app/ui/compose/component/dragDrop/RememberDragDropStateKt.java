package com.cccis.cccone.app.ui.compose.component.dragDrop;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RememberDragDropState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"rememberDragDropState", "Lcom/cccis/cccone/app/ui/compose/component/dragDrop/DragDropState;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "onSwap", "Lkotlin/Function2;", "", "", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Lcom/cccis/cccone/app/ui/compose/component/dragDrop/DragDropState;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RememberDragDropStateKt {
    public static final DragDropState rememberDragDropState(LazyListState lazyListState, Function2<? super Integer, ? super Integer, Unit> onSwap, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(onSwap, "onSwap");
        ComposerKt.sourceInformationMarkerStart(composer, -274442421, "C(rememberDragDropState)N(lazyListState,onSwap)12@393L24,13@434L154:RememberDragDropState.kt#7qgsow");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-274442421, i, -1, "com.cccis.cccone.app.ui.compose.component.dragDrop.rememberDragDropState (RememberDragDropState.kt:11)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1746155995, "CC(remember):RememberDragDropState.kt#9igjgp");
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new DragDropState(lazyListState, coroutineScope, onSwap);
            composer.updateRememberedValue(objRememberedValue2);
        }
        DragDropState dragDropState = (DragDropState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return dragDropState;
    }
}
