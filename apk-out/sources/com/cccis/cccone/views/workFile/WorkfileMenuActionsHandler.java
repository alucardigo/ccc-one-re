package com.cccis.cccone.views.workFile;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteDto;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.rfmobilex.tlvaluation.analytics.TLValuationAnalyticsEvent;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.repairMethods.RepairMethodsActivityKt;
import com.cccis.cccone.views.repairMethods.RepairMethodsValidator;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.cccone.views.vinScan.VinScannerActivity;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivityKt;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromWorkFileMenuCamera;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromWorkFileMenuLibrary;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskButtonSelected;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkerTaskDto;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkerTaskDtoKt;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivityKt;
import com.cccis.cccone.views.workFile.areas.totalLoss.navigation.PredictTotalLossFromMenu;
import com.cccis.cccone.views.workFile.events.NewNoteCreated;
import com.cccis.cccone.views.workFile.events.NewTaskCreated;
import com.cccis.cccone.views.workFile.menu.addPhoto.MenuPhotoCaptureViewController;
import com.cccis.cccone.views.workFile.photoCapture.CameraMode;
import com.cccis.cccone.views.workFile.photoCapture.CameraType;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContextOrigin;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.IController;
import com.cccis.framework.ui.android.UINavigator;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: WorkfileMenuActionsHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B7\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010D\u001a\u00020EH\u0016J\u0012\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\b\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020IH\u0016J\u0010\u0010L\u001a\u00020I2\u0006\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u00020IH\u0016J\b\u0010P\u001a\u00020IH\u0016J\u0010\u0010Q\u001a\u00020I2\u0006\u0010M\u001a\u00020NH\u0002J\b\u0010R\u001a\u00020IH\u0016J\b\u0010S\u001a\u00020IH\u0016J\b\u0010T\u001a\u00020IH\u0016J\b\u0010U\u001a\u00020IH\u0016J\b\u0010V\u001a\u00020IH\u0016J\b\u0010W\u001a\u00020IH\u0016J\u001a\u0010X\u001a\u00020I2\u0006\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u001a\u0010]\u001a\u00020I2\u0006\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u0010\u0010^\u001a\u00020I2\u0006\u0010_\u001a\u00020`H\u0002J\b\u0010a\u001a\u00020IH\u0016J\b\u0010c\u001a\u00020EH\u0016J\b\u0010d\u001a\u00020IH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010>\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u000e\u0010K\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileMenuActionsHandler;", "Lcom/cccis/framework/ui/android/IController;", "Lcom/cccis/cccone/views/workFile/IWorkfileActionsHandler;", "Lcom/cccis/cccone/views/workFile/IWorkfileActionsResultHandler;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "Lorg/koin/core/component/KoinComponent;", "activity", "Landroid/app/Activity;", "menuController", "Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;", "dataProvider", "Lcom/cccis/cccone/views/workFile/IMenuDataProvider;", "menuPhotoCaptureViewController", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/MenuPhotoCaptureViewController;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;Lcom/cccis/cccone/views/workFile/IMenuDataProvider;Lcom/cccis/cccone/views/workFile/menu/addPhoto/MenuPhotoCaptureViewController;Lcom/cccis/framework/core/android/security/IPermissionManager;Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "getReferenceDataService", "()Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "setReferenceDataService", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkfileViewModel", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "execute", "", "savedInstanceState", "Landroid/os/Bundle;", "addNoteFromButton", "", "addNoteFromMenu", "createNoteActivityStarted", "startNoteCreate", "originText", "", "addTaskFromButton", "addTaskFromMenu", "startNewTaskActivity", "addPhotoFromCameraFromMenu", "addPhotoFromLibraryFromMenu", "addVinFromMenu", "displayRepairMethodsFromMenu", "predictTotalLossFromMenu", "requestValuationFromMenu", "handleNewTaskCreated", "resultCode", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "handleNewNoteCreated", "postNoteCreated", "note", "Lcom/cccis/cccone/domainobjects/Note;", "resetActivityStartedGuard", "disposed", "isDisposed", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuActionsHandler implements IController, IWorkfileActionsHandler, IWorkfileActionsResultHandler, IDisposable, KoinComponent {
    public static final int $stable = 8;
    private final Activity activity;

    @Inject
    public IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public IClientFeatureService clientFeatureService;
    private boolean createNoteActivityStarted;
    private final IMenuDataProvider dataProvider;
    private boolean disposed;

    @Inject
    public Bus eventBus;
    private final IWorkfileMenuController menuController;
    private final MenuPhotoCaptureViewController menuPhotoCaptureViewController;
    private final IPermissionManager permissionManager;

    @Inject
    public ReferenceDataService referenceDataService;

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public IWorkfileBusinessLogic workfileBusinessLogic;

    @Inject
    public WorkfileViewModel workfileViewModel;

    public WorkfileMenuActionsHandler(Activity activity, IWorkfileMenuController menuController, IMenuDataProvider dataProvider, MenuPhotoCaptureViewController menuPhotoCaptureViewController, IPermissionManager permissionManager, ApplicationDialog appDialog) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(menuController, "menuController");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(menuPhotoCaptureViewController, "menuPhotoCaptureViewController");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        this.activity = activity;
        this.menuController = menuController;
        this.dataProvider = dataProvider;
        this.menuPhotoCaptureViewController = menuPhotoCaptureViewController;
        this.permissionManager = permissionManager;
        this.appDialog = appDialog;
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    public final UINavigator getUiNavigator() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
    }

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
    }

    public final ReferenceDataService getReferenceDataService() {
        ReferenceDataService referenceDataService = this.referenceDataService;
        if (referenceDataService != null) {
            return referenceDataService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("referenceDataService");
        return null;
    }

    public final void setReferenceDataService(ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(referenceDataService, "<set-?>");
        this.referenceDataService = referenceDataService;
    }

    public final WorkfileViewModel getWorkfileViewModel() {
        WorkfileViewModel workfileViewModel = this.workfileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        return null;
    }

    public final void setWorkfileViewModel(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workfileViewModel = workfileViewModel;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final IWorkfileBusinessLogic getWorkfileBusinessLogic() {
        IWorkfileBusinessLogic iWorkfileBusinessLogic = this.workfileBusinessLogic;
        if (iWorkfileBusinessLogic != null) {
            return iWorkfileBusinessLogic;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
        return null;
    }

    public final void setWorkfileBusinessLogic(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(iWorkfileBusinessLogic, "<set-?>");
        this.workfileBusinessLogic = iWorkfileBusinessLogic;
    }

    @Override // com.cccis.framework.ui.android.IController
    public boolean execute() {
        return execute(null);
    }

    @Override // com.cccis.framework.ui.android.IController
    public boolean execute(Bundle savedInstanceState) {
        getEventBus().register(this);
        return true;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addNoteFromButton() {
        startNoteCreate("Add Note Button");
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addNoteFromMenu() {
        startNoteCreate(this.dataProvider.getCurrentTabTitle());
        getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_ADD_NOTE_SELECTED, this.dataProvider.getCurrentTabAnalyticsLabel());
    }

    private final void startNoteCreate(String originText) {
        if (this.createNoteActivityStarted) {
            return;
        }
        this.menuController.requestHandleActivityResult();
        this.createNoteActivityStarted = true;
        CreateNoteActivityKt.startNewNoteActivity(this.activity, this.dataProvider.getWorkfileId(), originText);
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addTaskFromButton() {
        startNewTaskActivity(this.dataProvider.getCurrentTabTitle());
        getAnalyticsService().mo11315track(TaskButtonSelected.INSTANCE);
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addTaskFromMenu() {
        startNewTaskActivity(this.dataProvider.getCurrentTabTitle());
        getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_ADD_TASK_SELECTED, this.dataProvider.getCurrentTabAnalyticsLabel());
    }

    private final void startNewTaskActivity(String originText) {
        this.menuController.requestHandleActivityResult();
        WorkfileTaskDetailActivityKt.startNewTaskActivity(this.activity, this.dataProvider.getWorkfileId(), this.dataProvider.getSelectedRepairFacilityId(), originText, this.dataProvider.isUserTechnician(), this.dataProvider.getServiceWriterWorkerID());
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addPhotoFromCameraFromMenu() {
        CameraType cameraType;
        if (this.permissionManager.isNeverAskAgainPermission("android.permission.CAMERA", this.activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        WorkfileTabItemIdentifier currentTabId = this.dataProvider.getCurrentTabId();
        if (FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService())) {
            cameraType = CameraType.FusionAI;
        } else {
            cameraType = CameraType.Normal;
        }
        CameraType cameraType2 = cameraType;
        if (this.menuPhotoCaptureViewController.addPhotoFromCameraFromMenu(new WorkfilePhotoCaptureContext(null, null, null, cameraType2, CameraMode.AI, false, true, true, false, null, null, null, currentTabId.analyticsLabel() + " Tab", WorkfilePhotoCaptureContextOrigin.Menu, false, false, false, 118567, null))) {
            getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_ADD_CAMERA_PHOTO_SELECTED, currentTabId.analyticsLabel());
            getAnalyticsService().mo11316track(LaunchedFromWorkFileMenuCamera.INSTANCE);
            this.menuController.requestHandleActivityResult();
        }
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addPhotoFromLibraryFromMenu() {
        WorkfileTabItemIdentifier currentTabId = this.dataProvider.getCurrentTabId();
        if (this.menuPhotoCaptureViewController.addPhotoFromLibraryFromMenu(new WorkfilePhotoCaptureContext(PhotoCaptureSource.Library, null, null, null, null, false, false, false, false, null, null, null, currentTabId.analyticsLabel() + " Tab", WorkfilePhotoCaptureContextOrigin.Menu, false, false, false, 118782, null))) {
            getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_ADD_LIBRARY_PHOTO_SELECTED, currentTabId.analyticsLabel());
            getAnalyticsService().mo11316track(LaunchedFromWorkFileMenuLibrary.INSTANCE);
            this.menuController.requestHandleActivityResult();
        }
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void addVinFromMenu() {
        getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_ADD_VIN_FROM_MENU_SELECTED, null);
        UINavigator subsequentTransitions = getUiNavigator().setNextUI(VinScannerActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_bottom).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom);
        Bundle bundle = new Bundle();
        bundle.putInt(VinScannerActivity.modeKey, VinScannerMode.AddVehicle.ordinal());
        bundle.putInt(VinScannerActivity.sourceKey, AddVinToWorkfileSource.WorkfileMenu.ordinal());
        bundle.putLong(VinScannerActivity.wfIdToUpdateKey, this.dataProvider.getWorkfileId());
        subsequentTransitions.showNextUI(bundle);
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void displayRepairMethodsFromMenu() {
        getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_REPAIR_METHODS_FROM_MENU_SELECTED, null);
        if (new RepairMethodsValidator(getReferenceDataService(), this.appDialog).validate(this.dataProvider.getWorkFile().vehicleInfo)) {
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_START, "Workfile");
            Tracer.traceInfo("launch RepairMethods from " + WorkfileMenuActionsHandler.class.getName(), new Object[0]);
            Activity activity = this.activity;
            String cccRefID = this.dataProvider.getWorkFile().vehicleInfo.cccRefID;
            Intrinsics.checkNotNullExpressionValue(cccRefID, "cccRefID");
            String vin = this.dataProvider.getWorkFile().vehicleInfo.vin;
            Intrinsics.checkNotNullExpressionValue(vin, "vin");
            Integer num = this.dataProvider.getWorkFile().vehicleInfo.year;
            int iIntValue = num != null ? num.intValue() : 0;
            String makeCode = this.dataProvider.getWorkFile().vehicleInfo.makeCode;
            Intrinsics.checkNotNullExpressionValue(makeCode, "makeCode");
            RepairMethodsActivityKt.startRepairMethodsActivity(activity, cccRefID, vin, iIntValue, makeCode, this.dataProvider.getWorkFile().vehicleInfo.modelName, this.dataProvider.getWorkFile().vehicleInfo.engineName, Long.valueOf(this.dataProvider.getWorkfileId()), (128 & 128) != 0 ? null : null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void predictTotalLossFromMenu() {
        Tracer.traceInfo("predict TotalLoss from " + WorkfileMenuActionsHandler.class.getName(), new Object[0]);
        getEventBus().post(new PredictTotalLossFromMenu(null, 1, null));
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsHandler
    public void requestValuationFromMenu() {
        LoadingViewController loadingViewControllerCreate = LoadingViewController.INSTANCE.create(this.activity, "Please wait...");
        try {
            LoadingViewController loadingViewController = loadingViewControllerCreate;
            loadingViewController.show();
            getAnalyticsService().mo11317trackEvent("Workfile", TLValuationAnalyticsEvent.LAUNCH.getAction(), null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new WorkfileMenuActionsHandler$requestValuationFromMenu$1$1(this, loadingViewController, null), 3, null);
        } finally {
            loadingViewControllerCreate.dispose();
        }
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsResultHandler
    public void handleNewTaskCreated(int resultCode, Intent data) {
        if (resultCode != -1 || data == null) {
            return;
        }
        Parcelable parcelableExtra = data.getParcelableExtra(WorkfileTaskDetailActivityKt.TASK_RESULT_KEY);
        Intrinsics.checkNotNull(parcelableExtra);
        getEventBus().post(new NewTaskCreated(WorkerTaskDtoKt.toDomainObject((WorkerTaskDto) parcelableExtra)));
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsResultHandler
    public void handleNewNoteCreated(int resultCode, Intent data) {
        if (resultCode != -1 || data == null) {
            return;
        }
        Parcelable parcelableExtra = data.getParcelableExtra(CreateNoteActivityKt.NOTE_RESULT_KEY);
        Intrinsics.checkNotNull(parcelableExtra);
        postNoteCreated(((NoteDto) parcelableExtra).toDomainObject());
    }

    private final void postNoteCreated(Note note) {
        getEventBus().post(new NewNoteCreated(note));
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileActionsResultHandler
    public void resetActivityStartedGuard() {
        this.createNoteActivityStarted = false;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getDisposed() {
        return this.disposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        getEventBus().unregister(this);
    }
}
