package com.cccis.framework.camera.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: ICameraSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/core/ExposureSettings;", "", "minCompensation", "", "maxCompensation", "compensationStep", "", "<init>", "(IIF)V", "getMinCompensation", "()I", "getMaxCompensation", "getCompensationStep", "()F", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExposureSettings {
    private final float compensationStep;
    private final int maxCompensation;
    private final int minCompensation;

    public ExposureSettings(int i, int i2, float f) {
        this.minCompensation = i;
        this.maxCompensation = i2;
        this.compensationStep = f;
    }

    public final float getCompensationStep() {
        return this.compensationStep;
    }

    public final int getMaxCompensation() {
        return this.maxCompensation;
    }

    public final int getMinCompensation() {
        return this.minCompensation;
    }
}
