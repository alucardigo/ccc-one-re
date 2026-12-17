package com.cccis.cccone.views.workFile.areas.vehicle.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/analytics/ExteriorTrimSelection;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/analytics/VehicleEvent;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExteriorTrimSelection extends VehicleEvent {
    public static final ExteriorTrimSelection INSTANCE = new ExteriorTrimSelection();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    private ExteriorTrimSelection() {
        super(EventNames.EVENT_NAME_EXTERIOR_TRIM_CODE_CHANGED, null, 2, 0 == true ? 1 : 0);
    }
}
