package com.cccis.cccone.views.workFile.areas.vehicleOption.views;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ Context $context$inlined;
    final /* synthetic */ CoroutineScope $coroutineScope$inlined;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ State $isReportAvailable$delegate$inlined;
    final /* synthetic */ LoadingViewController $loadingDialog$inlined;
    final /* synthetic */ Function2 $onError$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;
    final /* synthetic */ WorkfileVehicleOptionsViewModel $vm$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, CoroutineScope coroutineScope, LoadingViewController loadingViewController, WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, Context context, Function2 function2, State state) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$coroutineScope$inlined = coroutineScope;
        this.$loadingDialog$inlined = loadingViewController;
        this.$vm$inlined = workfileVehicleOptionsViewModel;
        this.$context$inlined = context;
        this.$onError$inlined = function2;
        this.$isReportAvailable$delegate$inlined = state;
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
            composer.startReplaceGroup(-1842161158);
            ComposerKt.sourceInformation(composer, "C108@4759L221,106@4626L355:VehicleOptionsExpandableListView.kt#93ztsb");
            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constraintLayoutScope.createRefs().component1();
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1583441559, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
            VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1 vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue = composer.rememberedValue();
            if (vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue = VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1.INSTANCE;
                composer.updateRememberedValue(vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            VehicleOptionsSelectVehicleViewKt.VehicleOptionsNoOptionsView(false, constraintLayoutScope.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue), composer, 6, 0);
            if (VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$3(this.$isReportAvailable$delegate$inlined)) {
                composer.startReplaceGroup(-1841737358);
                ComposerKt.sourceInformation(composer, "124@5379L1453,116@5044L1788");
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(12.0f), 0.0f, 8, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1583420487, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(this.$coroutineScope$inlined) | composer.changedInstance(this.$loadingDialog$inlined) | composer.changedInstance(this.$vm$inlined) | composer.changedInstance(this.$context$inlined) | composer.changed(this.$onError$inlined);
                VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1 vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue = new VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1(this.$coroutineScope$inlined, this.$loadingDialog$inlined, this.$vm$inlined, this.$context$inlined, this.$onError$inlined);
                    composer.updateRememberedValue(vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VehicleOptionsExpandableListViewKt.VehicleReportButton(modifierM2048paddingqDBjuR0$default, (Function0) vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue, composer, 0, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1839980650);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
            final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
            final MutableState mutableState = this.$start;
            final MutableState mutableState2 = this.$end;
            final Channel channel = this.$channel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$1.1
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
        composer.skipToGroupEnd();
    }
}
