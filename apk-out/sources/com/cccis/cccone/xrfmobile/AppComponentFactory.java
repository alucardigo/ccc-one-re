package com.cccis.cccone.xrfmobile;

import android.content.Context;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.rfmobilex.error.ErrorReportFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportBackgroundTaskFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapterImpl;
import com.cccis.cccone.services.interceptor.InterceptorClient;
import com.cccis.cccone.xrfmobile.app.crypto.CryptoService;
import com.cccis.cccone.xrfmobile.app.error.ErrorTypeChecker;
import com.cccis.cccone.xrfmobile.app.io.FileSystemPaths;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.crypto.ICryptoService;
import com.cccis.cccone.xrfmobile.core.io.AndroidZipExtractor;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.cccis.cccone.xrfmobile.core.io.IZipExtractor;
import com.cccis.cccone.xrfmobile.core.networking.INetworkConnectivityService;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.core.time.ISleepResistantTimeSource;
import com.cccis.cccone.xrfmobile.exceptions.IErrorTypeChecker;
import com.cccis.cccone.xrfmobile.services.AnalyticsServiceWrapper;
import com.cccis.cccone.xrfmobile.services.ApplicationSettingsServiceWrapper;
import com.cccis.cccone.xrfmobile.services.BackgroundTaskServiceWrapper;
import com.cccis.cccone.xrfmobile.services.CrashlyticsService;
import com.cccis.cccone.xrfmobile.services.KeyVaultService;
import com.cccis.cccone.xrfmobile.services.NetworkConnectivityService;
import com.cccis.cccone.xrfmobile.services.PendoServiceWrapper;
import com.cccis.cccone.xrfmobile.services.backgroundTask.ErrorReportBackgroundTaskFactory;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService;
import com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper;
import com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.cccis.cccone.xrfmobile.services.time.SleepResistantTimeSourceWrapper;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppComponentFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u0010\n\u001a\u000201X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u000205X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0014\u00108\u001a\u000209X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020AX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020EX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020IX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006L"}, d2 = {"Lcom/cccis/cccone/xrfmobile/AppComponentFactory;", "Lcom/cccis/cccone/xrfmobile/IAppComponentFactory;", "context", "Landroid/content/Context;", "appSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "rfSharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "getAppSettingsService", "()Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "crashlyticsService", "Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "getCrashlyticsService", "()Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "backgroundTaskService", "Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;", "getBackgroundTaskService", "()Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;", "errorReportBackgroundTaskFactory", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;", "getErrorReportBackgroundTaskFactory", "()Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;", "errorReportFactory", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "", "getErrorReportFactory", "()Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "fileSystemPaths", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "getFileSystemPaths", "()Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "errorTypeChecker", "Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "getErrorTypeChecker", "()Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "cccHttpInterceptorClient", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "getCccHttpInterceptorClient", "()Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "getPendoService", "()Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "geoLocationService", "Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "getGeoLocationService", "()Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "networkConnectivityService", "Lcom/cccis/cccone/xrfmobile/core/networking/INetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/cccone/xrfmobile/core/networking/INetworkConnectivityService;", "zipExtractor", "Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "getZipExtractor", "()Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "cryptoService", "Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "getCryptoService", "()Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "keyVaultService", "Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "getKeyVaultService", "()Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "sleepResistantTimeSource", "Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "getSleepResistantTimeSource", "()Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppComponentFactory implements IAppComponentFactory {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final IApplicationSettingsService appSettingsService;
    private final IBackgroundTaskService backgroundTaskService;
    private final ICrashlyticsService crashlyticsService;
    private final ICryptoService cryptoService;
    private final IErrorReportBackgroundTaskFactory errorReportBackgroundTaskFactory;
    private final IErrorReportFactory<Object> errorReportFactory;
    private final IErrorTypeChecker errorTypeChecker;
    private final IFileSystemPaths fileSystemPaths;
    private final IGeoLocationService geoLocationService;
    private final IKeyVaultService keyVaultService;
    private final INetworkConnectivityService networkConnectivityService;
    private final IPendoService pendoService;
    private final IRFSharedPreferences rfSharedPreferences;
    private final ISleepResistantTimeSource sleepResistantTimeSource;
    private final IZipExtractor zipExtractor;

    public AppComponentFactory(Context context, ApplicationSettingsService appSettingsService, IRFSharedPreferences rfSharedPreferences, com.cccis.framework.core.common.analytics.IAnalyticsService analyticsService, IAndroidPendoService pendoService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appSettingsService, "appSettingsService");
        Intrinsics.checkNotNullParameter(rfSharedPreferences, "rfSharedPreferences");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        this.rfSharedPreferences = rfSharedPreferences;
        this.appSettingsService = new ApplicationSettingsServiceWrapper(appSettingsService);
        this.analyticsService = new AnalyticsServiceWrapper(analyticsService);
        FabricCrashlyticsAdapterImpl fabricCrashlyticsAdapterImpl = new FabricCrashlyticsAdapterImpl();
        fabricCrashlyticsAdapterImpl.initialize();
        this.crashlyticsService = new CrashlyticsService(fabricCrashlyticsAdapterImpl);
        this.backgroundTaskService = new BackgroundTaskServiceWrapper(context);
        this.errorReportBackgroundTaskFactory = new ErrorReportBackgroundTaskFactory();
        this.errorReportFactory = new ErrorReportFactory();
        this.fileSystemPaths = new FileSystemPaths(context);
        this.errorTypeChecker = new ErrorTypeChecker();
        this.pendoService = new PendoServiceWrapper(pendoService);
        this.geoLocationService = new GeoLocationServiceWrapper(context, rfSharedPreferences);
        this.networkConnectivityService = new NetworkConnectivityService(context);
        this.zipExtractor = new AndroidZipExtractor();
        this.cryptoService = new CryptoService();
        this.keyVaultService = new KeyVaultService(context);
        this.sleepResistantTimeSource = new SleepResistantTimeSourceWrapper();
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IApplicationSettingsService getAppSettingsService() {
        return this.appSettingsService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public ICrashlyticsService getCrashlyticsService() {
        return this.crashlyticsService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IBackgroundTaskService getBackgroundTaskService() {
        return this.backgroundTaskService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IErrorReportBackgroundTaskFactory getErrorReportBackgroundTaskFactory() {
        return this.errorReportBackgroundTaskFactory;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IErrorReportFactory<Object> getErrorReportFactory() {
        return this.errorReportFactory;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IFileSystemPaths getFileSystemPaths() {
        return this.fileSystemPaths;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IErrorTypeChecker getErrorTypeChecker() {
        return this.errorTypeChecker;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IHttpInterceptorClient getCccHttpInterceptorClient() {
        return new InterceptorClient(this.rfSharedPreferences.getHttpInterceptorConfig());
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IPendoService getPendoService() {
        return this.pendoService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IGeoLocationService getGeoLocationService() {
        return this.geoLocationService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public INetworkConnectivityService getNetworkConnectivityService() {
        return this.networkConnectivityService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IZipExtractor getZipExtractor() {
        return this.zipExtractor;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public ICryptoService getCryptoService() {
        return this.cryptoService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public IKeyVaultService getKeyVaultService() {
        return this.keyVaultService;
    }

    @Override // com.cccis.cccone.xrfmobile.IAppComponentFactory
    public ISleepResistantTimeSource getSleepResistantTimeSource() {
        return this.sleepResistantTimeSource;
    }
}
