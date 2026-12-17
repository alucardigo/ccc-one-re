package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$serializer;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: DetectionContext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u000bH\u0096\u0080\u0004J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "", "imageBytes", "", "classification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "<init>", "([BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImageBytes", "()[B", "getClassification", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getVehicle", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "equals", "", "other", "hashCode", "component1", "component2", "component3", "copy", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class DetectionContext {
    private final AttachmentClassificationType classification;
    private final byte[] imageBytes;
    private final Vehicle vehicle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DetectionContext._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AttachmentClassificationType.INSTANCE.serializer();
    }

    public static /* synthetic */ DetectionContext copy$default(DetectionContext detectionContext, byte[] bArr, AttachmentClassificationType attachmentClassificationType, Vehicle vehicle, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = detectionContext.imageBytes;
        }
        if ((i & 2) != 0) {
            attachmentClassificationType = detectionContext.classification;
        }
        if ((i & 4) != 0) {
            vehicle = detectionContext.vehicle;
        }
        return detectionContext.copy(bArr, attachmentClassificationType, vehicle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getImageBytes() {
        return this.imageBytes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final DetectionContext copy(byte[] imageBytes, AttachmentClassificationType classification, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(classification, "classification");
        return new DetectionContext(imageBytes, classification, vehicle);
    }

    public String toString() {
        return "DetectionContext(imageBytes=" + Arrays.toString(this.imageBytes) + ", classification=" + this.classification + ", vehicle=" + this.vehicle + ")";
    }

    /* JADX INFO: compiled from: DetectionContext.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DetectionContext> serializer() {
            return DetectionContext$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DetectionContext(int i, byte[] bArr, AttachmentClassificationType attachmentClassificationType, Vehicle vehicle, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, DetectionContext$$serializer.INSTANCE.getDescriptor());
        }
        this.imageBytes = bArr;
        this.classification = attachmentClassificationType;
        if ((i & 4) == 0) {
            this.vehicle = null;
        } else {
            this.vehicle = vehicle;
        }
    }

    public DetectionContext(byte[] imageBytes, AttachmentClassificationType classification, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(classification, "classification");
        this.imageBytes = imageBytes;
        this.classification = classification;
        this.vehicle = vehicle;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(DetectionContext self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, ByteArraySerializer.INSTANCE, self.imageBytes);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.classification);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.vehicle == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, Vehicle$$serializer.INSTANCE, self.vehicle);
    }

    public /* synthetic */ DetectionContext(byte[] bArr, AttachmentClassificationType attachmentClassificationType, Vehicle vehicle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, attachmentClassificationType, (i & 4) != 0 ? null : vehicle);
    }

    public final byte[] getImageBytes() {
        return this.imageBytes;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        DetectionContext detectionContext = (DetectionContext) other;
        return Arrays.equals(this.imageBytes, detectionContext.imageBytes) && this.classification == detectionContext.classification && Intrinsics.areEqual(this.vehicle, detectionContext.vehicle);
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.imageBytes) * 31) + this.classification.hashCode()) * 31;
        Vehicle vehicle = this.vehicle;
        return iHashCode + (vehicle != null ? vehicle.hashCode() : 0);
    }
}
