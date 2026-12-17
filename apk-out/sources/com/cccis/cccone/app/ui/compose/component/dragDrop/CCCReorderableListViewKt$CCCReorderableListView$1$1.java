package com.cccis.cccone.app.ui.compose.component.dragDrop;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCReorderableListView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class CCCReorderableListViewKt$CCCReorderableListView$1$1 implements PointerInputEventHandler {
    final /* synthetic */ DragDropState $dragDropState;

    CCCReorderableListViewKt$CCCReorderableListView$1$1(DragDropState dragDropState) {
        this.$dragDropState = dragDropState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final DragDropState dragDropState = this.$dragDropState;
        Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCReorderableListViewKt$CCCReorderableListView$1$1.invoke$lambda$0(dragDropState, (Offset) obj);
            }
        };
        final DragDropState dragDropState2 = this.$dragDropState;
        Function0 function0 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CCCReorderableListViewKt$CCCReorderableListView$1$1.invoke$lambda$1(dragDropState2);
            }
        };
        final DragDropState dragDropState3 = this.$dragDropState;
        Function0 function2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CCCReorderableListViewKt$CCCReorderableListView$1$1.invoke$lambda$2(dragDropState3);
            }
        };
        final DragDropState dragDropState4 = this.$dragDropState;
        Object objDetectDragGesturesAfterLongPress = DragGestureDetectorKt.detectDragGesturesAfterLongPress(pointerInputScope, function1, function0, function2, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$1$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CCCReorderableListViewKt$CCCReorderableListView$1$1.invoke$lambda$3(dragDropState4, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return objDetectDragGesturesAfterLongPress == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGesturesAfterLongPress : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(DragDropState dragDropState, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        dragDropState.m10719onDragk4lQ0M(offset.m6335unboximpl());
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(DragDropState dragDropState, Offset offset) {
        dragDropState.m10720onDragStartk4lQ0M(offset.m6335unboximpl());
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(DragDropState dragDropState) {
        dragDropState.onDragEnd();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(DragDropState dragDropState) {
        dragDropState.onDragEnd();
        return Unit.INSTANCE;
    }
}
