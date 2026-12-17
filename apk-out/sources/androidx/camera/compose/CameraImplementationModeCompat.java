package androidx.camera.compose;

import androidx.camera.core.CameraInfo;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.camera.viewfinder.core.ViewfinderDefaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraImplementationModeCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/compose/CameraImplementationModeCompat;", "", "<init>", "()V", "Companion", "camera-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraImplementationModeCompat {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CameraImplementationModeCompat.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/compose/CameraImplementationModeCompat$Companion;", "", "<init>", "()V", "chooseCompatibleMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "cameraInfo", "Landroidx/camera/core/CameraInfo;", "camera-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ImplementationMode chooseCompatibleMode(CameraInfo cameraInfo) {
            if (Intrinsics.areEqual(cameraInfo.getImplementationType(), CameraInfo.IMPLEMENTATION_TYPE_CAMERA2_LEGACY)) {
                return ImplementationMode.EMBEDDED;
            }
            return ViewfinderDefaults.getImplementationMode();
        }
    }
}
