package com.cccis.cccone.views.navigationHub;

import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.myAccount.MyAccountViewController;
import com.cccis.cccone.views.myPay.dashboard.MyPayDashboardViewController;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewController;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfilePhotoCaptureController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewController;
import com.cccis.cccone.views.parts.invoicing.InvoicesViewController;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationHubComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Subcomponent(modules = {NavigationHubModule.class})
@ViewScope
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0002\u0010\u0011J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\rH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000fH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "vc", "Lcom/cccis/cccone/views/navigationHub/NavigationHubViewController;", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewController;", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewController;", "Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchViewController;", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewController;", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfilePhotoCaptureController;", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "Lcom/cccis/cccone/views/myAccount/MyAccountViewController;", "Lcom/cccis/cccone/views/myPay/dashboard/MyPayDashboardViewController;", "Lcom/cccis/cccone/views/parts/invoicing/InvoicesViewController;", "Factory", "Graph", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigationHubComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Graph, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: NavigationHubComponent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/navigationHub/NavigationHubComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        NavigationHubComponent create();
    }

    void inject(PhotoCaptureController vc);

    void inject(MyAccountViewController vc);

    void inject(MyPayDashboardViewController vc);

    void inject(NavigationHubViewController vc);

    void inject(LocationSearchViewController vc);

    void inject(LocationsViewController vc);

    void inject(NavigationItemsViewController vc);

    void inject(UserProfilePhotoCaptureController vc);

    void inject(UserProfileViewController vc);

    void inject(InvoicesViewController vc);

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.NavigationHubComponent$Graph, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavigationHubComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubComponent$Graph;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/navigationHub/NavigationHubComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, NavigationHubComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof NavigationHubViewController) {
                component.inject((NavigationHubViewController) instance);
                return;
            }
            if (instance instanceof UserProfileViewController) {
                component.inject((UserProfileViewController) instance);
                return;
            }
            if (instance instanceof LocationsViewController) {
                component.inject((LocationsViewController) instance);
                return;
            }
            if (instance instanceof LocationSearchViewController) {
                component.inject((LocationSearchViewController) instance);
                return;
            }
            if (instance instanceof NavigationItemsViewController) {
                component.inject((NavigationItemsViewController) instance);
                return;
            }
            if (instance instanceof UserProfilePhotoCaptureController) {
                component.inject((UserProfilePhotoCaptureController) instance);
                return;
            }
            if (instance instanceof PhotoCaptureController) {
                component.inject((PhotoCaptureController) instance);
                return;
            }
            if (instance instanceof MyAccountViewController) {
                component.inject((MyAccountViewController) instance);
                return;
            }
            if (instance instanceof MyPayDashboardViewController) {
                component.inject((MyPayDashboardViewController) instance);
            } else if (instance instanceof InvoicesViewController) {
                component.inject((InvoicesViewController) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
