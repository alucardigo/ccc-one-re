package com.cccis.cccone.app;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.core.AttachmentResolver;
import com.cccis.cccone.app.net.BeamerApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.net.interceptors.NetworkOfflineInterceptor;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.modules.workfile.WorkfileCache;
import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.cccone.modules.workfile.data.WorkfileRepository;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.accounts.CoreLaborAccountsService;
import com.cccis.cccone.services.accounts.ICoreLaborAccountsService;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.beamer.BeamerFeedService;
import com.cccis.cccone.services.beamer.IBeamerFeedService;
import com.cccis.cccone.services.calendar.CalendarRestApi;
import com.cccis.cccone.services.calendar.CalendarService;
import com.cccis.cccone.services.calendar.ICalendarService;
import com.cccis.cccone.services.clientFeature.ClientFeatureService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatApi;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.feedback.AppReviewService;
import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.cccone.services.location.ILocationBasedDataUpdateService;
import com.cccis.cccone.services.location.LocationBasedDataUpdateService;
import com.cccis.cccone.services.referenceData.ReferenceDataRestApi;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl;
import com.cccis.cccone.services.repairerSettings.CoreRepairerSettingsService;
import com.cccis.cccone.services.repairerSettings.ICoreRepairerSettingsService;
import com.cccis.cccone.services.settings.RFUserSettingsService;
import com.cccis.cccone.services.totalLoss.ITotalLossService;
import com.cccis.cccone.services.totalLoss.TotalLossRestApi;
import com.cccis.cccone.services.totalLoss.TotalLossService;
import com.cccis.cccone.services.user_profile_service.UpdatePhotoRestApi;
import com.cccis.cccone.services.user_profile_service.UserProfileService;
import com.cccis.cccone.services.user_profile_service.UserProfileServiceImpl;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.MruSearchTermService;
import com.cccis.cccone.services.workfile.MruWorkfilesService;
import com.cccis.cccone.services.workfile.TasksRestApi;
import com.cccis.cccone.services.workfile.TasksServiceFactory;
import com.cccis.cccone.services.workfile.WorkFileRestApi;
import com.cccis.cccone.services.workfile.WorkFileSearchRestApi;
import com.cccis.cccone.services.workfile.WorkfileSearchService;
import com.cccis.cccone.services.workfile.WorkfileService;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.diagnostic.history.DiagnosticsCache;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.kpi.KPIPermissionsHelper;
import com.cccis.cccone.views.main.ApplicationLoader;
import com.cccis.cccone.views.main.IApplicationLoader;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.views.repairMethods.RepairMethodsService;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.API.IAttachmentProcessor;
import com.cccis.cccone.xrfmobile.AuthenticatedAppComponentFactory;
import com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.device.DeviceOrientationService;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.AndroidResourceResolver;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.squareup.otto.Bus;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import j$.time.Duration;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: AuthenticatedAppModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 $2\u00020\u0001:\u0001$J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H'J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u001aH'J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001dH'J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020 H'J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020#H'¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/AuthenticatedAppModule;", "", "bindKPIPermissionsHelper", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "impl", "Lcom/cccis/cccone/views/kpi/KPIPermissionsHelper;", "bindAttachmentProcessor", "Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;", "Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;", "bindApplicationLoader", "Lcom/cccis/cccone/views/main/IApplicationLoader;", "Lcom/cccis/cccone/views/main/ApplicationLoader;", "bindReferenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "Lcom/cccis/cccone/services/referenceData/ReferenceDataServiceImpl;", "bindAuthenticatedAppComponentFactory", "Lcom/cccis/cccone/xrfmobile/common/IAuthenticatedAppComponentFactory;", "Lcom/cccis/cccone/xrfmobile/AuthenticatedAppComponentFactory;", "bindWorkfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "Lcom/cccis/cccone/services/workfile/WorkfileService;", "bindWorkfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "Lcom/cccis/cccone/services/workfile/WorkfileSearchService;", "bindLocationBasedDataUpdateService", "Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;", "Lcom/cccis/cccone/services/location/LocationBasedDataUpdateService;", "bindClientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;", "bindDeviceOrientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "Lcom/cccis/framework/core/android/device/DeviceOrientationService;", "bindTasksServiceFactory", "Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "Lcom/cccis/cccone/services/workfile/TasksServiceFactory;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(subcomponents = {AuthenticatedActivityComponent.class})
public interface AuthenticatedAppModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @UserSessionScope
    @Binds
    IApplicationLoader bindApplicationLoader(ApplicationLoader impl);

    @UserSessionScope
    @Binds
    IAttachmentProcessor bindAttachmentProcessor(AttachmentProcessor impl);

    @UserSessionScope
    @Binds
    IAuthenticatedAppComponentFactory bindAuthenticatedAppComponentFactory(AuthenticatedAppComponentFactory impl);

    @UserSessionScope
    @Binds
    IClientFeatureService bindClientFeatureService(ClientFeatureService impl);

    @UserSessionScope
    @Binds
    IDeviceOrientationService bindDeviceOrientationService(DeviceOrientationService impl);

    @UserSessionScope
    @Binds
    IKPIPermissionsHelper bindKPIPermissionsHelper(KPIPermissionsHelper impl);

    @UserSessionScope
    @Binds
    ILocationBasedDataUpdateService bindLocationBasedDataUpdateService(LocationBasedDataUpdateService impl);

    @UserSessionScope
    @Binds
    ReferenceDataService bindReferenceDataService(ReferenceDataServiceImpl impl);

    @UserSessionScope
    @Binds
    ITasksServiceFactory bindTasksServiceFactory(TasksServiceFactory impl);

    @UserSessionScope
    @Binds
    IWorkfileSearchService bindWorkfileSearchService(WorkfileSearchService impl);

    @UserSessionScope
    @Binds
    IWorkfileService bindWorkfileService(WorkfileService impl);

    /* JADX INFO: compiled from: AuthenticatedAppModule.kt */
    @Metadata(d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J,\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001c\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030+H\u0007J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00100\u001a\u0002012\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00102\u001a\u0002032\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00104\u001a\u0002052\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00106\u001a\u0002072\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00108\u001a\u0002092\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u0010:\u001a\u00020;2\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u0010<\u001a\u00020=2\u0006\u0010.\u001a\u00020/H\u0007J\u0018\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\"\u0010B\u001a\u00020C2\b\b\u0001\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J,\u0010H\u001a\u00020I2\n\b\u0001\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020G2\u0006\u0010J\u001a\u00020KH\u0007J\"\u0010L\u001a\u00020M2\u0006\u0010@\u001a\u00020A2\u0006\u0010N\u001a\u00020O2\b\b\u0001\u0010D\u001a\u00020EH\u0007J\u0010\u0010P\u001a\u00020Q2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020;H\u0007J\u0010\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0007J\u0010\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u000eH\u0007J\u0018\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u0002072\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020=2\u0006\u0010W\u001a\u00020XH\u0007J\u0012\u0010d\u001a\u00020e2\b\b\u0001\u0010D\u001a\u00020EH\u0007J\u0012\u0010f\u001a\u00020g2\b\b\u0001\u0010D\u001a\u00020EH\u0007J\u0012\u0010h\u001a\u00020i2\b\b\u0001\u0010D\u001a\u00020EH\u0007J\u0010\u0010j\u001a\u00020k2\u0006\u0010W\u001a\u00020XH\u0007¨\u0006l"}, d2 = {"Lcom/cccis/cccone/app/AuthenticatedAppModule$Companion;", "", "<init>", "()V", "provideBeamerFeedService", "Lcom/cccis/cccone/services/beamer/IBeamerFeedService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "beamerApiProvider", "Lcom/cccis/cccone/app/net/BeamerApiProvider;", "provideBeamerFeedViewModel", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "beamerFeedService", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "provideCoreRepairerSettingsService", "Lcom/cccis/cccone/services/repairerSettings/ICoreRepairerSettingsService;", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "provideCoreLaborAccountsService", "Lcom/cccis/cccone/services/accounts/ICoreLaborAccountsService;", "provideEstimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "eventBus", "Lcom/squareup/otto/Bus;", "providesRepairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "assetManager", "Landroid/content/res/AssetManager;", "provideResourceResolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "app", "Landroid/app/Application;", "provideUserSettingsService", "userId", "", "cache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "provideCxpQuickChatRestApi", "Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;", "retrofit", "Lretrofit2/Retrofit;", "provideWorkFileRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "provideTasksRestApi", "Lcom/cccis/cccone/services/workfile/TasksRestApi;", "provideReferenceDataRestApi", "Lcom/cccis/cccone/services/referenceData/ReferenceDataRestApi;", "provideCalendarRestApi", "Lcom/cccis/cccone/services/calendar/CalendarRestApi;", "provideWorkFileSearchRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileSearchRestApi;", "provideUpdatePhotoRestApi", "Lcom/cccis/cccone/services/user_profile_service/UpdatePhotoRestApi;", "provideTotalLossRestApi", "Lcom/cccis/cccone/services/totalLoss/TotalLossRestApi;", "provideSVGRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "provideMruSearchTermService", "Lcom/cccis/cccone/services/workfile/IMruSearchTermService;", "context", "Landroid/content/Context;", "provider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "provideMRUWorkfilesService", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/WorkfileSearchService;", "provideUrlResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/services/attachment/AttachmentService;", "provideWorkfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "provideUserProfileService", "Lcom/cccis/cccone/services/user_profile_service/UserProfileService;", "updatePhotoRestApi", "provideWorkfilePerfTracer", "Lcom/cccis/cccone/modules/workfile/WorkfilePerfTracer;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "provideAppReviewService", "Lcom/cccis/cccone/services/feedback/IAppReviewService;", "settingsService", "provideCalendarService", "Lcom/cccis/cccone/services/calendar/ICalendarService;", "calendarRestApi", "provideTotalLossService", "Lcom/cccis/cccone/services/totalLoss/ITotalLossService;", "backgroundTaskServiceConnection", "Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "totalLossRestApi", "provideDiagnosticsCache", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;", "provideMyAccountCache", "Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "providePaySheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "provideJumpstartPerfTracer", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @UserSessionScope
        @Provides
        public final IBeamerFeedService provideBeamerFeedService(AppViewModel appViewModel, BeamerApiProvider beamerApiProvider) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(beamerApiProvider, "beamerApiProvider");
            return new BeamerFeedService(appViewModel, beamerApiProvider);
        }

        @UserSessionScope
        @Provides
        public final BeamerFeedViewModel provideBeamerFeedViewModel(IBeamerFeedService beamerFeedService, UserSettingsService userSettingsService, NetworkConnectivityService networkConnectivityService) {
            Intrinsics.checkNotNullParameter(beamerFeedService, "beamerFeedService");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            return new BeamerFeedViewModel(beamerFeedService, userSettingsService, networkConnectivityService);
        }

        @UserSessionScope
        @Provides
        public final ICoreRepairerSettingsService provideCoreRepairerSettingsService(AppViewModel appViewModel, OneCoreApiProvider corePayrollMgmtApiProvider, FileSystemCache<?> fileSystemCache) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(corePayrollMgmtApiProvider, "corePayrollMgmtApiProvider");
            Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
            return new CoreRepairerSettingsService(appViewModel, corePayrollMgmtApiProvider, fileSystemCache);
        }

        @UserSessionScope
        @Provides
        public final ICoreLaborAccountsService provideCoreLaborAccountsService(AppViewModel appViewModel, OneCoreApiProvider corePayrollMgmtApiProvider) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(corePayrollMgmtApiProvider, "corePayrollMgmtApiProvider");
            return new CoreLaborAccountsService(appViewModel, corePayrollMgmtApiProvider);
        }

        @UserSessionScope
        @Provides
        public final EstimatingSessionManager provideEstimatingSessionManager(Bus eventBus) {
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            return new EstimatingSessionManager(eventBus);
        }

        @UserSessionScope
        @Provides
        public final IRepairMethodsService providesRepairMethodsService(UserSettingsService userSettingsService, ReferenceDataService referenceDataService, FileSystemCache<?> fileSystemCache, AssetManager assetManager) {
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
            Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
            Intrinsics.checkNotNullParameter(assetManager, "assetManager");
            return new RepairMethodsService(userSettingsService, assetManager, referenceDataService, fileSystemCache);
        }

        @UserSessionScope
        @Provides
        public final ResourceResolver provideResourceResolver(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return new AndroidResourceResolver(app);
        }

        @UserSessionScope
        @Provides
        public final UserSettingsService provideUserSettingsService(long userId, SecureFileSystemCache<?> cache) {
            Intrinsics.checkNotNullParameter(cache, "cache");
            RFUserSettingsService rFUserSettingsService = new RFUserSettingsService(userId, cache);
            rFUserSettingsService.initialize();
            return rFUserSettingsService;
        }

        @UserSessionScope
        @Provides
        public final CxpQuickChatApi provideCxpQuickChatRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(CxpQuickChatApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (CxpQuickChatApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final WorkFileRestApi provideWorkFileRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(WorkFileRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (WorkFileRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final TasksRestApi provideTasksRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(TasksRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (TasksRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final ReferenceDataRestApi provideReferenceDataRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(ReferenceDataRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (ReferenceDataRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final CalendarRestApi provideCalendarRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(CalendarRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (CalendarRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final WorkFileSearchRestApi provideWorkFileSearchRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(WorkFileSearchRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (WorkFileSearchRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final UpdatePhotoRestApi provideUpdatePhotoRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(UpdatePhotoRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (UpdatePhotoRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final TotalLossRestApi provideTotalLossRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(TotalLossRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (TotalLossRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final SVGRestApi provideSVGRestApi(IEnvironmentSettingsService environmentSettingsService, NetworkConnectivityService networkConnectivityService) {
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            Duration durationOfSeconds = Duration.ofSeconds(30L);
            Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
            OkHttpClient.Builder builderConnectTimeout = builder.connectTimeout(durationOfSeconds);
            Duration durationOfSeconds2 = Duration.ofSeconds(30L);
            Intrinsics.checkNotNullExpressionValue(durationOfSeconds2, "ofSeconds(...)");
            OkHttpClient.Builder timeout = builderConnectTimeout.readTimeout(durationOfSeconds2);
            Duration durationOfSeconds3 = Duration.ofSeconds(30L);
            Intrinsics.checkNotNullExpressionValue(durationOfSeconds3, "ofSeconds(...)");
            Object objCreate = new Retrofit.Builder().baseUrl(environmentSettingsService.getSelectedEnvironment().getUrl()).client(timeout.writeTimeout(durationOfSeconds3).addInterceptor(new NetworkOfflineInterceptor(networkConnectivityService)).build()).build().create(SVGRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (SVGRestApi) objCreate;
        }

        @UserSessionScope
        @Provides
        public final IMruSearchTermService provideMruSearchTermService(@ForApplication Context context, IAppViewModelProvider provider, Bus eventBus) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            AppViewModel appViewModel = provider.getAppViewModel();
            if (appViewModel == null) {
                return new MruSearchTermService(context, 0L, 0, eventBus);
            }
            RepairFacility selectedRepairFacility = appViewModel.getSelectedRepairFacility();
            MruSearchTermService mruSearchTermService = new MruSearchTermService(context, appViewModel.getUserId(), selectedRepairFacility != null ? selectedRepairFacility.id : 0, eventBus);
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AuthenticatedAppModule$Companion$provideMruSearchTermService$1(mruSearchTermService, null), 3, null);
            return mruSearchTermService;
        }

        @UserSessionScope
        @Provides
        public final IMruWorkfilesService provideMRUWorkfilesService(@ForApplication Context context, Bus eventBus, IAppViewModelProvider provider, WorkfileSearchService workfileSearchService) {
            Intrinsics.checkNotNullParameter(eventBus, "eventBus");
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
            AppViewModel appViewModel = provider.getAppViewModel();
            if (appViewModel == null) {
                return new MruWorkfilesService(context, eventBus, 0L, 0, workfileSearchService);
            }
            RepairFacility selectedRepairFacility = appViewModel.getSelectedRepairFacility();
            MruWorkfilesService mruWorkfilesService = new MruWorkfilesService(context, eventBus, appViewModel.getUserId(), selectedRepairFacility != null ? selectedRepairFacility.id : 0, workfileSearchService);
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AuthenticatedAppModule$Companion$provideMRUWorkfilesService$1(mruWorkfilesService, null), 3, null);
            return mruWorkfilesService;
        }

        @UserSessionScope
        @Provides
        public final AttachmentResourceResolver provideUrlResolver(IEnvironmentSettingsService environmentSettingsService, AttachmentService service, @ForApplication Context context) {
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(context, "context");
            return new AttachmentResolver(environmentSettingsService.getSelectedEnvironment().getUrl(), service, context);
        }

        @UserSessionScope
        @Provides
        public final IWorkfileRepository provideWorkfileRepository(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            Context applicationContext = app.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new WorkfileRepository(new WorkfileCache(applicationContext));
        }

        @UserSessionScope
        @Provides
        public final UserProfileService provideUserProfileService(UpdatePhotoRestApi updatePhotoRestApi) {
            Intrinsics.checkNotNullParameter(updatePhotoRestApi, "updatePhotoRestApi");
            return new UserProfileServiceImpl(updatePhotoRestApi);
        }

        @UserSessionScope
        @Provides
        public final WorkfilePerfTracer provideWorkfilePerfTracer(IAnalyticsService analyticsService) {
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            return new WorkfilePerfTracer(analyticsService);
        }

        @UserSessionScope
        @Provides
        public final IAppReviewService provideAppReviewService(UserSettingsService settingsService) {
            Intrinsics.checkNotNullParameter(settingsService, "settingsService");
            return new AppReviewService(settingsService);
        }

        @UserSessionScope
        @Provides
        public final ICalendarService provideCalendarService(CalendarRestApi calendarRestApi, AppViewModel appViewModel) {
            Intrinsics.checkNotNullParameter(calendarRestApi, "calendarRestApi");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            return new CalendarService(calendarRestApi, appViewModel);
        }

        @UserSessionScope
        @Provides
        public final ITotalLossService provideTotalLossService(BackgroundTaskServiceConnection backgroundTaskServiceConnection, TotalLossRestApi totalLossRestApi, IAnalyticsService analyticsService) {
            Intrinsics.checkNotNullParameter(backgroundTaskServiceConnection, "backgroundTaskServiceConnection");
            Intrinsics.checkNotNullParameter(totalLossRestApi, "totalLossRestApi");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            return new TotalLossService(backgroundTaskServiceConnection, totalLossRestApi, analyticsService);
        }

        @UserSessionScope
        @Provides
        public final DiagnosticsCache provideDiagnosticsCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new DiagnosticsCache(context);
        }

        @UserSessionScope
        @Provides
        public final MyAccountCache provideMyAccountCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new MyAccountCache(context);
        }

        @UserSessionScope
        @Provides
        public final PaysheetCache providePaySheetCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new PaysheetCache(context);
        }

        @UserSessionScope
        @Provides
        @Named("jumpstart")
        public final IPerfTrace provideJumpstartPerfTracer(IAnalyticsService analyticsService) {
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            return IAnalyticsService.newPerfTrace$default(analyticsService, EventNames.TRACE_NAME_JUMPSTART_COMPLETED, EventNames.Categories.EVENT_CATEGORY_ESTIMATE, null, 4, null);
        }
    }
}
