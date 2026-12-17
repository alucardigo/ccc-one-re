package com.cccis.cccone.views;

import com.cccis.cccone.app.startup.AppStartupActivity;
import com.cccis.cccone.views.authentication.LoginActivity;
import com.cccis.cccone.views.authentication.sso.SSOViewModel;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.error.ErrorReportActivity;
import com.cccis.framework.core.android.base.ActivityScope;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.BaseActivity;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Subcomponent(modules = {ActivityCoreModule.class})
@ActivityScope
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0002\u0011\u0012J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000fH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/ActivityComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "vcComponentFactory", "Lcom/cccis/cccone/views/ViewControllerComponent$Factory;", "getVcComponentFactory", "()Lcom/cccis/cccone/views/ViewControllerComponent$Factory;", "ssoViewModel", "Lcom/cccis/cccone/views/authentication/sso/SSOViewModel;", "getSsoViewModel", "()Lcom/cccis/cccone/views/authentication/sso/SSOViewModel;", "inject", "", "act", "Lcom/cccis/cccone/views/authentication/LoginActivity;", "Lcom/cccis/cccone/app/startup/AppStartupActivity;", "Lcom/cccis/cccone/views/error/ErrorReportActivity;", "Factory", "Injector", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ActivityComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Injector, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ActivityComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/ActivityComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/ActivityComponent;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        ActivityComponent create(@BindsInstance BaseActivity activity);
    }

    SSOViewModel getSsoViewModel();

    ViewControllerComponent.Factory getVcComponentFactory();

    void inject(AppStartupActivity act);

    void inject(LoginActivity act);

    void inject(ErrorReportActivity act);

    /* JADX INFO: renamed from: com.cccis.cccone.views.ActivityComponent$Injector, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/ActivityComponent$Injector;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/ActivityComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, ActivityComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof ErrorReportActivity) {
                component.inject((ErrorReportActivity) instance);
                return;
            }
            if (instance instanceof AppStartupActivity) {
                component.inject((AppStartupActivity) instance);
            } else if (instance instanceof LoginActivity) {
                component.inject((LoginActivity) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
