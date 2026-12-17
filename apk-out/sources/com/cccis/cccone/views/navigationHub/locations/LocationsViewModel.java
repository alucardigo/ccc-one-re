package com.cccis.cccone.views.navigationHub.locations;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.app.OnAppViewModelChangedListener;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.services.location.ILocationBasedDataUpdateService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: LocationsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u0003:\u000278B/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0002J\u0006\u0010\u0015\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0014J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aJ&\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020.2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010100J\u000e\u00102\u001a\u00020\u00182\u0006\u0010,\u001a\u000203J\b\u00104\u001a\u00020\u001eH\u0002J\u0010\u00105\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u00106\u001a\u00020\u0018H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010&\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(¨\u00069"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/app/OnAppViewModelChangedListener;", "Lorg/koin/core/component/KoinComponent;", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "locationBasedDataUpdateService", "Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/app/IAppViewModelProvider;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;Landroidx/lifecycle/SavedStateHandle;)V", "locations", "", "Lcom/cccis/cccone/views/navigationHub/RepairFacilityViewModel;", "listeners", "Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewModel$LocationsLoadedListener;", "locationsDidLoad", "Ljava/util/concurrent/atomic/AtomicBoolean;", "saveLocationsToSavedState", "", "repairFacilities", "", "getRepairFacilitiesFromSavedState", "loadLocations", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "setupLocations", "", "addListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "isLocationSearchingEnabled", "()Z", "getLocations", "currentLocation", "getCurrentLocation", "()Lcom/cccis/cccone/views/navigationHub/RepairFacilityViewModel;", "currentLocationFromSavedState", "getCurrentLocationFromSavedState", "requestLocationUpdate", FirebaseAnalytics.Param.LOCATION, "onLocationUpdateSuccess", "Lcom/cccis/framework/core/common/objectmodel/Action;", "onLocationUpdateFailed", "Lcom/cccis/framework/core/common/objectmodel/Action1;", "", "cacheLocationUpdate", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "requireAppViewModel", "onAppViewModelChanged", "onCleared", "LocationsLoadedListener", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationsViewModel extends ViewModel implements OnAppViewModelChangedListener, KoinComponent {
    private static final String REPAIR_FACILITIES_SAVE_STATE_KEY = "REPAIR_FACILITIES";
    private static final String SELECTED_REPAIR_FACILITY_ID_SAVE_STATE_KEY = "SELECTED_REPAIR_FACILITY_ID";
    private final IAppViewModelProvider appViewModelProvider;
    private final List<LocationsLoadedListener> listeners;
    private final ILocationBasedDataUpdateService locationBasedDataUpdateService;
    private final List<RepairFacilityViewModel> locations;
    private final AtomicBoolean locationsDidLoad;
    private final ReferenceDataService referenceDataService;
    private final SavedStateHandle savedStateHandle;
    private final UserSettingsService userSettingsService;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: LocationsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/locations/LocationsViewModel$LocationsLoadedListener;", "", "onLocationsLoaded", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface LocationsLoadedListener {
        void onLocationsLoaded();
    }

    public LocationsViewModel(IAppViewModelProvider appViewModelProvider, ReferenceDataService referenceDataService, UserSettingsService userSettingsService, ILocationBasedDataUpdateService locationBasedDataUpdateService, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(appViewModelProvider, "appViewModelProvider");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(locationBasedDataUpdateService, "locationBasedDataUpdateService");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.appViewModelProvider = appViewModelProvider;
        this.referenceDataService = referenceDataService;
        this.userSettingsService = userSettingsService;
        this.locationBasedDataUpdateService = locationBasedDataUpdateService;
        this.savedStateHandle = savedStateHandle;
        this.locations = new ArrayList();
        this.listeners = new ArrayList();
        this.locationsDidLoad = new AtomicBoolean(false);
        if (!savedStateHandle.contains(REPAIR_FACILITIES_SAVE_STATE_KEY)) {
            AppViewModel appViewModel = appViewModelProvider.getAppViewModel();
            if (appViewModel != null) {
                loadLocations(appViewModel);
                return;
            } else {
                appViewModelProvider.addAppViewModelChangedListener(this);
                return;
            }
        }
        setupLocations(getRepairFacilitiesFromSavedState(savedStateHandle));
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    private final void saveLocationsToSavedState(List<? extends RepairFacilityViewModel> repairFacilities) {
        this.savedStateHandle.set(REPAIR_FACILITIES_SAVE_STATE_KEY, new JsonSerializer().serialize(repairFacilities));
    }

    private final List<RepairFacilityViewModel> getRepairFacilitiesFromSavedState(SavedStateHandle savedStateHandle) {
        Object objDeserialize = new JsonSerializer().deserialize((String) savedStateHandle.get(REPAIR_FACILITIES_SAVE_STATE_KEY), new TypeToken<ArrayList<RepairFacilityViewModel>>() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$getRepairFacilitiesFromSavedState$listType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
        return (List) objDeserialize;
    }

    private final void loadLocations(AppViewModel appViewModel) {
        this.savedStateHandle.set(SELECTED_REPAIR_FACILITY_ID_SAVE_STATE_KEY, Integer.valueOf(appViewModel.requireSelectedRepairFacility().id));
        if (this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_FACILITIES, true).isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(appViewModel, null), 3, null);
            return;
        }
        List<RepairFacilityViewModel> repairFacilities = appViewModel.getRepairFacilities();
        Intrinsics.checkNotNullExpressionValue(repairFacilities, "getRepairFacilities(...)");
        setupLocations(repairFacilities);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$loadLocations$1, reason: invalid class name */
    /* JADX INFO: compiled from: LocationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$loadLocations$1", f = "LocationsViewModel.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, nl = {86}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppViewModel $appViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AppViewModel appViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$appViewModel = appViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationsViewModel.this.new AnonymousClass1(this.$appViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (LocationsViewModel.this.referenceDataService.getAllReferenceDataAsync(this.$appViewModel.getRepairer().id, this.$appViewModel.requireSelectedRepairFacility().id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LocationsViewModel locationsViewModel = LocationsViewModel.this;
                List<RepairFacilityViewModel> repairFacilities = this.$appViewModel.getRepairFacilities();
                Intrinsics.checkNotNullExpressionValue(repairFacilities, "getRepairFacilities(...)");
                locationsViewModel.setupLocations(repairFacilities);
            } catch (Exception e) {
                Tracer.traceError(e, "no repair facilities reference data available", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupLocations(List<? extends RepairFacilityViewModel> repairFacilities) {
        this.locations.clear();
        this.locations.addAll(repairFacilities);
        List<RepairFacilityViewModel> list = this.locations;
        final Function2 function2 = new Function2() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(LocationsViewModel.setupLocations$lambda$0((RepairFacilityViewModel) obj, (RepairFacilityViewModel) obj2));
            }
        };
        CollectionsKt.sortWith(list, new Comparator() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Number) function2.invoke(obj, obj2)).intValue();
            }
        });
        saveLocationsToSavedState(repairFacilities);
        this.locationsDidLoad.set(true);
        Iterator<LocationsLoadedListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onLocationsLoaded();
        }
    }

    static final int setupLocations$lambda$0(RepairFacilityViewModel lhs, RepairFacilityViewModel rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        String str = lhs.name;
        String name = rhs.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return str.compareTo(name);
    }

    public final boolean locationsDidLoad() {
        return this.locationsDidLoad.get();
    }

    public final void addListener(LocationsLoadedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.listeners) {
            if (this.locationsDidLoad.get()) {
                listener.onLocationsLoaded();
                Unit unit = Unit.INSTANCE;
            } else {
                Boolean.valueOf(this.listeners.add(listener));
            }
        }
    }

    public final boolean isLocationSearchingEnabled() {
        return this.locations.size() > 1;
    }

    public final List<RepairFacilityViewModel> getLocations() {
        return this.locations;
    }

    public final RepairFacilityViewModel getCurrentLocation() {
        if (this.savedStateHandle.contains(SELECTED_REPAIR_FACILITY_ID_SAVE_STATE_KEY) && this.savedStateHandle.contains(REPAIR_FACILITIES_SAVE_STATE_KEY)) {
            return getCurrentLocationFromSavedState();
        }
        Object objRequireNotNull = ContractUtils.requireNotNull(requireAppViewModel().getSelectedRepairFacilityViewModel(), "SelectedRepairFacility is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        return (RepairFacilityViewModel) objRequireNotNull;
    }

    private final RepairFacilityViewModel getCurrentLocationFromSavedState() {
        final Integer num = (Integer) this.savedStateHandle.get(SELECTED_REPAIR_FACILITY_ID_SAVE_STATE_KEY);
        Object objFirst = CollectionUtil.first(getRepairFacilitiesFromSavedState(this.savedStateHandle), new Predicate() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return LocationsViewModel._get_currentLocationFromSavedState_$lambda$0(num, (RepairFacilityViewModel) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        return (RepairFacilityViewModel) objFirst;
    }

    static final boolean _get_currentLocationFromSavedState_$lambda$0(Integer num, RepairFacilityViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return num != null && item.getId() == num.intValue();
    }

    public final void requestLocationUpdate(RepairFacilityViewModel location, final Action onLocationUpdateSuccess, final Action1<Throwable> onLocationUpdateFailed) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(onLocationUpdateSuccess, "onLocationUpdateSuccess");
        Intrinsics.checkNotNullParameter(onLocationUpdateFailed, "onLocationUpdateFailed");
        RepairFacility selectedRepairFacility = requireAppViewModel().getSelectedRepairFacility();
        Integer numValueOf = selectedRepairFacility != null ? Integer.valueOf(selectedRepairFacility.id) : null;
        ILocationBasedDataUpdateService iLocationBasedDataUpdateService = this.locationBasedDataUpdateService;
        RepairFacility repairFacility = location.toRepairFacility();
        Intrinsics.checkNotNullExpressionValue(repairFacility, "toRepairFacility(...)");
        iLocationBasedDataUpdateService.requestLocationUpdate(repairFacility, numValueOf, new Function0() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocationsViewModel.requestLocationUpdate$lambda$0(onLocationUpdateSuccess);
            }
        }, new Function1() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocationsViewModel.requestLocationUpdate$lambda$1(onLocationUpdateFailed, (Throwable) obj);
            }
        });
    }

    static final Unit requestLocationUpdate$lambda$0(Action action) {
        action.invoke();
        return Unit.INSTANCE;
    }

    static final Unit requestLocationUpdate$lambda$1(Action1 action1, Throwable th) {
        action1.invoke(th);
        return Unit.INSTANCE;
    }

    public final void cacheLocationUpdate(RepairFacility location) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(location, "location");
        LocationsViewModel locationsViewModel = this;
        if (locationsViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) locationsViewModel).getScope();
        } else {
            rootScope = locationsViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        ((SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null)).updateSelectedLocation(location.id, location.stateCode);
        requireAppViewModel().updatedSelectedLocation(location.id, location.stateCode);
        this.savedStateHandle.set(SELECTED_REPAIR_FACILITY_ID_SAVE_STATE_KEY, Integer.valueOf(location.id));
        this.userSettingsService.setSetting(SettingKeys.User.SelectedRepairFacilityID, Integer.valueOf(location.id));
        this.userSettingsService.setSetting(SettingKeys.User.SelectedRepairFacilityStateCode, location.stateCode);
    }

    private final AppViewModel requireAppViewModel() {
        Object objRequireNotNull = ContractUtils.requireNotNull(this.appViewModelProvider.getAppViewModel(), "AppViewModel is null in Locations-VM");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        return (AppViewModel) objRequireNotNull;
    }

    @Override // com.cccis.cccone.app.OnAppViewModelChangedListener
    public void onAppViewModelChanged(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        if (locationsDidLoad()) {
            return;
        }
        loadLocations(appViewModel);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.appViewModelProvider.removeAppViewModelChangedListener(this);
    }
}
