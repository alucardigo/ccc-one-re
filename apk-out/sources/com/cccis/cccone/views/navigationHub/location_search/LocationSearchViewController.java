package com.cccis.cccone.views.navigationHub.location_search;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.services.location.LocationBasedDataFailedUpdateEvent;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import com.cccis.framework.core.android.async.BackgroundThreadExecutor;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.core.common.ui.ItemSelectedListener;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.ListDataSource;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationSearchViewController extends ActivityViewController<BaseActivity, LocationSearchView> implements ItemSelectedListener<RepairFacilityViewModel>, LocationSearchViewModel.LocationsChangedDelegate {
    private static final String loadingLocationMessage = "Updating location data";
    private final LoadingViewController loadingViewController;
    private final String locationLoadErrorMessage;

    @Inject
    UserSettingsService userSettingsService;

    @Inject
    LocationSearchViewModel viewModel;

    public LocationSearchViewController(BaseActivity baseActivity, LocationSearchView locationSearchView) {
        super(baseActivity, locationSearchView);
        this.locationLoadErrorMessage = baseActivity.getResources().getString(R.string.unable_to_load_location_data);
        this.loadingViewController = LoadingViewController.INSTANCE.create(baseActivity, loadingLocationMessage);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.viewModel.setDelegate(this);
        addViewController(this.loadingViewController);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        loadLocations();
        if (this.viewModel.isSearchingEnabled()) {
            ((LocationSearchView) this.view).showSearchBox();
            ((LocationSearchView) this.view).getSearchBox().setDelegate(this.viewModel);
        } else {
            ((LocationSearchView) this.view).hideSearchBox();
        }
    }

    public void loadLocations() {
        refreshLocationsList();
        ArrayList<LocationSearchItemModel> arrayListCreateNavigationItemModels = LocationSearchItemModelFactory.createNavigationItemModels(this.viewModel.getRepairFacilities(), this.viewModel.getCurrentLocation());
        ((LocationSearchView) this.view).getLocationsList().setAdapter(new LocationSearchItemsAdapter(new LocationSearchDataSource(arrayListCreateNavigationItemModels, getContext()), this));
        if (!arrayListCreateNavigationItemModels.isEmpty()) {
            ((LocationSearchView) this.view).showResults();
        } else {
            ((LocationSearchView) this.view).showNoResults();
        }
    }

    protected void refreshLocationsList() {
        RecyclerView locationsList = ((LocationSearchView) this.view).getLocationsList();
        if (locationsList.getLayoutManager() == null) {
            locationsList.setLayoutManager(new LinearLayoutManager(this.context));
        }
        ((LocationSearchView) this.view).getLocationsList().invalidate();
        ((LocationSearchView) this.view).invalidate();
    }

    @Subscribe
    public void onLocationChangedCompleted(LocationChangedCompleted locationChangedCompleted) {
        ((LocationSearchView) this.view).postDelayed(new Runnable() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onLocationChangedCompleted$0();
            }
        }, 300L);
        final Integer num = locationChangedCompleted.oldLocationId;
        final Integer numValueOf = Integer.valueOf(locationChangedCompleted.repairFacility.id);
        BackgroundThreadExecutor.executeDelayed(new Runnable() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onLocationChangedCompleted$1(numValueOf, num);
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLocationChangedCompleted$0() {
        ((LocationSearchView) this.view).hideSearchBox();
        ((LocationSearchView) this.view).getSearchBox().clearSearchText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLocationChangedCompleted$1(Integer num, Integer num2) {
        if (num.equals(num2)) {
            return;
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_MENU, EventNames.EVENT_NAME_LOCATION_CHANGED, null);
    }

    @Subscribe
    public void onLocationBasedDataUpdateFailed(LocationBasedDataFailedUpdateEvent locationBasedDataFailedUpdateEvent) {
        loadLocations();
    }

    @Override // com.cccis.framework.core.common.ui.ItemSelectedListener
    public void onItemSelected(RepairFacilityViewModel repairFacilityViewModel) {
        try {
            ((LocationSearchView) this.view).getLocationsList().setItemAnimator(null);
            ((LocationSearchView) this.view).getLocationsList().clearAnimation();
            this.loadingViewController.show();
            LocationSearchViewModel locationSearchViewModel = this.viewModel;
            final LoadingViewController loadingViewController = this.loadingViewController;
            Objects.requireNonNull(loadingViewController);
            locationSearchViewModel.requestLocationUpdate(repairFacilityViewModel, new Action() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController$$ExternalSyntheticLambda2
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    loadingViewController.hide();
                }
            }, new Action1() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController$$ExternalSyntheticLambda3
                @Override // com.cccis.framework.core.common.objectmodel.Action1
                public final void invoke(Object obj) {
                    this.f$0.lambda$onItemSelected$3((Throwable) obj);
                }
            });
        } catch (Exception e) {
            Tracer.traceError(e, "Repair Facility Changed error", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onItemSelected$2(Throwable th) {
        this.appDialog.displayError(th, this.locationLoadErrorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onItemSelected$3(final Throwable th) {
        this.loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController$$ExternalSyntheticLambda4
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                this.f$0.lambda$onItemSelected$2(th);
            }
        });
    }

    @Override // com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewModel.LocationsChangedDelegate
    public void onLocationsChanged() {
        loadLocations();
    }

    public static final class LocationSearchDataSource extends ListDataSource<LocationSearchItemModel> {
        private final WeakReference<Context> contextRef;

        public LocationSearchDataSource(List<LocationSearchItemModel> list, Context context) {
            super(list);
            this.contextRef = new WeakReference<>(context);
            notifyDataSetChanged();
        }

        @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return view == null ? createItemView(i) : view;
        }

        public LocationSearchItemView createItemView(int i) {
            return configureItemView(new LocationSearchItemView(this.contextRef.get()), getItem(i));
        }

        public LocationSearchItemView configureItemView(LocationSearchItemView locationSearchItemView, LocationSearchItemModel locationSearchItemModel) {
            locationSearchItemView.setTextLabel(locationSearchItemModel.name);
            locationSearchItemView.setSelected(locationSearchItemModel.isSelected());
            if (locationSearchItemModel.isSelected()) {
                setSelectedItem(locationSearchItemModel);
            }
            return locationSearchItemView;
        }

        public Context getContext() {
            return this.contextRef.get();
        }

        @Override // com.cccis.framework.ui.android.ListDataSource
        public void setSelectedItem(LocationSearchItemModel locationSearchItemModel) {
            super.setSelectedItem(locationSearchItemModel);
            for (LocationSearchItemModel locationSearchItemModel2 : getItems()) {
                if (locationSearchItemModel2.repairFacility.getId() != locationSearchItemModel.repairFacility.getId()) {
                    locationSearchItemModel2.setSelected(false);
                }
            }
            locationSearchItemModel.setSelected(true);
        }
    }

    public static final class LocationsViewHolder extends RecyclerView.ViewHolder {
        private View view;

        public LocationsViewHolder(View view) {
            super(view);
            this.view = view;
        }

        public View getView() {
            return this.view;
        }

        public void setView(View view) {
            this.view = view;
        }
    }

    public static final class LocationSearchItemsAdapter extends RecyclerView.Adapter<LocationsViewHolder> {
        final WeakReference<Context> contextRef;
        final LocationSearchDataSource dataSource;
        final ItemSelectedListener<RepairFacilityViewModel> listener;

        public LocationSearchItemsAdapter(LocationSearchDataSource locationSearchDataSource, ItemSelectedListener<RepairFacilityViewModel> itemSelectedListener) {
            this.dataSource = locationSearchDataSource;
            this.contextRef = new WeakReference<>(locationSearchDataSource.getContext());
            this.listener = itemSelectedListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public LocationsViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new LocationsViewHolder(new LocationSearchItemView(this.contextRef.get()));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(LocationsViewHolder locationsViewHolder, int i) {
            final LocationSearchItemModel locationSearchItemModel = (LocationSearchItemModel) ContractUtils.requireNotNull(this.dataSource.getItem(i));
            final LocationSearchItemView locationSearchItemView = (LocationSearchItemView) locationsViewHolder.view;
            this.dataSource.configureItemView(locationSearchItemView, locationSearchItemModel);
            locationSearchItemView.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewController$LocationSearchItemsAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$onBindViewHolder$0(locationSearchItemView, locationSearchItemModel, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(LocationSearchItemView locationSearchItemView, LocationSearchItemModel locationSearchItemModel, View view) {
            if (locationSearchItemView.isCurrentlySelected()) {
                return;
            }
            this.dataSource.setSelectedItem(locationSearchItemModel);
            locationSearchItemView.setSelected(true);
            this.listener.onItemSelected(locationSearchItemModel.repairFacility);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.dataSource.getCount();
        }
    }
}
