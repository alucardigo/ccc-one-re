package com.cccis.framework.core.android.objectModel;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScreenBrightness.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/ScreenBrightness;", "", "<init>", "()V", "toWindowBrightness", "", "HIGH", "LOW", "SYSTEM", "CUSTOM", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$CUSTOM;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$HIGH;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$LOW;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$SYSTEM;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScreenBrightness {
    public /* synthetic */ ScreenBrightness(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ScreenBrightness.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$HIGH;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HIGH extends ScreenBrightness {
        public static final HIGH INSTANCE = new HIGH();

        private HIGH() {
            super(null);
        }
    }

    private ScreenBrightness() {
    }

    /* JADX INFO: compiled from: ScreenBrightness.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$LOW;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LOW extends ScreenBrightness {
        public static final LOW INSTANCE = new LOW();

        private LOW() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScreenBrightness.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$SYSTEM;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SYSTEM extends ScreenBrightness {
        public static final SYSTEM INSTANCE = new SYSTEM();

        private SYSTEM() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScreenBrightness.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/ScreenBrightness$CUSTOM;", "Lcom/cccis/framework/core/android/objectModel/ScreenBrightness;", "brightness", "", "<init>", "(F)V", "getBrightness", "()F", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CUSTOM extends ScreenBrightness {
        private final float brightness;

        public CUSTOM(float f) {
            super(null);
            this.brightness = f;
        }

        public final float getBrightness() {
            return this.brightness;
        }
    }

    public final float toWindowBrightness() {
        if (this instanceof HIGH) {
            return 1.0f;
        }
        if (this instanceof LOW) {
            return 0.0f;
        }
        if (this instanceof SYSTEM) {
            return -1.0f;
        }
        if (this instanceof CUSTOM) {
            return ((CUSTOM) this).getBrightness();
        }
        throw new NoWhenBranchMatchedException();
    }
}
