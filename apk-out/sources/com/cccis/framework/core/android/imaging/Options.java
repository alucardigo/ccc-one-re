package com.cccis.framework.core.android.imaging;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/cccis/framework/core/android/imaging/Options;", "", "scaleType", "Lcom/cccis/framework/core/android/imaging/ScaleType;", "placeholder", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lcom/cccis/framework/core/android/imaging/ScaleType;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getScaleType", "()Lcom/cccis/framework/core/android/imaging/ScaleType;", "getPlaceholder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getError", "component1", "component2", "component3", "copy", "(Lcom/cccis/framework/core/android/imaging/ScaleType;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/cccis/framework/core/android/imaging/Options;", "equals", "", "other", "hashCode", "toString", "", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Options {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer error;
    private final Integer placeholder;
    private final ScaleType scaleType;

    public Options() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    public static final Options centerOverflowed() {
        return INSTANCE.centerOverflowed();
    }

    public static /* synthetic */ Options copy$default(Options options, ScaleType scaleType, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            scaleType = options.scaleType;
        }
        if ((i & 2) != 0) {
            num = options.placeholder;
        }
        if ((i & 4) != 0) {
            num2 = options.error;
        }
        return options.copy(scaleType, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScaleType getScaleType() {
        return this.scaleType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getError() {
        return this.error;
    }

    public final Options copy(ScaleType scaleType, Integer placeholder, Integer error) {
        return new Options(scaleType, placeholder, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Options)) {
            return false;
        }
        Options options = (Options) other;
        return Intrinsics.areEqual(this.scaleType, options.scaleType) && Intrinsics.areEqual(this.placeholder, options.placeholder) && Intrinsics.areEqual(this.error, options.error);
    }

    public int hashCode() {
        ScaleType scaleType = this.scaleType;
        int iHashCode = (scaleType == null ? 0 : scaleType.hashCode()) * 31;
        Integer num = this.placeholder;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.error;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "Options(scaleType=" + this.scaleType + ", placeholder=" + this.placeholder + ", error=" + this.error + ")";
    }

    public Options(ScaleType scaleType, Integer num, Integer num2) {
        this.scaleType = scaleType;
        this.placeholder = num;
        this.error = num2;
    }

    public /* synthetic */ Options(ScaleType scaleType, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : scaleType, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2);
    }

    public final ScaleType getScaleType() {
        return this.scaleType;
    }

    public final Integer getPlaceholder() {
        return this.placeholder;
    }

    public final Integer getError() {
        return this.error;
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/cccis/framework/core/android/imaging/Options$Companion;", "", "<init>", "()V", "centerOverflowed", "Lcom/cccis/framework/core/android/imaging/Options;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Options centerOverflowed() {
            return new Options(ScaleType.CenterOverflowed.INSTANCE, null, null, 6, null);
        }
    }
}
