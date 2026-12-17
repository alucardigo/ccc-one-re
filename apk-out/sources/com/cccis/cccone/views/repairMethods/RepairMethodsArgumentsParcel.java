package com.cccis.cccone.views.repairMethods;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jf\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u0006J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u00061"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsArgumentsParcel;", "Landroid/os/Parcelable;", "cccRefId", "", "vin", "year", "", "makeCode", "modelName", "engineName", "workfileId", "", "searchTerm", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getCccRefId", "()Ljava/lang/String;", "getVin", "getYear", "()I", "getMakeCode", "getModelName", "getEngineName", "getWorkfileId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSearchTerm", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/cccis/cccone/views/repairMethods/RepairMethodsArgumentsParcel;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RepairMethodsArgumentsParcel implements Parcelable {
    private final String cccRefId;
    private final String engineName;
    private final String makeCode;
    private final String modelName;
    private final String searchTerm;
    private final String vin;
    private final Long workfileId;
    private final int year;
    public static final Parcelable.Creator<RepairMethodsArgumentsParcel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RepairMethodsActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RepairMethodsArgumentsParcel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RepairMethodsArgumentsParcel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RepairMethodsArgumentsParcel(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RepairMethodsArgumentsParcel[] newArray(int i) {
            return new RepairMethodsArgumentsParcel[i];
        }
    }

    public static /* synthetic */ RepairMethodsArgumentsParcel copy$default(RepairMethodsArgumentsParcel repairMethodsArgumentsParcel, String str, String str2, int i, String str3, String str4, String str5, Long l, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = repairMethodsArgumentsParcel.cccRefId;
        }
        if ((i2 & 2) != 0) {
            str2 = repairMethodsArgumentsParcel.vin;
        }
        if ((i2 & 4) != 0) {
            i = repairMethodsArgumentsParcel.year;
        }
        if ((i2 & 8) != 0) {
            str3 = repairMethodsArgumentsParcel.makeCode;
        }
        if ((i2 & 16) != 0) {
            str4 = repairMethodsArgumentsParcel.modelName;
        }
        if ((i2 & 32) != 0) {
            str5 = repairMethodsArgumentsParcel.engineName;
        }
        if ((i2 & 64) != 0) {
            l = repairMethodsArgumentsParcel.workfileId;
        }
        if ((i2 & 128) != 0) {
            str6 = repairMethodsArgumentsParcel.searchTerm;
        }
        Long l2 = l;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        return repairMethodsArgumentsParcel.copy(str, str2, i, str3, str8, str9, l2, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCccRefId() {
        return this.cccRefId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMakeCode() {
        return this.makeCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEngineName() {
        return this.engineName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public final RepairMethodsArgumentsParcel copy(String cccRefId, String vin, int year, String makeCode, String modelName, String engineName, Long workfileId, String searchTerm) {
        Intrinsics.checkNotNullParameter(cccRefId, "cccRefId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        return new RepairMethodsArgumentsParcel(cccRefId, vin, year, makeCode, modelName, engineName, workfileId, searchTerm);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairMethodsArgumentsParcel)) {
            return false;
        }
        RepairMethodsArgumentsParcel repairMethodsArgumentsParcel = (RepairMethodsArgumentsParcel) other;
        return Intrinsics.areEqual(this.cccRefId, repairMethodsArgumentsParcel.cccRefId) && Intrinsics.areEqual(this.vin, repairMethodsArgumentsParcel.vin) && this.year == repairMethodsArgumentsParcel.year && Intrinsics.areEqual(this.makeCode, repairMethodsArgumentsParcel.makeCode) && Intrinsics.areEqual(this.modelName, repairMethodsArgumentsParcel.modelName) && Intrinsics.areEqual(this.engineName, repairMethodsArgumentsParcel.engineName) && Intrinsics.areEqual(this.workfileId, repairMethodsArgumentsParcel.workfileId) && Intrinsics.areEqual(this.searchTerm, repairMethodsArgumentsParcel.searchTerm);
    }

    public int hashCode() {
        int iHashCode = ((((((this.cccRefId.hashCode() * 31) + this.vin.hashCode()) * 31) + Integer.hashCode(this.year)) * 31) + this.makeCode.hashCode()) * 31;
        String str = this.modelName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.engineName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.workfileId;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.searchTerm;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RepairMethodsArgumentsParcel(cccRefId=" + this.cccRefId + ", vin=" + this.vin + ", year=" + this.year + ", makeCode=" + this.makeCode + ", modelName=" + this.modelName + ", engineName=" + this.engineName + ", workfileId=" + this.workfileId + ", searchTerm=" + this.searchTerm + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cccRefId);
        dest.writeString(this.vin);
        dest.writeInt(this.year);
        dest.writeString(this.makeCode);
        dest.writeString(this.modelName);
        dest.writeString(this.engineName);
        Long l = this.workfileId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.searchTerm);
    }

    public RepairMethodsArgumentsParcel(String cccRefId, String vin, int i, String makeCode, String str, String str2, Long l, String str3) {
        Intrinsics.checkNotNullParameter(cccRefId, "cccRefId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        this.cccRefId = cccRefId;
        this.vin = vin;
        this.year = i;
        this.makeCode = makeCode;
        this.modelName = str;
        this.engineName = str2;
        this.workfileId = l;
        this.searchTerm = str3;
    }

    public final String getCccRefId() {
        return this.cccRefId;
    }

    public final String getVin() {
        return this.vin;
    }

    public final int getYear() {
        return this.year;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getEngineName() {
        return this.engineName;
    }

    public final Long getWorkfileId() {
        return this.workfileId;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }
}
