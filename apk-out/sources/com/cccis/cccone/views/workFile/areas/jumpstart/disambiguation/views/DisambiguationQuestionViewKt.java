package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.painter.Painter;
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
import com.cccis.cccone.app.ui.compose.component.MultiLineWrappedTextKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.jumpstart.AiRecommendation;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationAnswer;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationQuestion;
import com.cccis.cccone.views.workFile.areas.jumpstart.AnalyticsServiceStubKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationQuestionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"DisambiguationQuestionView", "", "model", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview_DisambiguationQuestionView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "hasUnansweredQuestion", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationQuestionViewKt {
    static final Unit DisambiguationQuestionView$lambda$2(DisambiguationQuestionViewModel disambiguationQuestionViewModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DisambiguationQuestionView(disambiguationQuestionViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_DisambiguationQuestionView$lambda$1(int i, Composer composer, int i2) {
        Preview_DisambiguationQuestionView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0445  */
    /* JADX WARN: Code duplicated, block: B:103:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:105:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:108:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x0187  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0214  */
    /* JADX WARN: Code duplicated, block: B:62:0x024f  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:70:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0332  */
    /* JADX WARN: Code duplicated, block: B:76:0x0351  */
    /* JADX WARN: Code duplicated, block: B:79:0x0370  */
    /* JADX WARN: Code duplicated, block: B:82:0x0398  */
    /* JADX WARN: Code duplicated, block: B:85:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x041e  */
    public static final void DisambiguationQuestionView(final DisambiguationQuestionViewModel model, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        boolean z;
        final DisambiguationQuestionViewModel disambiguationQuestionViewModel;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier3;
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
        boolean zChangedInstance;
        MeasurePolicy measurePolicy;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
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
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1127466079);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DisambiguationQuestionView)N(model,modifier)40@1787L16,57@2244L6528:DisambiguationQuestionView.kt#gj3k0k");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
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
                    ComposerKt.traceEventStart(-1127466079, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionView (DisambiguationQuestionView.kt:39)");
                }
                final State stateCollectAsState = SnapshotStateKt.collectAsState(model.getHasUnansweredQuestionFlow(), null, composerStartRestartGroup, 0, 1);
                final float fM9424constructorimpl = Dp.m9424constructorimpl(34.0f);
                final float fM9424constructorimpl2 = Dp.m9424constructorimpl(27.0f);
                final float fM9424constructorimpl3 = Dp.m9424constructorimpl(8.0f);
                Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(modifier3, Dp.m9424constructorimpl(0.0f), DisambiguationQuestionView$topPadding(model), fM9424constructorimpl, DisambiguationQuestionView$bottomPadding(model));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR0);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -802475862, "C66@2480L3275,144@5765L3001:DisambiguationQuestionView.kt#gj3k0k");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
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
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue3 = mutableStateMutableStateOf$default;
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
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    final int i6 = 257;
                    measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$2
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
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$2.1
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
                    measurePolicy = objRememberedValue15;
                }
                MeasurePolicy measurePolicy2 = (MeasurePolicy) measurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                final Modifier modifier4 = modifier3;
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$3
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
                final Function0 function0 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$4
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
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i7) {
                        float f;
                        int i8;
                        Composer composer4 = composer3;
                        ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i7 & 3) != 2 || !composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i7, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                            composer4.startReplaceGroup(-432064794);
                            ComposerKt.sourceInformation(composer4, "C72@2721L235,69@2587L824:DisambiguationQuestionView.kt#gj3k0k");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl);
                            ComposerKt.sourceInformationMarkerStart(composer4, -983765953, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                            DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue = composer4.rememberedValue();
                            if (disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue = DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1.INSTANCE;
                                composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue);
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer4, 48);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs);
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
                            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer4);
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, 776598001, "C:DisambiguationQuestionView.kt#gj3k0k");
                            if (model.getParentQuestion() != null) {
                                composer4.startReplaceGroup(776628845);
                                ComposerKt.sourceInformation(composer4, "81@3113L207");
                                f = 1.0f;
                                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f)), 0.0f, 1, null), ColorKt.getLightText(), null, 2, null), composer4, 6);
                                composer4.endReplaceGroup();
                            } else {
                                f = 1.0f;
                                composer4.startReplaceGroup(776873807);
                                ComposerKt.sourceInformation(composer4, "88@3366L13");
                                BoxKt.Box(modifier4, composer4, 0);
                                composer4.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            if (model.getDisplayText().length() > 0) {
                                composer4.startReplaceGroup(-431192021);
                                ComposerKt.sourceInformation(composer4, "96@3641L306,93@3479L1731");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier.Companion companion2 = companion;
                                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(companion2, 0.0f, Dp.m9424constructorimpl(7.0f), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(7.0f), 1, null);
                                ComposerKt.sourceInformationMarkerStart(composer4, -983736442, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                                boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1);
                                DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue = composer4.rememberedValue();
                                if (zChanged || disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1(constrainedLayoutReferenceComponent1);
                                    composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue);
                                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs2);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor3);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer4);
                                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer4, -35076838, "C104@3988L278:DisambiguationQuestionView.kt#gj3k0k");
                                MultiLineWrappedTextKt.MultiLineWrappedText(model.getDisplayText(), R.color.primaryText, R.style.Text_Disambiguation_Question, rowScopeInstance.weight(Modifier.INSTANCE, f, false), composer4, 0, 0);
                                if (model.getShouldDisplayGraphicsIcon()) {
                                    composer4.startReplaceGroup(-34753943);
                                    ComposerKt.sourceInformation(composer4, "111@4350L39,117@4665L298,123@5047L44,112@4414L756");
                                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer4, 6);
                                    Modifier modifierClip = ClipKt.clip(SizeKt.m2090size3ABfNKs(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(3.0f), 1, null), Dp.m9424constructorimpl(18.0f)), RoundedCornerShapeKt.getCircleShape());
                                    ComposerKt.sourceInformationMarkerStart(composer4, -1110753, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                                    boolean zChangedInstance5 = composer4.changedInstance(model);
                                    DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue = composer4.rememberedValue();
                                    if (zChangedInstance5 || disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1(model);
                                        composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_graphics_info, composer4, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer3, Painter.$stable | 3120, 0);
                                    composer4 = composer3;
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(-33919795);
                                    composer4.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endReplaceGroup();
                                i8 = helpersHashCode;
                            } else {
                                composer4.startReplaceGroup(-429458997);
                                ComposerKt.sourceInformation(composer4, "131@5338L306,129@5248L483");
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer4, -983682138, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                                boolean zChanged2 = composer4.changed(constrainedLayoutReferenceComponent1);
                                DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue = composer4.rememberedValue();
                                if (zChanged2 || disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1(constrainedLayoutReferenceComponent1);
                                    composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                i8 = helpersHashCode;
                                TextKt.m4297TextNvy7gAk("", constraintLayoutScope3.constrainAs(companion3, constrainedLayoutReferenceComponent2, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue), 0L, null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                                composer4 = composer3;
                                composer4.endReplaceGroup();
                            }
                            composer4.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != i8) {
                                EffectsKt.SideEffect(function0, composer4, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer4.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), measurePolicy2, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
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
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$7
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
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$7.1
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
                    objRememberedValue13 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$8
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
                final Function0 function1 = (Function0) objRememberedValue13;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance4 = composerStartRestartGroup.changedInstance(measurer3);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$9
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
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default2, false, (Function1) objRememberedValue14, 1, null);
                Function2<Composer, Integer, Unit> function2 = new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i7) {
                        int i8;
                        Composer composer4 = composer3;
                        ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i7 & 3) != 2 || !composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i7, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState4.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                            constraintLayoutScope2.reset();
                            ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                            composer4.startReplaceGroup(1680886127);
                            ComposerKt.sourceInformation(composer4, "C150@6005L235,147@5871L2114,198@8061L258,197@7999L757:DisambiguationQuestionView.kt#gj3k0k");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(modifier4, fM9424constructorimpl);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1054153336, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                            DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue = composer4.rememberedValue();
                            if (disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue = DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1.INSTANCE;
                                composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue);
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer4, 48);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs);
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
                            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer4);
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -648684450, "C:DisambiguationQuestionView.kt#gj3k0k");
                            if (!DisambiguationQuestionViewKt.DisambiguationQuestionView$hasRelatedQuestion(model)) {
                                if (DisambiguationQuestionViewKt.DisambiguationQuestionView$lambda$0(stateCollectAsState)) {
                                    composer4.startReplaceGroup(-647679152);
                                    ComposerKt.sourceInformation(composer4, "180@7411L483");
                                    Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(PaddingKt.m2048paddingqDBjuR0$default(modifier4, 0.0f, fM9424constructorimpl2, 0.0f, 0.0f, 13, null), Alignment.INSTANCE.getCenter(), false, 2, null);
                                    ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                                    CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierWrapContentSize$default);
                                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer4.startReusableNode();
                                    if (composer4.getInserting()) {
                                        composer4.createNode(constructor3);
                                    } else {
                                        composer4.useNode();
                                    }
                                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer4);
                                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer4, 538706097, "C185@7643L229:DisambiguationQuestionView.kt#gj3k0k");
                                    BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifier4, fM9424constructorimpl3), RoundedCornerShapeKt.getCircleShape()), ColorKt.getRed(), null, 2, null), composer4, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    ComposerKt.sourceInformationMarkerEnd(composer4);
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(-647168954);
                                    ComposerKt.sourceInformation(composer4, "193@7940L13");
                                    BoxKt.Box(modifier4, composer4, 0);
                                    composer4.endReplaceGroup();
                                }
                            } else {
                                composer4.startReplaceGroup(-648678530);
                                ComposerKt.sourceInformation(composer4, "159@6389L268,165@6678L383,173@7082L256");
                                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier4, model.getParentQuestion() != null ? Dp.m9424constructorimpl(1.0f) : Dp.m9424constructorimpl(0.0f)), fM9424constructorimpl2), ColorKt.getLightText(), null, 2, null), composer4, 0);
                                Modifier modifierWrapContentSize$default2 = SizeKt.wrapContentSize$default(modifier4, Alignment.INSTANCE.getCenter(), false, 2, null);
                                ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                                CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifierWrapContentSize$default2);
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor4);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer4);
                                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer4, -376342180, "C166@6766L273:DisambiguationQuestionView.kt#gj3k0k");
                                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifier4, fM9424constructorimpl3), RoundedCornerShapeKt.getCircleShape()), DisambiguationQuestionViewKt.DisambiguationQuestionView$lambda$0(stateCollectAsState) ? ColorKt.getRed() : ColorKt.getPrimaryBlue(), null, 2, null), composer4, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(modifier4, !model.getChildQuestions().isEmpty() ? Dp.m9424constructorimpl(1.0f) : Dp.m9424constructorimpl(0.0f)), 0.0f, 1, null), ColorKt.getLightText(), null, 2, null), composer4, 0);
                                composer4.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -1054087521, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                            boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1);
                            DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue = composer4.rememberedValue();
                            if (zChanged || disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1(constrainedLayoutReferenceComponent1);
                                composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(companion, constrainedLayoutReferenceComponent2, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs2);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor5);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer4);
                            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -1320481024, "C205@8347L146,205@8339L154:DisambiguationQuestionView.kt#gj3k0k");
                            FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-687325301, true, new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$4$1(model), composer4, 54), composer4, 1572864, 63);
                            if (model.getHasRecommendations()) {
                                composer4.startReplaceGroup(-1320287864);
                                ComposerKt.sourceInformation(composer4, "211@8562L162");
                                i8 = helpersHashCode;
                                TextKt.m4297TextNvy7gAk("* recommended by AI", null, ColorKt.getPurple(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24966, 0, 262122);
                                composer4 = composer3;
                                composer4.endReplaceGroup();
                            } else {
                                i8 = helpersHashCode;
                                composer4.startReplaceGroup(-1320093742);
                                composer4.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endReplaceGroup();
                            if (constraintLayoutScope2.getHelpersHashCode() != i8) {
                                EffectsKt.SideEffect(function1, composer4, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer4.skipToGroupEnd();
                    }
                };
                disambiguationQuestionViewModel = model;
                composer2 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(modifierSemantics$default, ComposableLambdaKt.rememberComposableLambda(1200550679, true, function2, composerStartRestartGroup, 54), measurePolicy3, composer2, 48, 0);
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
                modifier2 = modifier4;
            } else {
                disambiguationQuestionViewModel = model;
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DisambiguationQuestionViewKt.DisambiguationQuestionView$lambda$2(disambiguationQuestionViewModel, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                ComposerKt.traceEventStart(-1127466079, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionView (DisambiguationQuestionView.kt:39)");
            }
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getHasUnansweredQuestionFlow(), null, composerStartRestartGroup, 0, 1);
            final float fM9424constructorimpl4 = Dp.m9424constructorimpl(34.0f);
            final float fM9424constructorimpl5 = Dp.m9424constructorimpl(27.0f);
            final float fM9424constructorimpl6 = Dp.m9424constructorimpl(8.0f);
            Modifier modifierM2047paddingqDBjuR1 = PaddingKt.m2047paddingqDBjuR0(modifier3, Dp.m9424constructorimpl(0.0f), DisambiguationQuestionView$topPadding(model), fM9424constructorimpl4, DisambiguationQuestionView$bottomPadding(model));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR1);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -802475862, "C66@2480L3275,144@5765L3001:DisambiguationQuestionView.kt#gj3k0k");
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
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
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue3 = mutableStateMutableStateOf$default2;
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
            if (zChangedInstance) {
                final int i7 = 257;
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$2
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
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$2.1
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
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$2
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
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$2.1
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
            final Modifier modifier5 = modifier3;
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$3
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
            if (zChangedInstance2) {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$4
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
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$4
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
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default3, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    float f;
                    int i10;
                    Composer composer4 = composer3;
                    ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i9 & 3) != 2 || !composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i9, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                        composer4.startReplaceGroup(-432064794);
                        ComposerKt.sourceInformation(composer4, "C72@2721L235,69@2587L824:DisambiguationQuestionView.kt#gj3k0k");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl4);
                        ComposerKt.sourceInformationMarkerStart(composer4, -983765953, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                        DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue = composer4.rememberedValue();
                        if (disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue = DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1.INSTANCE;
                            composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$1$1RememberedValue);
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer4, 48);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs);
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
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 776598001, "C:DisambiguationQuestionView.kt#gj3k0k");
                        if (model.getParentQuestion() != null) {
                            composer4.startReplaceGroup(776628845);
                            ComposerKt.sourceInformation(composer4, "81@3113L207");
                            f = 1.0f;
                            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f)), 0.0f, 1, null), ColorKt.getLightText(), null, 2, null), composer4, 6);
                            composer4.endReplaceGroup();
                        } else {
                            f = 1.0f;
                            composer4.startReplaceGroup(776873807);
                            ComposerKt.sourceInformation(composer4, "88@3366L13");
                            BoxKt.Box(modifier5, composer4, 0);
                            composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        if (model.getDisplayText().length() > 0) {
                            composer4.startReplaceGroup(-431192021);
                            ComposerKt.sourceInformation(composer4, "96@3641L306,93@3479L1731");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier.Companion companion2 = companion;
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(companion2, 0.0f, Dp.m9424constructorimpl(7.0f), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(7.0f), 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer4, -983736442, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                            boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1);
                            DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue = composer4.rememberedValue();
                            if (zChanged || disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1(constrainedLayoutReferenceComponent1);
                                composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$3$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                            CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs2);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor3);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer4);
                            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -35076838, "C104@3988L278:DisambiguationQuestionView.kt#gj3k0k");
                            MultiLineWrappedTextKt.MultiLineWrappedText(model.getDisplayText(), R.color.primaryText, R.style.Text_Disambiguation_Question, rowScopeInstance.weight(Modifier.INSTANCE, f, false), composer4, 0, 0);
                            if (model.getShouldDisplayGraphicsIcon()) {
                                composer4.startReplaceGroup(-34753943);
                                ComposerKt.sourceInformation(composer4, "111@4350L39,117@4665L298,123@5047L44,112@4414L756");
                                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer4, 6);
                                Modifier modifierClip = ClipKt.clip(SizeKt.m2090size3ABfNKs(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(3.0f), 1, null), Dp.m9424constructorimpl(18.0f)), RoundedCornerShapeKt.getCircleShape());
                                ComposerKt.sourceInformationMarkerStart(composer4, -1110753, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                                boolean zChangedInstance5 = composer4.changedInstance(model);
                                DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue = composer4.rememberedValue();
                                if (zChangedInstance5 || disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1(model);
                                    composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_graphics_info, composer4, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer3, Painter.$stable | 3120, 0);
                                composer4 = composer3;
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-33919795);
                                composer4.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endReplaceGroup();
                            i10 = helpersHashCode;
                        } else {
                            composer4.startReplaceGroup(-429458997);
                            ComposerKt.sourceInformation(composer4, "131@5338L306,129@5248L483");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -983682138, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                            boolean zChanged2 = composer4.changed(constrainedLayoutReferenceComponent1);
                            DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue = composer4.rememberedValue();
                            if (zChanged2 || disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1(constrainedLayoutReferenceComponent1);
                                composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            i10 = helpersHashCode;
                            TextKt.m4297TextNvy7gAk("", constraintLayoutScope3.constrainAs(companion3, constrainedLayoutReferenceComponent2, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$1$5$1RememberedValue), 0L, null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                            composer4 = composer3;
                            composer4.endReplaceGroup();
                        }
                        composer4.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != i10) {
                            EffectsKt.SideEffect(function3, composer4, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer4.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), measurePolicy4, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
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
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$7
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
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$7.1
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
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$7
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
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$7.1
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
                objRememberedValue13 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$8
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
            if (zChangedInstance4) {
                objRememberedValue14 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$9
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
                objRememberedValue14 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$9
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
            Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default4, false, (Function1) objRememberedValue14, 1, null);
            Function2<Composer, Integer, Unit> function5 = new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$DisambiguationQuestionView$lambda$1$$inlined$ConstraintLayout$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    int i10;
                    Composer composer4 = composer3;
                    ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i9 & 3) != 2 || !composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i9, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState4.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                        constraintLayoutScope2.reset();
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                        composer4.startReplaceGroup(1680886127);
                        ComposerKt.sourceInformation(composer4, "C150@6005L235,147@5871L2114,198@8061L258,197@7999L757:DisambiguationQuestionView.kt#gj3k0k");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(modifier5, fM9424constructorimpl4);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1054153336, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                        DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue = composer4.rememberedValue();
                        if (disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue = DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1.INSTANCE;
                            composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$1$1RememberedValue);
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer4, 48);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs);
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
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, -648684450, "C:DisambiguationQuestionView.kt#gj3k0k");
                        if (!DisambiguationQuestionViewKt.DisambiguationQuestionView$hasRelatedQuestion(model)) {
                            if (DisambiguationQuestionViewKt.DisambiguationQuestionView$lambda$0(stateCollectAsState2)) {
                                composer4.startReplaceGroup(-647679152);
                                ComposerKt.sourceInformation(composer4, "180@7411L483");
                                Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(PaddingKt.m2048paddingqDBjuR0$default(modifier5, 0.0f, fM9424constructorimpl5, 0.0f, 0.0f, 13, null), Alignment.INSTANCE.getCenter(), false, 2, null);
                                ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                                CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifierWrapContentSize$default);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor3);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer4);
                                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer4, 538706097, "C185@7643L229:DisambiguationQuestionView.kt#gj3k0k");
                                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifier5, fM9424constructorimpl6), RoundedCornerShapeKt.getCircleShape()), ColorKt.getRed(), null, 2, null), composer4, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-647168954);
                                ComposerKt.sourceInformation(composer4, "193@7940L13");
                                BoxKt.Box(modifier5, composer4, 0);
                                composer4.endReplaceGroup();
                            }
                        } else {
                            composer4.startReplaceGroup(-648678530);
                            ComposerKt.sourceInformation(composer4, "159@6389L268,165@6678L383,173@7082L256");
                            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier5, model.getParentQuestion() != null ? Dp.m9424constructorimpl(1.0f) : Dp.m9424constructorimpl(0.0f)), fM9424constructorimpl5), ColorKt.getLightText(), null, 2, null), composer4, 0);
                            Modifier modifierWrapContentSize$default2 = SizeKt.wrapContentSize$default(modifier5, Alignment.INSTANCE.getCenter(), false, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierWrapContentSize$default2);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor4);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer4);
                            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, -376342180, "C166@6766L273:DisambiguationQuestionView.kt#gj3k0k");
                            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifier5, fM9424constructorimpl6), RoundedCornerShapeKt.getCircleShape()), DisambiguationQuestionViewKt.DisambiguationQuestionView$lambda$0(stateCollectAsState2) ? ColorKt.getRed() : ColorKt.getPrimaryBlue(), null, 2, null), composer4, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(modifier5, !model.getChildQuestions().isEmpty() ? Dp.m9424constructorimpl(1.0f) : Dp.m9424constructorimpl(0.0f)), 0.0f, 1, null), ColorKt.getLightText(), null, 2, null), composer4, 0);
                            composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1054087521, "CC(remember):DisambiguationQuestionView.kt#9igjgp");
                        boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1);
                        DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1 disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue = composer4.rememberedValue();
                        if (zChanged || disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue = new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1(constrainedLayoutReferenceComponent1);
                            composer4.updateRememberedValue(disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(companion, constrainedLayoutReferenceComponent2, (Function1) disambiguationQuestionViewKt$DisambiguationQuestionView$1$2$3$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs2);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor5);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer4);
                        Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1320481024, "C205@8347L146,205@8339L154:DisambiguationQuestionView.kt#gj3k0k");
                        FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-687325301, true, new DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$4$1(model), composer4, 54), composer4, 1572864, 63);
                        if (model.getHasRecommendations()) {
                            composer4.startReplaceGroup(-1320287864);
                            ComposerKt.sourceInformation(composer4, "211@8562L162");
                            i10 = helpersHashCode;
                            TextKt.m4297TextNvy7gAk("* recommended by AI", null, ColorKt.getPurple(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24966, 0, 262122);
                            composer4 = composer3;
                            composer4.endReplaceGroup();
                        } else {
                            i10 = helpersHashCode;
                            composer4.startReplaceGroup(-1320093742);
                            composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endReplaceGroup();
                        if (constraintLayoutScope2.getHelpersHashCode() != i10) {
                            EffectsKt.SideEffect(function4, composer4, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer4.skipToGroupEnd();
                }
            };
            disambiguationQuestionViewModel = model;
            composer2 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(modifierSemantics$default2, ComposableLambdaKt.rememberComposableLambda(1200550679, true, function5, composerStartRestartGroup, 54), measurePolicy5, composer2, 48, 0);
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
            modifier2 = modifier5;
        } else {
            disambiguationQuestionViewModel = model;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationQuestionViewKt.DisambiguationQuestionView$lambda$2(disambiguationQuestionViewModel, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float DisambiguationQuestionView$topPadding(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        return Dp.m9424constructorimpl(disambiguationQuestionViewModel.getParentQuestion() == null ? 28.0f : 0.0f);
    }

    private static final float DisambiguationQuestionView$bottomPadding(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        return Dp.m9424constructorimpl(disambiguationQuestionViewModel.getChildQuestions().isEmpty() ? 28.0f : 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DisambiguationQuestionView$hasRelatedQuestion(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        return (disambiguationQuestionViewModel.getParentQuestion() == null && disambiguationQuestionViewModel.getChildQuestions().isEmpty()) ? false : true;
    }

    public static final void Preview_DisambiguationQuestionView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(582369411);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_DisambiguationQuestionView)240@9511L141,240@9458L194:DisambiguationQuestionView.kt#gj3k0k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(582369411, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.Preview_DisambiguationQuestionView (DisambiguationQuestionView.kt:225)");
            }
            final DisambiguationQuestion disambiguationQuestion = new DisambiguationQuestion("BedSize", EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, "Chooseupper grilleChoose uppergrille Chooseuppergrille", null, 0, null, CollectionsKt.listOf((Object[]) new DisambiguationAnswer[]{new DisambiguationAnswer("black", "a", null, null, null, new AiRecommendation(true, null, null, 6, null), null, 92, null), new DisambiguationAnswer("chrome", "b", null, null, null, null, null, 124, null), new DisambiguationAnswer("storm metallic", "c", null, null, null, null, null, 124, null), new DisambiguationAnswer("jet black", "d", null, null, null, new AiRecommendation(true, null, null, 6, null), null, 92, null), new DisambiguationAnswer("silver", "e", null, null, null, null, null, 124, null)}), null, Token.ARROW, null);
            SurfaceKt.m4154SurfaceT9BRK9s(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-519782392, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationQuestionViewKt.Preview_DisambiguationQuestionView$lambda$0(disambiguationQuestion, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationQuestionViewKt.Preview_DisambiguationQuestionView$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_DisambiguationQuestionView$lambda$0(DisambiguationQuestion disambiguationQuestion, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C241@9521L125:DisambiguationQuestionView.kt#gj3k0k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519782392, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.Preview_DisambiguationQuestionView.<anonymous> (DisambiguationQuestionView.kt:241)");
            }
            DisambiguationQuestionView(new DisambiguationQuestionViewModel(disambiguationQuestion, AnalyticsServiceStubKt.getAnalyticsServiceStub(), null, null, 12, null), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DisambiguationQuestionView$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
