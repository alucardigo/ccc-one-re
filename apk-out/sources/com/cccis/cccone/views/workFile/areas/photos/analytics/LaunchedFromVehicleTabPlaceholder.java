package com.cccis.cccone.views.workFile.areas.photos.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromVehicleTabPlaceholder;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosValueEvent;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaunchedFromVehicleTabPlaceholder extends PhotosValueEvent {
    public static final LaunchedFromVehicleTabPlaceholder INSTANCE = new LaunchedFromVehicleTabPlaceholder();
    public static final int $stable = 8;

    private LaunchedFromVehicleTabPlaceholder() {
        super(EventNames.EVENT_NAME_PHOTO_LAUNCHED_SOURCE, "vehicle_tab_placeholder", 0L, 4, null);
    }
}
