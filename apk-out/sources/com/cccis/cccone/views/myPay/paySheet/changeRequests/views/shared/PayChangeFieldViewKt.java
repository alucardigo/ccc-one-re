package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PayChangeFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\u001aH\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"PayChangeFieldView", "", "modifier", "Landroidx/compose/ui/Modifier;", "model", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "rightView", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "action", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview_PayChangeFieldView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "text", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayChangeFieldViewKt {
    static final Unit PayChangeFieldView$lambda$5(Modifier modifier, PayChangeRequestFieldVM payChangeRequestFieldVM, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        PayChangeFieldView(modifier, payChangeRequestFieldVM, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_PayChangeFieldView$lambda$0(int i, Composer composer, int i2) {
        Preview_PayChangeFieldView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x012e  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void PayChangeFieldView(Modifier modifier, final PayChangeRequestFieldVM model, Function2<? super Composer, ? super Integer, Unit> function2, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function3;
        int i4;
        Function0<Unit> function1;
        int i5;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        final Function0<Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Function0<Unit> function7;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1821047459);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayChangeFieldView)N(modifier,model,rightView,action)27@1145L16,28@1205L16,29@1263L16,30@1311L16,38@1526L706,32@1333L961:PayChangeFieldView.kt#lnd3xl");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(model) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function3 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function4 = function3;
                    function5 = function1;
                } else {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i7 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1821047459, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldView (PayChangeFieldView.kt:26)");
                    }
                    State stateCollectAsState = SnapshotStateKt.collectAsState(model.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState2 = SnapshotStateKt.collectAsState(model.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState3 = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState4 = SnapshotStateKt.collectAsState(model.getTextFlow(), null, composerStartRestartGroup, 0, 1);
                    int i8 = i3 << 15;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier4 = companion;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier4, 0.0f, null, model.getLabel(), null, null, PayChangeFieldView$lambda$0(stateCollectAsState), PayChangeFieldView$lambda$1(stateCollectAsState2), PayChangeFieldView$lambda$2(stateCollectAsState3), false, null, 0L, 0L, null, null, false, ComposableLambdaKt.rememberComposableLambda(633420716, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PayChangeFieldViewKt.PayChangeFieldView$lambda$4(model, stateCollectAsState4, stateCollectAsState3, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), function6, function7, composer2, i3 & 14, (29360128 & i8) | 1572864 | (i8 & 234881024), 65078);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    function4 = function6;
                    function5 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PayChangeFieldViewKt.PayChangeFieldView$lambda$5(modifier3, model, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function4 = function3;
                function5 = function1;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i7 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1821047459, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldView (PayChangeFieldView.kt:26)");
                }
                State stateCollectAsState5 = SnapshotStateKt.collectAsState(model.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState6 = SnapshotStateKt.collectAsState(model.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState7 = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState8 = SnapshotStateKt.collectAsState(model.getTextFlow(), null, composerStartRestartGroup, 0, 1);
                int i9 = i3 << 15;
                composer2 = composerStartRestartGroup;
                Modifier modifier5 = companion;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier5, 0.0f, null, model.getLabel(), null, null, PayChangeFieldView$lambda$0(stateCollectAsState5), PayChangeFieldView$lambda$1(stateCollectAsState6), PayChangeFieldView$lambda$2(stateCollectAsState7), false, null, 0L, 0L, null, null, false, ComposableLambdaKt.rememberComposableLambda(633420716, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PayChangeFieldViewKt.PayChangeFieldView$lambda$4(model, stateCollectAsState8, stateCollectAsState7, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), function6, function7, composer2, i3 & 14, (29360128 & i9) | 1572864 | (i9 & 234881024), 65078);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
                function4 = function6;
                function5 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PayChangeFieldViewKt.PayChangeFieldView$lambda$5(modifier3, model, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function4 = function3;
                function5 = function1;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i7 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1821047459, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldView (PayChangeFieldView.kt:26)");
                }
                State stateCollectAsState9 = SnapshotStateKt.collectAsState(model.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState10 = SnapshotStateKt.collectAsState(model.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState11 = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState12 = SnapshotStateKt.collectAsState(model.getTextFlow(), null, composerStartRestartGroup, 0, 1);
                int i10 = i3 << 15;
                composer2 = composerStartRestartGroup;
                Modifier modifier6 = companion;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier6, 0.0f, null, model.getLabel(), null, null, PayChangeFieldView$lambda$0(stateCollectAsState9), PayChangeFieldView$lambda$1(stateCollectAsState10), PayChangeFieldView$lambda$2(stateCollectAsState11), false, null, 0L, 0L, null, null, false, ComposableLambdaKt.rememberComposableLambda(633420716, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PayChangeFieldViewKt.PayChangeFieldView$lambda$4(model, stateCollectAsState12, stateCollectAsState11, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), function6, function7, composer2, i3 & 14, (29360128 & i10) | 1572864 | (i10 & 234881024), 65078);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier6;
                function4 = function6;
                function5 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PayChangeFieldViewKt.PayChangeFieldView$lambda$5(modifier3, model, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function4 = function3;
            function5 = function1;
        } else {
            if (i6 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i7 != 0) {
                function6 = null;
            } else {
                function6 = function3;
            }
            if (i4 != 0) {
                function7 = null;
            } else {
                function7 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1821047459, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldView (PayChangeFieldView.kt:26)");
            }
            State stateCollectAsState13 = SnapshotStateKt.collectAsState(model.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState14 = SnapshotStateKt.collectAsState(model.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState15 = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState16 = SnapshotStateKt.collectAsState(model.getTextFlow(), null, composerStartRestartGroup, 0, 1);
            int i11 = i3 << 15;
            composer2 = composerStartRestartGroup;
            Modifier modifier7 = companion;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier7, 0.0f, null, model.getLabel(), null, null, PayChangeFieldView$lambda$0(stateCollectAsState13), PayChangeFieldView$lambda$1(stateCollectAsState14), PayChangeFieldView$lambda$2(stateCollectAsState15), false, null, 0L, 0L, null, null, false, ComposableLambdaKt.rememberComposableLambda(633420716, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PayChangeFieldViewKt.PayChangeFieldView$lambda$4(model, stateCollectAsState16, stateCollectAsState15, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), function6, function7, composer2, i3 & 14, (29360128 & i11) | 1572864 | (i11 & 234881024), 65078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier7;
            function4 = function6;
            function5 = function7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeFieldViewKt.PayChangeFieldView$lambda$5(modifier3, model, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PayChangeFieldView$lambda$4(PayChangeRequestFieldVM payChangeRequestFieldVM, State state, State state2, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):PayChangeFieldView.kt#lnd3xl");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(633420716, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldView.<anonymous> (PayChangeFieldView.kt:39)");
            }
            if (!StringsKt.isBlank(PayChangeFieldView$lambda$3(state))) {
                composer.startReplaceGroup(-1849685150);
                ComposerKt.sourceInformation(composer, "40@1581L276");
                TextKt.m3238Text4IGK_g(PayChangeFieldView$lambda$3(state), (Modifier) null, Color.m6586copywmQWz5c$default(ColorKt.getPrimaryText(), payChangeRequestFieldVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(15), (FontStyle) null, payChangeRequestFieldVM.getIsEnabled() ? FontWeight.INSTANCE.getMedium() : FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131026);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1849372515);
                ComposerKt.sourceInformation(composer, "47@1895L313");
                String placeholder = payChangeRequestFieldVM.getPlaceholder();
                long sp = TextUnitKt.getSp(15);
                if (PayChangeFieldView$lambda$2(state2)) {
                    jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), payChangeRequestFieldVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                TextKt.m3238Text4IGK_g(placeholder, (Modifier) null, jM6586copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131058);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_PayChangeFieldView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(382021718);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PayChangeFieldView)66@2381L423:PayChangeFieldView.kt#lnd3xl");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(382021718, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.Preview_PayChangeFieldView (PayChangeFieldView.kt:65)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, null, 0.0f, ComposableSingletons$PayChangeFieldViewKt.INSTANCE.getLambda$1525356178$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeFieldViewKt.Preview_PayChangeFieldView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PayChangeFieldView$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean PayChangeFieldView$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean PayChangeFieldView$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final String PayChangeFieldView$lambda$3(State<String> state) {
        return state.getValue();
    }
}
