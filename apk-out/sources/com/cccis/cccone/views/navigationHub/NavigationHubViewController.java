package com.cccis.cccone.views.navigationHub;

import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewController;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewController;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationHubViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B7\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u00108\u001a\u000209H\u0014J\b\u0010:\u001a\u00020;H\u0014J\b\u0010<\u001a\u00020;H\u0002J\u001a\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0014\u0010B\u001a\u0004\u0018\u00010A2\b\u0010C\u001a\u0004\u0018\u00010AH\u0016J\b\u0010D\u001a\u00020;H\u0002J\u0010\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020GH\u0002J\b\u0010H\u001a\u00020;H\u0016J\b\u0010I\u001a\u00020;H\u0016J\b\u0010J\u001a\u00020;H\u0016J\b\u0010K\u001a\u00020;H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u000203X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006L"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/navigationHub/NavigationHubView;", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewController$LocationsDelegate;", "act", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/navigationHub/NavigationHubView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/main/navigation/RootNavigator;)V", "viewModel", "Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "userProfileViewController", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewController;", "getUserProfileViewController", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewController;", "setUserProfileViewController", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewController;)V", "locationsViewController", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewController;", "getLocationsViewController", "()Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewController;", "setLocationsViewController", "(Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewController;)V", "locationSearchViewController", "Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchViewController;", "getLocationSearchViewController", "()Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchViewController;", "setLocationSearchViewController", "(Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchViewController;)V", "navigationItemsViewController", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewController;", "getNavigationItemsViewController", "()Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewController;", "setNavigationItemsViewController", "(Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewController;)V", "onPreExecute", "", "run", "", "createSubControllers", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "toggleView", "showView", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/cccone/views/navigationHub/NavigationHubView$NavigationHubUiState;", "toggleLocationSearch", "showNavigationItems", "onDrawerLayoutClosed", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationHubViewController extends ActivityViewController<BaseActivity, NavigationHubView> implements LocationsViewController.LocationsDelegate {
    public static final int $stable = 8;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public IClientFeatureService clientFeatureService;
    public LocationSearchViewController locationSearchViewController;
    public LocationsViewController locationsViewController;
    public NavigationItemsViewController navigationItemsViewController;
    private final RootNavigator rootNavigator;
    public UserProfileViewController userProfileViewController;

    @Inject
    public NavigationHubViewModel viewModel;

    /* JADX INFO: compiled from: NavigationHubViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationHubView.NavigationHubUiState.values().length];
            try {
                iArr[NavigationHubView.NavigationHubUiState.NAVIGATION_ITEMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationHubView.NavigationHubUiState.LOCATION_SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationHubViewController(BaseActivity act, NavigationHubView view, INavigationController navigator, ActivityViewController<?, ?> parent, RootNavigator rootNavigator) {
        super(act, view, navigator, parent);
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        this.rootNavigator = rootNavigator;
    }

    public final NavigationHubViewModel getViewModel() {
        NavigationHubViewModel navigationHubViewModel = this.viewModel;
        if (navigationHubViewModel != null) {
            return navigationHubViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(NavigationHubViewModel navigationHubViewModel) {
        Intrinsics.checkNotNullParameter(navigationHubViewModel, "<set-?>");
        this.viewModel = navigationHubViewModel;
    }

    public final AuthenticationResponseProvider getAuthenticationResponseProvider() {
        AuthenticationResponseProvider authenticationResponseProvider = this.authenticationResponseProvider;
        if (authenticationResponseProvider != null) {
            return authenticationResponseProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationResponseProvider");
        return null;
    }

    public final void setAuthenticationResponseProvider(AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "<set-?>");
        this.authenticationResponseProvider = authenticationResponseProvider;
    }

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
    }

    public final UserProfileViewController getUserProfileViewController() {
        UserProfileViewController userProfileViewController = this.userProfileViewController;
        if (userProfileViewController != null) {
            return userProfileViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userProfileViewController");
        return null;
    }

    public final void setUserProfileViewController(UserProfileViewController userProfileViewController) {
        Intrinsics.checkNotNullParameter(userProfileViewController, "<set-?>");
        this.userProfileViewController = userProfileViewController;
    }

    public final LocationsViewController getLocationsViewController() {
        LocationsViewController locationsViewController = this.locationsViewController;
        if (locationsViewController != null) {
            return locationsViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationsViewController");
        return null;
    }

    public final void setLocationsViewController(LocationsViewController locationsViewController) {
        Intrinsics.checkNotNullParameter(locationsViewController, "<set-?>");
        this.locationsViewController = locationsViewController;
    }

    public final LocationSearchViewController getLocationSearchViewController() {
        LocationSearchViewController locationSearchViewController = this.locationSearchViewController;
        if (locationSearchViewController != null) {
            return locationSearchViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationSearchViewController");
        return null;
    }

    public final void setLocationSearchViewController(LocationSearchViewController locationSearchViewController) {
        Intrinsics.checkNotNullParameter(locationSearchViewController, "<set-?>");
        this.locationSearchViewController = locationSearchViewController;
    }

    public final NavigationItemsViewController getNavigationItemsViewController() {
        NavigationItemsViewController navigationItemsViewController = this.navigationItemsViewController;
        if (navigationItemsViewController != null) {
            return navigationItemsViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationItemsViewController");
        return null;
    }

    public final void setNavigationItemsViewController(NavigationItemsViewController navigationItemsViewController) {
        Intrinsics.checkNotNullParameter(navigationItemsViewController, "<set-?>");
        this.navigationItemsViewController = navigationItemsViewController;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        if (!super.onPreExecute()) {
            return false;
        }
        createSubControllers();
        return true;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        getUserProfileViewController().execute(this.savedInstanceState);
        getLocationsViewController().execute(this.savedInstanceState);
        getLocationSearchViewController().execute(this.savedInstanceState);
        getNavigationItemsViewController().execute(this.savedInstanceState);
    }

    private final void createSubControllers() {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        UserProfileViewController userProfileViewController = new UserProfileViewController((BaseActivity) activity, ((NavigationHubView) this.view).getUserProfileView(), getNavigator());
        addViewController(userProfileViewController);
        setUserProfileViewController(userProfileViewController);
        LocationsViewController locationsViewController = new LocationsViewController((BaseActivity) this.activity, ((NavigationHubView) this.view).getLocationsView(), this);
        addViewController(locationsViewController);
        setLocationsViewController(locationsViewController);
        LocationSearchViewController locationSearchViewController = new LocationSearchViewController((BaseActivity) this.activity, ((NavigationHubView) this.view).getLocationSearchView());
        addViewController(locationSearchViewController);
        setLocationSearchViewController(locationSearchViewController);
        TActivity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        NavigationItemsViewController navigationItemsViewController = new NavigationItemsViewController((BaseActivity) activity2, ((NavigationHubView) this.view).getNavigationItemsView(), this.rootNavigator);
        addViewController(navigationItemsViewController);
        setNavigationItemsViewController(navigationItemsViewController);
        ((NavigationHubView) this.view).showNavigationItems();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof NavigationHubComponent) {
            NavigationHubComponent.INSTANCE.inject(instance, (NavigationHubComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            return ((AuthenticatedViewControllerComponent) parentComponent).getNavHubComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    private final void toggleView() {
        NavigationHubView.NavigationHubUiState uiState = ((NavigationHubView) this.view).getUiState();
        int i = uiState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[uiState.ordinal()];
        if (i == 1) {
            showView(NavigationHubView.NavigationHubUiState.LOCATION_SEARCH);
        } else {
            if (i != 2) {
                return;
            }
            showView(NavigationHubView.NavigationHubUiState.NAVIGATION_ITEMS);
        }
    }

    private final void showView(NavigationHubView.NavigationHubUiState state) {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            ((NavigationHubView) this.view).showNavigationItems();
            getNavigationItemsViewController().activate();
            getLocationSearchViewController().deactivate();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ((NavigationHubView) this.view).showLocationsSearch();
            getLocationSearchViewController().activate();
            getNavigationItemsViewController().deactivate();
        }
    }

    @Override // com.cccis.cccone.views.navigationHub.locations.LocationsViewController.LocationsDelegate
    public void toggleLocationSearch() {
        toggleView();
    }

    @Override // com.cccis.cccone.views.navigationHub.locations.LocationsViewController.LocationsDelegate
    public void showNavigationItems() {
        showView(NavigationHubView.NavigationHubUiState.NAVIGATION_ITEMS);
    }

    @Override // com.cccis.cccone.views.navigationHub.locations.LocationsViewController.LocationsDelegate
    public void onDrawerLayoutClosed() {
        getLocationsViewController().onDrawerLayoutClosed();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        if (this.viewModel != null) {
            getViewModel().dispose();
        }
        super.onDispose();
    }
}
