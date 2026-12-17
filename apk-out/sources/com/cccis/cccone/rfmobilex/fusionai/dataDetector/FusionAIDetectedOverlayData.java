package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData$$serializer;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAIDetectedOverlayData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLBi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011Bo\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u00105\u001a\u0004\u0018\u00010\tJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Jk\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0014\u0010?\u001a\u00020\u00032\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010A\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010B\u001a\u00020\tHÖ\u0081\u0004J%\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0001¢\u0006\u0002\bJR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001eR\u0013\u0010&\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001eR\u0013\u0010(\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR\u0013\u0010*\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001eR\u0013\u0010,\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001eR\u0013\u0010.\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b/\u0010\u001eR\u0013\u00100\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u0006M"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;", "", "shouldDisplayBoundingBox", "", "boundingBox", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox;", "plate", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "licensePlateExpirationMonth", "", "licensePlateExpirationYear", "odometer", "fuel", "titleCharConfidences", "", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/CharacterConfidence;", "<init>", "(ZLcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getShouldDisplayBoundingBox", "()Z", "getBoundingBox", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedBoundingBox;", "getPlate", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "getLicensePlateExpirationMonth", "()Ljava/lang/String;", "getLicensePlateExpirationYear", "getOdometer", "getFuel", "getTitleCharConfidences", "()Ljava/util/List;", "formattedLicensePlate", "getFormattedLicensePlate", "formattedPlateNumber", "getFormattedPlateNumber", "formattedStateCode", "getFormattedStateCode", "formattedExpirationMonth", "getFormattedExpirationMonth", "genericDetectedValue", "getGenericDetectedValue", "displayText", "getDisplayText", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "getKind", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "displayCharConfidences", "renderedText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIDetectedOverlayData {
    private final FusionAIDetectedBoundingBox boundingBox;
    private final String fuel;
    private final String licensePlateExpirationMonth;
    private final String licensePlateExpirationYear;
    private final String odometer;
    private final LicensePlateData plate;
    private final boolean shouldDisplayBoundingBox;
    private final List<CharacterConfidence> titleCharConfidences;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIDetectedOverlayData._childSerializers$_anonymous_();
        }
    })};

    public FusionAIDetectedOverlayData() {
        this(false, (FusionAIDetectedBoundingBox) null, (LicensePlateData) null, (String) null, (String) null, (String) null, (String) null, (List) null, 255, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(CharacterConfidence$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAIDetectedOverlayData copy$default(FusionAIDetectedOverlayData fusionAIDetectedOverlayData, boolean z, FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox, LicensePlateData licensePlateData, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fusionAIDetectedOverlayData.shouldDisplayBoundingBox;
        }
        if ((i & 2) != 0) {
            fusionAIDetectedBoundingBox = fusionAIDetectedOverlayData.boundingBox;
        }
        if ((i & 4) != 0) {
            licensePlateData = fusionAIDetectedOverlayData.plate;
        }
        if ((i & 8) != 0) {
            str = fusionAIDetectedOverlayData.licensePlateExpirationMonth;
        }
        if ((i & 16) != 0) {
            str2 = fusionAIDetectedOverlayData.licensePlateExpirationYear;
        }
        if ((i & 32) != 0) {
            str3 = fusionAIDetectedOverlayData.odometer;
        }
        if ((i & 64) != 0) {
            str4 = fusionAIDetectedOverlayData.fuel;
        }
        if ((i & 128) != 0) {
            list = fusionAIDetectedOverlayData.titleCharConfidences;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str2;
        String str7 = str3;
        return fusionAIDetectedOverlayData.copy(z, fusionAIDetectedBoundingBox, licensePlateData, str, str6, str7, str5, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldDisplayBoundingBox() {
        return this.shouldDisplayBoundingBox;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FusionAIDetectedBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LicensePlateData getPlate() {
        return this.plate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLicensePlateExpirationMonth() {
        return this.licensePlateExpirationMonth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLicensePlateExpirationYear() {
        return this.licensePlateExpirationYear;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOdometer() {
        return this.odometer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFuel() {
        return this.fuel;
    }

    public final List<CharacterConfidence> component8() {
        return this.titleCharConfidences;
    }

    public final FusionAIDetectedOverlayData copy(boolean shouldDisplayBoundingBox, FusionAIDetectedBoundingBox boundingBox, LicensePlateData plate, String licensePlateExpirationMonth, String licensePlateExpirationYear, String odometer, String fuel, List<CharacterConfidence> titleCharConfidences) {
        Intrinsics.checkNotNullParameter(titleCharConfidences, "titleCharConfidences");
        return new FusionAIDetectedOverlayData(shouldDisplayBoundingBox, boundingBox, plate, licensePlateExpirationMonth, licensePlateExpirationYear, odometer, fuel, titleCharConfidences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIDetectedOverlayData)) {
            return false;
        }
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData = (FusionAIDetectedOverlayData) other;
        return this.shouldDisplayBoundingBox == fusionAIDetectedOverlayData.shouldDisplayBoundingBox && Intrinsics.areEqual(this.boundingBox, fusionAIDetectedOverlayData.boundingBox) && Intrinsics.areEqual(this.plate, fusionAIDetectedOverlayData.plate) && Intrinsics.areEqual(this.licensePlateExpirationMonth, fusionAIDetectedOverlayData.licensePlateExpirationMonth) && Intrinsics.areEqual(this.licensePlateExpirationYear, fusionAIDetectedOverlayData.licensePlateExpirationYear) && Intrinsics.areEqual(this.odometer, fusionAIDetectedOverlayData.odometer) && Intrinsics.areEqual(this.fuel, fusionAIDetectedOverlayData.fuel) && Intrinsics.areEqual(this.titleCharConfidences, fusionAIDetectedOverlayData.titleCharConfidences);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.shouldDisplayBoundingBox) * 31;
        FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox = this.boundingBox;
        int iHashCode2 = (iHashCode + (fusionAIDetectedBoundingBox == null ? 0 : fusionAIDetectedBoundingBox.hashCode())) * 31;
        LicensePlateData licensePlateData = this.plate;
        int iHashCode3 = (iHashCode2 + (licensePlateData == null ? 0 : licensePlateData.hashCode())) * 31;
        String str = this.licensePlateExpirationMonth;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.licensePlateExpirationYear;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.odometer;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fuel;
        return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.titleCharConfidences.hashCode();
    }

    public String toString() {
        return "FusionAIDetectedOverlayData(shouldDisplayBoundingBox=" + this.shouldDisplayBoundingBox + ", boundingBox=" + this.boundingBox + ", plate=" + this.plate + ", licensePlateExpirationMonth=" + this.licensePlateExpirationMonth + ", licensePlateExpirationYear=" + this.licensePlateExpirationYear + ", odometer=" + this.odometer + ", fuel=" + this.fuel + ", titleCharConfidences=" + this.titleCharConfidences + ")";
    }

    /* JADX INFO: compiled from: FusionAIDetectedOverlayData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIDetectedOverlayData> serializer() {
            return FusionAIDetectedOverlayData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIDetectedOverlayData(int i, boolean z, FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox, LicensePlateData licensePlateData, String str, String str2, String str3, String str4, List list, SerializationConstructorMarker serializationConstructorMarker) {
        this.shouldDisplayBoundingBox = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.boundingBox = null;
        } else {
            this.boundingBox = fusionAIDetectedBoundingBox;
        }
        if ((i & 4) == 0) {
            this.plate = null;
        } else {
            this.plate = licensePlateData;
        }
        if ((i & 8) == 0) {
            this.licensePlateExpirationMonth = null;
        } else {
            this.licensePlateExpirationMonth = str;
        }
        if ((i & 16) == 0) {
            this.licensePlateExpirationYear = null;
        } else {
            this.licensePlateExpirationYear = str2;
        }
        if ((i & 32) == 0) {
            this.odometer = null;
        } else {
            this.odometer = str3;
        }
        if ((i & 64) == 0) {
            this.fuel = null;
        } else {
            this.fuel = str4;
        }
        if ((i & 128) == 0) {
            this.titleCharConfidences = CollectionsKt.emptyList();
        } else {
            this.titleCharConfidences = list;
        }
    }

    public FusionAIDetectedOverlayData(boolean z, FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox, LicensePlateData licensePlateData, String str, String str2, String str3, String str4, List<CharacterConfidence> titleCharConfidences) {
        Intrinsics.checkNotNullParameter(titleCharConfidences, "titleCharConfidences");
        this.shouldDisplayBoundingBox = z;
        this.boundingBox = fusionAIDetectedBoundingBox;
        this.plate = licensePlateData;
        this.licensePlateExpirationMonth = str;
        this.licensePlateExpirationYear = str2;
        this.odometer = str3;
        this.fuel = str4;
        this.titleCharConfidences = titleCharConfidences;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIDetectedOverlayData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.shouldDisplayBoundingBox) {
            output.encodeBooleanElement(serialDesc, 0, self.shouldDisplayBoundingBox);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.boundingBox != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, FusionAIDetectedBoundingBox$$serializer.INSTANCE, self.boundingBox);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.plate != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LicensePlateData$$serializer.INSTANCE, self.plate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.licensePlateExpirationMonth != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.licensePlateExpirationMonth);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.licensePlateExpirationYear != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.licensePlateExpirationYear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.odometer != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.odometer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.fuel != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.fuel);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && Intrinsics.areEqual(self.titleCharConfidences, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.titleCharConfidences);
    }

    public final boolean getShouldDisplayBoundingBox() {
        return this.shouldDisplayBoundingBox;
    }

    public final FusionAIDetectedBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final LicensePlateData getPlate() {
        return this.plate;
    }

    public final String getLicensePlateExpirationMonth() {
        return this.licensePlateExpirationMonth;
    }

    public final String getLicensePlateExpirationYear() {
        return this.licensePlateExpirationYear;
    }

    public final String getOdometer() {
        return this.odometer;
    }

    public final String getFuel() {
        return this.fuel;
    }

    public /* synthetic */ FusionAIDetectedOverlayData(boolean z, FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox, LicensePlateData licensePlateData, String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : fusionAIDetectedBoundingBox, (i & 4) != 0 ? null : licensePlateData, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<CharacterConfidence> getTitleCharConfidences() {
        return this.titleCharConfidences;
    }

    public final String getFormattedLicensePlate() {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{getFormattedPlateNumber(), getFormattedStateCode()});
        if (listListOfNotNull.isEmpty()) {
            listListOfNotNull = null;
        }
        if (listListOfNotNull != null) {
            return CollectionsKt.joinToString$default(listListOfNotNull, ServerSentEventKt.SPACE, null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public final String getFormattedPlateNumber() {
        String licensePlateNumber;
        String string;
        LicensePlateData licensePlateData = this.plate;
        if (licensePlateData != null && (licensePlateNumber = licensePlateData.getLicensePlateNumber()) != null && (string = StringsKt.trim((CharSequence) licensePlateNumber).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            }
        }
        return null;
    }

    public final String getFormattedStateCode() {
        String stateCode;
        String string;
        LicensePlateData licensePlateData = this.plate;
        if (licensePlateData != null && (stateCode = licensePlateData.getStateCode()) != null && (string = StringsKt.trim((CharSequence) stateCode).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            }
        }
        return null;
    }

    public final String getFormattedExpirationMonth() {
        String str = this.licensePlateExpirationMonth;
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String getGenericDetectedValue() {
        String str = this.odometer;
        if (str == null) {
            str = this.fuel;
        }
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String getDisplayText() {
        String upperCase;
        String upperCase2;
        String str = this.odometer;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        String str2 = this.fuel;
        if (str2 != null) {
            upperCase2 = str2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        } else {
            upperCase2 = null;
        }
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{upperCase, upperCase2, getFormattedLicensePlate()});
        if (listListOfNotNull.isEmpty()) {
            listListOfNotNull = null;
        }
        if (listListOfNotNull != null) {
            return CollectionsKt.joinToString$default(listListOfNotNull, " / ", null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public final DetectorKind getKind() {
        if (this.plate != null) {
            return DetectorKind.LICENSE_PLATE;
        }
        if (this.odometer != null) {
            return DetectorKind.ODOMETER;
        }
        if (this.fuel != null) {
            return DetectorKind.FUEL;
        }
        return null;
    }

    public final List<CharacterConfidence> displayCharConfidences(String renderedText) {
        if (this.titleCharConfidences.isEmpty() || renderedText == null || this.titleCharConfidences.size() != renderedText.length()) {
            return null;
        }
        return this.titleCharConfidences;
    }
}
