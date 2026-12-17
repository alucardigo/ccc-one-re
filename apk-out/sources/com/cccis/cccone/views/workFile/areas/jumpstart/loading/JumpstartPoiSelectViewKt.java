package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.TextKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ChainStyle;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.LayoutReference;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.areas.vehicle.VehicleCommonKt;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartPoiSelectView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a/\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0012"}, d2 = {"JumpstartPoiSelectView", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;", "bottomSheetSelectCallback", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PoiButton", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "currentlySelectedPoi", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/domainobjects/PointOfImpact;Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;Lcom/cccis/cccone/domainobjects/PointOfImpact;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Preview_PoiButtonSelected", "(Landroidx/compose/runtime/Composer;I)V", "Preview_PoiButtonUnselected", "Preview_JumpstartPoiSelectView", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JumpstartPoiSelectViewKt {
    static final Unit JumpstartPoiSelectView$lambda$2(IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        JumpstartPoiSelectView(iJumpstartPoiSelectViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PoiButton$lambda$2(PointOfImpact pointOfImpact, IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, PointOfImpact pointOfImpact2, Modifier modifier, int i, Composer composer, int i2) {
        PoiButton(pointOfImpact, iJumpstartPoiSelectViewModel, pointOfImpact2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_JumpstartPoiSelectView$lambda$1(int i, Composer composer, int i2) {
        Preview_JumpstartPoiSelectView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_PoiButtonSelected$lambda$1(int i, Composer composer, int i2) {
        Preview_PoiButtonSelected(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_PoiButtonUnselected$lambda$1(int i, Composer composer, int i2) {
        Preview_PoiButtonUnselected(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x042e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0453  */
    /* JADX WARN: Code duplicated, block: B:114:0x047c  */
    /* JADX WARN: Code duplicated, block: B:117:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:119:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:122:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:57:0x021b  */
    /* JADX WARN: Code duplicated, block: B:60:0x023c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0277  */
    /* JADX WARN: Code duplicated, block: B:70:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x032a  */
    /* JADX WARN: Code duplicated, block: B:79:0x032c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0336  */
    /* JADX WARN: Code duplicated, block: B:86:0x0371  */
    /* JADX WARN: Code duplicated, block: B:89:0x0391  */
    /* JADX WARN: Code duplicated, block: B:92:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:93:0x03be  */
    /* JADX WARN: Code duplicated, block: B:96:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:99:0x03f8  */
    public static final void JumpstartPoiSelectView(final IJumpstartPoiSelectViewModel viewModel, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function2;
        Function0<ComposeUiNode> constructor;
        final PointOfImpact pointOfImpact;
        Density density;
        Object objRememberedValue;
        final Measurer2 measurer2;
        Object objRememberedValue2;
        final ConstraintLayoutScope constraintLayoutScope;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl;
        Object objRememberedValue5;
        final MutableState mutableState2;
        boolean zChangedInstance;
        MeasurePolicy measurePolicy;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        boolean z2;
        String string;
        Density density2;
        Object objRememberedValue8;
        final Measurer2 measurer3;
        Object objRememberedValue9;
        final ConstraintLayoutScope constraintLayoutScope2;
        Object objRememberedValue10;
        final MutableState mutableState3;
        Object objRememberedValue11;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl2;
        Object objRememberedValue12;
        final MutableState mutableState4;
        final int i4;
        boolean zChangedInstance3;
        MeasurePolicy measurePolicyRememberedValue;
        Object objRememberedValue13;
        boolean zChangedInstance4;
        Object objRememberedValue14;
        Object objRememberedValue15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1997242851);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(JumpstartPoiSelectView)N(viewModel,bottomSheetSelectCallback)38@1638L2,40@1649L10853:JumpstartPoiSelectView.kt#embway");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -499997755, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function2 = (Function0) objRememberedValue15;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1997242851, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectView (JumpstartPoiSelectView.kt:39)");
                }
                Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(8.0f));
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2044padding3ABfNKs);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1024393111, "C47@1911L16,49@1943L6560,208@8513L40,212@8705L3791:JumpstartPoiSelectView.kt#embway");
                pointOfImpact = (PointOfImpact) SnapshotStateKt.collectAsState(viewModel.getSelectedPoiStateFlow(), null, composerStartRestartGroup, 0, 1).getValue();
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                Modifier.Companion companion = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                measurer2 = (Measurer2) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState2 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    final int i6 = 257;
                    measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer4 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer4.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicy);
                } else {
                    measurePolicy = objRememberedValue16;
                }
                MeasurePolicy measurePolicy2 = (MeasurePolicy) measurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            MutableState mutableState5 = mutableState;
                            mutableState5.setValue(Boolean.valueOf(!((Boolean) mutableState5.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final Function0 function3 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i7) {
                        ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i7 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i7, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                            composer2.startReplaceGroup(1124722236);
                            ComposerKt.sourceInformation(composer2, "C64@2609L118,69@2855L221,63@2576L587,83@3403L189,79@3177L482,95@3908L188,91@3673L490,107@4413L189,103@4177L492,118@4899L175,115@4683L405,128@5319L174,125@5102L405,138@5732L175,135@5521L400,148@6148L174,145@5935L401,158@6568L173,155@6350L405,168@6989L172,165@6769L406,178@7400L173,175@7189L398,188@7814L175,185@7601L402,199@8237L189,195@8017L476:JumpstartPoiSelectView.kt#embway");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent6 = constrainedLayoutReferencesCreateRefs.component6();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent7 = constrainedLayoutReferencesCreateRefs.component7();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent8 = constrainedLayoutReferencesCreateRefs.component8();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent9 = constrainedLayoutReferencesCreateRefs.component9();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent10 = constrainedLayoutReferencesCreateRefs.component10();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent11 = constrainedLayoutReferencesCreateRefs.component11();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent12 = constrainedLayoutReferencesCreateRefs.component12();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent13 = constrainedLayoutReferencesCreateRefs.component13();
                            constraintLayoutScope3.createVerticalChain(new LayoutReference[]{constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent7, constrainedLayoutReferenceComponent9, constrainedLayoutReferenceComponent11}, ChainStyle.INSTANCE.getSpread());
                            constraintLayoutScope3.createVerticalChain(new LayoutReference[]{constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent8, constrainedLayoutReferenceComponent10, constrainedLayoutReferenceComponent12}, ChainStyle.INSTANCE.getSpread());
                            ImmutableVehicle vehicle = viewModel.getVehicle();
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(vehicle != null ? VehicleCommonKt.poiImageResId(vehicle) : R.drawable.vehicle_car_bw, composer2, 0);
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729039917, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            Object objRememberedValue17 = composer2.rememberedValue();
                            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue17 = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$1$1.INSTANCE;
                                composer2.updateRememberedValue(objRememberedValue17);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ImageKt.Image(painterPainterResource, (String) null, SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(constraintLayoutScope3.constrainAs(companion2, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue17), Dp.m9424constructorimpl(142.5f)), Dp.m9424constructorimpl(250.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, Painter.$stable | 48, 120);
                            PointOfImpact pointOfImpact2 = PointOfImpact.POI12;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel = viewModel;
                            PointOfImpact pointOfImpact3 = pointOfImpact;
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729057421, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue18 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue18 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$2$1(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue18);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact2, iJumpstartPoiSelectViewModel, pointOfImpact3, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion3, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue18), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f)), composer2, 6);
                            PointOfImpact pointOfImpact4 = PointOfImpact.POI11;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel2 = viewModel;
                            PointOfImpact pointOfImpact5 = pointOfImpact;
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729073580, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent5);
                            Object objRememberedValue19 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue19 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent5);
                                composer2.updateRememberedValue(objRememberedValue19);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact4, iJumpstartPoiSelectViewModel2, pointOfImpact5, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion4, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue19), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f)), composer2, 6);
                            PointOfImpact pointOfImpact6 = PointOfImpact.POI1;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel3 = viewModel;
                            PointOfImpact pointOfImpact7 = pointOfImpact;
                            Modifier.Companion companion5 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729089741, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent6);
                            Object objRememberedValue20 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue20 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$4$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent6);
                                composer2.updateRememberedValue(objRememberedValue20);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact6, iJumpstartPoiSelectViewModel3, pointOfImpact7, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion5, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue20), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f)), composer2, 6);
                            PointOfImpact pointOfImpact8 = PointOfImpact.POI10;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel4 = viewModel;
                            PointOfImpact pointOfImpact9 = pointOfImpact;
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729105279, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged4 = composer2.changed(constrainedLayoutReferenceComponent3) | composer2.changed(constrainedLayoutReferenceComponent7);
                            Object objRememberedValue21 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue21 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$5$1(constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent7);
                                composer2.updateRememberedValue(objRememberedValue21);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact8, iJumpstartPoiSelectViewModel4, pointOfImpact9, constraintLayoutScope3.constrainAs(companion6, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue21), composer2, 6);
                            PointOfImpact pointOfImpact10 = PointOfImpact.POI2;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel5 = viewModel;
                            PointOfImpact pointOfImpact11 = pointOfImpact;
                            Modifier.Companion companion7 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729118718, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged5 = composer2.changed(constrainedLayoutReferenceComponent4) | composer2.changed(constrainedLayoutReferenceComponent8);
                            Object objRememberedValue22 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue22 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$6$1(constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent8);
                                composer2.updateRememberedValue(objRememberedValue22);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact10, iJumpstartPoiSelectViewModel5, pointOfImpact11, constraintLayoutScope3.constrainAs(companion7, constrainedLayoutReferenceComponent6, (Function1) objRememberedValue22), composer2, 6);
                            PointOfImpact pointOfImpact12 = PointOfImpact.POI9;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel6 = viewModel;
                            PointOfImpact pointOfImpact13 = pointOfImpact;
                            Modifier.Companion companion8 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729131935, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged6 = composer2.changed(constrainedLayoutReferenceComponent5) | composer2.changed(constrainedLayoutReferenceComponent9);
                            Object objRememberedValue23 = composer2.rememberedValue();
                            if (zChanged6 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue23 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$7$1(constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent9);
                                composer2.updateRememberedValue(objRememberedValue23);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact12, iJumpstartPoiSelectViewModel6, pointOfImpact13, constraintLayoutScope3.constrainAs(companion8, constrainedLayoutReferenceComponent7, (Function1) objRememberedValue23), composer2, 6);
                            PointOfImpact pointOfImpact14 = PointOfImpact.POI3;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel7 = viewModel;
                            PointOfImpact pointOfImpact15 = pointOfImpact;
                            Modifier.Companion companion9 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729145246, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged7 = composer2.changed(constrainedLayoutReferenceComponent6) | composer2.changed(constrainedLayoutReferenceComponent10);
                            Object objRememberedValue24 = composer2.rememberedValue();
                            if (zChanged7 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue24 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$8$1(constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent10);
                                composer2.updateRememberedValue(objRememberedValue24);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact14, iJumpstartPoiSelectViewModel7, pointOfImpact15, constraintLayoutScope3.constrainAs(companion9, constrainedLayoutReferenceComponent8, (Function1) objRememberedValue24), composer2, 6);
                            PointOfImpact pointOfImpact16 = PointOfImpact.POI8;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel8 = viewModel;
                            PointOfImpact pointOfImpact17 = pointOfImpact;
                            Modifier.Companion companion10 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729158685, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged8 = composer2.changed(constrainedLayoutReferenceComponent7) | composer2.changed(constrainedLayoutReferenceComponent11);
                            Object objRememberedValue25 = composer2.rememberedValue();
                            if (zChanged8 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue25 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$9$1(constrainedLayoutReferenceComponent7, constrainedLayoutReferenceComponent11);
                                composer2.updateRememberedValue(objRememberedValue25);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact16, iJumpstartPoiSelectViewModel8, pointOfImpact17, constraintLayoutScope3.constrainAs(companion10, constrainedLayoutReferenceComponent9, (Function1) objRememberedValue25), composer2, 6);
                            PointOfImpact pointOfImpact18 = PointOfImpact.POI4;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel9 = viewModel;
                            PointOfImpact pointOfImpact19 = pointOfImpact;
                            Modifier.Companion companion11 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729172156, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged9 = composer2.changed(constrainedLayoutReferenceComponent8) | composer2.changed(constrainedLayoutReferenceComponent12);
                            Object objRememberedValue26 = composer2.rememberedValue();
                            if (zChanged9 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue26 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$10$1(constrainedLayoutReferenceComponent8, constrainedLayoutReferenceComponent12);
                                composer2.updateRememberedValue(objRememberedValue26);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact18, iJumpstartPoiSelectViewModel9, pointOfImpact19, constraintLayoutScope3.constrainAs(companion11, constrainedLayoutReferenceComponent10, (Function1) objRememberedValue26), composer2, 6);
                            PointOfImpact pointOfImpact20 = PointOfImpact.POI7;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel10 = viewModel;
                            PointOfImpact pointOfImpact21 = pointOfImpact;
                            Modifier.Companion companion12 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729185309, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged10 = composer2.changed(constrainedLayoutReferenceComponent9) | composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue27 = composer2.rememberedValue();
                            if (zChanged10 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue27 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$11$1(constrainedLayoutReferenceComponent9, constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue27);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact20, iJumpstartPoiSelectViewModel10, pointOfImpact21, constraintLayoutScope3.constrainAs(companion12, constrainedLayoutReferenceComponent11, (Function1) objRememberedValue27), composer2, 6);
                            PointOfImpact pointOfImpact22 = PointOfImpact.POI5;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel11 = viewModel;
                            PointOfImpact pointOfImpact23 = pointOfImpact;
                            Modifier.Companion companion13 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729198559, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged11 = composer2.changed(constrainedLayoutReferenceComponent10) | composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue28 = composer2.rememberedValue();
                            if (zChanged11 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue28 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$12$1(constrainedLayoutReferenceComponent10, constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue28);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact22, iJumpstartPoiSelectViewModel11, pointOfImpact23, constraintLayoutScope3.constrainAs(companion13, constrainedLayoutReferenceComponent12, (Function1) objRememberedValue28), composer2, 6);
                            PointOfImpact pointOfImpact24 = PointOfImpact.POI6;
                            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel12 = viewModel;
                            PointOfImpact pointOfImpact25 = pointOfImpact;
                            Modifier.Companion companion14 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 729212109, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged12 = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue29 = composer2.rememberedValue();
                            if (zChanged12 || objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue29 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$13$1(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue29);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact24, iJumpstartPoiSelectViewModel12, pointOfImpact25, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion14, constrainedLayoutReferenceComponent13, (Function1) objRememberedValue29), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f)), composer2, 6);
                            composer2.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function3, composer2, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), measurePolicy2, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f)), composerStartRestartGroup, 6);
                if (pointOfImpact != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (pointOfImpact != null || (string = pointOfImpact.toString()) == null) {
                    string = "Primary";
                }
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density2 = (Density) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Measurer2(density2);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                measurer3 = (Measurer2) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                constraintLayoutScope2 = (ConstraintLayoutScope) objRememberedValue9;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState3 = (MutableState) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new ConstraintSetForInlineDsl(constraintLayoutScope2);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                constraintSetForInlineDsl2 = (ConstraintSetForInlineDsl) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                mutableState4 = (MutableState) objRememberedValue12;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i4 = 257;
                zChangedInstance3 = composerStartRestartGroup.changedInstance(measurer3) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$7
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            mutableState4.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer3.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl2, list, linkedHashMap, i4);
                            mutableState3.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer4 = measurer3;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$7.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer4.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                }
                MeasurePolicy measurePolicy3 = (MeasurePolicy) measurePolicyRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            MutableState mutableState5 = mutableState3;
                            mutableState5.setValue(Boolean.valueOf(!((Boolean) mutableState5.getValue()).booleanValue()));
                            constraintSetForInlineDsl2.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                final Function0 function4 = (Function0) objRememberedValue13;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance4 = composerStartRestartGroup.changedInstance(measurer3);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$9
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final String str = string;
                final boolean z3 = z2;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(companion2, false, (Function1) objRememberedValue14, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i7) {
                        int i8;
                        ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i7 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i7, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState4.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                            constraintLayoutScope2.reset();
                            ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                            composer2.startReplaceGroup(1978369302);
                            ComposerKt.sourceInformation(composer2, "C222@9125L70,215@8808L388,236@9628L128,229@9343L20,227@9254L2577,288@11999L48,292@12219L249,286@11898L588:JumpstartPoiSelectView.kt#embway");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            long midGrey = ColorKt.getMidGrey();
                            long sp = TextUnitKt.getSp(11);
                            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(AlphaKt.alpha(Modifier.INSTANCE, z3 ? 1.0f : 0.0f), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, 618016461, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            Object objRememberedValue17 = composer2.rememberedValue();
                            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue17 = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$1$1.INSTANCE;
                                composer2.updateRememberedValue(objRememberedValue17);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            TextKt.m3238Text4IGK_g("Primary", constraintLayoutScope3.constrainAs(modifierM1455backgroundbw27NRU$default, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue17), midGrey, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3462, 0, 131056);
                            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(0.0f)), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, 618032615, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue18 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue18 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$2$1(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue18);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue18);
                            if (z3) {
                                composer2.startReplaceGroup(618039721);
                                ComposerKt.sourceInformation(composer2, "241@9853L34");
                                i8 = R.color.primaryText;
                            } else {
                                composer2.startReplaceGroup(618041051);
                                ComposerKt.sourceInformation(composer2, "241@9893L84");
                                i8 = R.color.darkText_others;
                            }
                            long jColorResource = ColorResources_androidKt.colorResource(i8, composer2, 0);
                            composer2.endReplaceGroup();
                            TextStyle textStyle = new TextStyle(jColorResource, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                            String str2 = str;
                            ComposerKt.sourceInformationMarkerStart(composer2, 618023387, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            Object objRememberedValue19 = composer2.rememberedValue();
                            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue19 = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$3$1.INSTANCE;
                                composer2.updateRememberedValue(objRememberedValue19);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            BasicTextFieldKt.BasicTextField(str2, (Function1<? super String, Unit>) objRememberedValue19, modifierConstrainAs, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, false, 1, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableSingletons$JumpstartPoiSelectViewKt.INSTANCE.getLambda$1285898660$androidApp(), composer2, 805309488, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 32208);
                            ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14);
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, 618115648, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                            boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent2);
                            Object objRememberedValue20 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue20 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$4$1(constrainedLayoutReferenceComponent2);
                                composer2.updateRememberedValue(objRememberedValue20);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ButtonKt.Button(function2, constraintLayoutScope3.constrainAs(modifierFillMaxWidth$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue20), false, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$JumpstartPoiSelectViewKt.INSTANCE.m11354getLambda$2109657641$androidApp(), composer2, 805306368, 492);
                            composer2.endReplaceGroup();
                            if (constraintLayoutScope2.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function4, composer2, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), measurePolicy3, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function2;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectViewKt.JumpstartPoiSelectView$lambda$2(viewModel, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -499997755, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function2 = (Function0) objRememberedValue15;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1997242851, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectView (JumpstartPoiSelectView.kt:39)");
            }
            Modifier modifierM2044padding3ABfNKs2 = PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(8.0f));
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2044padding3ABfNKs2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1024393111, "C47@1911L16,49@1943L6560,208@8513L40,212@8705L3791:JumpstartPoiSelectView.kt#embway");
            pointOfImpact = (PointOfImpact) SnapshotStateKt.collectAsState(viewModel.getSelectedPoiStateFlow(), null, composerStartRestartGroup, 0, 1).getValue();
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            measurer2 = (Measurer2) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                final int i7 = 257;
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i7);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer4 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer4.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicy);
            } else {
                final int i8 = 257;
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i8);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer4 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer4.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicy);
            }
            MeasurePolicy measurePolicy4 = (MeasurePolicy) measurePolicy;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        MutableState mutableState5 = mutableState;
                        mutableState5.setValue(Boolean.valueOf(!((Boolean) mutableState5.getValue()).booleanValue()));
                        constraintSetForInlineDsl.setKnownDirty(true);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final Function0 function5 = (Function0) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(companion3, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i9 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i9, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                        composer2.startReplaceGroup(1124722236);
                        ComposerKt.sourceInformation(composer2, "C64@2609L118,69@2855L221,63@2576L587,83@3403L189,79@3177L482,95@3908L188,91@3673L490,107@4413L189,103@4177L492,118@4899L175,115@4683L405,128@5319L174,125@5102L405,138@5732L175,135@5521L400,148@6148L174,145@5935L401,158@6568L173,155@6350L405,168@6989L172,165@6769L406,178@7400L173,175@7189L398,188@7814L175,185@7601L402,199@8237L189,195@8017L476:JumpstartPoiSelectView.kt#embway");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent6 = constrainedLayoutReferencesCreateRefs.component6();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent7 = constrainedLayoutReferencesCreateRefs.component7();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent8 = constrainedLayoutReferencesCreateRefs.component8();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent9 = constrainedLayoutReferencesCreateRefs.component9();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent10 = constrainedLayoutReferencesCreateRefs.component10();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent11 = constrainedLayoutReferencesCreateRefs.component11();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent12 = constrainedLayoutReferencesCreateRefs.component12();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent13 = constrainedLayoutReferencesCreateRefs.component13();
                        constraintLayoutScope3.createVerticalChain(new LayoutReference[]{constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent7, constrainedLayoutReferenceComponent9, constrainedLayoutReferenceComponent11}, ChainStyle.INSTANCE.getSpread());
                        constraintLayoutScope3.createVerticalChain(new LayoutReference[]{constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent8, constrainedLayoutReferenceComponent10, constrainedLayoutReferenceComponent12}, ChainStyle.INSTANCE.getSpread());
                        ImmutableVehicle vehicle = viewModel.getVehicle();
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(vehicle != null ? VehicleCommonKt.poiImageResId(vehicle) : R.drawable.vehicle_car_bw, composer2, 0);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729039917, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        Object objRememberedValue18 = composer2.rememberedValue();
                        if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue18 = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$1$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue18);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ImageKt.Image(painterPainterResource, (String) null, SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(constraintLayoutScope3.constrainAs(companion4, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue18), Dp.m9424constructorimpl(142.5f)), Dp.m9424constructorimpl(250.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, Painter.$stable | 48, 120);
                        PointOfImpact pointOfImpact2 = PointOfImpact.POI12;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel = viewModel;
                        PointOfImpact pointOfImpact3 = pointOfImpact;
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729057421, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue19 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue19 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$2$1(constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue19);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact2, iJumpstartPoiSelectViewModel, pointOfImpact3, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion5, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue19), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f)), composer2, 6);
                        PointOfImpact pointOfImpact4 = PointOfImpact.POI11;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel2 = viewModel;
                        PointOfImpact pointOfImpact5 = pointOfImpact;
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729073580, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent5);
                        Object objRememberedValue110 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue110 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue110 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent5);
                            composer2.updateRememberedValue(objRememberedValue110);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact4, iJumpstartPoiSelectViewModel2, pointOfImpact5, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion6, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue110), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f)), composer2, 6);
                        PointOfImpact pointOfImpact6 = PointOfImpact.POI1;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel3 = viewModel;
                        PointOfImpact pointOfImpact7 = pointOfImpact;
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729089741, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent6);
                        Object objRememberedValue20 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue20 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$4$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent6);
                            composer2.updateRememberedValue(objRememberedValue20);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact6, iJumpstartPoiSelectViewModel3, pointOfImpact7, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion7, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue20), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f)), composer2, 6);
                        PointOfImpact pointOfImpact8 = PointOfImpact.POI10;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel4 = viewModel;
                        PointOfImpact pointOfImpact9 = pointOfImpact;
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729105279, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged4 = composer2.changed(constrainedLayoutReferenceComponent3) | composer2.changed(constrainedLayoutReferenceComponent7);
                        Object objRememberedValue21 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue21 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$5$1(constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent7);
                            composer2.updateRememberedValue(objRememberedValue21);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact8, iJumpstartPoiSelectViewModel4, pointOfImpact9, constraintLayoutScope3.constrainAs(companion8, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue21), composer2, 6);
                        PointOfImpact pointOfImpact10 = PointOfImpact.POI2;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel5 = viewModel;
                        PointOfImpact pointOfImpact11 = pointOfImpact;
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729118718, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged5 = composer2.changed(constrainedLayoutReferenceComponent4) | composer2.changed(constrainedLayoutReferenceComponent8);
                        Object objRememberedValue22 = composer2.rememberedValue();
                        if (zChanged5 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue22 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$6$1(constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent8);
                            composer2.updateRememberedValue(objRememberedValue22);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact10, iJumpstartPoiSelectViewModel5, pointOfImpact11, constraintLayoutScope3.constrainAs(companion9, constrainedLayoutReferenceComponent6, (Function1) objRememberedValue22), composer2, 6);
                        PointOfImpact pointOfImpact12 = PointOfImpact.POI9;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel6 = viewModel;
                        PointOfImpact pointOfImpact13 = pointOfImpact;
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729131935, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged6 = composer2.changed(constrainedLayoutReferenceComponent5) | composer2.changed(constrainedLayoutReferenceComponent9);
                        Object objRememberedValue23 = composer2.rememberedValue();
                        if (zChanged6 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue23 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$7$1(constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent9);
                            composer2.updateRememberedValue(objRememberedValue23);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact12, iJumpstartPoiSelectViewModel6, pointOfImpact13, constraintLayoutScope3.constrainAs(companion10, constrainedLayoutReferenceComponent7, (Function1) objRememberedValue23), composer2, 6);
                        PointOfImpact pointOfImpact14 = PointOfImpact.POI3;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel7 = viewModel;
                        PointOfImpact pointOfImpact15 = pointOfImpact;
                        Modifier.Companion companion11 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729145246, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged7 = composer2.changed(constrainedLayoutReferenceComponent6) | composer2.changed(constrainedLayoutReferenceComponent10);
                        Object objRememberedValue24 = composer2.rememberedValue();
                        if (zChanged7 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue24 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$8$1(constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent10);
                            composer2.updateRememberedValue(objRememberedValue24);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact14, iJumpstartPoiSelectViewModel7, pointOfImpact15, constraintLayoutScope3.constrainAs(companion11, constrainedLayoutReferenceComponent8, (Function1) objRememberedValue24), composer2, 6);
                        PointOfImpact pointOfImpact16 = PointOfImpact.POI8;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel8 = viewModel;
                        PointOfImpact pointOfImpact17 = pointOfImpact;
                        Modifier.Companion companion12 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729158685, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged8 = composer2.changed(constrainedLayoutReferenceComponent7) | composer2.changed(constrainedLayoutReferenceComponent11);
                        Object objRememberedValue25 = composer2.rememberedValue();
                        if (zChanged8 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue25 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$9$1(constrainedLayoutReferenceComponent7, constrainedLayoutReferenceComponent11);
                            composer2.updateRememberedValue(objRememberedValue25);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact16, iJumpstartPoiSelectViewModel8, pointOfImpact17, constraintLayoutScope3.constrainAs(companion12, constrainedLayoutReferenceComponent9, (Function1) objRememberedValue25), composer2, 6);
                        PointOfImpact pointOfImpact18 = PointOfImpact.POI4;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel9 = viewModel;
                        PointOfImpact pointOfImpact19 = pointOfImpact;
                        Modifier.Companion companion13 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729172156, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged9 = composer2.changed(constrainedLayoutReferenceComponent8) | composer2.changed(constrainedLayoutReferenceComponent12);
                        Object objRememberedValue26 = composer2.rememberedValue();
                        if (zChanged9 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue26 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$10$1(constrainedLayoutReferenceComponent8, constrainedLayoutReferenceComponent12);
                            composer2.updateRememberedValue(objRememberedValue26);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact18, iJumpstartPoiSelectViewModel9, pointOfImpact19, constraintLayoutScope3.constrainAs(companion13, constrainedLayoutReferenceComponent10, (Function1) objRememberedValue26), composer2, 6);
                        PointOfImpact pointOfImpact20 = PointOfImpact.POI7;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel10 = viewModel;
                        PointOfImpact pointOfImpact21 = pointOfImpact;
                        Modifier.Companion companion14 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729185309, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged10 = composer2.changed(constrainedLayoutReferenceComponent9) | composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue27 = composer2.rememberedValue();
                        if (zChanged10 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue27 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$11$1(constrainedLayoutReferenceComponent9, constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue27);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact20, iJumpstartPoiSelectViewModel10, pointOfImpact21, constraintLayoutScope3.constrainAs(companion14, constrainedLayoutReferenceComponent11, (Function1) objRememberedValue27), composer2, 6);
                        PointOfImpact pointOfImpact22 = PointOfImpact.POI5;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel11 = viewModel;
                        PointOfImpact pointOfImpact23 = pointOfImpact;
                        Modifier.Companion companion15 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729198559, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged11 = composer2.changed(constrainedLayoutReferenceComponent10) | composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue28 = composer2.rememberedValue();
                        if (zChanged11 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue28 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$12$1(constrainedLayoutReferenceComponent10, constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue28);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact22, iJumpstartPoiSelectViewModel11, pointOfImpact23, constraintLayoutScope3.constrainAs(companion15, constrainedLayoutReferenceComponent12, (Function1) objRememberedValue28), composer2, 6);
                        PointOfImpact pointOfImpact24 = PointOfImpact.POI6;
                        IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel12 = viewModel;
                        PointOfImpact pointOfImpact25 = pointOfImpact;
                        Modifier.Companion companion16 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 729212109, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged12 = composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue29 = composer2.rememberedValue();
                        if (zChanged12 || objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue29 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$13$1(constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue29);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        JumpstartPoiSelectViewKt.PoiButton(pointOfImpact24, iJumpstartPoiSelectViewModel12, pointOfImpact25, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope3.constrainAs(companion16, constrainedLayoutReferenceComponent13, (Function1) objRememberedValue29), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f)), composer2, 6);
                        composer2.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function5, composer2, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), measurePolicy4, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f)), composerStartRestartGroup, 6);
            if (pointOfImpact != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (pointOfImpact != null) {
                string = "Primary";
            } else {
                string = "Primary";
            }
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density2 = (Density) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Measurer2(density2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            measurer3 = (Measurer2) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            constraintLayoutScope2 = (ConstraintLayoutScope) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            mutableState3 = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new ConstraintSetForInlineDsl(constraintLayoutScope2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            constraintSetForInlineDsl2 = (ConstraintSetForInlineDsl) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            mutableState4 = (MutableState) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            i4 = 257;
            zChangedInstance3 = composerStartRestartGroup.changedInstance(measurer3) | composerStartRestartGroup.changed(257);
            measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$7
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState4.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer3.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl2, list, linkedHashMap, i4);
                        mutableState3.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer4 = measurer3;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$7.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer4.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            } else {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$7
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState4.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer3.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl2, list, linkedHashMap, i4);
                        mutableState3.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer4 = measurer3;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$7.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer4.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            MeasurePolicy measurePolicy5 = (MeasurePolicy) measurePolicyRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        MutableState mutableState5 = mutableState3;
                        mutableState5.setValue(Boolean.valueOf(!((Boolean) mutableState5.getValue()).booleanValue()));
                        constraintSetForInlineDsl2.setKnownDirty(true);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            final Function0 function6 = (Function0) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance4 = composerStartRestartGroup.changedInstance(measurer3);
            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                objRememberedValue14 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$9
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            } else {
                objRememberedValue14 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$9
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final String str2 = string;
            final boolean z4 = z2;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(companion4, false, (Function1) objRememberedValue14, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    int i10;
                    ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i9 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i9, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState4.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                        constraintLayoutScope2.reset();
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                        composer2.startReplaceGroup(1978369302);
                        ComposerKt.sourceInformation(composer2, "C222@9125L70,215@8808L388,236@9628L128,229@9343L20,227@9254L2577,288@11999L48,292@12219L249,286@11898L588:JumpstartPoiSelectView.kt#embway");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        long midGrey = ColorKt.getMidGrey();
                        long sp = TextUnitKt.getSp(11);
                        Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(AlphaKt.alpha(Modifier.INSTANCE, z4 ? 1.0f : 0.0f), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 618016461, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        Object objRememberedValue18 = composer2.rememberedValue();
                        if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue18 = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$1$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue18);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TextKt.m3238Text4IGK_g("Primary", constraintLayoutScope3.constrainAs(modifierM1455backgroundbw27NRU$default, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue18), midGrey, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3462, 0, 131056);
                        Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(0.0f)), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 618032615, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue19 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue19 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$2$1(constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue19);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue19);
                        if (z4) {
                            composer2.startReplaceGroup(618039721);
                            ComposerKt.sourceInformation(composer2, "241@9853L34");
                            i10 = R.color.primaryText;
                        } else {
                            composer2.startReplaceGroup(618041051);
                            ComposerKt.sourceInformation(composer2, "241@9893L84");
                            i10 = R.color.darkText_others;
                        }
                        long jColorResource = ColorResources_androidKt.colorResource(i10, composer2, 0);
                        composer2.endReplaceGroup();
                        TextStyle textStyle = new TextStyle(jColorResource, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                        String str3 = str2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 618023387, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        Object objRememberedValue110 = composer2.rememberedValue();
                        if (objRememberedValue110 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue110 = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$3$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue110);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        BasicTextFieldKt.BasicTextField(str3, (Function1<? super String, Unit>) objRememberedValue110, modifierConstrainAs, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, false, 1, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableSingletons$JumpstartPoiSelectViewKt.INSTANCE.getLambda$1285898660$androidApp(), composer2, 805309488, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 32208);
                        ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 618115648, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                        boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue20 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue20 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$2$4$1(constrainedLayoutReferenceComponent2);
                            composer2.updateRememberedValue(objRememberedValue20);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.Button(function2, constraintLayoutScope3.constrainAs(modifierFillMaxWidth$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue20), false, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$JumpstartPoiSelectViewKt.INSTANCE.m11354getLambda$2109657641$androidApp(), composer2, 805306368, 492);
                        composer2.endReplaceGroup();
                        if (constraintLayoutScope2.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function6, composer2, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), measurePolicy5, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectViewKt.JumpstartPoiSelectView$lambda$2(viewModel, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PoiButton(final PointOfImpact poi, final IJumpstartPoiSelectViewModel viewModel, final PointOfImpact pointOfImpact, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(poi, "poi");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-322750485);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PoiButton)N(poi,viewModel,currentlySelectedPoi,modifier):JumpstartPoiSelectView.kt#embway");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(poi.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(pointOfImpact == null ? -1 : pointOfImpact.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-322750485, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.PoiButton (JumpstartPoiSelectView.kt:309)");
            }
            if (pointOfImpact == poi) {
                composerStartRestartGroup.startReplaceGroup(1372284470);
                ComposerKt.sourceInformation(composerStartRestartGroup, "313@12846L53,312@12748L60,311@12718L289");
                int i3 = i2;
                ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.Companion.m6612hsvJlNiLsg$default(Color.INSTANCE, 24.0f, 1.0f, 1.0f, 0.0f, null, 24, null), 0L, 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 14);
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier, Dp.m9424constructorimpl(30.0f)), Dp.m9424constructorimpl(30.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -925563353, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                boolean z = ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(viewModel))) | ((i3 & 14) == 4);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartPoiSelectViewKt.PoiButton$lambda$0$0(viewModel, poi);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue, modifierM2076height3ABfNKs, false, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$JumpstartPoiSelectViewKt.INSTANCE.m11353getLambda$19863434$androidApp(), composerStartRestartGroup, 805306368, 492);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                int i4 = i2;
                composerStartRestartGroup.startReplaceGroup(1372592920);
                ComposerKt.sourceInformation(composerStartRestartGroup, "320@13085L38,321@13148L60,319@13029L287");
                BorderStroke borderStrokeM1481BorderStrokecXLIe8U = BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(1.0f), ColorResources_androidKt.colorResource(R.color.darkText_others, composerStartRestartGroup, 0));
                Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier, Dp.m9424constructorimpl(30.0f)), Dp.m9424constructorimpl(30.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -925550553, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
                boolean z2 = ((i4 & 112) == 32 || ((i4 & 64) != 0 && composerStartRestartGroup.changedInstance(viewModel))) | ((i4 & 14) == 4);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartPoiSelectViewKt.PoiButton$lambda$1$0(viewModel, poi);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierM2076height3ABfNKs2, false, null, null, null, borderStrokeM1481BorderStrokecXLIe8U, null, null, ComposableSingletons$JumpstartPoiSelectViewKt.INSTANCE.m11355getLambda$795653247$androidApp(), composerStartRestartGroup, 805306368, 444);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectViewKt.PoiButton$lambda$2(poi, viewModel, pointOfImpact, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PoiButton$lambda$0$0(IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, PointOfImpact pointOfImpact) {
        iJumpstartPoiSelectViewModel.onPoiSelected(pointOfImpact, PoiSelectionSource.Graphic);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PoiButton$lambda$1$0(IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, PointOfImpact pointOfImpact) {
        iJumpstartPoiSelectViewModel.onPoiSelected(pointOfImpact, PoiSelectionSource.Graphic);
        return Unit.INSTANCE;
    }

    public static final void Preview_PoiButtonSelected(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1471118751);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PoiButtonSelected)333@13403L205:JumpstartPoiSelectView.kt#embway");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1471118751, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.Preview_PoiButtonSelected (JumpstartPoiSelectView.kt:332)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1883706844, "C334@13454L148:JumpstartPoiSelectView.kt#embway");
            PoiButton(PointOfImpact.POI1, new JumpstartPoiSelectViewModel(null, 1, null), PointOfImpact.POI1, Modifier.INSTANCE, composerStartRestartGroup, 3462);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectViewKt.Preview_PoiButtonSelected$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_PoiButtonUnselected(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2072692136);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PoiButtonUnselected)346@13673L133:JumpstartPoiSelectView.kt#embway");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2072692136, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.Preview_PoiButtonUnselected (JumpstartPoiSelectView.kt:345)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1188364475, "C347@13724L76:JumpstartPoiSelectView.kt#embway");
            PoiButton(PointOfImpact.POI1, new JumpstartPoiSelectViewModel(null, 1, null), null, Modifier.INSTANCE, composerStartRestartGroup, 3462);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectViewKt.Preview_PoiButtonUnselected$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_JumpstartPoiSelectView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1765141751);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_JumpstartPoiSelectView)354@13874L203:JumpstartPoiSelectView.kt#embway");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1765141751, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.Preview_JumpstartPoiSelectView (JumpstartPoiSelectView.kt:353)");
            }
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(300.0f)), Dp.m9424constructorimpl(500.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2005178591, "C360@14018L53:JumpstartPoiSelectView.kt#embway");
            JumpstartPoiSelectView(new JumpstartPoiSelectViewModel(null, 1, null), null, composerStartRestartGroup, 0, 2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectViewKt.Preview_JumpstartPoiSelectView$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
