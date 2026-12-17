package com.cccis.cccone.views.workFile.areas.totalLoss.result;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import com.cccis.framework.ui.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossResultView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"TotalLossResultView", "", "model", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossResultViewModel;", "onJumpStartBegin", "Lkotlin/Function0;", "onClosed", "hasEstimateLines", "", "(Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossResultViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "Preview_TotalLossResultViewResult", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TotalLossResultViewKt {
    static final Unit Preview_TotalLossResultViewResult$lambda$2(int i, Composer composer, int i2) {
        Preview_TotalLossResultViewResult(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TotalLossResultView$lambda$2(TotalLossResultViewModel totalLossResultViewModel, Function0 function0, Function0 function1, boolean z, int i, int i2, Composer composer, int i3) {
        TotalLossResultView(totalLossResultViewModel, function0, function1, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0330  */
    /* JADX WARN: Code duplicated, block: B:103:0x0335  */
    /* JADX WARN: Code duplicated, block: B:106:0x0342  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    /* JADX WARN: Code duplicated, block: B:67:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x0209  */
    /* JADX WARN: Code duplicated, block: B:80:0x022e  */
    /* JADX WARN: Code duplicated, block: B:83:0x024f  */
    /* JADX WARN: Code duplicated, block: B:86:0x027a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0288  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02db  */
    public static final void TotalLossResultView(final TotalLossResultViewModel model, final Function0<Unit> onJumpStartBegin, Function0<Unit> function0, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        Composer composer2;
        final Function0<Unit> function2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z5;
        Object objRememberedValue;
        Function0<ComposeUiNode> constructor;
        Density density;
        Object objRememberedValue2;
        final Measurer2 measurer2;
        Object objRememberedValue3;
        final ConstraintLayoutScope constraintLayoutScope;
        Object objRememberedValue4;
        final MutableState mutableState;
        Object objRememberedValue5;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl;
        Object objRememberedValue6;
        final MutableState mutableState2;
        final int i6;
        boolean zChangedInstance;
        MeasurePolicy measurePolicyRememberedValue;
        Object objRememberedValue7;
        boolean zChangedInstance2;
        Object objRememberedValue8;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onJumpStartBegin, "onJumpStartBegin");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1629177116);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TotalLossResultView)N(model,onJumpStartBegin,onClosed,hasEstimateLines)37@1523L22,37@1511L34,39@1551L3501:TotalLossResultView.kt#hzoeb4");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onJumpStartBegin) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1629177116, i3, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultView (TotalLossResultView.kt:36)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023860730, "CC(remember):TotalLossResultView.kt#9igjgp");
                    if ((i3 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z5 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getSecondaryBg(), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1219152090, "C43@1643L3403:TotalLossResultView.kt#hzoeb4");
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(-1003410150);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                    composerStartRestartGroup.startReplaceGroup(212064437);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Measurer2(density);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    measurer2 = (Measurer2) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new ConstraintLayoutScope();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState2 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                    i6 = 257;
                    zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                    measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    }
                    MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$3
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
                                MutableState mutableState3 = mutableState;
                                mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                                constraintSetForInlineDsl.setKnownDirty(true);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    final Function0 function3 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierFillMaxSize$default, false, (Function1) objRememberedValue8, 1, null);
                    final Function0<Unit> function4 = function1;
                    final boolean z6 = z2;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i8) {
                            ComposerKt.sourceInformation(composer3, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                            if ((i8 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                                }
                                mutableState2.setValue(Unit.INSTANCE);
                                int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                                constraintLayoutScope.reset();
                                ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                                composer3.startReplaceGroup(38228445);
                                ComposerKt.sourceInformation(composer3, "C47@1840L66,53@2155L121,57@2308L22,46@1808L568,64@2519L168,61@2390L470,78@3016L174,75@2874L668,96@3701L174,101@3907L22,93@3556L534:TotalLossResultView.kt#hzoeb4");
                                ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                                Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.icon_close_24dp, composer3, 0);
                                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(35.0f), 0.0f, 0.0f, 12, null), Dp.m9424constructorimpl(24.0f)), Dp.m9424constructorimpl(24.0f));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1661323744, "CC(remember):TotalLossResultView.kt#9igjgp");
                                TotalLossResultViewKt$TotalLossResultView$2$1$1$1 totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = composer3.rememberedValue();
                                if (totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$1$1.INSTANCE;
                                    composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1661318947, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged = composer3.changed(function4);
                                TotalLossResultViewKt$TotalLossResultView$2$1$2$1 totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = composer3.rememberedValue();
                                if (zChanged || totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$2$1(function4);
                                    composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                IconKt.m3073Iconww6aTOc(painterPainterResource, "", ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer3, Painter.$stable | 3120, 0);
                                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(100.0f), 0.0f, 0.0f, 13, null);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1661312049, "CC(remember):TotalLossResultView.kt#9igjgp");
                                TotalLossResultViewKt$TotalLossResultView$2$1$3$1 totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = composer3.rememberedValue();
                                if (totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$3$1.INSTANCE;
                                    composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                TextKt.m3238Text4IGK_g("Predicted Result", constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue), ColorKt.getMidGrey(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 200070, 0, 131024);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                Modifier.Companion companion = Modifier.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, -1661296139, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged2 = composer3.changed(constrainedLayoutReferenceComponent2);
                                TotalLossResultViewKt$TotalLossResultView$2$1$4$1 totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = composer3.rememberedValue();
                                if (zChanged2 || totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$4$1(constrainedLayoutReferenceComponent2);
                                    composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(SizeKt.wrapContentHeight$default(constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent3, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue), null, false, 3, null), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f));
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR0);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor2);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, -1044354288, "C:TotalLossResultView.kt#hzoeb4");
                                if (model.getResult() == TotalLossPrediction.INV) {
                                    composer3.startReplaceGroup(-1044312997);
                                    ComposerKt.sourceInformation(composer3, "87@3417L30");
                                    ResultsViewsKt.NoPredictionsResultView(model, composer3, 0);
                                    composer3.endReplaceGroup();
                                } else {
                                    composer3.startReplaceGroup(-1044238008);
                                    ComposerKt.sourceInformation(composer3, "89@3493L17");
                                    ResultsViewsKt.ResultView(model, composer3, 0);
                                    composer3.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier.Companion companion3 = companion2;
                                Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(companion3, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(35.0f), 5, null);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1661274219, "CC(remember):TotalLossResultView.kt#9igjgp");
                                TotalLossResultViewKt$TotalLossResultView$2$1$6$1 totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = composer3.rememberedValue();
                                if (totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$6$1.INSTANCE;
                                    composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent5, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1661267779, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged3 = composer3.changed(function4);
                                TotalLossResultViewKt$TotalLossResultView$2$1$7$1 totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = composer3.rememberedValue();
                                if (zChanged3 || totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$7$1(function4);
                                    composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                TextKt.m3238Text4IGK_g(ChecklistActions.Complete, ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs2, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue, 15, null), ColorKt.getMidGrey(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 200070, 0, 131024);
                                Composer composer4 = composer3;
                                if (model.isJumpstartAvailable() && !z6) {
                                    composer4.startReplaceGroup(40597836);
                                    ComposerKt.sourceInformation(composer4, "111@4271L135,115@4455L40,119@4679L191,124@4902L22,109@4175L847");
                                    Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                                    ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composer3, (ButtonDefaults.$stable << 12) | 54, 12);
                                    ButtonElevation buttonElevationM3350buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composer3, (ButtonDefaults.$stable << 15) | 6, 30);
                                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 7, null), Dp.m9424constructorimpl(40.0f));
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1661242906, "CC(remember):TotalLossResultView.kt#9igjgp");
                                    boolean zChanged4 = composer3.changed(constrainedLayoutReferenceComponent5);
                                    TotalLossResultViewKt$TotalLossResultView$2$1$8$1 totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = composer3.rememberedValue();
                                    if (zChanged4 || totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$8$1(constrainedLayoutReferenceComponent5);
                                        composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent4, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1661235939, "CC(remember):TotalLossResultView.kt#9igjgp");
                                    boolean zChanged5 = composer3.changed(onJumpStartBegin);
                                    TotalLossResultViewKt$TotalLossResultView$2$1$9$1 totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = composer3.rememberedValue();
                                    if (zChanged5 || totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$9$1(onJumpStartBegin);
                                        composer3.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ButtonKt.Button((Function0) totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue, modifierConstrainAs3, false, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, buttonElevationM3350buttonElevationR_JCAzs, null, null, null, ComposableSingletons$TotalLossResultViewKt.INSTANCE.getLambda$931128828$androidApp(), composer3, 805309440, 452);
                                    composer4 = composer3;
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(41425691);
                                    composer4.endReplaceGroup();
                                }
                                composer4.endReplaceGroup();
                                if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                    EffectsKt.SideEffect(function3, composer4, 6);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54);
                    composer2 = composerStartRestartGroup;
                    LayoutKt.MultiMeasureLayout(modifierSemantics$default, composableLambdaRememberComposableLambda, measurePolicy, composer2, 48, 0);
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
                    function2 = function4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function2 = function1;
                }
                Composer composer3 = composer2;
                z4 = z2;
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TotalLossResultViewKt.TotalLossResultView$lambda$2(model, onJumpStartBegin, function2, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i7 != 0) {
                    function1 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1629177116, i3, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultView (TotalLossResultView.kt:36)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023860730, "CC(remember):TotalLossResultView.kt#9igjgp");
                if ((i3 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getSecondaryBg(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1219152090, "C43@1643L3403:TotalLossResultView.kt#hzoeb4");
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                measurer2 = (Measurer2) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState2 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i6 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                } else {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                }
                MeasurePolicy measurePolicy2 = (MeasurePolicy) measurePolicyRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$3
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
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function5 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierFillMaxSize$default2, false, (Function1) objRememberedValue8, 1, null);
                final Function0 function6 = function1;
                final boolean z7 = z2;
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i8 & 3) != 2 || !composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer4.startReplaceGroup(38228445);
                            ComposerKt.sourceInformation(composer4, "C47@1840L66,53@2155L121,57@2308L22,46@1808L568,64@2519L168,61@2390L470,78@3016L174,75@2874L668,96@3701L174,101@3907L22,93@3556L534:TotalLossResultView.kt#hzoeb4");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.icon_close_24dp, composer4, 0);
                            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(35.0f), 0.0f, 0.0f, 12, null), Dp.m9424constructorimpl(24.0f)), Dp.m9424constructorimpl(24.0f));
                            ComposerKt.sourceInformationMarkerStart(composer4, -1661323744, "CC(remember):TotalLossResultView.kt#9igjgp");
                            TotalLossResultViewKt$TotalLossResultView$2$1$1$1 totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = composer4.rememberedValue();
                            if (totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$1$1.INSTANCE;
                                composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1661318947, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged = composer4.changed(function6);
                            TotalLossResultViewKt$TotalLossResultView$2$1$2$1 totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = composer4.rememberedValue();
                            if (zChanged || totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$2$1(function6);
                                composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            IconKt.m3073Iconww6aTOc(painterPainterResource, "", ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer4, Painter.$stable | 3120, 0);
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(100.0f), 0.0f, 0.0f, 13, null);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1661312049, "CC(remember):TotalLossResultView.kt#9igjgp");
                            TotalLossResultViewKt$TotalLossResultView$2$1$3$1 totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = composer4.rememberedValue();
                            if (totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$3$1.INSTANCE;
                                composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            TextKt.m3238Text4IGK_g("Predicted Result", constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue), ColorKt.getMidGrey(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 200070, 0, 131024);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -1661296139, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged2 = composer4.changed(constrainedLayoutReferenceComponent2);
                            TotalLossResultViewKt$TotalLossResultView$2$1$4$1 totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = composer4.rememberedValue();
                            if (zChanged2 || totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$4$1(constrainedLayoutReferenceComponent2);
                                composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(SizeKt.wrapContentHeight$default(constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent3, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue), null, false, 3, null), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f));
                            ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierM2047paddingqDBjuR0);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor2);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer4);
                            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -1044354288, "C:TotalLossResultView.kt#hzoeb4");
                            if (model.getResult() == TotalLossPrediction.INV) {
                                composer4.startReplaceGroup(-1044312997);
                                ComposerKt.sourceInformation(composer4, "87@3417L30");
                                ResultsViewsKt.NoPredictionsResultView(model, composer4, 0);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-1044238008);
                                ComposerKt.sourceInformation(composer4, "89@3493L17");
                                ResultsViewsKt.ResultView(model, composer4, 0);
                                composer4.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Modifier.Companion companion3 = companion2;
                            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(companion3, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(35.0f), 5, null);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1661274219, "CC(remember):TotalLossResultView.kt#9igjgp");
                            TotalLossResultViewKt$TotalLossResultView$2$1$6$1 totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = composer4.rememberedValue();
                            if (totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$6$1.INSTANCE;
                                composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent5, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1661267779, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged3 = composer4.changed(function6);
                            TotalLossResultViewKt$TotalLossResultView$2$1$7$1 totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = composer4.rememberedValue();
                            if (zChanged3 || totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$7$1(function6);
                                composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            TextKt.m3238Text4IGK_g(ChecklistActions.Complete, ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs2, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue, 15, null), ColorKt.getMidGrey(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 200070, 0, 131024);
                            Composer composer5 = composer4;
                            if (model.isJumpstartAvailable() && !z7) {
                                composer5.startReplaceGroup(40597836);
                                ComposerKt.sourceInformation(composer5, "111@4271L135,115@4455L40,119@4679L191,124@4902L22,109@4175L847");
                                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                                ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composer4, (ButtonDefaults.$stable << 12) | 54, 12);
                                ButtonElevation buttonElevationM3350buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composer4, (ButtonDefaults.$stable << 15) | 6, 30);
                                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 7, null), Dp.m9424constructorimpl(40.0f));
                                ComposerKt.sourceInformationMarkerStart(composer4, -1661242906, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged4 = composer4.changed(constrainedLayoutReferenceComponent5);
                                TotalLossResultViewKt$TotalLossResultView$2$1$8$1 totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = composer4.rememberedValue();
                                if (zChanged4 || totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$8$1(constrainedLayoutReferenceComponent5);
                                    composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent4, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1661235939, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged5 = composer4.changed(onJumpStartBegin);
                                TotalLossResultViewKt$TotalLossResultView$2$1$9$1 totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = composer4.rememberedValue();
                                if (zChanged5 || totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$9$1(onJumpStartBegin);
                                    composer4.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ButtonKt.Button((Function0) totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue, modifierConstrainAs3, false, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, buttonElevationM3350buttonElevationR_JCAzs, null, null, null, ComposableSingletons$TotalLossResultViewKt.INSTANCE.getLambda$931128828$androidApp(), composer4, 805309440, 452);
                                composer5 = composer4;
                                composer5.endReplaceGroup();
                            } else {
                                composer5.startReplaceGroup(41425691);
                                composer5.endReplaceGroup();
                            }
                            composer5.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function5, composer5, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer4.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(modifierSemantics$default2, composableLambdaRememberComposableLambda2, measurePolicy2, composer2, 48, 0);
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
                function2 = function6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function2 = function1;
            }
            Composer composer4 = composer2;
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TotalLossResultViewKt.TotalLossResultView$lambda$2(model, onJumpStartBegin, function2, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i7 != 0) {
                    function1 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1629177116, i3, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultView (TotalLossResultView.kt:36)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023860730, "CC(remember):TotalLossResultView.kt#9igjgp");
                if ((i3 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getSecondaryBg(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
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
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1219152090, "C43@1643L3403:TotalLossResultView.kt#hzoeb4");
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                measurer2 = (Measurer2) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState2 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i6 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                } else {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                }
                MeasurePolicy measurePolicy3 = (MeasurePolicy) measurePolicyRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$3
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
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function7 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(modifierFillMaxSize$default3, false, (Function1) objRememberedValue8, 1, null);
                final Function0 function8 = function1;
                final boolean z8 = z2;
                ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                        invoke(composer5, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer5, int i8) {
                        ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i8 & 3) != 2 || !composer5.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer5.startReplaceGroup(38228445);
                            ComposerKt.sourceInformation(composer5, "C47@1840L66,53@2155L121,57@2308L22,46@1808L568,64@2519L168,61@2390L470,78@3016L174,75@2874L668,96@3701L174,101@3907L22,93@3556L534:TotalLossResultView.kt#hzoeb4");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.icon_close_24dp, composer5, 0);
                            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(35.0f), 0.0f, 0.0f, 12, null), Dp.m9424constructorimpl(24.0f)), Dp.m9424constructorimpl(24.0f));
                            ComposerKt.sourceInformationMarkerStart(composer5, -1661323744, "CC(remember):TotalLossResultView.kt#9igjgp");
                            TotalLossResultViewKt$TotalLossResultView$2$1$1$1 totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = composer5.rememberedValue();
                            if (totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$1$1.INSTANCE;
                                composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer5, -1661318947, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged = composer5.changed(function8);
                            TotalLossResultViewKt$TotalLossResultView$2$1$2$1 totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = composer5.rememberedValue();
                            if (zChanged || totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$2$1(function8);
                                composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            IconKt.m3073Iconww6aTOc(painterPainterResource, "", ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer5, Painter.$stable | 3120, 0);
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(100.0f), 0.0f, 0.0f, 13, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, -1661312049, "CC(remember):TotalLossResultView.kt#9igjgp");
                            TotalLossResultViewKt$TotalLossResultView$2$1$3$1 totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = composer5.rememberedValue();
                            if (totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$3$1.INSTANCE;
                                composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            TextKt.m3238Text4IGK_g("Predicted Result", constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue), ColorKt.getMidGrey(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer5, 200070, 0, 131024);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer5, -1661296139, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged2 = composer5.changed(constrainedLayoutReferenceComponent2);
                            TotalLossResultViewKt$TotalLossResultView$2$1$4$1 totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = composer5.rememberedValue();
                            if (zChanged2 || totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$4$1(constrainedLayoutReferenceComponent2);
                                composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(SizeKt.wrapContentHeight$default(constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent3, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue), null, false, 3, null), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f));
                            ComposerKt.sourceInformationMarkerStart(composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                            CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer5, modifierM2047paddingqDBjuR0);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer5.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer5.startReusableNode();
                            if (composer5.getInserting()) {
                                composer5.createNode(constructor2);
                            } else {
                                composer5.useNode();
                            }
                            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer5);
                            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer5, -1044354288, "C:TotalLossResultView.kt#hzoeb4");
                            if (model.getResult() == TotalLossPrediction.INV) {
                                composer5.startReplaceGroup(-1044312997);
                                ComposerKt.sourceInformation(composer5, "87@3417L30");
                                ResultsViewsKt.NoPredictionsResultView(model, composer5, 0);
                                composer5.endReplaceGroup();
                            } else {
                                composer5.startReplaceGroup(-1044238008);
                                ComposerKt.sourceInformation(composer5, "89@3493L17");
                                ResultsViewsKt.ResultView(model, composer5, 0);
                                composer5.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            composer5.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Modifier.Companion companion3 = companion2;
                            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(companion3, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(35.0f), 5, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, -1661274219, "CC(remember):TotalLossResultView.kt#9igjgp");
                            TotalLossResultViewKt$TotalLossResultView$2$1$6$1 totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = composer5.rememberedValue();
                            if (totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$6$1.INSTANCE;
                                composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent5, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer5, -1661267779, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged3 = composer5.changed(function8);
                            TotalLossResultViewKt$TotalLossResultView$2$1$7$1 totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = composer5.rememberedValue();
                            if (zChanged3 || totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$7$1(function8);
                                composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            TextKt.m3238Text4IGK_g(ChecklistActions.Complete, ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs2, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue, 15, null), ColorKt.getMidGrey(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer5, 200070, 0, 131024);
                            Composer composer6 = composer5;
                            if (model.isJumpstartAvailable() && !z8) {
                                composer6.startReplaceGroup(40597836);
                                ComposerKt.sourceInformation(composer6, "111@4271L135,115@4455L40,119@4679L191,124@4902L22,109@4175L847");
                                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                                ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composer5, (ButtonDefaults.$stable << 12) | 54, 12);
                                ButtonElevation buttonElevationM3350buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composer5, (ButtonDefaults.$stable << 15) | 6, 30);
                                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 7, null), Dp.m9424constructorimpl(40.0f));
                                ComposerKt.sourceInformationMarkerStart(composer5, -1661242906, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged4 = composer5.changed(constrainedLayoutReferenceComponent5);
                                TotalLossResultViewKt$TotalLossResultView$2$1$8$1 totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = composer5.rememberedValue();
                                if (zChanged4 || totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$8$1(constrainedLayoutReferenceComponent5);
                                    composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent4, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                                ComposerKt.sourceInformationMarkerStart(composer5, -1661235939, "CC(remember):TotalLossResultView.kt#9igjgp");
                                boolean zChanged5 = composer5.changed(onJumpStartBegin);
                                TotalLossResultViewKt$TotalLossResultView$2$1$9$1 totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = composer5.rememberedValue();
                                if (zChanged5 || totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$9$1(onJumpStartBegin);
                                    composer5.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                ButtonKt.Button((Function0) totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue, modifierConstrainAs3, false, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, buttonElevationM3350buttonElevationR_JCAzs, null, null, null, ComposableSingletons$TotalLossResultViewKt.INSTANCE.getLambda$931128828$androidApp(), composer5, 805309440, 452);
                                composer6 = composer5;
                                composer6.endReplaceGroup();
                            } else {
                                composer6.startReplaceGroup(41425691);
                                composer6.endReplaceGroup();
                            }
                            composer6.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function7, composer6, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer5.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(modifierSemantics$default3, composableLambdaRememberComposableLambda3, measurePolicy3, composer2, 48, 0);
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
                function2 = function8;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function2 = function1;
            }
            Composer composer5 = composer2;
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer5.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TotalLossResultViewKt.TotalLossResultView$lambda$2(model, onJumpStartBegin, function2, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            if (i7 != 0) {
                function1 = null;
            }
            if (i4 != 0) {
                z2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629177116, i3, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultView (TotalLossResultView.kt:36)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023860730, "CC(remember):TotalLossResultView.kt#9igjgp");
            if ((i3 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TotalLossResultViewKt.TotalLossResultView$lambda$0$0(function1);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getSecondaryBg(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default4);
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1219152090, "C43@1643L3403:TotalLossResultView.kt#hzoeb4");
            Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            measurer2 = (Measurer2) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState2 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            i6 = 257;
            zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                measurer3.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            } else {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$2.1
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
                                measurer3.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            MeasurePolicy measurePolicy4 = (MeasurePolicy) measurePolicyRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$3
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
                        MutableState mutableState3 = mutableState;
                        mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                        constraintSetForInlineDsl.setKnownDirty(true);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final Function0 function9 = (Function0) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$4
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default4 = SemanticsModifierKt.semantics$default(modifierFillMaxSize$default4, false, (Function1) objRememberedValue8, 1, null);
            final Function0 function10 = function1;
            final boolean z9 = z2;
            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer6, Integer num) {
                    invoke(composer6, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer6, int i8) {
                    ComposerKt.sourceInformation(composer6, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i8 & 3) != 2 || !composer6.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer6.startReplaceGroup(38228445);
                        ComposerKt.sourceInformation(composer6, "C47@1840L66,53@2155L121,57@2308L22,46@1808L568,64@2519L168,61@2390L470,78@3016L174,75@2874L668,96@3701L174,101@3907L22,93@3556L534:TotalLossResultView.kt#hzoeb4");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.icon_close_24dp, composer6, 0);
                        Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(35.0f), 0.0f, 0.0f, 12, null), Dp.m9424constructorimpl(24.0f)), Dp.m9424constructorimpl(24.0f));
                        ComposerKt.sourceInformationMarkerStart(composer6, -1661323744, "CC(remember):TotalLossResultView.kt#9igjgp");
                        TotalLossResultViewKt$TotalLossResultView$2$1$1$1 totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = composer6.rememberedValue();
                        if (totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$1$1.INSTANCE;
                            composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1661318947, "CC(remember):TotalLossResultView.kt#9igjgp");
                        boolean zChanged = composer6.changed(function10);
                        TotalLossResultViewKt$TotalLossResultView$2$1$2$1 totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = composer6.rememberedValue();
                        if (zChanged || totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$2$1(function10);
                            composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        IconKt.m3073Iconww6aTOc(painterPainterResource, "", ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer6, Painter.$stable | 3120, 0);
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(100.0f), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1661312049, "CC(remember):TotalLossResultView.kt#9igjgp");
                        TotalLossResultViewKt$TotalLossResultView$2$1$3$1 totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = composer6.rememberedValue();
                        if (totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$3$1.INSTANCE;
                            composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        TextKt.m3238Text4IGK_g("Predicted Result", constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue), ColorKt.getMidGrey(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer6, 200070, 0, 131024);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer6, -1661296139, "CC(remember):TotalLossResultView.kt#9igjgp");
                        boolean zChanged2 = composer6.changed(constrainedLayoutReferenceComponent2);
                        TotalLossResultViewKt$TotalLossResultView$2$1$4$1 totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = composer6.rememberedValue();
                        if (zChanged2 || totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$4$1(constrainedLayoutReferenceComponent2);
                            composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(SizeKt.wrapContentHeight$default(constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent3, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue), null, false, 3, null), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f));
                        ComposerKt.sourceInformationMarkerStart(composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composer6.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer6, modifierM2047paddingqDBjuR0);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer6.startReusableNode();
                        if (composer6.getInserting()) {
                            composer6.createNode(constructor2);
                        } else {
                            composer6.useNode();
                        }
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer6);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer6, -1044354288, "C:TotalLossResultView.kt#hzoeb4");
                        if (model.getResult() == TotalLossPrediction.INV) {
                            composer6.startReplaceGroup(-1044312997);
                            ComposerKt.sourceInformation(composer6, "87@3417L30");
                            ResultsViewsKt.NoPredictionsResultView(model, composer6, 0);
                            composer6.endReplaceGroup();
                        } else {
                            composer6.startReplaceGroup(-1044238008);
                            ComposerKt.sourceInformation(composer6, "89@3493L17");
                            ResultsViewsKt.ResultView(model, composer6, 0);
                            composer6.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        Modifier.Companion companion3 = companion2;
                        Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(companion3, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(35.0f), 5, null);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1661274219, "CC(remember):TotalLossResultView.kt#9igjgp");
                        TotalLossResultViewKt$TotalLossResultView$2$1$6$1 totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = composer6.rememberedValue();
                        if (totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$6$1.INSTANCE;
                            composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent5, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1661267779, "CC(remember):TotalLossResultView.kt#9igjgp");
                        boolean zChanged3 = composer6.changed(function10);
                        TotalLossResultViewKt$TotalLossResultView$2$1$7$1 totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = composer6.rememberedValue();
                        if (zChanged3 || totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$7$1(function10);
                            composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        TextKt.m3238Text4IGK_g(ChecklistActions.Complete, ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs2, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue, 15, null), ColorKt.getMidGrey(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer6, 200070, 0, 131024);
                        Composer composer7 = composer6;
                        if (model.isJumpstartAvailable() && !z9) {
                            composer7.startReplaceGroup(40597836);
                            ComposerKt.sourceInformation(composer7, "111@4271L135,115@4455L40,119@4679L191,124@4902L22,109@4175L847");
                            Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                            ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composer6, (ButtonDefaults.$stable << 12) | 54, 12);
                            ButtonElevation buttonElevationM3350buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composer6, (ButtonDefaults.$stable << 15) | 6, 30);
                            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 7, null), Dp.m9424constructorimpl(40.0f));
                            ComposerKt.sourceInformationMarkerStart(composer6, -1661242906, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged4 = composer6.changed(constrainedLayoutReferenceComponent5);
                            TotalLossResultViewKt$TotalLossResultView$2$1$8$1 totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = composer6.rememberedValue();
                            if (zChanged4 || totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$8$1(constrainedLayoutReferenceComponent5);
                                composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent4, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer6, -1661235939, "CC(remember):TotalLossResultView.kt#9igjgp");
                            boolean zChanged5 = composer6.changed(onJumpStartBegin);
                            TotalLossResultViewKt$TotalLossResultView$2$1$9$1 totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = composer6.rememberedValue();
                            if (zChanged5 || totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$9$1(onJumpStartBegin);
                                composer6.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer6);
                            ButtonKt.Button((Function0) totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue, modifierConstrainAs3, false, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, buttonElevationM3350buttonElevationR_JCAzs, null, null, null, ComposableSingletons$TotalLossResultViewKt.INSTANCE.getLambda$931128828$androidApp(), composer6, 805309440, 452);
                            composer7 = composer6;
                            composer7.endReplaceGroup();
                        } else {
                            composer7.startReplaceGroup(41425691);
                            composer7.endReplaceGroup();
                        }
                        composer7.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function9, composer7, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer6.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(modifierSemantics$default4, composableLambdaRememberComposableLambda4, measurePolicy4, composer2, 48, 0);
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
            function2 = function10;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function2 = function1;
        }
        Composer composer6 = composer2;
        z4 = z2;
        scopeUpdateScopeEndRestartGroup = composer6.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossResultViewKt.TotalLossResultView$lambda$2(model, onJumpStartBegin, function2, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalLossResultView$lambda$0$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_TotalLossResultViewResult(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1163710966);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_TotalLossResultViewResult)135@5210L7,139@5317L2,140@5340L63,137@5223L181:TotalLossResultView.kt#hzoeb4");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1163710966, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.result.Preview_TotalLossResultViewResult (TotalLossResultView.kt:134)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            TotalLossResultViewModel totalLossResultViewModel = new TotalLossResultViewModel(TotalLossPrediction.PTL, true, null, 4, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1634734676, "CC(remember):TotalLossResultView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1634733879, "CC(remember):TotalLossResultView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TotalLossResultViewKt.Preview_TotalLossResultViewResult$lambda$1$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TotalLossResultView(totalLossResultViewModel, function0, (Function0) objRememberedValue2, false, composerStartRestartGroup, 48, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TotalLossResultViewKt.Preview_TotalLossResultViewResult$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_TotalLossResultViewResult$lambda$1$0(Context context) {
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            componentActivity.finish();
        }
        return Unit.INSTANCE;
    }
}
