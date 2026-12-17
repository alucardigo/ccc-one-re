package com.cccis.cccone.views.diagnostic.history.scan;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScan.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0016HÆ\u0003JØ\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001¢\u0006\u0002\u0010@J\u0006\u0010A\u001a\u00020\u0003J\u0014\u0010B\u001a\u00020\u00162\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0083\u0004J\n\u0010E\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010-¨\u0006L"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "Landroid/os/Parcelable;", "scanId", "", "ownerName", "", "repairOrderNumber", "vehicleDescription", "scanDateString", "estimatorInitials", "primaryPhotoGuid", "scanDate", "Ljava/util/Date;", "scanTypeDate", "scanTypeName", "scanPhaseName", "scanTitle", "vin", "vehicleYear", "vehicleMake", "vehicleModel", "isEstimator", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getScanId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOwnerName", "()Ljava/lang/String;", "getRepairOrderNumber", "getVehicleDescription", "getScanDateString", "getEstimatorInitials", "getPrimaryPhotoGuid", "getScanDate", "()Ljava/util/Date;", "getScanTypeDate", "getScanTypeName", "getScanPhaseName", "getScanTitle", "getVin", "getVehicleYear", "getVehicleMake", "getVehicleModel", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiagnosticScan implements Parcelable {
    private final String estimatorInitials;
    private final boolean isEstimator;
    private final String ownerName;
    private final String primaryPhotoGuid;
    private final String repairOrderNumber;
    private final Date scanDate;
    private final String scanDateString;
    private final Integer scanId;
    private final String scanPhaseName;
    private final String scanTitle;
    private final String scanTypeDate;
    private final String scanTypeName;
    private final String vehicleDescription;
    private final String vehicleMake;
    private final String vehicleModel;
    private final String vehicleYear;
    private final String vin;
    public static final Parcelable.Creator<DiagnosticScan> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DiagnosticScan.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DiagnosticScan> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiagnosticScan createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DiagnosticScan(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiagnosticScan[] newArray(int i) {
            return new DiagnosticScan[i];
        }
    }

    public static /* synthetic */ DiagnosticScan copy$default(DiagnosticScan diagnosticScan, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Date date, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, int i, Object obj) {
        boolean z2;
        String str15;
        Integer num2 = (i & 1) != 0 ? diagnosticScan.scanId : num;
        String str16 = (i & 2) != 0 ? diagnosticScan.ownerName : str;
        String str17 = (i & 4) != 0 ? diagnosticScan.repairOrderNumber : str2;
        String str18 = (i & 8) != 0 ? diagnosticScan.vehicleDescription : str3;
        String str19 = (i & 16) != 0 ? diagnosticScan.scanDateString : str4;
        String str20 = (i & 32) != 0 ? diagnosticScan.estimatorInitials : str5;
        String str21 = (i & 64) != 0 ? diagnosticScan.primaryPhotoGuid : str6;
        Date date2 = (i & 128) != 0 ? diagnosticScan.scanDate : date;
        String str22 = (i & 256) != 0 ? diagnosticScan.scanTypeDate : str7;
        String str23 = (i & 512) != 0 ? diagnosticScan.scanTypeName : str8;
        String str24 = (i & 1024) != 0 ? diagnosticScan.scanPhaseName : str9;
        String str25 = (i & 2048) != 0 ? diagnosticScan.scanTitle : str10;
        String str26 = (i & 4096) != 0 ? diagnosticScan.vin : str11;
        String str27 = (i & 8192) != 0 ? diagnosticScan.vehicleYear : str12;
        Integer num3 = num2;
        String str28 = (i & 16384) != 0 ? diagnosticScan.vehicleMake : str13;
        String str29 = (i & 32768) != 0 ? diagnosticScan.vehicleModel : str14;
        if ((i & 65536) != 0) {
            str15 = str29;
            z2 = diagnosticScan.isEstimator;
        } else {
            z2 = z;
            str15 = str29;
        }
        return diagnosticScan.copy(num3, str16, str17, str18, str19, str20, str21, date2, str22, str23, str24, str25, str26, str27, str28, str15, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getScanId() {
        return this.scanId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getScanTypeName() {
        return this.scanTypeName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getScanPhaseName() {
        return this.scanPhaseName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getScanTitle() {
        return this.scanTitle;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getVehicleYear() {
        return this.vehicleYear;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsEstimator() {
        return this.isEstimator;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScanDateString() {
        return this.scanDateString;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEstimatorInitials() {
        return this.estimatorInitials;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Date getScanDate() {
        return this.scanDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getScanTypeDate() {
        return this.scanTypeDate;
    }

    public final DiagnosticScan copy(Integer scanId, String ownerName, String repairOrderNumber, String vehicleDescription, String scanDateString, String estimatorInitials, String primaryPhotoGuid, Date scanDate, String scanTypeDate, String scanTypeName, String scanPhaseName, String scanTitle, String vin, String vehicleYear, String vehicleMake, String vehicleModel, boolean isEstimator) {
        return new DiagnosticScan(scanId, ownerName, repairOrderNumber, vehicleDescription, scanDateString, estimatorInitials, primaryPhotoGuid, scanDate, scanTypeDate, scanTypeName, scanPhaseName, scanTitle, vin, vehicleYear, vehicleMake, vehicleModel, isEstimator);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticScan)) {
            return false;
        }
        DiagnosticScan diagnosticScan = (DiagnosticScan) other;
        return Intrinsics.areEqual(this.scanId, diagnosticScan.scanId) && Intrinsics.areEqual(this.ownerName, diagnosticScan.ownerName) && Intrinsics.areEqual(this.repairOrderNumber, diagnosticScan.repairOrderNumber) && Intrinsics.areEqual(this.vehicleDescription, diagnosticScan.vehicleDescription) && Intrinsics.areEqual(this.scanDateString, diagnosticScan.scanDateString) && Intrinsics.areEqual(this.estimatorInitials, diagnosticScan.estimatorInitials) && Intrinsics.areEqual(this.primaryPhotoGuid, diagnosticScan.primaryPhotoGuid) && Intrinsics.areEqual(this.scanDate, diagnosticScan.scanDate) && Intrinsics.areEqual(this.scanTypeDate, diagnosticScan.scanTypeDate) && Intrinsics.areEqual(this.scanTypeName, diagnosticScan.scanTypeName) && Intrinsics.areEqual(this.scanPhaseName, diagnosticScan.scanPhaseName) && Intrinsics.areEqual(this.scanTitle, diagnosticScan.scanTitle) && Intrinsics.areEqual(this.vin, diagnosticScan.vin) && Intrinsics.areEqual(this.vehicleYear, diagnosticScan.vehicleYear) && Intrinsics.areEqual(this.vehicleMake, diagnosticScan.vehicleMake) && Intrinsics.areEqual(this.vehicleModel, diagnosticScan.vehicleModel) && this.isEstimator == diagnosticScan.isEstimator;
    }

    public int hashCode() {
        Integer num = this.scanId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.ownerName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.repairOrderNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicleDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scanDateString;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.estimatorInitials;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.primaryPhotoGuid;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Date date = this.scanDate;
        int iHashCode8 = (iHashCode7 + (date == null ? 0 : date.hashCode())) * 31;
        String str7 = this.scanTypeDate;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.scanTypeName;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.scanPhaseName;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.scanTitle;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.vin;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.vehicleYear;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.vehicleMake;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.vehicleModel;
        return ((iHashCode15 + (str14 != null ? str14.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEstimator);
    }

    public String toString() {
        return "DiagnosticScan(scanId=" + this.scanId + ", ownerName=" + this.ownerName + ", repairOrderNumber=" + this.repairOrderNumber + ", vehicleDescription=" + this.vehicleDescription + ", scanDateString=" + this.scanDateString + ", estimatorInitials=" + this.estimatorInitials + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", scanDate=" + this.scanDate + ", scanTypeDate=" + this.scanTypeDate + ", scanTypeName=" + this.scanTypeName + ", scanPhaseName=" + this.scanPhaseName + ", scanTitle=" + this.scanTitle + ", vin=" + this.vin + ", vehicleYear=" + this.vehicleYear + ", vehicleMake=" + this.vehicleMake + ", vehicleModel=" + this.vehicleModel + ", isEstimator=" + this.isEstimator + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.scanId;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.ownerName);
        dest.writeString(this.repairOrderNumber);
        dest.writeString(this.vehicleDescription);
        dest.writeString(this.scanDateString);
        dest.writeString(this.estimatorInitials);
        dest.writeString(this.primaryPhotoGuid);
        dest.writeSerializable(this.scanDate);
        dest.writeString(this.scanTypeDate);
        dest.writeString(this.scanTypeName);
        dest.writeString(this.scanPhaseName);
        dest.writeString(this.scanTitle);
        dest.writeString(this.vin);
        dest.writeString(this.vehicleYear);
        dest.writeString(this.vehicleMake);
        dest.writeString(this.vehicleModel);
        dest.writeInt(this.isEstimator ? 1 : 0);
    }

    public DiagnosticScan(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Date date, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z) {
        this.scanId = num;
        this.ownerName = str;
        this.repairOrderNumber = str2;
        this.vehicleDescription = str3;
        this.scanDateString = str4;
        this.estimatorInitials = str5;
        this.primaryPhotoGuid = str6;
        this.scanDate = date;
        this.scanTypeDate = str7;
        this.scanTypeName = str8;
        this.scanPhaseName = str9;
        this.scanTitle = str10;
        this.vin = str11;
        this.vehicleYear = str12;
        this.vehicleMake = str13;
        this.vehicleModel = str14;
        this.isEstimator = z;
    }

    public /* synthetic */ DiagnosticScan(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Date date, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, str2, str3, str4, str5, str6, date, str7, str8, str9, str10, str11, str12, str13, str14, (i & 65536) != 0 ? false : z);
    }

    public final Integer getScanId() {
        return this.scanId;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final String getScanDateString() {
        return this.scanDateString;
    }

    public final String getEstimatorInitials() {
        return this.estimatorInitials;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final Date getScanDate() {
        return this.scanDate;
    }

    public final String getScanTypeDate() {
        return this.scanTypeDate;
    }

    public final String getScanTypeName() {
        return this.scanTypeName;
    }

    public final String getScanPhaseName() {
        return this.scanPhaseName;
    }

    public final String getScanTitle() {
        return this.scanTitle;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getVehicleYear() {
        return this.vehicleYear;
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final boolean isEstimator() {
        return this.isEstimator;
    }
}
