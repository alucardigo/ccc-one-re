package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.compose.ChainStyle;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.LayoutReference;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.areas.vehicle.VehicleCommonKt;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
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
public final class JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ PointOfImpact $currentlySelectedPoi$inlined;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;
    final /* synthetic */ IJumpstartPoiSelectViewModel $viewModel$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, PointOfImpact pointOfImpact) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$viewModel$inlined = iJumpstartPoiSelectViewModel;
        this.$currentlySelectedPoi$inlined = pointOfImpact;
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
            composer.startReplaceGroup(1124722236);
            ComposerKt.sourceInformation(composer, "C64@2609L118,69@2855L221,63@2576L587,83@3403L189,79@3177L482,95@3908L188,91@3673L490,107@4413L189,103@4177L492,118@4899L175,115@4683L405,128@5319L174,125@5102L405,138@5732L175,135@5521L400,148@6148L174,145@5935L401,158@6568L173,155@6350L405,168@6989L172,165@6769L406,178@7400L173,175@7189L398,188@7814L175,185@7601L402,199@8237L189,195@8017L476:JumpstartPoiSelectView.kt#embway");
            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope.createRefs();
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
            constraintLayoutScope.createVerticalChain(new LayoutReference[]{constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent7, constrainedLayoutReferenceComponent9, constrainedLayoutReferenceComponent11}, ChainStyle.INSTANCE.getSpread());
            constraintLayoutScope.createVerticalChain(new LayoutReference[]{constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent8, constrainedLayoutReferenceComponent10, constrainedLayoutReferenceComponent12}, ChainStyle.INSTANCE.getSpread());
            ImmutableVehicle vehicle = this.$viewModel$inlined.getVehicle();
            Painter painterPainterResource = PainterResources_androidKt.painterResource(vehicle != null ? VehicleCommonKt.poiImageResId(vehicle) : R.drawable.vehicle_car_bw, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729039917, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function1) JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$1$1.INSTANCE;
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ImageKt.Image(painterPainterResource, (String) null, SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(constraintLayoutScope.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue), Dp.m9424constructorimpl(142.5f)), Dp.m9424constructorimpl(250.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | 48, 120);
            PointOfImpact pointOfImpact = PointOfImpact.POI12;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel = this.$viewModel$inlined;
            PointOfImpact pointOfImpact2 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729057421, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged = composer.changed(constrainedLayoutReferenceComponent1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$2$1(constrainedLayoutReferenceComponent1);
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact, iJumpstartPoiSelectViewModel, pointOfImpact2, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope.constrainAs(companion2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue2), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f)), composer, 6);
            PointOfImpact pointOfImpact3 = PointOfImpact.POI11;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel2 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact4 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729073580, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged2 = composer.changed(constrainedLayoutReferenceComponent1) | composer.changed(constrainedLayoutReferenceComponent5);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent5);
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact3, iJumpstartPoiSelectViewModel2, pointOfImpact4, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope.constrainAs(companion3, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue3), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f)), composer, 6);
            PointOfImpact pointOfImpact5 = PointOfImpact.POI1;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel3 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact6 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729089741, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged3 = composer.changed(constrainedLayoutReferenceComponent1) | composer.changed(constrainedLayoutReferenceComponent6);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$4$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent6);
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact5, iJumpstartPoiSelectViewModel3, pointOfImpact6, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope.constrainAs(companion4, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue4), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f)), composer, 6);
            PointOfImpact pointOfImpact7 = PointOfImpact.POI10;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel4 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact8 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion5 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729105279, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged4 = composer.changed(constrainedLayoutReferenceComponent3) | composer.changed(constrainedLayoutReferenceComponent7);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$5$1(constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent7);
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact7, iJumpstartPoiSelectViewModel4, pointOfImpact8, constraintLayoutScope.constrainAs(companion5, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue5), composer, 6);
            PointOfImpact pointOfImpact9 = PointOfImpact.POI2;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel5 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact10 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion6 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729118718, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged5 = composer.changed(constrainedLayoutReferenceComponent4) | composer.changed(constrainedLayoutReferenceComponent8);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$6$1(constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent8);
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact9, iJumpstartPoiSelectViewModel5, pointOfImpact10, constraintLayoutScope.constrainAs(companion6, constrainedLayoutReferenceComponent6, (Function1) objRememberedValue6), composer, 6);
            PointOfImpact pointOfImpact11 = PointOfImpact.POI9;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel6 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact12 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion7 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729131935, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged6 = composer.changed(constrainedLayoutReferenceComponent5) | composer.changed(constrainedLayoutReferenceComponent9);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$7$1(constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent9);
                composer.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact11, iJumpstartPoiSelectViewModel6, pointOfImpact12, constraintLayoutScope.constrainAs(companion7, constrainedLayoutReferenceComponent7, (Function1) objRememberedValue7), composer, 6);
            PointOfImpact pointOfImpact13 = PointOfImpact.POI3;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel7 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact14 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion8 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729145246, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged7 = composer.changed(constrainedLayoutReferenceComponent6) | composer.changed(constrainedLayoutReferenceComponent10);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$8$1(constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent10);
                composer.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact13, iJumpstartPoiSelectViewModel7, pointOfImpact14, constraintLayoutScope.constrainAs(companion8, constrainedLayoutReferenceComponent8, (Function1) objRememberedValue8), composer, 6);
            PointOfImpact pointOfImpact15 = PointOfImpact.POI8;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel8 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact16 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion9 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729158685, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged8 = composer.changed(constrainedLayoutReferenceComponent7) | composer.changed(constrainedLayoutReferenceComponent11);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$9$1(constrainedLayoutReferenceComponent7, constrainedLayoutReferenceComponent11);
                composer.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact15, iJumpstartPoiSelectViewModel8, pointOfImpact16, constraintLayoutScope.constrainAs(companion9, constrainedLayoutReferenceComponent9, (Function1) objRememberedValue9), composer, 6);
            PointOfImpact pointOfImpact17 = PointOfImpact.POI4;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel9 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact18 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion10 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729172156, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged9 = composer.changed(constrainedLayoutReferenceComponent8) | composer.changed(constrainedLayoutReferenceComponent12);
            Object objRememberedValue10 = composer.rememberedValue();
            if (zChanged9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$10$1(constrainedLayoutReferenceComponent8, constrainedLayoutReferenceComponent12);
                composer.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact17, iJumpstartPoiSelectViewModel9, pointOfImpact18, constraintLayoutScope.constrainAs(companion10, constrainedLayoutReferenceComponent10, (Function1) objRememberedValue10), composer, 6);
            PointOfImpact pointOfImpact19 = PointOfImpact.POI7;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel10 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact20 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion11 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729185309, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged10 = composer.changed(constrainedLayoutReferenceComponent9) | composer.changed(constrainedLayoutReferenceComponent1);
            Object objRememberedValue11 = composer.rememberedValue();
            if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$11$1(constrainedLayoutReferenceComponent9, constrainedLayoutReferenceComponent1);
                composer.updateRememberedValue(objRememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact19, iJumpstartPoiSelectViewModel10, pointOfImpact20, constraintLayoutScope.constrainAs(companion11, constrainedLayoutReferenceComponent11, (Function1) objRememberedValue11), composer, 6);
            PointOfImpact pointOfImpact21 = PointOfImpact.POI5;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel11 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact22 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion12 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729198559, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged11 = composer.changed(constrainedLayoutReferenceComponent10) | composer.changed(constrainedLayoutReferenceComponent1);
            Object objRememberedValue12 = composer.rememberedValue();
            if (zChanged11 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$12$1(constrainedLayoutReferenceComponent10, constrainedLayoutReferenceComponent1);
                composer.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact21, iJumpstartPoiSelectViewModel11, pointOfImpact22, constraintLayoutScope.constrainAs(companion12, constrainedLayoutReferenceComponent12, (Function1) objRememberedValue12), composer, 6);
            PointOfImpact pointOfImpact23 = PointOfImpact.POI6;
            IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel12 = this.$viewModel$inlined;
            PointOfImpact pointOfImpact24 = this.$currentlySelectedPoi$inlined;
            Modifier.Companion companion13 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 729212109, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            boolean zChanged12 = composer.changed(constrainedLayoutReferenceComponent1);
            Object objRememberedValue13 = composer.rememberedValue();
            if (zChanged12 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = (Function1) new JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$13$1(constrainedLayoutReferenceComponent1);
                composer.updateRememberedValue(objRememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartPoiSelectViewKt.PoiButton(pointOfImpact23, iJumpstartPoiSelectViewModel12, pointOfImpact24, PaddingKt.m2047paddingqDBjuR0(constraintLayoutScope.constrainAs(companion13, constrainedLayoutReferenceComponent13, (Function1) objRememberedValue13), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(8.0f), Dp.m9424constructorimpl(0.0f), Dp.m9424constructorimpl(0.0f)), composer, 6);
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
            final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
            final MutableState mutableState = this.$start;
            final MutableState mutableState2 = this.$end;
            final Channel channel = this.$channel;
            Object objRememberedValue14 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt$JumpstartPoiSelectView$lambda$1$$inlined$ConstraintLayout$1.1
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
                composer.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.SideEffect((Function0) objRememberedValue14, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }
}
