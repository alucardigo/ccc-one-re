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

/* JADX INFO: compiled from: FusionAIDetectedBoundingBox.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006+"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox;", "", "x", "", "y", "width", "height", "imageAspectRatio", "<init>", "(FFFFF)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IFFFFFLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getX", "()F", "getY", "getWidth", "getHeight", "getImageAspectRatio", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIDetectedBoundingBox {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float height;
    private final float imageAspectRatio;
    private final float width;
    private final float x;
    private final float y;

    public static /* synthetic */ FusionAIDetectedBoundingBox copy$default(FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f = fusionAIDetectedBoundingBox.x;
        }
        if ((i & 2) != 0) {
            f2 = fusionAIDetectedBoundingBox.y;
        }
        if ((i & 4) != 0) {
            f3 = fusionAIDetectedBoundingBox.width;
        }
        if ((i & 8) != 0) {
            f4 = fusionAIDetectedBoundingBox.height;
        }
        if ((i & 16) != 0) {
            f5 = fusionAIDetectedBoundingBox.imageAspectRatio;
        }
        float f6 = f5;
        float f7 = f3;
        return fusionAIDetectedBoundingBox.copy(f, f2, f7, f4, f6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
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

    public final FusionAIDetectedBoundingBox copy(float x, float y, float width, float height, float imageAspectRatio) {
        return new FusionAIDetectedBoundingBox(x, y, width, height, imageAspectRatio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIDetectedBoundingBox)) {
            return false;
        }
        FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox = (FusionAIDetectedBoundingBox) other;
        return Float.compare(this.x, fusionAIDetectedBoundingBox.x) == 0 && Float.compare(this.y, fusionAIDetectedBoundingBox.y) == 0 && Float.compare(this.width, fusionAIDetectedBoundingBox.width) == 0 && Float.compare(this.height, fusionAIDetectedBoundingBox.height) == 0 && Float.compare(this.imageAspectRatio, fusionAIDetectedBoundingBox.imageAspectRatio) == 0;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.imageAspectRatio);
    }

    public String toString() {
        return "FusionAIDetectedBoundingBox(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ", imageAspectRatio=" + this.imageAspectRatio + ")";
    }

    /* JADX INFO: compiled from: FusionAIDetectedBoundingBox.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIDetectedBoundingBox> serializer() {
            return FusionAIDetectedBoundingBox$$serializer.INSTANCE;
        }
    }

    public FusionAIDetectedBoundingBox(float f, float f2, float f3, float f4, float f5) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.imageAspectRatio = f5;
    }

    public /* synthetic */ FusionAIDetectedBoundingBox(int i, float f, float f2, float f3, float f4, float f5, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, FusionAIDetectedBoundingBox$$serializer.INSTANCE.getDescriptor());
        }
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        if ((i & 16) == 0) {
            this.imageAspectRatio = 0.0f;
        } else {
            this.imageAspectRatio = f5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIDetectedBoundingBox self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeFloatElement(serialDesc, 0, self.x);
        output.encodeFloatElement(serialDesc, 1, self.y);
        output.encodeFloatElement(serialDesc, 2, self.width);
        output.encodeFloatElement(serialDesc, 3, self.height);
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Float.compare(self.imageAspectRatio, 0.0f) == 0) {
            return;
        }
        output.encodeFloatElement(serialDesc, 4, self.imageAspectRatio);
    }

    public /* synthetic */ FusionAIDetectedBoundingBox(float f, float f2, float f3, float f4, float f5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, (i & 16) != 0 ? 0.0f : f5);
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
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
}
