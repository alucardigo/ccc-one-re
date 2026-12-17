package com.cccis.cccone.views.workFile.common;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.businessLogic.WorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatApi;
import com.cccis.cccone.services.estimating.EstimatingService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.totalLoss.ITotalLossService;
import com.cccis.cccone.services.vehicleOption.VehicleOptionsService;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.WorkFileRestApi;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.WorkfileController;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoprocessor.PhotoProcessorImpl;
import com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileCommonModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileCommonModule;", "", "bindPhotoProcessor", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "impl", "Lcom/cccis/cccone/views/workFile/photoprocessor/PhotoProcessorImpl;", "bindPhotoUploader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "Lcom/cccis/cccone/views/workFile/photouploader/PhotoUploaderImpl;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface WorkfileCommonModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Binds
    IPhotoProcessor bindPhotoProcessor(PhotoProcessorImpl impl);

    @Binds
    IPhotoUploader bindPhotoUploader(PhotoUploaderImpl impl);

    /* JADX INFO: compiled from: WorkfileCommonModule.kt */
    @Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007Jö\u0001\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u0010\f\u001a\u00020\r2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0007J \u0010F\u001a\u00020\r2\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020H2\u0006\u0010,\u001a\u00020-H\u0007J@\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020-2\u0006\u0010L\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00106\u001a\u0002072\u0006\u0010*\u001a\u00020+H\u0007JP\u0010M\u001a\u00020)2\u0006\u0010L\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00106\u001a\u0002072\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020H2\u0006\u0010,\u001a\u00020-2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020QH\u0007JP\u0010R\u001a\u00020S2\u0006\u0010<\u001a\u00020=2\u0006\u00100\u001a\u0002012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010T\u001a\u00020U2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0007J \u0010Z\u001a\u00020\u00182\u0006\u0010K\u001a\u00020-2\u0006\u0010[\u001a\u00020\\2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J8\u0010]\u001a\u00020A2\u0006\u0010K\u001a\u00020-2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020Y2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¨\u0006a"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileCommonModule$Companion;", "", "<init>", "()V", "provideWorkfileController", "Lcom/cccis/cccone/views/workFile/WorkfileController;", "eventBus", "Lcom/squareup/otto/Bus;", "context", "Landroid/content/Context;", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "provideWorkFileViewModel", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "tasksService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "quickChatApi", "Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;", "workFileRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "applicationDialog", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "vehicleTabViewModelFactory", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel$Factory;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workFileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "gson", "Lcom/google/gson/Gson;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "eaaSSessionAlertViewController", "Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "vehicleOptionsService", "Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "totalLossService", "Lcom/cccis/cccone/services/totalLoss/ITotalLossService;", "provideWorkfileBusinessLogic", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "providePhotosTabViewModelFactory", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel$Factory;", "workfile", "resources", "provideVehicleTabViewModelFactory", "usStates", "Lcom/cccis/framework/core/common/domainObjects/StatesList;", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "providePhotosManager", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "eaasSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "provideTasksService", "factory", "Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "provideEstimatingService", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ViewScope
        public final WorkfileController provideWorkfileController(Bus eventBus, @ForActivity Context context, WorkfileViewModel viewModel, IWorkfileBusinessLogic workfileBusinessLogic, ApplicationDialog appDialog, IAnalyticsService analyticsService, WorkfileLockPromptProvider workfileLockPromptProvider) {
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
            Intrinsics.checkNotNullParameter(appDialog, "appDialog");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            return new WorkfileController(context, viewModel, workfileBusinessLogic, eventBus, appDialog, analyticsService, workfileLockPromptProvider);
        }

        @Provides
        @ViewScope
        public final WorkfileViewModel provideWorkFileViewModel(ReferenceDataService referenceDataService, ITasksService tasksService, CxpQuickChatApi quickChatApi, WorkFileRestApi workFileRestApi, ApplicationDialog applicationDialog, AppViewModel appViewModel, UserSettingsService userSettingsService, AuthorizationService authorizationService, Bus eventBus, ResourceResolver resolver, ITimeFormatProvider timeFormatter, WorkfileVehicleTabViewModel.Factory vehicleTabViewModelFactory, IWorkfileRepository workfileRepository, @ForActivity Context context, WorkFile workFile, IWorkfileService workFileService, NetworkConnectivityService networkConnectivityService, Gson gson, IAnalyticsService analyticsService, IEnvironmentSettingsService environmentSettingsService, IClientFeatureService clientFeatureService, IWorkfileBusinessLogic workfileBusinessLogic, EaaSSessionAlertViewController eaaSSessionAlertViewController, VehicleOptionsService vehicleOptionsService, AttachmentService attachmentService, FileSystemCache<?> fileSystemCache, IEstimatingService estimatingService, BuildSheetUtil buildSheetUtil, ITotalLossService totalLossService) {
            Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
            Intrinsics.checkNotNullParameter(tasksService, "tasksService");
            Intrinsics.checkNotNullParameter(quickChatApi, "quickChatApi");
            Intrinsics.checkNotNullParameter(workFileRestApi, "workFileRestApi");
            Intrinsics.checkNotNullParameter(applicationDialog, "applicationDialog");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            Intrinsics.checkNotNullParameter(timeFormatter, "timeFormatter");
            Intrinsics.checkNotNullParameter(vehicleTabViewModelFactory, "vehicleTabViewModelFactory");
            Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(workFile, "workFile");
            Intrinsics.checkNotNullParameter(workFileService, "workFileService");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
            Intrinsics.checkNotNullParameter(eaaSSessionAlertViewController, "eaaSSessionAlertViewController");
            Intrinsics.checkNotNullParameter(vehicleOptionsService, "vehicleOptionsService");
            Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
            Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
            Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            Intrinsics.checkNotNullParameter(totalLossService, "totalLossService");
            return new WorkfileViewModel(workFile, referenceDataService, tasksService, quickChatApi, workFileService, workFileRestApi, applicationDialog, appViewModel, context, vehicleTabViewModelFactory, userSettingsService, authorizationService, workfileRepository, workfileBusinessLogic, eventBus, analyticsService, environmentSettingsService, networkConnectivityService, clientFeatureService, gson, resolver, timeFormatter, eaaSSessionAlertViewController, vehicleOptionsService, attachmentService, fileSystemCache, estimatingService, buildSheetUtil, totalLossService);
        }

        @Provides
        @ViewScope
        public final IWorkfileBusinessLogic provideWorkfileBusinessLogic(IWorkfileRepository workfileRepository, AppCompatActivity activity, WorkFile workFile) {
            Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(workFile, "workFile");
            WorkfileBusinessLogic workfileBusinessLogic = new WorkfileBusinessLogic(workFile, workfileRepository);
            workfileBusinessLogic.installDefaultObserver(activity);
            return workfileBusinessLogic;
        }

        @Provides
        @ViewScope
        public final WorkfilePhotosTabViewModel.Factory providePhotosTabViewModelFactory(WorkFile workfile, ResourceResolver resources, AppViewModel appViewModel, UserSettingsService userSettingsService, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, IWorkfileRepository workfileRepository) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
            return new WorkfilePhotosTabViewModel.Factory(!appViewModel.isUserTechnician(), workfile.isCarwiseEnabled, workfile.isCommunicating, resources, appViewModel, userSettingsService, analyticsService, clientFeatureService, workfileRepository);
        }

        @Provides
        @ViewScope
        public final WorkfileVehicleTabViewModel.Factory provideVehicleTabViewModelFactory(ResourceResolver resources, AppViewModel appViewModel, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, IWorkfileRepository workfileRepository, AppCompatActivity activity, WorkFile workFile, StatesList usStates, ClaimOfficeImpactPointRepository claimOfficeImpactPoints) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(workFile, "workFile");
            Intrinsics.checkNotNullParameter(usStates, "usStates");
            Intrinsics.checkNotNullParameter(claimOfficeImpactPoints, "claimOfficeImpactPoints");
            return new WorkfileVehicleTabViewModel.Factory(usStates, !appViewModel.isUserTechnician(), workFile, resources, appViewModel, workfileRepository, analyticsService, clientFeatureService, claimOfficeImpactPoints, activity, null, 1024, null);
        }

        @Provides
        @ViewScope
        public final IWorkfilePhotoManager providePhotosManager(AttachmentService attachmentService, NetworkConnectivityService networkConnectivityService, Bus eventBus, IWorkfileBusinessLogic workfileBusinessLogic, Dispatcher dispatcher, ApplicationDialog appDialog, AppViewModel appViewModel, Lifecycle lifecycle, EstimatingSessionManager eaasSessionManager) {
            Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(appDialog, "appDialog");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(eaasSessionManager, "eaasSessionManager");
            return new WorkfilePhotosController(attachmentService, networkConnectivityService, eventBus, workfileBusinessLogic, dispatcher, lifecycle, JobKt__JobKt.Job$default((Job) null, 1, (Object) null), appDialog, appViewModel.isUserTechnician(), eaasSessionManager);
        }

        @Provides
        @ViewScope
        public final ITasksService provideTasksService(WorkFile workfile, ITasksServiceFactory factory, AppViewModel appViewModel) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Long id = workfile.id;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            long jLongValue = id.longValue();
            RepairFacility selectedRepairFacility = appViewModel.getSelectedRepairFacility();
            Intrinsics.checkNotNull(selectedRepairFacility);
            return factory.create(jLongValue, selectedRepairFacility.id);
        }

        @Provides
        @ViewScope
        public final IEstimatingService provideEstimatingService(WorkFile workfile, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, AppViewModel appViewModel, WorkfileLockPromptProvider workfileLockPromptProvider) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            return new EstimatingService(workfile, appViewModel, estimatingApiProvider, analyticsService, estimatingSessionManager, workfileLockPromptProvider);
        }
    }
}
