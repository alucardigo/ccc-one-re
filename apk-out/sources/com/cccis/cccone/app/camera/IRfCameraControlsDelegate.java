package com.cccis.cccone.app.camera;

import com.cccis.framework.camera.ui.ICameraControlsDelegate;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: RFCameraControl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/camera/IRfCameraControlsDelegate;", "Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "onPhotoHelpClicked", "", "onOverlayBoundsChanged", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/cccis/cccone/app/camera/CameraOverlayBounds;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRfCameraControlsDelegate extends ICameraControlsDelegate {
    void onOverlayBoundsChanged(CameraOverlayBounds data);

    void onPhotoHelpClicked();
}
