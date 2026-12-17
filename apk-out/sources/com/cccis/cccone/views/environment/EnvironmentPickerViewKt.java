package com.cccis.cccone.views.environment;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.xrfmobile.authentication.EnvironmentPickerViewModel;
import com.cccis.cccone.xrfmobile.services.environment.EnvironmentSetting;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentPickerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"EnvironmentPickerView", "", "viewModel", "Lcom/cccis/cccone/xrfmobile/authentication/EnvironmentPickerViewModel;", "(Lcom/cccis/cccone/xrfmobile/authentication/EnvironmentPickerViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EnvironmentPickerViewKt {
    static final Unit EnvironmentPickerView$lambda$1(EnvironmentPickerViewModel environmentPickerViewModel, int i, Composer composer, int i2) {
        EnvironmentPickerView(environmentPickerViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EnvironmentPickerView(final EnvironmentPickerViewModel environmentPickerViewModel, Composer composer, final int i) {
        Composer composer2;
        final EnvironmentPickerViewModel viewModel = environmentPickerViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(153245695);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EnvironmentPickerView)N(viewModel)23@982L16,24@1059L16,26@1081L924:EnvironmentPickerView.kt#mw1wh6");
        int i2 = (i & 6) == 0 ? i | (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153245695, i2, -1, "com.cccis.cccone.views.environment.EnvironmentPickerView (EnvironmentPickerView.kt:21)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getEnvironments(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getSelectedEnvironment(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(32.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1838998824, "C27@1165L217:EnvironmentPickerView.kt#mw1wh6");
            int i3 = 1;
            TextKt.m4297TextNvy7gAk("Environment️", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(32.0f), 1, null), ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(32), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597878, 0, 262056);
            Composer composer3 = composerStartRestartGroup;
            composer3.startReplaceGroup(1880347733);
            ComposerKt.sourceInformation(composer3, "*42@1761L39,44@1905L83,36@1433L556");
            for (final EnvironmentSetting environmentSetting : (Iterable) stateCollectAsState.getValue()) {
                String name = environmentSetting.getName();
                long primaryBlue = Intrinsics.areEqual(environmentSetting.getName(), ((EnvironmentSetting) stateCollectAsState2.getValue()).getName()) ? ColorKt.getPrimaryBlue() : Color.INSTANCE.m6624getWhite0d7_KjU();
                long sp = TextUnitKt.getSp(18);
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), 0.0f, Dp.m9424constructorimpl(10.0f), i3, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 460466676, "CC(remember):EnvironmentPickerView.kt#9igjgp");
                Object objRememberedValue = composer3.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer3.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                IndicationNodeFactory indicationNodeFactoryM3987rippleH2RKhps$default = RippleKt.m3987rippleH2RKhps$default(true, 0.0f, ColorKt.getPrimaryBlue(), 2, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 460471328, "CC(remember):EnvironmentPickerView.kt#9igjgp");
                boolean zChangedInstance = composer3.changedInstance(environmentPickerViewModel) | composer3.changedInstance(environmentSetting);
                Object objRememberedValue2 = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.environment.EnvironmentPickerViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EnvironmentPickerViewKt.EnvironmentPickerView$lambda$0$0$1$0(environmentPickerViewModel, environmentSetting);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer4 = composer3;
                TextKt.m4297TextNvy7gAk(name, ClickableKt.m1486clickableO2vRcR0$default(modifierM2046paddingVpY3zN4$default, mutableInteractionSource, indicationNodeFactoryM3987rippleH2RKhps$default, false, null, null, (Function0) objRememberedValue2, 28, null), primaryBlue, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 24576, 0, 262120);
                composer3 = composer4;
                i3 = 1;
            }
            viewModel = environmentPickerViewModel;
            composer2 = composer3;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.environment.EnvironmentPickerViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EnvironmentPickerViewKt.EnvironmentPickerView$lambda$1(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvironmentPickerView$lambda$0$0$1$0(EnvironmentPickerViewModel environmentPickerViewModel, EnvironmentSetting environmentSetting) {
        environmentPickerViewModel.onEnvironmentSelected(environmentSetting);
        return Unit.INSTANCE;
    }
}
