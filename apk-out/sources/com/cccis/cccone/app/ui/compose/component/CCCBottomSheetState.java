package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material.SwipeableDefaults;
import androidx.compose.material.SwipeableState;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\u00018@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState;", "Landroidx/compose/material/SwipeableState;", "Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetValue;", "initialValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "ensureStateChange", "Lkotlin/Function1;", "", "<init>", "(Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "getEnsureStateChange", "()Lkotlin/jvm/functions/Function1;", "isExpanded", "()Z", "isCollapsed", "expand", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collapse", "nestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "getNestedScrollConnection$androidApp", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "preUpPostDownNestedScrollConnection", "T", "getPreUpPostDownNestedScrollConnection$androidApp$annotations", "(Landroidx/compose/material/SwipeableState;)V", "getPreUpPostDownNestedScrollConnection$androidApp", "(Landroidx/compose/material/SwipeableState;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCBottomSheetState extends SwipeableState<CCCBottomSheetValue> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<CCCBottomSheetValue, Boolean> ensureStateChange;
    private final NestedScrollConnection nestedScrollConnection;

    static final boolean _init_$lambda$0(CCCBottomSheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static /* synthetic */ void getPreUpPostDownNestedScrollConnection$androidApp$annotations(SwipeableState swipeableState) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CCCBottomSheetState(CCCBottomSheetValue initialValue, AnimationSpec<Float> animationSpec, Function1<? super CCCBottomSheetValue, Boolean> ensureStateChange) {
        super(initialValue, animationSpec, ensureStateChange);
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        Intrinsics.checkNotNullParameter(ensureStateChange, "ensureStateChange");
        this.ensureStateChange = ensureStateChange;
        this.nestedScrollConnection = getPreUpPostDownNestedScrollConnection$androidApp(this);
    }

    public /* synthetic */ CCCBottomSheetState(CCCBottomSheetValue cCCBottomSheetValue, SpringSpec<Float> springSpec, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cCCBottomSheetValue, (i & 2) != 0 ? SwipeableDefaults.INSTANCE.getAnimationSpec() : springSpec, (i & 4) != 0 ? new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCBottomSheetState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CCCBottomSheetState._init_$lambda$0((CCCBottomSheetValue) obj));
            }
        } : function1);
    }

    public final Function1<CCCBottomSheetValue, Boolean> getEnsureStateChange() {
        return this.ensureStateChange;
    }

    public final boolean isExpanded() {
        return getCurrentValue() == CCCBottomSheetValue.Expanded;
    }

    public final boolean isCollapsed() {
        return getCurrentValue() == CCCBottomSheetValue.Collapsed;
    }

    public final Object expand(Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableState.animateTo$default(this, CCCBottomSheetValue.Expanded, null, continuation, 2, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    public final Object collapse(Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableState.animateTo$default(this, CCCBottomSheetValue.Collapsed, null, continuation, 2, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState$Companion;", "", "<init>", "()V", "saver", "Landroidx/compose/runtime/saveable/Saver;", "Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetState;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmStateChange", "Lkotlin/Function1;", "Lcom/cccis/cccone/app/ui/compose/component/CCCBottomSheetValue;", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Saver<CCCBottomSheetState, ?> saver(final AnimationSpec<Float> animationSpec, final Function1<? super CCCBottomSheetValue, Boolean> confirmStateChange) {
            Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
            Intrinsics.checkNotNullParameter(confirmStateChange, "confirmStateChange");
            return SaverKt.Saver(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCBottomSheetState$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCBottomSheetState.Companion.saver$lambda$0((SaverScope) obj, (CCCBottomSheetState) obj2);
                }
            }, new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCBottomSheetState$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CCCBottomSheetState.Companion.saver$lambda$1(animationSpec, confirmStateChange, (CCCBottomSheetValue) obj);
                }
            });
        }

        static final CCCBottomSheetValue saver$lambda$0(SaverScope Saver, CCCBottomSheetState it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getCurrentValue();
        }

        static final CCCBottomSheetState saver$lambda$1(AnimationSpec animationSpec, Function1 function1, CCCBottomSheetValue it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new CCCBottomSheetState(it, animationSpec, function1);
        }
    }

    /* JADX INFO: renamed from: getNestedScrollConnection$androidApp, reason: from getter */
    public final NestedScrollConnection getNestedScrollConnection() {
        return this.nestedScrollConnection;
    }

    public final <T> NestedScrollConnection getPreUpPostDownNestedScrollConnection$androidApp(SwipeableState<T> swipeableState) {
        Intrinsics.checkNotNullParameter(swipeableState, "<this>");
        return new CCCBottomSheetState$preUpPostDownNestedScrollConnection$1(swipeableState);
    }
}
