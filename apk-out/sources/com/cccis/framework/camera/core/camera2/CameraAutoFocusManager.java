package com.cccis.framework.camera.core.camera2;

import android.hardware.camera2.CaptureResult;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraAutoFocusManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CameraAutoFocusManager;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/camera/core/camera2/ICameraAutoFocusListener;", "<init>", "(Lcom/cccis/framework/camera/core/camera2/ICameraAutoFocusListener;)V", "autoFocusState", "Lcom/cccis/framework/camera/core/camera2/AutoFocusState;", "onCaptureCompleted", "", "result", "Landroid/hardware/camera2/CaptureResult;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraAutoFocusManager {
    private AutoFocusState autoFocusState;
    private final ICameraAutoFocusListener listener;

    public CameraAutoFocusManager(ICameraAutoFocusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final synchronized void onCaptureCompleted(CaptureResult result) {
        AutoFocusState autoFocusState;
        Intrinsics.checkNotNullParameter(result, "result");
        if (CaptureResult.CONTROL_AF_STATE == null) {
            return;
        }
        if (CaptureResult.CONTROL_AF_MODE == null) {
            return;
        }
        Integer num = (Integer) result.get(CaptureResult.CONTROL_AF_STATE);
        Integer num2 = (Integer) result.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return;
        }
        if (num2 == null) {
            return;
        }
        AutoFocusState autoFocusState2 = this.autoFocusState;
        if (autoFocusState2 == null || autoFocusState2.getAfMode() != num2.intValue() || (autoFocusState = this.autoFocusState) == null || autoFocusState.getAfState() != num.intValue()) {
            this.autoFocusState = new AutoFocusState(num2.intValue(), num.intValue());
            switch (num.intValue()) {
                case 1:
                    this.listener.onFocusing();
                    break;
                case 2:
                    this.listener.onFocused(false);
                    break;
                case 3:
                    this.listener.onFocusing();
                    break;
                case 4:
                    this.listener.onFocused(true);
                    break;
                case 5:
                    this.listener.onFocusFailed(true);
                    break;
                case 6:
                    this.listener.onFocusFailed(false);
                    break;
            }
        }
    }
}
