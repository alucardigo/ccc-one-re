package com.cccis.cccone.views.workFile.areas.vehicleOption.pdf;

import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase_MembersInjector;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class VehicleEquipmentReportActivity_MembersInjector implements MembersInjector<VehicleEquipmentReportActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<FileSystemCache<?>> fileSystemCacheProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private VehicleEquipmentReportActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<FileSystemCache<?>> provider6) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workfileRepositoryProvider = provider5;
        this.fileSystemCacheProvider = provider6;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VehicleEquipmentReportActivity vehicleEquipmentReportActivity) {
        BaseActivity_MembersInjector.injectAppDialog(vehicleEquipmentReportActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(vehicleEquipmentReportActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(vehicleEquipmentReportActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(vehicleEquipmentReportActivity, this.analyticsServiceProvider.get());
        WorkfileActivityBase_MembersInjector.injectWorkfileRepository(vehicleEquipmentReportActivity, this.workfileRepositoryProvider.get());
        injectFileSystemCache(vehicleEquipmentReportActivity, this.fileSystemCacheProvider.get());
    }

    public static MembersInjector<VehicleEquipmentReportActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<FileSystemCache<?>> provider6) {
        return new VehicleEquipmentReportActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static void injectFileSystemCache(VehicleEquipmentReportActivity vehicleEquipmentReportActivity, FileSystemCache<?> fileSystemCache) {
        vehicleEquipmentReportActivity.fileSystemCache = fileSystemCache;
    }
}
