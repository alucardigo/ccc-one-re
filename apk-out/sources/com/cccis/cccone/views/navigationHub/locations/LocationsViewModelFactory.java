package com.cccis.cccone.views.navigationHub.locations;

import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.services.location.ILocationBasedDataUpdateService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationsViewModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ5\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0014¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewModelFactory;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "locationBasedDataUpdateService", "Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;", "<init>", "(Landroidx/savedstate/SavedStateRegistryOwner;Lcom/cccis/cccone/app/IAppViewModelProvider;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "key", "", "modelClass", "Ljava/lang/Class;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationsViewModelFactory extends AbstractSavedStateViewModelFactory {
    public static final int $stable = 8;
    private final IAppViewModelProvider appViewModelProvider;
    private final ILocationBasedDataUpdateService locationBasedDataUpdateService;
    private final ReferenceDataService referenceDataService;
    private final UserSettingsService userSettingsService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationsViewModelFactory(SavedStateRegistryOwner savedStateRegistryOwner, IAppViewModelProvider appViewModelProvider, ReferenceDataService referenceDataService, UserSettingsService userSettingsService, ILocationBasedDataUpdateService locationBasedDataUpdateService) {
        super(savedStateRegistryOwner, null);
        Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "savedStateRegistryOwner");
        Intrinsics.checkNotNullParameter(appViewModelProvider, "appViewModelProvider");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(locationBasedDataUpdateService, "locationBasedDataUpdateService");
        this.appViewModelProvider = appViewModelProvider;
        this.referenceDataService = referenceDataService;
        this.userSettingsService = userSettingsService;
        this.locationBasedDataUpdateService = locationBasedDataUpdateService;
    }

    @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
    protected <T extends ViewModel> T create(String key, Class<T> modelClass, SavedStateHandle handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        return new LocationsViewModel(this.appViewModelProvider, this.referenceDataService, this.userSettingsService, this.locationBasedDataUpdateService, handle);
    }
}
