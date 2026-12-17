package com.cccis.framework.core.android.device;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.cccis.framework.core.android.base.ForApplication;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceOrientationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/cccis/framework/core/android/device/DeviceOrientationService;", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "deviceOrientation", "Lcom/cccis/framework/core/android/device/DeviceOrientation;", "magneticFields", "", "accelerometerData", "rotationMatrix", "orientation", "sensorManager", "Landroid/hardware/SensorManager;", "getCurrentDeviceOrientation", "beginListening", "", "endListening", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "onSensorChanged", "event", "Landroid/hardware/SensorEvent;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceOrientationService implements IDeviceOrientationService, SensorEventListener {
    private final float[] accelerometerData;
    private DeviceOrientation deviceOrientation;
    private final float[] magneticFields;
    private final float[] orientation;
    private final float[] rotationMatrix;
    private final SensorManager sensorManager;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Inject
    public DeviceOrientationService(@ForApplication Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.deviceOrientation = DeviceOrientation.Unknown;
        this.magneticFields = new float[3];
        this.accelerometerData = new float[3];
        this.rotationMatrix = new float[16];
        this.orientation = new float[4];
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sensorManager = (SensorManager) systemService;
    }

    @Override // com.cccis.framework.core.android.device.IDeviceOrientationService
    /* JADX INFO: renamed from: getCurrentDeviceOrientation, reason: from getter */
    public DeviceOrientation getDeviceOrientation() {
        return this.deviceOrientation;
    }

    @Override // com.cccis.framework.core.android.device.IDeviceOrientationService
    public void beginListening() {
        SensorManager sensorManager = this.sensorManager;
        DeviceOrientationService deviceOrientationService = this;
        sensorManager.registerListener(deviceOrientationService, sensorManager.getDefaultSensor(1), 3);
        SensorManager sensorManager2 = this.sensorManager;
        sensorManager2.registerListener(deviceOrientationService, sensorManager2.getDefaultSensor(2), 3);
    }

    @Override // com.cccis.framework.core.android.device.IDeviceOrientationService
    public void endListening() {
        this.sensorManager.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int type = event.sensor.getType();
        if (type == 1) {
            System.arraycopy(event.values, 0, this.accelerometerData, 0, 3);
        } else if (type != 2) {
            return;
        } else {
            System.arraycopy(event.values, 0, this.magneticFields, 0, 3);
        }
        if (SensorManager.getRotationMatrix(this.rotationMatrix, null, this.accelerometerData, this.magneticFields)) {
            SensorManager.getOrientation(this.rotationMatrix, this.orientation);
            float degrees = (float) Math.toDegrees(this.orientation[1]);
            float degrees2 = (float) Math.toDegrees(this.orientation[2]);
            float f = this.accelerometerData[2];
            this.deviceOrientation = DeviceOrientation.Unknown;
            if (f > 9.0f && f < 10.0f) {
                this.deviceOrientation = DeviceOrientation.FaceUp;
                return;
            }
            if (f > -10.0f && f < -9.0f) {
                this.deviceOrientation = DeviceOrientation.FaceDown;
                return;
            }
            if (degrees2 <= 25.0f && degrees2 >= -25.0f && degrees >= -160.0f) {
                this.deviceOrientation = DeviceOrientation.Portrait;
                return;
            }
            if (degrees2 < -25.0f && degrees >= -20.0f) {
                this.deviceOrientation = DeviceOrientation.LandscapeLeft;
            } else {
                if (degrees2 <= 25.0f || degrees < -20.0f) {
                    return;
                }
                this.deviceOrientation = DeviceOrientation.LandscapeRight;
            }
        }
    }
}
