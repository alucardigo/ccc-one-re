package com.cccis.cccone.views.workFile.areas.vehicleOption.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.component.CircleCheckboxKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOption;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionType;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOptionCheckmarkCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"VehicleOptionCheckmarkCell", "", "vm", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionModel;", "(Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionModel;Landroidx/compose/runtime/Composer;I)V", "Preview_VehicleOptionCheckmarkCell", "(Landroidx/compose/runtime/Composer;I)V", "Preview_CheckmarkCellNotEnabled", "Preview_CheckmarkCellNotSelected", "androidApp", "checkedState", "", "enabledState"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleOptionCheckmarkCellKt {
    static final Unit Preview_CheckmarkCellNotEnabled$lambda$1(int i, Composer composer, int i2) {
        Preview_CheckmarkCellNotEnabled(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_CheckmarkCellNotSelected$lambda$1(int i, Composer composer, int i2) {
        Preview_CheckmarkCellNotSelected(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_VehicleOptionCheckmarkCell$lambda$1(int i, Composer composer, int i2) {
        Preview_VehicleOptionCheckmarkCell(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VehicleOptionCheckmarkCell$lambda$3(VehicleOptionModel vehicleOptionModel, int i, Composer composer, int i2) {
        VehicleOptionCheckmarkCell(vehicleOptionModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void VehicleOptionCheckmarkCell(final VehicleOptionModel vm, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(1405820601);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleOptionCheckmarkCell)N(vm)26@1225L16,27@1283L16,29@1305L988:VehicleOptionCheckmarkCell.kt#93ztsb");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1405820601, i2, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCell (VehicleOptionCheckmarkCell.kt:25)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.isSelectedFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 46214031, "C30@1322L116,34@1447L840:VehicleOptionCheckmarkCell.kt#93ztsb");
            SpacerKt.Spacer(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(2.0f)), ColorKt.getPrimaryBg(), null, 2, null), composerStartRestartGroup, 6);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(SizeKt.m2076height3ABfNKs(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f), 0.0f, 2, null), Dp.m9424constructorimpl(48.0f)), 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2094701878, "C41@1675L415,56@2232L31,53@2103L174:VehicleOptionCheckmarkCell.kt#93ztsb");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            String title = vm.getTitle();
            int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextKt.m3238Text4IGK_g(title, modifierWeight$default, ColorKt.getPrimaryText(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getNormal(), (FontFamily) FontFamily.INSTANCE.getSansSerif(), 0L, (TextDecoration) null, TextAlign.m9270boximpl(iM9282getStarte0LSkKk), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 3120, 120208);
            boolean zVehicleOptionCheckmarkCell$lambda$0 = VehicleOptionCheckmarkCell$lambda$0(stateCollectAsState);
            boolean zVehicleOptionCheckmarkCell$lambda$1 = VehicleOptionCheckmarkCell$lambda$1(stateCollectAsState2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 898872274, "CC(remember):VehicleOptionCheckmarkCell.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VehicleOptionCheckmarkCellKt.VehicleOptionCheckmarkCell$lambda$2$0$0$0(vm, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CircleCheckboxKt.m10673CircleCheckboxt6yy7ic(zVehicleOptionCheckmarkCell$lambda$0, zVehicleOptionCheckmarkCell$lambda$1, 0L, 0L, (Function1) objRememberedValue, composerStartRestartGroup, 0, 12);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.VehicleOptionCheckmarkCell$lambda$3(vm, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleOptionCheckmarkCell$lambda$2$0$0$0(VehicleOptionModel vehicleOptionModel, boolean z) {
        vehicleOptionModel.onOptionCheckUpdated(z);
        return Unit.INSTANCE;
    }

    public static final void Preview_VehicleOptionCheckmarkCell(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-219427878);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_VehicleOptionCheckmarkCell)76@2635L49,76@2627L57:VehicleOptionCheckmarkCell.kt#93ztsb");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-219427878, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_VehicleOptionCheckmarkCell (VehicleOptionCheckmarkCell.kt:64)");
            }
            final VehicleOptionModel vehicleOptionModel = new VehicleOptionModel(new VehicleOption("AT", "Automatic", null, null, null, null, VehicleOptionType.Standard, true, false, TypedValues.AttributesType.TYPE_PATH_ROTATE, null), null, true, 2, null);
            SurfaceKt.m3179SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(2111157782, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.Preview_VehicleOptionCheckmarkCell$lambda$0(vehicleOptionModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.Preview_VehicleOptionCheckmarkCell$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_VehicleOptionCheckmarkCell$lambda$0(VehicleOptionModel vehicleOptionModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@2645L33:VehicleOptionCheckmarkCell.kt#93ztsb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2111157782, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_VehicleOptionCheckmarkCell.<anonymous> (VehicleOptionCheckmarkCell.kt:77)");
            }
            VehicleOptionCheckmarkCell(vehicleOptionModel, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_CheckmarkCellNotEnabled(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1900884779);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CheckmarkCellNotEnabled)95@3024L49,95@3016L57:VehicleOptionCheckmarkCell.kt#93ztsb");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1900884779, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_CheckmarkCellNotEnabled (VehicleOptionCheckmarkCell.kt:83)");
            }
            final VehicleOptionModel vehicleOptionModel = new VehicleOptionModel(new VehicleOption("AT", "Automatic", null, null, null, null, VehicleOptionType.Standard, true, false, TypedValues.AttributesType.TYPE_PATH_ROTATE, null), null, false, 2, null);
            SurfaceKt.m3179SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-89166823, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.Preview_CheckmarkCellNotEnabled$lambda$0(vehicleOptionModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.Preview_CheckmarkCellNotEnabled$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_CheckmarkCellNotEnabled$lambda$0(VehicleOptionModel vehicleOptionModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@3034L33:VehicleOptionCheckmarkCell.kt#93ztsb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-89166823, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_CheckmarkCellNotEnabled.<anonymous> (VehicleOptionCheckmarkCell.kt:96)");
            }
            VehicleOptionCheckmarkCell(vehicleOptionModel, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_CheckmarkCellNotSelected(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1144561113);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CheckmarkCellNotSelected)114@3414L49,114@3406L57:VehicleOptionCheckmarkCell.kt#93ztsb");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1144561113, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_CheckmarkCellNotSelected (VehicleOptionCheckmarkCell.kt:102)");
            }
            final VehicleOptionModel vehicleOptionModel = new VehicleOptionModel(new VehicleOption("AT", "Automatic", null, null, null, null, VehicleOptionType.Standard, false, false, TypedValues.AttributesType.TYPE_PATH_ROTATE, null), null, true, 2, null);
            SurfaceKt.m3179SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1473242901, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.Preview_CheckmarkCellNotSelected$lambda$0(vehicleOptionModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionCheckmarkCellKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionCheckmarkCellKt.Preview_CheckmarkCellNotSelected$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_CheckmarkCellNotSelected$lambda$0(VehicleOptionModel vehicleOptionModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@3424L33:VehicleOptionCheckmarkCell.kt#93ztsb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1473242901, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_CheckmarkCellNotSelected.<anonymous> (VehicleOptionCheckmarkCell.kt:115)");
            }
            VehicleOptionCheckmarkCell(vehicleOptionModel, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean VehicleOptionCheckmarkCell$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean VehicleOptionCheckmarkCell$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
