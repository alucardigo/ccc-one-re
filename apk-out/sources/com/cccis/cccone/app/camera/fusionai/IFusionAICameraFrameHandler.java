package com.cccis.cccone.app.camera.fusionai;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/IFusionAICameraFrameHandler;", "", "isActive", "", "()Z", "setActive", "(Z)V", "canAcceptFrame", "requestedFrameEdge", "", "getRequestedFrameEdge", "()Ljava/lang/Integer;", "maxFrameEdge", "getMaxFrameEdge", "onFrameReady", "", TypedValues.AttributesType.S_FRAME, "Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraPreviewFrame;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFusionAICameraFrameHandler {
    boolean canAcceptFrame();

    default Integer getMaxFrameEdge() {
        return null;
    }

    default Integer getRequestedFrameEdge() {
        return null;
    }

    boolean isActive();

    void onFrameReady(FusionAICameraPreviewFrame frame);

    void setActive(boolean z);

    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Integer getRequestedFrameEdge(IFusionAICameraFrameHandler iFusionAICameraFrameHandler) {
            return IFusionAICameraFrameHandler.super.getRequestedFrameEdge();
        }

        @Deprecated
        public static Integer getMaxFrameEdge(IFusionAICameraFrameHandler iFusionAICameraFrameHandler) {
            return IFusionAICameraFrameHandler.super.getMaxFrameEdge();
        }
    }
}
