package com.cccis.framework.camera.core.camera2;

import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraCapabilities.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u001f\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0015¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CameraCapabilities;", "", "camera", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2;", "<init>", "(Lcom/cccis/framework/camera/core/camera2/CCCCamera2;)V", "capabilities", "", "Lcom/cccis/framework/camera/core/camera2/CameraCapability;", "getCapabilities", "()Ljava/util/List;", "capabilities$delegate", "Lkotlin/Lazy;", "getHardwareLevel", "Lcom/cccis/framework/camera/core/camera2/CameraHardwareLevel;", "isBackwardsCompatibleOnly", "", "getAvailableCapabilities", "getCameraCharacteristic", "T", "key", "Landroid/hardware/camera2/CameraCharacteristics$Key;", "(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraCapabilities {
    private final CCCCamera2 camera;

    /* JADX INFO: renamed from: capabilities$delegate, reason: from kotlin metadata */
    private final Lazy capabilities;

    public CameraCapabilities(CCCCamera2 camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.camera = camera;
        this.capabilities = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.core.camera2.CameraCapabilities$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getAvailableCapabilities();
            }
        });
    }

    private final List<CameraCapability> getCapabilities() {
        return (List) this.capabilities.getValue();
    }

    public final CameraHardwareLevel getHardwareLevel() {
        CameraCharacteristics.Key INFO_SUPPORTED_HARDWARE_LEVEL = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
        Object cameraCharacteristic = getCameraCharacteristic(INFO_SUPPORTED_HARDWARE_LEVEL);
        Intrinsics.checkNotNullExpressionValue(cameraCharacteristic, "getCameraCharacteristic(...)");
        return CameraCapabilitiesKt.toCameraHardwareLevel(((Number) cameraCharacteristic).intValue());
    }

    public final boolean isBackwardsCompatibleOnly() {
        return getCapabilities().size() == 1 && getCapabilities().get(0).getCapabilityKey() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CameraCapability> getAvailableCapabilities() {
        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
        int[] iArr = (int[]) getCameraCharacteristic(REQUEST_AVAILABLE_CAPABILITIES);
        Intrinsics.checkNotNull(iArr);
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new CameraCapability(i));
        }
        return arrayList;
    }

    public final <T> T getCameraCharacteristic(CameraCharacteristics.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        CameraCharacteristics cameraCharacteristics = this.camera.getCameraCharacteristics();
        Intrinsics.checkNotNull(cameraCharacteristics);
        T t = (T) cameraCharacteristics.get(key);
        Intrinsics.checkNotNull(t);
        return t;
    }
}
