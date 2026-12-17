package com.cccis.cccone.app;

import android.app.Application;
import com.cccis.cccone.app.imaging.ImagingModule;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.startup.AppStartupUtil;
import com.cccis.cccone.app.tracing.TracingModule;
import com.cccis.cccone.modules.authentication.AuthenticationModule;
import com.cccis.cccone.modules.error.ErrorModule;
import com.cccis.cccone.modules.error.ErrorReportUploadBackgroundTaskProcessor;
import com.cccis.cccone.rfmobilex.error.ApplicationClientInfo;
import com.cccis.cccone.services.SSOServiceModule;
import com.cccis.cccone.services.ServiceModule;
import com.cccis.cccone.services.ServiceModule2;
import com.cccis.cccone.services.applicationMigration.steps.MigrateAuthenticationInfoStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateErrorReportStepController;
import com.cccis.cccone.services.applicationMigration.steps.MigrateInsureCacheFilesStepController;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTaskProcessor;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapter;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.ActivityComponent;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import dagger.BindsInstance;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Component(modules = {AppModule.class, AndroidModule.class, TracingModule.class, ErrorModule.class, ServiceModule.class, ServiceModule2.class, SSOServiceModule.class, ImagingModule.class, AuthenticationModule.class})
@Singleton
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 S2\u00020\u0001:\u0002RSJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0012\u0010*\u001a\u00020+X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0012\u0010.\u001a\u00020/X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0012\u00102\u001a\u000203X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0012\u00106\u001a\u000207X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0012\u0010:\u001a\u00020;X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020?X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0012\u0010B\u001a\u00020CX¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0012\u0010F\u001a\u00020GX¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0012\u0010J\u001a\u00020KX¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0012\u0010N\u001a\u00020OX¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006TÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/AppComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "inject", "", "app", "Lcom/cccis/cccone/app/CCCOneApplication;", "userComponent", "Lcom/cccis/cccone/app/UserComponent$Factory;", "getUserComponent", "()Lcom/cccis/cccone/app/UserComponent$Factory;", "rootActivityComponentFactory", "Lcom/cccis/cccone/views/ActivityComponent$Factory;", "getRootActivityComponentFactory", "()Lcom/cccis/cccone/views/ActivityComponent$Factory;", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "getAppViewModelProvider", "()Lcom/cccis/cccone/app/IAppViewModelProvider;", "applicationClientInfo", "Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo;", "getApplicationClientInfo", "()Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo;", "authenticationRequestFactory", "Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "getAuthenticationRequestFactory", "()Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "migrateErrorReportStepController", "Lcom/cccis/cccone/services/applicationMigration/steps/MigrateErrorReportStepController;", "getMigrateErrorReportStepController", "()Lcom/cccis/cccone/services/applicationMigration/steps/MigrateErrorReportStepController;", "migrateBackgroundTaskStepController", "Lcom/cccis/cccone/services/applicationMigration/steps/MigrateBackgroundTaskStepController;", "getMigrateBackgroundTaskStepController", "()Lcom/cccis/cccone/services/applicationMigration/steps/MigrateBackgroundTaskStepController;", "migrateAuthenticationInfoStepController", "Lcom/cccis/cccone/services/applicationMigration/steps/MigrateAuthenticationInfoStepController;", "getMigrateAuthenticationInfoStepController", "()Lcom/cccis/cccone/services/applicationMigration/steps/MigrateAuthenticationInfoStepController;", "migrateInsureCacheFilesStepController", "Lcom/cccis/cccone/services/applicationMigration/steps/MigrateInsureCacheFilesStepController;", "getMigrateInsureCacheFilesStepController", "()Lcom/cccis/cccone/services/applicationMigration/steps/MigrateInsureCacheFilesStepController;", "attachmentUploadBackgroundTaskProcessor", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentUploadBackgroundTaskProcessor;", "getAttachmentUploadBackgroundTaskProcessor", "()Lcom/cccis/cccone/services/attachment/tasks/AttachmentUploadBackgroundTaskProcessor;", "attachmentImportBackgroundTaskProcessor", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentImportBackgroundTaskProcessor;", "getAttachmentImportBackgroundTaskProcessor", "()Lcom/cccis/cccone/services/attachment/tasks/AttachmentImportBackgroundTaskProcessor;", "attachmentUpsertBackgroundTaskProcessor", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentUpsertBackgroundTaskProcessor;", "getAttachmentUpsertBackgroundTaskProcessor", "()Lcom/cccis/cccone/services/attachment/tasks/AttachmentUpsertBackgroundTaskProcessor;", "errorReportUploadBackgroundTaskProcessor", "Lcom/cccis/cccone/modules/error/ErrorReportUploadBackgroundTaskProcessor;", "getErrorReportUploadBackgroundTaskProcessor", "()Lcom/cccis/cccone/modules/error/ErrorReportUploadBackgroundTaskProcessor;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "getOktaService", "()Lcom/cccis/cccone/services/sso/IOktaService;", "pushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "getPushNotificationService", "()Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "appStartupUtil", "Lcom/cccis/cccone/app/startup/AppStartupUtil;", "getAppStartupUtil", "()Lcom/cccis/cccone/app/startup/AppStartupUtil;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "getApplicationSettingsService", "()Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "Factory", "Injector", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AppComponent extends IDaggerComponent {

    /* JADX INFO: renamed from: Injector, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: AppComponent.kt */
    @Component.Factory
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001Jl\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/AppComponent$Factory;", "", "create", "Lcom/cccis/cccone/app/AppComponent;", "app", "Landroid/app/Application;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "firebaseCrashlyticsAdapter", "Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;", "traceWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "sharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Factory {
        AppComponent create(@BindsInstance Application app, @BindsInstance ApplicationSettingsService applicationSettingsService, @BindsInstance IEnvironmentSettingsService environmentSettingsService, @BindsInstance IAppViewModelProvider appViewModelProvider, @BindsInstance IAnalyticsService analyticsService, @BindsInstance SharedStateManager sharedStateManager, @BindsInstance FabricCrashlyticsAdapter firebaseCrashlyticsAdapter, @BindsInstance ITraceWatcher traceWatcher, @BindsInstance IRFSharedPreferences sharedPreferences, @BindsInstance IAndroidPendoService pendoService);
    }

    IAnalyticsService getAnalyticsService();

    AppStartupUtil getAppStartupUtil();

    IAppViewModelProvider getAppViewModelProvider();

    ApplicationClientInfo getApplicationClientInfo();

    ApplicationSettingsService getApplicationSettingsService();

    AttachmentImportBackgroundTaskProcessor getAttachmentImportBackgroundTaskProcessor();

    AttachmentUploadBackgroundTaskProcessor getAttachmentUploadBackgroundTaskProcessor();

    AttachmentUpsertBackgroundTaskProcessor getAttachmentUpsertBackgroundTaskProcessor();

    AuthenticationRequestFactory getAuthenticationRequestFactory();

    ErrorReportUploadBackgroundTaskProcessor getErrorReportUploadBackgroundTaskProcessor();

    MigrateAuthenticationInfoStepController getMigrateAuthenticationInfoStepController();

    MigrateBackgroundTaskStepController getMigrateBackgroundTaskStepController();

    MigrateErrorReportStepController getMigrateErrorReportStepController();

    MigrateInsureCacheFilesStepController getMigrateInsureCacheFilesStepController();

    IOktaService getOktaService();

    IAndroidPendoService getPendoService();

    IBackgroundPushNotificationService getPushNotificationService();

    ActivityComponent.Factory getRootActivityComponentFactory();

    UserComponent.Factory getUserComponent();

    void inject(CCCOneApplication app);

    /* JADX INFO: renamed from: com.cccis.cccone.app.AppComponent$Injector, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AppComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/app/AppComponent$Injector;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/app/AppComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, AppComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof CCCOneApplication) {
                component.inject((CCCOneApplication) instance);
            }
        }
    }
}
