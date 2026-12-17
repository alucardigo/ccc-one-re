package com.cccis.framework.core.android.videoCapture.camera;

import kotlin.Metadata;

/* JADX INFO: compiled from: IVideoCaptureHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J(\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/videoCapture/camera/IVideoCaptureHandler;", "", "reset", "", "end", "onFrameReady", "videoBuffer", "", "width", "", "height", "frameCount", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVideoCaptureHandler {
    void end();

    void onFrameReady(byte[] videoBuffer, int width, int height, int frameCount);

    void reset();
}
