package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import com.cccis.cccone.views.workFile.photoCapture.CameraMode;
import com.cccis.cccone.views.workFile.photoCapture.CameraType;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContextOrigin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCaptureContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCaptureContext;", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "cameraType", "Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;", "<init>", "(Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCaptureContext extends WorkfilePhotoCaptureContext {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastPhotoCaptureContext(CameraType cameraType) {
        super(null, null, null, cameraType, CameraMode.AI, false, false, true, false, null, null, null, null, WorkfilePhotoCaptureContextOrigin.FastPhoto360, false, false, false, 122663, null);
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
    }
}
