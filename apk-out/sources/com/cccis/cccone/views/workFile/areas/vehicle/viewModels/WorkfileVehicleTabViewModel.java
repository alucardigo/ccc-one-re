package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.databinding.SingleLiveEvent;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.businessLogic.PoiChangeResult;
import com.cccis.cccone.businessLogic.WorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.LicensePlateHelper;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.VehicleCondition;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.vinScan.VinScanUtil;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBarDataBindingKt;
import com.cccis.cccone.views.workFile.areas.photos.ViewEvent;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromVehicleTabPlaceholder;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModelKt;
import com.cccis.cccone.views.workFile.areas.vehicle.ColorInputSource;
import com.cccis.cccone.views.workFile.areas.vehicle.LaunchCamera;
import com.cccis.cccone.views.workFile.areas.vehicle.ShowColorSelect;
import com.cccis.cccone.views.workFile.areas.vehicle.ShowDatePicker;
import com.cccis.cccone.views.workFile.areas.vehicle.ShowPoiBottomSheet;
import com.cccis.cccone.views.workFile.areas.vehicle.ViewPhoto;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.ColorSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.DriveStatusSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.ExteriorPaintSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.ExteriorTrimSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.FuelGaugeSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.LicensePlateExpirationSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.LicensePlateInput;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.LicensePlateStateSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.OdometerInput;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.PointOfImpactSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.ProductionDateSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.analytics.VehicleConditionSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.events.DatePickerParams;
import com.cccis.cccone.views.workFile.models.VehicleDateField;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfileModelKt;
import com.cccis.cccone.views.workFile.models.WorkfileVehicleModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsViewModelKt;
import com.cccis.framework.core.android.objectModel.ChangeResult;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.core.common.objectmodel.IPersistable;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;
import org.threeten.bp.Month;
import org.threeten.bp.OffsetDateTime;

