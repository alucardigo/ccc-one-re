package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import com.cccis.cccone.app.ui.compose.component.PhotoThumbnailViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchResultItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"WorkfileSearchResultItemView", "", "vm", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;Lcom/cccis/cccone/services/attachment/AttachmentService;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchResultItemViewKt {
    static final Unit WorkfileSearchResultItemView$lambda$1(WorkFileSearchItemViewModel workFileSearchItemViewModel, AttachmentService attachmentService, Modifier modifier, int i, int i2, Composer composer, int i3) {
        WorkfileSearchResultItemView(workFileSearchItemViewModel, attachmentService, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:52:0x0195  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x0218  */
    /* JADX WARN: Code duplicated, block: B:71:0x0250  */
    /* JADX WARN: Code duplicated, block: B:74:0x0279  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void WorkfileSearchResultItemView(final WorkFileSearchItemViewModel vm, final AttachmentService attachmentService, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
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
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Composer composerStartRestartGroup = composer.startRestartGroup(887786632);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfileSearchResultItemView)N(vm,attachmentService,modifier)33@1410L3723:WorkfileSearchResultItemView.kt#3f9bg7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(attachmentService) : composerStartRestartGroup.changedInstance(attachmentService) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(887786632, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemView (WorkfileSearchResultItemView.kt:31)");
                }
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m9424constructorimpl(80.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 183029629, "C39@1551L3576:WorkfileSearchResultItemView.kt#3f9bg7");
                Modifier modifierMatchParentSize = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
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
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$2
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
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$2.1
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
                    objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$3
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
                    objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$4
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
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierMatchParentSize, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$5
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
                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer2.startReplaceGroup(-1557021972);
                            ComposerKt.sourceInformation(composer2, "C47@1928L158,45@1819L399,59@2423L262,55@2232L618,75@3053L185,71@2864L539,90@3633L268,86@3417L649,107@4362L131,102@4080L664,124@4935L168,120@4758L359:WorkfileSearchResultItemView.kt#3f9bg7");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent6 = constrainedLayoutReferencesCreateRefs.component6();
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 0.0f, 14, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1851336029, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                            Object objRememberedValue8 = composer2.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = (Function1) WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$1$1.INSTANCE;
                                composer2.updateRememberedValue(objRememberedValue8);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue8);
                            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 1780556630, "C52@2106L98:WorkfileSearchResultItemView.kt#3f9bg7");
                            PhotoThumbnailViewKt.PhotoThumbnailView(vm.searchResult.getPrimaryPhotoGuid(), null, attachmentService, null, composer2, 0, 10);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            String ownerName = vm.getOwnerName();
                            Intrinsics.checkNotNullExpressionValue(ownerName, "getOwnerName(...)");
                            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1851320085, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                            boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent3);
                            Object objRememberedValue9 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                                composer2.updateRememberedValue(objRememberedValue9);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            TextKt.m4297TextNvy7gAk(ownerName, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue9), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24960, 24960, 241640);
                            String truncatedJobNumber = vm.truncatedJobNumber;
                            Intrinsics.checkNotNullExpressionValue(truncatedJobNumber, "truncatedJobNumber");
                            Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 11, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1851300002, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                            boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent2);
                            Object objRememberedValue10 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue10 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$4$1(constrainedLayoutReferenceComponent2);
                                composer2.updateRememberedValue(objRememberedValue10);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            TextKt.m4297TextNvy7gAk(truncatedJobNumber, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default3, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue10), ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24960, 24960, 241640);
                            String vehicleDetails = vm.vehicleDetails;
                            Intrinsics.checkNotNullExpressionValue(vehicleDetails, "vehicleDetails");
                            Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(4.0f), Dp.m9424constructorimpl(5.0f), 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1851281359, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent5);
                            Object objRememberedValue11 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$5$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent5);
                                composer2.updateRememberedValue(objRememberedValue11);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            TextKt.m4297TextNvy7gAk(vehicleDetails, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default4, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue11), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24960, 24960, 241640);
                            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(5.0f), 3, null), Dp.m9424constructorimpl(24.0f)), vm.isEstimator ? ColorKt.getPrimaryBlue() : ColorKt.getSecondaryGrey(), null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1851258168, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                            boolean zChanged4 = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue12 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue12 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$6$1(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue12);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue12);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
                            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -305613749, "C113@4580L150:WorkfileSearchResultItemView.kt#3f9bg7");
                            String estimatorInitials = vm.estimatorInitials;
                            Intrinsics.checkNotNullExpressionValue(estimatorInitials, "estimatorInitials");
                            TextKt.m4297TextNvy7gAk(estimatorInitials, null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24960, 0, 262122);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            long jColor = androidx.compose.ui.graphics.ColorKt.Color(4292664284L);
                            float fM9424constructorimpl = Dp.m9424constructorimpl(0.75f);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1851239795, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                            Object objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue13 = (Function1) WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$8$1.INSTANCE;
                                composer2.updateRememberedValue(objRememberedValue13);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            DividerKt.m3624HorizontalDivider9IZ8Weo(constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent6, (Function1) objRememberedValue13), fM9424constructorimpl, jColor, composer2, 432, 0);
                            composer2.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function0, composer2, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), measurePolicy, composerStartRestartGroup, 48, 0);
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
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileSearchResultItemViewKt.WorkfileSearchResultItemView$lambda$1(vm, attachmentService, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(887786632, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemView (WorkfileSearchResultItemView.kt:31)");
            }
            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m9424constructorimpl(80.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 183029629, "C39@1551L3576:WorkfileSearchResultItemView.kt#3f9bg7");
            Modifier modifierMatchParentSize2 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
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
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$2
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
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$2.1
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
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$2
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
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$2.1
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
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$3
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
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$4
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
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$4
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
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierMatchParentSize2, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$lambda$0$$inlined$ConstraintLayout$5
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
                    if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer2.startReplaceGroup(-1557021972);
                        ComposerKt.sourceInformation(composer2, "C47@1928L158,45@1819L399,59@2423L262,55@2232L618,75@3053L185,71@2864L539,90@3633L268,86@3417L649,107@4362L131,102@4080L664,124@4935L168,120@4758L359:WorkfileSearchResultItemView.kt#3f9bg7");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent6 = constrainedLayoutReferencesCreateRefs.component6();
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 0.0f, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1851336029, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                        Object objRememberedValue8 = composer2.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = (Function1) WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$1$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue8);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1780556630, "C52@2106L98:WorkfileSearchResultItemView.kt#3f9bg7");
                        PhotoThumbnailViewKt.PhotoThumbnailView(vm.searchResult.getPrimaryPhotoGuid(), null, attachmentService, null, composer2, 0, 10);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        String ownerName = vm.getOwnerName();
                        Intrinsics.checkNotNullExpressionValue(ownerName, "getOwnerName(...)");
                        Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1851320085, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                        boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent3);
                        Object objRememberedValue9 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                            composer2.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TextKt.m4297TextNvy7gAk(ownerName, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue9), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24960, 24960, 241640);
                        String truncatedJobNumber = vm.truncatedJobNumber;
                        Intrinsics.checkNotNullExpressionValue(truncatedJobNumber, "truncatedJobNumber");
                        Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 11, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1851300002, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                        boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue10 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$4$1(constrainedLayoutReferenceComponent2);
                            composer2.updateRememberedValue(objRememberedValue10);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TextKt.m4297TextNvy7gAk(truncatedJobNumber, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default3, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue10), ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24960, 24960, 241640);
                        String vehicleDetails = vm.vehicleDetails;
                        Intrinsics.checkNotNullExpressionValue(vehicleDetails, "vehicleDetails");
                        Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(4.0f), Dp.m9424constructorimpl(5.0f), 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1851281359, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                        boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent5);
                        Object objRememberedValue11 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$5$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent5);
                            composer2.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TextKt.m4297TextNvy7gAk(vehicleDetails, constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default4, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue11), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24960, 24960, 241640);
                        Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(5.0f), 3, null), Dp.m9424constructorimpl(24.0f)), vm.isEstimator ? ColorKt.getPrimaryBlue() : ColorKt.getSecondaryGrey(), null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1851258168, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                        boolean zChanged4 = composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue12 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = (Function1) new WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$6$1(constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM1455backgroundbw27NRU$default3, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue12);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -305613749, "C113@4580L150:WorkfileSearchResultItemView.kt#3f9bg7");
                        String estimatorInitials = vm.estimatorInitials;
                        Intrinsics.checkNotNullExpressionValue(estimatorInitials, "estimatorInitials");
                        TextKt.m4297TextNvy7gAk(estimatorInitials, null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24960, 0, 262122);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        long jColor = androidx.compose.ui.graphics.ColorKt.Color(4292664284L);
                        float fM9424constructorimpl = Dp.m9424constructorimpl(0.75f);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1851239795, "CC(remember):WorkfileSearchResultItemView.kt#9igjgp");
                        Object objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = (Function1) WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$8$1.INSTANCE;
                            composer2.updateRememberedValue(objRememberedValue13);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        DividerKt.m3624HorizontalDivider9IZ8Weo(constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent6, (Function1) objRememberedValue13), fM9424constructorimpl, jColor, composer2, 432, 0);
                        composer2.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function1, composer2, 6);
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
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileSearchResultItemViewKt.WorkfileSearchResultItemView$lambda$1(vm, attachmentService, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
