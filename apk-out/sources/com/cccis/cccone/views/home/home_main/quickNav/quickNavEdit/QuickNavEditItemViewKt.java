package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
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
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavEditItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"QuickNavEditItemView", "", "viewModel", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "isItemFavorited", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class QuickNavEditItemViewKt {
    static final Unit QuickNavEditItemView$lambda$2(QuickNavEditItemViewModel quickNavEditItemViewModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        QuickNavEditItemView(quickNavEditItemViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x018b  */
    /* JADX WARN: Code duplicated, block: B:45:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x020e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0247  */
    /* JADX WARN: Code duplicated, block: B:64:0x0272  */
    /* JADX WARN: Code duplicated, block: B:69:0x029a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0313  */
    /* JADX WARN: Code duplicated, block: B:73:0x0317  */
    /* JADX WARN: Code duplicated, block: B:76:0x0321  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void QuickNavEditItemView(final QuickNavEditItemViewModel viewModel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<ComposeUiNode> constructor;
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
        final int i4;
        boolean zChangedInstance;
        MeasurePolicy measurePolicyRememberedValue;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1217696195);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(QuickNavEditItemView)N(viewModel,modifier)40@1850L16,42@1872L3039:QuickNavEditItemView.kt#798cup");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1217696195, i3, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemView (QuickNavEditItemView.kt:39)");
                }
                final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.isFavoriteStateFlow(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1226981800, "C44@1911L2890,119@4840L65:QuickNavEditItemView.kt#798cup");
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(60.0f)), ColorKt.getSecondaryBg(), null, 2, null), Dp.m9424constructorimpl(10.0f), 0.0f, 2, null);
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
                i4 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i4);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$2.1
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
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$3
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
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final Function0 function0 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$4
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
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM2046paddingVpY3zN4$default, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer2.startReplaceGroup(535765443);
                        ComposerKt.sourceInformation(composer2, "C56@2428L158,49@2139L906,77@3262L154,73@3059L371,85@3477L148,91@3792L89,93@3909L159,84@3444L638,100@4164L144,100@4096L213,107@4421L138,107@4355L436:QuickNavEditItemView.kt#798cup");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                        Modifier modifierBorder = BorderKt.border(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(36.0f)), ColorKt.getPrimaryBlue(), null, 2, null), BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(0.0f), Color.INSTANCE.m6622getTransparent0d7_KjU()), RoundedCornerShapeKt.getCircleShape());
                        ComposerKt.sourceInformationMarkerStart(composer2, -121255218, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                        Object objRememberedValue8 = composer2.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = (Function1) QuickNavEditItemViewKt$QuickNavEditItemView$1$1$1$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierBorder, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue8);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
                        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 521191078, "C64@2708L51,63@2672L359:QuickNavEditItemView.kt#798cup");
                        IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(viewModel.getModel().getIconInfo().getIcon(), composer2, 0), "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, viewModel.getModel().getIconInfo().m10999getHeightD9Ej5fM()), viewModel.getModel().getIconInfo().m11000getWidthD9Ej5fM()), Color.INSTANCE.m6624getWhite0d7_KjU(), composer2, Painter.$stable | 3120, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        String title = viewModel.getModel().getTitle();
                        long secondaryText = ColorKt.getSecondaryText();
                        long sp = TextUnitKt.getSp(17);
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), 0.0f, 0.0f, 0.0f, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -121228534, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                        boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue9 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$3$1(constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TextKt.m4297TextNvy7gAk(title, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue9), secondaryText, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24960, 0, 262120);
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(QuickNavEditItemViewKt.QuickNavEditItemView$lambda$0(stateCollectAsState) ? R.drawable.star_filled : R.drawable.star_outlined, composer2, 0);
                        ContentScale fit = ContentScale.INSTANCE.getFit();
                        Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), Dp.m9424constructorimpl(15.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, -121211639, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                        boolean zChangedInstance3 = composer2.changedInstance(viewModel) | composer2.changed(stateCollectAsState);
                        Object objRememberedValue10 = composer2.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = (Function0) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$4$1(viewModel, stateCollectAsState);
                            composer2.updateRememberedValue(objRememberedValue10);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2095width3ABfNKs, false, null, null, null, (Function0) objRememberedValue10, 15, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -121207825, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                        boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent4);
                        Object objRememberedValue11 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$5$1(constrainedLayoutReferenceComponent4);
                            composer2.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue11), (Alignment) null, fit, 0.0f, (ColorFilter) null, composer2, Painter.$stable | 24624, 104);
                        Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(25.0f)), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -121199680, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                        boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent5);
                        Object objRememberedValue12 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$6$1(constrainedLayoutReferenceComponent5);
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        SpacerKt.Spacer(constraintLayoutScope2.constrainAs(modifierFillMaxHeight$default, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue12), composer2, 0);
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), Dp.m9424constructorimpl(9.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, -121191462, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                        Object objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = (Function1) QuickNavEditItemViewKt$QuickNavEditItemView$1$1$7$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue13);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue13);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 2091616439, "C112@4579L60,113@4656L44,114@4717L60:QuickNavEditItemView.kt#798cup");
                        BoxKt.Box(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getGrey62(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), composer2, 6);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(6.0f)), composer2, 6);
                        BoxKt.Box(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getGrey62(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), composer2, 6);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function0, composer2, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), measurePolicy, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getDividerGrey(), null, 2, null), Dp.m9424constructorimpl(1.0f)), 0.0f, 1, null), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return QuickNavEditItemViewKt.QuickNavEditItemView$lambda$2(viewModel, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1217696195, i3, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemView (QuickNavEditItemView.kt:39)");
            }
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.isFavoriteStateFlow(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1226981800, "C44@1911L2890,119@4840L65:QuickNavEditItemView.kt#798cup");
            Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(60.0f)), ColorKt.getSecondaryBg(), null, 2, null), Dp.m9424constructorimpl(10.0f), 0.0f, 2, null);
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
            i4 = 257;
            zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i4);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$2.1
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
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i4);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$2.1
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
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$3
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final Function0 function1 = (Function0) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$4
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
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$4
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
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM2046paddingVpY3zN4$default2, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i6 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                    }
                    mutableState2.setValue(Unit.INSTANCE);
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer2.startReplaceGroup(535765443);
                    ComposerKt.sourceInformation(composer2, "C56@2428L158,49@2139L906,77@3262L154,73@3059L371,85@3477L148,91@3792L89,93@3909L159,84@3444L638,100@4164L144,100@4096L213,107@4421L138,107@4355L436:QuickNavEditItemView.kt#798cup");
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                    Modifier modifierBorder = BorderKt.border(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(36.0f)), ColorKt.getPrimaryBlue(), null, 2, null), BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(0.0f), Color.INSTANCE.m6622getTransparent0d7_KjU()), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composer2, -121255218, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) QuickNavEditItemViewKt$QuickNavEditItemView$1$1$1$1.INSTANCE;
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierBorder, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue8);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 521191078, "C64@2708L51,63@2672L359:QuickNavEditItemView.kt#798cup");
                    IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(viewModel.getModel().getIconInfo().getIcon(), composer2, 0), "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, viewModel.getModel().getIconInfo().m10999getHeightD9Ej5fM()), viewModel.getModel().getIconInfo().m11000getWidthD9Ej5fM()), Color.INSTANCE.m6624getWhite0d7_KjU(), composer2, Painter.$stable | 3120, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String title = viewModel.getModel().getTitle();
                    long secondaryText = ColorKt.getSecondaryText();
                    long sp = TextUnitKt.getSp(17);
                    Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), 0.0f, 0.0f, 0.0f, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -121228534, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                    boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                    Object objRememberedValue9 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$3$1(constrainedLayoutReferenceComponent1);
                        composer2.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    TextKt.m4297TextNvy7gAk(title, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue9), secondaryText, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24960, 0, 262120);
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(QuickNavEditItemViewKt.QuickNavEditItemView$lambda$0(stateCollectAsState2) ? R.drawable.star_filled : R.drawable.star_outlined, composer2, 0);
                    ContentScale fit = ContentScale.INSTANCE.getFit();
                    Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), Dp.m9424constructorimpl(15.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -121211639, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(viewModel) | composer2.changed(stateCollectAsState2);
                    Object objRememberedValue10 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = (Function0) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$4$1(viewModel, stateCollectAsState2);
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2095width3ABfNKs, false, null, null, null, (Function0) objRememberedValue10, 15, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -121207825, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                    boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent4);
                    Object objRememberedValue11 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$5$1(constrainedLayoutReferenceComponent4);
                        composer2.updateRememberedValue(objRememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue11), (Alignment) null, fit, 0.0f, (ColorFilter) null, composer2, Painter.$stable | 24624, 104);
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(25.0f)), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -121199680, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                    boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent5);
                    Object objRememberedValue12 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$6$1(constrainedLayoutReferenceComponent5);
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SpacerKt.Spacer(constraintLayoutScope2.constrainAs(modifierFillMaxHeight$default, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue12), composer2, 0);
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), Dp.m9424constructorimpl(9.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -121191462, "CC(remember):QuickNavEditItemView.kt#9igjgp");
                    Object objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = (Function1) QuickNavEditItemViewKt$QuickNavEditItemView$1$1$7$1.INSTANCE;
                        composer2.updateRememberedValue(objRememberedValue13);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue13);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 2091616439, "C112@4579L60,113@4656L44,114@4717L60:QuickNavEditItemView.kt#798cup");
                    BoxKt.Box(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getGrey62(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), composer2, 6);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(6.0f)), composer2, 6);
                    BoxKt.Box(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getGrey62(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), composer2, 6);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        EffectsKt.SideEffect(function1, composer2, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), measurePolicy2, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceGroup();
            BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getDividerGrey(), null, 2, null), Dp.m9424constructorimpl(1.0f)), 0.0f, 1, null), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditItemViewKt.QuickNavEditItemView$lambda$2(viewModel, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean QuickNavEditItemView$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
