package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.core.app.FrameMetricsAggregator;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetValuationRequestStatusResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002HIBy\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012B{\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u0010\u0010.\u001a\u0004\u0018\u00010\u00102\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010%J\u0010\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010%J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0080\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020+2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0001¢\u0006\u0002\bGR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b*\u0010,R\u0011\u0010-\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b-\u0010,¨\u0006J"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;", "", "dlVrId", "", "vrStatus", "", "feeCalcErrorType", "vehValDate", "Lkotlinx/datetime/LocalDateTime;", "tlId", "tlIdShortName", "cashValue", "", "salvageValue", "valuationOutputReports", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOutputReport;", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDlVrId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVrStatus", "()Ljava/lang/String;", "getFeeCalcErrorType", "getVehValDate$annotations", "()V", "getVehValDate", "()Lkotlinx/datetime/LocalDateTime;", "getTlId", "getTlIdShortName", "getCashValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSalvageValue", "getValuationOutputReports", "()Ljava/util/List;", "isSubmitted", "", "()Z", "isValued", "getReportByType", "reportType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationReportType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetValuationRequestStatusResponse {
    private final Double cashValue;
    private final Long dlVrId;
    private final String feeCalcErrorType;
    private final Double salvageValue;
    private final String tlId;
    private final String tlIdShortName;
    private final List<ValuationOutputReport> valuationOutputReports;
    private final LocalDateTime vehValDate;
    private final String vrStatus;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetValuationRequestStatusResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetValuationRequestStatusResponse._childSerializers$_anonymous_$0();
        }
    })};

    public GetValuationRequestStatusResponse() {
        this((Long) null, (String) null, (String) null, (LocalDateTime) null, (String) null, (String) null, (Double) null, (Double) null, (List) null, FrameMetricsAggregator.EVERY_DURATION, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(ValuationOutputReport$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetValuationRequestStatusResponse copy$default(GetValuationRequestStatusResponse getValuationRequestStatusResponse, Long l, String str, String str2, LocalDateTime localDateTime, String str3, String str4, Double d, Double d2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = getValuationRequestStatusResponse.dlVrId;
        }
        if ((i & 2) != 0) {
            str = getValuationRequestStatusResponse.vrStatus;
        }
        if ((i & 4) != 0) {
            str2 = getValuationRequestStatusResponse.feeCalcErrorType;
        }
        if ((i & 8) != 0) {
            localDateTime = getValuationRequestStatusResponse.vehValDate;
        }
        if ((i & 16) != 0) {
            str3 = getValuationRequestStatusResponse.tlId;
        }
        if ((i & 32) != 0) {
            str4 = getValuationRequestStatusResponse.tlIdShortName;
        }
        if ((i & 64) != 0) {
            d = getValuationRequestStatusResponse.cashValue;
        }
        if ((i & 128) != 0) {
            d2 = getValuationRequestStatusResponse.salvageValue;
        }
        if ((i & 256) != 0) {
            list = getValuationRequestStatusResponse.valuationOutputReports;
        }
        Double d3 = d2;
        List list2 = list;
        String str5 = str4;
        Double d4 = d;
        String str6 = str3;
        String str7 = str2;
        return getValuationRequestStatusResponse.copy(l, str, str7, localDateTime, str6, str5, d4, d3, list2);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getVehValDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getDlVrId() {
        return this.dlVrId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVrStatus() {
        return this.vrStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFeeCalcErrorType() {
        return this.feeCalcErrorType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getVehValDate() {
        return this.vehValDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTlId() {
        return this.tlId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTlIdShortName() {
        return this.tlIdShortName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getCashValue() {
        return this.cashValue;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getSalvageValue() {
        return this.salvageValue;
    }

    public final List<ValuationOutputReport> component9() {
        return this.valuationOutputReports;
    }

    public final GetValuationRequestStatusResponse copy(Long dlVrId, String vrStatus, String feeCalcErrorType, LocalDateTime vehValDate, String tlId, String tlIdShortName, Double cashValue, Double salvageValue, List<ValuationOutputReport> valuationOutputReports) {
        return new GetValuationRequestStatusResponse(dlVrId, vrStatus, feeCalcErrorType, vehValDate, tlId, tlIdShortName, cashValue, salvageValue, valuationOutputReports);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetValuationRequestStatusResponse)) {
            return false;
        }
        GetValuationRequestStatusResponse getValuationRequestStatusResponse = (GetValuationRequestStatusResponse) other;
        return Intrinsics.areEqual(this.dlVrId, getValuationRequestStatusResponse.dlVrId) && Intrinsics.areEqual(this.vrStatus, getValuationRequestStatusResponse.vrStatus) && Intrinsics.areEqual(this.feeCalcErrorType, getValuationRequestStatusResponse.feeCalcErrorType) && Intrinsics.areEqual(this.vehValDate, getValuationRequestStatusResponse.vehValDate) && Intrinsics.areEqual(this.tlId, getValuationRequestStatusResponse.tlId) && Intrinsics.areEqual(this.tlIdShortName, getValuationRequestStatusResponse.tlIdShortName) && Intrinsics.areEqual((Object) this.cashValue, (Object) getValuationRequestStatusResponse.cashValue) && Intrinsics.areEqual((Object) this.salvageValue, (Object) getValuationRequestStatusResponse.salvageValue) && Intrinsics.areEqual(this.valuationOutputReports, getValuationRequestStatusResponse.valuationOutputReports);
    }

    public int hashCode() {
        Long l = this.dlVrId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.vrStatus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.feeCalcErrorType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.vehValDate;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str3 = this.tlId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tlIdShortName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.cashValue;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.salvageValue;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        List<ValuationOutputReport> list = this.valuationOutputReports;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetValuationRequestStatusResponse(dlVrId=" + this.dlVrId + ", vrStatus=" + this.vrStatus + ", feeCalcErrorType=" + this.feeCalcErrorType + ", vehValDate=" + this.vehValDate + ", tlId=" + this.tlId + ", tlIdShortName=" + this.tlIdShortName + ", cashValue=" + this.cashValue + ", salvageValue=" + this.salvageValue + ", valuationOutputReports=" + this.valuationOutputReports + ")";
    }

    /* JADX INFO: compiled from: GetValuationRequestStatusResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetValuationRequestStatusResponse> serializer() {
            return GetValuationRequestStatusResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetValuationRequestStatusResponse(int i, Long l, String str, String str2, LocalDateTime localDateTime, String str3, String str4, Double d, Double d2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.dlVrId = null;
        } else {
            this.dlVrId = l;
        }
        if ((i & 2) == 0) {
            this.vrStatus = null;
        } else {
            this.vrStatus = str;
        }
        if ((i & 4) == 0) {
            this.feeCalcErrorType = null;
        } else {
            this.feeCalcErrorType = str2;
        }
        if ((i & 8) == 0) {
            this.vehValDate = null;
        } else {
            this.vehValDate = localDateTime;
        }
        if ((i & 16) == 0) {
            this.tlId = null;
        } else {
            this.tlId = str3;
        }
        if ((i & 32) == 0) {
            this.tlIdShortName = null;
        } else {
            this.tlIdShortName = str4;
        }
        if ((i & 64) == 0) {
            this.cashValue = null;
        } else {
            this.cashValue = d;
        }
        if ((i & 128) == 0) {
            this.salvageValue = null;
        } else {
            this.salvageValue = d2;
        }
        if ((i & 256) == 0) {
            this.valuationOutputReports = null;
        } else {
            this.valuationOutputReports = list;
        }
    }

    public GetValuationRequestStatusResponse(Long l, String str, String str2, LocalDateTime localDateTime, String str3, String str4, Double d, Double d2, List<ValuationOutputReport> list) {
        this.dlVrId = l;
        this.vrStatus = str;
        this.feeCalcErrorType = str2;
        this.vehValDate = localDateTime;
        this.tlId = str3;
        this.tlIdShortName = str4;
        this.cashValue = d;
        this.salvageValue = d2;
        this.valuationOutputReports = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(GetValuationRequestStatusResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.dlVrId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.dlVrId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.vrStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.vrStatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.feeCalcErrorType != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.feeCalcErrorType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.vehValDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.vehValDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.tlId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.tlId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.tlIdShortName != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.tlIdShortName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.cashValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, DoubleSerializer.INSTANCE, self.cashValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.salvageValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.salvageValue);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.valuationOutputReports == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.valuationOutputReports);
    }

    public /* synthetic */ GetValuationRequestStatusResponse(Long l, String str, String str2, LocalDateTime localDateTime, String str3, String str4, Double d, Double d2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : localDateTime, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : d, (i & 128) != 0 ? null : d2, (i & 256) != 0 ? null : list);
    }

    public final Long getDlVrId() {
        return this.dlVrId;
    }

    public final String getVrStatus() {
        return this.vrStatus;
    }

    public final String getFeeCalcErrorType() {
        return this.feeCalcErrorType;
    }

    public final LocalDateTime getVehValDate() {
        return this.vehValDate;
    }

    public final String getTlId() {
        return this.tlId;
    }

    public final String getTlIdShortName() {
        return this.tlIdShortName;
    }

    public final Double getCashValue() {
        return this.cashValue;
    }

    public final Double getSalvageValue() {
        return this.salvageValue;
    }

    public final List<ValuationOutputReport> getValuationOutputReports() {
        return this.valuationOutputReports;
    }

    public final boolean isSubmitted() {
        String upperCase;
        String str = this.vrStatus;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return Intrinsics.areEqual(upperCase, "SUBMITTED");
    }

    public final boolean isValued() {
        String upperCase;
        String str = this.vrStatus;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return Intrinsics.areEqual(upperCase, "PROCESSED") && this.dlVrId != null;
    }

    public final ValuationOutputReport getReportByType(ValuationReportType reportType) {
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        List<ValuationOutputReport> list = this.valuationOutputReports;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((ValuationOutputReport) obj2).getReportType(), reportType.getType())) {
                obj = obj2;
                break;
            }
        }
        return (ValuationOutputReport) obj;
    }
}
