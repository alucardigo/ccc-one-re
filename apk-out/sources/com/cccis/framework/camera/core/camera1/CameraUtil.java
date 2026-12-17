package com.cccis.framework.camera.core.camera1;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import com.cccis.framework.camera.core.CompareSizesByArea;
import com.cccis.framework.core.android.videoCapture.camera.open.CameraFacing;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/CameraUtil;", "", "<init>", "()V", "Companion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Size CAMERA_MAX_SIZE = new Size(Constants.MAX_URL_LENGTH, Constants.MAX_URL_LENGTH);

    /* JADX INFO: compiled from: CameraUtil.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J2\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J2\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eJ4\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ(\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001cJ\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/CameraUtil$Companion;", "", "<init>", "()V", "CAMERA_MAX_SIZE", "Landroid/util/Size;", "convertTouchRegionToCameraCoordinates", "Landroid/graphics/Rect;", "focusRegion", "viewSize", "getOptimalPictureSize", "targetAspectRatio", "", "supportedPictureSizes", "", "supportedPreviewSizes", "isFrontFacing", "", "getPreferredPictureSizes", "tolerance", "", "minResolution", "configurePreviewDisplay", "camera", "Landroid/hardware/Camera;", "previewSizes", "targetSize", "sensorOrientation", "", "context", "Landroid/content/Context;", "getOptimalPreviewSize", "sizes", "w", "h", "getAvailableCameraIds", "facing", "Lcom/cccis/framework/core/android/videoCapture/camera/open/CameraFacing;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Rect convertTouchRegionToCameraCoordinates(Rect focusRegion, Size viewSize) {
            Intrinsics.checkNotNullParameter(focusRegion, "focusRegion");
            Intrinsics.checkNotNullParameter(viewSize, "viewSize");
            int width = CameraUtil.CAMERA_MAX_SIZE.getWidth() / 2;
            return new Rect(((focusRegion.left * CameraUtil.CAMERA_MAX_SIZE.getWidth()) / viewSize.getWidth()) - width, ((focusRegion.top * CameraUtil.CAMERA_MAX_SIZE.getWidth()) / viewSize.getHeight()) - width, ((focusRegion.right * CameraUtil.CAMERA_MAX_SIZE.getWidth()) / viewSize.getWidth()) - width, ((focusRegion.bottom * CameraUtil.CAMERA_MAX_SIZE.getWidth()) / viewSize.getHeight()) - width);
        }

        public final Size getOptimalPictureSize(float targetAspectRatio, List<Size> supportedPictureSizes, List<Size> supportedPreviewSizes, boolean isFrontFacing) {
            Intrinsics.checkNotNullParameter(supportedPictureSizes, "supportedPictureSizes");
            Intrinsics.checkNotNullParameter(supportedPreviewSizes, "supportedPreviewSizes");
            Size size = (Size) Collections.max(getPreferredPictureSizes(targetAspectRatio, 0.05d, isFrontFacing ? 2.0d : 4.0d, supportedPictureSizes), new CompareSizesByArea());
            Size size2 = (Size) Collections.max(supportedPreviewSizes, new CompareSizesByArea());
            double width = (((double) size2.getWidth()) * 1.0d) / ((double) size2.getHeight());
            double d = targetAspectRatio;
            if (width < d + 0.05d && width > d - 0.05d) {
                Intrinsics.checkNotNull(size);
                return size;
            }
            Object objMax = Collections.max(supportedPictureSizes, new CompareSizesByArea());
            Intrinsics.checkNotNullExpressionValue(objMax, "max(...)");
            return (Size) objMax;
        }

        public final List<Size> getPreferredPictureSizes(float targetAspectRatio, double tolerance, double minResolution, List<Size> supportedPictureSizes) {
            Intrinsics.checkNotNullParameter(supportedPictureSizes, "supportedPictureSizes");
            ArrayList arrayList = new ArrayList();
            for (Object obj : supportedPictureSizes) {
                Size size = (Size) obj;
                double width = (((double) size.getWidth()) * 1.0d) / ((double) size.getHeight());
                double d = targetAspectRatio;
                if (width < d + tolerance && width > d - tolerance) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                Size size2 = (Size) obj2;
                if (((((double) size2.getWidth()) * 1.0d) * ((double) size2.getHeight())) / 1000000.0d >= minResolution - tolerance) {
                    arrayList2.add(obj2);
                }
            }
            List<Size> list = CollectionsKt.toList(arrayList2);
            return list.isEmpty() ? supportedPictureSizes : list;
        }

        public final Size configurePreviewDisplay(Camera camera, List<Size> previewSizes, Size targetSize, int sensorOrientation, Context context) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            Intrinsics.checkNotNullParameter(previewSizes, "previewSizes");
            Intrinsics.checkNotNullParameter(targetSize, "targetSize");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            defaultDisplay.getSize(new Point());
            int orientation = com.cccis.framework.camera.core.camera2.CameraUtil.INSTANCE.getOrientation(sensorOrientation, defaultDisplay.getRotation());
            camera.setDisplayOrientation(orientation);
            Size optimalPreviewSize = getOptimalPreviewSize(previewSizes, targetSize.getWidth(), targetSize.getHeight());
            if (optimalPreviewSize == null) {
                optimalPreviewSize = (Size) CollectionsKt.first((List) previewSizes);
            }
            Tracer.traceDebug("setDisplayOrientation = " + orientation, new Object[0]);
            Tracer.traceDebug("bestPreviewSize is = " + optimalPreviewSize, new Object[0]);
            return new Size(optimalPreviewSize.getWidth(), optimalPreviewSize.getHeight());
        }

        public final Size getOptimalPreviewSize(List<Size> sizes, int w, int h) {
            double d = ((double) w) / ((double) h);
            Size size = null;
            if (sizes == null) {
                return null;
            }
            double dAbs = Double.MAX_VALUE;
            double dAbs2 = Double.MAX_VALUE;
            for (Size size2 : sizes) {
                if (Math.abs((((double) size2.getWidth()) / ((double) size2.getHeight())) - d) <= 0.1d && Math.abs(size2.getHeight() - h) < dAbs2) {
                    dAbs2 = Math.abs(size2.getHeight() - h);
                    size = size2;
                }
            }
            if (size == null) {
                for (Size size3 : sizes) {
                    double width = (((double) size3.getWidth()) / ((double) size3.getHeight())) - d;
                    if (Math.abs(width) < dAbs) {
                        dAbs = Math.abs(width);
                        size = size3;
                    }
                }
            }
            return size;
        }

        public final List<Integer> getAvailableCameraIds(CameraFacing facing) {
            Intrinsics.checkNotNullParameter(facing, "facing");
            int numberOfCameras = Camera.getNumberOfCameras();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < numberOfCameras; i++) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == facing.ordinal()) {
                    arrayList.add(Integer.valueOf(i));
                }
                System.out.print((Object) ("CameraInfo: Facing=" + cameraInfo + ".facing, "));
            }
            return arrayList;
        }
    }
}
