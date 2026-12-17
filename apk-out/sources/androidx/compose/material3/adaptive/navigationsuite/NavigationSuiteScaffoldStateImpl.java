package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u001dR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldStateImpl;", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldState;", "initialValue", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;", "<init>", "(Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;)V", "getInitialValue", "()Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;", "setInitialValue", "internalValue", "", "internalState", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "_currentVal", "Landroidx/compose/runtime/State;", "isAnimating", "", "()Z", "targetValue", "getTargetValue", "currentValue", "getCurrentValue", "hide", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "toggle", "snapTo", "(Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSuiteScaffoldStateImpl implements NavigationSuiteScaffoldState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float Hidden = 0.0f;
    private static final float Visible = 1.0f;
    private final State<NavigationSuiteScaffoldValue> _currentVal;
    private NavigationSuiteScaffoldValue initialValue;
    private final Animatable<Float, AnimationVector1D> internalState;
    private final float internalValue;

    public NavigationSuiteScaffoldStateImpl(NavigationSuiteScaffoldValue navigationSuiteScaffoldValue) {
        this.initialValue = navigationSuiteScaffoldValue;
        float f = NavigationSuiteScaffoldKt.isVisible(navigationSuiteScaffoldValue) ? 1.0f : 0.0f;
        this.internalValue = f;
        this.internalState = new Animatable<>(Float.valueOf(f), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), null, null, 12, null);
        this._currentVal = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldStateImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationSuiteScaffoldStateImpl._currentVal$lambda$0(this.f$0);
            }
        });
    }

    public final NavigationSuiteScaffoldValue getInitialValue() {
        return this.initialValue;
    }

    public final void setInitialValue(NavigationSuiteScaffoldValue navigationSuiteScaffoldValue) {
        this.initialValue = navigationSuiteScaffoldValue;
    }

    static final NavigationSuiteScaffoldValue _currentVal$lambda$0(NavigationSuiteScaffoldStateImpl navigationSuiteScaffoldStateImpl) {
        if (navigationSuiteScaffoldStateImpl.internalState.getValue().floatValue() == 1.0f) {
            return NavigationSuiteScaffoldValue.Visible;
        }
        return NavigationSuiteScaffoldValue.Hidden;
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public boolean isAnimating() {
        return this.internalState.isRunning();
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public NavigationSuiteScaffoldValue getTargetValue() {
        if (this.internalState.getTargetValue().floatValue() == 1.0f) {
            return NavigationSuiteScaffoldValue.Visible;
        }
        return NavigationSuiteScaffoldValue.Hidden;
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public NavigationSuiteScaffoldValue getCurrentValue() {
        return this._currentVal.getValue();
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public Object hide(Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = Animatable.animateTo$default(this.internalState, Boxing.boxFloat(0.0f), NavigationSuiteScaffoldKt.AnimationSpec, null, null, continuation, 12, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public Object show(Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = Animatable.animateTo$default(this.internalState, Boxing.boxFloat(1.0f), NavigationSuiteScaffoldKt.AnimationSpec, null, null, continuation, 12, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public Object toggle(Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = Animatable.animateTo$default(this.internalState, Boxing.boxFloat(NavigationSuiteScaffoldKt.isVisible(getTargetValue()) ? 0.0f : 1.0f), NavigationSuiteScaffoldKt.AnimationSpec, null, null, continuation, 12, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldState
    public Object snapTo(NavigationSuiteScaffoldValue navigationSuiteScaffoldValue, Continuation<? super Unit> continuation) {
        Object objSnapTo = this.internalState.snapTo(Boxing.boxFloat(NavigationSuiteScaffoldKt.isVisible(navigationSuiteScaffoldValue) ? 1.0f : 0.0f), continuation);
        return objSnapTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldStateImpl$Companion;", "", "<init>", "()V", "Hidden", "", "Visible", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldState;", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Saver<NavigationSuiteScaffoldState, NavigationSuiteScaffoldValue> Saver() {
            return SaverKt.Saver(new Function2() { // from class: androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldStateImpl$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((NavigationSuiteScaffoldState) obj2).getTargetValue();
                }
            }, new Function1() { // from class: androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldStateImpl$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NavigationSuiteScaffoldStateImpl.Companion.Saver$lambda$1((NavigationSuiteScaffoldValue) obj);
                }
            });
        }

        static final NavigationSuiteScaffoldState Saver$lambda$1(NavigationSuiteScaffoldValue navigationSuiteScaffoldValue) {
            return new NavigationSuiteScaffoldStateImpl(navigationSuiteScaffoldValue);
        }
    }
}
