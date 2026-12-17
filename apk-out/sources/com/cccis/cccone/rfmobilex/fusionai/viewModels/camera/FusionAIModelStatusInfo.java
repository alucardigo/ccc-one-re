package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\fHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;", "", "autoLabelLoaded", "", "yoloxNanoLoaded", "paddleOCRLoaded", "fuelDetectionLoaded", "fuelClassifierLoaded", "isVisible", "<init>", "(ZZZZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAutoLabelLoaded", "()Z", "getYoloxNanoLoaded", "getPaddleOCRLoaded", "getFuelDetectionLoaded", "getFuelClassifierLoaded", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIModelStatusInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean autoLabelLoaded;
    private final boolean fuelClassifierLoaded;
    private final boolean fuelDetectionLoaded;
    private final boolean isVisible;
    private final boolean paddleOCRLoaded;
    private final boolean yoloxNanoLoaded;

    public FusionAIModelStatusInfo() {
        this(false, false, false, false, false, false, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ FusionAIModelStatusInfo copy$default(FusionAIModelStatusInfo fusionAIModelStatusInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fusionAIModelStatusInfo.autoLabelLoaded;
        }
        if ((i & 2) != 0) {
            z2 = fusionAIModelStatusInfo.yoloxNanoLoaded;
        }
        if ((i & 4) != 0) {
            z3 = fusionAIModelStatusInfo.paddleOCRLoaded;
        }
        if ((i & 8) != 0) {
            z4 = fusionAIModelStatusInfo.fuelDetectionLoaded;
        }
        if ((i & 16) != 0) {
            z5 = fusionAIModelStatusInfo.fuelClassifierLoaded;
        }
        if ((i & 32) != 0) {
            z6 = fusionAIModelStatusInfo.isVisible;
        }
        boolean z7 = z5;
        boolean z8 = z6;
        return fusionAIModelStatusInfo.copy(z, z2, z3, z4, z7, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAutoLabelLoaded() {
        return this.autoLabelLoaded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getYoloxNanoLoaded() {
        return this.yoloxNanoLoaded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPaddleOCRLoaded() {
        return this.paddleOCRLoaded;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFuelDetectionLoaded() {
        return this.fuelDetectionLoaded;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFuelClassifierLoaded() {
        return this.fuelClassifierLoaded;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public final FusionAIModelStatusInfo copy(boolean autoLabelLoaded, boolean yoloxNanoLoaded, boolean paddleOCRLoaded, boolean fuelDetectionLoaded, boolean fuelClassifierLoaded, boolean isVisible) {
        return new FusionAIModelStatusInfo(autoLabelLoaded, yoloxNanoLoaded, paddleOCRLoaded, fuelDetectionLoaded, fuelClassifierLoaded, isVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIModelStatusInfo)) {
            return false;
        }
        FusionAIModelStatusInfo fusionAIModelStatusInfo = (FusionAIModelStatusInfo) other;
        return this.autoLabelLoaded == fusionAIModelStatusInfo.autoLabelLoaded && this.yoloxNanoLoaded == fusionAIModelStatusInfo.yoloxNanoLoaded && this.paddleOCRLoaded == fusionAIModelStatusInfo.paddleOCRLoaded && this.fuelDetectionLoaded == fusionAIModelStatusInfo.fuelDetectionLoaded && this.fuelClassifierLoaded == fusionAIModelStatusInfo.fuelClassifierLoaded && this.isVisible == fusionAIModelStatusInfo.isVisible;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.autoLabelLoaded) * 31) + Boolean.hashCode(this.yoloxNanoLoaded)) * 31) + Boolean.hashCode(this.paddleOCRLoaded)) * 31) + Boolean.hashCode(this.fuelDetectionLoaded)) * 31) + Boolean.hashCode(this.fuelClassifierLoaded)) * 31) + Boolean.hashCode(this.isVisible);
    }

    public String toString() {
        return "FusionAIModelStatusInfo(autoLabelLoaded=" + this.autoLabelLoaded + ", yoloxNanoLoaded=" + this.yoloxNanoLoaded + ", paddleOCRLoaded=" + this.paddleOCRLoaded + ", fuelDetectionLoaded=" + this.fuelDetectionLoaded + ", fuelClassifierLoaded=" + this.fuelClassifierLoaded + ", isVisible=" + this.isVisible + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIModelStatusInfo> serializer() {
            return FusionAIModelStatusInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIModelStatusInfo(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.autoLabelLoaded = false;
        } else {
            this.autoLabelLoaded = z;
        }
        if ((i & 2) == 0) {
            this.yoloxNanoLoaded = false;
        } else {
            this.yoloxNanoLoaded = z2;
        }
        if ((i & 4) == 0) {
            this.paddleOCRLoaded = false;
        } else {
            this.paddleOCRLoaded = z3;
        }
        if ((i & 8) == 0) {
            this.fuelDetectionLoaded = false;
        } else {
            this.fuelDetectionLoaded = z4;
        }
        if ((i & 16) == 0) {
            this.fuelClassifierLoaded = false;
        } else {
            this.fuelClassifierLoaded = z5;
        }
        if ((i & 32) == 0) {
            this.isVisible = false;
        } else {
            this.isVisible = z6;
        }
    }

    public FusionAIModelStatusInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.autoLabelLoaded = z;
        this.yoloxNanoLoaded = z2;
        this.paddleOCRLoaded = z3;
        this.fuelDetectionLoaded = z4;
        this.fuelClassifierLoaded = z5;
        this.isVisible = z6;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIModelStatusInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.autoLabelLoaded) {
            output.encodeBooleanElement(serialDesc, 0, self.autoLabelLoaded);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.yoloxNanoLoaded) {
            output.encodeBooleanElement(serialDesc, 1, self.yoloxNanoLoaded);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.paddleOCRLoaded) {
            output.encodeBooleanElement(serialDesc, 2, self.paddleOCRLoaded);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.fuelDetectionLoaded) {
            output.encodeBooleanElement(serialDesc, 3, self.fuelDetectionLoaded);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.fuelClassifierLoaded) {
            output.encodeBooleanElement(serialDesc, 4, self.fuelClassifierLoaded);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isVisible) {
            output.encodeBooleanElement(serialDesc, 5, self.isVisible);
        }
    }

    public /* synthetic */ FusionAIModelStatusInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6);
    }

    public final boolean getAutoLabelLoaded() {
        return this.autoLabelLoaded;
    }

    public final boolean getYoloxNanoLoaded() {
        return this.yoloxNanoLoaded;
    }

    public final boolean getPaddleOCRLoaded() {
        return this.paddleOCRLoaded;
    }

    public final boolean getFuelDetectionLoaded() {
        return this.fuelDetectionLoaded;
    }

    public final boolean getFuelClassifierLoaded() {
        return this.fuelClassifierLoaded;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }
}
