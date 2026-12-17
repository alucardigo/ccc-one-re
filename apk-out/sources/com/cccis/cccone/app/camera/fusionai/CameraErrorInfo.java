package com.cccis.cccone.app.camera.fusionai;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/CameraErrorInfo;", "", "userMessage", "", "recovery", "Lcom/cccis/cccone/app/camera/fusionai/CameraRecoveryStrategy;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/app/camera/fusionai/CameraRecoveryStrategy;)V", "getUserMessage", "()Ljava/lang/String;", "getRecovery", "()Lcom/cccis/cccone/app/camera/fusionai/CameraRecoveryStrategy;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CameraErrorInfo {
    public static final int $stable = 0;
    private final CameraRecoveryStrategy recovery;
    private final String userMessage;

    public static /* synthetic */ CameraErrorInfo copy$default(CameraErrorInfo cameraErrorInfo, String str, CameraRecoveryStrategy cameraRecoveryStrategy, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cameraErrorInfo.userMessage;
        }
        if ((i & 2) != 0) {
            cameraRecoveryStrategy = cameraErrorInfo.recovery;
        }
        return cameraErrorInfo.copy(str, cameraRecoveryStrategy);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserMessage() {
        return this.userMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CameraRecoveryStrategy getRecovery() {
        return this.recovery;
    }

    public final CameraErrorInfo copy(String userMessage, CameraRecoveryStrategy recovery) {
        Intrinsics.checkNotNullParameter(userMessage, "userMessage");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        return new CameraErrorInfo(userMessage, recovery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraErrorInfo)) {
            return false;
        }
        CameraErrorInfo cameraErrorInfo = (CameraErrorInfo) other;
        return Intrinsics.areEqual(this.userMessage, cameraErrorInfo.userMessage) && this.recovery == cameraErrorInfo.recovery;
    }

    public int hashCode() {
        return (this.userMessage.hashCode() * 31) + this.recovery.hashCode();
    }

    public String toString() {
        return "CameraErrorInfo(userMessage=" + this.userMessage + ", recovery=" + this.recovery + ")";
    }

    public CameraErrorInfo(String userMessage, CameraRecoveryStrategy recovery) {
        Intrinsics.checkNotNullParameter(userMessage, "userMessage");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        this.userMessage = userMessage;
        this.recovery = recovery;
    }

    public final String getUserMessage() {
        return this.userMessage;
    }

    public final CameraRecoveryStrategy getRecovery() {
        return this.recovery;
    }
}
