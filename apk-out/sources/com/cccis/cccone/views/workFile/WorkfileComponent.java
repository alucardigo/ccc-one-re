package com.cccis.cccone.views.workFile;

import androidx.appcompat.app.AppCompatActivity;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.vinScan.VinScanModule;
import com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuActionsHandler;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.ChecklistSummaryViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureController;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemsListModel;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController;
import com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController;
import com.cccis.cccone.views.workFile.areas.parts.PartsViewController;
import com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewController;
import com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController;
import com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule;
import com.cccis.cccone.views.workFile.menu.addPhoto.MenuPhotoCaptureViewController;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WorkfileComponent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Subcomponent(modules = {WorkfileModule.class, WorkfileCommonModule.class, VinScanModule.class})
@ViewScope
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002$%J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\rH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0010H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0011H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0012H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0013H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0014H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0015H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0016H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0017H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0018H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0019H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001aH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001cH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001dH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001eH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\"H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010 \u001a\u00020#H&¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "vc", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "vm", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "Lcom/cccis/cccone/views/workFile/areas/overview/WorkfileOverviewViewController;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/WorkfileVehicleViewController;", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/WorkfileVehicleOptionViewController;", "Lcom/cccis/cccone/views/workFile/areas/photos/WorkfilePhotosTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewController;", "Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewController;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewController;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/WorkfileTasksTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewController;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryViewController;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureController;", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemsListModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterModel;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerLauncher;", "Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotosController;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "Lcom/cccis/cccone/views/workFile/WorkfileMenuActionsHandler;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/ChecklistMenuActionsHandler;", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/MenuPhotoCaptureViewController;", "act", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpstartActivity;", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossActivity;", "Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/TLValuationRequestActivity;", "Factory", "Graph", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkfileComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Graph, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: WorkfileComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/workFile/WorkfileComponent;", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "parentJob", "Lkotlinx/coroutines/Job;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        WorkfileComponent create(@BindsInstance WorkFile workFile, @BindsInstance AppCompatActivity activity, @BindsInstance Job parentJob);
    }

    void inject(PhotoCaptureController vc);

    void inject(WorkfileMenuActionsHandler vc);

    void inject(WorkfileMenuViewController vc);

    void inject(WorkfileViewController vc);

    void inject(ChecklistMenuActionsHandler vc);

    void inject(WorkfileChecklistTabViewController vc);

    void inject(ChecklistFilterModel vc);

    void inject(ChecklistSummaryViewController vc);

    void inject(ChecklistPhotoCaptureController vc);

    void inject(ChecklistSopItemsListModel vc);

    void inject(EstimateViewController vc);

    void inject(JumpstartActivity act);

    void inject(WorkfileNotesTabViewController vc);

    void inject(WorkfileOverviewViewController vc);

    void inject(PartsViewController vc);

    void inject(WorkfilePhotosTabViewController vc);

    void inject(WorkFileRepairPlanViewController vc);

    void inject(WorkfileTasksTabViewController vc);

    void inject(TLValuationRequestActivity act);

    void inject(TotalLossActivity act);

    void inject(WorkfileVehicleViewController vc);

    void inject(WorkfileVehicleOptionViewController vc);

    void inject(WorkOrdersViewController vc);

    void inject(MenuPhotoCaptureViewController vc);

    void inject(WorkfilePhotosController vc);

    void inject(WorkfilePhotoCaptureController vc);

    void inject(PhotoViewerLauncher vc);

    void inject(WorkfileViewModel vm);

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileComponent$Graph, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkfileComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileComponent$Graph;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/workFile/WorkfileComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, WorkfileComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof WorkfileViewController) {
                component.inject((WorkfileViewController) instance);
                return;
            }
            if (instance instanceof WorkfileViewModel) {
                component.inject((WorkfileViewModel) instance);
                return;
            }
            if (instance instanceof WorkfileOverviewViewController) {
                component.inject((WorkfileOverviewViewController) instance);
                return;
            }
            if (instance instanceof WorkfileVehicleViewController) {
                component.inject((WorkfileVehicleViewController) instance);
                return;
            }
            if (instance instanceof WorkfileVehicleOptionViewController) {
                component.inject((WorkfileVehicleOptionViewController) instance);
                return;
            }
            if (instance instanceof WorkfilePhotosTabViewController) {
                component.inject((WorkfilePhotosTabViewController) instance);
                return;
            }
            if (instance instanceof PartsViewController) {
                component.inject((PartsViewController) instance);
                return;
            }
            if (instance instanceof EstimateViewController) {
                component.inject((EstimateViewController) instance);
                return;
            }
            if (instance instanceof WorkOrdersViewController) {
                component.inject((WorkOrdersViewController) instance);
                return;
            }
            if (instance instanceof WorkfileTasksTabViewController) {
                component.inject((WorkfileTasksTabViewController) instance);
                return;
            }
            if (instance instanceof WorkfileNotesTabViewController) {
                component.inject((WorkfileNotesTabViewController) instance);
                return;
            }
            if (instance instanceof WorkFileRepairPlanViewController) {
                component.inject((WorkFileRepairPlanViewController) instance);
                return;
            }
            if (instance instanceof WorkfileChecklistTabViewController) {
                component.inject((WorkfileChecklistTabViewController) instance);
                return;
            }
            if (instance instanceof ChecklistSummaryViewController) {
                component.inject((ChecklistSummaryViewController) instance);
                return;
            }
            if (instance instanceof ChecklistPhotoCaptureController) {
                component.inject((ChecklistPhotoCaptureController) instance);
                return;
            }
            if (instance instanceof PhotoCaptureController) {
                component.inject((PhotoCaptureController) instance);
                return;
            }
            if (instance instanceof ChecklistSopItemsListModel) {
                component.inject((ChecklistSopItemsListModel) instance);
                return;
            }
            if (instance instanceof ChecklistFilterModel) {
                component.inject((ChecklistFilterModel) instance);
                return;
            }
            if (instance instanceof PhotoViewerLauncher) {
                component.inject((PhotoViewerLauncher) instance);
                return;
            }
            if (instance instanceof WorkfilePhotosController) {
                component.inject((WorkfilePhotosController) instance);
                return;
            }
            if (instance instanceof WorkfilePhotoCaptureController) {
                component.inject((WorkfilePhotoCaptureController) instance);
                return;
            }
            if (instance instanceof WorkfileMenuViewController) {
                component.inject((WorkfileMenuViewController) instance);
                return;
            }
            if (instance instanceof WorkfileMenuActionsHandler) {
                component.inject((WorkfileMenuActionsHandler) instance);
                return;
            }
            if (instance instanceof ChecklistMenuActionsHandler) {
                component.inject((ChecklistMenuActionsHandler) instance);
                return;
            }
            if (instance instanceof MenuPhotoCaptureViewController) {
                component.inject((MenuPhotoCaptureViewController) instance);
                return;
            }
            if (instance instanceof JumpstartActivity) {
                component.inject((JumpstartActivity) instance);
                return;
            }
            if (instance instanceof TotalLossActivity) {
                component.inject((TotalLossActivity) instance);
            } else if (instance instanceof TLValuationRequestActivity) {
                component.inject((TLValuationRequestActivity) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
