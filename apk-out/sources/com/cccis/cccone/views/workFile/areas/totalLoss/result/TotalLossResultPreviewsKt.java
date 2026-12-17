package com.cccis.cccone.views.workFile.areas.totalLoss.result;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TotalLossResultPreviews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Preview_TotalLossResultViewResultNone", "", "(Landroidx/compose/runtime/Composer;I)V", "Preview_TotalLossResultViewResultRepairable", "Preview_TotalLossResultViewResultProbable", "Preview_TotalLossResultViewResultObvious", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TotalLossResultPreviewsKt {
    static final Unit Preview_TotalLossResultViewResultNone$lambda$1(int i, Composer composer, int i2) {
        Preview_TotalLossResultViewResultNone(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_TotalLossResultViewResultObvious$lambda$1(int i, Composer composer, int i2) {
        Preview_TotalLossResultViewResultObvious(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_TotalLossResultViewResultProbable$lambda$1(int i, Composer composer, int i2) {
        Preview_TotalLossResultViewResultProbable(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_TotalLossResultViewResultRepairable$lambda$1(int i, Composer composer, int i2) {
        Preview_TotalLossResultViewResultRepairable(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Preview_TotalLossResultViewResultNone(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(435310956);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_TotalLossResultViewResultNone)8@307L2,8@230L80:TotalLossResultPreviews.kt#hzoeb4");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(435310956, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.Preview_TotalLossResultViewResultNone (TotalLossResultPreviews.kt:7)");
            }
            TotalLossResultViewModel totalLossResultViewModel = new TotalLossResultViewModel(TotalLossPrediction.INV, true, null, 4, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1722005070, "CC(remember):TotalLossResultPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TotalLossResultViewKt.TotalLossResultView(totalLossResultViewModel, (Function0) objRememberedValue, null, false, composerStartRestartGroup, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossResultPreviewsKt.Preview_TotalLossResultViewResultNone$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_TotalLossResultViewResultRepairable(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1310480605);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_TotalLossResultViewResultRepairable)14@468L2,14@391L80:TotalLossResultPreviews.kt#hzoeb4");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1310480605, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.Preview_TotalLossResultViewResultRepairable (TotalLossResultPreviews.kt:13)");
            }
            TotalLossResultViewModel totalLossResultViewModel = new TotalLossResultViewModel(TotalLossPrediction.REP, true, null, 4, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 946447935, "CC(remember):TotalLossResultPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TotalLossResultViewKt.TotalLossResultView(totalLossResultViewModel, (Function0) objRememberedValue, null, false, composerStartRestartGroup, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossResultPreviewsKt.Preview_TotalLossResultViewResultRepairable$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_TotalLossResultViewResultProbable(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1251202517);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_TotalLossResultViewResultProbable)20@627L2,20@550L80:TotalLossResultPreviews.kt#hzoeb4");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1251202517, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.Preview_TotalLossResultViewResultProbable (TotalLossResultPreviews.kt:19)");
            }
            TotalLossResultViewModel totalLossResultViewModel = new TotalLossResultViewModel(TotalLossPrediction.BTL, true, null, 4, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -185219849, "CC(remember):TotalLossResultPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TotalLossResultViewKt.TotalLossResultView(totalLossResultViewModel, (Function0) objRememberedValue, null, false, composerStartRestartGroup, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossResultPreviewsKt.Preview_TotalLossResultViewResultProbable$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_TotalLossResultViewResultObvious(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-877532833);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_TotalLossResultViewResultObvious)26@785L2,26@708L80:TotalLossResultPreviews.kt#hzoeb4");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-877532833, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.Preview_TotalLossResultViewResultObvious (TotalLossResultPreviews.kt:25)");
            }
            TotalLossResultViewModel totalLossResultViewModel = new TotalLossResultViewModel(TotalLossPrediction.OTL, true, null, 4, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1495458335, "CC(remember):TotalLossResultPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TotalLossResultViewKt.TotalLossResultView(totalLossResultViewModel, (Function0) objRememberedValue, null, false, composerStartRestartGroup, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossResultPreviewsKt.Preview_TotalLossResultViewResultObvious$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
