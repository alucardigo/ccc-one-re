package com.cccis.cccone.views.workFile.areas.vehicleOption.views;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTabBarViewModel;
import com.cccis.cccone.app.ui.compose.component.CCCTabViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOptionsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class VehicleOptionsViewKt$VehicleOptionsView$1$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ WorkfileVehicleOptionsViewModel $vm;

    VehicleOptionsViewKt$VehicleOptionsView$1$4(WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel) {
        this.$vm = workfileVehicleOptionsViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2887L87,72@2849L125:VehicleOptionsView.kt#93ztsb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-373932612, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsView.<anonymous>.<anonymous> (VehicleOptionsView.kt:72)");
        }
        CCCTabBarViewModel optionsBarViewModel = this.$vm.getOptionsBarViewModel();
        ComposerKt.sourceInformationMarkerStart(composer, 1428014611, "CC(remember):VehicleOptionsView.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(this.$vm);
        final WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel = this.$vm;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function1) new Function1<CCCTabViewModel, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsViewKt$VehicleOptionsView$1$4$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CCCTabViewModel cCCTabViewModel) {
                    invoke2(cCCTabViewModel);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CCCTabViewModel selectedTabVM) {
                    Intrinsics.checkNotNullParameter(selectedTabVM, "selectedTabVM");
                    workfileVehicleOptionsViewModel.onTabChanged(selectedTabVM);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CCCTabBarViewKt.m10668CCCTabBarView_UMDTes(optionsBarViewModel, null, 0L, 0L, 0.0f, (Function1) objRememberedValue, composer, 0, 30);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
