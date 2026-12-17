package com.cccis.cccone.app;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController;
import com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController_MembersInjector;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.camera.CameraFactory;
import com.cccis.cccone.app.camera.RFCameraActivity;
import com.cccis.cccone.app.camera.RFCameraActivity_MembersInjector;
import com.cccis.cccone.app.camera.RFCameraFragment;
import com.cccis.cccone.app.camera.RFCameraFragment_MembersInjector;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity_MembersInjector;
import com.cccis.cccone.app.core.GlideImageLoader;
import com.cccis.cccone.app.core.GlideImageLoader_Factory;
import com.cccis.cccone.app.error.CCCErrorReportingTree_Factory;
import com.cccis.cccone.app.error.FirebaseErrorReportingTree;
import com.cccis.cccone.app.error.FirebaseErrorReportingTree_Factory;
import com.cccis.cccone.app.imaging.BitmapProviderFactoryImpl;
import com.cccis.cccone.app.imaging.BitmapProviderFactoryImpl_Factory;
import com.cccis.cccone.app.imaging.ImagingModule_Companion_ProvideAttachmentRestApiFactory;
import com.cccis.cccone.app.imaging.ImagingModule_Companion_ProvideAttachmentUploadRestApiFactory;
import com.cccis.cccone.app.imaging.ImagingModule_Companion_ProvideRetrofitFactory;
import com.cccis.cccone.app.net.BeamerApiProvider;
import com.cccis.cccone.app.net.BeamerApiProvider_Factory;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.net.EstimatingApiProvider_Factory;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider_Factory;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider_Factory;
import com.cccis.cccone.app.net.interceptors.ApiHeadersInterceptor;
import com.cccis.cccone.app.net.interceptors.SSOApiHeadersInterceptor;
import com.cccis.cccone.app.okta.CredentialTokenStorage;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.app.security.Biometrics_Factory;
import com.cccis.cccone.app.startup.AppStartupActivity;
import com.cccis.cccone.app.startup.AppStartupActivity_MembersInjector;
import com.cccis.cccone.app.startup.AppStartupUtil;
import com.cccis.cccone.app.startup.AppStartupViewController;
import com.cccis.cccone.app.startup.AppStartupViewController_MembersInjector;
import com.cccis.cccone.app.startup.AuthenticatedAppStartupController;
import com.cccis.cccone.app.startup.AuthenticatedAppStartupController_Factory;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.app.tracing.TracingModule_Companion_ProvideTracerFactory;
import com.cccis.cccone.app.ui.ApplicationDialogImpl;
import com.cccis.cccone.app.ui.ApplicationDialogImpl_Factory;
import com.cccis.cccone.app.ui.DialogErrorLogger_Factory;
import com.cccis.cccone.app.ui.IDialogErrorLogger;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivity;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivity_MembersInjector;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController_MembersInjector;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.app.ui.views.alerts.longTitle.LongTitleAlertViewController;
import com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController;
import com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController_Factory;
import com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController;
import com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController_MembersInjector;
import com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.modules.authentication.AuthenticationErrorFactory;
import com.cccis.cccone.modules.authentication.AuthenticationErrorFactory_Factory;
import com.cccis.cccone.modules.authentication.AuthenticationModule_Companion_ProvideAuthenticationRestApiFactory;
import com.cccis.cccone.modules.authentication.AuthenticationModule_Companion_ProvideBiometricAuthenticationSetupViewModelFactory;
import com.cccis.cccone.modules.authentication.AuthenticationModule_Companion_ProvideLocalAuthenticationServiceFactory;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProviderImpl;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProviderImpl_Factory;
import com.cccis.cccone.modules.error.ErrorModule_Companion_ProvideErrorReportingRestApiFactory;
import com.cccis.cccone.modules.error.ErrorReportUploadBackgroundTaskProcessor;
import com.cccis.cccone.modules.error.ErrorReportUploadBackgroundTaskProcessor_Factory;
import com.cccis.cccone.modules.error.ErrorReportingRestApi;
import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.permissions.PermissionUtil_Factory;
import com.cccis.cccone.rfmobilex.error.ApplicationClientInfo;
import com.cccis.cccone.rfmobilex.error.ApplicationPermissionSet;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.services.SSOServiceModule_Companion_ProvideOkHttp3ClientForSSOFactory;
import com.cccis.cccone.services.SSOServiceModule_Companion_ProvideRetrofitForSSOFactory;
import com.cccis.cccone.services.SSOServiceModule_Companion_ProvideSSOApiHeadersInterceptorFactory;
import com.cccis.cccone.services.ServiceModule2_Companion_ProvideApiHeadersInterceptorFactory;
import com.cccis.cccone.services.ServiceModule2_Companion_ProvideOkHttp3ClientFactory;
import com.cccis.cccone.services.ServiceModule2_Companion_ProvideRetrofitFactory;
import com.cccis.cccone.services.ServiceModule_Companion_ProvideGsonFactory;
import com.cccis.cccone.services.accounts.ICoreLaborAccountsService;
import com.cccis.cccone.services.appInstall.ApplicationInstallService;
import com.cccis.cccone.services.appInstall.ApplicationInstallService_Factory;
import com.cccis.cccone.services.appInstall.IApplicationInstallService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationServiceImpl_Factory;
import com.cccis.cccone.services.applicationMigration.steps.MigrateAuthenticationInfoStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateAuthenticationInfoStepController_Factory;
import com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateErrorReportStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateInsureCacheFilesStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateInsureCacheFilesStepController_Factory;
import com.cccis.cccone.services.attachment.AttachmentRestApi;
import com.cccis.cccone.services.attachment.AttachmentServiceImpl;
import com.cccis.cccone.services.attachment.AttachmentServiceImpl_Factory;
import com.cccis.cccone.services.attachment.AttachmentUploadRestApi;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor_Factory;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor_Factory;
import com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTaskProcessor_Factory;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory_Factory;
import com.cccis.cccone.services.authentication.AuthenticationRestApi;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.authentication.AuthenticationServiceImpl;
import com.cccis.cccone.services.authentication.AuthenticationServiceImpl_Factory;
import com.cccis.cccone.services.authorization.AuthorizationServiceImpl;
import com.cccis.cccone.services.authorization.AuthorizationServiceImpl_Factory;
import com.cccis.cccone.services.beamer.IBeamerFeedService;
import com.cccis.cccone.services.calendar.CalendarRestApi;
import com.cccis.cccone.services.calendar.ICalendarService;
import com.cccis.cccone.services.clientFeature.ClientFeatureService;
import com.cccis.cccone.services.clientFeature.ClientFeatureService_Factory;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapter;
import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatApi;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.cccone.services.feedback.ISubmitFeedbackService;
import com.cccis.cccone.services.feedback.SubmitFeedbackApi;
import com.cccis.cccone.services.jumpstart.IJumpStartService;
import com.cccis.cccone.services.location.ILocationBasedDataUpdateService;
import com.cccis.cccone.services.location.LocationBasedDataUpdateService;
import com.cccis.cccone.services.location.LocationBasedDataUpdateService_Factory;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.notification.PushNotificationService;
import com.cccis.cccone.services.notification.PushNotificationService_Factory;
import com.cccis.cccone.services.passcode.PasscodeServiceImpl;
import com.cccis.cccone.services.passcode.PasscodeServiceImpl_Factory;
import com.cccis.cccone.services.referenceData.ReferenceDataRestApi;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl;
import com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl_Factory;
import com.cccis.cccone.services.repairerSettings.ICoreRepairerSettingsService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.sso.OktaService;
import com.cccis.cccone.services.sso.OktaService_Factory;
import com.cccis.cccone.services.totalLoss.ITotalLossService;
import com.cccis.cccone.services.totalLoss.TotalLossRestApi;
import com.cccis.cccone.services.userCredentials.UserCredentialServiceImpl;
import com.cccis.cccone.services.userCredentials.UserCredentialServiceImpl_Factory;
import com.cccis.cccone.services.user_profile_service.UpdatePhotoRestApi;
import com.cccis.cccone.services.user_profile_service.UserProfileService;
import com.cccis.cccone.services.vehicleOption.VehicleOptionsService;
import com.cccis.cccone.services.vehicleOption.VehicleOptionsService_Factory;
import com.cccis.cccone.services.vinDecode.VinDecodeRestApi;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.services.worker.WorkerRestAPI;
import com.cccis.cccone.services.workfile.EstimateControllerFactory;
import com.cccis.cccone.services.workfile.IEstimateController;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.INotesServiceFactory;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.NotesRestApi;
import com.cccis.cccone.services.workfile.NotesServiceFactory;
import com.cccis.cccone.services.workfile.NotesServiceFactory_Factory;
import com.cccis.cccone.services.workfile.TasksRestApi;
import com.cccis.cccone.services.workfile.TasksServiceFactory;
import com.cccis.cccone.services.workfile.TasksServiceFactory_Factory;
import com.cccis.cccone.services.workfile.WorkFileRestApi;
import com.cccis.cccone.services.workfile.WorkFileSearchRestApi;
import com.cccis.cccone.services.workfile.WorkfileSearchService;
import com.cccis.cccone.services.workfile.WorkfileSearchService_Factory;
import com.cccis.cccone.services.workfile.WorkfileService;
import com.cccis.cccone.services.workfile.WorkfileService_Factory;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.tools.LauncherImpl;
import com.cccis.cccone.tools.LauncherImpl_Factory;
import com.cccis.cccone.views.ActivityComponent;
import com.cccis.cccone.views.ActivityCoreModule_Companion_ProvideActivityLifecycleFactory;
import com.cccis.cccone.views.ActivityCoreModule_Companion_ProvideCameraPermissionDelegateFactory;
import com.cccis.cccone.views.ActivityCoreModule_Companion_ProvidePermissionManagerDelegateFactory;
import com.cccis.cccone.views.ActivityCoreModule_Companion_ProvidePermissionManagerFactory;
import com.cccis.cccone.views.ActivityCoreModule_Companion_ProvideUSStatesFactory;
import com.cccis.cccone.views.ActivityCoreModule_Companion_ProvideWorkerServiceFactory;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.AuthenticatedActivityModule_Companion_ProvideWorkerRestApiFactory;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.ViewControllerComponent;
import com.cccis.cccone.views.authentication.AuthenticationLayoutViewController;
import com.cccis.cccone.views.authentication.AuthenticationLayoutViewController_MembersInjector;
import com.cccis.cccone.views.authentication.LoginActivity;
import com.cccis.cccone.views.authentication.LoginActivity_MembersInjector;
import com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase_MembersInjector;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController_MembersInjector;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewModel;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController_MembersInjector;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationViewModel;
import com.cccis.cccone.views.authentication.pinCode.PinCodeNavigationViewController;
import com.cccis.cccone.views.authentication.pinCode.PinCodeViewController;
import com.cccis.cccone.views.authentication.pinCode.PinCodeViewController_MembersInjector;
import com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel;
import com.cccis.cccone.views.authentication.pinCode.PinLoginActivity;
import com.cccis.cccone.views.authentication.pinCode.PinLoginActivity_MembersInjector;
import com.cccis.cccone.views.authentication.sso.SSOViewModel;
import com.cccis.cccone.views.common.VideoCaptureModule_Companion_ProvideCameraManagerFactory;
import com.cccis.cccone.views.common.roSearch.RoSearchActivity;
import com.cccis.cccone.views.common.roSearch.RoSearchActivity_MembersInjector;
import com.cccis.cccone.views.common.roSearch.RoSearchComponent;
import com.cccis.cccone.views.diagnostic.history.DiagnosticViewController;
import com.cccis.cccone.views.diagnostic.history.DiagnosticViewController_MembersInjector;
import com.cccis.cccone.views.diagnostic.history.DiagnosticsCache;
import com.cccis.cccone.views.diagnostic.history.report.CodesFragment;
import com.cccis.cccone.views.diagnostic.history.report.CodesFragment_MembersInjector;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity_MembersInjector;
import com.cccis.cccone.views.error.ErrorReportActivity;
import com.cccis.cccone.views.error.ErrorReportViewController;
import com.cccis.cccone.views.fastId.FastIdComponent;
import com.cccis.cccone.views.fastId.FastIdViewController;
import com.cccis.cccone.views.fastId.FastIdViewController_MembersInjector;
import com.cccis.cccone.views.fastId.FastIdViewModel;
import com.cccis.cccone.views.fastId.intro.FastIdIntroActivity;
import com.cccis.cccone.views.fastId.intro.FastIdIntroCoverViewController;
import com.cccis.cccone.views.fastId.intro.FastIdIntroPrintViewController;
import com.cccis.cccone.views.fastId.intro.FastIdIntroScanViewController;
import com.cccis.cccone.views.fastId.intro.FastIdIntroTapeViewController;
import com.cccis.cccone.views.fastId.intro.FastIdIntroViewController;
import com.cccis.cccone.views.fastId.intro.FastIdIntroViewController_MembersInjector;
import com.cccis.cccone.views.fastId.intro.FastIdIntroViewModel;
import com.cccis.cccone.views.fastId.scanner.FastIdScannerActivity;
import com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController;
import com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController_MembersInjector;
import com.cccis.cccone.views.feedback.FeedbackActivity;
import com.cccis.cccone.views.feedback.FeedbackComponent;
import com.cccis.cccone.views.feedback.FeedbackModule_Companion_ProvideSubmitFeedbackApiFactory;
import com.cccis.cccone.views.feedback.FeedbackModule_Companion_ProvideSubmitFeedbackServiceFactory;
import com.cccis.cccone.views.feedback.SubmitFeedbackViewModel;
import com.cccis.cccone.views.feedback.SubmitFeedbackViewModel_MembersInjector;
import com.cccis.cccone.views.home.ActionBarViewController;
import com.cccis.cccone.views.home.HomeComponent;
import com.cccis.cccone.views.home.HomeModule_Companion_ProvideHomeViewModelFactory;
import com.cccis.cccone.views.home.HomeModule_Companion_ProvideTileViewControllerFactoryFactory;
import com.cccis.cccone.views.home.HomeViewController;
import com.cccis.cccone.views.home.HomeViewController_MembersInjector;
import com.cccis.cccone.views.home.TileViewControllerFactory;
import com.cccis.cccone.views.home.appointments.AppointmentsViewController;
import com.cccis.cccone.views.home.appointments.AppointmentsViewController_MembersInjector;
import com.cccis.cccone.views.home.appointments.AppointmentsViewModel;
import com.cccis.cccone.views.home.appointments.AppointmentsViewModel_Factory;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemViewModel;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemViewModel_MembersInjector;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewController;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewController_MembersInjector;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewModel;
import com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewModel_Factory;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavItemModelFactory;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavItemModelFactory_Factory;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewController;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewController_MembersInjector;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewModel_Factory;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewController;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewController_MembersInjector;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel_Factory;
import com.cccis.cccone.views.home.home_main.quickSearch.SavedSearchesViewModel;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewController;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewController_MembersInjector;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewModel;
import com.cccis.cccone.views.home.home_main.whatsNew.WhatsNewViewModel_Factory;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardTileViewModel;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardTileViewModel_Factory;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController_MembersInjector;
import com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController_MembersInjector;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController_MembersInjector;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel;
import com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel_Factory;
import com.cccis.cccone.views.home.workerTasks.item.WorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workerTasks.item.WorkerTaskItemViewModel_MembersInjector;
import com.cccis.cccone.views.home.workfileSearch.RecentWorkfilesViewController;
import com.cccis.cccone.views.home.workfileSearch.RecentWorkfilesViewController_MembersInjector;
import com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController;
import com.cccis.cccone.views.home.workfileSearch.WorkFileSearchListViewController_MembersInjector;
import com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController;
import com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController_MembersInjector;
import com.cccis.cccone.views.home.workfileSearch.viewModels.CreateWorkfileViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel_Factory;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoSearchResultsFoundViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.TipTileViewModel_Factory;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.cccone.views.intro.CapturePhotosIntroViewController;
import com.cccis.cccone.views.intro.GetStartedIntroViewController;
import com.cccis.cccone.views.intro.IntroductionViewController;
import com.cccis.cccone.views.intro.ManageRepairsIntroViewController;
import com.cccis.cccone.views.intro.VinScanIntroViewController;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.kpi.KPIDashboardViewController;
import com.cccis.cccone.views.kpi.KPIDashboardViewController_MembersInjector;
import com.cccis.cccone.views.kpi.KPIDashboardViewModel;
import com.cccis.cccone.views.kpi.KPIPermissionsHelper;
import com.cccis.cccone.views.kpi.KPIPermissionsHelper_Factory;
import com.cccis.cccone.views.kpi.KpiActivity;
import com.cccis.cccone.views.legal.LegalActivity;
import com.cccis.cccone.views.legal.LegalNavigationViewController;
import com.cccis.cccone.views.legal.LegalViewController;
import com.cccis.cccone.views.legal.LicenseViewController;
import com.cccis.cccone.views.legal.LicenseViewController_MembersInjector;
import com.cccis.cccone.views.logs.RFLogsActivity;
import com.cccis.cccone.views.main.ApplicationLoader;
import com.cccis.cccone.views.main.ApplicationLoader_Factory;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainActivity_MembersInjector;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.cccone.views.main.MainLayoutViewController_MembersInjector;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import com.cccis.cccone.views.myAccount.MyAccountViewController;
import com.cccis.cccone.views.myAccount.MyAccountViewController_MembersInjector;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity_MembersInjector;
import com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController;
import com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController_MembersInjector;
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivity;
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivity_MembersInjector;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.cccone.views.myPay.paySheet.PaysheetComponent;
import com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetWorkOrderDetailsViewController;
import com.cccis.cccone.views.myPay.web.MyPayWebActivity;
import com.cccis.cccone.views.myPay.web.MyPayWebActivity_MembersInjector;
import com.cccis.cccone.views.navigationHub.NavigationHubComponent;
import com.cccis.cccone.views.navigationHub.NavigationHubModule_Companion_ProvideLocationSearchViewModelFactory;
import com.cccis.cccone.views.navigationHub.NavigationHubModule_Companion_ProvideLocationsViewModelFactory;
import com.cccis.cccone.views.navigationHub.NavigationHubModule_Companion_ProvideLocationsViewModelFactoryFactory;
import com.cccis.cccone.views.navigationHub.NavigationHubModule_Companion_ProvideNavigationItemsViewModelFactory;
import com.cccis.cccone.views.navigationHub.NavigationHubViewController;
import com.cccis.cccone.views.navigationHub.NavigationHubViewController_MembersInjector;
import com.cccis.cccone.views.navigationHub.NavigationHubViewModel;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController_MembersInjector;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewModel;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewController;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewController_MembersInjector;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewModel;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewModelFactory;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemModelFactory;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemModelFactory_Factory;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController_MembersInjector;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewModel;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController_MembersInjector;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewController_MembersInjector;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel_Factory;
import com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoActivity;
import com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController;
import com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController_MembersInjector;
import com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoActivity;
import com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController;
import com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController_MembersInjector;
import com.cccis.cccone.views.parts.invoicing.InvoicesViewController;
import com.cccis.cccone.views.parts.invoicing.InvoicesViewController_MembersInjector;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.views.repairMethods.RepairMethodsActivity;
import com.cccis.cccone.views.repairMethods.RepairMethodsActivity_MembersInjector;
import com.cccis.cccone.views.repairMethods.RepairMethodsCache;
import com.cccis.cccone.views.settings.SettingsActivity;
import com.cccis.cccone.views.settings.SettingsViewController;
import com.cccis.cccone.views.settings.SettingsViewController_MembersInjector;
import com.cccis.cccone.views.settings.SettingsViewModel;
import com.cccis.cccone.views.settings.items.BiometricAuthenticationSettingItem;
import com.cccis.cccone.views.settings.items.ChecklistSpanishSettingItem;
import com.cccis.cccone.views.settings.items.DiagnosticsMockDataSettingItem;
import com.cccis.cccone.views.settings.items.ErrorReportSettingItem;
import com.cccis.cccone.views.settings.items.FusionAICameraShutterSettingItem;
import com.cccis.cccone.views.settings.items.HttpInterceptorSettingItem;
import com.cccis.cccone.views.settings.items.JumpStartDebugDataSettingItem;
import com.cccis.cccone.views.settings.items.JumpStartMockDataSettingItem;
import com.cccis.cccone.views.settings.items.MockContractorPayStatementSettingItem;
import com.cccis.cccone.views.settings.items.PhotoSaveCopyToGallerySettingItem;
import com.cccis.cccone.views.settings.items.PhotoTimeStampSettingItem;
import com.cccis.cccone.views.settings.items.RepairMethodsSettingItem;
import com.cccis.cccone.views.settings.items.TimeCardMockDataSettingItem;
import com.cccis.cccone.views.vinScan.VinScanActivityComponent;
import com.cccis.cccone.views.vinScan.VinScanModule_Companion_ProvideManualVinViewModelFactory;
import com.cccis.cccone.views.vinScan.VinScanModule_Companion_ProvideSelectWorkfileViewModelFactoryFactory;
import com.cccis.cccone.views.vinScan.VinScanModule_Companion_ProvideVinDecodeRestApiFactory;
import com.cccis.cccone.views.vinScan.VinScanModule_Companion_ProvideVinScanProcessorFactoryFactory;
import com.cccis.cccone.views.vinScan.VinScanModule_Companion_ProvideVinScannerViewModelFactory;
import com.cccis.cccone.views.vinScan.VinScanNavigationViewController;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.VinScannerActivity;
import com.cccis.cccone.views.vinScan.VinScannerActivity_MembersInjector;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController;
import com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewModel;
import com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.vinCapture.VinCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinCaptureViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.WorkfileActivity;
import com.cccis.cccone.views.workFile.WorkfileActivity_MembersInjector;
import com.cccis.cccone.views.workFile.WorkfileComponent;
import com.cccis.cccone.views.workFile.WorkfileController;
import com.cccis.cccone.views.workFile.WorkfileLauncher;
import com.cccis.cccone.views.workFile.WorkfileLauncher_Factory;
import com.cccis.cccone.views.workFile.WorkfileLayoutViewController;
import com.cccis.cccone.views.workFile.WorkfileLayoutViewController_MembersInjector;
import com.cccis.cccone.views.workFile.WorkfileLoadingViewController;
import com.cccis.cccone.views.workFile.WorkfileLoadingViewController_MembersInjector;
import com.cccis.cccone.views.workFile.WorkfileMenuActionsHandler;
import com.cccis.cccone.views.workFile.WorkfileMenuActionsHandler_MembersInjector;
import com.cccis.cccone.views.workFile.WorkfileMenuViewController;
import com.cccis.cccone.views.workFile.WorkfileMenuViewController_MembersInjector;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideEstimateControllerFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideEstimateControllerFactoryFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideNotesViewModelFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideOverviewViewModelFactoryFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvidePartsViewModelFactoryFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideRepairPlanViewModelFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideSopItemDetailServiceFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideWorkOrdersSettingsFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideWorkOrdersViewModelFactory;
import com.cccis.cccone.views.workFile.WorkfileModule_Companion_ProvideWorkfileChecklistTabViewModelFactory;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.WorkfileViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuActionsHandler;
import com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuActionsHandler_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.ChecklistSummaryViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.ChecklistSummaryViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureController;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailFactory;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.checkbox.SopItemBooleanDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.checkbox.SopItemBooleanModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService_Factory;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryFragment_MembersInjector;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.noteRequired.SopItemNoteRequiredDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.noteRequired.SopItemNoteRequiredModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail.SopItemPassFailDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail.SopItemPassFailModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photoRequired.SopItemPhotoRequiredDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photoRequired.SopItemPhotoRequiredModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemsListModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemsListModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewModel_Factory_Factory;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModelFactory;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartModule_Companion_ProvideJumpStartServiceFactory;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesViewModel;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteComponent;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteFragment_MembersInjector;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteModule_Companion_ProvideNotesRestApiFactory;
import com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController;
import com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileOverviewViewModel;
import com.cccis.cccone.views.workFile.areas.parts.IPartsViewModelFactory;
import com.cccis.cccone.views.workFile.areas.parts.PartsViewController;
import com.cccis.cccone.views.workFile.areas.parts.PartsViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController;
import com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraActivity;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment_MembersInjector;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivity;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivity;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewController;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController;
import com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment_MembersInjector;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel_MembersInjector;
import com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.vehicleOption.pdf.VehicleEquipmentReportActivity;
import com.cccis.cccone.views.workFile.areas.vehicleOption.pdf.VehicleEquipmentReportActivity_MembersInjector;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil_Factory;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersSettings;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController_MembersInjector;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsActivity;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewController_MembersInjector;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase_MembersInjector;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvidePhotosManagerFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvidePhotosTabViewModelFactoryFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvideTasksServiceFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvideVehicleTabViewModelFactoryFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvideWorkFileViewModelFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider_Factory;
import com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity;
import com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity_MembersInjector;
import com.cccis.cccone.views.workFile.menu.addPhoto.MenuPhotoCaptureViewController;
import com.cccis.cccone.views.workFile.menu.addPhoto.MenuPhotoCaptureViewController_MembersInjector;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor_Factory;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureControllerFactory_Factory;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity_MembersInjector;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment_MembersInjector;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController_MembersInjector;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.odometer.WorkfileOdometerDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModelFactory;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel_MembersInjector;
import com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent;
import com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryModule_Companion_ProvidePhotoViewerPresenterFactory;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher_MembersInjector;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity_MembersInjector;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerController;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerFragment;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerFragment_MembersInjector;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.cccone.views.workFile.photoprocessor.PhotoProcessorImpl;
import com.cccis.cccone.views.workFile.photoprocessor.PhotoProcessorImpl_Factory;
import com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl;
import com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl_Factory;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.views.workFile.widget.EstimatingSessionIndicatorView;
import com.cccis.cccone.xrfmobile.AuthenticatedAppComponentFactory;
import com.cccis.cccone.xrfmobile.AuthenticatedAppComponentFactory_Factory;
import com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.core.android.tasks.IBackgroundTaskProcessorFactory;
import com.cccis.framework.camera.CameraFragment;
import com.cccis.framework.camera.CameraFragment_MembersInjector;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.camera.core.ICameraPermissionDelegate;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment_MembersInjector;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.biometrics.ILocalAuthenticationService;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.device.DeviceOrientationService;
import com.cccis.framework.core.android.device.DeviceOrientationService_Factory;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.net.NetworkConnectivityServiceImpl;
import com.cccis.framework.core.android.net.NetworkConnectivityServiceImpl_Factory;
import com.cccis.framework.core.android.objectModel.IdmErrorCodes;
import com.cccis.framework.core.android.objectModel.OamErrorCodes;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.IPermissionService;
import com.cccis.framework.core.android.security.PermissionManagerDelegate;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.EditTextRequestFocusController;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.KeyboardManager_Factory;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.android.tools.TimeFormatProvider;
import com.cccis.framework.core.android.tools.TimeFormatProvider_Factory;
import com.cccis.framework.core.android.tools.VibrateBeepManager;
import com.cccis.framework.core.android.tools.VibrateBeepManager_Factory;
import com.cccis.framework.core.android.videoCapture.camera.CameraManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.cccis.framework.core.common.objectmodel.Tracer;
import com.cccis.framework.ui.android.ActivityUINavigator;
import com.cccis.framework.ui.android.ActivityUINavigator_Factory;
import com.cccis.framework.ui.android.ActivityViewControllerOld_MembersInjector;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.BusyIndicator_Factory;
import com.cccis.framework.ui.android.CCCApplication;
import com.cccis.framework.ui.android.IActivityViewController;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.views.logs.LogsActivity_MembersInjector;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.Job;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class DaggerAppComponent {
    private DaggerAppComponent() {
    }

    public static AppComponent.Factory factory() {
        return new Factory();
    }

    private static final class Factory implements AppComponent.Factory {
        private Factory() {
        }

        @Override // com.cccis.cccone.app.AppComponent.Factory
        public AppComponent create(Application application, ApplicationSettingsService applicationSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, IAppViewModelProvider iAppViewModelProvider, IAnalyticsService iAnalyticsService, SharedStateManager sharedStateManager, FabricCrashlyticsAdapter fabricCrashlyticsAdapter, ITraceWatcher iTraceWatcher, IRFSharedPreferences iRFSharedPreferences, IAndroidPendoService iAndroidPendoService) {
            Preconditions.checkNotNull(application);
            Preconditions.checkNotNull(applicationSettingsService);
            Preconditions.checkNotNull(iEnvironmentSettingsService);
            Preconditions.checkNotNull(iAppViewModelProvider);
            Preconditions.checkNotNull(iAnalyticsService);
            Preconditions.checkNotNull(sharedStateManager);
            Preconditions.checkNotNull(fabricCrashlyticsAdapter);
            Preconditions.checkNotNull(iTraceWatcher);
            Preconditions.checkNotNull(iRFSharedPreferences);
            Preconditions.checkNotNull(iAndroidPendoService);
            return new AppComponentImpl(application, applicationSettingsService, iEnvironmentSettingsService, iAppViewModelProvider, iAnalyticsService, sharedStateManager, fabricCrashlyticsAdapter, iTraceWatcher, iRFSharedPreferences, iAndroidPendoService);
        }
    }

    private static final class UserComponentFactory implements UserComponent.Factory {
        private final AppComponentImpl appComponentImpl;

        private UserComponentFactory(AppComponentImpl appComponentImpl) {
            this.appComponentImpl = appComponentImpl;
        }

        @Override // com.cccis.cccone.app.UserComponent.Factory
        public UserComponent create(long j) {
            Preconditions.checkNotNull(Long.valueOf(j));
            return new UserComponentImpl(this.appComponentImpl, Long.valueOf(j));
        }
    }

    private static final class AuthenticatedActivityComponentFactory implements AuthenticatedActivityComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private AuthenticatedActivityComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent.Factory
        public AuthenticatedActivityComponent create(BaseActivity baseActivity) {
            Preconditions.checkNotNull(baseActivity);
            return new AuthenticatedActivityComponentImpl(this.appComponentImpl, this.userComponentImpl, baseActivity);
        }
    }

    private static final class AuthenticatedViewControllerComponentFactory implements AuthenticatedViewControllerComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private AuthenticatedViewControllerComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent.Factory
        public AuthenticatedViewControllerComponent create(IActivityViewController<?, ?> iActivityViewController) {
            Preconditions.checkNotNull(iActivityViewController);
            return new AuthenticatedViewControllerComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, iActivityViewController);
        }
    }

    private static final class HomeComponentFactory implements HomeComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private HomeComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
        }

        @Override // com.cccis.cccone.views.home.HomeComponent.Factory
        public HomeComponent create(HomeViewController homeViewController) {
            Preconditions.checkNotNull(homeViewController);
            return new HomeComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl, homeViewController);
        }
    }

    private static final class NavigationHubComponentFactory implements NavigationHubComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private NavigationHubComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent.Factory
        public NavigationHubComponent create() {
            return new NavigationHubComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl);
        }
    }

    private static final class WorkfileComponentFactory implements WorkfileComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private WorkfileComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent.Factory
        public WorkfileComponent create(WorkFile workFile, AppCompatActivity appCompatActivity, Job job) {
            Preconditions.checkNotNull(workFile);
            Preconditions.checkNotNull(appCompatActivity);
            Preconditions.checkNotNull(job);
            return new WorkfileComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl, workFile, appCompatActivity, job);
        }
    }

    private static final class FastIdComponentFactory implements FastIdComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private FastIdComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
        }

        @Override // com.cccis.cccone.views.fastId.FastIdComponent.Factory
        public FastIdComponent create() {
            return new FastIdComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl);
        }
    }

    private static final class FeedbackComponentFactory implements FeedbackComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private FeedbackComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.feedback.FeedbackComponent.Factory
        public FeedbackComponent create() {
            return new FeedbackComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }
    }

    private static final class VinScanActivityComponentFactory implements VinScanActivityComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private VinScanActivityComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent.Factory
        public VinScanActivityComponent create() {
            return new VinScanActivityComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }
    }

    private static final class SopItemDetailComponentFactory implements SopItemDetailComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private SopItemDetailComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent.Factory
        public SopItemDetailComponent create(AppCompatActivity appCompatActivity, WorkFile workFile, Job job) {
            Preconditions.checkNotNull(appCompatActivity);
            Preconditions.checkNotNull(workFile);
            Preconditions.checkNotNull(job);
            return new SopItemDetailComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, appCompatActivity, workFile, job);
        }
    }

    private static final class CreateNoteComponentFactory implements CreateNoteComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private CreateNoteComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteComponent.Factory
        public CreateNoteComponent create() {
            return new CreateNoteComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }
    }

    private static final class WorkfileCameraComponentFactory implements WorkfileCameraComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private WorkfileCameraComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent.Factory
        public WorkfileCameraComponent create(AppCompatActivity appCompatActivity, WorkFile workFile, WorkfilePhotoCaptureContext workfilePhotoCaptureContext) {
            Preconditions.checkNotNull(appCompatActivity);
            Preconditions.checkNotNull(workFile);
            Preconditions.checkNotNull(workfilePhotoCaptureContext);
            return new WorkfileCameraComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, appCompatActivity, workFile, workfilePhotoCaptureContext);
        }
    }

    private static final class WorkfilePhotoGalleryComponentFactory implements WorkfilePhotoGalleryComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private WorkfilePhotoGalleryComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent.Factory
        public WorkfilePhotoGalleryComponent create(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel, WorkFile workFile, AppCompatActivity appCompatActivity, WorkfilePhotoViewerController workfilePhotoViewerController) {
            Preconditions.checkNotNull(workfilePhotoViewerViewModel);
            Preconditions.checkNotNull(workFile);
            Preconditions.checkNotNull(appCompatActivity);
            Preconditions.checkNotNull(workfilePhotoViewerController);
            return new WorkfilePhotoGalleryComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, workfilePhotoViewerViewModel, workFile, appCompatActivity, workfilePhotoViewerController);
        }
    }

    private static final class JumpStartComponentFactory implements JumpStartComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private JumpStartComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent.Factory
        public JumpStartComponent create(AppCompatActivity appCompatActivity, WorkFile workFile) {
            Preconditions.checkNotNull(appCompatActivity);
            Preconditions.checkNotNull(workFile);
            return new JumpStartComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, appCompatActivity, workFile);
        }
    }

    private static final class TotalLossComponentFactory implements TotalLossComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private TotalLossComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent.Factory
        public TotalLossComponent create(AppCompatActivity appCompatActivity, WorkFile workFile) {
            Preconditions.checkNotNull(appCompatActivity);
            Preconditions.checkNotNull(workFile);
            return new TotalLossComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, appCompatActivity, workFile);
        }
    }

    private static final class PaysheetComponentFactory implements PaysheetComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private PaysheetComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.myPay.paySheet.PaysheetComponent.Factory
        public PaysheetComponent create() {
            return new PaysheetComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }
    }

    private static final class RoSearchComponentFactory implements RoSearchComponent.Factory {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final UserComponentImpl userComponentImpl;

        private RoSearchComponentFactory(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        @Override // com.cccis.cccone.views.common.roSearch.RoSearchComponent.Factory
        public RoSearchComponent create() {
            return new RoSearchComponentImpl(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }
    }

    private static final class ActivityComponentFactory implements ActivityComponent.Factory {
        private final AppComponentImpl appComponentImpl;

        private ActivityComponentFactory(AppComponentImpl appComponentImpl) {
            this.appComponentImpl = appComponentImpl;
        }

        @Override // com.cccis.cccone.views.ActivityComponent.Factory
        public ActivityComponent create(BaseActivity baseActivity) {
            Preconditions.checkNotNull(baseActivity);
            return new ActivityComponentImpl(this.appComponentImpl, baseActivity);
        }
    }

    private static final class ViewControllerComponentFactory implements ViewControllerComponent.Factory {
        private final ActivityComponentImpl activityComponentImpl;
        private final AppComponentImpl appComponentImpl;

        private ViewControllerComponentFactory(AppComponentImpl appComponentImpl, ActivityComponentImpl activityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.activityComponentImpl = activityComponentImpl;
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent.Factory
        public ViewControllerComponent create(IActivityViewController<?, ?> iActivityViewController) {
            Preconditions.checkNotNull(iActivityViewController);
            return new ViewControllerComponentImpl(this.appComponentImpl, this.activityComponentImpl, iActivityViewController);
        }
    }

    private static final class HomeComponentImpl implements HomeComponent {
        private final AppComponentImpl appComponentImpl;
        Provider<AppointmentsViewModel> appointmentsViewModelProvider;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        Provider<CCCNewsViewModel> cCCNewsViewModelProvider;
        private final HomeComponentImpl homeComponentImpl = this;
        Provider<MruWorkfilesViewModel> mruWorkfilesViewModelProvider;
        Provider<HomeViewController> parentVcProvider;
        Provider<HomeViewModel> provideHomeViewModelProvider;
        Provider<TileViewControllerFactory> provideTileViewControllerFactoryProvider;
        Provider<QuickNavItemModelFactory> quickNavItemModelFactoryProvider;
        Provider<QuickNavNewViewModel> quickNavNewViewModelProvider;
        Provider<QuickSearchViewModel> quickSearchViewModelProvider;
        Provider<TimeClockHomeCardTileViewModel> timeClockHomeCardTileViewModelProvider;
        private final UserComponentImpl userComponentImpl;
        Provider<WhatsNewViewModel> whatsNewViewModelProvider;
        Provider<WorkerTasksViewModel> workerTasksViewModelProvider;

        HomeComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl, HomeViewController homeViewController) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
            initialize(homeViewController);
        }

        WorkFileSearchListViewModel workFileSearchListViewModel() {
            return new WorkFileSearchListViewModel(this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.provideEventBusProvider.get(), this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.workfileSearchServiceProvider.get(), this.userComponentImpl.provideMRUWorkfilesServiceProvider.get(), this.userComponentImpl.provideMruSearchTermServiceProvider.get());
        }

        SavedSearchesViewModel savedSearchesViewModel() {
            return new SavedSearchesViewModel(this.userComponentImpl.provideMruSearchTermServiceProvider.get(), this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.workfileSearchServiceProvider.get(), this.appComponentImpl.provideEventBusProvider.get());
        }

        NoSearchResultsFoundViewModel noSearchResultsFoundViewModel() {
            return new NoSearchResultsFoundViewModel(this.userComponentImpl.appViewModelProvider.get(), this.userComponentImpl.workfileSearchServiceProvider.get());
        }

        WorkfileSearchViewModel workfileSearchViewModel() {
            return new WorkfileSearchViewModel(this.userComponentImpl.appViewModelProvider.get(), workFileSearchListViewModel(), savedSearchesViewModel(), TipTileViewModel_Factory.newInstance(), new CreateWorkfileViewModel(), noSearchResultsFoundViewModel());
        }

        private void initialize(HomeViewController homeViewController) {
            QuickNavItemModelFactory_Factory quickNavItemModelFactory_FactoryCreate = QuickNavItemModelFactory_Factory.create(this.userComponentImpl.permissionUtilProvider, this.userComponentImpl.provideUserSettingsServiceProvider);
            this.quickNavItemModelFactoryProvider = quickNavItemModelFactory_FactoryCreate;
            this.quickNavNewViewModelProvider = DoubleCheck.provider((Provider) QuickNavNewViewModel_Factory.create(quickNavItemModelFactory_FactoryCreate, this.userComponentImpl.bindKPIPermissionsHelperProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.userComponentImpl.permissionUtilProvider));
            this.timeClockHomeCardTileViewModelProvider = DoubleCheck.provider((Provider) TimeClockHomeCardTileViewModel_Factory.create());
            this.quickSearchViewModelProvider = DoubleCheck.provider((Provider) QuickSearchViewModel_Factory.create(this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.workfileSearchServiceProvider));
            this.mruWorkfilesViewModelProvider = DoubleCheck.provider((Provider) MruWorkfilesViewModel_Factory.create(this.userComponentImpl.appViewModelProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideMRUWorkfilesServiceProvider, this.userComponentImpl.workfileSearchServiceProvider));
            this.appointmentsViewModelProvider = DoubleCheck.provider((Provider) AppointmentsViewModel_Factory.create(this.userComponentImpl.workfileSearchServiceProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideCalendarServiceProvider));
            this.workerTasksViewModelProvider = DoubleCheck.provider((Provider) WorkerTasksViewModel_Factory.create(this.userComponentImpl.workfileSearchServiceProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.bindTasksServiceFactoryProvider));
            this.cCCNewsViewModelProvider = DoubleCheck.provider((Provider) CCCNewsViewModel_Factory.create());
            Provider<WhatsNewViewModel> provider = DoubleCheck.provider((Provider) WhatsNewViewModel_Factory.create(this.userComponentImpl.appViewModelProvider, this.userComponentImpl.buildSheetUtilProvider, this.userComponentImpl.permissionUtilProvider));
            this.whatsNewViewModelProvider = provider;
            this.provideHomeViewModelProvider = DoubleCheck.provider((Provider) HomeModule_Companion_ProvideHomeViewModelFactory.create(this.quickNavNewViewModelProvider, this.timeClockHomeCardTileViewModelProvider, this.quickSearchViewModelProvider, this.mruWorkfilesViewModelProvider, this.appointmentsViewModelProvider, this.workerTasksViewModelProvider, this.cCCNewsViewModelProvider, provider, this.userComponentImpl.provideAppReviewServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.permissionUtilProvider));
            this.parentVcProvider = InstanceFactory.create(homeViewController);
            this.provideTileViewControllerFactoryProvider = DoubleCheck.provider((Provider) HomeModule_Companion_ProvideTileViewControllerFactoryFactory.create(this.userComponentImpl.appViewModelProvider, this.parentVcProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(HomeViewController homeViewController) {
            injectHomeViewController(homeViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(QuickNavNewViewController quickNavNewViewController) {
            injectQuickNavNewViewController(quickNavNewViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(QuickSearchViewController quickSearchViewController) {
            injectQuickSearchViewController(quickSearchViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(RecentWorkfilesViewController recentWorkfilesViewController) {
            injectRecentWorkfilesViewController(recentWorkfilesViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(AppointmentsViewController appointmentsViewController) {
            injectAppointmentsViewController(appointmentsViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(WorkerTasksViewController workerTasksViewController) {
            injectWorkerTasksViewController(workerTasksViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(CCCNewsViewController cCCNewsViewController) {
            injectCCCNewsViewController(cCCNewsViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(WhatsNewViewController whatsNewViewController) {
            injectWhatsNewViewController(whatsNewViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(WorkFileSearchListViewController workFileSearchListViewController) {
            injectWorkFileSearchListViewController(workFileSearchListViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(WorkfileSearchViewController workfileSearchViewController) {
            injectWorkfileSearchViewController(workfileSearchViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(ActionBarViewController actionBarViewController) {
            injectActionBarViewController(actionBarViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(WorkfileLoadingViewController workfileLoadingViewController) {
            injectWorkfileLoadingViewController(workfileLoadingViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(AppointmentItemViewModel appointmentItemViewModel) {
            injectAppointmentItemViewModel(appointmentItemViewModel);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(WorkerTaskItemViewModel workerTaskItemViewModel) {
            injectWorkerTaskItemViewModel(workerTaskItemViewModel);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(BeamerAnnouncementsViewController beamerAnnouncementsViewController) {
            injectBeamerAnnouncementsViewController(beamerAnnouncementsViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(PaysheetWorkOrderDetailsViewController paysheetWorkOrderDetailsViewController) {
            injectPaysheetWorkOrderDetailsViewController(paysheetWorkOrderDetailsViewController);
        }

        @Override // com.cccis.cccone.views.home.HomeComponent
        public void inject(TimeClockHomeCardViewController timeClockHomeCardViewController) {
            injectTimeClockHomeCardViewController(timeClockHomeCardViewController);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private HomeViewController injectHomeViewController(HomeViewController homeViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(homeViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(homeViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(homeViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(homeViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(homeViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(homeViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(homeViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            HomeViewController_MembersInjector.injectViewModel(homeViewController, this.provideHomeViewModelProvider.get());
            HomeViewController_MembersInjector.injectBeamerFeedVM(homeViewController, this.userComponentImpl.provideBeamerFeedViewModelProvider.get());
            HomeViewController_MembersInjector.injectTileViewControllerFactory(homeViewController, this.provideTileViewControllerFactoryProvider.get());
            HomeViewController_MembersInjector.injectUiNavigator(homeViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            HomeViewController_MembersInjector.injectAppViewModel(homeViewController, this.userComponentImpl.appViewModelProvider.get());
            HomeViewController_MembersInjector.injectUserSettingsService(homeViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            HomeViewController_MembersInjector.injectSearchViewModel(homeViewController, workfileSearchViewModel());
            HomeViewController_MembersInjector.injectSharedPref(homeViewController, this.appComponentImpl.sharedPreferences);
            HomeViewController_MembersInjector.injectAssetManager(homeViewController, this.appComponentImpl.provideAssetManagerProvider.get());
            return homeViewController;
        }

        private QuickNavNewViewController injectQuickNavNewViewController(QuickNavNewViewController quickNavNewViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(quickNavNewViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(quickNavNewViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(quickNavNewViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(quickNavNewViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(quickNavNewViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(quickNavNewViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(quickNavNewViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            QuickNavNewViewController_MembersInjector.injectViewModel(quickNavNewViewController, this.quickNavNewViewModelProvider.get());
            QuickNavNewViewController_MembersInjector.injectAppViewModel(quickNavNewViewController, this.userComponentImpl.appViewModelProvider.get());
            return quickNavNewViewController;
        }

        private QuickSearchViewController injectQuickSearchViewController(QuickSearchViewController quickSearchViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(quickSearchViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(quickSearchViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(quickSearchViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(quickSearchViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(quickSearchViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(quickSearchViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(quickSearchViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            QuickSearchViewController_MembersInjector.injectViewModel(quickSearchViewController, this.quickSearchViewModelProvider.get());
            QuickSearchViewController_MembersInjector.injectHomeViewModel(quickSearchViewController, this.provideHomeViewModelProvider.get());
            return quickSearchViewController;
        }

        private RecentWorkfilesViewController injectRecentWorkfilesViewController(RecentWorkfilesViewController recentWorkfilesViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(recentWorkfilesViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(recentWorkfilesViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(recentWorkfilesViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(recentWorkfilesViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(recentWorkfilesViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(recentWorkfilesViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(recentWorkfilesViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkFileSearchListViewController_MembersInjector.injectBitmapProviderFactory(recentWorkfilesViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            WorkFileSearchListViewController_MembersInjector.injectWorkfilePerfTracer(recentWorkfilesViewController, this.userComponentImpl.provideWorkfilePerfTracerProvider.get());
            RecentWorkfilesViewController_MembersInjector.injectMruWorkfilesViewModel(recentWorkfilesViewController, this.mruWorkfilesViewModelProvider.get());
            RecentWorkfilesViewController_MembersInjector.injectPreferences(recentWorkfilesViewController, this.appComponentImpl.sharedPreferences);
            return recentWorkfilesViewController;
        }

        private AppointmentsViewController injectAppointmentsViewController(AppointmentsViewController appointmentsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(appointmentsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(appointmentsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(appointmentsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(appointmentsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(appointmentsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(appointmentsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(appointmentsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            AppointmentsViewController_MembersInjector.injectAppointmentsVM(appointmentsViewController, this.appointmentsViewModelProvider.get());
            return appointmentsViewController;
        }

        private WorkerTasksViewController injectWorkerTasksViewController(WorkerTasksViewController workerTasksViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workerTasksViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workerTasksViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workerTasksViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workerTasksViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workerTasksViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workerTasksViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workerTasksViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkerTasksViewController_MembersInjector.injectWorkerTasksVM(workerTasksViewController, this.workerTasksViewModelProvider.get());
            WorkerTasksViewController_MembersInjector.injectPreferences(workerTasksViewController, this.appComponentImpl.sharedPreferences);
            WorkerTasksViewController_MembersInjector.injectPushNotificationService(workerTasksViewController, this.appComponentImpl.pushNotificationServiceProvider.get());
            return workerTasksViewController;
        }

        private CCCNewsViewController injectCCCNewsViewController(CCCNewsViewController cCCNewsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(cCCNewsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(cCCNewsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(cCCNewsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(cCCNewsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(cCCNewsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(cCCNewsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(cCCNewsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            CCCNewsViewController_MembersInjector.injectViewModel(cCCNewsViewController, this.cCCNewsViewModelProvider.get());
            CCCNewsViewController_MembersInjector.injectLauncher(cCCNewsViewController, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            return cCCNewsViewController;
        }

        private WhatsNewViewController injectWhatsNewViewController(WhatsNewViewController whatsNewViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(whatsNewViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(whatsNewViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(whatsNewViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(whatsNewViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(whatsNewViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(whatsNewViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(whatsNewViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WhatsNewViewController_MembersInjector.injectViewModel(whatsNewViewController, this.whatsNewViewModelProvider.get());
            return whatsNewViewController;
        }

        private WorkFileSearchListViewController injectWorkFileSearchListViewController(WorkFileSearchListViewController workFileSearchListViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workFileSearchListViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workFileSearchListViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workFileSearchListViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workFileSearchListViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workFileSearchListViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workFileSearchListViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workFileSearchListViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkFileSearchListViewController_MembersInjector.injectBitmapProviderFactory(workFileSearchListViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            WorkFileSearchListViewController_MembersInjector.injectWorkfilePerfTracer(workFileSearchListViewController, this.userComponentImpl.provideWorkfilePerfTracerProvider.get());
            return workFileSearchListViewController;
        }

        private WorkfileSearchViewController injectWorkfileSearchViewController(WorkfileSearchViewController workfileSearchViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileSearchViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileSearchViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileSearchViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileSearchViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileSearchViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileSearchViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileSearchViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileSearchViewController_MembersInjector.injectBitmapProviderFactory(workfileSearchViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            WorkfileSearchViewController_MembersInjector.injectHomeViewModel(workfileSearchViewController, this.provideHomeViewModelProvider.get());
            return workfileSearchViewController;
        }

        private ActionBarViewController injectActionBarViewController(ActionBarViewController actionBarViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(actionBarViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(actionBarViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(actionBarViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(actionBarViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(actionBarViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(actionBarViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(actionBarViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return actionBarViewController;
        }

        private WorkfileLoadingViewController injectWorkfileLoadingViewController(WorkfileLoadingViewController workfileLoadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileLoadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileLoadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileLoadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileLoadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileLoadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileLoadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileLoadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileLoadingViewController_MembersInjector.injectBitmapProviderFactory(workfileLoadingViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            WorkfileLoadingViewController_MembersInjector.injectWorkfileService(workfileLoadingViewController, this.userComponentImpl.bindWorkfileServiceProvider.get());
            WorkfileLoadingViewController_MembersInjector.injectWorkfileLauncher(workfileLoadingViewController, this.authenticatedActivityComponentImpl.bindWorkFileLauncherProvider.get());
            return workfileLoadingViewController;
        }

        private AppointmentItemViewModel injectAppointmentItemViewModel(AppointmentItemViewModel appointmentItemViewModel) {
            AppointmentItemViewModel_MembersInjector.injectTimeFormatter(appointmentItemViewModel, this.appComponentImpl.bindDateFormatProvider.get());
            return appointmentItemViewModel;
        }

        private WorkerTaskItemViewModel injectWorkerTaskItemViewModel(WorkerTaskItemViewModel workerTaskItemViewModel) {
            WorkerTaskItemViewModel_MembersInjector.injectTimeFormatter(workerTaskItemViewModel, this.appComponentImpl.bindDateFormatProvider.get());
            return workerTaskItemViewModel;
        }

        private BeamerAnnouncementsViewController injectBeamerAnnouncementsViewController(BeamerAnnouncementsViewController beamerAnnouncementsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(beamerAnnouncementsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(beamerAnnouncementsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(beamerAnnouncementsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(beamerAnnouncementsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(beamerAnnouncementsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(beamerAnnouncementsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(beamerAnnouncementsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BeamerAnnouncementsViewController_MembersInjector.injectBeamerFeedVM(beamerAnnouncementsViewController, this.userComponentImpl.provideBeamerFeedViewModelProvider.get());
            BeamerAnnouncementsViewController_MembersInjector.injectAssetManager(beamerAnnouncementsViewController, this.appComponentImpl.provideAssetManagerProvider.get());
            return beamerAnnouncementsViewController;
        }

        private PaysheetWorkOrderDetailsViewController injectPaysheetWorkOrderDetailsViewController(PaysheetWorkOrderDetailsViewController paysheetWorkOrderDetailsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(paysheetWorkOrderDetailsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(paysheetWorkOrderDetailsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(paysheetWorkOrderDetailsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(paysheetWorkOrderDetailsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(paysheetWorkOrderDetailsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(paysheetWorkOrderDetailsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(paysheetWorkOrderDetailsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkOrderDetailsViewController_MembersInjector.injectImageLoader(paysheetWorkOrderDetailsViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            return paysheetWorkOrderDetailsViewController;
        }

        private TimeClockHomeCardViewController injectTimeClockHomeCardViewController(TimeClockHomeCardViewController timeClockHomeCardViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(timeClockHomeCardViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(timeClockHomeCardViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(timeClockHomeCardViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(timeClockHomeCardViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(timeClockHomeCardViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(timeClockHomeCardViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(timeClockHomeCardViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            TimeClockHomeCardViewController_MembersInjector.injectViewModel(timeClockHomeCardViewController, this.timeClockHomeCardTileViewModelProvider.get());
            return timeClockHomeCardViewController;
        }
    }

    private static final class NavigationHubComponentImpl implements NavigationHubComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        private final NavigationHubComponentImpl navigationHubComponentImpl = this;
        Provider<NavigationItemModelFactory> navigationItemModelFactoryProvider;
        Provider<LocationSearchViewModel> provideLocationSearchViewModelProvider;
        Provider<LocationsViewModelFactory> provideLocationsViewModelFactoryProvider;
        Provider<LocationsViewModel> provideLocationsViewModelProvider;
        Provider<NavigationItemsViewModel> provideNavigationItemsViewModelProvider;
        private final UserComponentImpl userComponentImpl;

        NavigationHubComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
            initialize();
        }

        CameraFactory cameraFactory() {
            return new CameraFactory(this.userComponentImpl.bindClientFeatureServiceProvider.get());
        }

        private void initialize() {
            this.provideLocationsViewModelFactoryProvider = DoubleCheck.provider((Provider) NavigationHubModule_Companion_ProvideLocationsViewModelFactoryFactory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.appComponentImpl.appViewModelProvider2, this.userComponentImpl.bindReferenceDataServiceProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.userComponentImpl.bindLocationBasedDataUpdateServiceProvider));
            Provider<LocationsViewModel> provider = DoubleCheck.provider((Provider) NavigationHubModule_Companion_ProvideLocationsViewModelFactory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.provideLocationsViewModelFactoryProvider));
            this.provideLocationsViewModelProvider = provider;
            this.provideLocationSearchViewModelProvider = DoubleCheck.provider((Provider) NavigationHubModule_Companion_ProvideLocationSearchViewModelFactory.create(provider));
            this.navigationItemModelFactoryProvider = NavigationItemModelFactory_Factory.create(this.userComponentImpl.permissionUtilProvider);
            this.provideNavigationItemsViewModelProvider = DoubleCheck.provider((Provider) NavigationHubModule_Companion_ProvideNavigationItemsViewModelFactory.create(this.appComponentImpl.analyticsServiceProvider, this.navigationItemModelFactoryProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(NavigationHubViewController navigationHubViewController) {
            injectNavigationHubViewController(navigationHubViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(UserProfileViewController userProfileViewController) {
            injectUserProfileViewController(userProfileViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(LocationsViewController locationsViewController) {
            injectLocationsViewController(locationsViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(LocationSearchViewController locationSearchViewController) {
            injectLocationSearchViewController(locationSearchViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(NavigationItemsViewController navigationItemsViewController) {
            injectNavigationItemsViewController(navigationItemsViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(UserProfilePhotoCaptureController userProfilePhotoCaptureController) {
            injectUserProfilePhotoCaptureController(userProfilePhotoCaptureController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(PhotoCaptureController photoCaptureController) {
            injectPhotoCaptureController(photoCaptureController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(MyAccountViewController myAccountViewController) {
            injectMyAccountViewController(myAccountViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(MyPayDashboardViewController myPayDashboardViewController) {
            injectMyPayDashboardViewController(myPayDashboardViewController);
        }

        @Override // com.cccis.cccone.views.navigationHub.NavigationHubComponent
        public void inject(InvoicesViewController invoicesViewController) {
            injectInvoicesViewController(invoicesViewController);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private NavigationHubViewController injectNavigationHubViewController(NavigationHubViewController navigationHubViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(navigationHubViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(navigationHubViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(navigationHubViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(navigationHubViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(navigationHubViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(navigationHubViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(navigationHubViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            NavigationHubViewController_MembersInjector.injectViewModel(navigationHubViewController, this.authenticatedViewControllerComponentImpl.navigationHubViewModel());
            NavigationHubViewController_MembersInjector.injectAuthenticationResponseProvider(navigationHubViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            NavigationHubViewController_MembersInjector.injectClientFeatureService(navigationHubViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return navigationHubViewController;
        }

        private UserProfileViewController injectUserProfileViewController(UserProfileViewController userProfileViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(userProfileViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(userProfileViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(userProfileViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(userProfileViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(userProfileViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(userProfileViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(userProfileViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            UserProfileViewController_MembersInjector.injectViewModel(userProfileViewController, this.userComponentImpl.userProfileViewModelProvider.get());
            UserProfileViewController_MembersInjector.injectAttachmentService(userProfileViewController, this.appComponentImpl.attachmentServiceImplProvider.get());
            UserProfileViewController_MembersInjector.injectBitmapProviderFactory(userProfileViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            UserProfileViewController_MembersInjector.injectEventBus(userProfileViewController, this.appComponentImpl.provideEventBusProvider.get());
            UserProfileViewController_MembersInjector.injectUiNavigator(userProfileViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            UserProfileViewController_MembersInjector.injectSharedStateManager(userProfileViewController, this.appComponentImpl.sharedStateManager);
            UserProfileViewController_MembersInjector.injectNetworkService(userProfileViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            return userProfileViewController;
        }

        private LocationsViewController injectLocationsViewController(LocationsViewController locationsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(locationsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(locationsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(locationsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(locationsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(locationsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(locationsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(locationsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            LocationsViewController_MembersInjector.injectViewModel(locationsViewController, this.provideLocationsViewModelProvider.get());
            return locationsViewController;
        }

        private LocationSearchViewController injectLocationSearchViewController(LocationSearchViewController locationSearchViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(locationSearchViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(locationSearchViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(locationSearchViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(locationSearchViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(locationSearchViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(locationSearchViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(locationSearchViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            LocationSearchViewController_MembersInjector.injectViewModel(locationSearchViewController, this.provideLocationSearchViewModelProvider.get());
            LocationSearchViewController_MembersInjector.injectUserSettingsService(locationSearchViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return locationSearchViewController;
        }

        private NavigationItemsViewController injectNavigationItemsViewController(NavigationItemsViewController navigationItemsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(navigationItemsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(navigationItemsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(navigationItemsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(navigationItemsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(navigationItemsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(navigationItemsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(navigationItemsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            NavigationItemsViewController_MembersInjector.injectViewModel(navigationItemsViewController, this.provideNavigationItemsViewModelProvider.get());
            NavigationItemsViewController_MembersInjector.injectKpiPermissionsHelper(navigationItemsViewController, this.userComponentImpl.bindKPIPermissionsHelperProvider.get());
            NavigationItemsViewController_MembersInjector.injectTraceWatcher(navigationItemsViewController, this.appComponentImpl.traceWatcher);
            return navigationItemsViewController;
        }

        private UserProfilePhotoCaptureController injectUserProfilePhotoCaptureController(UserProfilePhotoCaptureController userProfilePhotoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(userProfilePhotoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(userProfilePhotoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(userProfilePhotoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(userProfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(userProfilePhotoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(userProfilePhotoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(userProfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            UserProfilePhotoCaptureController_MembersInjector.injectSharedStateManager(userProfilePhotoCaptureController, this.appComponentImpl.sharedStateManager);
            UserProfilePhotoCaptureController_MembersInjector.injectUserProfileViewModel(userProfilePhotoCaptureController, this.userComponentImpl.userProfileViewModelProvider.get());
            UserProfilePhotoCaptureController_MembersInjector.injectAttachmentService(userProfilePhotoCaptureController, this.appComponentImpl.attachmentServiceImplProvider.get());
            UserProfilePhotoCaptureController_MembersInjector.injectNavigator(userProfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            UserProfilePhotoCaptureController_MembersInjector.injectBitmapCache(userProfilePhotoCaptureController, this.appComponentImpl.provideBitmapCacheProvider.get());
            return userProfilePhotoCaptureController;
        }

        private PhotoCaptureController injectPhotoCaptureController(PhotoCaptureController photoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(photoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(photoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(photoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(photoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(photoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(photoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(photoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            PhotoCaptureController_MembersInjector.injectAttachmentProcessor(photoCaptureController, this.userComponentImpl.attachmentProcessorProvider.get());
            PhotoCaptureController_MembersInjector.injectAttachmentService(photoCaptureController, this.appComponentImpl.attachmentServiceImplProvider.get());
            PhotoCaptureController_MembersInjector.injectCameraFactory(photoCaptureController, cameraFactory());
            PhotoCaptureController_MembersInjector.injectCameraParamCache(photoCaptureController, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            return photoCaptureController;
        }

        private MyAccountViewController injectMyAccountViewController(MyAccountViewController myAccountViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(myAccountViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(myAccountViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(myAccountViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(myAccountViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(myAccountViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(myAccountViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(myAccountViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            MyAccountViewController_MembersInjector.injectWorkerService(myAccountViewController, this.authenticatedActivityComponentImpl.provideWorkerServiceProvider.get());
            MyAccountViewController_MembersInjector.injectAppViewModel(myAccountViewController, this.userComponentImpl.appViewModelProvider.get());
            MyAccountViewController_MembersInjector.injectResources(myAccountViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            MyAccountViewController_MembersInjector.injectBitmapProviderFactory(myAccountViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            MyAccountViewController_MembersInjector.injectConnectivityService(myAccountViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            MyAccountViewController_MembersInjector.injectCache(myAccountViewController, this.userComponentImpl.provideMyAccountCacheProvider.get());
            MyAccountViewController_MembersInjector.injectAttachmentService(myAccountViewController, this.appComponentImpl.attachmentServiceImplProvider.get());
            MyAccountViewController_MembersInjector.injectAuthenticationResponseProvider(myAccountViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            MyAccountViewController_MembersInjector.injectSharedStateManager(myAccountViewController, this.appComponentImpl.sharedStateManager);
            MyAccountViewController_MembersInjector.injectUiNavigator(myAccountViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            MyAccountViewController_MembersInjector.injectUserProfileViewModel(myAccountViewController, this.userComponentImpl.userProfileViewModelProvider.get());
            return myAccountViewController;
        }

        private MyPayDashboardViewController injectMyPayDashboardViewController(MyPayDashboardViewController myPayDashboardViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(myPayDashboardViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(myPayDashboardViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(myPayDashboardViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(myPayDashboardViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(myPayDashboardViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(myPayDashboardViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(myPayDashboardViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            MyPayDashboardViewController_MembersInjector.injectConnectivityService(myPayDashboardViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            MyPayDashboardViewController_MembersInjector.injectAuthenticationResponseProvider(myPayDashboardViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            MyPayDashboardViewController_MembersInjector.injectSharedStateManager(myPayDashboardViewController, this.appComponentImpl.sharedStateManager);
            MyPayDashboardViewController_MembersInjector.injectUiNavigator(myPayDashboardViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            MyPayDashboardViewController_MembersInjector.injectPayrollApiProvider(myPayDashboardViewController, this.userComponentImpl.hRPayrollManagementApiProvider.get());
            MyPayDashboardViewController_MembersInjector.injectFsCache(myPayDashboardViewController, this.appComponentImpl.provideSecureFileSystemCacheProvider.get());
            MyPayDashboardViewController_MembersInjector.injectAppViewModel(myPayDashboardViewController, this.userComponentImpl.appViewModelProvider.get());
            MyPayDashboardViewController_MembersInjector.injectPermissionUtil(myPayDashboardViewController, this.userComponentImpl.getPermissionUtil());
            MyPayDashboardViewController_MembersInjector.injectCorePayrollMgmtApiProvider(myPayDashboardViewController, this.userComponentImpl.oneCoreApiProvider.get());
            MyPayDashboardViewController_MembersInjector.injectWorkfileService(myPayDashboardViewController, this.userComponentImpl.bindWorkfileServiceProvider.get());
            MyPayDashboardViewController_MembersInjector.injectPaysheetCache(myPayDashboardViewController, this.userComponentImpl.providePaySheetCacheProvider.get());
            MyPayDashboardViewController_MembersInjector.injectSettingsService(myPayDashboardViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            MyPayDashboardViewController_MembersInjector.injectAssetManager(myPayDashboardViewController, this.appComponentImpl.provideAssetManagerProvider.get());
            MyPayDashboardViewController_MembersInjector.injectPendoService(myPayDashboardViewController, this.appComponentImpl.pendoService);
            return myPayDashboardViewController;
        }

        private InvoicesViewController injectInvoicesViewController(InvoicesViewController invoicesViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(invoicesViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(invoicesViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(invoicesViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(invoicesViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(invoicesViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(invoicesViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(invoicesViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            InvoicesViewController_MembersInjector.injectAttachmentService(invoicesViewController, this.appComponentImpl.attachmentServiceImplProvider.get());
            InvoicesViewController_MembersInjector.injectPendoService(invoicesViewController, this.appComponentImpl.pendoService);
            return invoicesViewController;
        }
    }

    private static final class WorkfileComponentImpl implements WorkfileComponent {
        Provider<AppCompatActivity> activityProvider;
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        Provider<IEstimateViewModelFactory> bindEstimateViewModelFactoryProvider;
        Provider<IPhotoCaptureControllerFactory> bindWorkfilePhotoCaptureControllerFactoryProvider;
        Provider<EaaSSessionAlertViewController> eaaSSessionAlertViewControllerProvider;
        Provider<EstimateViewModel.Factory> factoryProvider;
        Provider<Job> parentJobProvider;
        Provider<PhotoCaptureControllerFactory> photoCaptureControllerFactoryProvider;
        Provider<PhotoProcessorImpl> photoProcessorImplProvider;
        Provider<PhotoUploaderImpl> photoUploaderImplProvider;
        Provider<EstimateControllerFactory> provideEstimateControllerFactoryProvider;
        Provider<IEstimateController> provideEstimateControllerProvider;
        Provider<IEstimatingService> provideEstimatingServiceProvider;
        Provider<WorkfileNotesViewModel> provideNotesViewModelProvider;
        Provider<Function1<WorkFile, WorkfileOverviewViewModel>> provideOverviewViewModelFactoryProvider;
        Provider<IPartsViewModelFactory> providePartsViewModelFactoryProvider;
        Provider<IWorkfilePhotoManager> providePhotosManagerProvider;
        Provider<WorkfilePhotosTabViewModel.Factory> providePhotosTabViewModelFactoryProvider;
        Provider<WorkFileRepairPlanViewModel> provideRepairPlanViewModelProvider;
        Provider<ISopItemsService> provideSopItemDetailServiceProvider;
        Provider<ITasksService> provideTasksServiceProvider;
        Provider<WorkfileVehicleTabViewModel.Factory> provideVehicleTabViewModelFactoryProvider;
        Provider<WorkfileViewModel> provideWorkFileViewModelProvider;
        Provider<WorkOrdersSettings> provideWorkOrdersSettingsProvider;
        Provider<WorkOrdersViewModel> provideWorkOrdersViewModelProvider;
        Provider<IWorkfileBusinessLogic> provideWorkfileBusinessLogicProvider;
        Provider<WorkfileChecklistTabViewModel> provideWorkfileChecklistTabViewModelProvider;
        Provider<WorkfileController> provideWorkfileControllerProvider;
        private final UserComponentImpl userComponentImpl;
        Provider<VehicleOptionsService> vehicleOptionsServiceProvider;
        Provider<WorkFile> workFileProvider;
        private final WorkfileComponentImpl workfileComponentImpl = this;

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfilePhotosController workfilePhotosController) {
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileViewModel workfileViewModel) {
        }

        WorkfileComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl, WorkFile workFile, AppCompatActivity appCompatActivity, Job job) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
            initialize(workFile, appCompatActivity, job);
            initialize2(workFile, appCompatActivity, job);
        }

        ColorsListFactory colorsListFactory() {
            return new ColorsListFactory(this.userComponentImpl.provideResourceResolverProvider.get());
        }

        CameraFactory cameraFactory() {
            return new CameraFactory(this.userComponentImpl.bindClientFeatureServiceProvider.get());
        }

        private void initialize(WorkFile workFile, AppCompatActivity appCompatActivity, Job job) {
            dagger.internal.Factory factoryCreate = InstanceFactory.create(workFile);
            this.workFileProvider = factoryCreate;
            this.provideTasksServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideTasksServiceFactory.create(factoryCreate, this.userComponentImpl.bindTasksServiceFactoryProvider, this.userComponentImpl.appViewModelProvider));
            this.activityProvider = InstanceFactory.create(appCompatActivity);
            this.provideVehicleTabViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideVehicleTabViewModelFactoryFactory.create(this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workFileProvider, this.authenticatedActivityComponentImpl.provideUSStatesProvider, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider));
            this.provideWorkfileBusinessLogicProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory.create(this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workFileProvider));
            this.provideEstimatingServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory.create(this.workFileProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.eaaSSessionAlertViewControllerProvider = EaaSSessionAlertViewController_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.provideEstimatingServiceProvider, this.authenticatedActivityComponentImpl.providePermissionManagerProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.keyboardManagerProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.authenticatedActivityComponentImpl.busyIndicatorProvider, this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider);
            this.vehicleOptionsServiceProvider = VehicleOptionsService_Factory.create(this.provideEstimatingServiceProvider, this.userComponentImpl.estimatingApiProvider);
            this.provideWorkFileViewModelProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkFileViewModelFactory.create(this.userComponentImpl.bindReferenceDataServiceProvider, this.provideTasksServiceProvider, this.userComponentImpl.provideCxpQuickChatRestApiProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.authorizationServiceImplProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideResourceResolverProvider, this.appComponentImpl.bindDateFormatProvider, this.provideVehicleTabViewModelFactoryProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.workFileProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideGsonProvider, this.appComponentImpl.analyticsServiceProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.provideWorkfileBusinessLogicProvider, this.eaaSSessionAlertViewControllerProvider, this.vehicleOptionsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.provideFileSystemCacheProvider, this.provideEstimatingServiceProvider, this.userComponentImpl.buildSheetUtilProvider, this.userComponentImpl.provideTotalLossServiceProvider));
            Provider<EstimateControllerFactory> provider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideEstimateControllerFactoryFactory.create(this.workFileProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.provideAssetManagerProvider, this.userComponentImpl.provideUserSettingsServiceProvider));
            this.provideEstimateControllerFactoryProvider = provider;
            Provider<IEstimateController> provider2 = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideEstimateControllerFactory.create(provider));
            this.provideEstimateControllerProvider = provider2;
            EstimateViewModel_Factory_Factory estimateViewModel_Factory_FactoryCreate = EstimateViewModel_Factory_Factory.create(provider2, this.provideWorkFileViewModelProvider);
            this.factoryProvider = estimateViewModel_Factory_FactoryCreate;
            this.bindEstimateViewModelFactoryProvider = DoubleCheck.provider((Provider) estimateViewModel_Factory_FactoryCreate);
            this.providePartsViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvidePartsViewModelFactoryFactory.create(this.provideEstimateControllerProvider, this.provideWorkFileViewModelProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.userComponentImpl.provideResourceResolverProvider, this.workFileProvider));
            this.providePhotosTabViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvidePhotosTabViewModelFactoryFactory.create(this.workFileProvider, this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider));
            this.photoProcessorImplProvider = DoubleCheck.provider((Provider) PhotoProcessorImpl_Factory.create(this.appComponentImpl.bindAppContextProvider, this.userComponentImpl.attachmentProcessorProvider));
            Provider<IWorkfilePhotoManager> provider3 = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvidePhotosManagerFactory.create(this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideEventBusProvider, this.provideWorkfileBusinessLogicProvider, this.appComponentImpl.provideDispatcherProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.provideActivityLifecycleProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider));
            this.providePhotosManagerProvider = provider3;
            this.photoUploaderImplProvider = DoubleCheck.provider((Provider) PhotoUploaderImpl_Factory.create(provider3, this.provideWorkfileBusinessLogicProvider));
            this.provideWorkfileControllerProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory.create(this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.provideWorkFileViewModelProvider, this.provideWorkfileBusinessLogicProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.provideOverviewViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideOverviewViewModelFactoryFactory.create(this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.provideCxpQuickChatRestApiProvider, this.appComponentImpl.authorizationServiceImplProvider, this.userComponentImpl.appViewModelProvider));
            PhotoCaptureControllerFactory_Factory photoCaptureControllerFactory_FactoryCreate = PhotoCaptureControllerFactory_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.providePhotosManagerProvider, this.userComponentImpl.attachmentProcessorProvider);
            this.photoCaptureControllerFactoryProvider = photoCaptureControllerFactory_FactoryCreate;
            this.bindWorkfilePhotoCaptureControllerFactoryProvider = DoubleCheck.provider((Provider) photoCaptureControllerFactory_FactoryCreate);
            Provider<WorkOrdersSettings> provider4 = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideWorkOrdersSettingsFactory.create(this.userComponentImpl.appViewModelProvider));
            this.provideWorkOrdersSettingsProvider = provider4;
            this.provideWorkOrdersViewModelProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideWorkOrdersViewModelFactory.create(this.provideEstimateControllerProvider, provider4, this.userComponentImpl.bindWorkfileServiceProvider, this.provideWorkFileViewModelProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideResourceResolverProvider));
            this.provideNotesViewModelProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideNotesViewModelFactory.create(this.provideWorkFileViewModelProvider));
        }

        private void initialize2(WorkFile workFile, AppCompatActivity appCompatActivity, Job job) {
            this.provideRepairPlanViewModelProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideRepairPlanViewModelFactory.create(this.provideWorkFileViewModelProvider));
            this.provideWorkfileChecklistTabViewModelProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideWorkfileChecklistTabViewModelFactory.create(this.provideWorkFileViewModelProvider, this.appComponentImpl.authorizationServiceImplProvider, this.appComponentImpl.provideEventBusProvider, this.appComponentImpl.bindDateFormatProvider, this.workFileProvider));
            this.parentJobProvider = InstanceFactory.create(job);
            this.provideSopItemDetailServiceProvider = DoubleCheck.provider((Provider) WorkfileModule_Companion_ProvideSopItemDetailServiceFactory.create(this.appComponentImpl.attachmentServiceImplProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.appComponentImpl.analyticsServiceProvider, this.parentJobProvider, this.workFileProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileViewController workfileViewController) {
            injectWorkfileViewController(workfileViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileOverviewViewController workfileOverviewViewController) {
            injectWorkfileOverviewViewController(workfileOverviewViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileVehicleViewController workfileVehicleViewController) {
            injectWorkfileVehicleViewController(workfileVehicleViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileVehicleOptionViewController workfileVehicleOptionViewController) {
            injectWorkfileVehicleOptionViewController(workfileVehicleOptionViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfilePhotosTabViewController workfilePhotosTabViewController) {
            injectWorkfilePhotosTabViewController(workfilePhotosTabViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(PartsViewController partsViewController) {
            injectPartsViewController(partsViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(EstimateViewController estimateViewController) {
            injectEstimateViewController(estimateViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkOrdersViewController workOrdersViewController) {
            injectWorkOrdersViewController(workOrdersViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileTasksTabViewController workfileTasksTabViewController) {
            injectWorkfileTasksTabViewController(workfileTasksTabViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileNotesTabViewController workfileNotesTabViewController) {
            injectWorkfileNotesTabViewController(workfileNotesTabViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkFileRepairPlanViewController workFileRepairPlanViewController) {
            injectWorkFileRepairPlanViewController(workFileRepairPlanViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileChecklistTabViewController workfileChecklistTabViewController) {
            injectWorkfileChecklistTabViewController(workfileChecklistTabViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(ChecklistSummaryViewController checklistSummaryViewController) {
            injectChecklistSummaryViewController(checklistSummaryViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(ChecklistPhotoCaptureController checklistPhotoCaptureController) {
            injectChecklistPhotoCaptureController(checklistPhotoCaptureController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(PhotoCaptureController photoCaptureController) {
            injectPhotoCaptureController(photoCaptureController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(ChecklistSopItemsListModel checklistSopItemsListModel) {
            injectChecklistSopItemsListModel(checklistSopItemsListModel);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(ChecklistFilterModel checklistFilterModel) {
            injectChecklistFilterModel(checklistFilterModel);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(PhotoViewerLauncher photoViewerLauncher) {
            injectPhotoViewerLauncher(photoViewerLauncher);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
            injectWorkfilePhotoCaptureController(workfilePhotoCaptureController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileMenuViewController workfileMenuViewController) {
            injectWorkfileMenuViewController(workfileMenuViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(WorkfileMenuActionsHandler workfileMenuActionsHandler) {
            injectWorkfileMenuActionsHandler(workfileMenuActionsHandler);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(ChecklistMenuActionsHandler checklistMenuActionsHandler) {
            injectChecklistMenuActionsHandler(checklistMenuActionsHandler);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(MenuPhotoCaptureViewController menuPhotoCaptureViewController) {
            injectMenuPhotoCaptureViewController(menuPhotoCaptureViewController);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(JumpstartActivity jumpstartActivity) {
            injectJumpstartActivity(jumpstartActivity);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(TotalLossActivity totalLossActivity) {
            injectTotalLossActivity(totalLossActivity);
        }

        @Override // com.cccis.cccone.views.workFile.WorkfileComponent
        public void inject(TLValuationRequestActivity tLValuationRequestActivity) {
            injectTLValuationRequestActivity(tLValuationRequestActivity);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private WorkfileViewController injectWorkfileViewController(WorkfileViewController workfileViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileViewController_MembersInjector.injectViewModel(workfileViewController, this.provideWorkFileViewModelProvider.get());
            WorkfileViewController_MembersInjector.injectAppViewModel(workfileViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfileViewController_MembersInjector.injectAnalytic(workfileViewController, this.appComponentImpl.analyticsService);
            WorkfileViewController_MembersInjector.injectAuthorizationService(workfileViewController, this.appComponentImpl.authorizationServiceImplProvider.get());
            WorkfileViewController_MembersInjector.injectAuthenticationResponseProvider(workfileViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            WorkfileViewController_MembersInjector.injectEstimateViewModelFactory(workfileViewController, this.bindEstimateViewModelFactoryProvider.get());
            WorkfileViewController_MembersInjector.injectPartsViewModelFactory(workfileViewController, this.providePartsViewModelFactoryProvider.get());
            WorkfileViewController_MembersInjector.injectWorkfileBusinessLogic(workfileViewController, this.provideWorkfileBusinessLogicProvider.get());
            WorkfileViewController_MembersInjector.injectUserSettingsService(workfileViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            WorkfileViewController_MembersInjector.injectPhotosTabViewModelFactory(workfileViewController, this.providePhotosTabViewModelFactoryProvider.get());
            WorkfileViewController_MembersInjector.injectClientFeatureService(workfileViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            WorkfileViewController_MembersInjector.injectRepairMethodsCache(workfileViewController, this.appComponentImpl.providesRepairMethodsCacheProvider.get());
            WorkfileViewController_MembersInjector.injectNetworkConnectivityService(workfileViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            WorkfileViewController_MembersInjector.injectGson(workfileViewController, this.appComponentImpl.provideGsonProvider.get());
            WorkfileViewController_MembersInjector.injectEstimatingSessionManager(workfileViewController, this.userComponentImpl.provideEstimatingSessionManagerProvider.get());
            WorkfileViewController_MembersInjector.injectEstimatingService(workfileViewController, this.provideEstimatingServiceProvider.get());
            WorkfileViewController_MembersInjector.injectPhotoProcessor(workfileViewController, this.photoProcessorImplProvider.get());
            WorkfileViewController_MembersInjector.injectPhotoUploader(workfileViewController, this.photoUploaderImplProvider.get());
            WorkfileViewController_MembersInjector.injectWorkfileLockPromptProvider(workfileViewController, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            WorkfileViewController_MembersInjector.injectWorkfileController(workfileViewController, this.provideWorkfileControllerProvider.get());
            return workfileViewController;
        }

        private WorkfileOverviewViewController injectWorkfileOverviewViewController(WorkfileOverviewViewController workfileOverviewViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileOverviewViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileOverviewViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileOverviewViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileOverviewViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileOverviewViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileOverviewViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileOverviewViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectWorkFileViewModel(workfileOverviewViewController, this.provideWorkFileViewModelProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectViewModelProducer(workfileOverviewViewController, this.provideOverviewViewModelFactoryProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectLauncher(workfileOverviewViewController, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectLoader(workfileOverviewViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectAttachmentResolver(workfileOverviewViewController, this.userComponentImpl.provideUrlResolverProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectAuthorizationService(workfileOverviewViewController, this.appComponentImpl.authorizationServiceImplProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectClientFeatureService(workfileOverviewViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectDispatcher(workfileOverviewViewController, this.appComponentImpl.provideDispatcherProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectPhotoCaptureControllerFactory(workfileOverviewViewController, this.bindWorkfilePhotoCaptureControllerFactoryProvider.get());
            WorkfileOverviewViewController_MembersInjector.injectWorkfileRepository(workfileOverviewViewController, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            return workfileOverviewViewController;
        }

        private WorkfileVehicleViewController injectWorkfileVehicleViewController(WorkfileVehicleViewController workfileVehicleViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileVehicleViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileVehicleViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileVehicleViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileVehicleViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileVehicleViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileVehicleViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileVehicleViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectUiNavigator(workfileVehicleViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectLoader(workfileVehicleViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectResolver(workfileVehicleViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectAttachmentResolver(workfileVehicleViewController, this.userComponentImpl.provideUrlResolverProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectColorsListFactory(workfileVehicleViewController, colorsListFactory());
            WorkfileVehicleViewController_MembersInjector.injectClientFeatureService(workfileVehicleViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectDispatcher(workfileVehicleViewController, this.appComponentImpl.provideDispatcherProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectPhotoCaptureControllerFactory(workfileVehicleViewController, this.bindWorkfilePhotoCaptureControllerFactoryProvider.get());
            WorkfileVehicleViewController_MembersInjector.injectWorkfileViewModel(workfileVehicleViewController, this.provideWorkFileViewModelProvider.get());
            return workfileVehicleViewController;
        }

        private WorkfileVehicleOptionViewController injectWorkfileVehicleOptionViewController(WorkfileVehicleOptionViewController workfileVehicleOptionViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileVehicleOptionViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileVehicleOptionViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileVehicleOptionViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileVehicleOptionViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileVehicleOptionViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileVehicleOptionViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileVehicleOptionViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileVehicleOptionViewController_MembersInjector.injectUiNavigator(workfileVehicleOptionViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            WorkfileVehicleOptionViewController_MembersInjector.injectAppViewModel(workfileVehicleOptionViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfileVehicleOptionViewController_MembersInjector.injectBuildSheetUtil(workfileVehicleOptionViewController, this.userComponentImpl.buildSheetUtilProvider.get());
            return workfileVehicleOptionViewController;
        }

        private WorkfilePhotosTabViewController injectWorkfilePhotosTabViewController(WorkfilePhotosTabViewController workfilePhotosTabViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfilePhotosTabViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfilePhotosTabViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectLauncher(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectLoader(workfilePhotosTabViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectAuthorizationService(workfilePhotosTabViewController, this.appComponentImpl.authorizationServiceImplProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectDispatcher(workfilePhotosTabViewController, this.appComponentImpl.provideDispatcherProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectPhotoCaptureControllerFactory(workfilePhotosTabViewController, this.bindWorkfilePhotoCaptureControllerFactoryProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectWorkfileViewModel(workfilePhotosTabViewController, this.provideWorkFileViewModelProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectAppViewModel(workfilePhotosTabViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectAttachmentResolver(workfilePhotosTabViewController, this.userComponentImpl.provideUrlResolverProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectSharedPref(workfilePhotosTabViewController, this.appComponentImpl.sharedPreferences);
            WorkfilePhotosTabViewController_MembersInjector.injectNetworkService(workfilePhotosTabViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            WorkfilePhotosTabViewController_MembersInjector.injectClientFeatureService(workfilePhotosTabViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return workfilePhotosTabViewController;
        }

        private PartsViewController injectPartsViewController(PartsViewController partsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(partsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(partsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(partsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(partsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(partsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(partsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(partsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            PartsViewController_MembersInjector.injectImageLoader(partsViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            return partsViewController;
        }

        private EstimateViewController injectEstimateViewController(EstimateViewController estimateViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(estimateViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(estimateViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(estimateViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(estimateViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(estimateViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(estimateViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(estimateViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            EstimateViewController_MembersInjector.injectWorkfileViewModel(estimateViewController, this.provideWorkFileViewModelProvider.get());
            EstimateViewController_MembersInjector.injectDispatcher(estimateViewController, this.appComponentImpl.provideDispatcherProvider.get());
            EstimateViewController_MembersInjector.injectImageLoader(estimateViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            EstimateViewController_MembersInjector.injectAppViewModel(estimateViewController, this.userComponentImpl.appViewModelProvider.get());
            EstimateViewController_MembersInjector.injectClientFeatureService(estimateViewController, this.userComponentImpl.clientFeatureService());
            EstimateViewController_MembersInjector.injectWorkfileBusinessLogic(estimateViewController, this.provideWorkfileBusinessLogicProvider.get());
            EstimateViewController_MembersInjector.injectConnectivityService(estimateViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            EstimateViewController_MembersInjector.injectPendoService(estimateViewController, this.appComponentImpl.pendoService);
            EstimateViewController_MembersInjector.injectJsPerfTracer(estimateViewController, this.userComponentImpl.provideJumpstartPerfTracerProvider.get());
            EstimateViewController_MembersInjector.injectClaimOfficeImpactPoints(estimateViewController, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            return estimateViewController;
        }

        private WorkOrdersViewController injectWorkOrdersViewController(WorkOrdersViewController workOrdersViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workOrdersViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workOrdersViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workOrdersViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workOrdersViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workOrdersViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workOrdersViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workOrdersViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkOrdersViewController_MembersInjector.injectViewModel(workOrdersViewController, this.provideWorkOrdersViewModelProvider.get());
            WorkOrdersViewController_MembersInjector.injectAnalytics(workOrdersViewController, this.appComponentImpl.analyticsService);
            return workOrdersViewController;
        }

        private WorkfileTasksTabViewController injectWorkfileTasksTabViewController(WorkfileTasksTabViewController workfileTasksTabViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileTasksTabViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileTasksTabViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileTasksTabViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileTasksTabViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileTasksTabViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileTasksTabViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileTasksTabViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileTasksTabViewController_MembersInjector.injectAnalytics(workfileTasksTabViewController, this.appComponentImpl.analyticsService);
            WorkfileTasksTabViewController_MembersInjector.injectResolver(workfileTasksTabViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            WorkfileTasksTabViewController_MembersInjector.injectAppViewModel(workfileTasksTabViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfileTasksTabViewController_MembersInjector.injectTasksService(workfileTasksTabViewController, this.provideTasksServiceProvider.get());
            return workfileTasksTabViewController;
        }

        private WorkfileNotesTabViewController injectWorkfileNotesTabViewController(WorkfileNotesTabViewController workfileNotesTabViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileNotesTabViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileNotesTabViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileNotesTabViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileNotesTabViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileNotesTabViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileNotesTabViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileNotesTabViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileNotesTabViewController_MembersInjector.injectViewModel(workfileNotesTabViewController, this.provideNotesViewModelProvider.get());
            WorkfileNotesTabViewController_MembersInjector.injectAppViewModel(workfileNotesTabViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfileNotesTabViewController_MembersInjector.injectNavigator(workfileNotesTabViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            WorkfileNotesTabViewController_MembersInjector.injectResolver(workfileNotesTabViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            return workfileNotesTabViewController;
        }

        private WorkFileRepairPlanViewController injectWorkFileRepairPlanViewController(WorkFileRepairPlanViewController workFileRepairPlanViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workFileRepairPlanViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workFileRepairPlanViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workFileRepairPlanViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workFileRepairPlanViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workFileRepairPlanViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workFileRepairPlanViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workFileRepairPlanViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkFileRepairPlanViewController_MembersInjector.injectViewModel(workFileRepairPlanViewController, this.provideRepairPlanViewModelProvider.get());
            return workFileRepairPlanViewController;
        }

        private WorkfileChecklistTabViewController injectWorkfileChecklistTabViewController(WorkfileChecklistTabViewController workfileChecklistTabViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileChecklistTabViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileChecklistTabViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileChecklistTabViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileChecklistTabViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileChecklistTabViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileChecklistTabViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileChecklistTabViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileChecklistTabViewController_MembersInjector.injectAppViewModel(workfileChecklistTabViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfileChecklistTabViewController_MembersInjector.injectUserSettingsService(workfileChecklistTabViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            WorkfileChecklistTabViewController_MembersInjector.injectTasksService(workfileChecklistTabViewController, this.provideTasksServiceProvider.get());
            WorkfileChecklistTabViewController_MembersInjector.injectResolver(workfileChecklistTabViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            WorkfileChecklistTabViewController_MembersInjector.injectWorkfileRepository(workfileChecklistTabViewController, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            return workfileChecklistTabViewController;
        }

        private ChecklistSummaryViewController injectChecklistSummaryViewController(ChecklistSummaryViewController checklistSummaryViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(checklistSummaryViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(checklistSummaryViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(checklistSummaryViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(checklistSummaryViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(checklistSummaryViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(checklistSummaryViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(checklistSummaryViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            ChecklistSummaryViewController_MembersInjector.injectChecklistViewModel(checklistSummaryViewController, this.provideWorkfileChecklistTabViewModelProvider.get());
            ChecklistSummaryViewController_MembersInjector.injectSopItemsService(checklistSummaryViewController, this.provideSopItemDetailServiceProvider.get());
            ChecklistSummaryViewController_MembersInjector.injectNetworkService(checklistSummaryViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            ChecklistSummaryViewController_MembersInjector.injectEventBus(checklistSummaryViewController, this.appComponentImpl.provideEventBusProvider.get());
            return checklistSummaryViewController;
        }

        private ChecklistPhotoCaptureController injectChecklistPhotoCaptureController(ChecklistPhotoCaptureController checklistPhotoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(checklistPhotoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(checklistPhotoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            ChecklistPhotoCaptureController_MembersInjector.injectAttachmentService(checklistPhotoCaptureController, this.appComponentImpl.attachmentServiceImplProvider.get());
            ChecklistPhotoCaptureController_MembersInjector.injectWorkfilePhotoManager(checklistPhotoCaptureController, this.providePhotosManagerProvider.get());
            ChecklistPhotoCaptureController_MembersInjector.injectClientFeatureService(checklistPhotoCaptureController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return checklistPhotoCaptureController;
        }

        private PhotoCaptureController injectPhotoCaptureController(PhotoCaptureController photoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(photoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(photoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(photoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(photoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(photoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(photoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(photoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            PhotoCaptureController_MembersInjector.injectAttachmentProcessor(photoCaptureController, this.userComponentImpl.attachmentProcessorProvider.get());
            PhotoCaptureController_MembersInjector.injectAttachmentService(photoCaptureController, this.appComponentImpl.attachmentServiceImplProvider.get());
            PhotoCaptureController_MembersInjector.injectCameraFactory(photoCaptureController, cameraFactory());
            PhotoCaptureController_MembersInjector.injectCameraParamCache(photoCaptureController, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            return photoCaptureController;
        }

        private ChecklistSopItemsListModel injectChecklistSopItemsListModel(ChecklistSopItemsListModel checklistSopItemsListModel) {
            ChecklistSopItemsListModel_MembersInjector.injectAppDialog(checklistSopItemsListModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ChecklistSopItemsListModel_MembersInjector.injectWorkfileRepository(checklistSopItemsListModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            ChecklistSopItemsListModel_MembersInjector.injectWorkfileBusinessLogic(checklistSopItemsListModel, this.provideWorkfileBusinessLogicProvider.get());
            return checklistSopItemsListModel;
        }

        private ChecklistFilterModel injectChecklistFilterModel(ChecklistFilterModel checklistFilterModel) {
            ChecklistFilterModel_MembersInjector.injectEventBus(checklistFilterModel, this.appComponentImpl.provideEventBusProvider.get());
            return checklistFilterModel;
        }

        private PhotoViewerLauncher injectPhotoViewerLauncher(PhotoViewerLauncher photoViewerLauncher) {
            ActivityViewController_MembersInjector.injectPermissionManager(photoViewerLauncher, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(photoViewerLauncher, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(photoViewerLauncher, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(photoViewerLauncher, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(photoViewerLauncher, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(photoViewerLauncher, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(photoViewerLauncher, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            PhotoViewerLauncher_MembersInjector.injectWorkfileBusinessLogic(photoViewerLauncher, this.provideWorkfileBusinessLogicProvider.get());
            PhotoViewerLauncher_MembersInjector.injectWorkfileRepository(photoViewerLauncher, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            PhotoViewerLauncher_MembersInjector.injectWorkfileViewModel(photoViewerLauncher, this.provideWorkFileViewModelProvider.get());
            PhotoViewerLauncher_MembersInjector.injectAppViewModel(photoViewerLauncher, this.userComponentImpl.appViewModelProvider.get());
            PhotoViewerLauncher_MembersInjector.injectClientFeatureService(photoViewerLauncher, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return photoViewerLauncher;
        }

        private WorkfilePhotoCaptureController injectWorkfilePhotoCaptureController(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfilePhotoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfilePhotoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectNetworkConnectivityService(workfilePhotoCaptureController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectWorkfileViewModel(workfilePhotoCaptureController, this.provideWorkFileViewModelProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectWorkfileBusinessLogic(workfilePhotoCaptureController, this.provideWorkfileBusinessLogicProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectCameraFactory(workfilePhotoCaptureController, cameraFactory());
            WorkfilePhotoCaptureController_MembersInjector.injectAppViewModel(workfilePhotoCaptureController, this.userComponentImpl.appViewModelProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectSharedPref(workfilePhotoCaptureController, this.appComponentImpl.sharedPreferences);
            WorkfilePhotoCaptureController_MembersInjector.injectCameraParamCache(workfilePhotoCaptureController, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectGson(workfilePhotoCaptureController, this.appComponentImpl.provideGsonProvider.get());
            return workfilePhotoCaptureController;
        }

        private WorkfileMenuViewController injectWorkfileMenuViewController(WorkfileMenuViewController workfileMenuViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileMenuViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileMenuViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileMenuViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileMenuViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileMenuViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileMenuViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileMenuViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileMenuViewController_MembersInjector.injectLauncher(workfileMenuViewController, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            return workfileMenuViewController;
        }

        private WorkfileMenuActionsHandler injectWorkfileMenuActionsHandler(WorkfileMenuActionsHandler workfileMenuActionsHandler) {
            WorkfileMenuActionsHandler_MembersInjector.injectAnalyticsService(workfileMenuActionsHandler, this.appComponentImpl.analyticsService);
            WorkfileMenuActionsHandler_MembersInjector.injectEventBus(workfileMenuActionsHandler, this.appComponentImpl.provideEventBusProvider.get());
            WorkfileMenuActionsHandler_MembersInjector.injectUiNavigator(workfileMenuActionsHandler, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            WorkfileMenuActionsHandler_MembersInjector.injectClientFeatureService(workfileMenuActionsHandler, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            WorkfileMenuActionsHandler_MembersInjector.injectReferenceDataService(workfileMenuActionsHandler, this.userComponentImpl.bindReferenceDataServiceProvider.get());
            WorkfileMenuActionsHandler_MembersInjector.injectWorkfileViewModel(workfileMenuActionsHandler, this.provideWorkFileViewModelProvider.get());
            WorkfileMenuActionsHandler_MembersInjector.injectAppViewModel(workfileMenuActionsHandler, this.userComponentImpl.appViewModelProvider.get());
            WorkfileMenuActionsHandler_MembersInjector.injectWorkfileBusinessLogic(workfileMenuActionsHandler, this.provideWorkfileBusinessLogicProvider.get());
            return workfileMenuActionsHandler;
        }

        private ChecklistMenuActionsHandler injectChecklistMenuActionsHandler(ChecklistMenuActionsHandler checklistMenuActionsHandler) {
            ChecklistMenuActionsHandler_MembersInjector.injectAnalyticsService(checklistMenuActionsHandler, this.appComponentImpl.analyticsService);
            ChecklistMenuActionsHandler_MembersInjector.injectEventBus(checklistMenuActionsHandler, this.appComponentImpl.provideEventBusProvider.get());
            ChecklistMenuActionsHandler_MembersInjector.injectWorkfileRepository(checklistMenuActionsHandler, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            ChecklistMenuActionsHandler_MembersInjector.injectWorkfileViewModel(checklistMenuActionsHandler, this.provideWorkFileViewModelProvider.get());
            ChecklistMenuActionsHandler_MembersInjector.injectService(checklistMenuActionsHandler, this.provideSopItemDetailServiceProvider.get());
            ChecklistMenuActionsHandler_MembersInjector.injectAppDialog(checklistMenuActionsHandler, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ChecklistMenuActionsHandler_MembersInjector.injectNetworkService(checklistMenuActionsHandler, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            ChecklistMenuActionsHandler_MembersInjector.injectPermissionManager(checklistMenuActionsHandler, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            return checklistMenuActionsHandler;
        }

        private MenuPhotoCaptureViewController injectMenuPhotoCaptureViewController(MenuPhotoCaptureViewController menuPhotoCaptureViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(menuPhotoCaptureViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(menuPhotoCaptureViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(menuPhotoCaptureViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(menuPhotoCaptureViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(menuPhotoCaptureViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(menuPhotoCaptureViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(menuPhotoCaptureViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            MenuPhotoCaptureViewController_MembersInjector.injectNetworkService(menuPhotoCaptureViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            MenuPhotoCaptureViewController_MembersInjector.injectPhotoCaptureControllerFactory(menuPhotoCaptureViewController, this.bindWorkfilePhotoCaptureControllerFactoryProvider.get());
            return menuPhotoCaptureViewController;
        }

        private JumpstartActivity injectJumpstartActivity(JumpstartActivity jumpstartActivity) {
            BaseActivity_MembersInjector.injectAppDialog(jumpstartActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(jumpstartActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(jumpstartActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(jumpstartActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(jumpstartActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            JumpstartActivity_MembersInjector.injectAppViewModel(jumpstartActivity, this.userComponentImpl.appViewModelProvider.get());
            JumpstartActivity_MembersInjector.injectEventBus(jumpstartActivity, this.appComponentImpl.provideEventBusProvider.get());
            JumpstartActivity_MembersInjector.injectUserSettingsService(jumpstartActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            JumpstartActivity_MembersInjector.injectOktaService(jumpstartActivity, this.appComponentImpl.oktaServiceProvider.get());
            JumpstartActivity_MembersInjector.injectNetworkConnectivityService(jumpstartActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            JumpstartActivity_MembersInjector.injectAssetManager(jumpstartActivity, this.appComponentImpl.provideAssetManagerProvider.get());
            JumpstartActivity_MembersInjector.injectClaimOfficeImpactPoints(jumpstartActivity, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            JumpstartActivity_MembersInjector.injectSvgCache(jumpstartActivity, this.appComponentImpl.provideSVGCacheProvider.get());
            JumpstartActivity_MembersInjector.injectSvgRestApi(jumpstartActivity, this.userComponentImpl.provideSVGRestApiProvider.get());
            JumpstartActivity_MembersInjector.injectWorkfileLockPromptProvider(jumpstartActivity, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            return jumpstartActivity;
        }

        private TotalLossActivity injectTotalLossActivity(TotalLossActivity totalLossActivity) {
            BaseActivity_MembersInjector.injectAppDialog(totalLossActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(totalLossActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(totalLossActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(totalLossActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(totalLossActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            TotalLossActivity_MembersInjector.injectAppViewModel(totalLossActivity, this.userComponentImpl.appViewModelProvider.get());
            TotalLossActivity_MembersInjector.injectEventBus(totalLossActivity, this.appComponentImpl.provideEventBusProvider.get());
            TotalLossActivity_MembersInjector.injectNetworkConnectivityService(totalLossActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            TotalLossActivity_MembersInjector.injectUserSettingsService(totalLossActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            TotalLossActivity_MembersInjector.injectSharedPreferences(totalLossActivity, this.appComponentImpl.sharedPreferences);
            TotalLossActivity_MembersInjector.injectClientFeatureService(totalLossActivity, this.userComponentImpl.clientFeatureService());
            TotalLossActivity_MembersInjector.injectClaimOfficeImpactPoints(totalLossActivity, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            return totalLossActivity;
        }

        private TLValuationRequestActivity injectTLValuationRequestActivity(TLValuationRequestActivity tLValuationRequestActivity) {
            BaseActivity_MembersInjector.injectAppDialog(tLValuationRequestActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(tLValuationRequestActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(tLValuationRequestActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(tLValuationRequestActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(tLValuationRequestActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            return tLValuationRequestActivity;
        }
    }

    private static final class FastIdComponentImpl implements FastIdComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl;
        private final FastIdComponentImpl fastIdComponentImpl = this;
        private final UserComponentImpl userComponentImpl;

        FastIdComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.authenticatedViewControllerComponentImpl = authenticatedViewControllerComponentImpl;
        }

        CameraManager cameraManager() {
            return VideoCaptureModule_Companion_ProvideCameraManagerFactory.provideCameraManager(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.appComponentImpl.provideEventBusProvider.get());
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.fastId.FastIdComponent
        public void inject(FastIdScannerViewController fastIdScannerViewController) {
            injectFastIdScannerViewController(fastIdScannerViewController);
        }

        @Override // com.cccis.cccone.views.fastId.FastIdComponent
        public void inject(VideoCaptureViewController videoCaptureViewController) {
            injectVideoCaptureViewController(videoCaptureViewController);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private FastIdScannerViewController injectFastIdScannerViewController(FastIdScannerViewController fastIdScannerViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdScannerViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdScannerViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdScannerViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdScannerViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdScannerViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            FastIdScannerViewController_MembersInjector.injectHapticFeedback(fastIdScannerViewController, this.appComponentImpl.bindVibrateBeepManagerProvider.get());
            FastIdScannerViewController_MembersInjector.injectViewModel(fastIdScannerViewController, this.authenticatedViewControllerComponentImpl.fastIdViewModel());
            FastIdScannerViewController_MembersInjector.injectWorkfileLauncher(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindWorkFileLauncherProvider.get());
            FastIdScannerViewController_MembersInjector.injectUiNavigator(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            FastIdScannerViewController_MembersInjector.injectSharedStateManger(fastIdScannerViewController, this.appComponentImpl.sharedStateManager);
            return fastIdScannerViewController;
        }

        private VideoCaptureViewController injectVideoCaptureViewController(VideoCaptureViewController videoCaptureViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(videoCaptureViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(videoCaptureViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(videoCaptureViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(videoCaptureViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(videoCaptureViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(videoCaptureViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(videoCaptureViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            VideoCaptureViewController_MembersInjector.injectCameraManager(videoCaptureViewController, cameraManager());
            VideoCaptureViewController_MembersInjector.injectEventBus(videoCaptureViewController, this.appComponentImpl.provideEventBusProvider.get());
            return videoCaptureViewController;
        }
    }

    private static final class AuthenticatedViewControllerComponentImpl implements AuthenticatedViewControllerComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final AuthenticatedViewControllerComponentImpl authenticatedViewControllerComponentImpl = this;
        private final UserComponentImpl userComponentImpl;

        AuthenticatedViewControllerComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, IActivityViewController<?, ?> iActivityViewController) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
        }

        NavigationHubViewModel navigationHubViewModel() {
            return new NavigationHubViewModel(this.userComponentImpl.appViewModelProvider.get(), this.userComponentImpl.bindReferenceDataServiceProvider.get());
        }

        Biometrics biometrics() {
            return new Biometrics(this.appComponentImpl.provideLocalAuthenticationServiceProvider.get(), this.appComponentImpl.applicationSettingsService);
        }

        PhotoTimeStampSettingItem photoTimeStampSettingItem() {
            return new PhotoTimeStampSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        PhotoSaveCopyToGallerySettingItem photoSaveCopyToGallerySettingItem() {
            return new PhotoSaveCopyToGallerySettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get(), this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get(), this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
        }

        BiometricAuthenticationSettingItem biometricAuthenticationSettingItem() {
            return new BiometricAuthenticationSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.appComponentImpl.applicationSettingsService, biometrics());
        }

        ChecklistSpanishSettingItem checklistSpanishSettingItem() {
            return new ChecklistSpanishSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.appViewModelProvider.get());
        }

        DiagnosticsMockDataSettingItem diagnosticsMockDataSettingItem() {
            return new DiagnosticsMockDataSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        JumpStartMockDataSettingItem jumpStartMockDataSettingItem() {
            return new JumpStartMockDataSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        JumpStartDebugDataSettingItem jumpStartDebugDataSettingItem() {
            return new JumpStartDebugDataSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        RepairMethodsSettingItem repairMethodsSettingItem() {
            return new RepairMethodsSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        ErrorReportSettingItem errorReportSettingItem() {
            return new ErrorReportSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.appComponentImpl.applicationSettingsService);
        }

        HttpInterceptorSettingItem httpInterceptorSettingItem() {
            return new HttpInterceptorSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        MockContractorPayStatementSettingItem mockContractorPayStatementSettingItem() {
            return new MockContractorPayStatementSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        FusionAICameraShutterSettingItem fusionAICameraShutterSettingItem() {
            return new FusionAICameraShutterSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        TimeCardMockDataSettingItem timeCardMockDataSettingItem() {
            return new TimeCardMockDataSettingItem(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.userComponentImpl.provideUserSettingsServiceProvider.get());
        }

        SettingsViewModel settingsViewModel() {
            return new SettingsViewModel(this.userComponentImpl.appViewModelProvider.get(), biometrics(), this.userComponentImpl.bindClientFeatureServiceProvider.get(), photoTimeStampSettingItem(), photoSaveCopyToGallerySettingItem(), biometricAuthenticationSettingItem(), checklistSpanishSettingItem(), diagnosticsMockDataSettingItem(), jumpStartMockDataSettingItem(), jumpStartDebugDataSettingItem(), repairMethodsSettingItem(), errorReportSettingItem(), httpInterceptorSettingItem(), mockContractorPayStatementSettingItem(), fusionAICameraShutterSettingItem(), timeCardMockDataSettingItem());
        }

        BiometricAuthenticationViewModel biometricAuthenticationViewModel() {
            return new BiometricAuthenticationViewModel(this.appComponentImpl.bindAuthenticationServiceProvider.get(), biometrics(), this.appComponentImpl.provideLocalAuthenticationServiceProvider.get(), this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get(), this.appComponentImpl.passcodeServiceImplProvider.get(), this.appComponentImpl.authenticationErrorFactoryProvider.get(), this.appComponentImpl.authenticationResponseProviderImplProvider.get(), this.appComponentImpl.provideEventBusProvider.get(), this.appComponentImpl.oktaServiceProvider.get(), this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.appComponentImpl.clientInfo(), this.appComponentImpl.authenticationRequestFactoryProvider.get());
        }

        SSOViewModel sSOViewModel() {
            return new SSOViewModel(this.appComponentImpl.bindAuthenticationServiceProvider.get(), this.appComponentImpl.authenticationErrorFactoryProvider.get(), this.appComponentImpl.authenticationResponseProviderImplProvider.get(), this.appComponentImpl.authenticationRequestFactoryProvider.get(), this.appComponentImpl.provideEventBusProvider.get(), this.appComponentImpl.clientInfo(), this.appComponentImpl.oktaServiceProvider.get(), this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
        }

        PinCodeViewModel pinCodeViewModel() {
            return new PinCodeViewModel(this.appComponentImpl.bindAuthenticationServiceProvider.get(), this.appComponentImpl.authenticationErrorFactoryProvider.get(), this.appComponentImpl.authenticationResponseProviderImplProvider.get(), this.appComponentImpl.passcodeServiceImplProvider.get(), biometrics(), this.appComponentImpl.provideEventBusProvider.get(), this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.clientInfo(), this.appComponentImpl.oktaServiceProvider.get(), this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.appComponentImpl.authenticationRequestFactoryProvider.get());
        }

        KPIDashboardViewModel kPIDashboardViewModel() {
            return new KPIDashboardViewModel(this.userComponentImpl.appViewModelProvider.get(), this.userComponentImpl.bindReferenceDataServiceProvider.get(), this.userComponentImpl.provideWorkFileSearchRestApiProvider.get());
        }

        WorkfileService workfileService() {
            return new WorkfileService(this.userComponentImpl.provideWorkFileRestApiProvider.get(), this.userComponentImpl.provideMRUWorkfilesServiceProvider.get(), this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.bindClientFeatureServiceProvider.get());
        }

        FastIdViewModel fastIdViewModel() {
            return new FastIdViewModel(workfileService(), this.userComponentImpl.appViewModelProvider.get());
        }

        FastIdIntroViewModel fastIdIntroViewModel() {
            return new FastIdIntroViewModel(this.userComponentImpl.provideUserSettingsServiceProvider.get(), this.appComponentImpl.sharedStateManager);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(AppStartupViewController appStartupViewController) {
            injectAppStartupViewController(appStartupViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(IntroductionViewController introductionViewController) {
            injectIntroductionViewController(introductionViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(GetStartedIntroViewController getStartedIntroViewController) {
            injectGetStartedIntroViewController(getStartedIntroViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(CapturePhotosIntroViewController capturePhotosIntroViewController) {
            injectCapturePhotosIntroViewController(capturePhotosIntroViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(VinScanIntroViewController vinScanIntroViewController) {
            injectVinScanIntroViewController(vinScanIntroViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(ManageRepairsIntroViewController manageRepairsIntroViewController) {
            injectManageRepairsIntroViewController(manageRepairsIntroViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(ErrorReportViewController errorReportViewController) {
            injectErrorReportViewController(errorReportViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(MainLayoutViewController mainLayoutViewController) {
            injectMainLayoutViewController(mainLayoutViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(NavigationHubViewController navigationHubViewController) {
            injectNavigationHubViewController(navigationHubViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(LegalNavigationViewController legalNavigationViewController) {
            injectLegalNavigationViewController(legalNavigationViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(LegalViewController legalViewController) {
            injectLegalViewController(legalViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(LicenseViewController licenseViewController) {
            injectLicenseViewController(licenseViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(SettingsViewController settingsViewController) {
            injectSettingsViewController(settingsViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(BiometricAuthenticationUIViewController biometricAuthenticationUIViewController) {
            injectBiometricAuthenticationUIViewController(biometricAuthenticationUIViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(AuthenticationLayoutViewController authenticationLayoutViewController) {
            injectAuthenticationLayoutViewController(authenticationLayoutViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(PinCodeNavigationViewController pinCodeNavigationViewController) {
            injectPinCodeNavigationViewController(pinCodeNavigationViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(PinCodeViewController pinCodeViewController) {
            injectPinCodeViewController(pinCodeViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(BiometricAuthenticationSetupViewController biometricAuthenticationSetupViewController) {
            injectBiometricAuthenticationSetupViewController(biometricAuthenticationSetupViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(MyAccountPhotoViewController myAccountPhotoViewController) {
            injectMyAccountPhotoViewController(myAccountPhotoViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(DiagnosticViewController diagnosticViewController) {
            injectDiagnosticViewController(diagnosticViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(KPIDashboardViewController kPIDashboardViewController) {
            injectKPIDashboardViewController(kPIDashboardViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdScannerViewController fastIdScannerViewController) {
            injectFastIdScannerViewController(fastIdScannerViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdViewController fastIdViewController) {
            injectFastIdViewController(fastIdViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdIntroViewController fastIdIntroViewController) {
            injectFastIdIntroViewController(fastIdIntroViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdIntroCoverViewController fastIdIntroCoverViewController) {
            injectFastIdIntroCoverViewController(fastIdIntroCoverViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdIntroPrintViewController fastIdIntroPrintViewController) {
            injectFastIdIntroPrintViewController(fastIdIntroPrintViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdIntroScanViewController fastIdIntroScanViewController) {
            injectFastIdIntroScanViewController(fastIdIntroScanViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(FastIdIntroTapeViewController fastIdIntroTapeViewController) {
            injectFastIdIntroTapeViewController(fastIdIntroTapeViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController) {
            injectMyAccountPreviewPhotoViewController(myAccountPreviewPhotoViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(WorkfileLayoutViewController workfileLayoutViewController) {
            injectWorkfileLayoutViewController(workfileLayoutViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public void inject(WorkOrderDetailsViewController workOrderDetailsViewController) {
            injectWorkOrderDetailsViewController(workOrderDetailsViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public HomeComponent.Factory getHomeComponentFactory() {
            return new HomeComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public NavigationHubComponent.Factory getNavHubComponentFactory() {
            return new NavigationHubComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public WorkfileComponent.Factory getWorkfileComponentFactory() {
            return new WorkfileComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedViewControllerComponent
        public FastIdComponent.Factory getFastIdComponentFactory() {
            return new FastIdComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl, this.authenticatedViewControllerComponentImpl);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private AppStartupViewController injectAppStartupViewController(AppStartupViewController appStartupViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(appStartupViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(appStartupViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(appStartupViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(appStartupViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(appStartupViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(appStartupViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(appStartupViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            AppStartupViewController_MembersInjector.injectNavigator(appStartupViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            AppStartupViewController_MembersInjector.injectApplicationMigrationService(appStartupViewController, this.appComponentImpl.bindApplicationMigrationServiceProvider.get());
            AppStartupViewController_MembersInjector.injectAuthenticationResponseProvider(appStartupViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            AppStartupViewController_MembersInjector.injectAuthenticationService(appStartupViewController, this.appComponentImpl.bindAuthenticationServiceProvider.get());
            AppStartupViewController_MembersInjector.injectPasscodeService(appStartupViewController, this.appComponentImpl.passcodeServiceImplProvider.get());
            AppStartupViewController_MembersInjector.injectApplicationSettingsService(appStartupViewController, this.appComponentImpl.applicationSettingsService);
            AppStartupViewController_MembersInjector.injectAppStartupUtil(appStartupViewController, this.appComponentImpl.getAppStartupUtil());
            AppStartupViewController_MembersInjector.injectPreferences(appStartupViewController, this.appComponentImpl.sharedPreferences);
            return appStartupViewController;
        }

        private IntroductionViewController injectIntroductionViewController(IntroductionViewController introductionViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(introductionViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(introductionViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(introductionViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(introductionViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(introductionViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(introductionViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(introductionViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return introductionViewController;
        }

        private GetStartedIntroViewController injectGetStartedIntroViewController(GetStartedIntroViewController getStartedIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(getStartedIntroViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(getStartedIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(getStartedIntroViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(getStartedIntroViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(getStartedIntroViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(getStartedIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(getStartedIntroViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return getStartedIntroViewController;
        }

        private CapturePhotosIntroViewController injectCapturePhotosIntroViewController(CapturePhotosIntroViewController capturePhotosIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(capturePhotosIntroViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(capturePhotosIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(capturePhotosIntroViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(capturePhotosIntroViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(capturePhotosIntroViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(capturePhotosIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(capturePhotosIntroViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return capturePhotosIntroViewController;
        }

        private VinScanIntroViewController injectVinScanIntroViewController(VinScanIntroViewController vinScanIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(vinScanIntroViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(vinScanIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(vinScanIntroViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(vinScanIntroViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(vinScanIntroViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(vinScanIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(vinScanIntroViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return vinScanIntroViewController;
        }

        private ManageRepairsIntroViewController injectManageRepairsIntroViewController(ManageRepairsIntroViewController manageRepairsIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(manageRepairsIntroViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(manageRepairsIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(manageRepairsIntroViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(manageRepairsIntroViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(manageRepairsIntroViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(manageRepairsIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(manageRepairsIntroViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return manageRepairsIntroViewController;
        }

        private ErrorReportViewController injectErrorReportViewController(ErrorReportViewController errorReportViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorReportViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorReportViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorReportViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorReportViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorReportViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorReportViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorReportViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorReportViewController;
        }

        private MainLayoutViewController injectMainLayoutViewController(MainLayoutViewController mainLayoutViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(mainLayoutViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(mainLayoutViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(mainLayoutViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(mainLayoutViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(mainLayoutViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(mainLayoutViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(mainLayoutViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            MainLayoutViewController_MembersInjector.injectUiNavigator(mainLayoutViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            MainLayoutViewController_MembersInjector.injectPasscodeService(mainLayoutViewController, this.appComponentImpl.passcodeServiceImplProvider.get());
            MainLayoutViewController_MembersInjector.injectAuthenticationService(mainLayoutViewController, this.appComponentImpl.bindAuthenticationServiceProvider.get());
            MainLayoutViewController_MembersInjector.injectNavigationHubViewModel(mainLayoutViewController, navigationHubViewModel());
            MainLayoutViewController_MembersInjector.injectUserSettingsService(mainLayoutViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            MainLayoutViewController_MembersInjector.injectAppViewModel(mainLayoutViewController, this.userComponentImpl.appViewModelProvider.get());
            MainLayoutViewController_MembersInjector.injectOktaService(mainLayoutViewController, this.appComponentImpl.oktaServiceProvider.get());
            MainLayoutViewController_MembersInjector.injectNetworkConnectivityService(mainLayoutViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            MainLayoutViewController_MembersInjector.injectPayrollApiProvider(mainLayoutViewController, this.userComponentImpl.hRPayrollManagementApiProvider.get());
            MainLayoutViewController_MembersInjector.injectCorePayrollApiProvider(mainLayoutViewController, this.userComponentImpl.oneCoreApiProvider.get());
            MainLayoutViewController_MembersInjector.injectPermissionUtil(mainLayoutViewController, this.userComponentImpl.getPermissionUtil());
            MainLayoutViewController_MembersInjector.injectKpiPermissionsHelper(mainLayoutViewController, this.userComponentImpl.bindKPIPermissionsHelperProvider.get());
            MainLayoutViewController_MembersInjector.injectAssetManager(mainLayoutViewController, this.appComponentImpl.provideAssetManagerProvider.get());
            return mainLayoutViewController;
        }

        private NavigationHubViewController injectNavigationHubViewController(NavigationHubViewController navigationHubViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(navigationHubViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(navigationHubViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(navigationHubViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(navigationHubViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(navigationHubViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(navigationHubViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(navigationHubViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            NavigationHubViewController_MembersInjector.injectViewModel(navigationHubViewController, navigationHubViewModel());
            NavigationHubViewController_MembersInjector.injectAuthenticationResponseProvider(navigationHubViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            NavigationHubViewController_MembersInjector.injectClientFeatureService(navigationHubViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return navigationHubViewController;
        }

        private LegalNavigationViewController injectLegalNavigationViewController(LegalNavigationViewController legalNavigationViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(legalNavigationViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(legalNavigationViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(legalNavigationViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(legalNavigationViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(legalNavigationViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(legalNavigationViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(legalNavigationViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return legalNavigationViewController;
        }

        private LegalViewController injectLegalViewController(LegalViewController legalViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(legalViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(legalViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(legalViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(legalViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(legalViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(legalViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(legalViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return legalViewController;
        }

        private LicenseViewController injectLicenseViewController(LicenseViewController licenseViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(licenseViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(licenseViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(licenseViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(licenseViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(licenseViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(licenseViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(licenseViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            LicenseViewController_MembersInjector.injectAssetManager(licenseViewController, this.appComponentImpl.provideAssetManagerProvider.get());
            return licenseViewController;
        }

        private SettingsViewController injectSettingsViewController(SettingsViewController settingsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(settingsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(settingsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(settingsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(settingsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(settingsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(settingsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(settingsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SettingsViewController_MembersInjector.injectViewModel(settingsViewController, settingsViewModel());
            SettingsViewController_MembersInjector.injectSharedPreferences(settingsViewController, this.appComponentImpl.sharedPreferences);
            return settingsViewController;
        }

        private BiometricAuthenticationUIViewController injectBiometricAuthenticationUIViewController(BiometricAuthenticationUIViewController biometricAuthenticationUIViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(biometricAuthenticationUIViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(biometricAuthenticationUIViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(biometricAuthenticationUIViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(biometricAuthenticationUIViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(biometricAuthenticationUIViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(biometricAuthenticationUIViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(biometricAuthenticationUIViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            AuthenticationViewControllerBase_MembersInjector.injectOktaService(biometricAuthenticationUIViewController, this.appComponentImpl.oktaServiceProvider.get());
            BiometricAuthenticationUIViewController_MembersInjector.injectViewModel(biometricAuthenticationUIViewController, biometricAuthenticationViewModel());
            return biometricAuthenticationUIViewController;
        }

        private AuthenticationLayoutViewController injectAuthenticationLayoutViewController(AuthenticationLayoutViewController authenticationLayoutViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(authenticationLayoutViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(authenticationLayoutViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectSsoViewModel(authenticationLayoutViewController, sSOViewModel());
            AuthenticationLayoutViewController_MembersInjector.injectPasscodeService(authenticationLayoutViewController, this.appComponentImpl.passcodeServiceImplProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectNavigator(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectAuthenticationResponseProvider(authenticationLayoutViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectAuthenticationService(authenticationLayoutViewController, this.appComponentImpl.bindAuthenticationServiceProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectActivityNavigator(authenticationLayoutViewController, this.authenticatedActivityComponentImpl.activityUINavigator());
            return authenticationLayoutViewController;
        }

        private PinCodeNavigationViewController injectPinCodeNavigationViewController(PinCodeNavigationViewController pinCodeNavigationViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(pinCodeNavigationViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(pinCodeNavigationViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(pinCodeNavigationViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(pinCodeNavigationViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(pinCodeNavigationViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(pinCodeNavigationViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(pinCodeNavigationViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return pinCodeNavigationViewController;
        }

        private PinCodeViewController injectPinCodeViewController(PinCodeViewController pinCodeViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(pinCodeViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(pinCodeViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(pinCodeViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(pinCodeViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(pinCodeViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(pinCodeViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(pinCodeViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            AuthenticationViewControllerBase_MembersInjector.injectOktaService(pinCodeViewController, this.appComponentImpl.oktaServiceProvider.get());
            PinCodeViewController_MembersInjector.injectActivityNavigator(pinCodeViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            PinCodeViewController_MembersInjector.injectApplicationLoader(pinCodeViewController, this.userComponentImpl.applicationLoaderProvider.get());
            PinCodeViewController_MembersInjector.injectViewModel(pinCodeViewController, pinCodeViewModel());
            PinCodeViewController_MembersInjector.injectBiometricViewModel(pinCodeViewController, biometricAuthenticationViewModel());
            return pinCodeViewController;
        }

        private BiometricAuthenticationSetupViewController injectBiometricAuthenticationSetupViewController(BiometricAuthenticationSetupViewController biometricAuthenticationSetupViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(biometricAuthenticationSetupViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(biometricAuthenticationSetupViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(biometricAuthenticationSetupViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(biometricAuthenticationSetupViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(biometricAuthenticationSetupViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(biometricAuthenticationSetupViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(biometricAuthenticationSetupViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BiometricAuthenticationSetupViewController_MembersInjector.injectViewModel(biometricAuthenticationSetupViewController, this.appComponentImpl.provideBiometricAuthenticationSetupViewModelProvider.get());
            return biometricAuthenticationSetupViewController;
        }

        private MyAccountPhotoViewController injectMyAccountPhotoViewController(MyAccountPhotoViewController myAccountPhotoViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(myAccountPhotoViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(myAccountPhotoViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(myAccountPhotoViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(myAccountPhotoViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(myAccountPhotoViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(myAccountPhotoViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(myAccountPhotoViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            MyAccountPhotoViewController_MembersInjector.injectViewModel(myAccountPhotoViewController, this.userComponentImpl.userProfileViewModelProvider.get());
            MyAccountPhotoViewController_MembersInjector.injectAttachmentService(myAccountPhotoViewController, this.appComponentImpl.attachmentServiceImplProvider.get());
            return myAccountPhotoViewController;
        }

        private DiagnosticViewController injectDiagnosticViewController(DiagnosticViewController diagnosticViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(diagnosticViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(diagnosticViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(diagnosticViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(diagnosticViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(diagnosticViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(diagnosticViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(diagnosticViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            DiagnosticViewController_MembersInjector.injectAppViewModel(diagnosticViewController, this.userComponentImpl.appViewModelProvider.get());
            DiagnosticViewController_MembersInjector.injectResources(diagnosticViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            DiagnosticViewController_MembersInjector.injectBitmapProviderFactory(diagnosticViewController, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            DiagnosticViewController_MembersInjector.injectDiagnosticsCache(diagnosticViewController, this.userComponentImpl.provideDiagnosticsCacheProvider.get());
            DiagnosticViewController_MembersInjector.injectTimeFormatProvider(diagnosticViewController, this.appComponentImpl.bindDateFormatProvider.get());
            DiagnosticViewController_MembersInjector.injectConnectivityService(diagnosticViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            return diagnosticViewController;
        }

        private KPIDashboardViewController injectKPIDashboardViewController(KPIDashboardViewController kPIDashboardViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(kPIDashboardViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(kPIDashboardViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(kPIDashboardViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(kPIDashboardViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(kPIDashboardViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(kPIDashboardViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(kPIDashboardViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            KPIDashboardViewController_MembersInjector.injectViewModel(kPIDashboardViewController, kPIDashboardViewModel());
            KPIDashboardViewController_MembersInjector.injectNetworkConnectivityService(kPIDashboardViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            KPIDashboardViewController_MembersInjector.injectAuthenticationService(kPIDashboardViewController, this.appComponentImpl.bindAuthenticationServiceProvider.get());
            KPIDashboardViewController_MembersInjector.injectEventBus(kPIDashboardViewController, this.appComponentImpl.provideEventBusProvider.get());
            return kPIDashboardViewController;
        }

        private FastIdScannerViewController injectFastIdScannerViewController(FastIdScannerViewController fastIdScannerViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdScannerViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdScannerViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdScannerViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdScannerViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdScannerViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            FastIdScannerViewController_MembersInjector.injectHapticFeedback(fastIdScannerViewController, this.appComponentImpl.bindVibrateBeepManagerProvider.get());
            FastIdScannerViewController_MembersInjector.injectViewModel(fastIdScannerViewController, fastIdViewModel());
            FastIdScannerViewController_MembersInjector.injectWorkfileLauncher(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindWorkFileLauncherProvider.get());
            FastIdScannerViewController_MembersInjector.injectUiNavigator(fastIdScannerViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            FastIdScannerViewController_MembersInjector.injectSharedStateManger(fastIdScannerViewController, this.appComponentImpl.sharedStateManager);
            return fastIdScannerViewController;
        }

        private FastIdViewController injectFastIdViewController(FastIdViewController fastIdViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            FastIdViewController_MembersInjector.injectUiNavigator(fastIdViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            FastIdViewController_MembersInjector.injectUserSettingsService(fastIdViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            FastIdViewController_MembersInjector.injectSharedStateManager(fastIdViewController, this.appComponentImpl.sharedStateManager);
            return fastIdViewController;
        }

        private FastIdIntroViewController injectFastIdIntroViewController(FastIdIntroViewController fastIdIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdIntroViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdIntroViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdIntroViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdIntroViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdIntroViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            FastIdIntroViewController_MembersInjector.injectViewModel(fastIdIntroViewController, fastIdIntroViewModel());
            FastIdIntroViewController_MembersInjector.injectUiNavigator(fastIdIntroViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return fastIdIntroViewController;
        }

        private FastIdIntroCoverViewController injectFastIdIntroCoverViewController(FastIdIntroCoverViewController fastIdIntroCoverViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdIntroCoverViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdIntroCoverViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdIntroCoverViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdIntroCoverViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdIntroCoverViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdIntroCoverViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdIntroCoverViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return fastIdIntroCoverViewController;
        }

        private FastIdIntroPrintViewController injectFastIdIntroPrintViewController(FastIdIntroPrintViewController fastIdIntroPrintViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdIntroPrintViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdIntroPrintViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdIntroPrintViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdIntroPrintViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdIntroPrintViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdIntroPrintViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdIntroPrintViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return fastIdIntroPrintViewController;
        }

        private FastIdIntroScanViewController injectFastIdIntroScanViewController(FastIdIntroScanViewController fastIdIntroScanViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdIntroScanViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdIntroScanViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdIntroScanViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdIntroScanViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdIntroScanViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdIntroScanViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdIntroScanViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return fastIdIntroScanViewController;
        }

        private FastIdIntroTapeViewController injectFastIdIntroTapeViewController(FastIdIntroTapeViewController fastIdIntroTapeViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(fastIdIntroTapeViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(fastIdIntroTapeViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(fastIdIntroTapeViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(fastIdIntroTapeViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(fastIdIntroTapeViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(fastIdIntroTapeViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(fastIdIntroTapeViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return fastIdIntroTapeViewController;
        }

        private MyAccountPreviewPhotoViewController injectMyAccountPreviewPhotoViewController(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(myAccountPreviewPhotoViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(myAccountPreviewPhotoViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(myAccountPreviewPhotoViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(myAccountPreviewPhotoViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(myAccountPreviewPhotoViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(myAccountPreviewPhotoViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(myAccountPreviewPhotoViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            MyAccountPreviewPhotoViewController_MembersInjector.injectViewModel(myAccountPreviewPhotoViewController, this.userComponentImpl.userProfileViewModelProvider.get());
            MyAccountPreviewPhotoViewController_MembersInjector.injectAttachmentService(myAccountPreviewPhotoViewController, this.appComponentImpl.attachmentServiceImplProvider.get());
            MyAccountPreviewPhotoViewController_MembersInjector.injectNetworkConnectivityService(myAccountPreviewPhotoViewController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            return myAccountPreviewPhotoViewController;
        }

        private WorkfileLayoutViewController injectWorkfileLayoutViewController(WorkfileLayoutViewController workfileLayoutViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfileLayoutViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfileLayoutViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfileLayoutViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfileLayoutViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfileLayoutViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfileLayoutViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfileLayoutViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectLauncher(workfileLayoutViewController, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectAppViewModel(workfileLayoutViewController, this.userComponentImpl.appViewModelProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectResolver(workfileLayoutViewController, this.userComponentImpl.provideResourceResolverProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectClientFeatureService(workfileLayoutViewController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectUserSettingsService(workfileLayoutViewController, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectAssetManager(workfileLayoutViewController, this.appComponentImpl.provideAssetManagerProvider.get());
            WorkfileLayoutViewController_MembersInjector.injectRepairMethodsService(workfileLayoutViewController, this.userComponentImpl.providesRepairMethodsServiceProvider.get());
            return workfileLayoutViewController;
        }

        private WorkOrderDetailsViewController injectWorkOrderDetailsViewController(WorkOrderDetailsViewController workOrderDetailsViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workOrderDetailsViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workOrderDetailsViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workOrderDetailsViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workOrderDetailsViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workOrderDetailsViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workOrderDetailsViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workOrderDetailsViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkOrderDetailsViewController_MembersInjector.injectImageLoader(workOrderDetailsViewController, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            return workOrderDetailsViewController;
        }
    }

    private static final class FeedbackComponentImpl implements FeedbackComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final FeedbackComponentImpl feedbackComponentImpl = this;
        Provider<SubmitFeedbackApi> provideSubmitFeedbackApiProvider;
        Provider<ISubmitFeedbackService> provideSubmitFeedbackServiceProvider;
        private final UserComponentImpl userComponentImpl;

        FeedbackComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize();
        }

        private void initialize() {
            Provider<SubmitFeedbackApi> provider = DoubleCheck.provider((Provider) FeedbackModule_Companion_ProvideSubmitFeedbackApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideSubmitFeedbackApiProvider = provider;
            this.provideSubmitFeedbackServiceProvider = DoubleCheck.provider((Provider) FeedbackModule_Companion_ProvideSubmitFeedbackServiceFactory.create(provider, this.userComponentImpl.appViewModelProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.feedback.FeedbackComponent
        public void inject(FeedbackActivity feedbackActivity) {
            injectFeedbackActivity(feedbackActivity);
        }

        @Override // com.cccis.cccone.views.feedback.FeedbackComponent
        public void inject(SubmitFeedbackViewModel submitFeedbackViewModel) {
            injectSubmitFeedbackViewModel(submitFeedbackViewModel);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private FeedbackActivity injectFeedbackActivity(FeedbackActivity feedbackActivity) {
            BaseActivity_MembersInjector.injectAppDialog(feedbackActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(feedbackActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(feedbackActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(feedbackActivity, this.appComponentImpl.analyticsService);
            return feedbackActivity;
        }

        private SubmitFeedbackViewModel injectSubmitFeedbackViewModel(SubmitFeedbackViewModel submitFeedbackViewModel) {
            SubmitFeedbackViewModel_MembersInjector.injectFeedbackService(submitFeedbackViewModel, this.provideSubmitFeedbackServiceProvider.get());
            SubmitFeedbackViewModel_MembersInjector.injectClientInfo(submitFeedbackViewModel, this.appComponentImpl.clientInfo());
            SubmitFeedbackViewModel_MembersInjector.injectAnalyticsService(submitFeedbackViewModel, this.appComponentImpl.analyticsService);
            SubmitFeedbackViewModel_MembersInjector.injectAppReviewService(submitFeedbackViewModel, this.userComponentImpl.provideAppReviewServiceProvider.get());
            return submitFeedbackViewModel;
        }
    }

    private static final class VinScanActivityComponentImpl implements VinScanActivityComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<ManualVinViewModel> provideManualVinViewModelProvider;
        Provider<SelectWorkfileViewModel.Factory> provideSelectWorkfileViewModelFactoryProvider;
        Provider<VinDecodeRestApi> provideVinDecodeRestApiProvider;
        Provider<VinScanProcessor.Factory> provideVinScanProcessorFactoryProvider;
        Provider<VinScannerViewModel> provideVinScannerViewModelProvider;
        private final UserComponentImpl userComponentImpl;
        private final VinScanActivityComponentImpl vinScanActivityComponentImpl = this;

        VinScanActivityComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize();
        }

        EditTextRequestFocusController editTextRequestFocusController() {
            return new EditTextRequestFocusController(this.authenticatedActivityComponentImpl.keyboardManager());
        }

        CameraManager cameraManager() {
            return VideoCaptureModule_Companion_ProvideCameraManagerFactory.provideCameraManager(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.appComponentImpl.provideEventBusProvider.get());
        }

        private void initialize() {
            Provider<VinScanProcessor.Factory> provider = DoubleCheck.provider((Provider) VinScanModule_Companion_ProvideVinScanProcessorFactoryFactory.create(this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.provideVinScanProcessorFactoryProvider = provider;
            this.provideSelectWorkfileViewModelFactoryProvider = DoubleCheck.provider((Provider) VinScanModule_Companion_ProvideSelectWorkfileViewModelFactoryFactory.create(provider));
            Provider<VinDecodeRestApi> provider2 = DoubleCheck.provider((Provider) VinScanModule_Companion_ProvideVinDecodeRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideVinDecodeRestApiProvider = provider2;
            this.provideVinScannerViewModelProvider = DoubleCheck.provider((Provider) VinScanModule_Companion_ProvideVinScannerViewModelFactory.create(provider2, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider, this.userComponentImpl.buildSheetUtilProvider));
            this.provideManualVinViewModelProvider = DoubleCheck.provider((Provider) VinScanModule_Companion_ProvideManualVinViewModelFactory.create(this.provideVinDecodeRestApiProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider, this.userComponentImpl.buildSheetUtilProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(VinScannerActivity vinScannerActivity) {
            injectVinScannerActivity(vinScannerActivity);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(VinScanNavigationViewController vinScanNavigationViewController) {
            injectVinScanNavigationViewController(vinScanNavigationViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(VinScannerViewController vinScannerViewController) {
            injectVinScannerViewController(vinScannerViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(ManualVinViewController manualVinViewController) {
            injectManualVinViewController(manualVinViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(SelectWorkfileViewController selectWorkfileViewController) {
            injectSelectWorkfileViewController(selectWorkfileViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(SelectVehicleModelViewController selectVehicleModelViewController) {
            injectSelectVehicleModelViewController(selectVehicleModelViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(CreateWorkfileViewController createWorkfileViewController) {
            injectCreateWorkfileViewController(createWorkfileViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(VinCaptureViewController vinCaptureViewController) {
            injectVinCaptureViewController(vinCaptureViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(VinCaptureViewController.TabItemViewController tabItemViewController) {
            injectTabItemViewController(tabItemViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(VideoCaptureViewController videoCaptureViewController) {
            injectVideoCaptureViewController(videoCaptureViewController);
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanActivityComponent
        public void inject(TimeClockVinCaptureRootController timeClockVinCaptureRootController) {
            injectTimeClockVinCaptureRootController(timeClockVinCaptureRootController);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private VinScannerActivity injectVinScannerActivity(VinScannerActivity vinScannerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(vinScannerActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(vinScannerActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(vinScannerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(vinScannerActivity, this.appComponentImpl.analyticsService);
            VinScannerActivity_MembersInjector.injectWorkFileRepository(vinScannerActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            VinScannerActivity_MembersInjector.injectDeviceOrientationService(vinScannerActivity, this.authenticatedActivityComponentImpl.deviceOrientationService());
            return vinScannerActivity;
        }

        private VinScanNavigationViewController injectVinScanNavigationViewController(VinScanNavigationViewController vinScanNavigationViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(vinScanNavigationViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(vinScanNavigationViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(vinScanNavigationViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(vinScanNavigationViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(vinScanNavigationViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(vinScanNavigationViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(vinScanNavigationViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return vinScanNavigationViewController;
        }

        private VinScannerViewController injectVinScannerViewController(VinScannerViewController vinScannerViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(vinScannerViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(vinScannerViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(vinScannerViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(vinScannerViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(vinScannerViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(vinScannerViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(vinScannerViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(vinScannerViewController, this.provideSelectWorkfileViewModelFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(vinScannerViewController, this.provideVinScanProcessorFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectAppViewModel(vinScannerViewController, this.userComponentImpl.appViewModelProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(vinScannerViewController, this.userComponentImpl.provideEstimatingSessionManagerProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(vinScannerViewController, this.userComponentImpl.estimatingApiProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(vinScannerViewController, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(vinScannerViewController, this.userComponentImpl.buildSheetUtilProvider.get());
            VinScannerViewController_MembersInjector.injectHapticFeedback(vinScannerViewController, this.appComponentImpl.bindVibrateBeepManagerProvider.get());
            VinScannerViewController_MembersInjector.injectDeviceOrientationService(vinScannerViewController, this.userComponentImpl.bindDeviceOrientationServiceProvider.get());
            return vinScannerViewController;
        }

        private ManualVinViewController injectManualVinViewController(ManualVinViewController manualVinViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(manualVinViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(manualVinViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(manualVinViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(manualVinViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(manualVinViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(manualVinViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(manualVinViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(manualVinViewController, this.provideSelectWorkfileViewModelFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(manualVinViewController, this.provideVinScanProcessorFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectAppViewModel(manualVinViewController, this.userComponentImpl.appViewModelProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(manualVinViewController, this.userComponentImpl.provideEstimatingSessionManagerProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(manualVinViewController, this.userComponentImpl.estimatingApiProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(manualVinViewController, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(manualVinViewController, this.userComponentImpl.buildSheetUtilProvider.get());
            ManualVinViewController_MembersInjector.injectEditTextRequestFocusController(manualVinViewController, editTextRequestFocusController());
            return manualVinViewController;
        }

        private SelectWorkfileViewController injectSelectWorkfileViewController(SelectWorkfileViewController selectWorkfileViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(selectWorkfileViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(selectWorkfileViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(selectWorkfileViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(selectWorkfileViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(selectWorkfileViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(selectWorkfileViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(selectWorkfileViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(selectWorkfileViewController, this.provideSelectWorkfileViewModelFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(selectWorkfileViewController, this.provideVinScanProcessorFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectAppViewModel(selectWorkfileViewController, this.userComponentImpl.appViewModelProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(selectWorkfileViewController, this.userComponentImpl.provideEstimatingSessionManagerProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(selectWorkfileViewController, this.userComponentImpl.estimatingApiProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(selectWorkfileViewController, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(selectWorkfileViewController, this.userComponentImpl.buildSheetUtilProvider.get());
            SelectWorkfileViewController_MembersInjector.injectWorkfileLauncher(selectWorkfileViewController, this.authenticatedActivityComponentImpl.bindWorkFileLauncherProvider.get());
            SelectWorkfileViewController_MembersInjector.injectSharedPref(selectWorkfileViewController, this.appComponentImpl.sharedPreferences);
            return selectWorkfileViewController;
        }

        private SelectVehicleModelViewController injectSelectVehicleModelViewController(SelectVehicleModelViewController selectVehicleModelViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(selectVehicleModelViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(selectVehicleModelViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(selectVehicleModelViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(selectVehicleModelViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(selectVehicleModelViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(selectVehicleModelViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(selectVehicleModelViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(selectVehicleModelViewController, this.provideSelectWorkfileViewModelFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(selectVehicleModelViewController, this.provideVinScanProcessorFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectAppViewModel(selectVehicleModelViewController, this.userComponentImpl.appViewModelProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(selectVehicleModelViewController, this.userComponentImpl.provideEstimatingSessionManagerProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(selectVehicleModelViewController, this.userComponentImpl.estimatingApiProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(selectVehicleModelViewController, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(selectVehicleModelViewController, this.userComponentImpl.buildSheetUtilProvider.get());
            return selectVehicleModelViewController;
        }

        private CreateWorkfileViewController injectCreateWorkfileViewController(CreateWorkfileViewController createWorkfileViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(createWorkfileViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(createWorkfileViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(createWorkfileViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(createWorkfileViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(createWorkfileViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(createWorkfileViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(createWorkfileViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectSelectWorkfileViewModelFactory(createWorkfileViewController, this.provideSelectWorkfileViewModelFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectVinScanProcessorFactory(createWorkfileViewController, this.provideVinScanProcessorFactoryProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectAppViewModel(createWorkfileViewController, this.userComponentImpl.appViewModelProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimateSessionManager(createWorkfileViewController, this.userComponentImpl.provideEstimatingSessionManagerProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectEstimatingApiProvider(createWorkfileViewController, this.userComponentImpl.estimatingApiProvider.get());
            BaseVinScanStepViewController_MembersInjector.injectWorkfileLockPromptProvider(createWorkfileViewController, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            BaseVinScanStepViewController_MembersInjector.injectBuildSheetUtil(createWorkfileViewController, this.userComponentImpl.buildSheetUtilProvider.get());
            CreateWorkfileViewController_MembersInjector.injectWorkfileLauncher(createWorkfileViewController, this.authenticatedActivityComponentImpl.bindWorkFileLauncherProvider.get());
            CreateWorkfileViewController_MembersInjector.injectEditTextRequestFocusController(createWorkfileViewController, editTextRequestFocusController());
            CreateWorkfileViewController_MembersInjector.injectSharedPref(createWorkfileViewController, this.appComponentImpl.sharedPreferences);
            return createWorkfileViewController;
        }

        private VinCaptureViewController injectVinCaptureViewController(VinCaptureViewController vinCaptureViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(vinCaptureViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(vinCaptureViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(vinCaptureViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(vinCaptureViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(vinCaptureViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(vinCaptureViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(vinCaptureViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            VinCaptureViewController_MembersInjector.injectVinScannerViewModel(vinCaptureViewController, this.provideVinScannerViewModelProvider.get());
            VinCaptureViewController_MembersInjector.injectManualVinViewModel(vinCaptureViewController, this.provideManualVinViewModelProvider.get());
            return vinCaptureViewController;
        }

        private VinCaptureViewController.TabItemViewController injectTabItemViewController(VinCaptureViewController.TabItemViewController tabItemViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(tabItemViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(tabItemViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(tabItemViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(tabItemViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(tabItemViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(tabItemViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(tabItemViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return tabItemViewController;
        }

        private VideoCaptureViewController injectVideoCaptureViewController(VideoCaptureViewController videoCaptureViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(videoCaptureViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(videoCaptureViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(videoCaptureViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(videoCaptureViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(videoCaptureViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(videoCaptureViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(videoCaptureViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            VideoCaptureViewController_MembersInjector.injectCameraManager(videoCaptureViewController, cameraManager());
            VideoCaptureViewController_MembersInjector.injectEventBus(videoCaptureViewController, this.appComponentImpl.provideEventBusProvider.get());
            return videoCaptureViewController;
        }

        private TimeClockVinCaptureRootController injectTimeClockVinCaptureRootController(TimeClockVinCaptureRootController timeClockVinCaptureRootController) {
            ActivityViewController_MembersInjector.injectPermissionManager(timeClockVinCaptureRootController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(timeClockVinCaptureRootController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(timeClockVinCaptureRootController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(timeClockVinCaptureRootController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(timeClockVinCaptureRootController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(timeClockVinCaptureRootController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(timeClockVinCaptureRootController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            TimeClockVinCaptureRootController_MembersInjector.injectVinScannerViewModel(timeClockVinCaptureRootController, this.provideVinScannerViewModelProvider.get());
            TimeClockVinCaptureRootController_MembersInjector.injectDeviceOrientationService(timeClockVinCaptureRootController, this.userComponentImpl.bindDeviceOrientationServiceProvider.get());
            TimeClockVinCaptureRootController_MembersInjector.injectHapticFeedback(timeClockVinCaptureRootController, this.appComponentImpl.bindVibrateBeepManagerProvider.get());
            return timeClockVinCaptureRootController;
        }
    }

    private static final class SopItemDetailComponentImpl implements SopItemDetailComponent {
        Provider<AppCompatActivity> activityProvider;
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<EaaSSessionAlertViewController> eaaSSessionAlertViewControllerProvider;
        Provider<Job> parentJobProvider;
        Provider<IEstimatingService> provideEstimatingServiceProvider;
        Provider<IWorkfilePhotoManager> providePhotosManagerProvider;
        Provider<ISopItemsService> provideSopItemDetailServiceProvider;
        Provider<ITasksService> provideTasksServiceProvider;
        Provider<WorkfileVehicleTabViewModel.Factory> provideVehicleTabViewModelFactoryProvider;
        Provider<WorkfileViewModel> provideWorkFileViewModelProvider;
        Provider<IWorkfileBusinessLogic> provideWorkfileBusinessLogicProvider;
        private final SopItemDetailComponentImpl sopItemDetailComponentImpl = this;
        Provider<SopItemsService> sopItemsServiceProvider;
        private final UserComponentImpl userComponentImpl;
        Provider<VehicleOptionsService> vehicleOptionsServiceProvider;
        Provider<WorkFile> workfileProvider;

        SopItemDetailComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AppCompatActivity appCompatActivity, WorkFile workFile, Job job) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize(appCompatActivity, workFile, job);
        }

        CameraFactory cameraFactory() {
            return new CameraFactory(this.userComponentImpl.bindClientFeatureServiceProvider.get());
        }

        private void initialize(AppCompatActivity appCompatActivity, WorkFile workFile, Job job) {
            this.activityProvider = InstanceFactory.create(appCompatActivity);
            this.workfileProvider = InstanceFactory.create(workFile);
            this.provideWorkfileBusinessLogicProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory.create(this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider));
            this.providePhotosManagerProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvidePhotosManagerFactory.create(this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideEventBusProvider, this.provideWorkfileBusinessLogicProvider, this.appComponentImpl.provideDispatcherProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.provideActivityLifecycleProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider));
            this.parentJobProvider = InstanceFactory.create(job);
            SopItemsService_Factory sopItemsService_FactoryCreate = SopItemsService_Factory.create(this.appComponentImpl.attachmentServiceImplProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.appComponentImpl.analyticsServiceProvider, this.workfileProvider, this.parentJobProvider);
            this.sopItemsServiceProvider = sopItemsService_FactoryCreate;
            this.provideSopItemDetailServiceProvider = DoubleCheck.provider((Provider) sopItemsService_FactoryCreate);
            this.provideTasksServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideTasksServiceFactory.create(this.workfileProvider, this.userComponentImpl.bindTasksServiceFactoryProvider, this.userComponentImpl.appViewModelProvider));
            this.provideVehicleTabViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideVehicleTabViewModelFactoryFactory.create(this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider, this.authenticatedActivityComponentImpl.provideUSStatesProvider, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider));
            this.provideEstimatingServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory.create(this.workfileProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.eaaSSessionAlertViewControllerProvider = EaaSSessionAlertViewController_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.provideEstimatingServiceProvider, this.authenticatedActivityComponentImpl.providePermissionManagerProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.keyboardManagerProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.authenticatedActivityComponentImpl.busyIndicatorProvider, this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider);
            this.vehicleOptionsServiceProvider = VehicleOptionsService_Factory.create(this.provideEstimatingServiceProvider, this.userComponentImpl.estimatingApiProvider);
            this.provideWorkFileViewModelProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkFileViewModelFactory.create(this.userComponentImpl.bindReferenceDataServiceProvider, this.provideTasksServiceProvider, this.userComponentImpl.provideCxpQuickChatRestApiProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.authorizationServiceImplProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideResourceResolverProvider, this.appComponentImpl.bindDateFormatProvider, this.provideVehicleTabViewModelFactoryProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.workfileProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideGsonProvider, this.appComponentImpl.analyticsServiceProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.provideWorkfileBusinessLogicProvider, this.eaaSSessionAlertViewControllerProvider, this.vehicleOptionsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.provideFileSystemCacheProvider, this.provideEstimatingServiceProvider, this.userComponentImpl.buildSheetUtilProvider, this.userComponentImpl.provideTotalLossServiceProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemDetailActivity sopItemDetailActivity) {
            injectSopItemDetailActivity(sopItemDetailActivity);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(ChecklistPhotoCaptureController checklistPhotoCaptureController) {
            injectChecklistPhotoCaptureController(checklistPhotoCaptureController);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(PhotoCaptureController photoCaptureController) {
            injectPhotoCaptureController(photoCaptureController);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemBooleanDetailFragment sopItemBooleanDetailFragment) {
            injectSopItemBooleanDetailFragment(sopItemBooleanDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemBooleanModel sopItemBooleanModel) {
            injectSopItemBooleanModel(sopItemBooleanModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemDashLightsDetailFragment sopItemDashLightsDetailFragment) {
            injectSopItemDashLightsDetailFragment(sopItemDashLightsDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemDashLightsModel sopItemDashLightsModel) {
            injectSopItemDashLightsModel(sopItemDashLightsModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemHistoryFragment sopItemHistoryFragment) {
            injectSopItemHistoryFragment(sopItemHistoryFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemHistoryModel sopItemHistoryModel) {
            injectSopItemHistoryModel(sopItemHistoryModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemNoteDetailFragment sopItemNoteDetailFragment) {
            injectSopItemNoteDetailFragment(sopItemNoteDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemNoteDetailModel sopItemNoteDetailModel) {
            injectSopItemNoteDetailModel(sopItemNoteDetailModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemNoteRequiredDetailFragment sopItemNoteRequiredDetailFragment) {
            injectSopItemNoteRequiredDetailFragment(sopItemNoteRequiredDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemNoteRequiredModel sopItemNoteRequiredModel) {
            injectSopItemNoteRequiredModel(sopItemNoteRequiredModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemPassFailDetailFragment sopItemPassFailDetailFragment) {
            injectSopItemPassFailDetailFragment(sopItemPassFailDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemPassFailModel sopItemPassFailModel) {
            injectSopItemPassFailModel(sopItemPassFailModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemPhotoRequiredDetailFragment sopItemPhotoRequiredDetailFragment) {
            injectSopItemPhotoRequiredDetailFragment(sopItemPhotoRequiredDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemPhotoRequiredModel sopItemPhotoRequiredModel) {
            injectSopItemPhotoRequiredModel(sopItemPhotoRequiredModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemUPDDetailFragment sopItemUPDDetailFragment) {
            injectSopItemUPDDetailFragment(sopItemUPDDetailFragment);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public void inject(SopItemUPDDetailModel sopItemUPDDetailModel) {
            injectSopItemUPDDetailModel(sopItemUPDDetailModel);
        }

        @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent
        public WorkfileViewModel getWorkfileViewModel() {
            return this.provideWorkFileViewModelProvider.get();
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private SopItemDetailActivity injectSopItemDetailActivity(SopItemDetailActivity sopItemDetailActivity) {
            BaseActivity_MembersInjector.injectAppDialog(sopItemDetailActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(sopItemDetailActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(sopItemDetailActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(sopItemDetailActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(sopItemDetailActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailActivity_MembersInjector.injectFactory(sopItemDetailActivity, this.authenticatedActivityComponentImpl.sopItemDetailFactory());
            SopItemDetailActivity_MembersInjector.injectNetworkService(sopItemDetailActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            return sopItemDetailActivity;
        }

        private ChecklistPhotoCaptureController injectChecklistPhotoCaptureController(ChecklistPhotoCaptureController checklistPhotoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(checklistPhotoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(checklistPhotoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(checklistPhotoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            ChecklistPhotoCaptureController_MembersInjector.injectAttachmentService(checklistPhotoCaptureController, this.appComponentImpl.attachmentServiceImplProvider.get());
            ChecklistPhotoCaptureController_MembersInjector.injectWorkfilePhotoManager(checklistPhotoCaptureController, this.providePhotosManagerProvider.get());
            ChecklistPhotoCaptureController_MembersInjector.injectClientFeatureService(checklistPhotoCaptureController, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return checklistPhotoCaptureController;
        }

        private PhotoCaptureController injectPhotoCaptureController(PhotoCaptureController photoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(photoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(photoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(photoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(photoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(photoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(photoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(photoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            PhotoCaptureController_MembersInjector.injectAttachmentProcessor(photoCaptureController, this.userComponentImpl.attachmentProcessorProvider.get());
            PhotoCaptureController_MembersInjector.injectAttachmentService(photoCaptureController, this.appComponentImpl.attachmentServiceImplProvider.get());
            PhotoCaptureController_MembersInjector.injectCameraFactory(photoCaptureController, cameraFactory());
            PhotoCaptureController_MembersInjector.injectCameraParamCache(photoCaptureController, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            return photoCaptureController;
        }

        private SopItemBooleanDetailFragment injectSopItemBooleanDetailFragment(SopItemBooleanDetailFragment sopItemBooleanDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemBooleanDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemBooleanDetailFragment;
        }

        private SopItemBooleanModel injectSopItemBooleanModel(SopItemBooleanModel sopItemBooleanModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemBooleanModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemBooleanModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemBooleanModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemBooleanModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemBooleanModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemBooleanModel;
        }

        private SopItemDashLightsDetailFragment injectSopItemDashLightsDetailFragment(SopItemDashLightsDetailFragment sopItemDashLightsDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemDashLightsDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemDashLightsDetailFragment;
        }

        private SopItemDashLightsModel injectSopItemDashLightsModel(SopItemDashLightsModel sopItemDashLightsModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemDashLightsModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemDashLightsModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemDashLightsModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemDashLightsModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemDashLightsModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemDashLightsModel;
        }

        private SopItemHistoryFragment injectSopItemHistoryFragment(SopItemHistoryFragment sopItemHistoryFragment) {
            SopItemHistoryFragment_MembersInjector.injectBitmapProviderFactory(sopItemHistoryFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemHistoryFragment;
        }

        private SopItemHistoryModel injectSopItemHistoryModel(SopItemHistoryModel sopItemHistoryModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemHistoryModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return sopItemHistoryModel;
        }

        private SopItemNoteDetailFragment injectSopItemNoteDetailFragment(SopItemNoteDetailFragment sopItemNoteDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemNoteDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemNoteDetailFragment;
        }

        private SopItemNoteDetailModel injectSopItemNoteDetailModel(SopItemNoteDetailModel sopItemNoteDetailModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemNoteDetailModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemNoteDetailModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemNoteDetailModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemNoteDetailModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemNoteDetailModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemNoteDetailModel;
        }

        private SopItemNoteRequiredDetailFragment injectSopItemNoteRequiredDetailFragment(SopItemNoteRequiredDetailFragment sopItemNoteRequiredDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemNoteRequiredDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemNoteRequiredDetailFragment;
        }

        private SopItemNoteRequiredModel injectSopItemNoteRequiredModel(SopItemNoteRequiredModel sopItemNoteRequiredModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemNoteRequiredModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemNoteRequiredModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemNoteRequiredModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemNoteRequiredModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemNoteRequiredModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemNoteRequiredModel;
        }

        private SopItemPassFailDetailFragment injectSopItemPassFailDetailFragment(SopItemPassFailDetailFragment sopItemPassFailDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemPassFailDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemPassFailDetailFragment;
        }

        private SopItemPassFailModel injectSopItemPassFailModel(SopItemPassFailModel sopItemPassFailModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemPassFailModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemPassFailModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemPassFailModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemPassFailModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemPassFailModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemPassFailModel;
        }

        private SopItemPhotoRequiredDetailFragment injectSopItemPhotoRequiredDetailFragment(SopItemPhotoRequiredDetailFragment sopItemPhotoRequiredDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemPhotoRequiredDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemPhotoRequiredDetailFragment;
        }

        private SopItemPhotoRequiredModel injectSopItemPhotoRequiredModel(SopItemPhotoRequiredModel sopItemPhotoRequiredModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemPhotoRequiredModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemPhotoRequiredModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemPhotoRequiredModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemPhotoRequiredModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemPhotoRequiredModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemPhotoRequiredModel;
        }

        private SopItemUPDDetailFragment injectSopItemUPDDetailFragment(SopItemUPDDetailFragment sopItemUPDDetailFragment) {
            SopItemDetailBaseFragment_MembersInjector.injectBitmapProviderFactory(sopItemUPDDetailFragment, this.appComponentImpl.bindBitmapProviderFactoryProvider.get());
            return sopItemUPDDetailFragment;
        }

        private SopItemUPDDetailModel injectSopItemUPDDetailModel(SopItemUPDDetailModel sopItemUPDDetailModel) {
            SopItemBaseModel_MembersInjector.injectUserSettingsService(sopItemUPDDetailModel, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectService(sopItemUPDDetailModel, this.provideSopItemDetailServiceProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectWorkfileRepository(sopItemUPDDetailModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectLauncher(sopItemUPDDetailModel, this.authenticatedActivityComponentImpl.bindLauncherProvider.get());
            SopItemDetailBaseModel_MembersInjector.injectAppDialog(sopItemUPDDetailModel, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return sopItemUPDDetailModel;
        }
    }

    private static final class CreateNoteComponentImpl implements CreateNoteComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<INotesServiceFactory> bindNotesServiceFactoryProvider;
        private final CreateNoteComponentImpl createNoteComponentImpl = this;
        Provider<NotesServiceFactory> notesServiceFactoryProvider;
        Provider<NotesRestApi> provideNotesRestApiProvider;
        private final UserComponentImpl userComponentImpl;

        CreateNoteComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize();
        }

        private void initialize() {
            Provider<NotesRestApi> provider = DoubleCheck.provider((Provider) CreateNoteModule_Companion_ProvideNotesRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideNotesRestApiProvider = provider;
            NotesServiceFactory_Factory notesServiceFactory_FactoryCreate = NotesServiceFactory_Factory.create(provider, this.userComponentImpl.bindReferenceDataServiceProvider);
            this.notesServiceFactoryProvider = notesServiceFactory_FactoryCreate;
            this.bindNotesServiceFactoryProvider = DoubleCheck.provider((Provider) notesServiceFactory_FactoryCreate);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteComponent
        public void inject(CreateNoteActivity createNoteActivity) {
            injectCreateNoteActivity(createNoteActivity);
        }

        @Override // com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteComponent
        public void inject(CreateNoteFragment createNoteFragment) {
            injectCreateNoteFragment(createNoteFragment);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private CreateNoteActivity injectCreateNoteActivity(CreateNoteActivity createNoteActivity) {
            BaseActivity_MembersInjector.injectAppDialog(createNoteActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(createNoteActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(createNoteActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(createNoteActivity, this.appComponentImpl.analyticsService);
            CreateNoteActivity_MembersInjector.injectNetworkService(createNoteActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            CreateNoteActivity_MembersInjector.injectNotesServiceFactory(createNoteActivity, this.bindNotesServiceFactoryProvider.get());
            return createNoteActivity;
        }

        private CreateNoteFragment injectCreateNoteFragment(CreateNoteFragment createNoteFragment) {
            CreateNoteFragment_MembersInjector.injectAnalytics(createNoteFragment, this.appComponentImpl.analyticsService);
            CreateNoteFragment_MembersInjector.injectAppDialog(createNoteFragment, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return createNoteFragment;
        }
    }

    private static final class WorkfileCameraComponentImpl implements WorkfileCameraComponent {
        Provider<AppCompatActivity> activityProvider;
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final WorkfilePhotoCaptureContext captureContext;
        Provider<PhotoProcessorImpl> photoProcessorImplProvider;
        Provider<PhotoUploaderImpl> photoUploaderImplProvider;
        Provider<IEstimatingService> provideEstimatingServiceProvider;
        Provider<IWorkfilePhotoManager> providePhotosManagerProvider;
        Provider<IWorkfileBusinessLogic> provideWorkfileBusinessLogicProvider;
        private final UserComponentImpl userComponentImpl;
        private final WorkfileCameraComponentImpl workfileCameraComponentImpl = this;
        Provider<WorkFile> workfileProvider;

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public void inject(CameraFactory cameraFactory) {
        }

        WorkfileCameraComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AppCompatActivity appCompatActivity, WorkFile workFile, WorkfilePhotoCaptureContext workfilePhotoCaptureContext) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            this.captureContext = workfilePhotoCaptureContext;
            initialize(appCompatActivity, workFile, workfilePhotoCaptureContext);
        }

        private void initialize(AppCompatActivity appCompatActivity, WorkFile workFile, WorkfilePhotoCaptureContext workfilePhotoCaptureContext) {
            this.activityProvider = InstanceFactory.create(appCompatActivity);
            this.workfileProvider = InstanceFactory.create(workFile);
            this.provideWorkfileBusinessLogicProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory.create(this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider));
            this.providePhotosManagerProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvidePhotosManagerFactory.create(this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideEventBusProvider, this.provideWorkfileBusinessLogicProvider, this.appComponentImpl.provideDispatcherProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.provideActivityLifecycleProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider));
            this.photoProcessorImplProvider = DoubleCheck.provider((Provider) PhotoProcessorImpl_Factory.create(this.appComponentImpl.bindAppContextProvider, this.userComponentImpl.attachmentProcessorProvider));
            this.photoUploaderImplProvider = DoubleCheck.provider((Provider) PhotoUploaderImpl_Factory.create(this.providePhotosManagerProvider, this.provideWorkfileBusinessLogicProvider));
            this.provideEstimatingServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory.create(this.workfileProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public void inject(WorkfileCameraFragment workfileCameraFragment) {
            injectWorkfileCameraFragment(workfileCameraFragment);
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public void inject(WorkfileFusionAICameraActivity workfileFusionAICameraActivity) {
            injectWorkfileFusionAICameraActivity(workfileFusionAICameraActivity);
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public void inject(CameraThumbnailsFragment cameraThumbnailsFragment) {
            injectCameraThumbnailsFragment(cameraThumbnailsFragment);
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public void inject(FastPhotoCameraFragment fastPhotoCameraFragment) {
            injectFastPhotoCameraFragment(fastPhotoCameraFragment);
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public void inject(FastPhotoCaptureItemModel fastPhotoCaptureItemModel) {
            injectFastPhotoCaptureItemModel(fastPhotoCaptureItemModel);
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public IPhotoProcessor photoProcessor() {
            return this.photoProcessorImplProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public IPhotoUploader photoUploader() {
            return this.photoUploaderImplProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public IEstimatingService estimatingService() {
            return this.provideEstimatingServiceProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent
        public IWorkfileBusinessLogic workfileBusinessLogic() {
            return this.provideWorkfileBusinessLogicProvider.get();
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private WorkfileCameraFragment injectWorkfileCameraFragment(WorkfileCameraFragment workfileCameraFragment) {
            CameraFragment_MembersInjector.injectParameterCache(workfileCameraFragment, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            CameraFragment_MembersInjector.injectAppSettings(workfileCameraFragment, this.appComponentImpl.applicationSettingsService);
            CameraFragment_MembersInjector.injectPermissionManager(workfileCameraFragment, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            CameraFragment_MembersInjector.injectPermissionDelegate(workfileCameraFragment, this.authenticatedActivityComponentImpl.provideCameraPermissionDelegateProvider.get());
            WorkfileCameraFragment_MembersInjector.injectAttachmentProcessor(workfileCameraFragment, this.userComponentImpl.attachmentProcessorProvider.get());
            WorkfileCameraFragment_MembersInjector.injectPhotosController(workfileCameraFragment, this.providePhotosManagerProvider.get());
            WorkfileCameraFragment_MembersInjector.injectCaptureContext(workfileCameraFragment, this.captureContext);
            WorkfileCameraFragment_MembersInjector.injectWorkfileBusinessLogic(workfileCameraFragment, this.provideWorkfileBusinessLogicProvider.get());
            WorkfileCameraFragment_MembersInjector.injectAppViewModel(workfileCameraFragment, this.userComponentImpl.appViewModelProvider.get());
            WorkfileCameraFragment_MembersInjector.injectAnalyticsService(workfileCameraFragment, this.appComponentImpl.analyticsService);
            WorkfileCameraFragment_MembersInjector.injectAppDialog(workfileCameraFragment, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            return workfileCameraFragment;
        }

        private WorkfileFusionAICameraActivity injectWorkfileFusionAICameraActivity(WorkfileFusionAICameraActivity workfileFusionAICameraActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfileFusionAICameraActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfileFusionAICameraActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfileFusionAICameraActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfileFusionAICameraActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfileFusionAICameraActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            WorkfileFusionAICameraActivity_MembersInjector.injectUserSettingsService(workfileFusionAICameraActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return workfileFusionAICameraActivity;
        }

        private CameraThumbnailsFragment injectCameraThumbnailsFragment(CameraThumbnailsFragment cameraThumbnailsFragment) {
            CameraThumbnailsFragment_MembersInjector.injectImageLoader(cameraThumbnailsFragment, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            CameraThumbnailsFragment_MembersInjector.injectResourceResolver(cameraThumbnailsFragment, this.userComponentImpl.provideUrlResolverProvider.get());
            return cameraThumbnailsFragment;
        }

        private FastPhotoCameraFragment injectFastPhotoCameraFragment(FastPhotoCameraFragment fastPhotoCameraFragment) {
            CameraFragment_MembersInjector.injectParameterCache(fastPhotoCameraFragment, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            CameraFragment_MembersInjector.injectAppSettings(fastPhotoCameraFragment, this.appComponentImpl.applicationSettingsService);
            CameraFragment_MembersInjector.injectPermissionManager(fastPhotoCameraFragment, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            CameraFragment_MembersInjector.injectPermissionDelegate(fastPhotoCameraFragment, this.authenticatedActivityComponentImpl.provideCameraPermissionDelegateProvider.get());
            WorkfileCameraFragment_MembersInjector.injectAttachmentProcessor(fastPhotoCameraFragment, this.userComponentImpl.attachmentProcessorProvider.get());
            WorkfileCameraFragment_MembersInjector.injectPhotosController(fastPhotoCameraFragment, this.providePhotosManagerProvider.get());
            WorkfileCameraFragment_MembersInjector.injectCaptureContext(fastPhotoCameraFragment, this.captureContext);
            WorkfileCameraFragment_MembersInjector.injectWorkfileBusinessLogic(fastPhotoCameraFragment, this.provideWorkfileBusinessLogicProvider.get());
            WorkfileCameraFragment_MembersInjector.injectAppViewModel(fastPhotoCameraFragment, this.userComponentImpl.appViewModelProvider.get());
            WorkfileCameraFragment_MembersInjector.injectAnalyticsService(fastPhotoCameraFragment, this.appComponentImpl.analyticsService);
            WorkfileCameraFragment_MembersInjector.injectAppDialog(fastPhotoCameraFragment, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            FastPhotoCameraFragment_MembersInjector.injectAnalytics(fastPhotoCameraFragment, this.appComponentImpl.analyticsService);
            FastPhotoCameraFragment_MembersInjector.injectNetworkConnectivityService(fastPhotoCameraFragment, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            return fastPhotoCameraFragment;
        }

        private FastPhotoCaptureItemModel injectFastPhotoCaptureItemModel(FastPhotoCaptureItemModel fastPhotoCaptureItemModel) {
            FastPhotoCaptureItemModel_MembersInjector.injectAttachmentService(fastPhotoCaptureItemModel, this.appComponentImpl.attachmentServiceImplProvider.get());
            FastPhotoCaptureItemModel_MembersInjector.injectAnalytics(fastPhotoCaptureItemModel, this.appComponentImpl.analyticsService);
            return fastPhotoCaptureItemModel;
        }
    }

    private static final class WorkfilePhotoGalleryComponentImpl implements WorkfilePhotoGalleryComponent {
        Provider<AppCompatActivity> activityProvider;
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<IPhotoCaptureControllerFactory> bindWorkfilePhotoCaptureControllerFactoryProvider;
        Provider<EaaSSessionAlertViewController> eaaSSessionAlertViewControllerProvider;
        Provider<PhotoCaptureControllerFactory> photoCaptureControllerFactoryProvider;
        Provider<IEstimatingService> provideEstimatingServiceProvider;
        Provider<IWorkfilePhotoViewerPresenter> providePhotoViewerPresenterProvider;
        Provider<IWorkfilePhotoManager> providePhotosManagerProvider;
        Provider<ITasksService> provideTasksServiceProvider;
        Provider<WorkfileVehicleTabViewModel.Factory> provideVehicleTabViewModelFactoryProvider;
        Provider<WorkfileViewModel> provideWorkFileViewModelProvider;
        Provider<IWorkfileBusinessLogic> provideWorkfileBusinessLogicProvider;
        private final UserComponentImpl userComponentImpl;
        Provider<VehicleOptionsService> vehicleOptionsServiceProvider;
        Provider<WorkfilePhotoViewerController> viewControllerContextProvider;
        Provider<WorkfilePhotoViewerViewModel> viewModelProvider;
        private final WorkfilePhotoGalleryComponentImpl workfilePhotoGalleryComponentImpl = this;
        Provider<WorkFile> workfileProvider;

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotosController workfilePhotosController) {
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotoDetailViewModelFactory workfilePhotoDetailViewModelFactory) {
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter) {
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel) {
        }

        WorkfilePhotoGalleryComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel, WorkFile workFile, AppCompatActivity appCompatActivity, WorkfilePhotoViewerController workfilePhotoViewerController) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize(workfilePhotoViewerViewModel, workFile, appCompatActivity, workfilePhotoViewerController);
        }

        CameraFactory cameraFactory() {
            return new CameraFactory(this.userComponentImpl.bindClientFeatureServiceProvider.get());
        }

        private void initialize(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel, WorkFile workFile, AppCompatActivity appCompatActivity, WorkfilePhotoViewerController workfilePhotoViewerController) {
            dagger.internal.Factory factoryCreate = InstanceFactory.create(workFile);
            this.workfileProvider = factoryCreate;
            this.provideTasksServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideTasksServiceFactory.create(factoryCreate, this.userComponentImpl.bindTasksServiceFactoryProvider, this.userComponentImpl.appViewModelProvider));
            this.activityProvider = InstanceFactory.create(appCompatActivity);
            this.provideVehicleTabViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideVehicleTabViewModelFactoryFactory.create(this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider, this.authenticatedActivityComponentImpl.provideUSStatesProvider, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider));
            this.provideWorkfileBusinessLogicProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory.create(this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider));
            this.provideEstimatingServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory.create(this.workfileProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.eaaSSessionAlertViewControllerProvider = EaaSSessionAlertViewController_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.provideEstimatingServiceProvider, this.authenticatedActivityComponentImpl.providePermissionManagerProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.keyboardManagerProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.authenticatedActivityComponentImpl.busyIndicatorProvider, this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider);
            this.vehicleOptionsServiceProvider = VehicleOptionsService_Factory.create(this.provideEstimatingServiceProvider, this.userComponentImpl.estimatingApiProvider);
            this.provideWorkFileViewModelProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkFileViewModelFactory.create(this.userComponentImpl.bindReferenceDataServiceProvider, this.provideTasksServiceProvider, this.userComponentImpl.provideCxpQuickChatRestApiProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.authorizationServiceImplProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideResourceResolverProvider, this.appComponentImpl.bindDateFormatProvider, this.provideVehicleTabViewModelFactoryProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.workfileProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideGsonProvider, this.appComponentImpl.analyticsServiceProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.provideWorkfileBusinessLogicProvider, this.eaaSSessionAlertViewControllerProvider, this.vehicleOptionsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.provideFileSystemCacheProvider, this.provideEstimatingServiceProvider, this.userComponentImpl.buildSheetUtilProvider, this.userComponentImpl.provideTotalLossServiceProvider));
            this.providePhotosManagerProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvidePhotosManagerFactory.create(this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideEventBusProvider, this.provideWorkfileBusinessLogicProvider, this.appComponentImpl.provideDispatcherProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.provideActivityLifecycleProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider));
            PhotoCaptureControllerFactory_Factory photoCaptureControllerFactory_FactoryCreate = PhotoCaptureControllerFactory_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.providePhotosManagerProvider, this.userComponentImpl.attachmentProcessorProvider);
            this.photoCaptureControllerFactoryProvider = photoCaptureControllerFactory_FactoryCreate;
            this.bindWorkfilePhotoCaptureControllerFactoryProvider = DoubleCheck.provider((Provider) photoCaptureControllerFactory_FactoryCreate);
            this.viewControllerContextProvider = InstanceFactory.create(workfilePhotoViewerController);
            this.viewModelProvider = InstanceFactory.create(workfilePhotoViewerViewModel);
            this.providePhotoViewerPresenterProvider = DoubleCheck.provider((Provider) WorkfilePhotoGalleryModule_Companion_ProvidePhotoViewerPresenterFactory.create(this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.bindWorkfilePhotoCaptureControllerFactoryProvider, this.providePhotosManagerProvider, this.viewControllerContextProvider, this.viewModelProvider, this.provideWorkfileBusinessLogicProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.provideActivityLifecycleProvider, this.appComponentImpl.provideCameraParameterCacheProvider, this.authenticatedActivityComponentImpl.providePermissionManagerProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotoViewerActivity workfilePhotoViewerActivity) {
            injectWorkfilePhotoViewerActivity(workfilePhotoViewerActivity);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotoViewerController workfilePhotoViewerController) {
            injectWorkfilePhotoViewerController(workfilePhotoViewerController);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotoViewerFragment workfilePhotoViewerFragment) {
            injectWorkfilePhotoViewerFragment(workfilePhotoViewerFragment);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
            injectWorkfilePhotoCaptureController(workfilePhotoCaptureController);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfileLicensePlatePhotoDetailViewModel workfileLicensePlatePhotoDetailViewModel) {
            injectWorkfileLicensePlatePhotoDetailViewModel(workfileLicensePlatePhotoDetailViewModel);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfileOdometerDetailViewModel workfileOdometerDetailViewModel) {
            injectWorkfileOdometerDetailViewModel(workfileOdometerDetailViewModel);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfileFuelDetailViewModel workfileFuelDetailViewModel) {
            injectWorkfileFuelDetailViewModel(workfileFuelDetailViewModel);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public void inject(WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel) {
            injectWorkfileLabelPhotoDetailViewModel(workfileLabelPhotoDetailViewModel);
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public IWorkfileBusinessLogic getWorkfileBusinessLogic() {
            return this.provideWorkfileBusinessLogicProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public WorkfileViewModel getWorkfileViewModel() {
            return this.provideWorkFileViewModelProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent
        public IWorkfilePhotoViewerPresenter getPresenter() {
            return this.providePhotoViewerPresenterProvider.get();
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private WorkfilePhotoViewerActivity injectWorkfilePhotoViewerActivity(WorkfilePhotoViewerActivity workfilePhotoViewerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfilePhotoViewerActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfilePhotoViewerActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfilePhotoViewerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfilePhotoViewerActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfilePhotoViewerActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            WorkfilePhotoViewerActivity_MembersInjector.injectAppViewModel(workfilePhotoViewerActivity, this.userComponentImpl.appViewModelProvider.get());
            WorkfilePhotoViewerActivity_MembersInjector.injectClientFeatureService(workfilePhotoViewerActivity, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return workfilePhotoViewerActivity;
        }

        private WorkfilePhotoViewerController injectWorkfilePhotoViewerController(WorkfilePhotoViewerController workfilePhotoViewerController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfilePhotoViewerController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfilePhotoViewerController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfilePhotoViewerController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfilePhotoViewerController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfilePhotoViewerController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfilePhotoViewerController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfilePhotoViewerController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return workfilePhotoViewerController;
        }

        private WorkfilePhotoViewerFragment injectWorkfilePhotoViewerFragment(WorkfilePhotoViewerFragment workfilePhotoViewerFragment) {
            WorkfilePhotoViewerFragment_MembersInjector.injectImageLoader(workfilePhotoViewerFragment, this.authenticatedActivityComponentImpl.bindImageLoaderProvider.get());
            WorkfilePhotoViewerFragment_MembersInjector.injectAttachmentResourceResolver(workfilePhotoViewerFragment, this.userComponentImpl.provideUrlResolverProvider.get());
            return workfilePhotoViewerFragment;
        }

        private WorkfilePhotoCaptureController injectWorkfilePhotoCaptureController(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
            ActivityViewController_MembersInjector.injectPermissionManager(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(workfilePhotoCaptureController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(workfilePhotoCaptureController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(workfilePhotoCaptureController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectNetworkConnectivityService(workfilePhotoCaptureController, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectWorkfileViewModel(workfilePhotoCaptureController, this.provideWorkFileViewModelProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectWorkfileBusinessLogic(workfilePhotoCaptureController, this.provideWorkfileBusinessLogicProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectCameraFactory(workfilePhotoCaptureController, cameraFactory());
            WorkfilePhotoCaptureController_MembersInjector.injectAppViewModel(workfilePhotoCaptureController, this.userComponentImpl.appViewModelProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectSharedPref(workfilePhotoCaptureController, this.appComponentImpl.sharedPreferences);
            WorkfilePhotoCaptureController_MembersInjector.injectCameraParamCache(workfilePhotoCaptureController, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            WorkfilePhotoCaptureController_MembersInjector.injectGson(workfilePhotoCaptureController, this.appComponentImpl.provideGsonProvider.get());
            return workfilePhotoCaptureController;
        }

        private WorkfileLicensePlatePhotoDetailViewModel injectWorkfileLicensePlatePhotoDetailViewModel(WorkfileLicensePlatePhotoDetailViewModel workfileLicensePlatePhotoDetailViewModel) {
            WorkfilePhotoDetailViewModel_MembersInjector.injectAnalyticsService(workfileLicensePlatePhotoDetailViewModel, this.appComponentImpl.analyticsService);
            return workfileLicensePlatePhotoDetailViewModel;
        }

        private WorkfileOdometerDetailViewModel injectWorkfileOdometerDetailViewModel(WorkfileOdometerDetailViewModel workfileOdometerDetailViewModel) {
            WorkfilePhotoDetailViewModel_MembersInjector.injectAnalyticsService(workfileOdometerDetailViewModel, this.appComponentImpl.analyticsService);
            return workfileOdometerDetailViewModel;
        }

        private WorkfileFuelDetailViewModel injectWorkfileFuelDetailViewModel(WorkfileFuelDetailViewModel workfileFuelDetailViewModel) {
            WorkfilePhotoDetailViewModel_MembersInjector.injectAnalyticsService(workfileFuelDetailViewModel, this.appComponentImpl.analyticsService);
            return workfileFuelDetailViewModel;
        }

        private WorkfileLabelPhotoDetailViewModel injectWorkfileLabelPhotoDetailViewModel(WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel) {
            WorkfilePhotoDetailViewModel_MembersInjector.injectAnalyticsService(workfileLabelPhotoDetailViewModel, this.appComponentImpl.analyticsService);
            return workfileLabelPhotoDetailViewModel;
        }
    }

    private static final class JumpStartComponentImpl implements JumpStartComponent {
        Provider<AppCompatActivity> activityProvider;
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<EaaSSessionAlertViewController> eaaSSessionAlertViewControllerProvider;
        private final JumpStartComponentImpl jumpStartComponentImpl = this;
        Provider<IEstimatingService> provideEstimatingServiceProvider;
        Provider<IJumpStartService> provideJumpStartServiceProvider;
        Provider<ITasksService> provideTasksServiceProvider;
        Provider<WorkfileVehicleTabViewModel.Factory> provideVehicleTabViewModelFactoryProvider;
        Provider<WorkfileViewModel> provideWorkFileViewModelProvider;
        Provider<IWorkfileBusinessLogic> provideWorkfileBusinessLogicProvider;
        Provider<WorkfileController> provideWorkfileControllerProvider;
        private final UserComponentImpl userComponentImpl;
        Provider<VehicleOptionsService> vehicleOptionsServiceProvider;
        Provider<WorkFile> workfileProvider;

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public void inject(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public void inject(JumpStartViewModel jumpStartViewModel) {
        }

        JumpStartComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AppCompatActivity appCompatActivity, WorkFile workFile) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize(appCompatActivity, workFile);
        }

        private void initialize(AppCompatActivity appCompatActivity, WorkFile workFile) {
            this.activityProvider = InstanceFactory.create(appCompatActivity);
            this.workfileProvider = InstanceFactory.create(workFile);
            this.provideWorkfileBusinessLogicProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory.create(this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider));
            this.provideTasksServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideTasksServiceFactory.create(this.workfileProvider, this.userComponentImpl.bindTasksServiceFactoryProvider, this.userComponentImpl.appViewModelProvider));
            this.provideVehicleTabViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideVehicleTabViewModelFactoryFactory.create(this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider, this.authenticatedActivityComponentImpl.provideUSStatesProvider, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider));
            this.provideEstimatingServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory.create(this.workfileProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.eaaSSessionAlertViewControllerProvider = EaaSSessionAlertViewController_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.provideEstimatingServiceProvider, this.authenticatedActivityComponentImpl.providePermissionManagerProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.keyboardManagerProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.authenticatedActivityComponentImpl.busyIndicatorProvider, this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider);
            this.vehicleOptionsServiceProvider = VehicleOptionsService_Factory.create(this.provideEstimatingServiceProvider, this.userComponentImpl.estimatingApiProvider);
            this.provideWorkFileViewModelProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkFileViewModelFactory.create(this.userComponentImpl.bindReferenceDataServiceProvider, this.provideTasksServiceProvider, this.userComponentImpl.provideCxpQuickChatRestApiProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.authorizationServiceImplProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideResourceResolverProvider, this.appComponentImpl.bindDateFormatProvider, this.provideVehicleTabViewModelFactoryProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.workfileProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideGsonProvider, this.appComponentImpl.analyticsServiceProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.provideWorkfileBusinessLogicProvider, this.eaaSSessionAlertViewControllerProvider, this.vehicleOptionsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.provideFileSystemCacheProvider, this.provideEstimatingServiceProvider, this.userComponentImpl.buildSheetUtilProvider, this.userComponentImpl.provideTotalLossServiceProvider));
            this.provideJumpStartServiceProvider = DoubleCheck.provider((Provider) JumpStartModule_Companion_ProvideJumpStartServiceFactory.create(this.workfileProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.provideAssetManagerProvider, this.provideEstimatingServiceProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.provideJumpstartPerfTracerProvider));
            this.provideWorkfileControllerProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory.create(this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.provideWorkFileViewModelProvider, this.provideWorkfileBusinessLogicProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public void inject(JumpstartActivity jumpstartActivity) {
            injectJumpstartActivity(jumpstartActivity);
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public IWorkfileBusinessLogic getWorkfileBusinessLogic() {
            return this.provideWorkfileBusinessLogicProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public WorkfileViewModel getWorkfileViewModel() {
            return this.provideWorkFileViewModelProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public IJumpStartService getJumpStartService() {
            return this.provideJumpStartServiceProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent
        public WorkfileController getWorkfileController() {
            return this.provideWorkfileControllerProvider.get();
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private JumpstartActivity injectJumpstartActivity(JumpstartActivity jumpstartActivity) {
            BaseActivity_MembersInjector.injectAppDialog(jumpstartActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(jumpstartActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(jumpstartActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(jumpstartActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(jumpstartActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            JumpstartActivity_MembersInjector.injectAppViewModel(jumpstartActivity, this.userComponentImpl.appViewModelProvider.get());
            JumpstartActivity_MembersInjector.injectEventBus(jumpstartActivity, this.appComponentImpl.provideEventBusProvider.get());
            JumpstartActivity_MembersInjector.injectUserSettingsService(jumpstartActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            JumpstartActivity_MembersInjector.injectOktaService(jumpstartActivity, this.appComponentImpl.oktaServiceProvider.get());
            JumpstartActivity_MembersInjector.injectNetworkConnectivityService(jumpstartActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            JumpstartActivity_MembersInjector.injectAssetManager(jumpstartActivity, this.appComponentImpl.provideAssetManagerProvider.get());
            JumpstartActivity_MembersInjector.injectClaimOfficeImpactPoints(jumpstartActivity, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            JumpstartActivity_MembersInjector.injectSvgCache(jumpstartActivity, this.appComponentImpl.provideSVGCacheProvider.get());
            JumpstartActivity_MembersInjector.injectSvgRestApi(jumpstartActivity, this.userComponentImpl.provideSVGRestApiProvider.get());
            JumpstartActivity_MembersInjector.injectWorkfileLockPromptProvider(jumpstartActivity, this.authenticatedActivityComponentImpl.workfileLockPromptProvider());
            return jumpstartActivity;
        }
    }

    private static final class TotalLossComponentImpl implements TotalLossComponent {
        Provider<AppCompatActivity> activityProvider;
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<EaaSSessionAlertViewController> eaaSSessionAlertViewControllerProvider;
        Provider<IEstimatingService> provideEstimatingServiceProvider;
        Provider<ITasksService> provideTasksServiceProvider;
        Provider<WorkfileVehicleTabViewModel.Factory> provideVehicleTabViewModelFactoryProvider;
        Provider<WorkfileViewModel> provideWorkFileViewModelProvider;
        Provider<IWorkfileBusinessLogic> provideWorkfileBusinessLogicProvider;
        Provider<WorkfileController> provideWorkfileControllerProvider;
        private final TotalLossComponentImpl totalLossComponentImpl = this;
        private final UserComponentImpl userComponentImpl;
        Provider<VehicleOptionsService> vehicleOptionsServiceProvider;
        Provider<WorkFile> workfileProvider;

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public void inject(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public void inject(TotalLossViewModel totalLossViewModel) {
        }

        TotalLossComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl, AppCompatActivity appCompatActivity, WorkFile workFile) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize(appCompatActivity, workFile);
        }

        private void initialize(AppCompatActivity appCompatActivity, WorkFile workFile) {
            this.activityProvider = InstanceFactory.create(appCompatActivity);
            this.workfileProvider = InstanceFactory.create(workFile);
            this.provideWorkfileBusinessLogicProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileBusinessLogicFactory.create(this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider));
            this.provideTasksServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideTasksServiceFactory.create(this.workfileProvider, this.userComponentImpl.bindTasksServiceFactoryProvider, this.userComponentImpl.appViewModelProvider));
            this.provideVehicleTabViewModelFactoryProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideVehicleTabViewModelFactoryFactory.create(this.userComponentImpl.provideResourceResolverProvider, this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.activityProvider, this.workfileProvider, this.authenticatedActivityComponentImpl.provideUSStatesProvider, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider));
            this.provideEstimatingServiceProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory.create(this.workfileProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.estimatingApiProvider, this.userComponentImpl.provideEstimatingSessionManagerProvider, this.userComponentImpl.appViewModelProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
            this.eaaSSessionAlertViewControllerProvider = EaaSSessionAlertViewController_Factory.create(this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.provideEstimatingServiceProvider, this.authenticatedActivityComponentImpl.providePermissionManagerProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.keyboardManagerProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.authenticatedActivityComponentImpl.busyIndicatorProvider, this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider);
            this.vehicleOptionsServiceProvider = VehicleOptionsService_Factory.create(this.provideEstimatingServiceProvider, this.userComponentImpl.estimatingApiProvider);
            this.provideWorkFileViewModelProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkFileViewModelFactory.create(this.userComponentImpl.bindReferenceDataServiceProvider, this.provideTasksServiceProvider, this.userComponentImpl.provideCxpQuickChatRestApiProvider, this.userComponentImpl.provideWorkFileRestApiProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.userComponentImpl.appViewModelProvider, this.userComponentImpl.provideUserSettingsServiceProvider, this.appComponentImpl.authorizationServiceImplProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideResourceResolverProvider, this.appComponentImpl.bindDateFormatProvider, this.provideVehicleTabViewModelFactoryProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.workfileProvider, this.userComponentImpl.bindWorkfileServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideGsonProvider, this.appComponentImpl.analyticsServiceProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.userComponentImpl.bindClientFeatureServiceProvider, this.provideWorkfileBusinessLogicProvider, this.eaaSSessionAlertViewControllerProvider, this.vehicleOptionsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.provideFileSystemCacheProvider, this.provideEstimatingServiceProvider, this.userComponentImpl.buildSheetUtilProvider, this.userComponentImpl.provideTotalLossServiceProvider));
            this.provideWorkfileControllerProvider = DoubleCheck.provider((Provider) WorkfileCommonModule_Companion_ProvideWorkfileControllerFactory.create(this.appComponentImpl.provideEventBusProvider, this.authenticatedActivityComponentImpl.bindActivityContextProvider, this.provideWorkFileViewModelProvider, this.provideWorkfileBusinessLogicProvider, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider, this.appComponentImpl.analyticsServiceProvider, this.authenticatedActivityComponentImpl.workfileLockPromptProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public void inject(TotalLossActivity totalLossActivity) {
            injectTotalLossActivity(totalLossActivity);
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public IWorkfileBusinessLogic getWorkfileBusinessLogic() {
            return this.provideWorkfileBusinessLogicProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public WorkfileViewModel getWorkfileViewModel() {
            return this.provideWorkFileViewModelProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public WorkfileController getWorkfileController() {
            return this.provideWorkfileControllerProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public IEstimatingService getEstimatingService() {
            return this.provideEstimatingServiceProvider.get();
        }

        @Override // com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent
        public EaaSSessionAlertViewController getEaaSSessionAlertViewController() {
            return injectEaaSSessionAlertViewController(EaaSSessionAlertViewController_Factory.newInstance(this.authenticatedActivityComponentImpl.bindActivityContextProvider.get(), this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get(), this.provideEstimatingServiceProvider.get()));
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private TotalLossActivity injectTotalLossActivity(TotalLossActivity totalLossActivity) {
            BaseActivity_MembersInjector.injectAppDialog(totalLossActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(totalLossActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(totalLossActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(totalLossActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(totalLossActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            TotalLossActivity_MembersInjector.injectAppViewModel(totalLossActivity, this.userComponentImpl.appViewModelProvider.get());
            TotalLossActivity_MembersInjector.injectEventBus(totalLossActivity, this.appComponentImpl.provideEventBusProvider.get());
            TotalLossActivity_MembersInjector.injectNetworkConnectivityService(totalLossActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            TotalLossActivity_MembersInjector.injectUserSettingsService(totalLossActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            TotalLossActivity_MembersInjector.injectSharedPreferences(totalLossActivity, this.appComponentImpl.sharedPreferences);
            TotalLossActivity_MembersInjector.injectClientFeatureService(totalLossActivity, this.userComponentImpl.clientFeatureService());
            TotalLossActivity_MembersInjector.injectClaimOfficeImpactPoints(totalLossActivity, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            return totalLossActivity;
        }

        private EaaSSessionAlertViewController injectEaaSSessionAlertViewController(EaaSSessionAlertViewController eaaSSessionAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(eaaSSessionAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(eaaSSessionAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(eaaSSessionAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(eaaSSessionAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(eaaSSessionAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(eaaSSessionAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(eaaSSessionAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return eaaSSessionAlertViewController;
        }
    }

    private static final class PaysheetComponentImpl implements PaysheetComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        private final PaysheetComponentImpl paysheetComponentImpl = this;
        Provider<QuickSearchViewModel> quickSearchViewModelProvider;
        private final UserComponentImpl userComponentImpl;

        PaysheetComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize();
        }

        WorkFileSearchListViewModel workFileSearchListViewModel() {
            return new WorkFileSearchListViewModel(this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.provideEventBusProvider.get(), this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.workfileSearchServiceProvider.get(), this.userComponentImpl.provideMRUWorkfilesServiceProvider.get(), this.userComponentImpl.provideMruSearchTermServiceProvider.get());
        }

        SavedSearchesViewModel savedSearchesViewModel() {
            return new SavedSearchesViewModel(this.userComponentImpl.provideMruSearchTermServiceProvider.get(), this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.workfileSearchServiceProvider.get(), this.appComponentImpl.provideEventBusProvider.get());
        }

        NoSearchResultsFoundViewModel noSearchResultsFoundViewModel() {
            return new NoSearchResultsFoundViewModel(this.userComponentImpl.appViewModelProvider.get(), this.userComponentImpl.workfileSearchServiceProvider.get());
        }

        WorkfileSearchViewModel workfileSearchViewModel() {
            return new WorkfileSearchViewModel(this.userComponentImpl.appViewModelProvider.get(), workFileSearchListViewModel(), savedSearchesViewModel(), TipTileViewModel_Factory.newInstance(), new CreateWorkfileViewModel(), noSearchResultsFoundViewModel());
        }

        private void initialize() {
            this.quickSearchViewModelProvider = DoubleCheck.provider((Provider) QuickSearchViewModel_Factory.create(this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.workfileSearchServiceProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.myPay.paySheet.PaysheetComponent
        public void inject(PaysheetActivity paysheetActivity) {
            injectPaysheetActivity(paysheetActivity);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private PaysheetActivity injectPaysheetActivity(PaysheetActivity paysheetActivity) {
            BaseActivity_MembersInjector.injectAppDialog(paysheetActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(paysheetActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(paysheetActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(paysheetActivity, this.appComponentImpl.analyticsService);
            PaysheetActivity_MembersInjector.injectAppViewModel(paysheetActivity, this.userComponentImpl.appViewModelProvider.get());
            PaysheetActivity_MembersInjector.injectFsCache(paysheetActivity, this.appComponentImpl.provideSecureFileSystemCacheProvider.get());
            PaysheetActivity_MembersInjector.injectWorkfileService(paysheetActivity, this.userComponentImpl.bindWorkfileServiceProvider.get());
            PaysheetActivity_MembersInjector.injectCorePayrollMgmtApiProvider(paysheetActivity, this.userComponentImpl.oneCoreApiProvider.get());
            PaysheetActivity_MembersInjector.injectPayrollApiProvider(paysheetActivity, this.userComponentImpl.hRPayrollManagementApiProvider.get());
            PaysheetActivity_MembersInjector.injectPermissionUtil(paysheetActivity, this.userComponentImpl.getPermissionUtil());
            PaysheetActivity_MembersInjector.injectPaysheetCache(paysheetActivity, this.userComponentImpl.providePaySheetCacheProvider.get());
            PaysheetActivity_MembersInjector.injectSearchViewModel(paysheetActivity, workfileSearchViewModel());
            PaysheetActivity_MembersInjector.injectQuickSearchViewModel(paysheetActivity, this.quickSearchViewModelProvider.get());
            PaysheetActivity_MembersInjector.injectAttachmentService(paysheetActivity, this.appComponentImpl.attachmentServiceImplProvider.get());
            PaysheetActivity_MembersInjector.injectSettingsService(paysheetActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            PaysheetActivity_MembersInjector.injectAssetManager(paysheetActivity, this.appComponentImpl.provideAssetManagerProvider.get());
            PaysheetActivity_MembersInjector.injectPendoService(paysheetActivity, this.appComponentImpl.pendoService);
            return paysheetActivity;
        }
    }

    private static final class RoSearchComponentImpl implements RoSearchComponent {
        private final AppComponentImpl appComponentImpl;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl;
        Provider<QuickSearchViewModel> quickSearchViewModelProvider;
        private final RoSearchComponentImpl roSearchComponentImpl = this;
        private final UserComponentImpl userComponentImpl;

        RoSearchComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            this.authenticatedActivityComponentImpl = authenticatedActivityComponentImpl;
            initialize();
        }

        WorkFileSearchListViewModel workFileSearchListViewModel() {
            return new WorkFileSearchListViewModel(this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.provideEventBusProvider.get(), this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.workfileSearchServiceProvider.get(), this.userComponentImpl.provideMRUWorkfilesServiceProvider.get(), this.userComponentImpl.provideMruSearchTermServiceProvider.get());
        }

        SavedSearchesViewModel savedSearchesViewModel() {
            return new SavedSearchesViewModel(this.userComponentImpl.provideMruSearchTermServiceProvider.get(), this.userComponentImpl.appViewModelProvider.get(), this.appComponentImpl.analyticsService, this.userComponentImpl.workfileSearchServiceProvider.get(), this.appComponentImpl.provideEventBusProvider.get());
        }

        NoSearchResultsFoundViewModel noSearchResultsFoundViewModel() {
            return new NoSearchResultsFoundViewModel(this.userComponentImpl.appViewModelProvider.get(), this.userComponentImpl.workfileSearchServiceProvider.get());
        }

        WorkfileSearchViewModel workfileSearchViewModel() {
            return new WorkfileSearchViewModel(this.userComponentImpl.appViewModelProvider.get(), workFileSearchListViewModel(), savedSearchesViewModel(), TipTileViewModel_Factory.newInstance(), new CreateWorkfileViewModel(), noSearchResultsFoundViewModel());
        }

        private void initialize() {
            this.quickSearchViewModelProvider = DoubleCheck.provider((Provider) QuickSearchViewModel_Factory.create(this.userComponentImpl.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.workfileSearchServiceProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.roSearch.RoSearchComponent
        public void inject(RoSearchActivity roSearchActivity) {
            injectRoSearchActivity(roSearchActivity);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.authenticatedActivityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.authenticatedActivityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.authenticatedActivityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private RoSearchActivity injectRoSearchActivity(RoSearchActivity roSearchActivity) {
            BaseActivity_MembersInjector.injectAppDialog(roSearchActivity, this.authenticatedActivityComponentImpl.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(roSearchActivity, this.authenticatedActivityComponentImpl.keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(roSearchActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(roSearchActivity, this.appComponentImpl.analyticsService);
            RoSearchActivity_MembersInjector.injectAppViewModel(roSearchActivity, this.userComponentImpl.appViewModelProvider.get());
            RoSearchActivity_MembersInjector.injectAttachmentService(roSearchActivity, this.appComponentImpl.attachmentServiceImplProvider.get());
            RoSearchActivity_MembersInjector.injectSearchViewModel(roSearchActivity, workfileSearchViewModel());
            RoSearchActivity_MembersInjector.injectQuickSearchViewModel(roSearchActivity, this.quickSearchViewModelProvider.get());
            RoSearchActivity_MembersInjector.injectWorkfileSearchService(roSearchActivity, this.userComponentImpl.workfileSearchServiceProvider.get());
            return roSearchActivity;
        }
    }

    private static final class AuthenticatedActivityComponentImpl implements AuthenticatedActivityComponent {
        Provider<BaseActivity> activityProvider;
        Provider<ActivityUINavigator> activityUINavigatorProvider;
        private final AppComponentImpl appComponentImpl;
        Provider<ApplicationDialogImpl> applicationDialogImplProvider;
        private final AuthenticatedActivityComponentImpl authenticatedActivityComponentImpl = this;
        Provider<Context> bindActivityContextProvider;
        Provider<ApplicationDialog> bindApplicationDialogProvider;
        Provider<UINavigator> bindContentNavigatorProvider;
        Provider<IDialogErrorLogger> bindDialogErrorLoggerProvider;
        Provider<ImageLoader> bindImageLoaderProvider;
        Provider<Launcher> bindLauncherProvider;
        Provider<IWorkfileLauncher> bindWorkFileLauncherProvider;
        Provider<BusyIndicator> busyIndicatorProvider;
        Provider<GlideImageLoader> glideImageLoaderProvider;
        Provider<KeyboardManager> keyboardManagerProvider;
        Provider<LauncherImpl> launcherImplProvider;
        Provider<Lifecycle> provideActivityLifecycleProvider;
        Provider<ICameraPermissionDelegate> provideCameraPermissionDelegateProvider;
        Provider<PermissionManagerDelegate> providePermissionManagerDelegateProvider;
        Provider<IPermissionManager> providePermissionManagerProvider;
        Provider<StatesList> provideUSStatesProvider;
        Provider<WorkerRestAPI> provideWorkerRestApiProvider;
        Provider<IWorkerService> provideWorkerServiceProvider;
        private final UserComponentImpl userComponentImpl;
        Provider<WorkfileLauncher> workfileLauncherProvider;
        Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(EstimatingSessionIndicatorView estimatingSessionIndicatorView) {
        }

        AuthenticatedActivityComponentImpl(AppComponentImpl appComponentImpl, UserComponentImpl userComponentImpl, BaseActivity baseActivity) {
            this.appComponentImpl = appComponentImpl;
            this.userComponentImpl = userComponentImpl;
            initialize(baseActivity);
        }

        KeyboardManager keyboardManager() {
            return new KeyboardManager(this.bindActivityContextProvider.get());
        }

        BusyIndicator busyIndicator() {
            return new BusyIndicator(this.bindActivityContextProvider.get());
        }

        SessionErrorAlertViewModel sessionErrorAlertViewModel() {
            return new SessionErrorAlertViewModel(this.appComponentImpl.passcodeServiceImplProvider.get(), this.appComponentImpl.bindAuthenticationServiceProvider.get(), this.appComponentImpl.oktaServiceProvider.get(), this.bindActivityContextProvider.get(), this.appComponentImpl.clientInfo(), this.appComponentImpl.authenticationRequestFactoryProvider.get());
        }

        DeviceOrientationService deviceOrientationService() {
            return new DeviceOrientationService(this.appComponentImpl.bindAppContextProvider.get());
        }

        SopItemDetailFactory sopItemDetailFactory() {
            return new SopItemDetailFactory(this.appComponentImpl.bindDateFormatProvider.get());
        }

        WorkfileLockPromptProvider workfileLockPromptProvider() {
            return new WorkfileLockPromptProvider(this.appComponentImpl.analyticsService, this.userComponentImpl.appViewModelProvider.get());
        }

        ActivityUINavigator activityUINavigator() {
            return new ActivityUINavigator(this.bindActivityContextProvider.get());
        }

        private void initialize(BaseActivity baseActivity) {
            dagger.internal.Factory factoryCreate = InstanceFactory.create(baseActivity);
            this.activityProvider = factoryCreate;
            this.bindActivityContextProvider = DoubleCheck.provider((Provider) factoryCreate);
            this.bindDialogErrorLoggerProvider = DoubleCheck.provider((Provider) DialogErrorLogger_Factory.create());
            ApplicationDialogImpl_Factory applicationDialogImpl_FactoryCreate = ApplicationDialogImpl_Factory.create(this.bindActivityContextProvider, this.appComponentImpl.analyticsServiceProvider, this.bindDialogErrorLoggerProvider);
            this.applicationDialogImplProvider = applicationDialogImpl_FactoryCreate;
            Provider<ApplicationDialog> provider = DoubleCheck.provider((Provider) applicationDialogImpl_FactoryCreate);
            this.bindApplicationDialogProvider = provider;
            Provider<PermissionManagerDelegate> provider2 = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvidePermissionManagerDelegateFactory.create(provider));
            this.providePermissionManagerDelegateProvider = provider2;
            this.providePermissionManagerProvider = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvidePermissionManagerFactory.create(this.activityProvider, provider2, this.appComponentImpl.providePermissionServiceProvider));
            ActivityUINavigator_Factory activityUINavigator_FactoryCreate = ActivityUINavigator_Factory.create(this.bindActivityContextProvider);
            this.activityUINavigatorProvider = activityUINavigator_FactoryCreate;
            this.bindContentNavigatorProvider = DoubleCheck.provider((Provider) activityUINavigator_FactoryCreate);
            Provider<WorkerRestAPI> provider3 = DoubleCheck.provider((Provider) AuthenticatedActivityModule_Companion_ProvideWorkerRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideWorkerRestApiProvider = provider3;
            this.provideWorkerServiceProvider = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvideWorkerServiceFactory.create(provider3));
            this.provideUSStatesProvider = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvideUSStatesFactory.create(this.activityProvider));
            this.provideCameraPermissionDelegateProvider = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvideCameraPermissionDelegateFactory.create(this.providePermissionManagerProvider, this.bindApplicationDialogProvider));
            GlideImageLoader_Factory glideImageLoader_FactoryCreate = GlideImageLoader_Factory.create(this.activityProvider, this.appComponentImpl.provideApiHeadersInterceptorProvider, this.userComponentImpl.provideResourceResolverProvider);
            this.glideImageLoaderProvider = glideImageLoader_FactoryCreate;
            this.bindImageLoaderProvider = DoubleCheck.provider((Provider) glideImageLoader_FactoryCreate);
            WorkfileLauncher_Factory workfileLauncher_FactoryCreate = WorkfileLauncher_Factory.create(this.activityUINavigatorProvider, this.appComponentImpl.provideEventBusProvider, this.userComponentImpl.provideMRUWorkfilesServiceProvider, this.userComponentImpl.provideWorkfileRepositoryProvider, this.userComponentImpl.appViewModelProvider);
            this.workfileLauncherProvider = workfileLauncher_FactoryCreate;
            this.bindWorkFileLauncherProvider = DoubleCheck.provider((Provider) workfileLauncher_FactoryCreate);
            LauncherImpl_Factory launcherImpl_FactoryCreate = LauncherImpl_Factory.create(this.bindActivityContextProvider, this.appComponentImpl.analyticsServiceProvider);
            this.launcherImplProvider = launcherImpl_FactoryCreate;
            this.bindLauncherProvider = DoubleCheck.provider((Provider) launcherImpl_FactoryCreate);
            this.workfileLockPromptProvider = WorkfileLockPromptProvider_Factory.create(this.appComponentImpl.analyticsServiceProvider, this.userComponentImpl.appViewModelProvider);
            this.keyboardManagerProvider = KeyboardManager_Factory.create(this.bindActivityContextProvider);
            this.busyIndicatorProvider = BusyIndicator_Factory.create(this.bindActivityContextProvider);
            this.provideActivityLifecycleProvider = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvideActivityLifecycleFactory.create(this.activityProvider));
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(AppStartupActivity appStartupActivity) {
            injectAppStartupActivity(appStartupActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(LoginActivity loginActivity) {
            injectLoginActivity(loginActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(PinLoginActivity pinLoginActivity) {
            injectPinLoginActivity(pinLoginActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(ErrorReportActivity errorReportActivity) {
            injectErrorReportActivity(errorReportActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FeedbackActivity feedbackActivity) {
            injectFeedbackActivity(feedbackActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(VinScannerActivity vinScannerActivity) {
            injectVinScannerActivity(vinScannerActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(MainActivity mainActivity) {
            injectMainActivity(mainActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(LegalActivity legalActivity) {
            injectLegalActivity(legalActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(MyAccountPhotoActivity myAccountPhotoActivity) {
            injectMyAccountPhotoActivity(myAccountPhotoActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(MyAccountPreviewPhotoActivity myAccountPreviewPhotoActivity) {
            injectMyAccountPreviewPhotoActivity(myAccountPreviewPhotoActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(EditMyAccountActivity editMyAccountActivity) {
            injectEditMyAccountActivity(editMyAccountActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(MyPayWebActivity myPayWebActivity) {
            injectMyPayWebActivity(myPayWebActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(KpiActivity kpiActivity) {
            injectKpiActivity(kpiActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(SettingsActivity settingsActivity) {
            injectSettingsActivity(settingsActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FastIdIntroActivity fastIdIntroActivity) {
            injectFastIdIntroActivity(fastIdIntroActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FastIdScannerActivity fastIdScannerActivity) {
            injectFastIdScannerActivity(fastIdScannerActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(DiagnosticScanReportActivity diagnosticScanReportActivity) {
            injectDiagnosticScanReportActivity(diagnosticScanReportActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FastPhotoIntroActivity fastPhotoIntroActivity) {
            injectFastPhotoIntroActivity(fastPhotoIntroActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FastPhotoCameraActivity fastPhotoCameraActivity) {
            injectFastPhotoCameraActivity(fastPhotoCameraActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FastPhotoCompleteActivity fastPhotoCompleteActivity) {
            injectFastPhotoCompleteActivity(fastPhotoCompleteActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileActivity workfileActivity) {
            injectWorkfileActivity(workfileActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileCameraActivity workfileCameraActivity) {
            injectWorkfileCameraActivity(workfileCameraActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfilePhotoViewerActivity workfilePhotoViewerActivity) {
            injectWorkfilePhotoViewerActivity(workfilePhotoViewerActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(SopItemDetailActivity sopItemDetailActivity) {
            injectSopItemDetailActivity(sopItemDetailActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileTaskDetailActivity workfileTaskDetailActivity) {
            injectWorkfileTaskDetailActivity(workfileTaskDetailActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(RFCameraActivity rFCameraActivity) {
            injectRFCameraActivity(rFCameraActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(RFCameraFragment rFCameraFragment) {
            injectRFCameraFragment(rFCameraFragment);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(CameraFragment cameraFragment) {
            injectCameraFragment(cameraFragment);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(CameraThumbnailsFragment cameraThumbnailsFragment) {
            injectCameraThumbnailsFragment(cameraThumbnailsFragment);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkOrderDetailsActivity workOrderDetailsActivity) {
            injectWorkOrderDetailsActivity(workOrderDetailsActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(CodesFragment codesFragment) {
            injectCodesFragment(codesFragment);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
            injectWorkfileTaskDetailFragment(workfileTaskDetailFragment);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
            injectFastPhotoCompleteViewModel(fastPhotoCompleteViewModel);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileTaskDetailViewModel workfileTaskDetailViewModel) {
            injectWorkfileTaskDetailViewModel(workfileTaskDetailViewModel);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(RFLogsActivity rFLogsActivity) {
            injectRFLogsActivity(rFLogsActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(RepairMethodsActivity repairMethodsActivity) {
            injectRepairMethodsActivity(repairMethodsActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(VehicleEquipmentReportActivity vehicleEquipmentReportActivity) {
            injectVehicleEquipmentReportActivity(vehicleEquipmentReportActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(JumpstartActivity jumpstartActivity) {
            injectJumpstartActivity(jumpstartActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(TotalLossActivity totalLossActivity) {
            injectTotalLossActivity(totalLossActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(PDFViewerActivity pDFViewerActivity) {
            injectPDFViewerActivity(pDFViewerActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(TLValuationRequestActivity tLValuationRequestActivity) {
            injectTLValuationRequestActivity(tLValuationRequestActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileFusionAICameraActivity workfileFusionAICameraActivity) {
            injectWorkfileFusionAICameraActivity(workfileFusionAICameraActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity) {
            injectWorkfileFusionAIPhotoViewerActivity(workfileFusionAIPhotoViewerActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public void inject(TimeCardDetailActivity timeCardDetailActivity) {
            injectTimeCardDetailActivity(timeCardDetailActivity);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public AuthenticatedViewControllerComponent.Factory getVcComponentFactory() {
            return new AuthenticatedViewControllerComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public FeedbackComponent.Factory getFeedbackComponentFactory() {
            return new FeedbackComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public VinScanActivityComponent.Factory getVinScanComponentFactory() {
            return new VinScanActivityComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public SopItemDetailComponent.Factory getChecklistDetailComponentFactory() {
            return new SopItemDetailComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public CreateNoteComponent.Factory getCreateNoteComponentFactory() {
            return new CreateNoteComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public WorkfileCameraComponent.Factory getWorkfileCameraComponentFactory() {
            return new WorkfileCameraComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public WorkfilePhotoGalleryComponent.Factory getWorkfilePhotoGalleryComponentFactory() {
            return new WorkfilePhotoGalleryComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public JumpStartComponent.Factory getJumpStartComponentFactory() {
            return new JumpStartComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public TotalLossComponent.Factory getTotalLossComponentFactory() {
            return new TotalLossComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public PaysheetComponent.Factory getPaysheetComponentFactory() {
            return new PaysheetComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public RoSearchComponent.Factory getRoSearchComponentFactory() {
            return new RoSearchComponentFactory(this.appComponentImpl, this.userComponentImpl, this.authenticatedActivityComponentImpl);
        }

        @Override // com.cccis.cccone.views.AuthenticatedActivityComponent
        public ApplicationDialog getAppDialog() {
            return this.bindApplicationDialogProvider.get();
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private AppStartupActivity injectAppStartupActivity(AppStartupActivity appStartupActivity) {
            BaseActivity_MembersInjector.injectAppDialog(appStartupActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(appStartupActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(appStartupActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(appStartupActivity, this.appComponentImpl.analyticsService);
            AppStartupActivity_MembersInjector.injectPushNotificationService(appStartupActivity, this.appComponentImpl.pushNotificationServiceProvider.get());
            AppStartupActivity_MembersInjector.injectEventBus(appStartupActivity, this.appComponentImpl.provideEventBusProvider.get());
            AppStartupActivity_MembersInjector.injectAppStartupUtil(appStartupActivity, this.appComponentImpl.getAppStartupUtil());
            return appStartupActivity;
        }

        private LoginActivity injectLoginActivity(LoginActivity loginActivity) {
            BaseActivity_MembersInjector.injectAppDialog(loginActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(loginActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(loginActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(loginActivity, this.appComponentImpl.analyticsService);
            LoginActivity_MembersInjector.injectPreferences(loginActivity, this.appComponentImpl.sharedPreferences);
            LoginActivity_MembersInjector.injectPermissionManager(loginActivity, this.providePermissionManagerProvider.get());
            return loginActivity;
        }

        private PinLoginActivity injectPinLoginActivity(PinLoginActivity pinLoginActivity) {
            BaseActivity_MembersInjector.injectAppDialog(pinLoginActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(pinLoginActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(pinLoginActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(pinLoginActivity, this.appComponentImpl.analyticsService);
            PinLoginActivity_MembersInjector.injectEventBus(pinLoginActivity, this.appComponentImpl.provideEventBusProvider.get());
            PinLoginActivity_MembersInjector.injectPreferences(pinLoginActivity, this.appComponentImpl.sharedPreferences);
            PinLoginActivity_MembersInjector.injectPermissionManager(pinLoginActivity, this.providePermissionManagerProvider.get());
            return pinLoginActivity;
        }

        private ErrorReportActivity injectErrorReportActivity(ErrorReportActivity errorReportActivity) {
            BaseActivity_MembersInjector.injectAppDialog(errorReportActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(errorReportActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(errorReportActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(errorReportActivity, this.appComponentImpl.analyticsService);
            return errorReportActivity;
        }

        private FeedbackActivity injectFeedbackActivity(FeedbackActivity feedbackActivity) {
            BaseActivity_MembersInjector.injectAppDialog(feedbackActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(feedbackActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(feedbackActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(feedbackActivity, this.appComponentImpl.analyticsService);
            return feedbackActivity;
        }

        private VinScannerActivity injectVinScannerActivity(VinScannerActivity vinScannerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(vinScannerActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(vinScannerActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(vinScannerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(vinScannerActivity, this.appComponentImpl.analyticsService);
            VinScannerActivity_MembersInjector.injectWorkFileRepository(vinScannerActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            VinScannerActivity_MembersInjector.injectDeviceOrientationService(vinScannerActivity, deviceOrientationService());
            return vinScannerActivity;
        }

        private MainActivity injectMainActivity(MainActivity mainActivity) {
            BaseActivity_MembersInjector.injectAppDialog(mainActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(mainActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(mainActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(mainActivity, this.appComponentImpl.analyticsService);
            MainActivity_MembersInjector.injectEventBus(mainActivity, this.appComponentImpl.provideEventBusProvider.get());
            return mainActivity;
        }

        private LegalActivity injectLegalActivity(LegalActivity legalActivity) {
            BaseActivity_MembersInjector.injectAppDialog(legalActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(legalActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(legalActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(legalActivity, this.appComponentImpl.analyticsService);
            return legalActivity;
        }

        private MyAccountPhotoActivity injectMyAccountPhotoActivity(MyAccountPhotoActivity myAccountPhotoActivity) {
            BaseActivity_MembersInjector.injectAppDialog(myAccountPhotoActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(myAccountPhotoActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(myAccountPhotoActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(myAccountPhotoActivity, this.appComponentImpl.analyticsService);
            return myAccountPhotoActivity;
        }

        private MyAccountPreviewPhotoActivity injectMyAccountPreviewPhotoActivity(MyAccountPreviewPhotoActivity myAccountPreviewPhotoActivity) {
            BaseActivity_MembersInjector.injectAppDialog(myAccountPreviewPhotoActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(myAccountPreviewPhotoActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(myAccountPreviewPhotoActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(myAccountPreviewPhotoActivity, this.appComponentImpl.analyticsService);
            return myAccountPreviewPhotoActivity;
        }

        private EditMyAccountActivity injectEditMyAccountActivity(EditMyAccountActivity editMyAccountActivity) {
            BaseActivity_MembersInjector.injectAppDialog(editMyAccountActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(editMyAccountActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(editMyAccountActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(editMyAccountActivity, this.appComponentImpl.analyticsService);
            EditMyAccountActivity_MembersInjector.injectWorkerService(editMyAccountActivity, this.provideWorkerServiceProvider.get());
            EditMyAccountActivity_MembersInjector.injectAppViewModel(editMyAccountActivity, this.userComponentImpl.appViewModelProvider.get());
            EditMyAccountActivity_MembersInjector.injectConnectivityService(editMyAccountActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            EditMyAccountActivity_MembersInjector.injectCache(editMyAccountActivity, this.userComponentImpl.provideMyAccountCacheProvider.get());
            EditMyAccountActivity_MembersInjector.injectStates(editMyAccountActivity, this.provideUSStatesProvider.get());
            EditMyAccountActivity_MembersInjector.injectEventBus(editMyAccountActivity, this.appComponentImpl.provideEventBusProvider.get());
            return editMyAccountActivity;
        }

        private MyPayWebActivity injectMyPayWebActivity(MyPayWebActivity myPayWebActivity) {
            BaseActivity_MembersInjector.injectAppDialog(myPayWebActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(myPayWebActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(myPayWebActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(myPayWebActivity, this.appComponentImpl.analyticsService);
            MyPayWebActivity_MembersInjector.injectUserSettingsService(myPayWebActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            MyPayWebActivity_MembersInjector.injectNetworkConnectivityService(myPayWebActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            MyPayWebActivity_MembersInjector.injectAppViewModel(myPayWebActivity, this.userComponentImpl.appViewModelProvider.get());
            MyPayWebActivity_MembersInjector.injectPayrollApiProvider(myPayWebActivity, this.userComponentImpl.hRPayrollManagementApiProvider.get());
            MyPayWebActivity_MembersInjector.injectAssetManager(myPayWebActivity, this.appComponentImpl.provideAssetManagerProvider.get());
            MyPayWebActivity_MembersInjector.injectEventBus(myPayWebActivity, this.appComponentImpl.provideEventBusProvider.get());
            MyPayWebActivity_MembersInjector.injectFsCache(myPayWebActivity, this.appComponentImpl.provideSecureFileSystemCacheProvider.get());
            MyPayWebActivity_MembersInjector.injectSettingsService(myPayWebActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return myPayWebActivity;
        }

        private KpiActivity injectKpiActivity(KpiActivity kpiActivity) {
            BaseActivity_MembersInjector.injectAppDialog(kpiActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(kpiActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(kpiActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(kpiActivity, this.appComponentImpl.analyticsService);
            return kpiActivity;
        }

        private SettingsActivity injectSettingsActivity(SettingsActivity settingsActivity) {
            BaseActivity_MembersInjector.injectAppDialog(settingsActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(settingsActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(settingsActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(settingsActivity, this.appComponentImpl.analyticsService);
            return settingsActivity;
        }

        private FastIdIntroActivity injectFastIdIntroActivity(FastIdIntroActivity fastIdIntroActivity) {
            BaseActivity_MembersInjector.injectAppDialog(fastIdIntroActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(fastIdIntroActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(fastIdIntroActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(fastIdIntroActivity, this.appComponentImpl.analyticsService);
            return fastIdIntroActivity;
        }

        private FastIdScannerActivity injectFastIdScannerActivity(FastIdScannerActivity fastIdScannerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(fastIdScannerActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(fastIdScannerActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(fastIdScannerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(fastIdScannerActivity, this.appComponentImpl.analyticsService);
            return fastIdScannerActivity;
        }

        private DiagnosticScanReportActivity injectDiagnosticScanReportActivity(DiagnosticScanReportActivity diagnosticScanReportActivity) {
            BaseActivity_MembersInjector.injectAppDialog(diagnosticScanReportActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(diagnosticScanReportActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(diagnosticScanReportActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(diagnosticScanReportActivity, this.appComponentImpl.analyticsService);
            DiagnosticScanReportActivity_MembersInjector.injectResources(diagnosticScanReportActivity, this.userComponentImpl.provideResourceResolverProvider.get());
            DiagnosticScanReportActivity_MembersInjector.injectDiagnosticsCache(diagnosticScanReportActivity, this.userComponentImpl.provideDiagnosticsCacheProvider.get());
            return diagnosticScanReportActivity;
        }

        private FastPhotoIntroActivity injectFastPhotoIntroActivity(FastPhotoIntroActivity fastPhotoIntroActivity) {
            BaseActivity_MembersInjector.injectAppDialog(fastPhotoIntroActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(fastPhotoIntroActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(fastPhotoIntroActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(fastPhotoIntroActivity, this.appComponentImpl.analyticsService);
            FastPhotoIntroActivity_MembersInjector.injectUserSettingsService(fastPhotoIntroActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return fastPhotoIntroActivity;
        }

        private FastPhotoCameraActivity injectFastPhotoCameraActivity(FastPhotoCameraActivity fastPhotoCameraActivity) {
            BaseActivity_MembersInjector.injectAppDialog(fastPhotoCameraActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(fastPhotoCameraActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(fastPhotoCameraActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(fastPhotoCameraActivity, this.appComponentImpl.analyticsService);
            WorkfileCameraActivity_MembersInjector.injectWorkfileRepository(fastPhotoCameraActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            return fastPhotoCameraActivity;
        }

        private FastPhotoCompleteActivity injectFastPhotoCompleteActivity(FastPhotoCompleteActivity fastPhotoCompleteActivity) {
            BaseActivity_MembersInjector.injectAppDialog(fastPhotoCompleteActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(fastPhotoCompleteActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(fastPhotoCompleteActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(fastPhotoCompleteActivity, this.appComponentImpl.analyticsService);
            return fastPhotoCompleteActivity;
        }

        private WorkfileActivity injectWorkfileActivity(WorkfileActivity workfileActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfileActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfileActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfileActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfileActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfileActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            WorkfileActivity_MembersInjector.injectAnalyticsService(workfileActivity, this.appComponentImpl.analyticsService);
            WorkfileActivity_MembersInjector.injectWorkfilePerfTracer(workfileActivity, this.userComponentImpl.provideWorkfilePerfTracerProvider.get());
            WorkfileActivity_MembersInjector.injectPermissionManager(workfileActivity, this.providePermissionManagerProvider.get());
            return workfileActivity;
        }

        private WorkfileCameraActivity injectWorkfileCameraActivity(WorkfileCameraActivity workfileCameraActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfileCameraActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfileCameraActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfileCameraActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfileCameraActivity, this.appComponentImpl.analyticsService);
            WorkfileCameraActivity_MembersInjector.injectWorkfileRepository(workfileCameraActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            return workfileCameraActivity;
        }

        private WorkfilePhotoViewerActivity injectWorkfilePhotoViewerActivity(WorkfilePhotoViewerActivity workfilePhotoViewerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfilePhotoViewerActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfilePhotoViewerActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfilePhotoViewerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfilePhotoViewerActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfilePhotoViewerActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            WorkfilePhotoViewerActivity_MembersInjector.injectAppViewModel(workfilePhotoViewerActivity, this.userComponentImpl.appViewModelProvider.get());
            WorkfilePhotoViewerActivity_MembersInjector.injectClientFeatureService(workfilePhotoViewerActivity, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            return workfilePhotoViewerActivity;
        }

        private SopItemDetailActivity injectSopItemDetailActivity(SopItemDetailActivity sopItemDetailActivity) {
            BaseActivity_MembersInjector.injectAppDialog(sopItemDetailActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(sopItemDetailActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(sopItemDetailActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(sopItemDetailActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(sopItemDetailActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            SopItemDetailActivity_MembersInjector.injectFactory(sopItemDetailActivity, sopItemDetailFactory());
            SopItemDetailActivity_MembersInjector.injectNetworkService(sopItemDetailActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            return sopItemDetailActivity;
        }

        private WorkfileTaskDetailActivity injectWorkfileTaskDetailActivity(WorkfileTaskDetailActivity workfileTaskDetailActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfileTaskDetailActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfileTaskDetailActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfileTaskDetailActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfileTaskDetailActivity, this.appComponentImpl.analyticsService);
            WorkfileTaskDetailActivity_MembersInjector.injectTaskServiceFactory(workfileTaskDetailActivity, this.userComponentImpl.bindTasksServiceFactoryProvider.get());
            WorkfileTaskDetailActivity_MembersInjector.injectAnalytics(workfileTaskDetailActivity, this.appComponentImpl.analyticsService);
            WorkfileTaskDetailActivity_MembersInjector.injectNetworkService(workfileTaskDetailActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            WorkfileTaskDetailActivity_MembersInjector.injectPreferences(workfileTaskDetailActivity, this.appComponentImpl.sharedPreferences);
            return workfileTaskDetailActivity;
        }

        private RFCameraActivity injectRFCameraActivity(RFCameraActivity rFCameraActivity) {
            BaseActivity_MembersInjector.injectAppDialog(rFCameraActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(rFCameraActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(rFCameraActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(rFCameraActivity, this.appComponentImpl.analyticsService);
            RFCameraActivity_MembersInjector.injectUserSettingsService(rFCameraActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return rFCameraActivity;
        }

        private RFCameraFragment injectRFCameraFragment(RFCameraFragment rFCameraFragment) {
            CameraFragment_MembersInjector.injectParameterCache(rFCameraFragment, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            CameraFragment_MembersInjector.injectAppSettings(rFCameraFragment, this.appComponentImpl.applicationSettingsService);
            CameraFragment_MembersInjector.injectPermissionManager(rFCameraFragment, this.providePermissionManagerProvider.get());
            CameraFragment_MembersInjector.injectPermissionDelegate(rFCameraFragment, this.provideCameraPermissionDelegateProvider.get());
            RFCameraFragment_MembersInjector.injectAppDialog(rFCameraFragment, this.bindApplicationDialogProvider.get());
            return rFCameraFragment;
        }

        private CameraFragment injectCameraFragment(CameraFragment cameraFragment) {
            CameraFragment_MembersInjector.injectParameterCache(cameraFragment, this.appComponentImpl.provideCameraParameterCacheProvider.get());
            CameraFragment_MembersInjector.injectAppSettings(cameraFragment, this.appComponentImpl.applicationSettingsService);
            CameraFragment_MembersInjector.injectPermissionManager(cameraFragment, this.providePermissionManagerProvider.get());
            CameraFragment_MembersInjector.injectPermissionDelegate(cameraFragment, this.provideCameraPermissionDelegateProvider.get());
            return cameraFragment;
        }

        private CameraThumbnailsFragment injectCameraThumbnailsFragment(CameraThumbnailsFragment cameraThumbnailsFragment) {
            CameraThumbnailsFragment_MembersInjector.injectImageLoader(cameraThumbnailsFragment, this.bindImageLoaderProvider.get());
            CameraThumbnailsFragment_MembersInjector.injectResourceResolver(cameraThumbnailsFragment, this.userComponentImpl.provideUrlResolverProvider.get());
            return cameraThumbnailsFragment;
        }

        private WorkOrderDetailsActivity injectWorkOrderDetailsActivity(WorkOrderDetailsActivity workOrderDetailsActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workOrderDetailsActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workOrderDetailsActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workOrderDetailsActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workOrderDetailsActivity, this.appComponentImpl.analyticsService);
            return workOrderDetailsActivity;
        }

        private CodesFragment injectCodesFragment(CodesFragment codesFragment) {
            CodesFragment_MembersInjector.injectAnalyticsService(codesFragment, this.appComponentImpl.analyticsService);
            CodesFragment_MembersInjector.injectClientFeatureService(codesFragment, this.userComponentImpl.bindClientFeatureServiceProvider.get());
            CodesFragment_MembersInjector.injectAppViewModel(codesFragment, this.userComponentImpl.appViewModelProvider.get());
            CodesFragment_MembersInjector.injectRepairMethodsService(codesFragment, this.userComponentImpl.providesRepairMethodsServiceProvider.get());
            CodesFragment_MembersInjector.injectReferenceDataService(codesFragment, this.userComponentImpl.bindReferenceDataServiceProvider.get());
            return codesFragment;
        }

        private WorkfileTaskDetailFragment injectWorkfileTaskDetailFragment(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
            WorkfileTaskDetailFragment_MembersInjector.injectAnalytics(workfileTaskDetailFragment, this.appComponentImpl.analyticsService);
            return workfileTaskDetailFragment;
        }

        private FastPhotoCompleteViewModel injectFastPhotoCompleteViewModel(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
            FastPhotoCompleteViewModel_MembersInjector.injectWorkFileRepo(fastPhotoCompleteViewModel, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            FastPhotoCompleteViewModel_MembersInjector.injectImageLoader(fastPhotoCompleteViewModel, this.bindImageLoaderProvider.get());
            FastPhotoCompleteViewModel_MembersInjector.injectResources(fastPhotoCompleteViewModel, this.userComponentImpl.provideResourceResolverProvider.get());
            FastPhotoCompleteViewModel_MembersInjector.injectResolver(fastPhotoCompleteViewModel, this.userComponentImpl.provideUrlResolverProvider.get());
            return fastPhotoCompleteViewModel;
        }

        private WorkfileTaskDetailViewModel injectWorkfileTaskDetailViewModel(WorkfileTaskDetailViewModel workfileTaskDetailViewModel) {
            WorkfileTaskDetailViewModel_MembersInjector.injectTimeFormatter(workfileTaskDetailViewModel, this.appComponentImpl.bindDateFormatProvider.get());
            return workfileTaskDetailViewModel;
        }

        private RFLogsActivity injectRFLogsActivity(RFLogsActivity rFLogsActivity) {
            BaseActivity_MembersInjector.injectAppDialog(rFLogsActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(rFLogsActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(rFLogsActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(rFLogsActivity, this.appComponentImpl.analyticsService);
            LogsActivity_MembersInjector.injectTraceWatcher(rFLogsActivity, this.appComponentImpl.traceWatcher);
            return rFLogsActivity;
        }

        private RepairMethodsActivity injectRepairMethodsActivity(RepairMethodsActivity repairMethodsActivity) {
            BaseActivity_MembersInjector.injectAppDialog(repairMethodsActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(repairMethodsActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(repairMethodsActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(repairMethodsActivity, this.appComponentImpl.analyticsService);
            RepairMethodsActivity_MembersInjector.injectAppViewModel(repairMethodsActivity, this.userComponentImpl.appViewModelProvider.get());
            RepairMethodsActivity_MembersInjector.injectRepairMethodsService(repairMethodsActivity, this.userComponentImpl.providesRepairMethodsServiceProvider.get());
            RepairMethodsActivity_MembersInjector.injectNetworkConnectivityService(repairMethodsActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            RepairMethodsActivity_MembersInjector.injectRepairMethodsCache(repairMethodsActivity, this.appComponentImpl.providesRepairMethodsCacheProvider.get());
            return repairMethodsActivity;
        }

        private VehicleEquipmentReportActivity injectVehicleEquipmentReportActivity(VehicleEquipmentReportActivity vehicleEquipmentReportActivity) {
            BaseActivity_MembersInjector.injectAppDialog(vehicleEquipmentReportActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(vehicleEquipmentReportActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(vehicleEquipmentReportActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(vehicleEquipmentReportActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(vehicleEquipmentReportActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            VehicleEquipmentReportActivity_MembersInjector.injectFileSystemCache(vehicleEquipmentReportActivity, this.appComponentImpl.provideFileSystemCacheProvider.get());
            return vehicleEquipmentReportActivity;
        }

        private JumpstartActivity injectJumpstartActivity(JumpstartActivity jumpstartActivity) {
            BaseActivity_MembersInjector.injectAppDialog(jumpstartActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(jumpstartActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(jumpstartActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(jumpstartActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(jumpstartActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            JumpstartActivity_MembersInjector.injectAppViewModel(jumpstartActivity, this.userComponentImpl.appViewModelProvider.get());
            JumpstartActivity_MembersInjector.injectEventBus(jumpstartActivity, this.appComponentImpl.provideEventBusProvider.get());
            JumpstartActivity_MembersInjector.injectUserSettingsService(jumpstartActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            JumpstartActivity_MembersInjector.injectOktaService(jumpstartActivity, this.appComponentImpl.oktaServiceProvider.get());
            JumpstartActivity_MembersInjector.injectNetworkConnectivityService(jumpstartActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            JumpstartActivity_MembersInjector.injectAssetManager(jumpstartActivity, this.appComponentImpl.provideAssetManagerProvider.get());
            JumpstartActivity_MembersInjector.injectClaimOfficeImpactPoints(jumpstartActivity, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            JumpstartActivity_MembersInjector.injectSvgCache(jumpstartActivity, this.appComponentImpl.provideSVGCacheProvider.get());
            JumpstartActivity_MembersInjector.injectSvgRestApi(jumpstartActivity, this.userComponentImpl.provideSVGRestApiProvider.get());
            JumpstartActivity_MembersInjector.injectWorkfileLockPromptProvider(jumpstartActivity, workfileLockPromptProvider());
            return jumpstartActivity;
        }

        private TotalLossActivity injectTotalLossActivity(TotalLossActivity totalLossActivity) {
            BaseActivity_MembersInjector.injectAppDialog(totalLossActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(totalLossActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(totalLossActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(totalLossActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(totalLossActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            TotalLossActivity_MembersInjector.injectAppViewModel(totalLossActivity, this.userComponentImpl.appViewModelProvider.get());
            TotalLossActivity_MembersInjector.injectEventBus(totalLossActivity, this.appComponentImpl.provideEventBusProvider.get());
            TotalLossActivity_MembersInjector.injectNetworkConnectivityService(totalLossActivity, this.appComponentImpl.bindNetworkConnectivityServiceProvider.get());
            TotalLossActivity_MembersInjector.injectUserSettingsService(totalLossActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            TotalLossActivity_MembersInjector.injectSharedPreferences(totalLossActivity, this.appComponentImpl.sharedPreferences);
            TotalLossActivity_MembersInjector.injectClientFeatureService(totalLossActivity, this.userComponentImpl.clientFeatureService());
            TotalLossActivity_MembersInjector.injectClaimOfficeImpactPoints(totalLossActivity, this.appComponentImpl.provideClaimOfficeImpactPointRepositoryProvider.get());
            return totalLossActivity;
        }

        private PDFViewerActivity injectPDFViewerActivity(PDFViewerActivity pDFViewerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(pDFViewerActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(pDFViewerActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(pDFViewerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(pDFViewerActivity, this.appComponentImpl.analyticsService);
            PDFViewerActivity_MembersInjector.injectFileSystemCache(pDFViewerActivity, this.appComponentImpl.provideSecureFileSystemCacheProvider.get());
            return pDFViewerActivity;
        }

        private TLValuationRequestActivity injectTLValuationRequestActivity(TLValuationRequestActivity tLValuationRequestActivity) {
            BaseActivity_MembersInjector.injectAppDialog(tLValuationRequestActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(tLValuationRequestActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(tLValuationRequestActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(tLValuationRequestActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(tLValuationRequestActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            return tLValuationRequestActivity;
        }

        private WorkfileFusionAICameraActivity injectWorkfileFusionAICameraActivity(WorkfileFusionAICameraActivity workfileFusionAICameraActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfileFusionAICameraActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfileFusionAICameraActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfileFusionAICameraActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfileFusionAICameraActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfileFusionAICameraActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            WorkfileFusionAICameraActivity_MembersInjector.injectUserSettingsService(workfileFusionAICameraActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return workfileFusionAICameraActivity;
        }

        private WorkfileFusionAIPhotoViewerActivity injectWorkfileFusionAIPhotoViewerActivity(WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity) {
            BaseActivity_MembersInjector.injectAppDialog(workfileFusionAIPhotoViewerActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(workfileFusionAIPhotoViewerActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(workfileFusionAIPhotoViewerActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(workfileFusionAIPhotoViewerActivity, this.appComponentImpl.analyticsService);
            WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfileFusionAIPhotoViewerActivity, this.userComponentImpl.provideWorkfileRepositoryProvider.get());
            WorkfileFusionAIPhotoViewerActivity_MembersInjector.injectUserSettingsService(workfileFusionAIPhotoViewerActivity, this.userComponentImpl.provideUserSettingsServiceProvider.get());
            return workfileFusionAIPhotoViewerActivity;
        }

        private TimeCardDetailActivity injectTimeCardDetailActivity(TimeCardDetailActivity timeCardDetailActivity) {
            BaseActivity_MembersInjector.injectAppDialog(timeCardDetailActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(timeCardDetailActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(timeCardDetailActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(timeCardDetailActivity, this.appComponentImpl.analyticsService);
            return timeCardDetailActivity;
        }
    }

    private static final class UserComponentImpl implements UserComponent {
        private final AppComponentImpl appComponentImpl;
        Provider<AppViewModel> appViewModelProvider;
        Provider<ApplicationLoader> applicationLoaderProvider;
        Provider<AttachmentProcessor> attachmentProcessorProvider;
        Provider<AuthenticatedAppComponentFactory> authenticatedAppComponentFactoryProvider;
        Provider<AuthenticatedAppStartupController> authenticatedAppStartupControllerProvider;
        Provider<BeamerApiProvider> beamerApiProvider;
        Provider<IClientFeatureService> bindClientFeatureServiceProvider;
        Provider<IDeviceOrientationService> bindDeviceOrientationServiceProvider;
        Provider<IKPIPermissionsHelper> bindKPIPermissionsHelperProvider;
        Provider<ILocationBasedDataUpdateService> bindLocationBasedDataUpdateServiceProvider;
        Provider<ReferenceDataService> bindReferenceDataServiceProvider;
        Provider<ITasksServiceFactory> bindTasksServiceFactoryProvider;
        Provider<IWorkfileService> bindWorkfileServiceProvider;
        Provider<BuildSheetUtil> buildSheetUtilProvider;
        Provider<ClientFeatureService> clientFeatureServiceProvider;
        Provider<DeviceOrientationService> deviceOrientationServiceProvider;
        Provider<EstimatingApiProvider> estimatingApiProvider;
        Provider<HRPayrollManagementApiProvider> hRPayrollManagementApiProvider;
        Provider<KPIPermissionsHelper> kPIPermissionsHelperProvider;
        Provider<LocationBasedDataUpdateService> locationBasedDataUpdateServiceProvider;
        Provider<OneCoreApiProvider> oneCoreApiProvider;
        Provider<PermissionUtil> permissionUtilProvider;
        Provider<IAppReviewService> provideAppReviewServiceProvider;
        Provider<IBeamerFeedService> provideBeamerFeedServiceProvider;
        Provider<BeamerFeedViewModel> provideBeamerFeedViewModelProvider;
        Provider<CalendarRestApi> provideCalendarRestApiProvider;
        Provider<ICalendarService> provideCalendarServiceProvider;
        Provider<ICoreLaborAccountsService> provideCoreLaborAccountsServiceProvider;
        Provider<ICoreRepairerSettingsService> provideCoreRepairerSettingsServiceProvider;
        Provider<CxpQuickChatApi> provideCxpQuickChatRestApiProvider;
        Provider<DiagnosticsCache> provideDiagnosticsCacheProvider;
        Provider<EstimatingSessionManager> provideEstimatingSessionManagerProvider;
        Provider<IPerfTrace> provideJumpstartPerfTracerProvider;
        Provider<IMruWorkfilesService> provideMRUWorkfilesServiceProvider;
        Provider<IMruSearchTermService> provideMruSearchTermServiceProvider;
        Provider<MyAccountCache> provideMyAccountCacheProvider;
        Provider<PaysheetCache> providePaySheetCacheProvider;
        Provider<ReferenceDataRestApi> provideReferenceDataRestApiProvider;
        Provider<ResourceResolver> provideResourceResolverProvider;
        Provider<SVGRestApi> provideSVGRestApiProvider;
        Provider<TasksRestApi> provideTasksRestApiProvider;
        Provider<TotalLossRestApi> provideTotalLossRestApiProvider;
        Provider<ITotalLossService> provideTotalLossServiceProvider;
        Provider<UpdatePhotoRestApi> provideUpdatePhotoRestApiProvider;
        Provider<AttachmentResourceResolver> provideUrlResolverProvider;
        Provider<UserProfileService> provideUserProfileServiceProvider;
        Provider<UserSettingsService> provideUserSettingsServiceProvider;
        Provider<WorkFileRestApi> provideWorkFileRestApiProvider;
        Provider<WorkFileSearchRestApi> provideWorkFileSearchRestApiProvider;
        Provider<WorkfilePerfTracer> provideWorkfilePerfTracerProvider;
        Provider<IWorkfileRepository> provideWorkfileRepositoryProvider;
        Provider<IRepairMethodsService> providesRepairMethodsServiceProvider;
        Provider<ReferenceDataServiceImpl> referenceDataServiceImplProvider;
        Provider<TasksServiceFactory> tasksServiceFactoryProvider;
        private final UserComponentImpl userComponentImpl = this;
        Provider<Long> userIdProvider;
        Provider<UserProfileViewModel> userProfileViewModelProvider;
        Provider<WorkfileSearchService> workfileSearchServiceProvider;
        Provider<WorkfileService> workfileServiceProvider;

        UserComponentImpl(AppComponentImpl appComponentImpl, Long l) {
            this.appComponentImpl = appComponentImpl;
            initialize(l);
            initialize2(l);
            initialize3(l);
        }

        ClientFeatureService clientFeatureService() {
            return new ClientFeatureService(this.bindReferenceDataServiceProvider.get());
        }

        private void initialize(Long l) {
            dagger.internal.Factory factoryCreate = InstanceFactory.create(l);
            this.userIdProvider = factoryCreate;
            this.provideUserSettingsServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideUserSettingsServiceFactory.create(factoryCreate, this.appComponentImpl.provideSecureFileSystemCacheProvider));
            Provider<ReferenceDataRestApi> provider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideReferenceDataRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideReferenceDataRestApiProvider = provider;
            ReferenceDataServiceImpl_Factory referenceDataServiceImpl_FactoryCreate = ReferenceDataServiceImpl_Factory.create(provider, this.appComponentImpl.authenticationResponseProviderImplProvider, this.appComponentImpl.provideSecureFileSystemCacheProvider, this.appComponentImpl.provideEventBusProvider);
            this.referenceDataServiceImplProvider = referenceDataServiceImpl_FactoryCreate;
            this.bindReferenceDataServiceProvider = DoubleCheck.provider((Provider) referenceDataServiceImpl_FactoryCreate);
            this.appViewModelProvider = DoubleCheck.provider((Provider) AppViewModel_Factory.create(this.appComponentImpl.authenticationResponseProviderImplProvider, this.provideUserSettingsServiceProvider, this.bindReferenceDataServiceProvider, this.appComponentImpl.bindAppContextProvider, this.appComponentImpl.provideEventBusProvider));
            this.provideMruSearchTermServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideMruSearchTermServiceFactory.create(this.appComponentImpl.bindAppContextProvider, this.appComponentImpl.appViewModelProvider2, this.appComponentImpl.provideEventBusProvider));
            Provider<WorkFileSearchRestApi> provider2 = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideWorkFileSearchRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideWorkFileSearchRestApiProvider = provider2;
            this.workfileSearchServiceProvider = DoubleCheck.provider((Provider) WorkfileSearchService_Factory.create(provider2, this.appViewModelProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideEventBusProvider));
            this.provideMRUWorkfilesServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideMRUWorkfilesServiceFactory.create(this.appComponentImpl.bindAppContextProvider, this.appComponentImpl.provideEventBusProvider, this.appComponentImpl.appViewModelProvider2, this.workfileSearchServiceProvider));
            this.authenticatedAppStartupControllerProvider = DoubleCheck.provider((Provider) AuthenticatedAppStartupController_Factory.create(this.appComponentImpl.appViewModelProvider2, this.appViewModelProvider, this.provideMruSearchTermServiceProvider, this.provideMRUWorkfilesServiceProvider, this.provideUserSettingsServiceProvider, this.bindReferenceDataServiceProvider, this.appComponentImpl.provideApiHeadersInterceptorProvider, this.appComponentImpl.provideSSOApiHeadersInterceptorProvider, this.appComponentImpl.authenticationResponseProviderImplProvider, this.appComponentImpl.bindAppContextProvider, this.appComponentImpl.provideEventBusProvider, this.appComponentImpl.oktaServiceProvider));
            ClientFeatureService_Factory clientFeatureService_FactoryCreate = ClientFeatureService_Factory.create(this.bindReferenceDataServiceProvider);
            this.clientFeatureServiceProvider = clientFeatureService_FactoryCreate;
            this.bindClientFeatureServiceProvider = DoubleCheck.provider((Provider) clientFeatureService_FactoryCreate);
            KPIPermissionsHelper_Factory kPIPermissionsHelper_FactoryCreate = KPIPermissionsHelper_Factory.create(this.appComponentImpl.authorizationServiceImplProvider, this.appViewModelProvider);
            this.kPIPermissionsHelperProvider = kPIPermissionsHelper_FactoryCreate;
            this.bindKPIPermissionsHelperProvider = DoubleCheck.provider((Provider) kPIPermissionsHelper_FactoryCreate);
            PermissionUtil_Factory permissionUtil_FactoryCreate = PermissionUtil_Factory.create(this.appComponentImpl.authorizationServiceImplProvider, this.bindClientFeatureServiceProvider, this.bindKPIPermissionsHelperProvider, this.bindReferenceDataServiceProvider, this.appViewModelProvider);
            this.permissionUtilProvider = permissionUtil_FactoryCreate;
            this.authenticatedAppComponentFactoryProvider = DoubleCheck.provider((Provider) AuthenticatedAppComponentFactory_Factory.create(this.workfileSearchServiceProvider, this.bindReferenceDataServiceProvider, permissionUtil_FactoryCreate, this.appComponentImpl.provideBitmapCacheProvider, this.appComponentImpl.provideSecureBitmapCacheProvider));
            this.provideWorkfileRepositoryProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideWorkfileRepositoryFactory.create(this.appComponentImpl.appProvider));
            this.provideMyAccountCacheProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideMyAccountCacheFactory.create(this.appComponentImpl.bindAppContextProvider));
            this.hRPayrollManagementApiProvider = DoubleCheck.provider((Provider) HRPayrollManagementApiProvider_Factory.create(this.appViewModelProvider, this.appComponentImpl.provideEventBusProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.provideUserSettingsServiceProvider, this.appComponentImpl.sharedPreferencesProvider, this.appComponentImpl.provideGsonProvider));
            this.provideResourceResolverProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideResourceResolverFactory.create(this.appComponentImpl.appProvider));
            this.provideDiagnosticsCacheProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideDiagnosticsCacheFactory.create(this.appComponentImpl.bindAppContextProvider));
            this.provideWorkfilePerfTracerProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideWorkfilePerfTracerFactory.create(this.appComponentImpl.analyticsServiceProvider));
            Provider<TasksRestApi> provider3 = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideTasksRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideTasksRestApiProvider = provider3;
            this.tasksServiceFactoryProvider = TasksServiceFactory_Factory.create(provider3, this.bindReferenceDataServiceProvider, this.appViewModelProvider);
        }

        private void initialize2(Long l) {
            this.bindTasksServiceFactoryProvider = DoubleCheck.provider((Provider) this.tasksServiceFactoryProvider);
            this.provideUrlResolverProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideUrlResolverFactory.create(this.appComponentImpl.environmentSettingsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider, this.appComponentImpl.bindAppContextProvider));
            this.providesRepairMethodsServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvidesRepairMethodsServiceFactory.create(this.provideUserSettingsServiceProvider, this.bindReferenceDataServiceProvider, this.appComponentImpl.provideFileSystemCacheProvider, this.appComponentImpl.provideAssetManagerProvider));
            this.provideSVGRestApiProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideSVGRestApiFactory.create(this.appComponentImpl.environmentSettingsServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider));
            this.oneCoreApiProvider = DoubleCheck.provider((Provider) OneCoreApiProvider_Factory.create(this.appViewModelProvider, this.appComponentImpl.provideEventBusProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.provideUserSettingsServiceProvider, this.appComponentImpl.sharedPreferencesProvider, this.appComponentImpl.provideGsonProvider));
            Provider<CalendarRestApi> provider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideCalendarRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideCalendarRestApiProvider = provider;
            this.provideCalendarServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideCalendarServiceFactory.create(provider, this.appViewModelProvider));
            Provider<BeamerApiProvider> provider2 = DoubleCheck.provider((Provider) BeamerApiProvider_Factory.create(this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.appComponentImpl.provideGsonProvider));
            this.beamerApiProvider = provider2;
            Provider<IBeamerFeedService> provider3 = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideBeamerFeedServiceFactory.create(this.appViewModelProvider, provider2));
            this.provideBeamerFeedServiceProvider = provider3;
            this.provideBeamerFeedViewModelProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideBeamerFeedViewModelFactory.create(provider3, this.provideUserSettingsServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider));
            this.provideCoreRepairerSettingsServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideCoreRepairerSettingsServiceFactory.create(this.appViewModelProvider, this.oneCoreApiProvider, this.appComponentImpl.provideFileSystemCacheProvider));
            this.provideCoreLaborAccountsServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideCoreLaborAccountsServiceFactory.create(this.appViewModelProvider, this.oneCoreApiProvider));
            this.applicationLoaderProvider = DoubleCheck.provider((Provider) ApplicationLoader_Factory.create(this.appComponentImpl.bindAppContextProvider, this.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.workfileSearchServiceProvider, this.bindReferenceDataServiceProvider, this.provideCalendarServiceProvider, this.providesRepairMethodsServiceProvider, this.provideBeamerFeedViewModelProvider, this.provideCoreRepairerSettingsServiceProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.provideCoreLaborAccountsServiceProvider, this.appComponentImpl.pendoServiceProvider, this.permissionUtilProvider));
            Provider<UpdatePhotoRestApi> provider4 = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideUpdatePhotoRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideUpdatePhotoRestApiProvider = provider4;
            this.provideUserProfileServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideUserProfileServiceFactory.create(provider4));
            this.userProfileViewModelProvider = DoubleCheck.provider((Provider) UserProfileViewModel_Factory.create(this.appComponentImpl.attachmentServiceImplProvider, this.provideUserProfileServiceProvider, this.appComponentImpl.authenticationResponseProviderImplProvider));
            this.provideWorkFileRestApiProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideWorkFileRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.buildSheetUtilProvider = DoubleCheck.provider((Provider) BuildSheetUtil_Factory.create(this.appViewModelProvider, this.bindReferenceDataServiceProvider));
            this.provideAppReviewServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideAppReviewServiceFactory.create(this.provideUserSettingsServiceProvider));
            WorkfileService_Factory workfileService_FactoryCreate = WorkfileService_Factory.create(this.provideWorkFileRestApiProvider, this.provideMRUWorkfilesServiceProvider, this.appViewModelProvider, this.appComponentImpl.analyticsServiceProvider, this.bindClientFeatureServiceProvider);
            this.workfileServiceProvider = workfileService_FactoryCreate;
            this.bindWorkfileServiceProvider = DoubleCheck.provider((Provider) workfileService_FactoryCreate);
            LocationBasedDataUpdateService_Factory locationBasedDataUpdateService_FactoryCreate = LocationBasedDataUpdateService_Factory.create(this.workfileSearchServiceProvider, this.provideMruSearchTermServiceProvider, this.provideMRUWorkfilesServiceProvider, this.provideCalendarServiceProvider, this.bindReferenceDataServiceProvider, this.appViewModelProvider, this.appComponentImpl.provideEventBusProvider, this.bindTasksServiceFactoryProvider, this.appComponentImpl.pendoServiceProvider);
            this.locationBasedDataUpdateServiceProvider = locationBasedDataUpdateService_FactoryCreate;
            this.bindLocationBasedDataUpdateServiceProvider = DoubleCheck.provider((Provider) locationBasedDataUpdateService_FactoryCreate);
            this.attachmentProcessorProvider = DoubleCheck.provider((Provider) AttachmentProcessor_Factory.create(this.appComponentImpl.bindAppContextProvider, this.provideUserSettingsServiceProvider, this.appComponentImpl.attachmentServiceImplProvider));
            this.providePaySheetCacheProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvidePaySheetCacheFactory.create(this.appComponentImpl.bindAppContextProvider));
        }

        private void initialize3(Long l) {
            this.provideCxpQuickChatRestApiProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideCxpQuickChatRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.estimatingApiProvider = DoubleCheck.provider((Provider) EstimatingApiProvider_Factory.create(this.appViewModelProvider, this.appComponentImpl.provideEventBusProvider, this.appComponentImpl.environmentSettingsServiceProvider, this.appComponentImpl.bindNetworkConnectivityServiceProvider, this.provideUserSettingsServiceProvider, this.appComponentImpl.sharedPreferencesProvider, this.appComponentImpl.provideGsonProvider));
            this.provideEstimatingSessionManagerProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideEstimatingSessionManagerFactory.create(this.appComponentImpl.provideEventBusProvider));
            this.provideTotalLossRestApiProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideTotalLossRestApiFactory.create(this.appComponentImpl.provideRetrofitProvider));
            this.provideTotalLossServiceProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideTotalLossServiceFactory.create(this.appComponentImpl.provideBackgroundTaskServiceConnectionProvider, this.provideTotalLossRestApiProvider, this.appComponentImpl.analyticsServiceProvider));
            this.provideJumpstartPerfTracerProvider = DoubleCheck.provider((Provider) AuthenticatedAppModule_Companion_ProvideJumpstartPerfTracerFactory.create(this.appComponentImpl.analyticsServiceProvider));
            DeviceOrientationService_Factory deviceOrientationService_FactoryCreate = DeviceOrientationService_Factory.create(this.appComponentImpl.bindAppContextProvider);
            this.deviceOrientationServiceProvider = deviceOrientationService_FactoryCreate;
            this.bindDeviceOrientationServiceProvider = DoubleCheck.provider((Provider) deviceOrientationService_FactoryCreate);
        }

        @Override // com.cccis.cccone.app.UserComponent
        public AuthenticatedActivityComponent.Factory getActivityComponentFactory() {
            return new AuthenticatedActivityComponentFactory(this.appComponentImpl, this.userComponentImpl);
        }

        @Override // com.cccis.cccone.app.UserComponent
        public AuthenticatedAppStartupController getAuthenticatedAppStartupViewController() {
            return this.authenticatedAppStartupControllerProvider.get();
        }

        @Override // com.cccis.cccone.app.UserComponent
        public UserSettingsService getUserSettingsService() {
            return this.provideUserSettingsServiceProvider.get();
        }

        @Override // com.cccis.cccone.app.UserComponent
        public IWorkfileSearchService getWorkfileSearchService() {
            return this.workfileSearchServiceProvider.get();
        }

        @Override // com.cccis.cccone.app.UserComponent
        public IAuthenticatedAppComponentFactory getAuthenticatedAppComponentFactory() {
            return this.authenticatedAppComponentFactoryProvider.get();
        }

        @Override // com.cccis.cccone.app.UserComponent
        public PermissionUtil getPermissionUtil() {
            return new PermissionUtil(this.appComponentImpl.authorizationServiceImplProvider.get(), this.bindClientFeatureServiceProvider.get(), this.bindKPIPermissionsHelperProvider.get(), this.bindReferenceDataServiceProvider.get(), this.appViewModelProvider.get());
        }
    }

    private static final class ViewControllerComponentImpl implements ViewControllerComponent {
        private final ActivityComponentImpl activityComponentImpl;
        private final AppComponentImpl appComponentImpl;
        private final ViewControllerComponentImpl viewControllerComponentImpl = this;

        ViewControllerComponentImpl(AppComponentImpl appComponentImpl, ActivityComponentImpl activityComponentImpl, IActivityViewController<?, ?> iActivityViewController) {
            this.appComponentImpl = appComponentImpl;
            this.activityComponentImpl = activityComponentImpl;
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(AppStartupViewController appStartupViewController) {
            injectAppStartupViewController(appStartupViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(PinCodeNavigationViewController pinCodeNavigationViewController) {
            injectPinCodeNavigationViewController(pinCodeNavigationViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(ErrorReportViewController errorReportViewController) {
            injectErrorReportViewController(errorReportViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(IntroductionViewController introductionViewController) {
            injectIntroductionViewController(introductionViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(GetStartedIntroViewController getStartedIntroViewController) {
            injectGetStartedIntroViewController(getStartedIntroViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(CapturePhotosIntroViewController capturePhotosIntroViewController) {
            injectCapturePhotosIntroViewController(capturePhotosIntroViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(VinScanIntroViewController vinScanIntroViewController) {
            injectVinScanIntroViewController(vinScanIntroViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(ManageRepairsIntroViewController manageRepairsIntroViewController) {
            injectManageRepairsIntroViewController(manageRepairsIntroViewController);
        }

        @Override // com.cccis.cccone.views.ViewControllerComponent
        public void inject(AuthenticationLayoutViewController authenticationLayoutViewController) {
            injectAuthenticationLayoutViewController(authenticationLayoutViewController);
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, this.activityComponentImpl.sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.activityComponentImpl.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private AppStartupViewController injectAppStartupViewController(AppStartupViewController appStartupViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(appStartupViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(appStartupViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(appStartupViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(appStartupViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(appStartupViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(appStartupViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(appStartupViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            AppStartupViewController_MembersInjector.injectNavigator(appStartupViewController, this.activityComponentImpl.bindContentNavigatorProvider.get());
            AppStartupViewController_MembersInjector.injectApplicationMigrationService(appStartupViewController, this.appComponentImpl.bindApplicationMigrationServiceProvider.get());
            AppStartupViewController_MembersInjector.injectAuthenticationResponseProvider(appStartupViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            AppStartupViewController_MembersInjector.injectAuthenticationService(appStartupViewController, this.appComponentImpl.bindAuthenticationServiceProvider.get());
            AppStartupViewController_MembersInjector.injectPasscodeService(appStartupViewController, this.appComponentImpl.passcodeServiceImplProvider.get());
            AppStartupViewController_MembersInjector.injectApplicationSettingsService(appStartupViewController, this.appComponentImpl.applicationSettingsService);
            AppStartupViewController_MembersInjector.injectAppStartupUtil(appStartupViewController, this.appComponentImpl.getAppStartupUtil());
            AppStartupViewController_MembersInjector.injectPreferences(appStartupViewController, this.appComponentImpl.sharedPreferences);
            return appStartupViewController;
        }

        private PinCodeNavigationViewController injectPinCodeNavigationViewController(PinCodeNavigationViewController pinCodeNavigationViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(pinCodeNavigationViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(pinCodeNavigationViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(pinCodeNavigationViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(pinCodeNavigationViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(pinCodeNavigationViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(pinCodeNavigationViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(pinCodeNavigationViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return pinCodeNavigationViewController;
        }

        private ErrorReportViewController injectErrorReportViewController(ErrorReportViewController errorReportViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorReportViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorReportViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorReportViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorReportViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorReportViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorReportViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorReportViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return errorReportViewController;
        }

        private IntroductionViewController injectIntroductionViewController(IntroductionViewController introductionViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(introductionViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(introductionViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(introductionViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(introductionViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(introductionViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(introductionViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(introductionViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return introductionViewController;
        }

        private GetStartedIntroViewController injectGetStartedIntroViewController(GetStartedIntroViewController getStartedIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(getStartedIntroViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(getStartedIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(getStartedIntroViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(getStartedIntroViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(getStartedIntroViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(getStartedIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(getStartedIntroViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return getStartedIntroViewController;
        }

        private CapturePhotosIntroViewController injectCapturePhotosIntroViewController(CapturePhotosIntroViewController capturePhotosIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(capturePhotosIntroViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(capturePhotosIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(capturePhotosIntroViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(capturePhotosIntroViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(capturePhotosIntroViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(capturePhotosIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(capturePhotosIntroViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return capturePhotosIntroViewController;
        }

        private VinScanIntroViewController injectVinScanIntroViewController(VinScanIntroViewController vinScanIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(vinScanIntroViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(vinScanIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(vinScanIntroViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(vinScanIntroViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(vinScanIntroViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(vinScanIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(vinScanIntroViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return vinScanIntroViewController;
        }

        private ManageRepairsIntroViewController injectManageRepairsIntroViewController(ManageRepairsIntroViewController manageRepairsIntroViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(manageRepairsIntroViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(manageRepairsIntroViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(manageRepairsIntroViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(manageRepairsIntroViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(manageRepairsIntroViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(manageRepairsIntroViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(manageRepairsIntroViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            return manageRepairsIntroViewController;
        }

        private AuthenticationLayoutViewController injectAuthenticationLayoutViewController(AuthenticationLayoutViewController authenticationLayoutViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(authenticationLayoutViewController, this.activityComponentImpl.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(authenticationLayoutViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(authenticationLayoutViewController, this.activityComponentImpl.keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(authenticationLayoutViewController, this.activityComponentImpl.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(authenticationLayoutViewController, this.activityComponentImpl.busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(authenticationLayoutViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(authenticationLayoutViewController, this.activityComponentImpl.bindActivityContextProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectSsoViewModel(authenticationLayoutViewController, this.activityComponentImpl.getSsoViewModel());
            AuthenticationLayoutViewController_MembersInjector.injectPasscodeService(authenticationLayoutViewController, this.appComponentImpl.passcodeServiceImplProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectNavigator(authenticationLayoutViewController, this.activityComponentImpl.bindContentNavigatorProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectAuthenticationResponseProvider(authenticationLayoutViewController, this.appComponentImpl.authenticationResponseProviderImplProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectAuthenticationService(authenticationLayoutViewController, this.appComponentImpl.bindAuthenticationServiceProvider.get());
            AuthenticationLayoutViewController_MembersInjector.injectActivityNavigator(authenticationLayoutViewController, this.activityComponentImpl.activityUINavigator());
            return authenticationLayoutViewController;
        }
    }

    private static final class ActivityComponentImpl implements ActivityComponent {
        private final ActivityComponentImpl activityComponentImpl = this;
        Provider<BaseActivity> activityProvider;
        Provider<ActivityUINavigator> activityUINavigatorProvider;
        private final AppComponentImpl appComponentImpl;
        Provider<ApplicationDialogImpl> applicationDialogImplProvider;
        Provider<Context> bindActivityContextProvider;
        Provider<ApplicationDialog> bindApplicationDialogProvider;
        Provider<UINavigator> bindContentNavigatorProvider;
        Provider<IDialogErrorLogger> bindDialogErrorLoggerProvider;
        Provider<PermissionManagerDelegate> providePermissionManagerDelegateProvider;
        Provider<IPermissionManager> providePermissionManagerProvider;

        ActivityComponentImpl(AppComponentImpl appComponentImpl, BaseActivity baseActivity) {
            this.appComponentImpl = appComponentImpl;
            initialize(baseActivity);
        }

        KeyboardManager keyboardManager() {
            return new KeyboardManager(this.bindActivityContextProvider.get());
        }

        BusyIndicator busyIndicator() {
            return new BusyIndicator(this.bindActivityContextProvider.get());
        }

        SessionErrorAlertViewModel sessionErrorAlertViewModel() {
            return new SessionErrorAlertViewModel(this.appComponentImpl.passcodeServiceImplProvider.get(), this.appComponentImpl.bindAuthenticationServiceProvider.get(), this.appComponentImpl.oktaServiceProvider.get(), this.bindActivityContextProvider.get(), this.appComponentImpl.clientInfo(), this.appComponentImpl.authenticationRequestFactoryProvider.get());
        }

        ActivityUINavigator activityUINavigator() {
            return new ActivityUINavigator(this.bindActivityContextProvider.get());
        }

        private void initialize(BaseActivity baseActivity) {
            dagger.internal.Factory factoryCreate = InstanceFactory.create(baseActivity);
            this.activityProvider = factoryCreate;
            this.bindActivityContextProvider = DoubleCheck.provider((Provider) factoryCreate);
            this.bindDialogErrorLoggerProvider = DoubleCheck.provider((Provider) DialogErrorLogger_Factory.create());
            ApplicationDialogImpl_Factory applicationDialogImpl_FactoryCreate = ApplicationDialogImpl_Factory.create(this.bindActivityContextProvider, this.appComponentImpl.analyticsServiceProvider, this.bindDialogErrorLoggerProvider);
            this.applicationDialogImplProvider = applicationDialogImpl_FactoryCreate;
            Provider<ApplicationDialog> provider = DoubleCheck.provider((Provider) applicationDialogImpl_FactoryCreate);
            this.bindApplicationDialogProvider = provider;
            Provider<PermissionManagerDelegate> provider2 = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvidePermissionManagerDelegateFactory.create(provider));
            this.providePermissionManagerDelegateProvider = provider2;
            this.providePermissionManagerProvider = DoubleCheck.provider((Provider) ActivityCoreModule_Companion_ProvidePermissionManagerFactory.create(this.activityProvider, provider2, this.appComponentImpl.providePermissionServiceProvider));
            ActivityUINavigator_Factory activityUINavigator_FactoryCreate = ActivityUINavigator_Factory.create(this.bindActivityContextProvider);
            this.activityUINavigatorProvider = activityUINavigator_FactoryCreate;
            this.bindContentNavigatorProvider = DoubleCheck.provider((Provider) activityUINavigator_FactoryCreate);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LoadingViewController loadingViewController) {
            injectLoadingViewController(loadingViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(ErrorAlertViewController errorAlertViewController) {
            injectErrorAlertViewController(errorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(SessionErrorAlertViewController sessionErrorAlertViewController) {
            injectSessionErrorAlertViewController(sessionErrorAlertViewController);
        }

        @Override // com.cccis.cccone.views.common.IViewComponent
        public void inject(LongTitleAlertViewController longTitleAlertViewController) {
            injectLongTitleAlertViewController(longTitleAlertViewController);
        }

        @Override // com.cccis.cccone.views.ActivityComponent
        public void inject(LoginActivity loginActivity) {
            injectLoginActivity(loginActivity);
        }

        @Override // com.cccis.cccone.views.ActivityComponent
        public void inject(AppStartupActivity appStartupActivity) {
            injectAppStartupActivity(appStartupActivity);
        }

        @Override // com.cccis.cccone.views.ActivityComponent
        public void inject(ErrorReportActivity errorReportActivity) {
            injectErrorReportActivity(errorReportActivity);
        }

        @Override // com.cccis.cccone.views.ActivityComponent
        public ViewControllerComponent.Factory getVcComponentFactory() {
            return new ViewControllerComponentFactory(this.appComponentImpl, this.activityComponentImpl);
        }

        @Override // com.cccis.cccone.views.ActivityComponent
        public SSOViewModel getSsoViewModel() {
            return new SSOViewModel(this.appComponentImpl.bindAuthenticationServiceProvider.get(), this.appComponentImpl.authenticationErrorFactoryProvider.get(), this.appComponentImpl.authenticationResponseProviderImplProvider.get(), this.appComponentImpl.authenticationRequestFactoryProvider.get(), this.appComponentImpl.provideEventBusProvider.get(), this.appComponentImpl.clientInfo(), this.appComponentImpl.oktaServiceProvider.get(), this.bindActivityContextProvider.get());
        }

        private LoadingViewController injectLoadingViewController(LoadingViewController loadingViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(loadingViewController, this.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(loadingViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(loadingViewController, keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(loadingViewController, this.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(loadingViewController, busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(loadingViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(loadingViewController, this.bindActivityContextProvider.get());
            return loadingViewController;
        }

        private ErrorAlertViewController injectErrorAlertViewController(ErrorAlertViewController errorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(errorAlertViewController, this.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(errorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(errorAlertViewController, keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(errorAlertViewController, this.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(errorAlertViewController, busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(errorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(errorAlertViewController, this.bindActivityContextProvider.get());
            return errorAlertViewController;
        }

        private SessionErrorAlertViewController injectSessionErrorAlertViewController(SessionErrorAlertViewController sessionErrorAlertViewController) {
            ActivityViewController_MembersInjector.injectPermissionManager(sessionErrorAlertViewController, this.providePermissionManagerProvider.get());
            ActivityViewController_MembersInjector.injectAnalyticsService(sessionErrorAlertViewController, this.appComponentImpl.analyticsService);
            ActivityViewController_MembersInjector.injectKeyboardManager(sessionErrorAlertViewController, keyboardManager());
            ActivityViewController_MembersInjector.injectAppDialog(sessionErrorAlertViewController, this.bindApplicationDialogProvider.get());
            ActivityViewController_MembersInjector.injectBusyIndicator(sessionErrorAlertViewController, busyIndicator());
            ActivityViewController_MembersInjector.injectEventBus(sessionErrorAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            ActivityViewController_MembersInjector.injectContext(sessionErrorAlertViewController, this.bindActivityContextProvider.get());
            SessionErrorAlertViewController_MembersInjector.injectViewModel(sessionErrorAlertViewController, sessionErrorAlertViewModel());
            SessionErrorAlertViewController_MembersInjector.injectNavigator(sessionErrorAlertViewController, this.bindContentNavigatorProvider.get());
            return sessionErrorAlertViewController;
        }

        private LongTitleAlertViewController injectLongTitleAlertViewController(LongTitleAlertViewController longTitleAlertViewController) {
            ActivityViewControllerOld_MembersInjector.injectKeyboardManager(longTitleAlertViewController, keyboardManager());
            ActivityViewControllerOld_MembersInjector.injectContext(longTitleAlertViewController, this.bindActivityContextProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectEventBus(longTitleAlertViewController, this.appComponentImpl.provideEventBusProvider.get());
            com.cccis.framework.ui.android.ActivityViewController_MembersInjector.injectAnalyticsService(longTitleAlertViewController, this.appComponentImpl.analyticsService);
            return longTitleAlertViewController;
        }

        private LoginActivity injectLoginActivity(LoginActivity loginActivity) {
            BaseActivity_MembersInjector.injectAppDialog(loginActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(loginActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(loginActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(loginActivity, this.appComponentImpl.analyticsService);
            LoginActivity_MembersInjector.injectPreferences(loginActivity, this.appComponentImpl.sharedPreferences);
            LoginActivity_MembersInjector.injectPermissionManager(loginActivity, this.providePermissionManagerProvider.get());
            return loginActivity;
        }

        private AppStartupActivity injectAppStartupActivity(AppStartupActivity appStartupActivity) {
            BaseActivity_MembersInjector.injectAppDialog(appStartupActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(appStartupActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(appStartupActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(appStartupActivity, this.appComponentImpl.analyticsService);
            AppStartupActivity_MembersInjector.injectPushNotificationService(appStartupActivity, this.appComponentImpl.pushNotificationServiceProvider.get());
            AppStartupActivity_MembersInjector.injectEventBus(appStartupActivity, this.appComponentImpl.provideEventBusProvider.get());
            AppStartupActivity_MembersInjector.injectAppStartupUtil(appStartupActivity, this.appComponentImpl.getAppStartupUtil());
            return appStartupActivity;
        }

        private ErrorReportActivity injectErrorReportActivity(ErrorReportActivity errorReportActivity) {
            BaseActivity_MembersInjector.injectAppDialog(errorReportActivity, this.bindApplicationDialogProvider.get());
            BaseActivity_MembersInjector.injectKeyboardManager(errorReportActivity, keyboardManager());
            BaseActivity_MembersInjector.injectSharedStateManager(errorReportActivity, this.appComponentImpl.sharedStateManager);
            BaseActivity_MembersInjector.injectAnalyticsService(errorReportActivity, this.appComponentImpl.analyticsService);
            return errorReportActivity;
        }
    }

    private static final class AppComponentImpl implements AppComponent {
        private final IAnalyticsService analyticsService;
        Provider<IAnalyticsService> analyticsServiceProvider;
        private final AppComponentImpl appComponentImpl = this;
        Provider<Application> appProvider;
        private final IAppViewModelProvider appViewModelProvider;
        Provider<IAppViewModelProvider> appViewModelProvider2;
        Provider<ApplicationInstallService> applicationInstallServiceProvider;
        private final ApplicationSettingsService applicationSettingsService;
        Provider<ApplicationSettingsService> applicationSettingsServiceProvider;
        Provider<AttachmentImportBackgroundTaskProcessor> attachmentImportBackgroundTaskProcessorProvider;
        Provider<AttachmentServiceImpl> attachmentServiceImplProvider;
        Provider<AttachmentUploadBackgroundTaskProcessor> attachmentUploadBackgroundTaskProcessorProvider;
        Provider<AttachmentUpsertBackgroundTaskProcessor> attachmentUpsertBackgroundTaskProcessorProvider;
        Provider<AuthenticationErrorFactory> authenticationErrorFactoryProvider;
        Provider<AuthenticationRequestFactory> authenticationRequestFactoryProvider;
        Provider<AuthenticationResponseProviderImpl> authenticationResponseProviderImplProvider;
        Provider<AuthenticationServiceImpl> authenticationServiceImplProvider;
        Provider<AuthorizationServiceImpl> authorizationServiceImplProvider;
        Provider<Context> bindAppContextProvider;
        Provider<IApplicationInstallService> bindApplicationInstallServiceProvider;
        Provider<ApplicationMigrationService> bindApplicationMigrationServiceProvider;
        Provider<AuthenticationService> bindAuthenticationServiceProvider;
        Provider<BitmapProviderFactory> bindBitmapProviderFactoryProvider;
        Provider<ITimeFormatProvider> bindDateFormatProvider;
        Provider<NetworkConnectivityService> bindNetworkConnectivityServiceProvider;
        Provider<IVibrateBeepManager> bindVibrateBeepManagerProvider;
        Provider<Biometrics> biometricsProvider;
        Provider<BitmapProviderFactoryImpl> bitmapProviderFactoryImplProvider;
        Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
        Provider<ErrorReportUploadBackgroundTaskProcessor> errorReportUploadBackgroundTaskProcessorProvider;
        Provider<FabricCrashlyticsAdapter> firebaseCrashlyticsAdapterProvider;
        Provider<FirebaseErrorReportingTree> firebaseErrorReportingTreeProvider;
        Provider<MigrateAuthenticationInfoStepController> migrateAuthenticationInfoStepControllerProvider;
        Provider<MigrateInsureCacheFilesStepController> migrateInsureCacheFilesStepControllerProvider;
        Provider<NetworkConnectivityServiceImpl> networkConnectivityServiceImplProvider;
        Provider<OktaService> oktaServiceProvider;
        Provider<PasscodeServiceImpl> passcodeServiceImplProvider;
        private final IAndroidPendoService pendoService;
        Provider<IAndroidPendoService> pendoServiceProvider;
        Provider<ApiHeadersInterceptor> provideApiHeadersInterceptorProvider;
        Provider<ApplicationClientInfo> provideApplicationClientInfoProvider;
        Provider<ApplicationPermissionSet> provideApplicationPermissionSetProvider;
        Provider<AssetManager> provideAssetManagerProvider;
        Provider<AttachmentRestApi> provideAttachmentRestApiProvider;
        Provider<AttachmentUploadRestApi> provideAttachmentUploadRestApiProvider;
        Provider<AuthenticationRestApi> provideAuthenticationRestApiProvider;
        Provider<IBackgroundTaskProcessorFactory> provideBackgroundTaskProcessorProvider;
        Provider<BackgroundTaskServiceConnection> provideBackgroundTaskServiceConnectionProvider;
        Provider<BiometricAuthenticationSetupViewModel> provideBiometricAuthenticationSetupViewModelProvider;
        Provider<BitmapCache> provideBitmapCacheProvider;
        Provider<CCCApplication> provideCCCApplicationProvider;
        Provider<CameraParameterCache> provideCameraParameterCacheProvider;
        Provider<ClaimOfficeImpactPointRepository> provideClaimOfficeImpactPointRepositoryProvider;
        Provider<ClientInfo> provideClientInfoProvider;
        Provider<CredentialTokenStorage> provideCredentialTokenStorageProvider;
        Provider<Dispatcher> provideDispatcherProvider;
        Provider<ErrorReportingRestApi> provideErrorReportingRestApiProvider;
        Provider<Bus> provideEventBusProvider;
        Provider<FileSystemCache<?>> provideFileSystemCacheProvider;
        Provider<Gson> provideGsonProvider;
        Provider<IdmErrorCodes> provideIdmErrorCodesProvider;
        Provider<ILocalAuthenticationService> provideLocalAuthenticationServiceProvider;
        Provider<OamErrorCodes> provideOamErrorCodesProvider;
        Provider<OkHttpClient> provideOkHttp3ClientForSSOProvider;
        Provider<OkHttpClient> provideOkHttp3ClientProvider;
        Provider<IPermissionService> providePermissionServiceProvider;
        Provider<Retrofit> provideRetrofitForSSOProvider;
        Provider<Retrofit> provideRetrofitProvider;
        Provider<Retrofit> provideRetrofitProvider2;
        Provider<SSOApiHeadersInterceptor> provideSSOApiHeadersInterceptorProvider;
        Provider<SVGCache> provideSVGCacheProvider;
        Provider<SecureBitmapCache> provideSecureBitmapCacheProvider;
        Provider<SecureFileSystemCache<?>> provideSecureFileSystemCacheProvider;
        Provider<Tracer> provideTracerProvider;
        Provider<SharedPreferences> providesDefaultCredentialSharedPrefsProvider;
        Provider<RepairMethodsCache> providesRepairMethodsCacheProvider;
        Provider<PushNotificationService> pushNotificationServiceProvider;
        private final IRFSharedPreferences sharedPreferences;
        Provider<IRFSharedPreferences> sharedPreferencesProvider;
        private final SharedStateManager sharedStateManager;
        Provider<TimeFormatProvider> timeFormatProvider;
        private final ITraceWatcher traceWatcher;
        Provider<ITraceWatcher> traceWatcherProvider;
        Provider<UserCredentialServiceImpl> userCredentialServiceImplProvider;
        Provider<VibrateBeepManager> vibrateBeepManagerProvider;

        AppComponentImpl(Application application, ApplicationSettingsService applicationSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, IAppViewModelProvider iAppViewModelProvider, IAnalyticsService iAnalyticsService, SharedStateManager sharedStateManager, FabricCrashlyticsAdapter fabricCrashlyticsAdapter, ITraceWatcher iTraceWatcher, IRFSharedPreferences iRFSharedPreferences, IAndroidPendoService iAndroidPendoService) {
            this.appViewModelProvider = iAppViewModelProvider;
            this.applicationSettingsService = applicationSettingsService;
            this.analyticsService = iAnalyticsService;
            this.pendoService = iAndroidPendoService;
            this.sharedStateManager = sharedStateManager;
            this.sharedPreferences = iRFSharedPreferences;
            this.traceWatcher = iTraceWatcher;
            initialize(application, applicationSettingsService, iEnvironmentSettingsService, iAppViewModelProvider, iAnalyticsService, sharedStateManager, fabricCrashlyticsAdapter, iTraceWatcher, iRFSharedPreferences, iAndroidPendoService);
            initialize2(application, applicationSettingsService, iEnvironmentSettingsService, iAppViewModelProvider, iAnalyticsService, sharedStateManager, fabricCrashlyticsAdapter, iTraceWatcher, iRFSharedPreferences, iAndroidPendoService);
            initialize3(application, applicationSettingsService, iEnvironmentSettingsService, iAppViewModelProvider, iAnalyticsService, sharedStateManager, fabricCrashlyticsAdapter, iTraceWatcher, iRFSharedPreferences, iAndroidPendoService);
            initialize4(application, applicationSettingsService, iEnvironmentSettingsService, iAppViewModelProvider, iAnalyticsService, sharedStateManager, fabricCrashlyticsAdapter, iTraceWatcher, iRFSharedPreferences, iAndroidPendoService);
        }

        ClientInfo clientInfo() {
            return AndroidModule_Companion_ProvideClientInfoFactory.provideClientInfo(this.bindAppContextProvider.get());
        }

        private void initialize(Application application, ApplicationSettingsService applicationSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, IAppViewModelProvider iAppViewModelProvider, IAnalyticsService iAnalyticsService, SharedStateManager sharedStateManager, FabricCrashlyticsAdapter fabricCrashlyticsAdapter, ITraceWatcher iTraceWatcher, IRFSharedPreferences iRFSharedPreferences, IAndroidPendoService iAndroidPendoService) {
            dagger.internal.Factory factoryCreate = InstanceFactory.create(application);
            this.appProvider = factoryCreate;
            this.provideAssetManagerProvider = DoubleCheck.provider((Provider) AndroidModule_Companion_ProvideAssetManagerFactory.create(factoryCreate));
            this.provideEventBusProvider = DoubleCheck.provider((Provider) AndroidModule_Companion_ProvideEventBusFactory.create());
            this.analyticsServiceProvider = InstanceFactory.create(iAnalyticsService);
            dagger.internal.Factory factoryCreate2 = InstanceFactory.create(fabricCrashlyticsAdapter);
            this.firebaseCrashlyticsAdapterProvider = factoryCreate2;
            this.firebaseErrorReportingTreeProvider = FirebaseErrorReportingTree_Factory.create(this.analyticsServiceProvider, factoryCreate2);
            this.traceWatcherProvider = InstanceFactory.create(iTraceWatcher);
            this.provideTracerProvider = DoubleCheck.provider((Provider) TracingModule_Companion_ProvideTracerFactory.create(CCCErrorReportingTree_Factory.create(), this.firebaseErrorReportingTreeProvider, this.traceWatcherProvider));
            this.provideBackgroundTaskProcessorProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideBackgroundTaskProcessorFactory.create(this.appProvider));
            Provider<Context> provider = DoubleCheck.provider((Provider) this.appProvider);
            this.bindAppContextProvider = provider;
            Provider<SecureFileSystemCache<?>> provider2 = DoubleCheck.provider((Provider) AppModule_Companion_ProvideSecureFileSystemCacheFactory.create(provider));
            this.provideSecureFileSystemCacheProvider = provider2;
            this.provideBackgroundTaskServiceConnectionProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideBackgroundTaskServiceConnectionFactory.create(this.provideBackgroundTaskProcessorProvider, provider2));
            this.passcodeServiceImplProvider = DoubleCheck.provider((Provider) PasscodeServiceImpl_Factory.create(this.bindAppContextProvider));
            this.provideBitmapCacheProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideBitmapCacheFactory.create(this.bindAppContextProvider));
            this.provideSecureBitmapCacheProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideSecureBitmapCacheFactory.create(this.bindAppContextProvider));
            this.provideSVGCacheProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideSVGCacheFactory.create(this.bindAppContextProvider));
            this.provideGsonProvider = DoubleCheck.provider((Provider) ServiceModule_Companion_ProvideGsonFactory.create());
            this.environmentSettingsServiceProvider = InstanceFactory.create(iEnvironmentSettingsService);
            this.provideSSOApiHeadersInterceptorProvider = DoubleCheck.provider((Provider) SSOServiceModule_Companion_ProvideSSOApiHeadersInterceptorFactory.create(this.provideEventBusProvider));
            NetworkConnectivityServiceImpl_Factory networkConnectivityServiceImpl_FactoryCreate = NetworkConnectivityServiceImpl_Factory.create(this.bindAppContextProvider);
            this.networkConnectivityServiceImplProvider = networkConnectivityServiceImpl_FactoryCreate;
            Provider<NetworkConnectivityService> provider3 = DoubleCheck.provider((Provider) networkConnectivityServiceImpl_FactoryCreate);
            this.bindNetworkConnectivityServiceProvider = provider3;
            Provider<OkHttpClient> provider4 = DoubleCheck.provider((Provider) SSOServiceModule_Companion_ProvideOkHttp3ClientForSSOFactory.create(this.provideSSOApiHeadersInterceptorProvider, provider3, this.environmentSettingsServiceProvider));
            this.provideOkHttp3ClientForSSOProvider = provider4;
            Provider<Retrofit> provider5 = DoubleCheck.provider((Provider) SSOServiceModule_Companion_ProvideRetrofitForSSOFactory.create(this.provideGsonProvider, this.environmentSettingsServiceProvider, provider4));
            this.provideRetrofitForSSOProvider = provider5;
            this.provideAuthenticationRestApiProvider = DoubleCheck.provider((Provider) AuthenticationModule_Companion_ProvideAuthenticationRestApiFactory.create(provider5));
            this.authenticationResponseProviderImplProvider = DoubleCheck.provider((Provider) AuthenticationResponseProviderImpl_Factory.create(this.bindAppContextProvider));
        }

        private void initialize2(Application application, ApplicationSettingsService applicationSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, IAppViewModelProvider iAppViewModelProvider, IAnalyticsService iAnalyticsService, SharedStateManager sharedStateManager, FabricCrashlyticsAdapter fabricCrashlyticsAdapter, ITraceWatcher iTraceWatcher, IRFSharedPreferences iRFSharedPreferences, IAndroidPendoService iAndroidPendoService) {
            this.userCredentialServiceImplProvider = DoubleCheck.provider((Provider) UserCredentialServiceImpl_Factory.create(this.bindAppContextProvider));
            this.authorizationServiceImplProvider = DoubleCheck.provider((Provider) AuthorizationServiceImpl_Factory.create(this.authenticationResponseProviderImplProvider));
            this.provideCredentialTokenStorageProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideCredentialTokenStorageFactory.create(AppModule_Companion_ProvidesIoDispatcherFactory.create()));
            Provider<SharedPreferences> provider = DoubleCheck.provider((Provider) AppModule_Companion_ProvidesDefaultCredentialSharedPrefsFactory.create(this.bindAppContextProvider));
            this.providesDefaultCredentialSharedPrefsProvider = provider;
            this.oktaServiceProvider = DoubleCheck.provider((Provider) OktaService_Factory.create(this.bindAppContextProvider, this.bindNetworkConnectivityServiceProvider, this.provideCredentialTokenStorageProvider, this.environmentSettingsServiceProvider, this.provideEventBusProvider, provider));
            dagger.internal.Factory factoryCreate = InstanceFactory.create(applicationSettingsService);
            this.applicationSettingsServiceProvider = factoryCreate;
            this.applicationInstallServiceProvider = ApplicationInstallService_Factory.create(factoryCreate, this.provideEventBusProvider);
            Provider<CCCApplication> provider2 = DoubleCheck.provider((Provider) AppModule_Companion_ProvideCCCApplicationFactory.create(this.appProvider));
            this.provideCCCApplicationProvider = provider2;
            AuthenticationServiceImpl_Factory authenticationServiceImpl_FactoryCreate = AuthenticationServiceImpl_Factory.create(this.provideAuthenticationRestApiProvider, this.authenticationResponseProviderImplProvider, this.userCredentialServiceImplProvider, this.authorizationServiceImplProvider, this.oktaServiceProvider, this.applicationInstallServiceProvider, provider2);
            this.authenticationServiceImplProvider = authenticationServiceImpl_FactoryCreate;
            this.bindAuthenticationServiceProvider = DoubleCheck.provider((Provider) authenticationServiceImpl_FactoryCreate);
            this.provideFileSystemCacheProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideFileSystemCacheFactory.create(this.bindAppContextProvider));
            this.bindApplicationMigrationServiceProvider = DoubleCheck.provider((Provider) ApplicationMigrationServiceImpl_Factory.create());
            this.bindApplicationInstallServiceProvider = DoubleCheck.provider((Provider) this.applicationInstallServiceProvider);
            this.pushNotificationServiceProvider = DoubleCheck.provider((Provider) PushNotificationService_Factory.create(this.analyticsServiceProvider));
            this.providesRepairMethodsCacheProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvidesRepairMethodsCacheFactory.create());
            this.provideClientInfoProvider = AndroidModule_Companion_ProvideClientInfoFactory.create(this.bindAppContextProvider);
            dagger.internal.Factory factoryCreate2 = InstanceFactory.create(iRFSharedPreferences);
            this.sharedPreferencesProvider = factoryCreate2;
            Provider<IPermissionService> provider3 = DoubleCheck.provider((Provider) AppModule_Companion_ProvidePermissionServiceFactory.create(this.appProvider, factoryCreate2));
            this.providePermissionServiceProvider = provider3;
            Provider<ApplicationPermissionSet> provider4 = DoubleCheck.provider((Provider) AppModule_Companion_ProvideApplicationPermissionSetFactory.create(provider3));
            this.provideApplicationPermissionSetProvider = provider4;
            this.provideApplicationClientInfoProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideApplicationClientInfoFactory.create(this.provideClientInfoProvider, provider4));
            this.authenticationRequestFactoryProvider = DoubleCheck.provider((Provider) AuthenticationRequestFactory_Factory.create(this.provideClientInfoProvider, this.applicationInstallServiceProvider, this.pushNotificationServiceProvider));
            dagger.internal.Factory factoryCreate3 = InstanceFactory.create(iAppViewModelProvider);
            this.appViewModelProvider2 = factoryCreate3;
            Provider<ApiHeadersInterceptor> provider5 = DoubleCheck.provider((Provider) ServiceModule2_Companion_ProvideApiHeadersInterceptorFactory.create(factoryCreate3, this.provideEventBusProvider));
            this.provideApiHeadersInterceptorProvider = provider5;
            Provider<OkHttpClient> provider6 = DoubleCheck.provider((Provider) ServiceModule2_Companion_ProvideOkHttp3ClientFactory.create(provider5, this.environmentSettingsServiceProvider, this.bindNetworkConnectivityServiceProvider));
            this.provideOkHttp3ClientProvider = provider6;
            this.provideRetrofitProvider = DoubleCheck.provider((Provider) ServiceModule2_Companion_ProvideRetrofitFactory.create(this.provideGsonProvider, this.environmentSettingsServiceProvider, provider6));
        }

        private void initialize3(Application application, ApplicationSettingsService applicationSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, IAppViewModelProvider iAppViewModelProvider, IAnalyticsService iAnalyticsService, SharedStateManager sharedStateManager, FabricCrashlyticsAdapter fabricCrashlyticsAdapter, ITraceWatcher iTraceWatcher, IRFSharedPreferences iRFSharedPreferences, IAndroidPendoService iAndroidPendoService) {
            this.provideAttachmentRestApiProvider = DoubleCheck.provider((Provider) ImagingModule_Companion_ProvideAttachmentRestApiFactory.create(this.provideRetrofitProvider));
            Provider<Retrofit> provider = DoubleCheck.provider((Provider) ImagingModule_Companion_ProvideRetrofitFactory.create(this.provideGsonProvider, this.environmentSettingsServiceProvider, this.provideOkHttp3ClientProvider));
            this.provideRetrofitProvider2 = provider;
            Provider<AttachmentUploadRestApi> provider2 = DoubleCheck.provider((Provider) ImagingModule_Companion_ProvideAttachmentUploadRestApiFactory.create(provider));
            this.provideAttachmentUploadRestApiProvider = provider2;
            this.attachmentServiceImplProvider = DoubleCheck.provider((Provider) AttachmentServiceImpl_Factory.create(this.provideAttachmentRestApiProvider, provider2, this.provideBackgroundTaskServiceConnectionProvider, this.provideBitmapCacheProvider, this.provideSecureBitmapCacheProvider, this.authenticationResponseProviderImplProvider, this.bindAppContextProvider));
            this.migrateAuthenticationInfoStepControllerProvider = DoubleCheck.provider((Provider) MigrateAuthenticationInfoStepController_Factory.create(this.bindAppContextProvider, this.bindAuthenticationServiceProvider, this.applicationSettingsServiceProvider, this.passcodeServiceImplProvider, this.userCredentialServiceImplProvider));
            this.migrateInsureCacheFilesStepControllerProvider = DoubleCheck.provider((Provider) MigrateInsureCacheFilesStepController_Factory.create(this.bindAppContextProvider, this.provideFileSystemCacheProvider, this.applicationSettingsServiceProvider));
            this.attachmentUploadBackgroundTaskProcessorProvider = DoubleCheck.provider((Provider) AttachmentUploadBackgroundTaskProcessor_Factory.create(this.attachmentServiceImplProvider, this.provideAttachmentUploadRestApiProvider, this.provideEventBusProvider));
            this.attachmentImportBackgroundTaskProcessorProvider = DoubleCheck.provider((Provider) AttachmentImportBackgroundTaskProcessor_Factory.create(this.attachmentServiceImplProvider, this.provideAttachmentUploadRestApiProvider));
            this.attachmentUpsertBackgroundTaskProcessorProvider = DoubleCheck.provider((Provider) AttachmentUpsertBackgroundTaskProcessor_Factory.create(this.attachmentServiceImplProvider, this.provideAttachmentUploadRestApiProvider));
            Provider<ErrorReportingRestApi> provider3 = DoubleCheck.provider((Provider) ErrorModule_Companion_ProvideErrorReportingRestApiFactory.create(this.provideRetrofitProvider));
            this.provideErrorReportingRestApiProvider = provider3;
            this.errorReportUploadBackgroundTaskProcessorProvider = DoubleCheck.provider((Provider) ErrorReportUploadBackgroundTaskProcessor_Factory.create(provider3));
            TimeFormatProvider_Factory timeFormatProvider_FactoryCreate = TimeFormatProvider_Factory.create(this.bindAppContextProvider);
            this.timeFormatProvider = timeFormatProvider_FactoryCreate;
            this.bindDateFormatProvider = DoubleCheck.provider((Provider) timeFormatProvider_FactoryCreate);
            this.provideCameraParameterCacheProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideCameraParameterCacheFactory.create(this.bindAppContextProvider));
            this.provideClaimOfficeImpactPointRepositoryProvider = DoubleCheck.provider((Provider) AndroidModule_Companion_ProvideClaimOfficeImpactPointRepositoryFactory.create(this.provideAssetManagerProvider));
            this.provideLocalAuthenticationServiceProvider = DoubleCheck.provider((Provider) AuthenticationModule_Companion_ProvideLocalAuthenticationServiceFactory.create(this.bindAppContextProvider));
            this.provideIdmErrorCodesProvider = DoubleCheck.provider((Provider) AndroidModule_Companion_ProvideIdmErrorCodesFactory.create(this.bindAppContextProvider));
            Provider<OamErrorCodes> provider4 = DoubleCheck.provider((Provider) AndroidModule_Companion_ProvideOamErrorCodesFactory.create(this.bindAppContextProvider));
            this.provideOamErrorCodesProvider = provider4;
            this.authenticationErrorFactoryProvider = DoubleCheck.provider((Provider) AuthenticationErrorFactory_Factory.create(this.provideIdmErrorCodesProvider, provider4));
            this.pendoServiceProvider = InstanceFactory.create(iAndroidPendoService);
            Biometrics_Factory biometrics_FactoryCreate = Biometrics_Factory.create(this.provideLocalAuthenticationServiceProvider, this.applicationSettingsServiceProvider);
            this.biometricsProvider = biometrics_FactoryCreate;
            this.provideBiometricAuthenticationSetupViewModelProvider = DoubleCheck.provider((Provider) AuthenticationModule_Companion_ProvideBiometricAuthenticationSetupViewModelFactory.create(biometrics_FactoryCreate, this.applicationSettingsServiceProvider));
            BitmapProviderFactoryImpl_Factory bitmapProviderFactoryImpl_FactoryCreate = BitmapProviderFactoryImpl_Factory.create(this.attachmentServiceImplProvider);
            this.bitmapProviderFactoryImplProvider = bitmapProviderFactoryImpl_FactoryCreate;
            this.bindBitmapProviderFactoryProvider = DoubleCheck.provider((Provider) bitmapProviderFactoryImpl_FactoryCreate);
            this.vibrateBeepManagerProvider = VibrateBeepManager_Factory.create(this.bindAppContextProvider);
        }

        private void initialize4(Application application, ApplicationSettingsService applicationSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, IAppViewModelProvider iAppViewModelProvider, IAnalyticsService iAnalyticsService, SharedStateManager sharedStateManager, FabricCrashlyticsAdapter fabricCrashlyticsAdapter, ITraceWatcher iTraceWatcher, IRFSharedPreferences iRFSharedPreferences, IAndroidPendoService iAndroidPendoService) {
            this.bindVibrateBeepManagerProvider = DoubleCheck.provider((Provider) this.vibrateBeepManagerProvider);
            this.provideDispatcherProvider = DoubleCheck.provider((Provider) AppModule_Companion_ProvideDispatcherFactory.create());
        }

        @Override // com.cccis.cccone.app.AppComponent
        public void inject(CCCOneApplication cCCOneApplication) {
            injectCCCOneApplication(cCCOneApplication);
        }

        @Override // com.cccis.cccone.app.AppComponent
        public UserComponent.Factory getUserComponent() {
            return new UserComponentFactory(this.appComponentImpl);
        }

        @Override // com.cccis.cccone.app.AppComponent
        public ActivityComponent.Factory getRootActivityComponentFactory() {
            return new ActivityComponentFactory(this.appComponentImpl);
        }

        @Override // com.cccis.cccone.app.AppComponent
        public IAppViewModelProvider getAppViewModelProvider() {
            return this.appViewModelProvider;
        }

        @Override // com.cccis.cccone.app.AppComponent
        public ApplicationClientInfo getApplicationClientInfo() {
            return this.provideApplicationClientInfoProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public AuthenticationRequestFactory getAuthenticationRequestFactory() {
            return this.authenticationRequestFactoryProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public MigrateErrorReportStepController getMigrateErrorReportStepController() {
            return new MigrateErrorReportStepController(this.provideSecureFileSystemCacheProvider.get(), this.applicationSettingsService);
        }

        @Override // com.cccis.cccone.app.AppComponent
        public MigrateBackgroundTaskStepController getMigrateBackgroundTaskStepController() {
            return new MigrateBackgroundTaskStepController(this.bindAppContextProvider.get(), this.provideBackgroundTaskServiceConnectionProvider.get(), this.applicationSettingsService, this.attachmentServiceImplProvider.get());
        }

        @Override // com.cccis.cccone.app.AppComponent
        public MigrateAuthenticationInfoStepController getMigrateAuthenticationInfoStepController() {
            return this.migrateAuthenticationInfoStepControllerProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public MigrateInsureCacheFilesStepController getMigrateInsureCacheFilesStepController() {
            return this.migrateInsureCacheFilesStepControllerProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public AttachmentUploadBackgroundTaskProcessor getAttachmentUploadBackgroundTaskProcessor() {
            return this.attachmentUploadBackgroundTaskProcessorProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public AttachmentImportBackgroundTaskProcessor getAttachmentImportBackgroundTaskProcessor() {
            return this.attachmentImportBackgroundTaskProcessorProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public AttachmentUpsertBackgroundTaskProcessor getAttachmentUpsertBackgroundTaskProcessor() {
            return this.attachmentUpsertBackgroundTaskProcessorProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public ErrorReportUploadBackgroundTaskProcessor getErrorReportUploadBackgroundTaskProcessor() {
            return this.errorReportUploadBackgroundTaskProcessorProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public IAnalyticsService getAnalyticsService() {
            return this.analyticsService;
        }

        @Override // com.cccis.cccone.app.AppComponent
        public IOktaService getOktaService() {
            return this.oktaServiceProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public IBackgroundPushNotificationService getPushNotificationService() {
            return this.pushNotificationServiceProvider.get();
        }

        @Override // com.cccis.cccone.app.AppComponent
        public AppStartupUtil getAppStartupUtil() {
            return new AppStartupUtil(this.bindAppContextProvider.get(), this.passcodeServiceImplProvider.get(), this.bindAuthenticationServiceProvider.get(), this.applicationSettingsService, this.authenticationResponseProviderImplProvider.get(), this.userCredentialServiceImplProvider.get());
        }

        @Override // com.cccis.cccone.app.AppComponent
        public ApplicationSettingsService getApplicationSettingsService() {
            return this.applicationSettingsService;
        }

        @Override // com.cccis.cccone.app.AppComponent
        public IAndroidPendoService getPendoService() {
            return this.pendoService;
        }

        private CCCOneApplication injectCCCOneApplication(CCCOneApplication cCCOneApplication) {
            CCCOneApplication_MembersInjector.injectAssetManager(cCCOneApplication, this.provideAssetManagerProvider.get());
            CCCOneApplication_MembersInjector.injectEventBus(cCCOneApplication, this.provideEventBusProvider.get());
            CCCOneApplication_MembersInjector.injectTracer(cCCOneApplication, this.provideTracerProvider.get());
            CCCOneApplication_MembersInjector.injectBackgroundTaskServiceConnection(cCCOneApplication, this.provideBackgroundTaskServiceConnectionProvider.get());
            CCCOneApplication_MembersInjector.injectBackgroundTaskProcessFactory(cCCOneApplication, this.provideBackgroundTaskProcessorProvider.get());
            CCCOneApplication_MembersInjector.injectPasscodeService(cCCOneApplication, this.passcodeServiceImplProvider.get());
            CCCOneApplication_MembersInjector.injectBitmapCache(cCCOneApplication, this.provideBitmapCacheProvider.get());
            CCCOneApplication_MembersInjector.injectSecureBitmapCache(cCCOneApplication, this.provideSecureBitmapCacheProvider.get());
            CCCOneApplication_MembersInjector.injectSvgCache(cCCOneApplication, this.provideSVGCacheProvider.get());
            CCCOneApplication_MembersInjector.injectAuthenticationService(cCCOneApplication, this.bindAuthenticationServiceProvider.get());
            CCCOneApplication_MembersInjector.injectAuthenticationResponseProvider(cCCOneApplication, this.authenticationResponseProviderImplProvider.get());
            CCCOneApplication_MembersInjector.injectFileSystemCache(cCCOneApplication, this.provideFileSystemCacheProvider.get());
            CCCOneApplication_MembersInjector.injectApplicationMigrationService(cCCOneApplication, this.bindApplicationMigrationServiceProvider.get());
            CCCOneApplication_MembersInjector.injectUserCredentialService(cCCOneApplication, this.userCredentialServiceImplProvider.get());
            CCCOneApplication_MembersInjector.injectAppInstallService(cCCOneApplication, this.bindApplicationInstallServiceProvider.get());
            CCCOneApplication_MembersInjector.injectPushNotificationService(cCCOneApplication, this.pushNotificationServiceProvider.get());
            CCCOneApplication_MembersInjector.injectNetworkConnectivityService(cCCOneApplication, this.bindNetworkConnectivityServiceProvider.get());
            CCCOneApplication_MembersInjector.injectAppStartupUtil(cCCOneApplication, getAppStartupUtil());
            CCCOneApplication_MembersInjector.injectRepairMethodsCache(cCCOneApplication, this.providesRepairMethodsCacheProvider.get());
            return cCCOneApplication;
        }
    }
}
