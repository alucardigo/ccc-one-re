package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toFusionAICameraMode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "Lcom/cccis/cccone/views/workFile/photoCapture/CameraMode;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoCaptureContextKt {

    /* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraMode.values().length];
            try {
                iArr[CameraMode.AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraMode.Manual.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraMode.Video.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final FusionAICameraMode toFusionAICameraMode(CameraMode cameraMode) {
        Intrinsics.checkNotNullParameter(cameraMode, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[cameraMode.ordinal()];
        if (i == 1) {
            return FusionAICameraMode.AI;
        }
        if (i == 2) {
            return FusionAICameraMode.MANUAL;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return FusionAICameraMode.VIDEO;
    }
}
