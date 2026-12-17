package com.cccis.cccone.views.workFile.areas.photos.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoNamedChanged;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosValueEvent;", "photoLabel", "", "<init>", "(Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoNamedChanged extends PhotosValueEvent {
    public static final int $stable = 8;

    public PhotoNamedChanged(String str) {
        super(EventNames.EVENT_NAME_PHOTO_NAME_CHANGED, str, 0L, 4, null);
    }
}
