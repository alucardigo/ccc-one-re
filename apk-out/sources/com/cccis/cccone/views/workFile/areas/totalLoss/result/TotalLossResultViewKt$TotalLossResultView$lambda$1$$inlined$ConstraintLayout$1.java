package com.cccis.cccone.views.workFile.areas.totalLoss.result;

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
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ boolean $hasEstimateLines$inlined;
    final /* synthetic */ TotalLossResultViewModel $model$inlined;
    final /* synthetic */ Function0 $onClosed$inlined;
    final /* synthetic */ Function0 $onJumpStartBegin$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, Function0 function0, TotalLossResultViewModel totalLossResultViewModel, boolean z, Function0 function1) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$onClosed$inlined = function0;
        this.$model$inlined = totalLossResultViewModel;
        this.$hasEstimateLines$inlined = z;
        this.$onJumpStartBegin$inlined = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C381@17480L14,383@17562L681,383@17551L692:ConstraintLayout.kt#fysre8");
        if ((i & 3) != 2 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-74958949, i, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
            }
            this.$contentTracker.setValue(Unit.INSTANCE);
            if (this.$compositionSource.getValue() == CompositionSource.Unknown) {
                this.$compositionSource.setValue(CompositionSource.Content);
            }
            this.$scope.reset();
            ConstraintLayoutScope constraintLayoutScope = this.$scope;
            composer.startReplaceGroup(38228445);
            ComposerKt.sourceInformation(composer, "C47@1840L66,53@2155L121,57@2308L22,46@1808L568,64@2519L168,61@2390L470,78@3016L174,75@2874L668,96@3701L174,101@3907L22,93@3556L534:TotalLossResultView.kt#hzoeb4");
            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope.createRefs();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.icon_close_24dp, composer, 0);
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(35.0f), 0.0f, 0.0f, 12, null), Dp.m9424constructorimpl(24.0f)), Dp.m9424constructorimpl(24.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -1661323744, "CC(remember):TotalLossResultView.kt#9igjgp");
            TotalLossResultViewKt$TotalLossResultView$2$1$1$1 totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = composer.rememberedValue();
            if (totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$1$1.INSTANCE;
                composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierConstrainAs = constraintLayoutScope.constrainAs(modifierM2095width3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -1661318947, "CC(remember):TotalLossResultView.kt#9igjgp");
            boolean zChanged = composer.changed(this.$onClosed$inlined);
            TotalLossResultViewKt$TotalLossResultView$2$1$2$1 totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = composer.rememberedValue();
            if (zChanged || totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$2$1(this.$onClosed$inlined);
                composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m3073Iconww6aTOc(painterPainterResource, "", ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$2$1RememberedValue, 15, null), ColorKt.getMidGrey(), composer, Painter.$stable | 3120, 0);
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(100.0f), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1661312049, "CC(remember):TotalLossResultView.kt#9igjgp");
            TotalLossResultViewKt$TotalLossResultView$2$1$3$1 totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = composer.rememberedValue();
            if (totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$3$1.INSTANCE;
                composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m3238Text4IGK_g("Predicted Result", constraintLayoutScope.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$3$1RememberedValue), ColorKt.getMidGrey(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131024);
            Alignment center = Alignment.INSTANCE.getCenter();
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1661296139, "CC(remember):TotalLossResultView.kt#9igjgp");
            boolean zChanged2 = composer.changed(constrainedLayoutReferenceComponent2);
            TotalLossResultViewKt$TotalLossResultView$2$1$4$1 totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = composer.rememberedValue();
            if (zChanged2 || totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$4$1(constrainedLayoutReferenceComponent2);
                composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(SizeKt.wrapContentHeight$default(constraintLayoutScope.constrainAs(companion, constrainedLayoutReferenceComponent3, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$4$1RememberedValue), null, false, 3, null), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2047paddingqDBjuR0);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1044354288, "C:TotalLossResultView.kt#hzoeb4");
            if (this.$model$inlined.getResult() == TotalLossPrediction.INV) {
                composer.startReplaceGroup(-1044312997);
                ComposerKt.sourceInformation(composer, "87@3417L30");
                ResultsViewsKt.NoPredictionsResultView(this.$model$inlined, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1044238008);
                ComposerKt.sourceInformation(composer, "89@3493L17");
                ResultsViewsKt.ResultView(this.$model$inlined, composer, 0);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier.Companion companion3 = companion2;
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(companion3, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(35.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1661274219, "CC(remember):TotalLossResultView.kt#9igjgp");
            TotalLossResultViewKt$TotalLossResultView$2$1$6$1 totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = composer.rememberedValue();
            if (totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue = TotalLossResultViewKt$TotalLossResultView$2$1$6$1.INSTANCE;
                composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierConstrainAs2 = constraintLayoutScope.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReferenceComponent5, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$6$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -1661267779, "CC(remember):TotalLossResultView.kt#9igjgp");
            boolean zChanged3 = composer.changed(this.$onClosed$inlined);
            TotalLossResultViewKt$TotalLossResultView$2$1$7$1 totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = composer.rememberedValue();
            if (zChanged3 || totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$7$1(this.$onClosed$inlined);
                composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m3238Text4IGK_g(ChecklistActions.Complete, ClickableKt.m1490clickableoSLSa3U$default(modifierConstrainAs2, false, null, null, null, (Function0) totalLossResultViewKt$TotalLossResultView$2$1$7$1RememberedValue, 15, null), ColorKt.getMidGrey(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131024);
            Composer composer2 = composer;
            if (this.$model$inlined.isJumpstartAvailable() && !this.$hasEstimateLines$inlined) {
                composer2.startReplaceGroup(40597836);
                ComposerKt.sourceInformation(composer2, "111@4271L135,115@4455L40,119@4679L191,124@4902L22,109@4175L847");
                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 54, 12);
                ButtonElevation buttonElevationM3350buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composer, (ButtonDefaults.$stable << 15) | 6, 30);
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 7, null), Dp.m9424constructorimpl(40.0f));
                ComposerKt.sourceInformationMarkerStart(composer, -1661242906, "CC(remember):TotalLossResultView.kt#9igjgp");
                boolean zChanged4 = composer.changed(constrainedLayoutReferenceComponent5);
                TotalLossResultViewKt$TotalLossResultView$2$1$8$1 totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = composer.rememberedValue();
                if (zChanged4 || totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$8$1(constrainedLayoutReferenceComponent5);
                    composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierConstrainAs3 = constraintLayoutScope.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent4, (Function1) totalLossResultViewKt$TotalLossResultView$2$1$8$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer, -1661235939, "CC(remember):TotalLossResultView.kt#9igjgp");
                boolean zChanged5 = composer.changed(this.$onJumpStartBegin$inlined);
                TotalLossResultViewKt$TotalLossResultView$2$1$9$1 totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = composer.rememberedValue();
                if (zChanged5 || totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue = new TotalLossResultViewKt$TotalLossResultView$2$1$9$1(this.$onJumpStartBegin$inlined);
                    composer.updateRememberedValue(totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.Button((Function0) totalLossResultViewKt$TotalLossResultView$2$1$9$1RememberedValue, modifierConstrainAs3, false, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, buttonElevationM3350buttonElevationR_JCAzs, null, null, null, ComposableSingletons$TotalLossResultViewKt.INSTANCE.getLambda$931128828$androidApp(), composer, 805309440, 452);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(41425691);
                composer2.endReplaceGroup();
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer2, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(this.$scope) | composer2.changedInstance(this.$channel);
            final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
            final MutableState mutableState = this.$start;
            final MutableState mutableState2 = this.$end;
            final Channel channel = this.$channel;
            Object objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewKt$TotalLossResultView$lambda$1$$inlined$ConstraintLayout$1.1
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
                        RawConstraintSet rawConstraintSet = new RawConstraintSet(constraintLayoutScope2.getContainerObject().mo9905clone());
                        if (mutableState.getValue() == null || mutableState2.getValue() == null) {
                            mutableState.setValue(rawConstraintSet);
                            mutableState2.setValue(mutableState.getValue());
                        } else {
                            channel.mo11935trySendJP2dKIU(rawConstraintSet);
                        }
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.SideEffect((Function0) objRememberedValue, composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }
}
