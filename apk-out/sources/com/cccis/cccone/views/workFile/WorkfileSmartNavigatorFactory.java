package com.cccis.cccone.views.workFile;

import android.os.Bundle;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController;
import com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileSmartNavigator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileSmartNavigatorFactory;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/WorkfileSmartNavigator;", "workfileViewController", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "workfileVM", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "vehicleVC", "Lcom/cccis/cccone/views/workFile/areas/vehicle/WorkfileVehicleViewController;", "photosVC", "Lcom/cccis/cccone/views/workFile/areas/photos/WorkfilePhotosTabViewController;", "overviewVC", "Lcom/cccis/cccone/views/workFile/areas/overview/WorkfileOverviewViewController;", "workOrdersVC", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewController;", "savedInstanceState", "Landroid/os/Bundle;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSmartNavigatorFactory {
    public static final int $stable = 0;
    public static final WorkfileSmartNavigatorFactory INSTANCE = new WorkfileSmartNavigatorFactory();

    private WorkfileSmartNavigatorFactory() {
    }

    public final WorkfileSmartNavigator create(WorkfileViewController workfileViewController, WorkfileViewModel workfileVM, WorkfileVehicleViewController vehicleVC, WorkfilePhotosTabViewController photosVC, WorkfileOverviewViewController overviewVC, WorkOrdersViewController workOrdersVC, Bundle savedInstanceState, AuthorizationService authorizationService, CoroutineScope coroutineScope, IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(workfileViewController, "workfileViewController");
        Intrinsics.checkNotNullParameter(workfileVM, "workfileVM");
        Intrinsics.checkNotNullParameter(vehicleVC, "vehicleVC");
        Intrinsics.checkNotNullParameter(photosVC, "photosVC");
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        return new WorkfileSmartNavigator(authorizationService.hasFeatureCode(FeatureCodes.CCWRO), workfileVM.getIsTechnician(), !StringsKt.isBlank(workfileVM.getRepairOrderNumber()), workfileVM.getWorkfile().attachments.size() >= 10, workfileVM.getCanViewWorkOrders(), vehicleVC, photosVC, overviewVC, workOrdersVC, savedInstanceState, coroutineScope, workfileViewController, clientFeatureService);
    }
}
