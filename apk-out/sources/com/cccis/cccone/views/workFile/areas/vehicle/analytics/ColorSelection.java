package com.cccis.cccone.views.workFile.areas.vehicle.analytics;

import com.cccis.cccone.views.workFile.areas.vehicle.ColorInputSource;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleColorArea;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/analytics/ColorSelection;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/analytics/VehicleEvent;", "source", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "area", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;)V", "getSource", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "getArea", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ColorSelection extends VehicleEvent {
    public static final int $stable = 8;
    private final VehicleColorArea area;
    private final ColorInputSource source;

    public static /* synthetic */ ColorSelection copy$default(ColorSelection colorSelection, ColorInputSource colorInputSource, VehicleColorArea vehicleColorArea, int i, Object obj) {
        if ((i & 1) != 0) {
            colorInputSource = colorSelection.source;
        }
        if ((i & 2) != 0) {
            vehicleColorArea = colorSelection.area;
        }
        return colorSelection.copy(colorInputSource, vehicleColorArea);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ColorInputSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleColorArea getArea() {
        return this.area;
    }

    public final ColorSelection copy(ColorInputSource source, VehicleColorArea area) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(area, "area");
        return new ColorSelection(source, area);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorSelection)) {
            return false;
        }
        ColorSelection colorSelection = (ColorSelection) other;
        return this.source == colorSelection.source && this.area == colorSelection.area;
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.area.hashCode();
    }

    public String toString() {
        return "ColorSelection(source=" + this.source + ", area=" + this.area + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorSelection(ColorInputSource source, VehicleColorArea area) {
        super(TrackingKt.action(area), TrackingKt.label(source), null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(area, "area");
        this.source = source;
        this.area = area;
    }

    public final VehicleColorArea getArea() {
        return this.area;
    }

    public final ColorInputSource getSource() {
        return this.source;
    }
}
