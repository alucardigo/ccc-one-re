package com.cccis.framework.core.android.imaging;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ScaleType;", "", "<init>", "()V", "CenterCrop", "CenterInside", "FitCenter", "CenterOverflowed", "Lcom/cccis/framework/core/android/imaging/ScaleType$CenterCrop;", "Lcom/cccis/framework/core/android/imaging/ScaleType$CenterInside;", "Lcom/cccis/framework/core/android/imaging/ScaleType$CenterOverflowed;", "Lcom/cccis/framework/core/android/imaging/ScaleType$FitCenter;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScaleType {
    public /* synthetic */ ScaleType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ScaleType$CenterCrop;", "Lcom/cccis/framework/core/android/imaging/ScaleType;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CenterCrop extends ScaleType {
        public static final CenterCrop INSTANCE = new CenterCrop();

        private CenterCrop() {
            super(null);
        }
    }

    private ScaleType() {
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ScaleType$CenterInside;", "Lcom/cccis/framework/core/android/imaging/ScaleType;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CenterInside extends ScaleType {
        public static final CenterInside INSTANCE = new CenterInside();

        private CenterInside() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ScaleType$FitCenter;", "Lcom/cccis/framework/core/android/imaging/ScaleType;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FitCenter extends ScaleType {
        public static final FitCenter INSTANCE = new FitCenter();

        private FitCenter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ScaleType$CenterOverflowed;", "Lcom/cccis/framework/core/android/imaging/ScaleType;", "<init>", "()V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CenterOverflowed extends ScaleType {
        public static final CenterOverflowed INSTANCE = new CenterOverflowed();

        private CenterOverflowed() {
            super(null);
        }
    }
}
