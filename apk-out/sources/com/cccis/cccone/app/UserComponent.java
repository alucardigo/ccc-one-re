package com.cccis.cccone.app;

import com.cccis.cccone.app.startup.AuthenticatedAppStartupController;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: UserComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Subcomponent(modules = {AuthenticatedAppModule.class})
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u001aR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/UserComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "activityComponentFactory", "Lcom/cccis/cccone/views/AuthenticatedActivityComponent$Factory;", "getActivityComponentFactory", "()Lcom/cccis/cccone/views/AuthenticatedActivityComponent$Factory;", "authenticatedAppStartupViewController", "Lcom/cccis/cccone/app/startup/AuthenticatedAppStartupController;", "getAuthenticatedAppStartupViewController", "()Lcom/cccis/cccone/app/startup/AuthenticatedAppStartupController;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "authenticatedAppComponentFactory", "Lcom/cccis/cccone/xrfmobile/common/IAuthenticatedAppComponentFactory;", "getAuthenticatedAppComponentFactory", "()Lcom/cccis/cccone/xrfmobile/common/IAuthenticatedAppComponentFactory;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "getPermissionUtil", "()Lcom/cccis/cccone/permissions/PermissionUtil;", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UserComponent extends IDaggerComponent {

    /* JADX INFO: compiled from: UserComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/UserComponent$Factory;", "", "create", "Lcom/cccis/cccone/app/UserComponent;", "userId", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        UserComponent create(@BindsInstance long userId);
    }

    AuthenticatedActivityComponent.Factory getActivityComponentFactory();

    IAuthenticatedAppComponentFactory getAuthenticatedAppComponentFactory();

    AuthenticatedAppStartupController getAuthenticatedAppStartupViewController();

    PermissionUtil getPermissionUtil();

    UserSettingsService getUserSettingsService();

    IWorkfileSearchService getWorkfileSearchService();
}
