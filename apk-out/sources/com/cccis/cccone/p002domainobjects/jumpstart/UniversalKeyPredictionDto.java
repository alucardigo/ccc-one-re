package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartBeginResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001/B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0006\u0010\u001a\u001a\u00020\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011JR\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0005J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0007HÖ\u0081\u0004J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011¨\u00060"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPredictionDto;", "Landroid/os/Parcelable;", "laborHours", "", "universalKey", "", "locationId", "", "damageProbability", "operation", "operationProbability", "<init>", "(Ljava/lang/Double;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)V", "pred", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "(Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;)V", "getLaborHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUniversalKey", "()I", "getLocationId", "()Ljava/lang/String;", "getDamageProbability", "getOperation", "getOperationProbability", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Double;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPredictionDto;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UniversalKeyPredictionDto implements Parcelable {
    private final Double damageProbability;
    private final Double laborHours;
    private final String locationId;
    private final String operation;
    private final Double operationProbability;
    private final int universalKey;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<UniversalKeyPredictionDto> CREATOR = new Creator();

    /* JADX INFO: compiled from: JumpStartBeginResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UniversalKeyPredictionDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalKeyPredictionDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UniversalKeyPredictionDto(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalKeyPredictionDto[] newArray(int i) {
            return new UniversalKeyPredictionDto[i];
        }
    }

    public static /* synthetic */ UniversalKeyPredictionDto copy$default(UniversalKeyPredictionDto universalKeyPredictionDto, Double d, int i, String str, Double d2, String str2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = universalKeyPredictionDto.laborHours;
        }
        if ((i2 & 2) != 0) {
            i = universalKeyPredictionDto.universalKey;
        }
        if ((i2 & 4) != 0) {
            str = universalKeyPredictionDto.locationId;
        }
        if ((i2 & 8) != 0) {
            d2 = universalKeyPredictionDto.damageProbability;
        }
        if ((i2 & 16) != 0) {
            str2 = universalKeyPredictionDto.operation;
        }
        if ((i2 & 32) != 0) {
            d3 = universalKeyPredictionDto.operationProbability;
        }
        String str3 = str2;
        Double d4 = d3;
        return universalKeyPredictionDto.copy(d, i, str, d2, str3, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getLaborHours() {
        return this.laborHours;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUniversalKey() {
        return this.universalKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getDamageProbability() {
        return this.damageProbability;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getOperationProbability() {
        return this.operationProbability;
    }

    public final UniversalKeyPredictionDto copy(Double laborHours, int universalKey, String locationId, Double damageProbability, String operation, Double operationProbability) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new UniversalKeyPredictionDto(laborHours, universalKey, locationId, damageProbability, operation, operationProbability);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalKeyPredictionDto)) {
            return false;
        }
        UniversalKeyPredictionDto universalKeyPredictionDto = (UniversalKeyPredictionDto) other;
        return Intrinsics.areEqual((Object) this.laborHours, (Object) universalKeyPredictionDto.laborHours) && this.universalKey == universalKeyPredictionDto.universalKey && Intrinsics.areEqual(this.locationId, universalKeyPredictionDto.locationId) && Intrinsics.areEqual((Object) this.damageProbability, (Object) universalKeyPredictionDto.damageProbability) && Intrinsics.areEqual(this.operation, universalKeyPredictionDto.operation) && Intrinsics.areEqual((Object) this.operationProbability, (Object) universalKeyPredictionDto.operationProbability);
    }

    public int hashCode() {
        Double d = this.laborHours;
        int iHashCode = (((d == null ? 0 : d.hashCode()) * 31) + Integer.hashCode(this.universalKey)) * 31;
        String str = this.locationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.damageProbability;
        int iHashCode3 = (((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31) + this.operation.hashCode()) * 31;
        Double d3 = this.operationProbability;
        return iHashCode3 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "UniversalKeyPredictionDto(laborHours=" + this.laborHours + ", universalKey=" + this.universalKey + ", locationId=" + this.locationId + ", damageProbability=" + this.damageProbability + ", operation=" + this.operation + ", operationProbability=" + this.operationProbability + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Double d = this.laborHours;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        dest.writeInt(this.universalKey);
        dest.writeString(this.locationId);
        Double d2 = this.damageProbability;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeString(this.operation);
        Double d3 = this.operationProbability;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
    }

    public UniversalKeyPredictionDto(Double d, int i, String str, Double d2, String operation, Double d3) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.laborHours = d;
        this.universalKey = i;
        this.locationId = str;
        this.damageProbability = d2;
        this.operation = operation;
        this.operationProbability = d3;
    }

    public final Double getLaborHours() {
        return this.laborHours;
    }

    public final int getUniversalKey() {
        return this.universalKey;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final Double getDamageProbability() {
        return this.damageProbability;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final Double getOperationProbability() {
        return this.operationProbability;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniversalKeyPredictionDto(UniversalKeyPrediction pred) {
        this(pred.getLaborHours(), pred.getUniversalKey(), pred.getLocationId(), pred.getDamageProbability(), pred.getOperation(), pred.getOperationProbability());
        Intrinsics.checkNotNullParameter(pred, "pred");
    }

    /* JADX INFO: compiled from: JumpStartBeginResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPredictionDto$Companion;", "", "<init>", "()V", "toUKPredictionDtoList", "", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPredictionDto;", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "toUKPredictionDOList", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<UniversalKeyPredictionDto> toUKPredictionDtoList(List<UniversalKeyPrediction> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<UniversalKeyPrediction> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new UniversalKeyPredictionDto((UniversalKeyPrediction) it.next()));
            }
            return arrayList;
        }

        public final List<UniversalKeyPrediction> toUKPredictionDOList(List<UniversalKeyPredictionDto> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<UniversalKeyPredictionDto> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((UniversalKeyPredictionDto) it.next()).toDomainObject());
            }
            return arrayList;
        }
    }

    public final UniversalKeyPrediction toDomainObject() {
        return new UniversalKeyPrediction(this.laborHours, this.universalKey, this.locationId, this.damageProbability, this.operation, this.operationProbability);
    }
}
