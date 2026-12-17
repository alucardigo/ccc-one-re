package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DataDetectorResult;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData$$serializer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eBC\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003JO\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R(\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u00064"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;", "", "detectedOverlayData", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;", "detectedOdometer", "", "detectedLicensePlate", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "detectedFuel", "detectorResults", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;Ljava/lang/String;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDetectedOverlayData", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;", "getDetectedOdometer", "()Ljava/lang/String;", "getDetectedLicensePlate", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "getDetectedFuel", "getDetectorResults$annotations", "()V", "getDetectorResults", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIDetectedData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String detectedFuel;
    private final LicensePlateData detectedLicensePlate;
    private final String detectedOdometer;
    private final FusionAIDetectedOverlayData detectedOverlayData;
    private final Map<AttachmentClassificationType, DataDetectorResult> detectorResults;

    public FusionAIDetectedData() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAIDetectedData copy$default(FusionAIDetectedData fusionAIDetectedData, FusionAIDetectedOverlayData fusionAIDetectedOverlayData, String str, LicensePlateData licensePlateData, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            fusionAIDetectedOverlayData = fusionAIDetectedData.detectedOverlayData;
        }
        if ((i & 2) != 0) {
            str = fusionAIDetectedData.detectedOdometer;
        }
        if ((i & 4) != 0) {
            licensePlateData = fusionAIDetectedData.detectedLicensePlate;
        }
        if ((i & 8) != 0) {
            str2 = fusionAIDetectedData.detectedFuel;
        }
        if ((i & 16) != 0) {
            map = fusionAIDetectedData.detectorResults;
        }
        Map map2 = map;
        LicensePlateData licensePlateData2 = licensePlateData;
        return fusionAIDetectedData.copy(fusionAIDetectedOverlayData, str, licensePlateData2, str2, map2);
    }

    @Transient
    public static /* synthetic */ void getDetectorResults$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FusionAIDetectedOverlayData getDetectedOverlayData() {
        return this.detectedOverlayData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetectedOdometer() {
        return this.detectedOdometer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LicensePlateData getDetectedLicensePlate() {
        return this.detectedLicensePlate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetectedFuel() {
        return this.detectedFuel;
    }

    public final Map<AttachmentClassificationType, DataDetectorResult> component5() {
        return this.detectorResults;
    }

    public final FusionAIDetectedData copy(FusionAIDetectedOverlayData detectedOverlayData, String detectedOdometer, LicensePlateData detectedLicensePlate, String detectedFuel, Map<AttachmentClassificationType, DataDetectorResult> detectorResults) {
        Intrinsics.checkNotNullParameter(detectorResults, "detectorResults");
        return new FusionAIDetectedData(detectedOverlayData, detectedOdometer, detectedLicensePlate, detectedFuel, detectorResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIDetectedData)) {
            return false;
        }
        FusionAIDetectedData fusionAIDetectedData = (FusionAIDetectedData) other;
        return Intrinsics.areEqual(this.detectedOverlayData, fusionAIDetectedData.detectedOverlayData) && Intrinsics.areEqual(this.detectedOdometer, fusionAIDetectedData.detectedOdometer) && Intrinsics.areEqual(this.detectedLicensePlate, fusionAIDetectedData.detectedLicensePlate) && Intrinsics.areEqual(this.detectedFuel, fusionAIDetectedData.detectedFuel) && Intrinsics.areEqual(this.detectorResults, fusionAIDetectedData.detectorResults);
    }

    public int hashCode() {
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData = this.detectedOverlayData;
        int iHashCode = (fusionAIDetectedOverlayData == null ? 0 : fusionAIDetectedOverlayData.hashCode()) * 31;
        String str = this.detectedOdometer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LicensePlateData licensePlateData = this.detectedLicensePlate;
        int iHashCode3 = (iHashCode2 + (licensePlateData == null ? 0 : licensePlateData.hashCode())) * 31;
        String str2 = this.detectedFuel;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.detectorResults.hashCode();
    }

    public String toString() {
        return "FusionAIDetectedData(detectedOverlayData=" + this.detectedOverlayData + ", detectedOdometer=" + this.detectedOdometer + ", detectedLicensePlate=" + this.detectedLicensePlate + ", detectedFuel=" + this.detectedFuel + ", detectorResults=" + this.detectorResults + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIDetectedData> serializer() {
            return FusionAIDetectedData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIDetectedData(int i, FusionAIDetectedOverlayData fusionAIDetectedOverlayData, String str, LicensePlateData licensePlateData, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.detectedOverlayData = null;
        } else {
            this.detectedOverlayData = fusionAIDetectedOverlayData;
        }
        if ((i & 2) == 0) {
            this.detectedOdometer = null;
        } else {
            this.detectedOdometer = str;
        }
        if ((i & 4) == 0) {
            this.detectedLicensePlate = null;
        } else {
            this.detectedLicensePlate = licensePlateData;
        }
        if ((i & 8) == 0) {
            this.detectedFuel = null;
        } else {
            this.detectedFuel = str2;
        }
        this.detectorResults = MapsKt.emptyMap();
    }

    public FusionAIDetectedData(FusionAIDetectedOverlayData fusionAIDetectedOverlayData, String str, LicensePlateData licensePlateData, String str2, Map<AttachmentClassificationType, DataDetectorResult> detectorResults) {
        Intrinsics.checkNotNullParameter(detectorResults, "detectorResults");
        this.detectedOverlayData = fusionAIDetectedOverlayData;
        this.detectedOdometer = str;
        this.detectedLicensePlate = licensePlateData;
        this.detectedFuel = str2;
        this.detectorResults = detectorResults;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIDetectedData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.detectedOverlayData != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, FusionAIDetectedOverlayData$$serializer.INSTANCE, self.detectedOverlayData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.detectedOdometer != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.detectedOdometer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.detectedLicensePlate != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LicensePlateData$$serializer.INSTANCE, self.detectedLicensePlate);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.detectedFuel == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.detectedFuel);
    }

    public final FusionAIDetectedOverlayData getDetectedOverlayData() {
        return this.detectedOverlayData;
    }

    public final String getDetectedOdometer() {
        return this.detectedOdometer;
    }

    public final LicensePlateData getDetectedLicensePlate() {
        return this.detectedLicensePlate;
    }

    public final String getDetectedFuel() {
        return this.detectedFuel;
    }

    public /* synthetic */ FusionAIDetectedData(FusionAIDetectedOverlayData fusionAIDetectedOverlayData, String str, LicensePlateData licensePlateData, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fusionAIDetectedOverlayData, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : licensePlateData, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? MapsKt.emptyMap() : map);
    }

    public final Map<AttachmentClassificationType, DataDetectorResult> getDetectorResults() {
        return this.detectorResults;
    }
}
