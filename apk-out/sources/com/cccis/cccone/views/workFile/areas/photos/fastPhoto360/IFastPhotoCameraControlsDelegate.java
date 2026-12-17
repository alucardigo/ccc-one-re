package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import com.cccis.framework.camera.ui.ICameraControlsDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: FastPhotoCameraControls.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/IFastPhotoCameraControlsDelegate;", "Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "onSkipLeft", "", "isManual", "", "onSkipRight", "onRetakePhoto", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFastPhotoCameraControlsDelegate extends ICameraControlsDelegate {
    void onRetakePhoto();

    void onSkipLeft(boolean isManual);

    void onSkipRight(boolean isManual);

    /* JADX INFO: compiled from: FastPhotoCameraControls.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onSkipLeft$default(IFastPhotoCameraControlsDelegate iFastPhotoCameraControlsDelegate, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSkipLeft");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        iFastPhotoCameraControlsDelegate.onSkipLeft(z);
    }

    static /* synthetic */ void onSkipRight$default(IFastPhotoCameraControlsDelegate iFastPhotoCameraControlsDelegate, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSkipRight");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        iFastPhotoCameraControlsDelegate.onSkipRight(z);
    }
}
