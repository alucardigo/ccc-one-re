package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: FastPhotoAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoExitComplete;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoValueEvent;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoExitComplete extends FastPhotoValueEvent {
    public static final FastPhotoExitComplete INSTANCE = new FastPhotoExitComplete();
    public static final int $stable = 8;

    private FastPhotoExitComplete() {
        super(EventNames.EVENT_NAME_FAST_PHOTO_WIZARD_EXIT_COMPLETE, null, 0L, 6, null);
    }
}
