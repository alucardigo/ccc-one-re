package com.cccis.cccone.app.camera;

import com.cccis.framework.camera.CameraFragment_MembersInjector;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.camera.core.ICameraPermissionDelegate;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RFCameraFragment_MembersInjector implements MembersInjector<RFCameraFragment> {
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<ApplicationSettingsService> appSettingsProvider;
    private final Provider<CameraParameterCache> parameterCacheProvider;
    private final Provider<ICameraPermissionDelegate> permissionDelegateProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private RFCameraFragment_MembersInjector(Provider<CameraParameterCache> provider, Provider<ApplicationSettingsService> provider2, Provider<IPermissionManager> provider3, Provider<ICameraPermissionDelegate> provider4, Provider<ApplicationDialog> provider5) {
        this.parameterCacheProvider = provider;
        this.appSettingsProvider = provider2;
        this.permissionManagerProvider = provider3;
        this.permissionDelegateProvider = provider4;
        this.appDialogProvider = provider5;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(RFCameraFragment rFCameraFragment) {
        CameraFragment_MembersInjector.injectParameterCache(rFCameraFragment, this.parameterCacheProvider.get());
        CameraFragment_MembersInjector.injectAppSettings(rFCameraFragment, this.appSettingsProvider.get());
        CameraFragment_MembersInjector.injectPermissionManager(rFCameraFragment, this.permissionManagerProvider.get());
        CameraFragment_MembersInjector.injectPermissionDelegate(rFCameraFragment, this.permissionDelegateProvider.get());
        injectAppDialog(rFCameraFragment, this.appDialogProvider.get());
    }

    public static MembersInjector<RFCameraFragment> create(Provider<CameraParameterCache> provider, Provider<ApplicationSettingsService> provider2, Provider<IPermissionManager> provider3, Provider<ICameraPermissionDelegate> provider4, Provider<ApplicationDialog> provider5) {
        return new RFCameraFragment_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectAppDialog(RFCameraFragment rFCameraFragment, ApplicationDialog applicationDialog) {
        rFCameraFragment.appDialog = applicationDialog;
    }
}
