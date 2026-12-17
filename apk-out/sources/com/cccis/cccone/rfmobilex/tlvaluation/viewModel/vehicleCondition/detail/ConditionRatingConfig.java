package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/ConditionRatingConfig;", "", "rating", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "ratingDescription", "", "ratingCode", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;Ljava/lang/String;Ljava/lang/String;)V", "getRating", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "getRatingDescription", "()Ljava/lang/String;", "getRatingCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConditionRatingConfig {
    private final VehicleConditionRating rating;
    private final String ratingCode;
    private final String ratingDescription;

    public static /* synthetic */ ConditionRatingConfig copy$default(ConditionRatingConfig conditionRatingConfig, VehicleConditionRating vehicleConditionRating, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicleConditionRating = conditionRatingConfig.rating;
        }
        if ((i & 2) != 0) {
            str = conditionRatingConfig.ratingDescription;
        }
        if ((i & 4) != 0) {
            str2 = conditionRatingConfig.ratingCode;
        }
        return conditionRatingConfig.copy(vehicleConditionRating, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VehicleConditionRating getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRatingDescription() {
        return this.ratingDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRatingCode() {
        return this.ratingCode;
    }

    public final ConditionRatingConfig copy(VehicleConditionRating rating, String ratingDescription, String ratingCode) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(ratingDescription, "ratingDescription");
        Intrinsics.checkNotNullParameter(ratingCode, "ratingCode");
        return new ConditionRatingConfig(rating, ratingDescription, ratingCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConditionRatingConfig)) {
            return false;
        }
        ConditionRatingConfig conditionRatingConfig = (ConditionRatingConfig) other;
        return this.rating == conditionRatingConfig.rating && Intrinsics.areEqual(this.ratingDescription, conditionRatingConfig.ratingDescription) && Intrinsics.areEqual(this.ratingCode, conditionRatingConfig.ratingCode);
    }

    public int hashCode() {
        return (((this.rating.hashCode() * 31) + this.ratingDescription.hashCode()) * 31) + this.ratingCode.hashCode();
    }

    public String toString() {
        return "ConditionRatingConfig(rating=" + this.rating + ", ratingDescription=" + this.ratingDescription + ", ratingCode=" + this.ratingCode + ")";
    }

    public ConditionRatingConfig(VehicleConditionRating rating, String ratingDescription, String ratingCode) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(ratingDescription, "ratingDescription");
        Intrinsics.checkNotNullParameter(ratingCode, "ratingCode");
        this.rating = rating;
        this.ratingDescription = ratingDescription;
        this.ratingCode = ratingCode;
    }

    public final VehicleConditionRating getRating() {
        return this.rating;
    }

    public final String getRatingDescription() {
        return this.ratingDescription;
    }

    public final String getRatingCode() {
        return this.ratingCode;
    }
}
