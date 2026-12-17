package com.cccis.cccone.views.workFile.areas.photos.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoLicensePlateChanged;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosEvent;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoLicensePlateChanged extends PhotosEvent {
    public static final PhotoLicensePlateChanged INSTANCE = new PhotoLicensePlateChanged();
    public static final int $stable = 8;

    private PhotoLicensePlateChanged() {
        super(EventNames.EVENT_NAME_LICENSE_PLATE_ENTERED, null, 2, null);
    }
}
