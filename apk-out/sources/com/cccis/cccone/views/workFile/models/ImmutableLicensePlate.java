package com.cccis.cccone.views.workFile.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.OffsetDateTime;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: ImmutableModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;", "", ConditionData.NUMBER_VALUE, "", "expirationDate", "Lorg/threeten/bp/OffsetDateTime;", "stateCode", "<init>", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "getExpirationDate", "()Lorg/threeten/bp/OffsetDateTime;", "getStateCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImmutableLicensePlate {
    public static final int $stable = 8;
    private final OffsetDateTime expirationDate;
    private final String number;
    private final String stateCode;

    public static /* synthetic */ ImmutableLicensePlate copy$default(ImmutableLicensePlate immutableLicensePlate, String str, OffsetDateTime offsetDateTime, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = immutableLicensePlate.number;
        }
        if ((i & 2) != 0) {
            offsetDateTime = immutableLicensePlate.expirationDate;
        }
        if ((i & 4) != 0) {
            str2 = immutableLicensePlate.stateCode;
        }
        return immutableLicensePlate.copy(str, offsetDateTime, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OffsetDateTime getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    public final ImmutableLicensePlate copy(String number, OffsetDateTime expirationDate, String stateCode) {
        return new ImmutableLicensePlate(number, expirationDate, stateCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImmutableLicensePlate)) {
            return false;
        }
        ImmutableLicensePlate immutableLicensePlate = (ImmutableLicensePlate) other;
        return Intrinsics.areEqual(this.number, immutableLicensePlate.number) && Intrinsics.areEqual(this.expirationDate, immutableLicensePlate.expirationDate) && Intrinsics.areEqual(this.stateCode, immutableLicensePlate.stateCode);
    }

    public int hashCode() {
        String str = this.number;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        OffsetDateTime offsetDateTime = this.expirationDate;
        int iHashCode2 = (iHashCode + (offsetDateTime == null ? 0 : offsetDateTime.hashCode())) * 31;
        String str2 = this.stateCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ImmutableLicensePlate(number=" + this.number + ", expirationDate=" + this.expirationDate + ", stateCode=" + this.stateCode + ")";
    }

    public ImmutableLicensePlate(String str, OffsetDateTime offsetDateTime, String str2) {
        this.number = str;
        this.expirationDate = offsetDateTime;
        this.stateCode = str2;
    }

    public final String getNumber() {
        return this.number;
    }

    public final OffsetDateTime getExpirationDate() {
        return this.expirationDate;
    }

    public final String getStateCode() {
        return this.stateCode;
    }
}
