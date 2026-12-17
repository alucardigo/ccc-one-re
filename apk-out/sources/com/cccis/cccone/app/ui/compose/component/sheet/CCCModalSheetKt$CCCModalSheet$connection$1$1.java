package com.cccis.cccone.app.ui.compose.component.sheet;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.actions.configurations.GuideCapping;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/cccis/cccone/app/ui/compose/component/sheet/CCCModalSheetKt$CCCModalSheet$connection$1$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", GuideCapping.INSERT_CAPPING_CONSUMED, "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCModalSheetKt$CCCModalSheet$connection$1$1 implements NestedScrollConnection {
    final /* synthetic */ MutableState<Boolean> $dismissing$delegate;
    final /* synthetic */ boolean $dragEnabled;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ CCCModalSheetState $state;

    CCCModalSheetKt$CCCModalSheet$connection$1$1(boolean z, CCCModalSheetState cCCModalSheetState, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Function0<Unit> function0) {
        this.$dragEnabled = z;
        this.$state = cCCModalSheetState;
        this.$scope = coroutineScope;
        this.$dismissing$delegate = mutableState;
        this.$onDismissRequest = function0;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo2122onPreScrollOzD1aCk(long available, int source) {
        if (this.$dragEnabled && NestedScrollSource.m7781equalsimpl0(source, NestedScrollSource.INSTANCE.m7793getUserInputWNlRxjI())) {
            int i = (int) (available & 4294967295L);
            if (Float.intBitsToFloat(i) < 0.0f && this.$state.getTargetY() > 0.0f) {
                float fCCCModalSheet_vBC9BWo$consumeDrag = CCCModalSheetKt.CCCModalSheet_vBC9BWo$consumeDrag(this.$state, this.$scope, this.$dismissing$delegate, Float.intBitsToFloat(i));
                return Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fCCCModalSheet_vBC9BWo$consumeDrag)) & 4294967295L));
            }
        }
        return Offset.INSTANCE.m6341getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo1799onPostScrollDzOQY0M(long consumed, long available, int source) {
        if (this.$dragEnabled && NestedScrollSource.m7781equalsimpl0(source, NestedScrollSource.INSTANCE.m7793getUserInputWNlRxjI())) {
            int i = (int) (available & 4294967295L);
            if (Float.intBitsToFloat(i) > 0.0f) {
                return Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(CCCModalSheetKt.CCCModalSheet_vBC9BWo$consumeDrag(this.$state, this.$scope, this.$dismissing$delegate, Float.intBitsToFloat(i)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            }
        }
        return Offset.INSTANCE.m6341getZeroF1C5BW0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo2121onPreFlingQWom1Mo(long j, Continuation<? super Velocity> continuation) {
        CCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1 cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1;
        if (continuation instanceof CCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1) {
            cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1 = (CCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1) continuation;
            if ((cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1.label & Integer.MIN_VALUE) != 0) {
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1.label -= Integer.MIN_VALUE;
            } else {
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1 = new CCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1(this, continuation);
            }
        } else {
            cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1 = new CCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1(this, continuation);
        }
        CCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1 cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2 = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$1;
        Object obj = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$dragEnabled && this.$state.getTargetY() > 0.0f) {
                CCCModalSheetState cCCModalSheetState = this.$state;
                boolean z = this.$dragEnabled;
                MutableState<Boolean> mutableState = this.$dismissing$delegate;
                Function0<Unit> function0 = this.$onDismissRequest;
                float fM9663getYimpl = Velocity.m9663getYimpl(j);
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2.J$0 = j;
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2.label = 1;
                if (CCCModalSheetKt.CCCModalSheet_vBC9BWo$settle(cCCModalSheetState, z, mutableState, function0, fM9663getYimpl, cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                j = Velocity.INSTANCE.m9673getZero9UxMQ8M();
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPreFling$2.J$0;
            ResultKt.throwOnFailure(obj);
        }
        return Velocity.m9653boximpl(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo1798onPostFlingRZ2iAVY(long j, long j2, Continuation<? super Velocity> continuation) {
        CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1 cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1;
        if (continuation instanceof CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1) {
            cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1 = (CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1) continuation;
            if ((cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1.label & Integer.MIN_VALUE) != 0) {
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1.label -= Integer.MIN_VALUE;
            } else {
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1 = new CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1(this, continuation);
            }
        } else {
            cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1 = new CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1(this, continuation);
        }
        CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1 cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2 = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1;
        Object obj = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$state.getTargetY() > 0.0f) {
                CCCModalSheetState cCCModalSheetState = this.$state;
                boolean z = this.$dragEnabled;
                MutableState<Boolean> mutableState = this.$dismissing$delegate;
                Function0<Unit> function0 = this.$onDismissRequest;
                float fM9663getYimpl = Velocity.m9663getYimpl(j2);
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.J$0 = j;
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.J$1 = j2;
                cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.label = 1;
                if (CCCModalSheetKt.CCCModalSheet_vBC9BWo$settle(cCCModalSheetState, z, mutableState, function0, fM9663getYimpl, cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                j2 = Velocity.INSTANCE.m9673getZero9UxMQ8M();
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.J$1;
            long j3 = cCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$2.J$0;
            ResultKt.throwOnFailure(obj);
        }
        return Velocity.m9653boximpl(j2);
    }
}
