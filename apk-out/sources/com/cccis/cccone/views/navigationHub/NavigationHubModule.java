package com.cccis.cccone.views.navigationHub;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.services.location.ILocationBasedDataUpdateService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.navigationHub.location_search.LocationSearchViewModel;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewModel;
import com.cccis.cccone.views.navigationHub.locations.LocationsViewModelFactory;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemModelFactory;
import com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewModel;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationHubModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface NavigationHubModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: NavigationHubModule.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J2\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubModule$Companion;", "", "<init>", "()V", "provideLocationsViewModel", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewModel;", "context", "Landroid/content/Context;", "factory", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewModelFactory;", "provideLocationsViewModelFactory", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "locationBasedDataUpdateService", "Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;", "provideLocationSearchViewModel", "Lcom/cccis/cccone/views/navigationHub/location_search/LocationSearchViewModel;", "locationsViewModel", "provideNavigationItemsViewModel", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "itemsFactory", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModelFactory;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Provides
        @ViewScope
        public final LocationsViewModel provideLocationsViewModel(@ForActivity Context context, LocationsViewModelFactory factory) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return (LocationsViewModel) new ViewModelProvider((ViewModelStoreOwner) context, factory).get(LocationsViewModel.class);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Provides
        @ViewScope
        public final LocationsViewModelFactory provideLocationsViewModelFactory(@ForActivity Context context, IAppViewModelProvider appViewModelProvider, ReferenceDataService referenceDataService, UserSettingsService userSettingsService, ILocationBasedDataUpdateService locationBasedDataUpdateService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appViewModelProvider, "appViewModelProvider");
            Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(locationBasedDataUpdateService, "locationBasedDataUpdateService");
            return new LocationsViewModelFactory((SavedStateRegistryOwner) context, appViewModelProvider, referenceDataService, userSettingsService, locationBasedDataUpdateService);
        }

        @Provides
        @ViewScope
        public final LocationSearchViewModel provideLocationSearchViewModel(LocationsViewModel locationsViewModel) {
            Intrinsics.checkNotNullParameter(locationsViewModel, "locationsViewModel");
            return new LocationSearchViewModel(locationsViewModel);
        }

        @Provides
        @ViewScope
        public final NavigationItemsViewModel provideNavigationItemsViewModel(IAnalyticsService analyticsService, NavigationItemModelFactory itemsFactory) {
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(itemsFactory, "itemsFactory");
            return new NavigationItemsViewModel(analyticsService, itemsFactory);
        }
    }
}
