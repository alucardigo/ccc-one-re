package com.cccis.framework.camera.core.camera2;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.Key;
import com.cccis.framework.camera.core.CompareSizesByArea;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CameraUtil;", "", "<init>", "()V", "Companion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SparseIntArray ORIENTATIONS;

    /* JADX INFO: compiled from: CameraUtil.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0007J&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007JC\u0010\u001b\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CameraUtil$Companion;", "", "<init>", "()V", "ORIENTATIONS", "Landroid/util/SparseIntArray;", "getOrientation", "", "sensorOrientation", Key.ROTATION, "isFlashAvailable", "", "context", "Landroid/content/Context;", "lensFacing", "findBestCamera", "", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "getBestPreviewSize", "Landroid/util/Size;", "activity", "Landroid/app/Activity;", "characteristics", "Landroid/hardware/camera2/CameraCharacteristics;", "width", "height", "chooseOptimalSize", "choices", "", "textureViewWidth", "textureViewHeight", "maxWidth", "maxHeight", "aspectRatio", "([Landroid/util/Size;IIIILandroid/util/Size;)Landroid/util/Size;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getOrientation(int sensorOrientation, int rotation) {
            return ((CameraUtil.ORIENTATIONS.get(rotation) + sensorOrientation) + 270) % 360;
        }

        public final boolean isFlashAvailable(Context context, int lensFacing) throws CameraAccessException {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("camera");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            CameraManager cameraManager = (CameraManager) systemService;
            String strFindBestCamera = findBestCamera(cameraManager, lensFacing);
            if (strFindBestCamera == null) {
                return false;
            }
            Object obj = cameraManager.getCameraCharacteristics(strFindBestCamera).get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) obj).booleanValue();
        }

        public final String findBestCamera(CameraManager cameraManager, int lensFacing) throws CameraAccessException {
            String str;
            Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
            String[] cameraIdList = cameraManager.getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            String[] strArr = cameraIdList;
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                str = strArr[i];
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == lensFacing) {
                    return str;
                }
            }
            str = null;
            return str;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0056  */
        /* JADX WARN: Code duplicated, block: B:19:0x006b  */
        /* JADX WARN: Code duplicated, block: B:28:0x0082  */
        public final Size getBestPreviewSize(Activity activity, CameraCharacteristics characteristics, int width, int height) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(characteristics, "characteristics");
            Object obj = characteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            Intrinsics.checkNotNull(obj);
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) obj;
            Size[] outputSizes = streamConfigurationMap.getOutputSizes(256);
            Intrinsics.checkNotNullExpressionValue(outputSizes, "getOutputSizes(...)");
            Size size = (Size) Collections.max(ArraysKt.asList(outputSizes), new CompareSizesByArea());
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            Integer num = (Integer) characteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
            boolean z = true;
            if (rotation == 0) {
                if ((num != null || num.intValue() != 90) && (num == null || num.intValue() != 270)) {
                    z = false;
                }
            } else if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation == 3) {
                        if (num != null) {
                        }
                    }
                } else if (num != null) {
                }
                z = false;
            } else if ((num != null || num.intValue() != 0) && (num == null || num.intValue() != 180)) {
                z = false;
            }
            Point point = new Point();
            activity.getWindowManager().getDefaultDisplay().getSize(point);
            int i3 = point.x;
            int i4 = point.y;
            if (z) {
                i3 = point.y;
                i4 = point.x;
                i2 = width;
                i = height;
            } else {
                i = width;
                i2 = height;
            }
            int i5 = i3 > 1920 ? 1920 : i3;
            int i6 = i4 > 1080 ? 1080 : i4;
            Size[] outputSizes2 = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            Intrinsics.checkNotNullExpressionValue(outputSizes2, "getOutputSizes(...)");
            Intrinsics.checkNotNull(size);
            return chooseOptimalSize(outputSizes2, i, i2, i5, i6, size);
        }

        private final Size chooseOptimalSize(Size[] choices, int textureViewWidth, int textureViewHeight, int maxWidth, int maxHeight, Size aspectRatio) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int width = aspectRatio.getWidth();
            int height = aspectRatio.getHeight();
            for (Size size : choices) {
                if (size.getWidth() <= maxWidth && size.getHeight() <= maxHeight && size.getHeight() == (size.getWidth() * height) / width) {
                    if (size.getWidth() >= textureViewWidth && size.getHeight() >= textureViewHeight) {
                        arrayList.add(size);
                    } else {
                        arrayList2.add(size);
                    }
                }
            }
            if (arrayList.size() > 0) {
                Object objMin = Collections.min(arrayList, new CompareSizesByArea());
                Intrinsics.checkNotNullExpressionValue(objMin, "min(...)");
                return (Size) objMin;
            }
            if (arrayList2.size() <= 0) {
                return choices[0];
            }
            Object objMax = Collections.max(arrayList2, new CompareSizesByArea());
            Intrinsics.checkNotNullExpressionValue(objMax, "max(...)");
            return (Size) objMax;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ORIENTATIONS = sparseIntArray;
        sparseIntArray.append(0, 90);
        sparseIntArray.append(1, 0);
        sparseIntArray.append(2, 270);
        sparseIntArray.append(3, external.sdk.pendo.io.mozilla.javascript.Context.VERSION_1_8);
    }
}
