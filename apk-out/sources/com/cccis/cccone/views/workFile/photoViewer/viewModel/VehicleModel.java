package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.VehicleCondition;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u00108\u001a\u00020\u0007J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010*\u001a\u0004\b\r\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010#\u001a\u0004\b-\u0010\"R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(¨\u0006>"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/VehicleModel;", "Landroid/os/Parcelable;", "cccRefID", "", "typeCode", "vinNumber", "year", "", "primaryPOI", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "secondaryPOI", "productionDate", "Ljava/util/Date;", "isDrivable", "", "condition", "Lcom/cccis/cccone/domainobjects/VehicleCondition;", "fuelLevel", "interiorColor", "exteriorColor", "trimCode", "paintCode", "licensePlateStateCode", "licensePlateNumber", "mileageIn", "", "licensePlateExpirationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainobjects/PointOfImpact;Lcom/cccis/cccone/domainobjects/PointOfImpact;Ljava/util/Date;Ljava/lang/Boolean;Lcom/cccis/cccone/domainobjects/VehicleCondition;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Date;)V", "getCccRefID", "()Ljava/lang/String;", "getTypeCode", "getVinNumber", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrimaryPOI", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getSecondaryPOI", "getProductionDate", "()Ljava/util/Date;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCondition", "()Lcom/cccis/cccone/domainobjects/VehicleCondition;", "getFuelLevel", "getInteriorColor", "getExteriorColor", "getTrimCode", "getPaintCode", "getLicensePlateStateCode", "getLicensePlateNumber", "getMileageIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLicensePlateExpirationDate", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleModel implements Parcelable {
    private final String cccRefID;
    private final VehicleCondition condition;
    private final String exteriorColor;
    private final Integer fuelLevel;
    private final String interiorColor;
    private final Boolean isDrivable;
    private final Date licensePlateExpirationDate;
    private final String licensePlateNumber;
    private final String licensePlateStateCode;
    private final Long mileageIn;
    private final String paintCode;
    private final PointOfImpact primaryPOI;
    private final Date productionDate;
    private final PointOfImpact secondaryPOI;
    private final String trimCode;
    private final String typeCode;
    private final String vinNumber;
    private final Integer year;
    public static final Parcelable.Creator<VehicleModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VehicleModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VehicleModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VehicleModel createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            PointOfImpact pointOfImpactValueOf = parcel.readInt() == 0 ? null : PointOfImpact.valueOf(parcel.readString());
            PointOfImpact pointOfImpactValueOf2 = parcel.readInt() == 0 ? null : PointOfImpact.valueOf(parcel.readString());
            Date date = (Date) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new VehicleModel(string, string2, string3, numValueOf, pointOfImpactValueOf, pointOfImpactValueOf2, date, boolValueOf, parcel.readInt() == 0 ? null : VehicleCondition.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VehicleModel[] newArray(int i) {
            return new VehicleModel[i];
        }
    }

    public VehicleModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cccRefID);
        dest.writeString(this.typeCode);
        dest.writeString(this.vinNumber);
        Integer num = this.year;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        PointOfImpact pointOfImpact = this.primaryPOI;
        if (pointOfImpact == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(pointOfImpact.name());
        }
        PointOfImpact pointOfImpact2 = this.secondaryPOI;
        if (pointOfImpact2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(pointOfImpact2.name());
        }
        dest.writeSerializable(this.productionDate);
        Boolean bool = this.isDrivable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        VehicleCondition vehicleCondition = this.condition;
        if (vehicleCondition == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(vehicleCondition.name());
        }
        Integer num2 = this.fuelLevel;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.interiorColor);
        dest.writeString(this.exteriorColor);
        dest.writeString(this.trimCode);
        dest.writeString(this.paintCode);
        dest.writeString(this.licensePlateStateCode);
        dest.writeString(this.licensePlateNumber);
        Long l = this.mileageIn;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeSerializable(this.licensePlateExpirationDate);
    }

    public VehicleModel(String str, String str2, String str3, Integer num, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, Date date, Boolean bool, VehicleCondition vehicleCondition, Integer num2, String str4, String str5, String str6, String str7, String str8, String str9, Long l, Date date2) {
        this.cccRefID = str;
        this.typeCode = str2;
        this.vinNumber = str3;
        this.year = num;
        this.primaryPOI = pointOfImpact;
        this.secondaryPOI = pointOfImpact2;
        this.productionDate = date;
        this.isDrivable = bool;
        this.condition = vehicleCondition;
        this.fuelLevel = num2;
        this.interiorColor = str4;
        this.exteriorColor = str5;
        this.trimCode = str6;
        this.paintCode = str7;
        this.licensePlateStateCode = str8;
        this.licensePlateNumber = str9;
        this.mileageIn = l;
        this.licensePlateExpirationDate = date2;
    }

    public /* synthetic */ VehicleModel(String str, String str2, String str3, Integer num, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, Date date, Boolean bool, VehicleCondition vehicleCondition, Integer num2, String str4, String str5, String str6, String str7, String str8, String str9, Long l, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : pointOfImpact, (i & 32) != 0 ? null : pointOfImpact2, (i & 64) != 0 ? null : date, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : vehicleCondition, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : str6, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : str8, (i & 32768) != 0 ? null : str9, (i & 65536) != 0 ? null : l, (i & 131072) != 0 ? null : date2);
    }

    public final String getCccRefID() {
        return this.cccRefID;
    }

    public final String getTypeCode() {
        return this.typeCode;
    }

    public final String getVinNumber() {
        return this.vinNumber;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final PointOfImpact getPrimaryPOI() {
        return this.primaryPOI;
    }

    public final PointOfImpact getSecondaryPOI() {
        return this.secondaryPOI;
    }

    public final Date getProductionDate() {
        return this.productionDate;
    }

    /* JADX INFO: renamed from: isDrivable, reason: from getter */
    public final Boolean getIsDrivable() {
        return this.isDrivable;
    }

    public final VehicleCondition getCondition() {
        return this.condition;
    }

    public final Integer getFuelLevel() {
        return this.fuelLevel;
    }

    public final String getInteriorColor() {
        return this.interiorColor;
    }

    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    public final String getTrimCode() {
        return this.trimCode;
    }

    public final String getPaintCode() {
        return this.paintCode;
    }

    public final String getLicensePlateStateCode() {
        return this.licensePlateStateCode;
    }

    public final String getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    public final Long getMileageIn() {
        return this.mileageIn;
    }

    public final Date getLicensePlateExpirationDate() {
        return this.licensePlateExpirationDate;
    }
}
