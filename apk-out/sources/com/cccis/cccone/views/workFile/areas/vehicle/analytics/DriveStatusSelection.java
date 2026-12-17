package com.cccis.cccone.views.workFile.areas.vehicle.analytics;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DriveStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/analytics/DriveStatusSelection;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/analytics/VehicleEvent;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;)V", "getStatus", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriveStatusSelection extends VehicleEvent {
    public static final int $stable = 8;
    private final DriveStatus status;

    public static /* synthetic */ DriveStatusSelection copy$default(DriveStatusSelection driveStatusSelection, DriveStatus driveStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            driveStatus = driveStatusSelection.status;
        }
        return driveStatusSelection.copy(driveStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DriveStatus getStatus() {
        return this.status;
    }

    public final DriveStatusSelection copy(DriveStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new DriveStatusSelection(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DriveStatusSelection) && this.status == ((DriveStatusSelection) other).status;
    }

    public int hashCode() {
        return this.status.hashCode();
    }

    public String toString() {
        return "DriveStatusSelection(status=" + this.status + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveStatusSelection(DriveStatus status) {
        super(EventNames.EVENT_NAME_DRIVE_STATUS_SELECTED, TrackingKt.label(status), null);
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
    }

    public final DriveStatus getStatus() {
        return this.status;
    }
}
