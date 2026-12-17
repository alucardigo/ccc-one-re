package com.cccis.cccone.views.navigationHub.navigation_items;

import com.cccis.cccone.permissions.PermissionUtil;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NavigationItemModelFactory_Factory implements Factory<NavigationItemModelFactory> {
    private final Provider<PermissionUtil> permissionUtilProvider;

    private NavigationItemModelFactory_Factory(Provider<PermissionUtil> provider) {
        this.permissionUtilProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigationItemModelFactory get() {
        return newInstance(this.permissionUtilProvider.get());
    }

    public static NavigationItemModelFactory_Factory create(Provider<PermissionUtil> provider) {
        return new NavigationItemModelFactory_Factory(provider);
    }

    public static NavigationItemModelFactory newInstance(PermissionUtil permissionUtil) {
        return new NavigationItemModelFactory(permissionUtil);
    }
}
