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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ State $isItemFavorited$delegate$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;
    final /* synthetic */ QuickNavEditItemViewModel $viewModel$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, QuickNavEditItemViewModel quickNavEditItemViewModel, State state) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$viewModel$inlined = quickNavEditItemViewModel;
        this.$isItemFavorited$delegate$inlined = state;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C381@17480L14,383@17562L681,383@17551L692:ConstraintLayout.kt#fysre8");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-74958949, i, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
        }
        this.$contentTracker.setValue(Unit.INSTANCE);
        if (this.$compositionSource.getValue() == CompositionSource.Unknown) {
            this.$compositionSource.setValue(CompositionSource.Content);
        }
        this.$scope.reset();
        ConstraintLayoutScope constraintLayoutScope = this.$scope;
        composer.startReplaceGroup(535765443);
        ComposerKt.sourceInformation(composer, "C56@2428L158,49@2139L906,77@3262L154,73@3059L371,85@3477L148,91@3792L89,93@3909L159,84@3444L638,100@4164L144,100@4096L213,107@4421L138,107@4355L436:QuickNavEditItemView.kt#798cup");
        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope.createRefs();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
        Modifier modifierBorder = BorderKt.border(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(36.0f)), ColorKt.getPrimaryBlue(), null, 2, null), BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(0.0f), Color.INSTANCE.m6622getTransparent0d7_KjU()), RoundedCornerShapeKt.getCircleShape());
        ComposerKt.sourceInformationMarkerStart(composer, -121255218, "CC(remember):QuickNavEditItemView.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function1) QuickNavEditItemViewKt$QuickNavEditItemView$1$1$1$1.INSTANCE;
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierConstrainAs = constraintLayoutScope.constrainAs(modifierBorder, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue);
        Alignment center = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs);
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
        ComposerKt.sourceInformationMarkerStart(composer, 521191078, "C64@2708L51,63@2672L359:QuickNavEditItemView.kt#798cup");
        IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(this.$viewModel$inlined.getModel().getIconInfo().getIcon(), composer, 0), "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, this.$viewModel$inlined.getModel().getIconInfo().m10999getHeightD9Ej5fM()), this.$viewModel$inlined.getModel().getIconInfo().m11000getWidthD9Ej5fM()), Color.INSTANCE.m6624getWhite0d7_KjU(), composer, Painter.$stable | 3120, 0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        String title = this.$viewModel$inlined.getModel().getTitle();
        long secondaryText = ColorKt.getSecondaryText();
        long sp = TextUnitKt.getSp(17);
        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), 0.0f, 0.0f, 0.0f, 14, null);
        ComposerKt.sourceInformationMarkerStart(composer, -121228534, "CC(remember):QuickNavEditItemView.kt#9igjgp");
        boolean zChanged = composer.changed(constrainedLayoutReferenceComponent1);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$3$1(constrainedLayoutReferenceComponent1);
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TextKt.m4297TextNvy7gAk(title, constraintLayoutScope.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue2), secondaryText, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262120);
        Painter painterPainterResource = PainterResources_androidKt.painterResource(QuickNavEditItemViewKt.QuickNavEditItemView$lambda$0(this.$isItemFavorited$delegate$inlined) ? R.drawable.star_filled : R.drawable.star_outlined, composer, 0);
        ContentScale fit = ContentScale.INSTANCE.getFit();
        Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), Dp.m9424constructorimpl(15.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -121211639, "CC(remember):QuickNavEditItemView.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$viewModel$inlined) | composer.changed(this.$isItemFavorited$delegate$inlined);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (Function0) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$4$1(this.$viewModel$inlined, this.$isItemFavorited$delegate$inlined);
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2095width3ABfNKs, false, null, null, null, (Function0) objRememberedValue3, 15, null);
        ComposerKt.sourceInformationMarkerStart(composer, -121207825, "CC(remember):QuickNavEditItemView.kt#9igjgp");
        boolean zChanged2 = composer.changed(constrainedLayoutReferenceComponent4);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$5$1(constrainedLayoutReferenceComponent4);
            composer.updateRememberedValue(objRememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue4), (Alignment) null, fit, 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
        Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(25.0f)), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -121199680, "CC(remember):QuickNavEditItemView.kt#9igjgp");
        boolean zChanged3 = composer.changed(constrainedLayoutReferenceComponent5);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = (Function1) new QuickNavEditItemViewKt$QuickNavEditItemView$1$1$6$1(constrainedLayoutReferenceComponent5);
            composer.updateRememberedValue(objRememberedValue5);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        SpacerKt.Spacer(constraintLayoutScope.constrainAs(modifierFillMaxHeight$default, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue5), composer, 0);
        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), Dp.m9424constructorimpl(9.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -121191462, "CC(remember):QuickNavEditItemView.kt#9igjgp");
        Object objRememberedValue6 = composer.rememberedValue();
        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = (Function1) QuickNavEditItemViewKt$QuickNavEditItemView$1$1$7$1.INSTANCE;
            composer.updateRememberedValue(objRememberedValue6);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierConstrainAs2 = constraintLayoutScope.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue6);
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs2);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor2);
        } else {
            composer.useNode();
        }
        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 2091616439, "C112@4579L60,113@4656L44,114@4717L60:QuickNavEditItemView.kt#798cup");
        BoxKt.Box(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getGrey62(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), composer, 6);
        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(6.0f)), composer, 6);
        BoxKt.Box(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getGrey62(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), composer, 6);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
        final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
        final MutableState mutableState = this.$start;
        final MutableState mutableState2 = this.$end;
        final Channel channel = this.$channel;
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewKt$QuickNavEditItemView$lambda$1$$inlined$ConstraintLayout$1.1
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
            composer.updateRememberedValue(objRememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.SideEffect((Function0) objRememberedValue7, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
