package com.cccis.cccone.app.beamer;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BeamerModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"mockBeamerVM", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "Preview_BeamerFeedView_IsLoading", "", "(Landroidx/compose/runtime/Composer;I)V", "Preview_BeamerFeedView_ErrorView", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BeamerModelsKt {
    static final Unit Preview_BeamerFeedView_ErrorView$lambda$1(int i, Composer composer, int i2) {
        Preview_BeamerFeedView_ErrorView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_BeamerFeedView_IsLoading$lambda$1(int i, Composer composer, int i2) {
        Preview_BeamerFeedView_IsLoading(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final BeamerFeedViewModel mockBeamerVM() {
        return MockBeamer.INSTANCE.getMockVM();
    }

    public static final void Preview_BeamerFeedView_IsLoading(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1604485667);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_BeamerFeedView_IsLoading)39@1833L122:BeamerModels.kt#jnfo9y");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1604485667, i, -1, "com.cccis.cccone.app.beamer.Preview_BeamerFeedView_IsLoading (BeamerModels.kt:38)");
            }
            BeamerFeedViewModel beamerFeedViewModelMockBeamerVM = mockBeamerVM();
            beamerFeedViewModelMockBeamerVM.setScriptText("");
            beamerFeedViewModelMockBeamerVM.setLoadingState(BeamerLoadingState.IsLoading);
            BeamerFeedViewKt.BeamerFeedView(beamerFeedViewModelMockBeamerVM, null, null, null, composerStartRestartGroup, 0, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerModelsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BeamerModelsKt.Preview_BeamerFeedView_IsLoading$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_BeamerFeedView_ErrorView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-89891614);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_BeamerFeedView_ErrorView)48@2076L163:BeamerModels.kt#jnfo9y");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-89891614, i, -1, "com.cccis.cccone.app.beamer.Preview_BeamerFeedView_ErrorView (BeamerModels.kt:47)");
            }
            BeamerFeedViewModel beamerFeedViewModelMockBeamerVM = mockBeamerVM();
            beamerFeedViewModelMockBeamerVM.setScriptText("");
            beamerFeedViewModelMockBeamerVM.setLoadingState(BeamerLoadingState.LoadingError);
            beamerFeedViewModelMockBeamerVM.setErrorMessage("Auth Error");
            BeamerFeedViewKt.BeamerFeedView(beamerFeedViewModelMockBeamerVM, null, null, null, composerStartRestartGroup, 0, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerModelsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BeamerModelsKt.Preview_BeamerFeedView_ErrorView$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
