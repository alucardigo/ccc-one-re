package com.cccis.cccone.views.navigationHub.locations;

import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.services.location.LocationBasedDataBeginUpdateEvent;
import com.cccis.cccone.services.location.LocationBasedDataFailedUpdateEvent;
import com.cccis.cccone.services.location.LocationBasedDataUpdatedEvent;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.ui.android.BaseActivity;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationsViewController extends ActivityViewController<BaseActivity, LocationsView> implements LocationsButton.LocationsButtonDelegate, LocationsViewModel.LocationsLoadedListener {
    private final LocationsDelegate locationsDelegate;

    @Inject
    LocationsViewModel viewModel;

    public interface LocationsDelegate {
        void onDrawerLayoutClosed();

        void showNavigationItems();

        void toggleLocationSearch();
    }

    public LocationsViewController(BaseActivity baseActivity, LocationsView locationsView, LocationsDelegate locationsDelegate) {
        super(baseActivity, locationsView);
        this.locationsDelegate = locationsDelegate;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    public void run() {
        if (this.viewModel.locationsDidLoad()) {
            init();
        } else {
            this.viewModel.addListener(this);
        }
    }

    protected void init() {
        ((LocationsView) this.view).setLocation(this.viewModel.getCurrentLocation());
        LocationsButton locationsBtn = ((LocationsView) this.view).getLocationsBtn();
        if (this.viewModel.isLocationSearchingEnabled()) {
            locationsBtn.setDelegate(this);
            locationsBtn.showArrowButton();
        } else {
            locationsBtn.setDelegate(null);
            locationsBtn.hideArrowButton();
        }
    }

    @Subscribe
    public void onLocationUpdateBeginEvent(LocationBasedDataBeginUpdateEvent locationBasedDataBeginUpdateEvent) {
        ((LocationsView) this.view).getLocationsBtn().setLocationText(locationBasedDataBeginUpdateEvent.getRequest().getRepairFacility().name);
    }

    @Override // com.cccis.cccone.views.navigationHub.locations.LocationsButton.LocationsButtonDelegate
    public void onLocationsButtonClicked() {
        this.locationsDelegate.toggleLocationSearch();
    }

    @Subscribe
    public void onLocationBasedDataUpdated(LocationBasedDataUpdatedEvent locationBasedDataUpdatedEvent) {
        this.viewModel.cacheLocationUpdate(locationBasedDataUpdatedEvent.getRepairFacility());
    }

    @Subscribe
    public void onLocationChangedCompleted(final LocationChangedCompleted locationChangedCompleted) {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onLocationChangedCompleted$0(locationChangedCompleted);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLocationChangedCompleted$0(LocationChangedCompleted locationChangedCompleted) {
        ((LocationsView) this.view).getLocationsBtn().setLocationText(locationChangedCompleted.repairFacility.name);
        ((LocationsView) this.view).getLocationsBtn().setUiState(LocationsButton.LocationsButtonUiState.DOWN_ARROW);
        this.locationsDelegate.showNavigationItems();
    }

    @Subscribe
    public void onLocationBasedDataUpdateFailed(LocationBasedDataFailedUpdateEvent locationBasedDataFailedUpdateEvent) {
        ((LocationsView) this.view).setLocation(this.viewModel.getCurrentLocation());
    }

    @Override // com.cccis.cccone.views.navigationHub.locations.LocationsViewModel.LocationsLoadedListener
    public void onLocationsLoaded() {
        init();
    }

    public void onDrawerLayoutClosed() {
        ((LocationsView) this.view).getLocationsBtn().setUiState(LocationsButton.LocationsButtonUiState.DOWN_ARROW);
        this.locationsDelegate.showNavigationItems();
    }
}
