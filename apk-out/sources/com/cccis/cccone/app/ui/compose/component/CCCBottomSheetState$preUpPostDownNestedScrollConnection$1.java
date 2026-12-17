package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.material.SwipeableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import sdk.pendo.io.actions.configurations.GuideCapping;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u0003*\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0015*\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"com/cccis/cccone/app/ui/compose/component/CCCBottomSheetState$preUpPostDownNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", GuideCapping.INSERT_CAPPING_CONSUMED, "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toOffset", "", "(F)J", "toFloat", "(J)F", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCBottomSheetState$preUpPostDownNestedScrollConnection$1 implements NestedScrollConnection {
    final /* synthetic */ SwipeableState<T> $this_preUpPostDownNestedScrollConnection;

    CCCBottomSheetState$preUpPostDownNestedScrollConnection$1(SwipeableState<T> swipeableState) {
        this.$this_preUpPostDownNestedScrollConnection = swipeableState;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo2122onPreScrollOzD1aCk(long available, int source) {
        float f = toFloat(available);
        if (f < 0.0f && NestedScrollSource.m7781equalsimpl0(source, NestedScrollSource.INSTANCE.m7789getDragWNlRxjI())) {
            return toOffset(this.$this_preUpPostDownNestedScrollConnection.performDrag(f));
        }
        return Offset.INSTANCE.m6341getZeroF1C5BW0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo1799onPostScrollDzOQY0M(long consumed, long available, int source) {
        if (NestedScrollSource.m7781equalsimpl0(source, NestedScrollSource.INSTANCE.m7789getDragWNlRxjI())) {
            return toOffset(this.$this_preUpPostDownNestedScrollConnection.performDrag(toFloat(available)));
        }
        return Offset.INSTANCE.m6341getZeroF1C5BW0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo2121onPreFlingQWom1Mo(long j, Continuation<? super Velocity> continuation) {
        CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1 cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1;
        if (continuation instanceof CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1) {
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1 = (CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1) continuation;
            if ((cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.label & Integer.MIN_VALUE) != 0) {
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.label -= Integer.MIN_VALUE;
            } else {
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1 = new CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1(this, continuation);
            }
        } else {
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1 = new CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1(this, continuation);
        }
        Object obj = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float f = toFloat(Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(Velocity.m9662getXimpl(j))) << 32) | (((long) Float.floatToRawIntBits(Velocity.m9663getYimpl(j))) & 4294967295L)));
            if (f < 0.0f) {
                SwipeableState<T> swipeableState = this.$this_preUpPostDownNestedScrollConnection;
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.J$0 = j;
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.F$0 = f;
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.label = 1;
                if (swipeableState.performFling(f, cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                j = Velocity.INSTANCE.m9673getZero9UxMQ8M();
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f2 = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.F$0;
            j = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1.J$0;
            ResultKt.throwOnFailure(obj);
        }
        return Velocity.m9653boximpl(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo1798onPostFlingRZ2iAVY(long j, long j2, Continuation<? super Velocity> continuation) {
        CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1 cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1;
        long j3;
        if (continuation instanceof CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1) {
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1 = (CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1) continuation;
            if ((cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.label & Integer.MIN_VALUE) != 0) {
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.label -= Integer.MIN_VALUE;
            } else {
                cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1 = new CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1(this, continuation);
            }
        } else {
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1 = new CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1(this, continuation);
        }
        Object obj = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SwipeableState<T> swipeableState = this.$this_preUpPostDownNestedScrollConnection;
            float f = toFloat(Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(Velocity.m9662getXimpl(j2))) << 32) | (((long) Float.floatToRawIntBits(Velocity.m9663getYimpl(j2))) & 4294967295L)));
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.J$0 = j;
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.J$1 = j2;
            cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.label = 1;
            if (swipeableState.performFling(f, cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j3 = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.J$1;
            long j4 = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPostFling$1.J$0;
            ResultKt.throwOnFailure(obj);
        }
        return Velocity.m9653boximpl(j3);
    }

    private final long toOffset(float f) {
        return Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    private final float toFloat(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }
}
