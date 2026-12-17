package com.cccis.cccone.views.workFile.areas.photos.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCapturedFromCameraZoom;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosValueEvent;", "zoomLevel", "", "<init>", "(D)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCapturedFromCameraZoom extends PhotosValueEvent {
    public static final int $stable = 8;

    public PhotoCapturedFromCameraZoom(double d) {
        super(EventNames.EVENT_NAME_PHOTO_CAPTURED_CAMERA_ZOOM, TrackingKt.toZoomLevelLabel(d), 0L, 4, null);
    }
}
