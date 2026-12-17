package com.cccis.cccone.views.home.timeclock;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardHeaderModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TimeClockHomeCardPreviews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"TimeClockHeaderRowWithDetailsPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "TimeClockHeaderRowNoDetailsPreview", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockHomeCardPreviewsKt {
    static final Unit TimeClockHeaderRowNoDetailsPreview$lambda$1(int i, Composer composer, int i2) {
        TimeClockHeaderRowNoDetailsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockHeaderRowWithDetailsPreview$lambda$1(int i, Composer composer, int i2) {
        TimeClockHeaderRowWithDetailsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TimeClockHeaderRowWithDetailsPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2052387816);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockHeaderRowWithDetailsPreview)15@677L2,12@510L228:TimeClockHomeCardPreviews.kt#wxjvgx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2052387816, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHeaderRowWithDetailsPreview (TimeClockHomeCardPreviews.kt:11)");
            }
            TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel = new TimeClockHomeCardHeaderModel("TIME CLOCK", "6h 42m");
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 954709226, "CC(remember):TimeClockHomeCardPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardPreviewsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockHomeCardViewKt.TimeClockHeaderRow(modifierM1455backgroundbw27NRU$default, timeClockHomeCardHeaderModel, true, (Function0) objRememberedValue, composerStartRestartGroup, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockHomeCardPreviewsKt.TimeClockHeaderRowWithDetailsPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockHeaderRowNoDetailsPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-371979421);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockHeaderRowNoDetailsPreview)26@1050L2,23@886L225:TimeClockHomeCardPreviews.kt#wxjvgx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-371979421, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHeaderRowNoDetailsPreview (TimeClockHomeCardPreviews.kt:22)");
            }
            TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel = new TimeClockHomeCardHeaderModel("TIME CLOCK", null);
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -989931259, "CC(remember):TimeClockHomeCardPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardPreviewsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockHomeCardViewKt.TimeClockHeaderRow(modifierM1455backgroundbw27NRU$default, timeClockHomeCardHeaderModel, false, (Function0) objRememberedValue, composerStartRestartGroup, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardPreviewsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockHomeCardPreviewsKt.TimeClockHeaderRowNoDetailsPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
