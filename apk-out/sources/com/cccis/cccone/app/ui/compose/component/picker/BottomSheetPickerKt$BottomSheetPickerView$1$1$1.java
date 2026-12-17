package com.cccis.cccone.app.ui.compose.component.picker;

import androidx.compose.foundation.lazy.LazyListState;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: compiled from: BottomSheetPicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerKt$BottomSheetPickerView$1$1$1", f = "BottomSheetPicker.kt", i = {0}, l = {44}, m = "invokeSuspend", n = {FirebaseAnalytics.Param.INDEX}, nl = {46}, s = {"I$0"}, v = 2)
final class BottomSheetPickerKt$BottomSheetPickerView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PickerItem<T>> $items;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ PickerItem<T> $sItem;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomSheetPickerKt$BottomSheetPickerView$1$1$1(List<PickerItem<T>> list, LazyListState lazyListState, PickerItem<T> pickerItem, Continuation<? super BottomSheetPickerKt$BottomSheetPickerView$1$1$1> continuation) {
        super(2, continuation);
        this.$items = list;
        this.$listState = lazyListState;
        this.$sItem = pickerItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomSheetPickerKt$BottomSheetPickerView$1$1$1(this.$items, this.$listState, this.$sItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BottomSheetPickerKt$BottomSheetPickerView$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<PickerItem<T>> list = this.$items;
            PickerItem<T> pickerItem = this.$sItem;
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (Intrinsics.areEqual(((PickerItem) it.next()).getValue(), pickerItem.getValue())) {
                    break;
                }
                i2++;
            }
            int i3 = i2;
            if (i3 >= 0) {
                this.I$0 = i3;
                this.label = 1;
                if (LazyListState.scrollToItem$default(this.$listState, i3, 0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
