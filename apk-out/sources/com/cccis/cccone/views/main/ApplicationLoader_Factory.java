package com.cccis.cccone.views.main;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.accounts.ICoreLaborAccountsService;
import com.cccis.cccone.services.calendar.ICalendarService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.repairerSettings.ICoreRepairerSettingsService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ApplicationLoader_Factory implements Factory<ApplicationLoader> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BeamerFeedViewModel> beamerFeedViewModelProvider;
    private final Provider<ICalendarService> calendarServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<ICoreLaborAccountsService> coreLaborAccountsServiceProvider;
    private final Provider<ICoreRepairerSettingsService> coreRepairerSettingsServiceProvider;
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<IAndroidPendoService> pendoServiceProvider;
    private final Provider<PermissionUtil> permissionUtilProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;
    private final Provider<IRepairMethodsService> repairMethodsServiceProvider;
    private final Provider<IWorkfileSearchService> workfileSearchServiceProvider;

    private ApplicationLoader_Factory(Provider<Context> provider, Provider<AppViewModel> provider2, Provider<IAnalyticsService> provider3, Provider<IWorkfileSearchService> provider4, Provider<ReferenceDataService> provider5, Provider<ICalendarService> provider6, Provider<IRepairMethodsService> provider7, Provider<BeamerFeedViewModel> provider8, Provider<ICoreRepairerSettingsService> provider9, Provider<IEnvironmentSettingsService> provider10, Provider<ICoreLaborAccountsService> provider11, Provider<IAndroidPendoService> provider12, Provider<PermissionUtil> provider13) {
        this.contextProvider = provider;
        this.appViewModelProvider = provider2;
        this.analyticsServiceProvider = provider3;
        this.workfileSearchServiceProvider = provider4;
        this.referenceDataServiceProvider = provider5;
        this.calendarServiceProvider = provider6;
        this.repairMethodsServiceProvider = provider7;
        this.beamerFeedViewModelProvider = provider8;
        this.coreRepairerSettingsServiceProvider = provider9;
        this.environmentSettingsServiceProvider = provider10;
        this.coreLaborAccountsServiceProvider = provider11;
        this.pendoServiceProvider = provider12;
        this.permissionUtilProvider = provider13;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ApplicationLoader get() {
        return newInstance(this.contextProvider.get(), this.appViewModelProvider.get(), this.analyticsServiceProvider.get(), this.workfileSearchServiceProvider.get(), this.referenceDataServiceProvider.get(), this.calendarServiceProvider.get(), this.repairMethodsServiceProvider.get(), this.beamerFeedViewModelProvider.get(), this.coreRepairerSettingsServiceProvider.get(), this.environmentSettingsServiceProvider.get(), this.coreLaborAccountsServiceProvider.get(), this.pendoServiceProvider.get(), this.permissionUtilProvider.get());
    }

    public static ApplicationLoader_Factory create(Provider<Context> provider, Provider<AppViewModel> provider2, Provider<IAnalyticsService> provider3, Provider<IWorkfileSearchService> provider4, Provider<ReferenceDataService> provider5, Provider<ICalendarService> provider6, Provider<IRepairMethodsService> provider7, Provider<BeamerFeedViewModel> provider8, Provider<ICoreRepairerSettingsService> provider9, Provider<IEnvironmentSettingsService> provider10, Provider<ICoreLaborAccountsService> provider11, Provider<IAndroidPendoService> provider12, Provider<PermissionUtil> provider13) {
        return new ApplicationLoader_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public static ApplicationLoader newInstance(Context context, AppViewModel appViewModel, IAnalyticsService iAnalyticsService, IWorkfileSearchService iWorkfileSearchService, ReferenceDataService referenceDataService, ICalendarService iCalendarService, IRepairMethodsService iRepairMethodsService, BeamerFeedViewModel beamerFeedViewModel, ICoreRepairerSettingsService iCoreRepairerSettingsService, IEnvironmentSettingsService iEnvironmentSettingsService, ICoreLaborAccountsService iCoreLaborAccountsService, IAndroidPendoService iAndroidPendoService, PermissionUtil permissionUtil) {
        return new ApplicationLoader(context, appViewModel, iAnalyticsService, iWorkfileSearchService, referenceDataService, iCalendarService, iRepairMethodsService, beamerFeedViewModel, iCoreRepairerSettingsService, iEnvironmentSettingsService, iCoreLaborAccountsService, iAndroidPendoService, permissionUtil);
    }
}
