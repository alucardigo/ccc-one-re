package com.cccis.cccone.xrfmobile;

import com.cccis.cccone.rfmobilex.error.IErrorReportBackgroundTaskFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.crypto.ICryptoService;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.cccis.cccone.xrfmobile.core.io.IZipExtractor;
import com.cccis.cccone.xrfmobile.core.networking.INetworkConnectivityService;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.core.time.ISleepResistantTimeSource;
import com.cccis.cccone.xrfmobile.exceptions.IErrorTypeChecker;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService;
import com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppComponentFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0012\u0010*\u001a\u00020+X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0012\u0010.\u001a\u00020/X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0012\u00102\u001a\u000203X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0012\u00106\u001a\u000207X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0012\u0010:\u001a\u00020;X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020?X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006BÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/IAppComponentFactory;", "", "appSettingsService", "Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "getAppSettingsService", "()Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "crashlyticsService", "Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "getCrashlyticsService", "()Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "backgroundTaskService", "Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;", "getBackgroundTaskService", "()Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;", "errorReportBackgroundTaskFactory", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;", "getErrorReportBackgroundTaskFactory", "()Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;", "errorReportFactory", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "getErrorReportFactory", "()Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "fileSystemPaths", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "getFileSystemPaths", "()Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "errorTypeChecker", "Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "getErrorTypeChecker", "()Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "cccHttpInterceptorClient", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "getCccHttpInterceptorClient", "()Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "pendoService", "Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "getPendoService", "()Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "geoLocationService", "Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "getGeoLocationService", "()Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "networkConnectivityService", "Lcom/cccis/cccone/xrfmobile/core/networking/INetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/cccone/xrfmobile/core/networking/INetworkConnectivityService;", "zipExtractor", "Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "getZipExtractor", "()Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "cryptoService", "Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "getCryptoService", "()Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "keyVaultService", "Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "getKeyVaultService", "()Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "sleepResistantTimeSource", "Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "getSleepResistantTimeSource", "()Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "shared"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAppComponentFactory {
    IAnalyticsService getAnalyticsService();

    IApplicationSettingsService getAppSettingsService();

    IBackgroundTaskService getBackgroundTaskService();

    IHttpInterceptorClient getCccHttpInterceptorClient();

    ICrashlyticsService getCrashlyticsService();

    ICryptoService getCryptoService();

    IErrorReportBackgroundTaskFactory getErrorReportBackgroundTaskFactory();

    IErrorReportFactory<Object> getErrorReportFactory();

    IErrorTypeChecker getErrorTypeChecker();

    IFileSystemPaths getFileSystemPaths();

    IGeoLocationService getGeoLocationService();

    IKeyVaultService getKeyVaultService();

    INetworkConnectivityService getNetworkConnectivityService();

    IPendoService getPendoService();

    ISleepResistantTimeSource getSleepResistantTimeSource();

    IZipExtractor getZipExtractor();
}
