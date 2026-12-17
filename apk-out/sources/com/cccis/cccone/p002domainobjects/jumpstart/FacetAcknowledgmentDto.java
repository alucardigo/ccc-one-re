package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0006\u0010\u0017\u001a\u00020\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0014\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgmentDto;", "Landroid/os/Parcelable;", "type", "", "value", "universalKey", "", "locationId", "useLocation", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Z)V", "act", "Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgment;", "(Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgment;)V", "getType", "()Ljava/lang/String;", "getValue", "getUniversalKey", "()Ljava/lang/Number;", "getLocationId", "getUseLocation", "()Z", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FacetAcknowledgmentDto implements Parcelable {
    public static final Parcelable.Creator<FacetAcknowledgmentDto> CREATOR = new Creator();
    private final String locationId;
    private final String type;
    private final Number universalKey;
    private final boolean useLocation;
    private final String value;

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FacetAcknowledgmentDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FacetAcknowledgmentDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FacetAcknowledgmentDto(parcel.readString(), parcel.readString(), (Number) parcel.readSerializable(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FacetAcknowledgmentDto[] newArray(int i) {
            return new FacetAcknowledgmentDto[i];
        }
    }

    public static /* synthetic */ FacetAcknowledgmentDto copy$default(FacetAcknowledgmentDto facetAcknowledgmentDto, String str, String str2, Number number, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facetAcknowledgmentDto.type;
        }
        if ((i & 2) != 0) {
            str2 = facetAcknowledgmentDto.value;
        }
        if ((i & 4) != 0) {
            number = facetAcknowledgmentDto.universalKey;
        }
        if ((i & 8) != 0) {
            str3 = facetAcknowledgmentDto.locationId;
        }
        if ((i & 16) != 0) {
            z = facetAcknowledgmentDto.useLocation;
        }
        boolean z2 = z;
        Number number2 = number;
        return facetAcknowledgmentDto.copy(str, str2, number2, str3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Number getUniversalKey() {
        return this.universalKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUseLocation() {
        return this.useLocation;
    }

    public final FacetAcknowledgmentDto copy(String type, String value, Number universalKey, String locationId, boolean useLocation) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new FacetAcknowledgmentDto(type, value, universalKey, locationId, useLocation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacetAcknowledgmentDto)) {
            return false;
        }
        FacetAcknowledgmentDto facetAcknowledgmentDto = (FacetAcknowledgmentDto) other;
        return Intrinsics.areEqual(this.type, facetAcknowledgmentDto.type) && Intrinsics.areEqual(this.value, facetAcknowledgmentDto.value) && Intrinsics.areEqual(this.universalKey, facetAcknowledgmentDto.universalKey) && Intrinsics.areEqual(this.locationId, facetAcknowledgmentDto.locationId) && this.useLocation == facetAcknowledgmentDto.useLocation;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Number number = this.universalKey;
        int iHashCode3 = (iHashCode2 + (number == null ? 0 : number.hashCode())) * 31;
        String str2 = this.locationId;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.useLocation);
    }

    public String toString() {
        return "FacetAcknowledgmentDto(type=" + this.type + ", value=" + this.value + ", universalKey=" + this.universalKey + ", locationId=" + this.locationId + ", useLocation=" + this.useLocation + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
        dest.writeString(this.value);
        dest.writeSerializable(this.universalKey);
        dest.writeString(this.locationId);
        dest.writeInt(this.useLocation ? 1 : 0);
    }

    public FacetAcknowledgmentDto(String type, String str, Number number, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = str;
        this.universalKey = number;
        this.locationId = str2;
        this.useLocation = z;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public final Number getUniversalKey() {
        return this.universalKey;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final boolean getUseLocation() {
        return this.useLocation;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacetAcknowledgmentDto(FacetAcknowledgment act) {
        this(act.getType(), act.getValue(), act.getUniversalKey(), act.getLocationId(), act.getUseLocation());
        Intrinsics.checkNotNullParameter(act, "act");
    }

    public final FacetAcknowledgment toDomainObject() {
        return new FacetAcknowledgment(this.type, this.value, this.universalKey, this.locationId, this.useLocation);
    }
}
