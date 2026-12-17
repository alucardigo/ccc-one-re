package com.cccis.cccone.views;

import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.IPermissionService;
import com.cccis.framework.core.android.security.PermissionManagerDelegate;
import com.cccis.framework.ui.android.BaseActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityCoreModule_Companion_ProvidePermissionManagerFactory implements Factory<IPermissionManager> {
    private final Provider<BaseActivity> activityProvider;
    private final Provider<PermissionManagerDelegate> delegateProvider;
    private final Provider<IPermissionService> serviceProvider;

    private ActivityCoreModule_Companion_ProvidePermissionManagerFactory(Provider<BaseActivity> provider, Provider<PermissionManagerDelegate> provider2, Provider<IPermissionService> provider3) {
        this.activityProvider = provider;
        this.delegateProvider = provider2;
        this.serviceProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IPermissionManager get() {
        return providePermissionManager(this.activityProvider.get(), this.delegateProvider.get(), this.serviceProvider.get());
    }

    public static ActivityCoreModule_Companion_ProvidePermissionManagerFactory create(Provider<BaseActivity> provider, Provider<PermissionManagerDelegate> provider2, Provider<IPermissionService> provider3) {
        return new ActivityCoreModule_Companion_ProvidePermissionManagerFactory(provider, provider2, provider3);
    }

    public static IPermissionManager providePermissionManager(BaseActivity baseActivity, PermissionManagerDelegate permissionManagerDelegate, IPermissionService iPermissionService) {
        return (IPermissionManager) Preconditions.checkNotNullFromProvides(ActivityCoreModule.INSTANCE.providePermissionManager(baseActivity, permissionManagerDelegate, iPermissionService));
    }
}
