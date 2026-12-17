package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCPullToRefreshView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"CCCPullToRefreshView", "", "isRefreshing", "", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "onRefresh", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCPullToRefreshViewKt {
    static final Unit CCCPullToRefreshView$lambda$3(boolean z, PaddingValues paddingValues, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        CCCPullToRefreshView(z, paddingValues, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CCCPullToRefreshView(final boolean z, final PaddingValues padding, final Function0<Unit> onRefresh, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(652703176);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCPullToRefreshView)N(isRefreshing,padding,onRefresh,content)25@1012L28,29@1121L35,34@1257L364,45@1629L25,27@1046L608:CCCPullToRefreshView.kt#odpykx");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(padding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onRefresh) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(652703176, i2, -1, "com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshView (CCCPullToRefreshView.kt:24)");
            }
            final PullToRefreshState pullToRefreshStateRememberPullToRefreshState = PullToRefreshKt.rememberPullToRefreshState(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 182536395, "CC(remember):CCCPullToRefreshView.kt#9igjgp");
            boolean z2 = (i2 & 896) == 256;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCPullToRefreshViewKt.CCCPullToRefreshView$lambda$0$0(onRefresh);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PullToRefreshKt.PullToRefreshBox(z, (Function0) objRememberedValue, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), pullToRefreshStateRememberPullToRefreshState, null, ComposableLambdaKt.rememberComposableLambda(326855631, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CCCPullToRefreshViewKt.CCCPullToRefreshView$lambda$1(padding, pullToRefreshStateRememberPullToRefreshState, z, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(563025454, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CCCPullToRefreshViewKt.CCCPullToRefreshView$lambda$2(content, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1769856 | (i2 & 14), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCPullToRefreshViewKt.CCCPullToRefreshView$lambda$3(z, padding, onRefresh, content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCPullToRefreshView$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit CCCPullToRefreshView$lambda$1(PaddingValues paddingValues, PullToRefreshState pullToRefreshState, boolean z, BoxScope PullToRefreshBox, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(PullToRefreshBox, "$this$PullToRefreshBox");
        ComposerKt.sourceInformation(composer, "C35@1271L340:CCCPullToRefreshView.kt#odpykx");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(PullToRefreshBox) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(326855631, i2, -1, "com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshView.<anonymous> (CCCPullToRefreshView.kt:35)");
            }
            PullToRefreshDefaults.INSTANCE.m4763Indicator2poqoh4(pullToRefreshState, z, PaddingKt.m2048paddingqDBjuR0$default(PullToRefreshBox.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, paddingValues.getTop(), 0.0f, 0.0f, 13, null), ColorKt.getPrimaryBlue(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0.0f, composer, (PullToRefreshDefaults.$stable << 18) | 27648, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CCCPullToRefreshView$lambda$2(Function3 function3, BoxScope PullToRefreshBox, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PullToRefreshBox, "$this$PullToRefreshBox");
        ComposerKt.sourceInformation(composer, "C46@1639L9:CCCPullToRefreshView.kt#odpykx");
        if ((i & 6) == 0) {
            i |= composer.changed(PullToRefreshBox) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(563025454, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshView.<anonymous> (CCCPullToRefreshView.kt:46)");
            }
            function3.invoke(PullToRefreshBox, composer, Integer.valueOf(i & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
