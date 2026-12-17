package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: DetectedBoundingBox.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0006\u0010\u0015\u001a\u00020\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectedBoundingBox;", "", "left", "", "top", "width", "height", "imageAspectRatio", "<init>", "(FFFFF)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IFFFFFLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLeft", "()F", "getTop", "getWidth", "getHeight", "getImageAspectRatio", "isValid", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class DetectedBoundingBox {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float height;
    private final float imageAspectRatio;
    private final float left;
    private final float top;
    private final float width;

    public static /* synthetic */ DetectedBoundingBox copy$default(DetectedBoundingBox detectedBoundingBox, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f = detectedBoundingBox.left;
        }
        if ((i & 2) != 0) {
            f2 = detectedBoundingBox.top;
        }
        if ((i & 4) != 0) {
            f3 = detectedBoundingBox.width;
        }
        if ((i & 8) != 0) {
            f4 = detectedBoundingBox.height;
        }
        if ((i & 16) != 0) {
            f5 = detectedBoundingBox.imageAspectRatio;
        }
        float f6 = f5;
        float f7 = f3;
        return detectedBoundingBox.copy(f, f2, f7, f4, f6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getImageAspectRatio() {
        return this.imageAspectRatio;
    }

    public final DetectedBoundingBox copy(float left, float top, float width, float height, float imageAspectRatio) {
        return new DetectedBoundingBox(left, top, width, height, imageAspectRatio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectedBoundingBox)) {
            return false;
        }
        DetectedBoundingBox detectedBoundingBox = (DetectedBoundingBox) other;
        return Float.compare(this.left, detectedBoundingBox.left) == 0 && Float.compare(this.top, detectedBoundingBox.top) == 0 && Float.compare(this.width, detectedBoundingBox.width) == 0 && Float.compare(this.height, detectedBoundingBox.height) == 0 && Float.compare(this.imageAspectRatio, detectedBoundingBox.imageAspectRatio) == 0;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.imageAspectRatio);
    }

    public String toString() {
        return "DetectedBoundingBox(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ", imageAspectRatio=" + this.imageAspectRatio + ")";
    }

    /* JADX INFO: compiled from: DetectedBoundingBox.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectedBoundingBox$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectedBoundingBox;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DetectedBoundingBox> serializer() {
            return DetectedBoundingBox$$serializer.INSTANCE;
        }
    }

    public DetectedBoundingBox(float f, float f2, float f3, float f4, float f5) {
        this.left = f;
        this.top = f2;
        this.width = f3;
        this.height = f4;
        this.imageAspectRatio = f5;
    }

    public /* synthetic */ DetectedBoundingBox(int i, float f, float f2, float f3, float f4, float f5, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, DetectedBoundingBox$$serializer.INSTANCE.getDescriptor());
        }
        this.left = f;
        this.top = f2;
        this.width = f3;
        this.height = f4;
        if ((i & 16) == 0) {
            this.imageAspectRatio = 0.0f;
        } else {
            this.imageAspectRatio = f5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(DetectedBoundingBox self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeFloatElement(serialDesc, 0, self.left);
        output.encodeFloatElement(serialDesc, 1, self.top);
        output.encodeFloatElement(serialDesc, 2, self.width);
        output.encodeFloatElement(serialDesc, 3, self.height);
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Float.compare(self.imageAspectRatio, 0.0f) == 0) {
            return;
        }
        output.encodeFloatElement(serialDesc, 4, self.imageAspectRatio);
    }

    public /* synthetic */ DetectedBoundingBox(float f, float f2, float f3, float f4, float f5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, (i & 16) != 0 ? 0.0f : f5);
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getImageAspectRatio() {
        return this.imageAspectRatio;
    }

    public final boolean isValid() {
        float f = this.left;
        if (0.0f > f || f > 1.0f) {
            return false;
        }
        float f2 = this.top;
        if (0.0f > f2 || f2 > 1.0f) {
            return false;
        }
        float f3 = this.width;
        if (f3 <= 0.0f) {
            return false;
        }
        float f4 = this.height;
        return f4 > 0.0f && f + f3 <= 1.0f && f2 + f4 <= 1.0f;
    }
}
