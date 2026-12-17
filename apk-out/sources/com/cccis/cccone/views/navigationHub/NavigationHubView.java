package com.cccis.cccone.views.navigationHub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.NavigationHubViewBinding;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchView;
import com.cccis.cccone.views.navigationHub.locations.LocationsView;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsView;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationHubView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001%B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/NavigationHubViewBinding;", "userProfileView", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileView;", "getUserProfileView", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileView;", "locationsView", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsView;", "getLocationsView", "()Lcom/cccis/cccone/views/navigationHub/locations/LocationsView;", "navigationItemsView", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsView;", "getNavigationItemsView", "()Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsView;", "locationSearchView", "Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchView;", "getLocationSearchView", "()Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchView;", "uiState", "Lcom/cccis/cccone/views/navigationHub/NavigationHubView$NavigationHubUiState;", "getUiState", "()Lcom/cccis/cccone/views/navigationHub/NavigationHubView$NavigationHubUiState;", "setUiState", "(Lcom/cccis/cccone/views/navigationHub/NavigationHubView$NavigationHubUiState;)V", "showLocationsSearch", "", "showNavigationItems", "NavigationHubUiState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationHubView extends FrameLayout {
    public static final int $stable = 8;
    private final NavigationHubViewBinding binding;
    private final LocationSearchView locationSearchView;
    private final LocationsView locationsView;
    private final NavigationItemsView navigationItemsView;
    private NavigationHubUiState uiState;
    private final UserProfileView userProfileView;

    /* JADX INFO: compiled from: NavigationHubView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubView$NavigationHubUiState;", "", "<init>", "(Ljava/lang/String;I)V", "LOCATION_SEARCH", "NAVIGATION_ITEMS", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NavigationHubUiState {
        LOCATION_SEARCH,
        NAVIGATION_ITEMS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<NavigationHubUiState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationHubView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationHubView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationHubView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        NavigationHubViewBinding navigationHubViewBindingInflate = NavigationHubViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(navigationHubViewBindingInflate, "inflate(...)");
        this.binding = navigationHubViewBindingInflate;
        UserProfileView userProfileView = navigationHubViewBindingInflate.userProfileView;
        Intrinsics.checkNotNullExpressionValue(userProfileView, "userProfileView");
        this.userProfileView = userProfileView;
        LocationsView locationsView = navigationHubViewBindingInflate.locationsView;
        Intrinsics.checkNotNullExpressionValue(locationsView, "locationsView");
        this.locationsView = locationsView;
        NavigationItemsView navigationItems = navigationHubViewBindingInflate.navigationItems;
        Intrinsics.checkNotNullExpressionValue(navigationItems, "navigationItems");
        this.navigationItemsView = navigationItems;
        LocationSearchView locationSearchView = navigationHubViewBindingInflate.locationSearchView;
        Intrinsics.checkNotNullExpressionValue(locationSearchView, "locationSearchView");
        this.locationSearchView = locationSearchView;
    }

    public /* synthetic */ NavigationHubView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final UserProfileView getUserProfileView() {
        return this.userProfileView;
    }

    public final LocationsView getLocationsView() {
        return this.locationsView;
    }

    public final NavigationItemsView getNavigationItemsView() {
        return this.navigationItemsView;
    }

    public final LocationSearchView getLocationSearchView() {
        return this.locationSearchView;
    }

    public final NavigationHubUiState getUiState() {
        return this.uiState;
    }

    public final void setUiState(NavigationHubUiState navigationHubUiState) {
        this.uiState = navigationHubUiState;
    }

    public final void showLocationsSearch() {
        this.navigationItemsView.setVisibility(8);
        this.locationSearchView.setVisibility(0);
        this.uiState = NavigationHubUiState.LOCATION_SEARCH;
    }

    public final void showNavigationItems() {
        this.navigationItemsView.setVisibility(0);
        this.locationSearchView.setVisibility(8);
        this.uiState = NavigationHubUiState.NAVIGATION_ITEMS;
    }
}
