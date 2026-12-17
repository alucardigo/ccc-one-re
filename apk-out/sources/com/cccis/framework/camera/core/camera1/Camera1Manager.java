package com.cccis.framework.camera.core.camera1;

import android.hardware.Camera;
import com.cccis.framework.core.android.videoCapture.camera.open.CameraFacing;
import com.cccis.framework.core.common.api.Tracer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: Camera1Manager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/Camera1Manager;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "detectWideAngleCamera", "", "()Ljava/lang/Integer;", "instance", "CameraFOV", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Camera1Manager implements CoroutineScope {

    /* JADX INFO: renamed from: instance, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Integer wideAngleCameraId;
    private final CompletableJob job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.Camera1Manager$instance, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Camera1Manager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/Camera1Manager$instance;", "", "<init>", "()V", "wideAngleCameraId", "", "getWideAngleCameraId", "()Ljava/lang/Integer;", "setWideAngleCameraId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Integer getWideAngleCameraId() {
            return Camera1Manager.wideAngleCameraId;
        }

        public final void setWideAngleCameraId(Integer num) {
            Camera1Manager.wideAngleCameraId = num;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getDefault().plus(this.job);
    }

    public final Integer detectWideAngleCamera() {
        try {
            List<Integer> availableCameraIds = CameraUtil.INSTANCE.getAvailableCameraIds(CameraFacing.BACK);
            if (availableCameraIds.size() == 1) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = availableCameraIds.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Camera cameraOpen = Camera.open(iIntValue);
                if (cameraOpen != null) {
                    Camera.Parameters parameters = cameraOpen.getParameters();
                    double radians = Math.toRadians(parameters.getVerticalViewAngle());
                    double radians2 = Math.toRadians(parameters.getHorizontalViewAngle());
                    float focalLength = parameters.getFocalLength();
                    double d = focalLength;
                    double dTan = Math.tan(radians2 / 2.0d) * 2.0d * d;
                    double dTan2 = Math.tan(radians / 2.0d) * 2.0d * d;
                    double d2 = 2.0f * focalLength;
                    double dAtan = Math.atan(dTan / d2) * 2.0d;
                    double dAtan2 = 2.0d * Math.atan(dTan2 / d2);
                    Tracer.traceDebug("CameraId=" + iIntValue + ", HFOV=" + dAtan + ", VFOV=" + dAtan2, new Object[0]);
                    arrayList.add(new CameraFOV(iIntValue, dAtan, dAtan2));
                    cameraOpen.release();
                }
            }
            Integer numValueOf = Integer.valueOf(((CameraFOV) CollectionsKt.last(CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Manager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Manager.detectWideAngleCamera$lambda$1((Camera1Manager.CameraFOV) obj);
                }
            }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Manager$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Manager.detectWideAngleCamera$lambda$2((Camera1Manager.CameraFOV) obj);
                }
            })))).getCameraId());
            wideAngleCameraId = numValueOf;
            return numValueOf;
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to detect wide angle camera", new Object[0]);
            return null;
        }
    }

    static final Comparable detectWideAngleCamera$lambda$1(CameraFOV it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Double.valueOf(it.getHFOV());
    }

    static final Comparable detectWideAngleCamera$lambda$2(CameraFOV it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Double.valueOf(it.getVFOV());
    }

    /* JADX INFO: compiled from: Camera1Manager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/Camera1Manager$CameraFOV;", "", "cameraId", "", "hFOV", "", "vFOV", "<init>", "(IDD)V", "getCameraId", "()I", "getHFOV", "()D", "getVFOV", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CameraFOV {
        private final int cameraId;
        private final double hFOV;
        private final double vFOV;

        public CameraFOV(int i, double d, double d2) {
            this.cameraId = i;
            this.hFOV = d;
            this.vFOV = d2;
        }

        public final int getCameraId() {
            return this.cameraId;
        }

        public final double getHFOV() {
            return this.hFOV;
        }

        public final double getVFOV() {
            return this.vFOV;
        }
    }
}
