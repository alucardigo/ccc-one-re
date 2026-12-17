package com.cccis.cccone.views.workFile.photoCapture.controller;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "", "onPhotoCaptureSessionEnded", "", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPhotoCaptureDelegate {
    void onPhotoCaptureSessionEnded(PhotoCaptureStatus status);
}
