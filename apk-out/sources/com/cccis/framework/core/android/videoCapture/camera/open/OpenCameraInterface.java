package com.cccis.framework.core.android.videoCapture.camera.open;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public final class OpenCameraInterface {
    public static final int NO_REQUESTED_CAMERA = -1;
    private static final String TAG = "com.cccis.framework.core.android.videoCapture.camera.open.OpenCameraInterface";

    private OpenCameraInterface() {
    }

    public static OpenCamera open(int i) {
        Camera.CameraInfo cameraInfo;
        Camera cameraOpen;
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w(TAG, "No cameras!");
            return null;
        }
        boolean z = i >= 0;
        int i2 = 0;
        while (true) {
            if (i2 >= numberOfCameras) {
                cameraInfo = null;
                break;
            }
            if (i == -1 || i2 == i) {
                cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i2, cameraInfo);
                if (CameraFacing.values()[cameraInfo.facing] == CameraFacing.BACK) {
                    break;
                }
            }
            i2++;
        }
        if (i2 < numberOfCameras) {
            Log.i(TAG, "Opening camera #" + i2);
            cameraOpen = Camera.open(i2);
        } else if (z) {
            Log.w(TAG, "Requested camera does not exist: " + i);
            cameraOpen = null;
        } else {
            Log.i(TAG, "No camera facing " + CameraFacing.BACK + "; returning camera #0");
            cameraOpen = Camera.open(0);
            cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(0, cameraInfo);
        }
        if (cameraOpen == null) {
            return null;
        }
        return new OpenCamera(i2, cameraOpen, CameraFacing.values()[cameraInfo.facing], cameraInfo.orientation);
    }
}
