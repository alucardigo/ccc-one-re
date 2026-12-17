package com.cccis.cccone.views.workFile.areas.vehicle;

import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleColorArea;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleViewEvents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowColorSelect;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/VehicleViewEvent;", "currentColor", "", "area", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;)V", "getCurrentColor", "()Ljava/lang/String;", "getArea", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowColorSelect extends VehicleViewEvent {
    public static final int $stable = 0;
    private final VehicleColorArea area;
    private final String currentColor;

    public static /* synthetic */ ShowColorSelect copy$default(ShowColorSelect showColorSelect, String str, VehicleColorArea vehicleColorArea, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showColorSelect.currentColor;
        }
        if ((i & 2) != 0) {
            vehicleColorArea = showColorSelect.area;
        }
        return showColorSelect.copy(str, vehicleColorArea);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentColor() {
        return this.currentColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleColorArea getArea() {
        return this.area;
    }

    public final ShowColorSelect copy(String currentColor, VehicleColorArea area) {
        Intrinsics.checkNotNullParameter(currentColor, "currentColor");
        Intrinsics.checkNotNullParameter(area, "area");
        return new ShowColorSelect(currentColor, area);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowColorSelect)) {
            return false;
        }
        ShowColorSelect showColorSelect = (ShowColorSelect) other;
        return Intrinsics.areEqual(this.currentColor, showColorSelect.currentColor) && this.area == showColorSelect.area;
    }

    public int hashCode() {
        return (this.currentColor.hashCode() * 31) + this.area.hashCode();
    }

    public String toString() {
        return "ShowColorSelect(currentColor=" + this.currentColor + ", area=" + this.area + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowColorSelect(String currentColor, VehicleColorArea area) {
        super(null);
        Intrinsics.checkNotNullParameter(currentColor, "currentColor");
        Intrinsics.checkNotNullParameter(area, "area");
        this.currentColor = currentColor;
        this.area = area;
    }

    public final VehicleColorArea getArea() {
        return this.area;
    }

    public final String getCurrentColor() {
        return this.currentColor;
    }
}
