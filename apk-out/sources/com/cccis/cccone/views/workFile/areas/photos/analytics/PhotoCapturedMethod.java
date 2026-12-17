package com.cccis.cccone.views.workFile.areas.photos.analytics;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.workFile.photoCapture.CaptureMethodLabel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCapturedMethod;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosValueEvent;", "captureMethod", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "<init>", "(Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCapturedMethod extends PhotosValueEvent {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoCapturedMethod(CaptureMethodLabel captureMethod) {
        super(EventNames.EVENT_NAME_PHOTO_CAPTURED_METHOD, captureMethod.getAnalyticsCaptureMethod(), 0L, 4, null);
        Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
    }
}
