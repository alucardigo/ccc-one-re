package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import androidx.core.app.FrameMetricsAggregator;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.fuel.FuelData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.odometer.OdometerData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealTimeDetectionState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\u0086\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0001¢\u0006\u0002\u0010/J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u000206HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/RealTimeDetectionState;", "", "latestResult", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "activeResult", "activeResultTimestampMs", "", "lastKnownOdometer", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/odometer/OdometerData;", "lastKnownLicensePlate", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "lastKnownFuel", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/fuel/FuelData;", "odometerTracker", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;", "licensePlateTracker", "fuelReadingHold", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/odometer/OdometerData;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/fuel/FuelData;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold;)V", "getLatestResult", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "getActiveResult", "getActiveResultTimestampMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastKnownOdometer", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/odometer/OdometerData;", "getLastKnownLicensePlate", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "getLastKnownFuel", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/fuel/FuelData;", "getOdometerTracker", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;", "getLicensePlateTracker", "getFuelReadingHold", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/odometer/OdometerData;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/fuel/FuelData;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold;)Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/RealTimeDetectionState;", "equals", "", "other", "hashCode", "", "toString", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RealTimeDetectionState {
    private final DataDetectorResult activeResult;
    private final Long activeResultTimestampMs;
    private final FuelReadingHold<DataDetectorResult> fuelReadingHold;
    private final FuelData lastKnownFuel;
    private final LicensePlateData lastKnownLicensePlate;
    private final OdometerData lastKnownOdometer;
    private final DataDetectorResult latestResult;
    private final TextVoteTracker<DataDetectorResult> licensePlateTracker;
    private final TextVoteTracker<DataDetectorResult> odometerTracker;

    public RealTimeDetectionState() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RealTimeDetectionState copy$default(RealTimeDetectionState realTimeDetectionState, DataDetectorResult dataDetectorResult, DataDetectorResult dataDetectorResult2, Long l, OdometerData odometerData, LicensePlateData licensePlateData, FuelData fuelData, TextVoteTracker textVoteTracker, TextVoteTracker textVoteTracker2, FuelReadingHold fuelReadingHold, int i, Object obj) {
        if ((i & 1) != 0) {
            dataDetectorResult = realTimeDetectionState.latestResult;
        }
        if ((i & 2) != 0) {
            dataDetectorResult2 = realTimeDetectionState.activeResult;
        }
        if ((i & 4) != 0) {
            l = realTimeDetectionState.activeResultTimestampMs;
        }
        if ((i & 8) != 0) {
            odometerData = realTimeDetectionState.lastKnownOdometer;
        }
        if ((i & 16) != 0) {
            licensePlateData = realTimeDetectionState.lastKnownLicensePlate;
        }
        if ((i & 32) != 0) {
            fuelData = realTimeDetectionState.lastKnownFuel;
        }
        if ((i & 64) != 0) {
            textVoteTracker = realTimeDetectionState.odometerTracker;
        }
        if ((i & 128) != 0) {
            textVoteTracker2 = realTimeDetectionState.licensePlateTracker;
        }
        if ((i & 256) != 0) {
            fuelReadingHold = realTimeDetectionState.fuelReadingHold;
        }
        TextVoteTracker textVoteTracker3 = textVoteTracker2;
        FuelReadingHold fuelReadingHold2 = fuelReadingHold;
        FuelData fuelData2 = fuelData;
        TextVoteTracker textVoteTracker4 = textVoteTracker;
        LicensePlateData licensePlateData2 = licensePlateData;
        Long l2 = l;
        return realTimeDetectionState.copy(dataDetectorResult, dataDetectorResult2, l2, odometerData, licensePlateData2, fuelData2, textVoteTracker4, textVoteTracker3, fuelReadingHold2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DataDetectorResult getLatestResult() {
        return this.latestResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DataDetectorResult getActiveResult() {
        return this.activeResult;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getActiveResultTimestampMs() {
        return this.activeResultTimestampMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OdometerData getLastKnownOdometer() {
        return this.lastKnownOdometer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LicensePlateData getLastKnownLicensePlate() {
        return this.lastKnownLicensePlate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FuelData getLastKnownFuel() {
        return this.lastKnownFuel;
    }

    public final TextVoteTracker<DataDetectorResult> component7() {
        return this.odometerTracker;
    }

    public final TextVoteTracker<DataDetectorResult> component8() {
        return this.licensePlateTracker;
    }

    public final FuelReadingHold<DataDetectorResult> component9() {
        return this.fuelReadingHold;
    }

    public final RealTimeDetectionState copy(DataDetectorResult latestResult, DataDetectorResult activeResult, Long activeResultTimestampMs, OdometerData lastKnownOdometer, LicensePlateData lastKnownLicensePlate, FuelData lastKnownFuel, TextVoteTracker<DataDetectorResult> odometerTracker, TextVoteTracker<DataDetectorResult> licensePlateTracker, FuelReadingHold<DataDetectorResult> fuelReadingHold) {
        Intrinsics.checkNotNullParameter(odometerTracker, "odometerTracker");
        Intrinsics.checkNotNullParameter(licensePlateTracker, "licensePlateTracker");
        Intrinsics.checkNotNullParameter(fuelReadingHold, "fuelReadingHold");
        return new RealTimeDetectionState(latestResult, activeResult, activeResultTimestampMs, lastKnownOdometer, lastKnownLicensePlate, lastKnownFuel, odometerTracker, licensePlateTracker, fuelReadingHold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealTimeDetectionState)) {
            return false;
        }
        RealTimeDetectionState realTimeDetectionState = (RealTimeDetectionState) other;
        return Intrinsics.areEqual(this.latestResult, realTimeDetectionState.latestResult) && Intrinsics.areEqual(this.activeResult, realTimeDetectionState.activeResult) && Intrinsics.areEqual(this.activeResultTimestampMs, realTimeDetectionState.activeResultTimestampMs) && Intrinsics.areEqual(this.lastKnownOdometer, realTimeDetectionState.lastKnownOdometer) && Intrinsics.areEqual(this.lastKnownLicensePlate, realTimeDetectionState.lastKnownLicensePlate) && Intrinsics.areEqual(this.lastKnownFuel, realTimeDetectionState.lastKnownFuel) && Intrinsics.areEqual(this.odometerTracker, realTimeDetectionState.odometerTracker) && Intrinsics.areEqual(this.licensePlateTracker, realTimeDetectionState.licensePlateTracker) && Intrinsics.areEqual(this.fuelReadingHold, realTimeDetectionState.fuelReadingHold);
    }

    public int hashCode() {
        DataDetectorResult dataDetectorResult = this.latestResult;
        int iHashCode = (dataDetectorResult == null ? 0 : dataDetectorResult.hashCode()) * 31;
        DataDetectorResult dataDetectorResult2 = this.activeResult;
        int iHashCode2 = (iHashCode + (dataDetectorResult2 == null ? 0 : dataDetectorResult2.hashCode())) * 31;
        Long l = this.activeResultTimestampMs;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        OdometerData odometerData = this.lastKnownOdometer;
        int iHashCode4 = (iHashCode3 + (odometerData == null ? 0 : odometerData.hashCode())) * 31;
        LicensePlateData licensePlateData = this.lastKnownLicensePlate;
        int iHashCode5 = (iHashCode4 + (licensePlateData == null ? 0 : licensePlateData.hashCode())) * 31;
        FuelData fuelData = this.lastKnownFuel;
        return ((((((iHashCode5 + (fuelData != null ? fuelData.hashCode() : 0)) * 31) + this.odometerTracker.hashCode()) * 31) + this.licensePlateTracker.hashCode()) * 31) + this.fuelReadingHold.hashCode();
    }

    public String toString() {
        return "RealTimeDetectionState(latestResult=" + this.latestResult + ", activeResult=" + this.activeResult + ", activeResultTimestampMs=" + this.activeResultTimestampMs + ", lastKnownOdometer=" + this.lastKnownOdometer + ", lastKnownLicensePlate=" + this.lastKnownLicensePlate + ", lastKnownFuel=" + this.lastKnownFuel + ", odometerTracker=" + this.odometerTracker + ", licensePlateTracker=" + this.licensePlateTracker + ", fuelReadingHold=" + this.fuelReadingHold + ")";
    }

    public RealTimeDetectionState(DataDetectorResult dataDetectorResult, DataDetectorResult dataDetectorResult2, Long l, OdometerData odometerData, LicensePlateData licensePlateData, FuelData fuelData, TextVoteTracker<DataDetectorResult> odometerTracker, TextVoteTracker<DataDetectorResult> licensePlateTracker, FuelReadingHold<DataDetectorResult> fuelReadingHold) {
        Intrinsics.checkNotNullParameter(odometerTracker, "odometerTracker");
        Intrinsics.checkNotNullParameter(licensePlateTracker, "licensePlateTracker");
        Intrinsics.checkNotNullParameter(fuelReadingHold, "fuelReadingHold");
        this.latestResult = dataDetectorResult;
        this.activeResult = dataDetectorResult2;
        this.activeResultTimestampMs = l;
        this.lastKnownOdometer = odometerData;
        this.lastKnownLicensePlate = licensePlateData;
        this.lastKnownFuel = fuelData;
        this.odometerTracker = odometerTracker;
        this.licensePlateTracker = licensePlateTracker;
        this.fuelReadingHold = fuelReadingHold;
    }

    public final DataDetectorResult getLatestResult() {
        return this.latestResult;
    }

    public final DataDetectorResult getActiveResult() {
        return this.activeResult;
    }

    public final Long getActiveResultTimestampMs() {
        return this.activeResultTimestampMs;
    }

    public final OdometerData getLastKnownOdometer() {
        return this.lastKnownOdometer;
    }

    public final LicensePlateData getLastKnownLicensePlate() {
        return this.lastKnownLicensePlate;
    }

    public final FuelData getLastKnownFuel() {
        return this.lastKnownFuel;
    }

    public /* synthetic */ RealTimeDetectionState(DataDetectorResult dataDetectorResult, DataDetectorResult dataDetectorResult2, Long l, OdometerData odometerData, LicensePlateData licensePlateData, FuelData fuelData, TextVoteTracker textVoteTracker, TextVoteTracker textVoteTracker2, FuelReadingHold fuelReadingHold, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dataDetectorResult, (i & 2) != 0 ? null : dataDetectorResult2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : odometerData, (i & 16) != 0 ? null : licensePlateData, (i & 32) != 0 ? null : fuelData, (i & 64) != 0 ? new TextVoteTracker() : textVoteTracker, (i & 128) != 0 ? new TextVoteTracker() : textVoteTracker2, (i & 256) != 0 ? new FuelReadingHold() : fuelReadingHold);
    }

    public final TextVoteTracker<DataDetectorResult> getOdometerTracker() {
        return this.odometerTracker;
    }

    public final TextVoteTracker<DataDetectorResult> getLicensePlateTracker() {
        return this.licensePlateTracker;
    }

    public final FuelReadingHold<DataDetectorResult> getFuelReadingHold() {
        return this.fuelReadingHold;
    }
}
