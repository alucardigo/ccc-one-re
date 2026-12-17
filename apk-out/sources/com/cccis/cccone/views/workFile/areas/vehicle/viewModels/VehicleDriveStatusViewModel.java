package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import androidx.databinding.Bindable;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.ktor.http.LinkHeader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: VehicleDriveStatusViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016J\b\u0010#\u001a\u00020\u0006H\u0007J\b\u0010$\u001a\u00020\u0006H\u0007J\u0006\u0010%\u001a\u00020\u0018J\u0006\u0010&\u001a\u00020\u0018J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J'\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010+\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleDriveStatusViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "isEditable", "", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;ZLcom/cccis/framework/core/android/tools/ResourceResolver;)V", "getVehicle", "()Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "()Z", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "listenerRef", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatusListener;", "setListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<set-?>", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "driveStatus", "getDriveStatus", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "setDriveStatus", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;)V", "driveStatus$delegate", "Lkotlin/properties/ReadWriteProperty;", "isDrivable", "isNotDrivable", "setDrivable", "setNotDrivable", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleDriveStatusViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(VehicleDriveStatusViewModel.class, "driveStatus", "getDriveStatus()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", 0)};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: driveStatus$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty driveStatus;
    private final boolean isEditable;
    private WeakReference<DriveStatusListener> listenerRef;
    private final ResourceResolver resolver;
    private final String title;
    private final ImmutableVehicle vehicle;

    public static /* synthetic */ VehicleDriveStatusViewModel copy$default(VehicleDriveStatusViewModel vehicleDriveStatusViewModel, ImmutableVehicle immutableVehicle, boolean z, ResourceResolver resourceResolver, int i, Object obj) {
        if ((i & 1) != 0) {
            immutableVehicle = vehicleDriveStatusViewModel.vehicle;
        }
        if ((i & 2) != 0) {
            z = vehicleDriveStatusViewModel.isEditable;
        }
        if ((i & 4) != 0) {
            resourceResolver = vehicleDriveStatusViewModel.resolver;
        }
        return vehicleDriveStatusViewModel.copy(immutableVehicle, z, resourceResolver);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    public final VehicleDriveStatusViewModel copy(ImmutableVehicle vehicle, boolean isEditable, ResourceResolver resolver) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        return new VehicleDriveStatusViewModel(vehicle, isEditable, resolver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleDriveStatusViewModel)) {
            return false;
        }
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel = (VehicleDriveStatusViewModel) other;
        return Intrinsics.areEqual(this.vehicle, vehicleDriveStatusViewModel.vehicle) && this.isEditable == vehicleDriveStatusViewModel.isEditable && Intrinsics.areEqual(this.resolver, vehicleDriveStatusViewModel.resolver);
    }

    public int hashCode() {
        return (((this.vehicle.hashCode() * 31) + Boolean.hashCode(this.isEditable)) * 31) + this.resolver.hashCode();
    }

    public String toString() {
        return "VehicleDriveStatusViewModel(vehicle=" + this.vehicle + ", isEditable=" + this.isEditable + ", resolver=" + this.resolver + ")";
    }

    public VehicleDriveStatusViewModel(ImmutableVehicle vehicle, boolean z, ResourceResolver resolver) {
        final DriveStatus driveStatus;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.vehicle = vehicle;
        this.isEditable = z;
        this.resolver = resolver;
        this.title = resolver.getString(R.string.titleCardVehicleDriveStatus);
        Delegates delegates = Delegates.INSTANCE;
        Boolean boolIsDrivable = vehicle.isDrivable();
        if (Intrinsics.areEqual((Object) boolIsDrivable, (Object) true)) {
            driveStatus = DriveStatus.DRIVABLE;
        } else if (Intrinsics.areEqual((Object) boolIsDrivable, (Object) false)) {
            driveStatus = DriveStatus.NOT_DRIVABLE;
        } else {
            if (boolIsDrivable != null) {
                throw new NoWhenBranchMatchedException();
            }
            driveStatus = DriveStatus.UNSET;
        }
        this.driveStatus = new ObservableProperty<DriveStatus>(driveStatus) { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, DriveStatus oldValue, DriveStatus newValue) {
                DriveStatusListener driveStatusListener;
                Intrinsics.checkNotNullParameter(property, "property");
                DriveStatus driveStatus2 = newValue;
                DriveStatus driveStatus3 = oldValue;
                this.notifyPropertyChanged(12);
                this.notifyPropertyChanged(26);
                WeakReference weakReference = this.listenerRef;
                if (weakReference == null || (driveStatusListener = (DriveStatusListener) weakReference.get()) == null || driveStatus3 == driveStatus2 || driveStatus2 == DriveStatus.UNSET) {
                    return;
                }
                driveStatusListener.onDriveStatusChanged(this.getDriveStatus());
            }
        };
    }

    public /* synthetic */ VehicleDriveStatusViewModel(ImmutableVehicle immutableVehicle, boolean z, ResourceResolver resourceResolver, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(immutableVehicle, (i & 2) != 0 ? true : z, resourceResolver);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    public final void setListener(DriveStatusListener listener) {
        this.listenerRef = new WeakReference<>(listener);
    }

    public final DriveStatus getDriveStatus() {
        return (DriveStatus) this.driveStatus.getValue(this, $$delegatedProperties[0]);
    }

    public final void setDriveStatus(DriveStatus driveStatus) {
        Intrinsics.checkNotNullParameter(driveStatus, "<set-?>");
        this.driveStatus.setValue(this, $$delegatedProperties[0], driveStatus);
    }

    @Bindable
    public final boolean isDrivable() {
        return getDriveStatus() == DriveStatus.DRIVABLE;
    }

    @Bindable
    public final boolean isNotDrivable() {
        return getDriveStatus() == DriveStatus.NOT_DRIVABLE;
    }

    public final void setDrivable() {
        setDriveStatus(DriveStatus.DRIVABLE);
    }

    public final void setNotDrivable() {
        setDriveStatus(DriveStatus.NOT_DRIVABLE);
    }
}
