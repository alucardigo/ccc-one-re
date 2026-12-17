package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ImageLoadState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ State $model$delegate$inlined;
    final /* synthetic */ MutableState $photo$delegate$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, State state, MutableState mutableState4) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$model$delegate$inlined = state;
        this.$photo$delegate$inlined = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x036f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0408  */
    /* JADX WARN: Code duplicated, block: B:52:0x0492  */
    /* JADX WARN: Code duplicated, block: B:53:0x0497  */
    /* JADX WARN: Code duplicated, block: B:58:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x0518  */
    /* JADX WARN: Code duplicated, block: B:64:0x0524  */
    /* JADX WARN: Code duplicated, block: B:65:0x0528  */
    /* JADX WARN: Code duplicated, block: B:70:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x060d  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public final void invoke(Composer composer, int i) {
        ConstrainedLayoutReference constrainedLayoutReference;
        ConstrainedLayoutReference constrainedLayoutReference2;
        String str;
        String str2;
        String str3;
        String str4;
        ConstrainedLayoutReference constrainedLayoutReference3;
        String str5;
        ConstrainedLayoutReference constrainedLayoutReference4;
        ConstrainedLayoutReference constrainedLayoutReference5;
        ConstrainedLayoutReference constrainedLayoutReference6;
        ConstraintLayoutScope constraintLayoutScope;
        ConstrainedLayoutReference constrainedLayoutReference7;
        ConstrainedLayoutReference constrainedLayoutReference8;
        boolean zChanged;
        TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue;
        ConstrainedLayoutReference constrainedLayoutReference9;
        boolean zChanged2;
        TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue;
        ConstrainedLayoutReference constrainedLayoutReference10;
        boolean zChanged3;
        TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue;
        long secondaryGrey;
        boolean zChanged4;
        TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        boolean zChangedInstance;
        final ConstraintLayoutScope constraintLayoutScope2;
        final MutableState mutableState;
        final MutableState mutableState2;
        final Channel channel;
        Object objRememberedValue;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C381@17480L14,383@17562L681,383@17551L692:ConstraintLayout.kt#fysre8");
        if ((i & 3) != 2 || !composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-74958949, i, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
            }
            this.$contentTracker.setValue(Unit.INSTANCE);
            if (this.$compositionSource.getValue() == CompositionSource.Unknown) {
                this.$compositionSource.setValue(CompositionSource.Content);
            }
            this.$scope.reset();
            ConstraintLayoutScope constraintLayoutScope3 = this.$scope;
            composer2.startReplaceGroup(1279392255);
            ComposerKt.sourceInformation(composer2, "C448@20141L206,442@19840L1588,479@21676L302,475@21450L720,495@22416L217,491@22192L633,510@23099L308,506@22847L752,527@23946L155,522@23621L787:TimeClockSelectRepairOrderView.kt#7hypj7");
            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
            Alignment center = Alignment.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(58.0f)), RectangleShapeKt.getRectangleShape()), TimeClockSelectRepairOrderViewKt.photoWellBg, null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -1898380989, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue = composer2.rememberedValue();
            if (timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue = TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1.INSTANCE;
                composer2.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM1455backgroundbw27NRU$default, constrainedLayoutReferenceComponent1, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs);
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
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1594388671, "C:TimeClockSelectRepairOrderView.kt#7hypj7");
            ImageLoadState imageLoadState = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getImageLoadState();
            if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$2(this.$photo$delegate$inlined) != null) {
                composer2.startReplaceGroup(-1436902322);
                ComposerKt.sourceInformation(composer2, "455@20488L307");
                ImageBitmap imageBitmapTimeClockRepairOrderRow$lambda$2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$2(this.$photo$delegate$inlined);
                Intrinsics.checkNotNull(imageBitmapTimeClockRepairOrderRow$lambda$2);
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                constrainedLayoutReference2 = constrainedLayoutReferenceComponent4;
                str = "C72@3469L9:Box.kt#2w3rfo";
                constrainedLayoutReference = constrainedLayoutReferenceComponent5;
                str2 = "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp";
                str3 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                ImageKt.m1512Image5hnEew(imageBitmapTimeClockRepairOrderRow$lambda$2, null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RectangleShapeKt.getRectangleShape()), null, null, 0.0f, null, 0, composer, 432, 248);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                constrainedLayoutReference = constrainedLayoutReferenceComponent5;
                constrainedLayoutReference2 = constrainedLayoutReferenceComponent4;
                str = "C72@3469L9:Box.kt#2w3rfo";
                str2 = "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp";
                str3 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                if ((imageLoadState instanceof ImageLoadState.Error) && ((ImageLoadState.Error) imageLoadState).getReason() == ImageLoadState.ImageLoadStateErrorReason.LoadFailed) {
                    composer2.startReplaceGroup(-1593817621);
                    ComposerKt.sourceInformation(composer2, "465@21021L51,464@20973L316");
                    IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composer2, 0), "Photo failed to load", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(28.0f)), ColorKt.getRed(), composer2, Painter.$stable | 3504, 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1436875728);
                    ComposerKt.sourceInformation(composer2, "471@21327L53");
                    constrainedLayoutReference3 = constrainedLayoutReference2;
                    str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    constrainedLayoutReference4 = constrainedLayoutReferenceComponent1;
                    constrainedLayoutReference5 = constrainedLayoutReferenceComponent2;
                    constrainedLayoutReference6 = constrainedLayoutReferenceComponent3;
                    constraintLayoutScope = constraintLayoutScope3;
                    TextKt.m4297TextNvy7gAk("No Photo", null, ColorKt.getLightText(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24966, 0, 262122);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                String ownerName = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getOwnerName();
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
                String str6 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -1898331773, str6);
                constrainedLayoutReference7 = constrainedLayoutReference4;
                constrainedLayoutReference8 = constrainedLayoutReference6;
                zChanged = composer2.changed(constrainedLayoutReference7) | composer2.changed(constrainedLayoutReference8);
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = composer2.rememberedValue();
                if (!zChanged || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1(constrainedLayoutReference7, constrainedLayoutReference8);
                    composer2.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ConstraintLayoutScope constraintLayoutScope4 = constraintLayoutScope;
                constrainedLayoutReference9 = constrainedLayoutReference5;
                TextKt.m4297TextNvy7gAk(ownerName, constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReference9, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
                String truncatedJobNumber = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getTruncatedJobNumber();
                Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 11, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1898308178, str6);
                zChanged2 = composer.changed(constrainedLayoutReference9);
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = composer.rememberedValue();
                if (!zChanged2 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1(constrainedLayoutReference9);
                    composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m4297TextNvy7gAk(truncatedJobNumber, constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReference8, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue), ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
                String vehicleDetails = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getVehicleDetails();
                Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(4.0f), Dp.m9424constructorimpl(10.0f), 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1898286231, str6);
                constrainedLayoutReference10 = constrainedLayoutReference;
                zChanged3 = composer.changed(constrainedLayoutReference7) | composer.changed(constrainedLayoutReference10);
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = composer.rememberedValue();
                if (!zChanged3 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1(constrainedLayoutReference7, constrainedLayoutReference10);
                    composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m4297TextNvy7gAk(vehicleDetails, constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default3, constrainedLayoutReference3, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
                Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(5.0f), 3, null), Dp.m9424constructorimpl(24.0f));
                if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).isEstimator()) {
                    secondaryGrey = ColorKt.getPrimaryBlue();
                } else {
                    secondaryGrey = ColorKt.getSecondaryGrey();
                }
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(modifierM2090size3ABfNKs, secondaryGrey, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1898259280, str6);
                zChanged4 = composer.changed(constrainedLayoutReference7);
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = composer.rememberedValue();
                if (!zChanged4 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1(constrainedLayoutReference7);
                    composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierConstrainAs2 = constraintLayoutScope4.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReference10, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, str3);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str4);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str5);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, str);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1365737881, "C533@24202L184:TimeClockSelectRepairOrderView.kt#7hypj7");
                TextKt.m4297TextNvy7gAk(TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getEstimatorDetails(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
                constraintLayoutScope2 = this.$scope;
                mutableState = this.$start;
                mutableState2 = this.$end;
                channel = this.$channel;
                objRememberedValue = composer.rememberedValue();
                if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$1.1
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
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            constrainedLayoutReference3 = constrainedLayoutReference2;
            str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            constrainedLayoutReference5 = constrainedLayoutReferenceComponent2;
            constrainedLayoutReference6 = constrainedLayoutReferenceComponent3;
            constraintLayoutScope = constraintLayoutScope3;
            constrainedLayoutReference4 = constrainedLayoutReferenceComponent1;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String ownerName2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getOwnerName();
            Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
            String str7 = str2;
            ComposerKt.sourceInformationMarkerStart(composer2, -1898331773, str7);
            constrainedLayoutReference7 = constrainedLayoutReference4;
            constrainedLayoutReference8 = constrainedLayoutReference6;
            zChanged = composer2.changed(constrainedLayoutReference7) | composer2.changed(constrainedLayoutReference8);
            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1(constrainedLayoutReference7, constrainedLayoutReference8);
                composer2.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue);
            } else {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1(constrainedLayoutReference7, constrainedLayoutReference8);
                composer2.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ConstraintLayoutScope constraintLayoutScope5 = constraintLayoutScope;
            constrainedLayoutReference9 = constrainedLayoutReference5;
            TextKt.m4297TextNvy7gAk(ownerName2, constraintLayoutScope5.constrainAs(modifierM2048paddingqDBjuR0$default4, constrainedLayoutReference9, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
            String truncatedJobNumber2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getTruncatedJobNumber();
            Modifier modifierM2048paddingqDBjuR0$default5 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1898308178, str7);
            zChanged2 = composer.changed(constrainedLayoutReference9);
            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = composer.rememberedValue();
            if (!zChanged2) {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1(constrainedLayoutReference9);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue);
            } else {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1(constrainedLayoutReference9);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m4297TextNvy7gAk(truncatedJobNumber2, constraintLayoutScope5.constrainAs(modifierM2048paddingqDBjuR0$default5, constrainedLayoutReference8, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue), ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
            String vehicleDetails2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getVehicleDetails();
            Modifier modifierM2048paddingqDBjuR0$default6 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(4.0f), Dp.m9424constructorimpl(10.0f), 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1898286231, str7);
            constrainedLayoutReference10 = constrainedLayoutReference;
            zChanged3 = composer.changed(constrainedLayoutReference7) | composer.changed(constrainedLayoutReference10);
            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = composer.rememberedValue();
            if (!zChanged3) {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1(constrainedLayoutReference7, constrainedLayoutReference10);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue);
            } else {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1(constrainedLayoutReference7, constrainedLayoutReference10);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m4297TextNvy7gAk(vehicleDetails2, constraintLayoutScope5.constrainAs(modifierM2048paddingqDBjuR0$default6, constrainedLayoutReference3, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
            Modifier modifierM2090size3ABfNKs2 = SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(5.0f), 3, null), Dp.m9424constructorimpl(24.0f));
            if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).isEstimator()) {
                secondaryGrey = ColorKt.getPrimaryBlue();
            } else {
                secondaryGrey = ColorKt.getSecondaryGrey();
            }
            Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(modifierM2090size3ABfNKs2, secondaryGrey, null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1898259280, str7);
            zChanged4 = composer.changed(constrainedLayoutReference7);
            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = composer.rememberedValue();
            if (!zChanged4) {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1(constrainedLayoutReference7);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
            } else {
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1(constrainedLayoutReference7);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierConstrainAs3 = constraintLayoutScope5.constrainAs(modifierM1455backgroundbw27NRU$default3, constrainedLayoutReference10, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, str3);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str4);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str5);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, str);
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1365737881, "C533@24202L184:TimeClockSelectRepairOrderView.kt#7hypj7");
            TextKt.m4297TextNvy7gAk(TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(this.$model$delegate$inlined).getEstimatorDetails(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
            constraintLayoutScope2 = this.$scope;
            mutableState = this.$start;
            mutableState2 = this.$end;
            channel = this.$channel;
            objRememberedValue = composer.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$1.1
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
                composer.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$1.1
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
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer2.skipToGroupEnd();
    }
}
