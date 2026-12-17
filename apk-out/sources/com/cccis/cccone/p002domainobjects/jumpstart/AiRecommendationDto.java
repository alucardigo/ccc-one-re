package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006%"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendationDto;", "Landroid/os/Parcelable;", "isRecommended", "", "probability", "", "threshold", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)V", "rec", "Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendation;", "(Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendation;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProbability", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getThreshold", "toDomainObject", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendationDto;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AiRecommendationDto implements Parcelable {
    public static final Parcelable.Creator<AiRecommendationDto> CREATOR = new Creator();
    private final Boolean isRecommended;
    private final Double probability;
    private final Double threshold;

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AiRecommendationDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AiRecommendationDto createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AiRecommendationDto(boolValueOf, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AiRecommendationDto[] newArray(int i) {
            return new AiRecommendationDto[i];
        }
    }

    public static /* synthetic */ AiRecommendationDto copy$default(AiRecommendationDto aiRecommendationDto, Boolean bool, Double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = aiRecommendationDto.isRecommended;
        }
        if ((i & 2) != 0) {
            d = aiRecommendationDto.probability;
        }
        if ((i & 4) != 0) {
            d2 = aiRecommendationDto.threshold;
        }
        return aiRecommendationDto.copy(bool, d, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsRecommended() {
        return this.isRecommended;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getProbability() {
        return this.probability;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getThreshold() {
        return this.threshold;
    }

    public final AiRecommendationDto copy(Boolean isRecommended, Double probability, Double threshold) {
        return new AiRecommendationDto(isRecommended, probability, threshold);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiRecommendationDto)) {
            return false;
        }
        AiRecommendationDto aiRecommendationDto = (AiRecommendationDto) other;
        return Intrinsics.areEqual(this.isRecommended, aiRecommendationDto.isRecommended) && Intrinsics.areEqual((Object) this.probability, (Object) aiRecommendationDto.probability) && Intrinsics.areEqual((Object) this.threshold, (Object) aiRecommendationDto.threshold);
    }

    public int hashCode() {
        Boolean bool = this.isRecommended;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d = this.probability;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.threshold;
        return iHashCode2 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "AiRecommendationDto(isRecommended=" + this.isRecommended + ", probability=" + this.probability + ", threshold=" + this.threshold + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isRecommended;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Double d = this.probability;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.threshold;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
    }

    public AiRecommendationDto(Boolean bool, Double d, Double d2) {
        this.isRecommended = bool;
        this.probability = d;
        this.threshold = d2;
    }

    public final Boolean isRecommended() {
        return this.isRecommended;
    }

    public final Double getProbability() {
        return this.probability;
    }

    public final Double getThreshold() {
        return this.threshold;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiRecommendationDto(AiRecommendation rec) {
        this(rec.getIsRecommended(), rec.getProbability(), rec.getThreshold());
        Intrinsics.checkNotNullParameter(rec, "rec");
    }

    public final AiRecommendation toDomainObject() {
        return new AiRecommendation(this.isRecommended, this.probability, this.threshold);
    }
}
