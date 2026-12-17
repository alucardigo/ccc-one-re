package com.cccis.cccone.views.workFile.events;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileUpdates.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/workFile/events/VehicleChanged;", "", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "addVinSource", "Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "vinAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "buildSheetApplied", "", "<init>", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Z)V", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "getStandardVehicle", "()Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "getAddVinSource", "()Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "getVinAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getBuildSheetApplied", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleChanged {
    public static final int $stable = 8;
    private final AddVinToWorkfileSource addVinSource;
    private final boolean buildSheetApplied;
    private final StandardVehicle standardVehicle;
    private final Vehicle vehicle;
    private final WorkFileAttachment vinAttachment;

    public static /* synthetic */ VehicleChanged copy$default(VehicleChanged vehicleChanged, Vehicle vehicle, StandardVehicle standardVehicle, AddVinToWorkfileSource addVinToWorkfileSource, WorkFileAttachment workFileAttachment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicle = vehicleChanged.vehicle;
        }
        if ((i & 2) != 0) {
            standardVehicle = vehicleChanged.standardVehicle;
        }
        if ((i & 4) != 0) {
            addVinToWorkfileSource = vehicleChanged.addVinSource;
        }
        if ((i & 8) != 0) {
            workFileAttachment = vehicleChanged.vinAttachment;
        }
        if ((i & 16) != 0) {
            z = vehicleChanged.buildSheetApplied;
        }
        boolean z2 = z;
        AddVinToWorkfileSource addVinToWorkfileSource2 = addVinToWorkfileSource;
        return vehicleChanged.copy(vehicle, standardVehicle, addVinToWorkfileSource2, workFileAttachment, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StandardVehicle getStandardVehicle() {
        return this.standardVehicle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AddVinToWorkfileSource getAddVinSource() {
        return this.addVinSource;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WorkFileAttachment getVinAttachment() {
        return this.vinAttachment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBuildSheetApplied() {
        return this.buildSheetApplied;
    }

    public final VehicleChanged copy(Vehicle vehicle, StandardVehicle standardVehicle, AddVinToWorkfileSource addVinSource, WorkFileAttachment vinAttachment, boolean buildSheetApplied) {
        return new VehicleChanged(vehicle, standardVehicle, addVinSource, vinAttachment, buildSheetApplied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleChanged)) {
            return false;
        }
        VehicleChanged vehicleChanged = (VehicleChanged) other;
        return Intrinsics.areEqual(this.vehicle, vehicleChanged.vehicle) && Intrinsics.areEqual(this.standardVehicle, vehicleChanged.standardVehicle) && this.addVinSource == vehicleChanged.addVinSource && Intrinsics.areEqual(this.vinAttachment, vehicleChanged.vinAttachment) && this.buildSheetApplied == vehicleChanged.buildSheetApplied;
    }

    public int hashCode() {
        Vehicle vehicle = this.vehicle;
        int iHashCode = (vehicle == null ? 0 : vehicle.hashCode()) * 31;
        StandardVehicle standardVehicle = this.standardVehicle;
        int iHashCode2 = (iHashCode + (standardVehicle == null ? 0 : standardVehicle.hashCode())) * 31;
        AddVinToWorkfileSource addVinToWorkfileSource = this.addVinSource;
        int iHashCode3 = (iHashCode2 + (addVinToWorkfileSource == null ? 0 : addVinToWorkfileSource.hashCode())) * 31;
        WorkFileAttachment workFileAttachment = this.vinAttachment;
        return ((iHashCode3 + (workFileAttachment != null ? workFileAttachment.hashCode() : 0)) * 31) + Boolean.hashCode(this.buildSheetApplied);
    }

    public String toString() {
        return "VehicleChanged(vehicle=" + this.vehicle + ", standardVehicle=" + this.standardVehicle + ", addVinSource=" + this.addVinSource + ", vinAttachment=" + this.vinAttachment + ", buildSheetApplied=" + this.buildSheetApplied + ")";
    }

    public VehicleChanged(Vehicle vehicle, StandardVehicle standardVehicle, AddVinToWorkfileSource addVinToWorkfileSource, WorkFileAttachment workFileAttachment, boolean z) {
        this.vehicle = vehicle;
        this.standardVehicle = standardVehicle;
        this.addVinSource = addVinToWorkfileSource;
        this.vinAttachment = workFileAttachment;
        this.buildSheetApplied = z;
    }

    public /* synthetic */ VehicleChanged(Vehicle vehicle, StandardVehicle standardVehicle, AddVinToWorkfileSource addVinToWorkfileSource, WorkFileAttachment workFileAttachment, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(vehicle, standardVehicle, addVinToWorkfileSource, (i & 8) != 0 ? null : workFileAttachment, z);
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final StandardVehicle getStandardVehicle() {
        return this.standardVehicle;
    }

    public final AddVinToWorkfileSource getAddVinSource() {
        return this.addVinSource;
    }

    public final WorkFileAttachment getVinAttachment() {
        return this.vinAttachment;
    }

    public final boolean getBuildSheetApplied() {
        return this.buildSheetApplied;
    }
}
