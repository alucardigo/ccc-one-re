package com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: LicensePlateData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "", "stateCode", "", "licensePlateNumber", "licensePlateExpirationDate", "Lkotlinx/datetime/LocalDateTime;", "rawText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStateCode", "()Ljava/lang/String;", "getLicensePlateNumber", "getLicensePlateExpirationDate", "()Lkotlinx/datetime/LocalDateTime;", "getRawText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class LicensePlateData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LocalDateTime licensePlateExpirationDate;
    private final String licensePlateNumber;
    private final String rawText;
    private final String stateCode;

    public LicensePlateData() {
        this((String) null, (String) null, (LocalDateTime) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LicensePlateData copy$default(LicensePlateData licensePlateData, String str, String str2, LocalDateTime localDateTime, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = licensePlateData.stateCode;
        }
        if ((i & 2) != 0) {
            str2 = licensePlateData.licensePlateNumber;
        }
        if ((i & 4) != 0) {
            localDateTime = licensePlateData.licensePlateExpirationDate;
        }
        if ((i & 8) != 0) {
            str3 = licensePlateData.rawText;
        }
        return licensePlateData.copy(str, str2, localDateTime, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getLicensePlateExpirationDate() {
        return this.licensePlateExpirationDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRawText() {
        return this.rawText;
    }

    public final LicensePlateData copy(String stateCode, String licensePlateNumber, LocalDateTime licensePlateExpirationDate, String rawText) {
        return new LicensePlateData(stateCode, licensePlateNumber, licensePlateExpirationDate, rawText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LicensePlateData)) {
            return false;
        }
        LicensePlateData licensePlateData = (LicensePlateData) other;
        return Intrinsics.areEqual(this.stateCode, licensePlateData.stateCode) && Intrinsics.areEqual(this.licensePlateNumber, licensePlateData.licensePlateNumber) && Intrinsics.areEqual(this.licensePlateExpirationDate, licensePlateData.licensePlateExpirationDate) && Intrinsics.areEqual(this.rawText, licensePlateData.rawText);
    }

    public int hashCode() {
        String str = this.stateCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.licensePlateNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.licensePlateExpirationDate;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str3 = this.rawText;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LicensePlateData(stateCode=" + this.stateCode + ", licensePlateNumber=" + this.licensePlateNumber + ", licensePlateExpirationDate=" + this.licensePlateExpirationDate + ", rawText=" + this.rawText + ")";
    }

    /* JADX INFO: compiled from: LicensePlateData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<LicensePlateData> serializer() {
            return LicensePlateData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LicensePlateData(int i, String str, String str2, LocalDateTime localDateTime, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.stateCode = null;
        } else {
            this.stateCode = str;
        }
        if ((i & 2) == 0) {
            this.licensePlateNumber = null;
        } else {
            this.licensePlateNumber = str2;
        }
        if ((i & 4) == 0) {
            this.licensePlateExpirationDate = null;
        } else {
            this.licensePlateExpirationDate = localDateTime;
        }
        if ((i & 8) == 0) {
            this.rawText = null;
        } else {
            this.rawText = str3;
        }
    }

    public LicensePlateData(String str, String str2, LocalDateTime localDateTime, String str3) {
        this.stateCode = str;
        this.licensePlateNumber = str2;
        this.licensePlateExpirationDate = localDateTime;
        this.rawText = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(LicensePlateData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.stateCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.stateCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.licensePlateNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.licensePlateNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.licensePlateExpirationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LocalDateTimeSerializer.INSTANCE, self.licensePlateExpirationDate);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.rawText == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.rawText);
    }

    public /* synthetic */ LicensePlateData(String str, String str2, LocalDateTime localDateTime, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : localDateTime, (i & 8) != 0 ? null : str3);
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final String getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    public final LocalDateTime getLicensePlateExpirationDate() {
        return this.licensePlateExpirationDate;
    }

    public final String getRawText() {
        return this.rawText;
    }
}
