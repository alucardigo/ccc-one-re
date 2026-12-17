package com.cccis.cccone.views.workFile.common.photoDetail;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileVehiclePhotoDetailViewFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"WorkfileVehiclePhotoDetailViewFactory", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileVehiclePhotoDetailViewFactoryKt {

    /* JADX INFO: compiled from: WorkfileVehiclePhotoDetailViewFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.Fuel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.LicensePlate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit WorkfileVehiclePhotoDetailViewFactory$lambda$0(PhotoDetailViewModel photoDetailViewModel, int i, Composer composer, int i2) {
        WorkfileVehiclePhotoDetailViewFactory(photoDetailViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WorkfileVehiclePhotoDetailViewFactory(final PhotoDetailViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(999136085);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfileVehiclePhotoDetailViewFactory)N(viewModel):WorkfileVehiclePhotoDetailViewFactory.kt#ak5mm4");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(999136085, i2, -1, "com.cccis.cccone.views.workFile.common.photoDetail.WorkfileVehiclePhotoDetailViewFactory (WorkfileVehiclePhotoDetailViewFactory.kt:7)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[viewModel.getModel().getValue().getPhoto().getClassification().ordinal()];
            if (i3 == 1) {
                composerStartRestartGroup.startReplaceGroup(-1902890893);
                ComposerKt.sourceInformation(composerStartRestartGroup, "9@462L30");
                FuelPhotoDetailViewKt.FuelPhotoDetailView(viewModel, null, composerStartRestartGroup, i2 & 14, 2);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i3 == 2) {
                composerStartRestartGroup.startReplaceGroup(-1902888197);
                ComposerKt.sourceInformation(composerStartRestartGroup, "10@546L38");
                LicensePlatePhotoDetailViewKt.LicensePlatePhotoDetailView(viewModel, null, composerStartRestartGroup, i2 & 14, 2);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i3 == 3) {
                composerStartRestartGroup.startReplaceGroup(-1902885385);
                ComposerKt.sourceInformation(composerStartRestartGroup, "11@634L34");
                OdometerPhotoDetailViewKt.OdometerPhotoDetailView(viewModel, null, composerStartRestartGroup, i2 & 14, 2);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1902883783);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfileVehiclePhotoDetailViewFactoryKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileVehiclePhotoDetailViewFactoryKt.WorkfileVehiclePhotoDetailViewFactory$lambda$0(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
