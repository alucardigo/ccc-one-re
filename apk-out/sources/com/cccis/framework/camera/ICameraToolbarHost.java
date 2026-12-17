package com.cccis.framework.camera;

import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICameraToolbarHost.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/ICameraToolbarHost;", "", "setPhotoCountText", "", "text", "", "setPhotoCountLabelVisible", "isVisible", "", "setDoneButtonVisible", "setDoneButtonEnabled", Constants.ENABLE_DISABLE, "setSelfieFlashVisible", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraToolbarHost {
    void setDoneButtonEnabled(boolean isEnabled);

    void setDoneButtonVisible(boolean isVisible);

    void setPhotoCountLabelVisible(boolean isVisible);

    void setPhotoCountText(String text);

    void setSelfieFlashVisible(boolean isVisible);
}
