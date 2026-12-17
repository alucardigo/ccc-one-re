package com.cccis.framework.camera;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraParameterCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/camera/CameraParameters;", "", "cameraParams", "", "<init>", "(Ljava/lang/String;)V", "getCameraParams", "()Ljava/lang/String;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraParameters {
    private final String cameraParams;

    public CameraParameters(String cameraParams) {
        Intrinsics.checkNotNullParameter(cameraParams, "cameraParams");
        this.cameraParams = cameraParams;
    }

    public final String getCameraParams() {
        return this.cameraParams;
    }
}