/* JADX INFO: compiled from: WorkfileVehicleTabViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001wB?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010-\u001a\u00020\u0005J\b\u0010.\u001a\u00020\u001bH\u0002J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u0006\u0010/\u001a\u000200J\u0006\u00103\u001a\u000200J\u0006\u00104\u001a\u000200J\u0018\u00105\u001a\u0002002\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020=H\u0002J\b\u0010?\u001a\u00020=H\u0002J\u0015\u0010@\u001a\u0002002\b\u0010A\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010BJ\u0006\u0010C\u001a\u000200J\u0006\u0010D\u001a\u000200J\u001e\u0010E\u001a\u0002002\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JJ\u000e\u0010K\u001a\u0002002\u0006\u0010L\u001a\u00020\u001bJ\u000e\u0010M\u001a\u0002002\u0006\u0010N\u001a\u00020OJ\u0010\u0010P\u001a\u0002002\b\u0010Q\u001a\u0004\u0018\u00010RJ\u000e\u0010S\u001a\u0002002\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u0002002\u0006\u0010W\u001a\u00020\u001bJ\u000e\u0010X\u001a\u0002002\u0006\u0010Y\u001a\u00020\u001bJ\b\u0010Z\u001a\u00020\u0003H\u0016J\b\u0010[\u001a\u00020\u0005H\u0016J\b\u0010\\\u001a\u000200H\u0016J\u000e\u0010]\u001a\u0002002\u0006\u0010^\u001a\u00020\u0000J\u000e\u0010_\u001a\u0002002\u0006\u0010`\u001a\u00020aJ\u0018\u0010b\u001a\u0002002\b\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010c\u001a\u00020dJ\u0010\u0010e\u001a\u0002002\b\u0010f\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010g\u001a\u0002002\u0006\u0010h\u001a\u00020iJ\t\u0010j\u001a\u00020\u0005HÂ\u0003J\t\u0010k\u001a\u00020\u0007HÂ\u0003J\t\u0010l\u001a\u00020\tHÂ\u0003J\t\u0010m\u001a\u00020\u000bHÂ\u0003J\t\u0010n\u001a\u00020\rHÂ\u0003J\t\u0010o\u001a\u00020\u000fHÂ\u0003J\t\u0010p\u001a\u00020\u0011HÂ\u0003JO\u0010q\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0014\u0010r\u001a\u00020\u00052\b\u0010s\u001a\u0004\u0018\u00010tHÖ\u0083\u0004J\n\u0010u\u001a\u00020UHÖ\u0081\u0004J\n\u0010v\u001a\u00020\u001bHÖ\u0081\u0004R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006x"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/framework/core/common/objectmodel/IPersistable;", "Lcom/cccis/cccone/domainobjects/Vehicle;", "isUserTechnician", "", "initialState", "Lcom/cccis/cccone/views/workFile/models/WorkfileVehicleModel;", "savedState", "Landroidx/lifecycle/SavedStateHandle;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "<init>", "(ZLcom/cccis/cccone/views/workFile/models/WorkfileVehicleModel;Landroidx/lifecycle/SavedStateHandle;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "getStandardVehicle", "()Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "setStandardVehicle", "(Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;)V", "originalJsonKey", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "events", "Lcom/cccis/cccone/views/workFile/areas/photos/ViewEvent;", "getEvents", "workFileID", "", "getWorkFileID", "()J", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;", "originalJson", "currentState", "getCurrentState", "()Lcom/cccis/cccone/views/workFile/models/WorkfileVehicleModel;", "isVinAllowedToAdd", "createOriginalJson", "refreshState", "", "workfileModel", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "onProductionDateClicked", "onLicenseExpirationDateClicked", "updateDate", "field", "Lcom/cccis/cccone/views/workFile/models/VehicleDateField;", "date", "Lorg/threeten/bp/LocalDate;", "createShowDatePickerEvent", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowDatePicker;", "action", "Lcom/cccis/cccone/views/workFile/events/DatePickerParams;", "pickLicenseExpirationDate", "pickProductionDate", "onOdometerChanged", "mileage", "(Ljava/lang/Long;)V", "onInteriorColorClicked", "onExteriorColorClicked", "onColorChanged", TypedValues.Custom.S_COLOR, "area", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;", "source", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "onLicenseNumberChanged", "licenseNumber", "onDriveStatusChanged", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "onVehicleConditionChanged", "condition", "Lcom/cccis/cccone/domainobjects/VehicleCondition;", "onFuelLevelChanged", "fuel", "", "onPaintCodeChanged", "paintCode", "onTrimCodeChanged", "trimCode", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "isDirty", "resetDirtyState", "copyDirtyState", "vehicleViewModel", "onPoiSelected", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "onChangePoi", "ordinal", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "onLicenseStateChanged", "stateCode", "onThumbnailClicked", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileVehicleTabViewModel extends ViewModel implements IPersistable<Vehicle> {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final IClientFeatureService clientFeatureService;
    private final LiveData<ViewEvent> events;
    private final WorkfileVehicleModel initialState;
    private final boolean isUserTechnician;
    private String originalJson;
    private final String originalJsonKey;
    private final SavedStateHandle savedState;
    private StandardVehicle standardVehicle;
    private final LiveData<WorkfileVehicleModel> state;
    private final WorkFile workfile;
    private final WorkfileBusinessLogic workfileBusinessLogic;
    private final IWorkfileRepository workfileRepository;

    /* JADX INFO: compiled from: WorkfileVehicleTabViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VehicleDateField.values().length];
            try {
                iArr[VehicleDateField.Production.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VehicleDateField.LicenseExpiration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VehicleColorArea.values().length];
            try {
                iArr2[VehicleColorArea.Exterior.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[VehicleColorArea.Interior.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final boolean getIsUserTechnician() {
        return this.isUserTechnician;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final WorkfileVehicleModel getInitialState() {
        return this.initialState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final SavedStateHandle getSavedState() {
        return this.savedState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final WorkFile getWorkfile() {
        return this.workfile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final IWorkfileRepository getWorkfileRepository() {
        return this.workfileRepository;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final IClientFeatureService getClientFeatureService() {
        return this.clientFeatureService;
    }

    public static /* synthetic */ WorkfileVehicleTabViewModel copy$default(WorkfileVehicleTabViewModel workfileVehicleTabViewModel, boolean z, WorkfileVehicleModel workfileVehicleModel, SavedStateHandle savedStateHandle, WorkFile workFile, IAnalyticsService iAnalyticsService, IWorkfileRepository iWorkfileRepository, IClientFeatureService iClientFeatureService, int i, Object obj) {
        if ((i & 1) != 0) {
            z = workfileVehicleTabViewModel.isUserTechnician;
        }
        if ((i & 2) != 0) {
            workfileVehicleModel = workfileVehicleTabViewModel.initialState;
        }
        if ((i & 4) != 0) {
            savedStateHandle = workfileVehicleTabViewModel.savedState;
        }
        if ((i & 8) != 0) {
            workFile = workfileVehicleTabViewModel.workfile;
        }
        if ((i & 16) != 0) {
            iAnalyticsService = workfileVehicleTabViewModel.analyticsService;
        }
        if ((i & 32) != 0) {
            iWorkfileRepository = workfileVehicleTabViewModel.workfileRepository;
        }
        if ((i & 64) != 0) {
            iClientFeatureService = workfileVehicleTabViewModel.clientFeatureService;
        }
        IWorkfileRepository iWorkfileRepository2 = iWorkfileRepository;
        IClientFeatureService iClientFeatureService2 = iClientFeatureService;
        IAnalyticsService iAnalyticsService2 = iAnalyticsService;
        SavedStateHandle savedStateHandle2 = savedStateHandle;
        return workfileVehicleTabViewModel.copy(z, workfileVehicleModel, savedStateHandle2, workFile, iAnalyticsService2, iWorkfileRepository2, iClientFeatureService2);
    }

    public final WorkfileVehicleTabViewModel copy(boolean isUserTechnician, WorkfileVehicleModel initialState, SavedStateHandle savedState, WorkFile workfile, IAnalyticsService analyticsService, IWorkfileRepository workfileRepository, IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        return new WorkfileVehicleTabViewModel(isUserTechnician, initialState, savedState, workfile, analyticsService, workfileRepository, clientFeatureService);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileVehicleTabViewModel)) {
            return false;
        }
        WorkfileVehicleTabViewModel workfileVehicleTabViewModel = (WorkfileVehicleTabViewModel) other;
        return this.isUserTechnician == workfileVehicleTabViewModel.isUserTechnician && Intrinsics.areEqual(this.initialState, workfileVehicleTabViewModel.initialState) && Intrinsics.areEqual(this.savedState, workfileVehicleTabViewModel.savedState) && Intrinsics.areEqual(this.workfile, workfileVehicleTabViewModel.workfile) && Intrinsics.areEqual(this.analyticsService, workfileVehicleTabViewModel.analyticsService) && Intrinsics.areEqual(this.workfileRepository, workfileVehicleTabViewModel.workfileRepository) && Intrinsics.areEqual(this.clientFeatureService, workfileVehicleTabViewModel.clientFeatureService);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isUserTechnician) * 31) + this.initialState.hashCode()) * 31) + this.savedState.hashCode()) * 31) + this.workfile.hashCode()) * 31) + this.analyticsService.hashCode()) * 31) + this.workfileRepository.hashCode()) * 31) + this.clientFeatureService.hashCode();
    }

    public String toString() {
        return "WorkfileVehicleTabViewModel(isUserTechnician=" + this.isUserTechnician + ", initialState=" + this.initialState + ", savedState=" + this.savedState + ", workfile=" + this.workfile + ", analyticsService=" + this.analyticsService + ", workfileRepository=" + this.workfileRepository + ", clientFeatureService=" + this.clientFeatureService + ")";
    }

    public WorkfileVehicleTabViewModel(boolean z, WorkfileVehicleModel initialState, SavedStateHandle savedState, WorkFile workfile, IAnalyticsService analyticsService, IWorkfileRepository workfileRepository, IClientFeatureService clientFeatureService) {
        Date date;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        this.isUserTechnician = z;
        this.initialState = initialState;
        this.savedState = savedState;
        this.workfile = workfile;
        this.analyticsService = analyticsService;
        this.workfileRepository = workfileRepository;
        this.clientFeatureService = clientFeatureService;
        this.originalJsonKey = "vehicle_original_json";
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.setValue(initialState);
        MediatorLiveData mediatorLiveData2 = mediatorLiveData;
        this.state = mediatorLiveData2;
        this.events = new SingleLiveEvent();
        WorkfileBusinessLogic workfileBusinessLogic = new WorkfileBusinessLogic(workfile, workfileRepository);
        this.workfileBusinessLogic = workfileBusinessLogic;
        Intrinsics.checkNotNull(mediatorLiveData2, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.cccis.cccone.views.workFile.models.WorkfileVehicleModel>");
        mediatorLiveData2.addSource(workfileBusinessLogic.getWorkfileState(), new WorkfileVehicleTabViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleTabViewModel._init_$lambda$0(this.f$0, (WorkFileModel) obj);
            }
        }));
        Vehicle vehicle = workfile.vehicleInfo;
        if (vehicle != null && (date = vehicle.licensePlateExpirationDate) != null) {
            workfile.vehicleInfo.licensePlateExpirationDate = DateTimeUtil.getDateWithoutTime(date);
        }
        String strCreateOriginalJson = createOriginalJson();
        this.originalJson = strCreateOriginalJson;
        savedState.set("vehicle_original_json", strCreateOriginalJson);
    }

    public final StandardVehicle getStandardVehicle() {
        return this.standardVehicle;
    }

    public final void setStandardVehicle(StandardVehicle standardVehicle) {
        this.standardVehicle = standardVehicle;
    }

    public final LiveData<WorkfileVehicleModel> getState() {
        return this.state;
    }

    public final LiveData<ViewEvent> getEvents() {
        return this.events;
    }

    public final long getWorkFileID() {
        Long id = this.workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        return id.longValue();
    }

    private final WorkfileVehicleModel getCurrentState() {
        WorkfileVehicleModel value = this.state.getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalStateException("Vehicle current state is null");
    }

    static final Unit _init_$lambda$0(WorkfileVehicleTabViewModel workfileVehicleTabViewModel, WorkFileModel workFileModel) {
        if (workFileModel != null) {
            workfileVehicleTabViewModel.refreshState();
        }
        return Unit.INSTANCE;
    }

    public final boolean isVinAllowedToAdd() {
        return VinScanUtil.INSTANCE.isVinScanAllowed(WorkfileModelKt.toWorkfile(getCurrentState().getWorkfileModel()), this.isUserTechnician, this.clientFeatureService);
    }

    private final String createOriginalJson() {
        if (this.savedState.contains(this.originalJsonKey)) {
            Object obj = this.savedState.get(this.originalJsonKey);
            Intrinsics.checkNotNull(obj);
            return (String) obj;
        }
        if (this.workfile.originalVehicleJson != null) {
            String str = this.workfile.originalVehicleJson;
            Intrinsics.checkNotNull(str);
            return str;
        }
        String strSerialize = new JsonSerializer().serialize(this.workfile.vehicleInfo);
        Intrinsics.checkNotNullExpressionValue(strSerialize, "serialize(...)");
        return strSerialize;
    }

    public final void refreshState(WorkFileModel workfileModel) {
        Intrinsics.checkNotNullParameter(workfileModel, "workfileModel");
        CameraThumbnailsViewModelKt.asMutable(this.state).setValue(new WorkfileVehicleModel(workfileModel, getCurrentState().getStates(), getCurrentState().getDefaultStateCode(), getCurrentState().isEditable(), getCurrentState().getResources(), getCurrentState().getClaimOfficeImpactPoints()));
    }

    public final void refreshState() {
        WorkFileModel value = this.workfileBusinessLogic.getWorkfileState().getValue();
        if (value != null) {
            refreshState(value);
        }
    }

    public final void onProductionDateClicked() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, createShowDatePickerEvent(pickProductionDate()));
    }

    public final void onLicenseExpirationDateClicked() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, createShowDatePickerEvent(pickLicenseExpirationDate()));
    }

    public final void updateDate(VehicleDateField field, LocalDate date) {
        Intrinsics.checkNotNullParameter(field, "field");
        LocalDate localDatePlusDays = date != null ? date.plusDays(2L) : null;
        Date date2 = localDatePlusDays != null ? DateExtensionsKt.toDate(localDatePlusDays) : null;
        OffsetDateTime utcOffsetDateTime = localDatePlusDays != null ? DateExtensionsKt.toUtcOffsetDateTime(localDatePlusDays) : null;
        int i = WhenMappings.$EnumSwitchMapping$0[field.ordinal()];
        if (i == 1) {
            Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
            if (vehicleCopy != null) {
                vehicleCopy.productionDate = utcOffsetDateTime != null ? DateExtensionsKt.toDate(utcOffsetDateTime) : null;
                IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
                this.analyticsService.mo11315track(ProductionDateSelection.INSTANCE);
                return;
            }
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Vehicle vehicleCopy2 = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy2 != null) {
            vehicleCopy2.licensePlateExpirationDate = date2;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy2, false, 2, null);
            this.analyticsService.mo11315track(LicensePlateExpirationSelection.INSTANCE);
        }
    }

    private final ShowDatePicker createShowDatePickerEvent(DatePickerParams action) {
        Month month;
        LocalDate localDateNow = LocalDate.now();
        LocalDate currentDate = action.getCurrentDate();
        int year = currentDate != null ? currentDate.getYear() : localDateNow.getYear();
        LocalDate currentDate2 = action.getCurrentDate();
        if (currentDate2 == null || (month = currentDate2.getMonth()) == null) {
            month = localDateNow.getMonth();
        }
        if (year > action.getMaxDate().getYear()) {
            month = localDateNow.getMonth();
            year = action.getMaxDate().getYear();
        }
        Intrinsics.checkNotNull(month);
        return new ShowDatePicker(action.getField(), DateExtensionsKt.toZeroIndexedMonth(month), year, DateExtensionsKt.toDate(action.getMinDate()).getTime(), DateExtensionsKt.toDate(action.getMaxDate()).getTime());
    }

    private final DatePickerParams pickLicenseExpirationDate() {
        Date date;
        Vehicle vehicleInfo = getCurrentState().getWorkfileModel().getVehicleInfo();
        return new DatePickerParams(VehicleDateField.LicenseExpiration, (vehicleInfo == null || (date = vehicleInfo.licensePlateExpirationDate) == null) ? null : DateExtensionsKt.toLocalDate(date), LicensePlateHelper.INSTANCE.getMinLicenseExpirationDate(), LicensePlateHelper.INSTANCE.getMaxLicenseExpirationDate());
    }

    private final DatePickerParams pickProductionDate() {
        Integer num;
        Date date;
        LocalDate element = LocalDate.now();
        Vehicle vehicleInfo = getCurrentState().getWorkfileModel().getVehicleInfo();
        LocalDate localDate = (vehicleInfo == null || (date = vehicleInfo.productionDate) == null) ? null : DateExtensionsKt.toLocalDate(date);
        LocalDate element2 = element.minusYears(2L);
        Vehicle vehicleInfo2 = getCurrentState().getWorkfileModel().getVehicleInfo();
        if (vehicleInfo2 != null && (num = vehicleInfo2.year) != null) {
            int iIntValue = num.intValue();
            element2 = DateExtensionsKt.firstDayOfYear(iIntValue - 2);
            element = DateExtensionsKt.dec31OfYear(iIntValue);
        }
        VehicleDateField vehicleDateField = VehicleDateField.Production;
        Intrinsics.checkNotNullExpressionValue(element2, "element");
        Intrinsics.checkNotNullExpressionValue(element, "element");
        return new DatePickerParams(vehicleDateField, localDate, element2, element);
    }

    public final void onOdometerChanged(Long mileage) {
        Long mileageIn = getCurrentState().getOdometer().getMileageIn();
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.mileageIn = mileage;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11320trackOnResult(new ChangeResult<>(mileageIn, mileage, null, 4, null), OdometerInput.INSTANCE);
        }
    }

    public final void onInteriorColorClicked() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, new ShowColorSelect(getCurrentState().getInterior().getInteriorColor(), VehicleColorArea.Interior));
    }

    public final void onExteriorColorClicked() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, new ShowColorSelect(getCurrentState().getExterior().getExteriorColor(), VehicleColorArea.Exterior));
    }

    public final void onColorChanged(String color, VehicleColorArea area, ColorInputSource source) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(source, "source");
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[area.ordinal()];
            if (i == 1) {
                vehicleCopy.exteriorColor = color;
                IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                vehicleCopy.interiorColor = color;
                IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            }
        }
        if (source != ColorInputSource.None) {
            this.analyticsService.mo11315track(new ColorSelection(source, area));
        }
    }

    public final void onLicenseNumberChanged(String licenseNumber) {
        Intrinsics.checkNotNullParameter(licenseNumber, "licenseNumber");
        String licenseNumber2 = getCurrentState().getLicense().getLicenseNumber();
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.licensePlateNumber = licenseNumber;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11320trackOnResult(new ChangeResult<>(licenseNumber2, licenseNumber, null, 4, null), LicensePlateInput.INSTANCE);
        }
    }

    public final void onDriveStatusChanged(DriveStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.isDrivable = Boolean.valueOf(status == DriveStatus.DRIVABLE);
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11315track(new DriveStatusSelection(status));
        }
    }

    public final void onVehicleConditionChanged(VehicleCondition condition) {
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.condition = condition;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11315track(new VehicleConditionSelection(VehicleConditionViewModelKt.toRating(condition)));
        }
    }

    public final void onFuelLevelChanged(int fuel) {
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.fuelLevel = Integer.valueOf(fuel);
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11315track(new FuelGaugeSelection(FuelLevelBarDataBindingKt.toFuelLevel(Integer.valueOf(fuel))));
        }
    }

    public final void onPaintCodeChanged(String paintCode) {
        Intrinsics.checkNotNullParameter(paintCode, "paintCode");
        String paintCode2 = getCurrentState().getExterior().getPaintCode();
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.paintCode = paintCode;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11320trackOnResult(new ChangeResult<>(paintCode2, paintCode, null, 4, null), ExteriorPaintSelection.INSTANCE);
        }
    }

    public final void onTrimCodeChanged(String trimCode) {
        Intrinsics.checkNotNullParameter(trimCode, "trimCode");
        String trimCode2 = getCurrentState().getExterior().getTrimCode();
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.trimCode = trimCode;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11320trackOnResult(new ChangeResult<>(trimCode2, trimCode, null, 4, null), ExteriorTrimSelection.INSTANCE);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public Vehicle save() {
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        return vehicleCopy == null ? new Vehicle() : vehicleCopy;
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public boolean isDirty() {
        return !Intrinsics.areEqual(new JsonSerializer().serialize(save()), this.originalJson);
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public void resetDirtyState() {
        String strSerialize = new JsonSerializer().serialize(getCurrentState().getWorkfileModel().getVehicleInfo());
        Intrinsics.checkNotNullExpressionValue(strSerialize, "serialize(...)");
        this.originalJson = strSerialize;
    }

    public final void copyDirtyState(WorkfileVehicleTabViewModel vehicleViewModel) {
        Intrinsics.checkNotNullParameter(vehicleViewModel, "vehicleViewModel");
        String str = vehicleViewModel.originalJson;
        this.originalJson = str;
        this.savedState.set(this.originalJsonKey, str);
    }

    public final void onPoiSelected(PointOfImpact poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        PoiChangeResult poi2 = this.workfileBusinessLogic.setPoi(poi);
        if (poi2 != null) {
            if (poi2.getOrdinal() != null) {
                this.analyticsService.mo11315track(new PointOfImpactSelection(poi2.getOrdinal()));
            } else {
                WorkfilePhotosTabViewModelKt.trigger(this.events, new ShowPoiBottomSheet(VehiclePointOfImpactViewModelKt.toIndicator(poi)));
            }
        }
    }

    public final void onChangePoi(PointOfImpact poi, PointOfImpactOrdinal ordinal) {
        Intrinsics.checkNotNullParameter(ordinal, "ordinal");
        if (this.workfileBusinessLogic.replacePoi(poi, ordinal) != null) {
            this.analyticsService.mo11315track(new PointOfImpactSelection(ordinal));
        }
    }

    public final void onLicenseStateChanged(String stateCode) {
        Vehicle vehicleCopy = WorkfileModelKt.copy(getCurrentState().getWorkfileModel().getVehicleInfo());
        if (vehicleCopy != null) {
            vehicleCopy.licensePlateStateCode = StringExtensionsKt.nullIfBlank(stateCode);
            IWorkfileBusinessLogic.updateVehicleInfo$default(this.workfileBusinessLogic, vehicleCopy, false, 2, null);
            this.analyticsService.mo11315track(LicensePlateStateSelection.INSTANCE);
        }
    }

    public final void onThumbnailClicked(ThumbnailViewModel thumbnail) {
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        boolean canCaptureNewPhoto = thumbnail.getCanCaptureNewPhoto();
        LiveData<ViewEvent> liveData = this.events;
        if (canCaptureNewPhoto) {
            WorkfilePhotosTabViewModelKt.trigger(liveData, new LaunchCamera(thumbnail));
            this.analyticsService.mo11316track(LaunchedFromVehicleTabPlaceholder.INSTANCE);
        } else {
            WorkfilePhotosTabViewModelKt.trigger(liveData, new ViewPhoto(thumbnail));
        }
    }

    /* JADX INFO: compiled from: WorkfileVehicleTabViewModel.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010(\u001a\u0002H)\"\b\b\u0000\u0010)*\u00020*2\u0006\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H)0.2\u0006\u0010/\u001a\u000200H\u0014¢\u0006\u0002\u00101R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00062"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel$Factory;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "states", "Lcom/cccis/framework/core/common/domainObjects/StatesList;", "isEditable", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "owner", "Landroidx/savedstate/SavedStateRegistryOwner;", "defaultArgs", "Landroid/os/Bundle;", "<init>", "(Lcom/cccis/framework/core/common/domainObjects/StatesList;ZLcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;Landroidx/savedstate/SavedStateRegistryOwner;Landroid/os/Bundle;)V", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClaimOfficeImpactPoints", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "create", "T", "Landroidx/lifecycle/ViewModel;", "key", "", "modelClass", "Ljava/lang/Class;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory extends AbstractSavedStateViewModelFactory {
        public static final int $stable = 8;
        private final IAnalyticsService analyticsService;
        private final AppViewModel appViewModel;
        private final ClaimOfficeImpactPointRepository claimOfficeImpactPoints;
        private final IClientFeatureService clientFeatureService;
        private final boolean isEditable;
        private final ResourceResolver resources;
        private final StatesList states;
        private final WorkFile workfile;
        private final IWorkfileRepository workfileRepository;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @Inject
        public Factory(StatesList states, boolean z, WorkFile workfile, ResourceResolver resources, AppViewModel appViewModel, IWorkfileRepository workfileRepository, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, ClaimOfficeImpactPointRepository claimOfficeImpactPoints, SavedStateRegistryOwner owner, Bundle bundle) {
            super(owner, bundle);
            Intrinsics.checkNotNullParameter(states, "states");
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(claimOfficeImpactPoints, "claimOfficeImpactPoints");
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.states = states;
            this.isEditable = z;
            this.workfile = workfile;
            this.resources = resources;
            this.appViewModel = appViewModel;
            this.workfileRepository = workfileRepository;
            this.analyticsService = analyticsService;
            this.clientFeatureService = clientFeatureService;
            this.claimOfficeImpactPoints = claimOfficeImpactPoints;
        }

        public /* synthetic */ Factory(StatesList statesList, boolean z, WorkFile workFile, ResourceResolver resourceResolver, AppViewModel appViewModel, IWorkfileRepository iWorkfileRepository, IAnalyticsService iAnalyticsService, IClientFeatureService iClientFeatureService, ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository, SavedStateRegistryOwner savedStateRegistryOwner, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(statesList, z, workFile, resourceResolver, appViewModel, iWorkfileRepository, iAnalyticsService, iClientFeatureService, claimOfficeImpactPointRepository, savedStateRegistryOwner, (i & 1024) != 0 ? null : bundle);
        }

        public final WorkFile getWorkfile() {
            return this.workfile;
        }

        public final ResourceResolver getResources() {
            return this.resources;
        }

        public final AppViewModel getAppViewModel() {
            return this.appViewModel;
        }

        public final IWorkfileRepository getWorkfileRepository() {
            return this.workfileRepository;
        }

        public final IAnalyticsService getAnalyticsService() {
            return this.analyticsService;
        }

        public final IClientFeatureService getClientFeatureService() {
            return this.clientFeatureService;
        }

        public final ClaimOfficeImpactPointRepository getClaimOfficeImpactPoints() {
            return this.claimOfficeImpactPoints;
        }

        @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
        protected <T extends ViewModel> T create(String key, Class<T> modelClass, SavedStateHandle handle) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(handle, "handle");
            return new WorkfileVehicleTabViewModel(this.appViewModel.isUserTechnician(), new WorkfileVehicleModel(WorkFileModel.INSTANCE.fromWorkfile(this.workfile), this.states.getList(), this.appViewModel.getDefaultLicenseStateCode(), this.isEditable, this.resources, this.claimOfficeImpactPoints), handle, this.workfile, this.analyticsService, this.workfileRepository, this.clientFeatureService);
        }
    }
}
