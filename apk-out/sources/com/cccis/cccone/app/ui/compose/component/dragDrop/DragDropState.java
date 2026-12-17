package com.cccis.cccone.app.ui.compose.component.dragDrop;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.Column_ExtKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DragDropState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\u0006\u0010C\u001a\u00020\tJ\u0015\u0010D\u001a\u00020\t2\u0006\u0010?\u001a\u00020@¢\u0006\u0004\bE\u0010BR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR/\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u0016\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R/\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010 R\u0016\u00100\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010 R\u0014\u00102\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0012R6\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000206052\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020605@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R/\u0010:\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010\u0016\u001a\u0004\b;\u0010&\"\u0004\b<\u0010(¨\u0006F"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/dragDrop/DragDropState;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/compose/foundation/lazy/LazyListState;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onSwap", "Lkotlin/Function2;", "", "", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)V", "getState", "()Landroidx/compose/foundation/lazy/LazyListState;", "<set-?>", "", "draggedDistance", "getDraggedDistance", "()F", "setDraggedDistance", "(F)V", "draggedDistance$delegate", "Landroidx/compose/runtime/MutableState;", "draggingItemInitialOffset", "getDraggingItemInitialOffset", "()I", "setDraggingItemInitialOffset", "(I)V", "draggingItemInitialOffset$delegate", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "initiallyDraggedElement", "getInitiallyDraggedElement", "()Landroidx/compose/foundation/lazy/LazyListItemInfo;", "setInitiallyDraggedElement", "(Landroidx/compose/foundation/lazy/LazyListItemInfo;)V", "initiallyDraggedElement$delegate", "previousIndexOfDraggedItem", "getPreviousIndexOfDraggedItem", "()Ljava/lang/Integer;", "setPreviousIndexOfDraggedItem", "(Ljava/lang/Integer;)V", "previousIndexOfDraggedItem$delegate", "initialOffsets", "Lkotlin/Pair;", "getInitialOffsets", "()Lkotlin/Pair;", "draggingItemLayoutInfo", "getDraggingItemLayoutInfo", "currentElement", "getCurrentElement", "draggingItemOffset", "getDraggingItemOffset$androidApp", "value", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "previousItemOffset", "getPreviousItemOffset$androidApp", "()Landroidx/compose/animation/core/Animatable;", "currentIndexOfDraggedItem", "getCurrentIndexOfDraggedItem", "setCurrentIndexOfDraggedItem", "currentIndexOfDraggedItem$delegate", "onDragStart", TypedValues.CycleType.S_WAVE_OFFSET, "Landroidx/compose/ui/geometry/Offset;", "onDragStart-k-4lQ0M", "(J)V", "onDragEnd", "onDrag", "onDrag-k-4lQ0M", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DragDropState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: currentIndexOfDraggedItem$delegate, reason: from kotlin metadata */
    private final MutableState currentIndexOfDraggedItem;

    /* JADX INFO: renamed from: draggedDistance$delegate, reason: from kotlin metadata */
    private final MutableState draggedDistance;

    /* JADX INFO: renamed from: draggingItemInitialOffset$delegate, reason: from kotlin metadata */
    private final MutableState draggingItemInitialOffset;

    /* JADX INFO: renamed from: initiallyDraggedElement$delegate, reason: from kotlin metadata */
    private final MutableState initiallyDraggedElement;
    private final Function2<Integer, Integer, Unit> onSwap;

    /* JADX INFO: renamed from: previousIndexOfDraggedItem$delegate, reason: from kotlin metadata */
    private final MutableState previousIndexOfDraggedItem;
    private Animatable<Float, AnimationVector1D> previousItemOffset;
    private final CoroutineScope scope;
    private final LazyListState state;

    /* JADX WARN: Multi-variable type inference failed */
    public DragDropState(LazyListState state, CoroutineScope scope, Function2<? super Integer, ? super Integer, Unit> onSwap) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onSwap, "onSwap");
        this.state = state;
        this.scope = scope;
        this.onSwap = onSwap;
        this.draggedDistance = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
        this.draggingItemInitialOffset = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.initiallyDraggedElement = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.previousIndexOfDraggedItem = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.previousItemOffset = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
        this.currentIndexOfDraggedItem = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    public final LazyListState getState() {
        return this.state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float getDraggedDistance() {
        return ((Number) this.draggedDistance.getValue()).floatValue();
    }

    private final void setDraggedDistance(float f) {
        this.draggedDistance.setValue(Float.valueOf(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getDraggingItemInitialOffset() {
        return ((Number) this.draggingItemInitialOffset.getValue()).intValue();
    }

    private final void setDraggingItemInitialOffset(int i) {
        this.draggingItemInitialOffset.setValue(Integer.valueOf(i));
    }

    private final LazyListItemInfo getInitiallyDraggedElement() {
        return (LazyListItemInfo) this.initiallyDraggedElement.getValue();
    }

    private final void setInitiallyDraggedElement(LazyListItemInfo lazyListItemInfo) {
        this.initiallyDraggedElement.setValue(lazyListItemInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Integer getPreviousIndexOfDraggedItem() {
        return (Integer) this.previousIndexOfDraggedItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPreviousIndexOfDraggedItem(Integer num) {
        this.previousIndexOfDraggedItem.setValue(num);
    }

    private final Pair<Integer, Integer> getInitialOffsets() {
        LazyListItemInfo initiallyDraggedElement = getInitiallyDraggedElement();
        if (initiallyDraggedElement != null) {
            return new Pair<>(Integer.valueOf(initiallyDraggedElement.getOffset()), Integer.valueOf(Column_ExtKt.getOffsetEnd(initiallyDraggedElement)));
        }
        return null;
    }

    private final LazyListItemInfo getDraggingItemLayoutInfo() {
        Object next;
        Iterator<T> it = this.state.getLayoutInfo().getVisibleItemsInfo().iterator();
        while (it.hasNext()) {
            next = it.next();
            int index = ((LazyListItemInfo) next).getIndex();
            Integer currentIndexOfDraggedItem = getCurrentIndexOfDraggedItem();
            if (currentIndexOfDraggedItem != null && index == currentIndexOfDraggedItem.intValue()) {
                return (LazyListItemInfo) next;
            }
        }
        next = null;
        return (LazyListItemInfo) next;
    }

    private final LazyListItemInfo getCurrentElement() {
        Integer currentIndexOfDraggedItem = getCurrentIndexOfDraggedItem();
        if (currentIndexOfDraggedItem == null) {
            return null;
        }
        return Column_ExtKt.getVisibleItemInfoFor(this.state, currentIndexOfDraggedItem.intValue());
    }

    public final float getDraggingItemOffset$androidApp() {
        LazyListItemInfo draggingItemLayoutInfo = getDraggingItemLayoutInfo();
        if (draggingItemLayoutInfo != null) {
            return (getDraggingItemInitialOffset() + getDraggedDistance()) - draggingItemLayoutInfo.getOffset();
        }
        return 0.0f;
    }

    public final Animatable<Float, AnimationVector1D> getPreviousItemOffset$androidApp() {
        return this.previousItemOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getCurrentIndexOfDraggedItem() {
        return (Integer) this.currentIndexOfDraggedItem.getValue();
    }

    public final void setCurrentIndexOfDraggedItem(Integer num) {
        this.currentIndexOfDraggedItem.setValue(num);
    }

    /* JADX INFO: renamed from: onDragStart-k-4lQ0M, reason: not valid java name */
    public final void m10720onDragStartk4lQ0M(long offset) {
        Object next;
        Iterator<T> it = this.state.getLayoutInfo().getVisibleItemsInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) next;
            int offset2 = lazyListItemInfo.getOffset();
            int offset3 = lazyListItemInfo.getOffset() + lazyListItemInfo.getSize();
            int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (4294967295L & offset));
            if (offset2 <= iIntBitsToFloat && iIntBitsToFloat <= offset3) {
                break;
            }
        }
        LazyListItemInfo lazyListItemInfo2 = (LazyListItemInfo) next;
        if (lazyListItemInfo2 != null) {
            setCurrentIndexOfDraggedItem(Integer.valueOf(lazyListItemInfo2.getIndex()));
            setInitiallyDraggedElement(lazyListItemInfo2);
            setDraggingItemInitialOffset(lazyListItemInfo2.getOffset());
        }
    }

    public final void onDragEnd() {
        if (getCurrentIndexOfDraggedItem() != null) {
            setPreviousIndexOfDraggedItem(getCurrentIndexOfDraggedItem());
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        }
        setDraggingItemInitialOffset(0);
        setDraggedDistance(0.0f);
        setCurrentIndexOfDraggedItem(null);
        setInitiallyDraggedElement(null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.compose.component.dragDrop.DragDropState$onDragEnd$1, reason: invalid class name */
    /* JADX INFO: compiled from: DragDropState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.dragDrop.DragDropState$onDragEnd$1", f = "DragDropState.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, nl = {67}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DragDropState.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (Animatable.animateTo$default(DragDropState.this.getPreviousItemOffset$androidApp(), Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(600, 0, EasingKt.getLinearOutSlowInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DragDropState.this.setPreviousIndexOfDraggedItem(null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: onDrag-k-4lQ0M, reason: not valid java name */
    public final void m10719onDragk4lQ0M(long offset) {
        Object next;
        setDraggedDistance(getDraggedDistance() + Float.intBitsToFloat((int) (offset & 4294967295L)));
        Pair<Integer, Integer> initialOffsets = getInitialOffsets();
        if (initialOffsets != null) {
            int iIntValue = initialOffsets.component1().intValue();
            int iIntValue2 = initialOffsets.component2().intValue();
            float draggedDistance = iIntValue + getDraggedDistance();
            float draggedDistance2 = iIntValue2 + getDraggedDistance();
            LazyListItemInfo currentElement = getCurrentElement();
            if (currentElement != null) {
                List<LazyListItemInfo> visibleItemsInfo = this.state.getLayoutInfo().getVisibleItemsInfo();
                ArrayList arrayList = new ArrayList();
                for (Object obj : visibleItemsInfo) {
                    LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) obj;
                    if (Column_ExtKt.getOffsetEnd(lazyListItemInfo) >= draggedDistance && lazyListItemInfo.getOffset() <= draggedDistance2 && currentElement.getIndex() != lazyListItemInfo.getIndex()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    LazyListItemInfo lazyListItemInfo2 = (LazyListItemInfo) next;
                    if (draggedDistance - currentElement.getOffset() <= 0.0f) {
                        if (draggedDistance < lazyListItemInfo2.getOffset()) {
                            break;
                        }
                    } else {
                        if (draggedDistance2 > Column_ExtKt.getOffsetEnd(lazyListItemInfo2)) {
                            break;
                        }
                    }
                }
                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) next;
                if (lazyListItemInfo3 != null) {
                    Integer currentIndexOfDraggedItem = getCurrentIndexOfDraggedItem();
                    if (currentIndexOfDraggedItem != null) {
                        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DragDropState$onDrag$1$1$3$1$1(this, currentIndexOfDraggedItem.intValue(), lazyListItemInfo3, null), 3, null);
                    }
                    setCurrentIndexOfDraggedItem(Integer.valueOf(lazyListItemInfo3.getIndex()));
                }
            }
        }
    }
}
