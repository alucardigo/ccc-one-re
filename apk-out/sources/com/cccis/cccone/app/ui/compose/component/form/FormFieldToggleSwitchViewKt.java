package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldPropertyViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormFieldToggleSwitchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"FormFieldToggleSwitchView", "", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldPropertyViewModel;", "onChange", "Lkotlin/Function1;", "", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldPropertyViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FormFieldToggleSwitchViewPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldToggleSwitchViewKt {
    static final Unit FormFieldToggleSwitchView$lambda$2(ToggleSwitchFormFieldPropertyViewModel toggleSwitchFormFieldPropertyViewModel, Function1 function1, int i, Composer composer, int i2) {
        FormFieldToggleSwitchView(toggleSwitchFormFieldPropertyViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FormFieldToggleSwitchViewPreview$lambda$1(int i, Composer composer, int i2) {
        FormFieldToggleSwitchViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FormFieldToggleSwitchView(final ToggleSwitchFormFieldPropertyViewModel viewModel, final Function1<? super Boolean, Unit> onChange, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2074335813);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldToggleSwitchView)N(viewModel,onChange)27@1157L16,29@1179L829:FormFieldToggleSwitchView.kt#4no5a7");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onChange) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2074335813, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchView (FormFieldToggleSwitchView.kt:26)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2002010746, "C36@1408L109,47@1719L273,44@1637L44,41@1526L476:FormFieldToggleSwitchView.kt#4no5a7");
            int i3 = i2;
            TextKt.m4297TextNvy7gAk(FormFieldToggleSwitchView$lambda$0(stateCollectAsState).getLabel(), null, ColorsKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 262122);
            boolean zIsEnabled = FormFieldToggleSwitchView$lambda$0(stateCollectAsState).isEnabled();
            boolean zIsOn = FormFieldToggleSwitchView$lambda$0(stateCollectAsState).isOn();
            SwitchColors switchColorsM4184colorsV1nXRL4 = SwitchDefaults.INSTANCE.m4184colorsV1nXRL4(Color.INSTANCE.m6624getWhite0d7_KjU(), ColorsKt.getPrimaryBlue(), 0L, 0L, Color.INSTANCE.m6624getWhite0d7_KjU(), ColorsKt.getDividerGrey(), ColorsKt.getDisabledGrey(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 1794102, SwitchDefaults.$stable << 18, 65420);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1450061091, "CC(remember):FormFieldToggleSwitchView.kt#9igjgp");
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldToggleSwitchViewKt.FormFieldToggleSwitchView$lambda$1$0$0(onChange, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SwitchKt.Switch(zIsOn, (Function1) objRememberedValue, null, null, zIsEnabled, switchColorsM4184colorsV1nXRL4, null, composerStartRestartGroup, 0, 76);
            composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldToggleSwitchViewKt.FormFieldToggleSwitchView$lambda$2(viewModel, onChange, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldToggleSwitchView$lambda$1$0$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static final void FormFieldToggleSwitchViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1178375791);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldToggleSwitchViewPreview)71@2387L36,69@2306L123:FormFieldToggleSwitchView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178375791, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchViewPreview (FormFieldToggleSwitchView.kt:61)");
            }
            final ToggleSwitchFormFieldPropertyViewModel toggleSwitchFormFieldPropertyViewModel = new ToggleSwitchFormFieldPropertyViewModel(new ToggleSwitchFormFieldProperty("id", "Enable Feature", true, false, false, false, 56, (DefaultConstructorMarker) null));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1452220397, "CC(remember):FormFieldToggleSwitchView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(toggleSwitchFormFieldPropertyViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldToggleSwitchViewKt.FormFieldToggleSwitchViewPreview$lambda$0$0(toggleSwitchFormFieldPropertyViewModel, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FormFieldToggleSwitchView(toggleSwitchFormFieldPropertyViewModel, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldToggleSwitchViewKt.FormFieldToggleSwitchViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldToggleSwitchViewPreview$lambda$0$0(ToggleSwitchFormFieldPropertyViewModel toggleSwitchFormFieldPropertyViewModel, boolean z) {
        toggleSwitchFormFieldPropertyViewModel.onValueChanged(z);
        return Unit.INSTANCE;
    }

    private static final ToggleSwitchFormFieldProperty FormFieldToggleSwitchView$lambda$0(State<ToggleSwitchFormFieldProperty> state) {
        return state.getValue();
    }
}
