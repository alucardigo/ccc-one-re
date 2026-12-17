package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImmutableModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/ImmutableWorkfile;", "", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "<init>", "(Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;Ljava/util/List;)V", "getVehicle", "()Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "getAttachments", "()Ljava/util/List;", "copyWithVehicle", "copyWithLicensePlate", "licensePlate", "Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImmutableWorkfile {
    public static final int $stable = 8;
    private final List<WorkFileAttachment> attachments;
    private final ImmutableVehicle vehicle;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImmutableWorkfile copy$default(ImmutableWorkfile immutableWorkfile, ImmutableVehicle immutableVehicle, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            immutableVehicle = immutableWorkfile.vehicle;
        }
        if ((i & 2) != 0) {
            list = immutableWorkfile.attachments;
        }
        return immutableWorkfile.copy(immutableVehicle, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    public final List<WorkFileAttachment> component2() {
        return this.attachments;
    }

    public final ImmutableWorkfile copy(ImmutableVehicle vehicle, List<? extends WorkFileAttachment> attachments) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        return new ImmutableWorkfile(vehicle, attachments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImmutableWorkfile)) {
            return false;
        }
        ImmutableWorkfile immutableWorkfile = (ImmutableWorkfile) other;
        return Intrinsics.areEqual(this.vehicle, immutableWorkfile.vehicle) && Intrinsics.areEqual(this.attachments, immutableWorkfile.attachments);
    }

    public int hashCode() {
        int iHashCode = this.vehicle.hashCode() * 31;
        List<WorkFileAttachment> list = this.attachments;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ImmutableWorkfile(vehicle=" + this.vehicle + ", attachments=" + this.attachments + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableWorkfile(ImmutableVehicle vehicle, List<? extends WorkFileAttachment> list) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        this.vehicle = vehicle;
        this.attachments = list;
    }

    public final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    public final List<WorkFileAttachment> getAttachments() {
        return this.attachments;
    }

    public final ImmutableWorkfile copyWithVehicle(ImmutableVehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        return copy(vehicle, this.attachments);
    }

    public final ImmutableWorkfile copyWithLicensePlate(ImmutableLicensePlate licensePlate) {
        return copyWithVehicle(ImmutableVehicle.copy$default(this.vehicle, null, licensePlate, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097149, null));
    }
}
