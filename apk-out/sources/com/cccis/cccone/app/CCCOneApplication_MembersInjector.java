package com.cccis.cccone.app;

import android.content.res.AssetManager;
import com.cccis.cccone.app.startup.AppStartupUtil;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.appInstall.IApplicationInstallService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationService;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.userCredentials.UserCredentialService;
import com.cccis.cccone.views.repairMethods.RepairMethodsCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.core.android.tasks.IBackgroundTaskProcessorFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import com.cccis.framework.core.common.objectmodel.Tracer;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class CCCOneApplication_MembersInjector implements MembersInjector<CCCOneApplication> {
    private final Provider<IApplicationInstallService> appInstallServiceProvider;
    private final Provider<AppStartupUtil> appStartupUtilProvider;
    private final Provider<ApplicationMigrationService> applicationMigrationServiceProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<AuthenticationService> authenticationServiceProvider;
    private final Provider<IBackgroundTaskProcessorFactory> backgroundTaskProcessFactoryProvider;
    private final Provider<BackgroundTaskServiceConnection> backgroundTaskServiceConnectionProvider;
    private final Provider<BitmapCache> bitmapCacheProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<FileSystemCache<?>> fileSystemCacheProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<PasscodeService> passcodeServiceProvider;
    private final Provider<IBackgroundPushNotificationService> pushNotificationServiceProvider;
    private final Provider<RepairMethodsCache> repairMethodsCacheProvider;
    private final Provider<SecureBitmapCache> secureBitmapCacheProvider;
    private final Provider<SVGCache> svgCacheProvider;
    private final Provider<Tracer> tracerProvider;
    private final Provider<UserCredentialService> userCredentialServiceProvider;

    private CCCOneApplication_MembersInjector(Provider<AssetManager> provider, Provider<Bus> provider2, Provider<Tracer> provider3, Provider<BackgroundTaskServiceConnection> provider4, Provider<IBackgroundTaskProcessorFactory> provider5, Provider<PasscodeService> provider6, Provider<BitmapCache> provider7, Provider<SecureBitmapCache> provider8, Provider<SVGCache> provider9, Provider<AuthenticationService> provider10, Provider<AuthenticationResponseProvider> provider11, Provider<FileSystemCache<?>> provider12, Provider<ApplicationMigrationService> provider13, Provider<UserCredentialService> provider14, Provider<IApplicationInstallService> provider15, Provider<IBackgroundPushNotificationService> provider16, Provider<NetworkConnectivityService> provider17, Provider<AppStartupUtil> provider18, Provider<RepairMethodsCache> provider19) {
        this.assetManagerProvider = provider;
        this.eventBusProvider = provider2;
        this.tracerProvider = provider3;
        this.backgroundTaskServiceConnectionProvider = provider4;
        this.backgroundTaskProcessFactoryProvider = provider5;
        this.passcodeServiceProvider = provider6;
        this.bitmapCacheProvider = provider7;
        this.secureBitmapCacheProvider = provider8;
        this.svgCacheProvider = provider9;
        this.authenticationServiceProvider = provider10;
        this.authenticationResponseProvider = provider11;
        this.fileSystemCacheProvider = provider12;
        this.applicationMigrationServiceProvider = provider13;
        this.userCredentialServiceProvider = provider14;
        this.appInstallServiceProvider = provider15;
        this.pushNotificationServiceProvider = provider16;
        this.networkConnectivityServiceProvider = provider17;
        this.appStartupUtilProvider = provider18;
        this.repairMethodsCacheProvider = provider19;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CCCOneApplication cCCOneApplication) {
        injectAssetManager(cCCOneApplication, this.assetManagerProvider.get());
        injectEventBus(cCCOneApplication, this.eventBusProvider.get());
        injectTracer(cCCOneApplication, this.tracerProvider.get());
        injectBackgroundTaskServiceConnection(cCCOneApplication, this.backgroundTaskServiceConnectionProvider.get());
        injectBackgroundTaskProcessFactory(cCCOneApplication, this.backgroundTaskProcessFactoryProvider.get());
        injectPasscodeService(cCCOneApplication, this.passcodeServiceProvider.get());
        injectBitmapCache(cCCOneApplication, this.bitmapCacheProvider.get());
        injectSecureBitmapCache(cCCOneApplication, this.secureBitmapCacheProvider.get());
        injectSvgCache(cCCOneApplication, this.svgCacheProvider.get());
        injectAuthenticationService(cCCOneApplication, this.authenticationServiceProvider.get());
        injectAuthenticationResponseProvider(cCCOneApplication, this.authenticationResponseProvider.get());
        injectFileSystemCache(cCCOneApplication, this.fileSystemCacheProvider.get());
        injectApplicationMigrationService(cCCOneApplication, this.applicationMigrationServiceProvider.get());
        injectUserCredentialService(cCCOneApplication, this.userCredentialServiceProvider.get());
        injectAppInstallService(cCCOneApplication, this.appInstallServiceProvider.get());
        injectPushNotificationService(cCCOneApplication, this.pushNotificationServiceProvider.get());
        injectNetworkConnectivityService(cCCOneApplication, this.networkConnectivityServiceProvider.get());
        injectAppStartupUtil(cCCOneApplication, this.appStartupUtilProvider.get());
        injectRepairMethodsCache(cCCOneApplication, this.repairMethodsCacheProvider.get());
    }

    public static MembersInjector<CCCOneApplication> create(Provider<AssetManager> provider, Provider<Bus> provider2, Provider<Tracer> provider3, Provider<BackgroundTaskServiceConnection> provider4, Provider<IBackgroundTaskProcessorFactory> provider5, Provider<PasscodeService> provider6, Provider<BitmapCache> provider7, Provider<SecureBitmapCache> provider8, Provider<SVGCache> provider9, Provider<AuthenticationService> provider10, Provider<AuthenticationResponseProvider> provider11, Provider<FileSystemCache<?>> provider12, Provider<ApplicationMigrationService> provider13, Provider<UserCredentialService> provider14, Provider<IApplicationInstallService> provider15, Provider<IBackgroundPushNotificationService> provider16, Provider<NetworkConnectivityService> provider17, Provider<AppStartupUtil> provider18, Provider<RepairMethodsCache> provider19) {
        return new CCCOneApplication_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19);
    }

    public static void injectAssetManager(CCCOneApplication cCCOneApplication, AssetManager assetManager) {
        cCCOneApplication.assetManager = assetManager;
    }

    public static void injectEventBus(CCCOneApplication cCCOneApplication, Bus bus) {
        cCCOneApplication.eventBus = bus;
    }

    public static void injectTracer(CCCOneApplication cCCOneApplication, Tracer tracer) {
        cCCOneApplication.tracer = tracer;
    }

    public static void injectBackgroundTaskServiceConnection(CCCOneApplication cCCOneApplication, BackgroundTaskServiceConnection backgroundTaskServiceConnection) {
        cCCOneApplication.backgroundTaskServiceConnection = backgroundTaskServiceConnection;
    }

    public static void injectBackgroundTaskProcessFactory(CCCOneApplication cCCOneApplication, IBackgroundTaskProcessorFactory iBackgroundTaskProcessorFactory) {
        cCCOneApplication.backgroundTaskProcessFactory = iBackgroundTaskProcessorFactory;
    }

    public static void injectPasscodeService(CCCOneApplication cCCOneApplication, PasscodeService passcodeService) {
        cCCOneApplication.passcodeService = passcodeService;
    }

    public static void injectBitmapCache(CCCOneApplication cCCOneApplication, BitmapCache bitmapCache) {
        cCCOneApplication.bitmapCache = bitmapCache;
    }

    public static void injectSecureBitmapCache(CCCOneApplication cCCOneApplication, SecureBitmapCache secureBitmapCache) {
        cCCOneApplication.secureBitmapCache = secureBitmapCache;
    }

    public static void injectSvgCache(CCCOneApplication cCCOneApplication, SVGCache sVGCache) {
        cCCOneApplication.svgCache = sVGCache;
    }

    public static void injectAuthenticationService(CCCOneApplication cCCOneApplication, AuthenticationService authenticationService) {
        cCCOneApplication.authenticationService = authenticationService;
    }

    public static void injectAuthenticationResponseProvider(CCCOneApplication cCCOneApplication, AuthenticationResponseProvider authenticationResponseProvider) {
        cCCOneApplication.authenticationResponseProvider = authenticationResponseProvider;
    }

    public static void injectFileSystemCache(CCCOneApplication cCCOneApplication, FileSystemCache<?> fileSystemCache) {
        cCCOneApplication.fileSystemCache = fileSystemCache;
    }

    public static void injectApplicationMigrationService(CCCOneApplication cCCOneApplication, ApplicationMigrationService applicationMigrationService) {
        cCCOneApplication.applicationMigrationService = applicationMigrationService;
    }

    public static void injectUserCredentialService(CCCOneApplication cCCOneApplication, UserCredentialService userCredentialService) {
        cCCOneApplication.userCredentialService = userCredentialService;
    }

    public static void injectAppInstallService(CCCOneApplication cCCOneApplication, IApplicationInstallService iApplicationInstallService) {
        cCCOneApplication.appInstallService = iApplicationInstallService;
    }

    public static void injectPushNotificationService(CCCOneApplication cCCOneApplication, IBackgroundPushNotificationService iBackgroundPushNotificationService) {
        cCCOneApplication.pushNotificationService = iBackgroundPushNotificationService;
    }

    public static void injectNetworkConnectivityService(CCCOneApplication cCCOneApplication, NetworkConnectivityService networkConnectivityService) {
        cCCOneApplication.networkConnectivityService = networkConnectivityService;
    }

    public static void injectAppStartupUtil(CCCOneApplication cCCOneApplication, AppStartupUtil appStartupUtil) {
        cCCOneApplication.appStartupUtil = appStartupUtil;
    }

    public static void injectRepairMethodsCache(CCCOneApplication cCCOneApplication, RepairMethodsCache repairMethodsCache) {
        cCCOneApplication.repairMethodsCache = repairMethodsCache;
    }
}
