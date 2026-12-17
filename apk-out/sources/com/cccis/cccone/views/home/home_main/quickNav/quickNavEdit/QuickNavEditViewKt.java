package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.PendoJetpackComposeKt;

/* JADX INFO: compiled from: QuickNavEditView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"QuickNavEditView", "", "model", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditViewModel;", "onDismissed", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class QuickNavEditViewKt {
    static final Unit QuickNavEditView$lambda$1(QuickNavEditViewModel quickNavEditViewModel, Function0 function0, int i, Composer composer, int i2) {
        QuickNavEditView(quickNavEditViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void QuickNavEditView(final QuickNavEditViewModel model, final Function0<Unit> onDismissed, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onDismissed, "onDismissed");
        Composer composerStartRestartGroup = composer.startRestartGroup(295223837);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(QuickNavEditView)N(model,onDismissed)37@1679L16,38@1717L59,76@3054L790,40@1782L2063:QuickNavEditView.kt#798cup");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(model) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismissed) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295223837, i2, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditView (QuickNavEditView.kt:35)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(model.getItemsFlow(), null, composerStartRestartGroup, 0, 1);
            final SheetState sheetStateRememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2);
            composer2 = composerStartRestartGroup;
            ModalBottomSheetKt.m3835ModalBottomSheetYbuCTN8(onDismissed, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(48.0f), 0.0f, 0.0f, 13, null), sheetStateRememberModalBottomSheetState, 0.0f, false, null, 0L, 0L, 0.0f, 0L, ComposableSingletons$QuickNavEditViewKt.INSTANCE.m10993getLambda$152458606$androidApp(), null, null, ComposableLambdaKt.rememberComposableLambda(-1123457665, true, new Function3() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return QuickNavEditViewKt.QuickNavEditView$lambda$0(sheetStateRememberModalBottomSheetState, stateCollectAsState, model, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i2 >> 3) & 14) | 48, 3078, 7160);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditViewKt.QuickNavEditView$lambda$1(model, onDismissed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit QuickNavEditView$lambda$0(SheetState sheetState, State state, final QuickNavEditViewModel quickNavEditViewModel, ColumnScope ModalBottomSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C77@3068L770:QuickNavEditView.kt#798cup");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1123457665, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditView.<anonymous> (QuickNavEditView.kt:77)");
            }
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(BackgroundKt.m1455backgroundbw27NRU$default(PendoJetpackComposeKt.pendoStateModifier(Modifier.INSTANCE, sheetState), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(8.0f), 0.0f, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2046paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1098380480, "C85@3394L189,94@3695L36,92@3601L223:QuickNavEditView.kt#798cup");
            BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getDividerGrey(), null, 2, null), Dp.m9424constructorimpl(1.0f)), 0.0f, 1, null), composer, 6);
            List list = (List) state.getValue();
            ComposerKt.sourceInformationMarkerStart(composer, -1350032455, "CC(remember):QuickNavEditView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(quickNavEditViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return QuickNavEditViewKt.QuickNavEditView$lambda$0$0$0$0(quickNavEditViewModel, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCReorderableListViewKt.CCCReorderableListView(list, (Function2) objRememberedValue, ComposableSingletons$QuickNavEditViewKt.INSTANCE.m10994getLambda$1813973889$androidApp(), composer, 384);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickNavEditView$lambda$0$0$0$0(QuickNavEditViewModel quickNavEditViewModel, int i, int i2) {
        quickNavEditViewModel.swap(i, i2);
        return Unit.INSTANCE;
    }
}
