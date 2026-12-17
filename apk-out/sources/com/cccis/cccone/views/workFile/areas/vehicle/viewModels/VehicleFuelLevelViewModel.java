package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBarDataBindingKt;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleFuelLevelViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleFuelLevelViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "isEditable", "", "<init>", "(Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;Lcom/cccis/framework/core/android/tools/ResourceResolver;Z)V", "getVehicle", "()Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "()Z", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "fuelLevel", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "getFuelLevel", "()Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleFuelLevelViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    public static final int $stable = 8;
    private final FuelLevelBar.FuelLevel fuelLevel;
    private final boolean isEditable;
    private final ResourceResolver resolver;
    private final String title;
    private final ImmutableVehicle vehicle;

    public static /* synthetic */ VehicleFuelLevelViewModel copy$default(VehicleFuelLevelViewModel vehicleFuelLevelViewModel, ImmutableVehicle immutableVehicle, ResourceResolver resourceResolver, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            immutableVehicle = vehicleFuelLevelViewModel.vehicle;
        }
        if ((i & 2) != 0) {
            resourceResolver = vehicleFuelLevelViewModel.resolver;
        }
        if ((i & 4) != 0) {
            z = vehicleFuelLevelViewModel.isEditable;
        }
        return vehicleFuelLevelViewModel.copy(immutableVehicle, resourceResolver, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final VehicleFuelLevelViewModel copy(ImmutableVehicle vehicle, ResourceResolver resolver, boolean isEditable) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        return new VehicleFuelLevelViewModel(vehicle, resolver, isEditable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleFuelLevelViewModel)) {
            return false;
        }
        VehicleFuelLevelViewModel vehicleFuelLevelViewModel = (VehicleFuelLevelViewModel) other;
        return Intrinsics.areEqual(this.vehicle, vehicleFuelLevelViewModel.vehicle) && Intrinsics.areEqual(this.resolver, vehicleFuelLevelViewModel.resolver) && this.isEditable == vehicleFuelLevelViewModel.isEditable;
    }

    public int hashCode() {
        return (((this.vehicle.hashCode() * 31) + this.resolver.hashCode()) * 31) + Boolean.hashCode(this.isEditable);
    }

    public String toString() {
        return "VehicleFuelLevelViewModel(vehicle=" + this.vehicle + ", resolver=" + this.resolver + ", isEditable=" + this.isEditable + ")";
    }

    public VehicleFuelLevelViewModel(ImmutableVehicle vehicle, ResourceResolver resolver, boolean z) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.vehicle = vehicle;
        this.resolver = resolver;
        this.isEditable = z;
        this.title = resolver.getString(R.string.titleCardVehicleFuelLevel);
        this.fuelLevel = FuelLevelBarDataBindingKt.toFuelLevel(vehicle.getFuelLevel());
    }

    public /* synthetic */ VehicleFuelLevelViewModel(ImmutableVehicle immutableVehicle, ResourceResolver resourceResolver, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(immutableVehicle, resourceResolver, (i & 4) != 0 ? true : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    public final FuelLevelBar.FuelLevel getFuelLevel() {
        return this.fuelLevel;
    }
}
