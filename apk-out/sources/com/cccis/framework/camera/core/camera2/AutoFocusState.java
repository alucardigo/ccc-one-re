package com.cccis.framework.camera.core.camera2;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraAutoFocusManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/AutoFocusState;", "", "afMode", "", "afState", "<init>", "(II)V", "getAfMode", "()I", "getAfState", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoFocusState {
    private final int afMode;
    private final int afState;

    public AutoFocusState(int i, int i2) {
        this.afMode = i;
        this.afState = i2;
    }

    public final int getAfMode() {
        return this.afMode;
    }

    public final int getAfState() {
        return this.afState;
    }
}
