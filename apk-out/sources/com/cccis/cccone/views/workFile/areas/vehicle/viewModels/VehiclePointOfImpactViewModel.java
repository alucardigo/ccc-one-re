package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.areas.vehicle.VehicleCommonKt;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabels;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.PointOfImpactIndicator;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VehiclePointOfImpactViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u00101\u001a\u00020\u0004HÂ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\bHÂ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÂ\u0003J3\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u00106\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u001dHÖ\u0081\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u001e\u0010,\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006;"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "isEditable", "", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "poiLabels", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "<init>", "(Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;ZLcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;)V", "()Z", "isDuplicate", "primaryPoi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "secondaryPoi", "vehicleImageRes", "", "getVehicleImageRes", "()I", "primarySelection", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PoiSelection;", "getPrimarySelection", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PoiSelection;", "secondarySelection", "getSecondarySelection", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "unselectedPoiList", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "getUnselectedPoiList", "()Ljava/util/List;", "primaryDropdownState", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DropdownState;", "getPrimaryDropdownState", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DropdownState;", "hasPrimary", "secondaryDropdownState", "getSecondaryDropdownState", "isPrimaryClicked", "()Ljava/lang/Boolean;", "setPrimaryClicked", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehiclePointOfImpactViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    public static final int $stable = 8;
    private final boolean hasPrimary;
    private final boolean isDuplicate;
    private final boolean isEditable;
    private Boolean isPrimaryClicked;
    private final ClaimOfficePoiLabels poiLabels;
    private final DropdownState primaryDropdownState;
    private final PointOfImpact primaryPoi;
    private final PoiSelection primarySelection;
    private final ResourceResolver resources;
    private final DropdownState secondaryDropdownState;
    private final PointOfImpact secondaryPoi;
    private final PoiSelection secondarySelection;
    private final String title;
    private final List<PointOfImpactIndicator> unselectedPoiList;
    private final ImmutableVehicle vehicle;
    private final int vehicleImageRes;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final ResourceResolver getResources() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final ClaimOfficePoiLabels getPoiLabels() {
        return this.poiLabels;
    }

    public static /* synthetic */ VehiclePointOfImpactViewModel copy$default(VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel, ImmutableVehicle immutableVehicle, boolean z, ResourceResolver resourceResolver, ClaimOfficePoiLabels claimOfficePoiLabels, int i, Object obj) {
        if ((i & 1) != 0) {
            immutableVehicle = vehiclePointOfImpactViewModel.vehicle;
        }
        if ((i & 2) != 0) {
            z = vehiclePointOfImpactViewModel.isEditable;
        }
        if ((i & 4) != 0) {
            resourceResolver = vehiclePointOfImpactViewModel.resources;
        }
        if ((i & 8) != 0) {
            claimOfficePoiLabels = vehiclePointOfImpactViewModel.poiLabels;
        }
        return vehiclePointOfImpactViewModel.copy(immutableVehicle, z, resourceResolver, claimOfficePoiLabels);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final VehiclePointOfImpactViewModel copy(ImmutableVehicle vehicle, boolean isEditable, ResourceResolver resources, ClaimOfficePoiLabels poiLabels) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new VehiclePointOfImpactViewModel(vehicle, isEditable, resources, poiLabels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehiclePointOfImpactViewModel)) {
            return false;
        }
        VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel = (VehiclePointOfImpactViewModel) other;
        return Intrinsics.areEqual(this.vehicle, vehiclePointOfImpactViewModel.vehicle) && this.isEditable == vehiclePointOfImpactViewModel.isEditable && Intrinsics.areEqual(this.resources, vehiclePointOfImpactViewModel.resources) && Intrinsics.areEqual(this.poiLabels, vehiclePointOfImpactViewModel.poiLabels);
    }

    public int hashCode() {
        int iHashCode = ((((this.vehicle.hashCode() * 31) + Boolean.hashCode(this.isEditable)) * 31) + this.resources.hashCode()) * 31;
        ClaimOfficePoiLabels claimOfficePoiLabels = this.poiLabels;
        return iHashCode + (claimOfficePoiLabels == null ? 0 : claimOfficePoiLabels.hashCode());
    }

    public String toString() {
        return "VehiclePointOfImpactViewModel(vehicle=" + this.vehicle + ", isEditable=" + this.isEditable + ", resources=" + this.resources + ", poiLabels=" + this.poiLabels + ")";
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    public VehiclePointOfImpactViewModel(ImmutableVehicle vehicle, boolean z, ResourceResolver resources, ClaimOfficePoiLabels claimOfficePoiLabels) {
        PointOfImpact secondaryPointOfImpact;
        String string;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.vehicle = vehicle;
        this.isEditable = z;
        this.resources = resources;
        this.poiLabels = claimOfficePoiLabels;
        boolean z2 = (vehicle.getPrimaryPointOfImpact() != PointOfImpact.POI0) & (vehicle.getSecondaryPointOfImpact() != PointOfImpact.POI0);
        PointOfImpact primaryPointOfImpact = vehicle.getPrimaryPointOfImpact();
        boolean zEquals = z2 & (primaryPointOfImpact != null ? primaryPointOfImpact.equals(vehicle.getSecondaryPointOfImpact()) : false);
        this.isDuplicate = zEquals;
        PointOfImpact primaryPointOfImpact2 = vehicle.getPrimaryPointOfImpact();
        this.primaryPoi = primaryPointOfImpact2;
        if (primaryPointOfImpact2 == null) {
            secondaryPointOfImpact = null;
        } else if (((primaryPointOfImpact2 == PointOfImpact.POI0 || zEquals) ? null : primaryPointOfImpact2) != null) {
            secondaryPointOfImpact = vehicle.getSecondaryPointOfImpact();
        } else {
            secondaryPointOfImpact = null;
        }
        this.secondaryPoi = secondaryPointOfImpact;
        this.vehicleImageRes = VehicleCommonKt.poiImageResId(vehicle);
        PoiSelection selection = VehiclePointOfImpactViewModelKt.toSelection(primaryPointOfImpact2, R.color.darkOrange, claimOfficePoiLabels);
        this.primarySelection = selection;
        this.secondarySelection = VehiclePointOfImpactViewModelKt.toSelection(secondaryPointOfImpact, R.color.secondaryYellow, claimOfficePoiLabels);
        if (selection != null && (string = selection.getName()) != null) {
            string = StringsKt.isBlank(string) ? null : string;
            string = string == null ? resources.getString(R.string.vehiclePointOfImpact) : string;
        }
        this.title = string;
        PointOfImpactIndicator[] pointOfImpactIndicatorArr = VehiclePointOfImpactViewModelKt.viewPoiList;
        ArrayList arrayList = new ArrayList();
        for (PointOfImpactIndicator pointOfImpactIndicator : pointOfImpactIndicatorArr) {
            PoiSelection poiSelection = this.primarySelection;
            if (pointOfImpactIndicator != (poiSelection != null ? poiSelection.getIndicator() : null)) {
                PoiSelection poiSelection2 = this.secondarySelection;
                if (pointOfImpactIndicator != (poiSelection2 != null ? poiSelection2.getIndicator() : null)) {
                    arrayList.add(pointOfImpactIndicator);
                }
            }
        }
        this.unselectedPoiList = arrayList;
        DropdownState dropdownState = new DropdownState(this.primaryPoi, PointOfImpactOrdinal.Primary, this.isEditable, this.secondaryPoi, this.poiLabels);
        this.primaryDropdownState = dropdownState;
        PointOfImpact selectedPoi = dropdownState.getSelectedPoi();
        boolean z3 = (selectedPoi == null || selectedPoi == PointOfImpact.POI0) ? false : true;
        this.hasPrimary = z3;
        this.secondaryDropdownState = new DropdownState(this.secondaryPoi, PointOfImpactOrdinal.Secondary, z3 && this.isEditable, this.primaryPoi, this.poiLabels);
    }

    public /* synthetic */ VehiclePointOfImpactViewModel(ImmutableVehicle immutableVehicle, boolean z, ResourceResolver resourceResolver, ClaimOfficePoiLabels claimOfficePoiLabels, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(immutableVehicle, (i & 2) != 0 ? true : z, resourceResolver, (i & 8) != 0 ? null : claimOfficePoiLabels);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    public final int getVehicleImageRes() {
        return this.vehicleImageRes;
    }

    public final PoiSelection getPrimarySelection() {
        return this.primarySelection;
    }

    public final PoiSelection getSecondarySelection() {
        return this.secondarySelection;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    public final List<PointOfImpactIndicator> getUnselectedPoiList() {
        return this.unselectedPoiList;
    }

    public final DropdownState getPrimaryDropdownState() {
        return this.primaryDropdownState;
    }

    public final DropdownState getSecondaryDropdownState() {
        return this.secondaryDropdownState;
    }

    /* JADX INFO: renamed from: isPrimaryClicked, reason: from getter */
    public final Boolean getIsPrimaryClicked() {
        return this.isPrimaryClicked;
    }

    public final void setPrimaryClicked(Boolean bool) {
        this.isPrimaryClicked = bool;
    }
}
