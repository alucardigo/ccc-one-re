package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.MultiLineWrappedTextKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationAnswerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationAnswerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"DisambiguationAnswerView", "", "model", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationAnswerViewModel;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationAnswerViewModel;Landroidx/compose/runtime/Composer;I)V", "Preview_DisambiguationAnswerView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationAnswerViewKt {
    static final Unit DisambiguationAnswerView$lambda$2(DisambiguationAnswerViewModel disambiguationAnswerViewModel, int i, Composer composer, int i2) {
        DisambiguationAnswerView(disambiguationAnswerViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_DisambiguationAnswerView$lambda$0(int i, Composer composer, int i2) {
        Preview_DisambiguationAnswerView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DisambiguationAnswerView(final DisambiguationAnswerViewModel model, Composer composer, final int i) {
        int i2;
        long jM6586copywmQWz5c$default;
        int i3;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1331722418);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DisambiguationAnswerView)N(model)25@1191L16,40@1713L22,27@1213L921:DisambiguationAnswerView.kt#gj3k0k");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1331722418, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationAnswerView (DisambiguationAnswerView.kt:24)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(model.isSelectedFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null), 0.0f, Dp.m9424constructorimpl(7.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(7.0f), 1, null);
            if (((Boolean) stateCollectAsState.getValue()).booleanValue()) {
                jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
            } else {
                jM6586copywmQWz5c$default = model.getIsAiRecommended() ? Color.m6586copywmQWz5c$default(ColorKt.getPurple(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null) : ColorKt.getPartUkGroupBg();
            }
            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1454backgroundbw27NRU(modifierM2048paddingqDBjuR0$default, jM6586copywmQWz5c$default, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 115030788, "CC(remember):DisambiguationAnswerView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(model);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationAnswerViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DisambiguationAnswerViewKt.DisambiguationAnswerView$lambda$0$0(model);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2047paddingqDBjuR0, false, null, null, null, (Function0) objRememberedValue, 15, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1033678993, "C43@1808L320:DisambiguationAnswerView.kt#gj3k0k");
            String answerText = model.getAnswerText();
            if (((Boolean) stateCollectAsState.getValue()).booleanValue()) {
                i3 = R.color.white;
            } else {
                i3 = model.getIsAiRecommended() ? R.color.secondaryPurple : R.color.midGrey;
            }
            MultiLineWrappedTextKt.MultiLineWrappedText(answerText, i3, R.style.Text_Disambiguation_Answer, null, composerStartRestartGroup, 0, 8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationAnswerViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationAnswerViewKt.DisambiguationAnswerView$lambda$2(model, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisambiguationAnswerView$lambda$0$0(DisambiguationAnswerViewModel disambiguationAnswerViewModel) {
        disambiguationAnswerViewModel.onSelected();
        return Unit.INSTANCE;
    }

    public static final void Preview_DisambiguationAnswerView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1921101309);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_DisambiguationAnswerView)59@2241L1034:DisambiguationAnswerView.kt#gj3k0k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1921101309, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.Preview_DisambiguationAnswerView (DisambiguationAnswerView.kt:58)");
            }
            FlowLayoutKt.FlowRow(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), null, null, null, 0, 0, ComposableSingletons$DisambiguationAnswerViewKt.INSTANCE.m11350getLambda$305177346$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationAnswerViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationAnswerViewKt.Preview_DisambiguationAnswerView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
