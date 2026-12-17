package com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss;

import kotlin.Metadata;

/* JADX INFO: compiled from: RFAppPredictionVehicleInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b!\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\r\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010#\u001a\u0004\b&\u0010\"R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017¨\u0006)"}, d2 = {"Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;", "", "chapter", "", "vin", "year", "", "make", "model", "style", "type", "refId", "odometer", "isDrivable", "", "vehicleState", "vehicleZipCode", "airbagDeployed", "primaryPOI", "secondaryPOI", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getChapter", "()Ljava/lang/String;", "getVin", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMake", "getModel", "getStyle", "getType", "getRefId", "getOdometer", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVehicleState", "getVehicleZipCode", "getAirbagDeployed", "getPrimaryPOI", "getSecondaryPOI", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFAppPredictionVehicleInfo {
    private final Boolean airbagDeployed;
    private final String chapter;
    private final Boolean isDrivable;
    private final String make;
    private final String model;
    private final Integer odometer;
    private final String primaryPOI;
    private final String refId;
    private final String secondaryPOI;
    private final String style;
    private final String type;
    private final String vehicleState;
    private final String vehicleZipCode;
    private final String vin;
    private final Integer year;

    public RFAppPredictionVehicleInfo(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, Integer num2, Boolean bool, String str8, String str9, Boolean bool2, String str10, String str11) {
        this.chapter = str;
        this.vin = str2;
        this.year = num;
        this.make = str3;
        this.model = str4;
        this.style = str5;
        this.type = str6;
        this.refId = str7;
        this.odometer = num2;
        this.isDrivable = bool;
        this.vehicleState = str8;
        this.vehicleZipCode = str9;
        this.airbagDeployed = bool2;
        this.primaryPOI = str10;
        this.secondaryPOI = str11;
    }

    public final String getChapter() {
        return this.chapter;
    }

    public final String getVin() {
        return this.vin;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final String getMake() {
        return this.make;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getType() {
        return this.type;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final Integer getOdometer() {
        return this.odometer;
    }

    /* JADX INFO: renamed from: isDrivable, reason: from getter */
    public final Boolean getIsDrivable() {
        return this.isDrivable;
    }

    public final String getVehicleState() {
        return this.vehicleState;
    }

    public final String getVehicleZipCode() {
        return this.vehicleZipCode;
    }

    public final Boolean getAirbagDeployed() {
        return this.airbagDeployed;
    }

    public final String getPrimaryPOI() {
        return this.primaryPOI;
    }

    public final String getSecondaryPOI() {
        return this.secondaryPOI;
    }
}
