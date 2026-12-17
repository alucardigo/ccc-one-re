package com.cccis.cccone.views.workFile.common.photoViewer;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1 implements PointerInputEventHandler {
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ MutableState<Boolean> $showSharePopup$delegate;

    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(FocusManager focusManager, MutableState<Boolean> mutableState) {
        this.$focusManager = focusManager;
        this.$showSharePopup$delegate = mutableState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final FocusManager focusManager = this.$focusManager;
        final MutableState<Boolean> mutableState = this.$showSharePopup$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1.invoke$lambda$0(focusManager, mutableState, (Offset) obj);
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(FocusManager focusManager, MutableState mutableState, Offset offset) {
        if (WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$6(mutableState)) {
            WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$7(mutableState, false);
        }
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }
}
