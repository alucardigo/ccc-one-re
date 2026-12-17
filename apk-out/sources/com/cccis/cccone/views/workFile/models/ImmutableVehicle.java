package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.VehicleCondition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.OffsetDateTime;

/* JADX INFO: compiled from: ImmutableModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bE\b\u0087\b\u0018\u00002\u00020\u0001B×\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u000e\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001f\u0010 J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010C\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010D\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010G\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010L\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010R\u001a\u00020\u000eHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0088\u0002\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010VJ\u0014\u0010W\u001a\u00020\u000e2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Y\u001a\u00020\tHÖ\u0081\u0004J\n\u0010Z\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010/\u001a\u0004\b\r\u0010.R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b5\u0010)R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b<\u00101R\u0011\u0010\u001c\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010=R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b?\u00101¨\u0006["}, d2 = {"Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "", "productionDate", "Lorg/threeten/bp/OffsetDateTime;", "licensePlate", "Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;", "mileage", "", "year", "", "primaryPointOfImpact", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "secondaryPointOfImpact", "isDrivable", "", "exteriorColor", "", "interiorColor", "paintCode", "trimCode", "fuelLevel", "condition", "Lcom/cccis/cccone/domainobjects/VehicleCondition;", "makeName", "makeCode", "modelName", "bodyStyleName", "vinNumber", "isVehicleValid", "cccRefID", "typeCode", "<init>", "(Lorg/threeten/bp/OffsetDateTime;Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;Ljava/lang/Long;Ljava/lang/Integer;Lcom/cccis/cccone/domainobjects/PointOfImpact;Lcom/cccis/cccone/domainobjects/PointOfImpact;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainobjects/VehicleCondition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getProductionDate", "()Lorg/threeten/bp/OffsetDateTime;", "getLicensePlate", "()Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;", "getMileage", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrimaryPointOfImpact", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getSecondaryPointOfImpact", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExteriorColor", "()Ljava/lang/String;", "getInteriorColor", "getPaintCode", "getTrimCode", "getFuelLevel", "getCondition", "()Lcom/cccis/cccone/domainobjects/VehicleCondition;", "getMakeName", "getMakeCode", "getModelName", "getBodyStyleName", "getVinNumber", "()Z", "getCccRefID", "getTypeCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Lorg/threeten/bp/OffsetDateTime;Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;Ljava/lang/Long;Ljava/lang/Integer;Lcom/cccis/cccone/domainobjects/PointOfImpact;Lcom/cccis/cccone/domainobjects/PointOfImpact;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainobjects/VehicleCondition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "equals", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImmutableVehicle {
    public static final int $stable = 8;
    private final String bodyStyleName;
    private final String cccRefID;
    private final VehicleCondition condition;
    private final String exteriorColor;
    private final Integer fuelLevel;
    private final String interiorColor;
    private final Boolean isDrivable;
    private final boolean isVehicleValid;
    private final ImmutableLicensePlate licensePlate;
    private final String makeCode;
    private final String makeName;
    private final Long mileage;
    private final String modelName;
    private final String paintCode;
    private final PointOfImpact primaryPointOfImpact;
    private final OffsetDateTime productionDate;
    private final PointOfImpact secondaryPointOfImpact;
    private final String trimCode;
    private final String typeCode;
    private final String vinNumber;
    private final Integer year;

    public static /* synthetic */ ImmutableVehicle copy$default(ImmutableVehicle immutableVehicle, OffsetDateTime offsetDateTime, ImmutableLicensePlate immutableLicensePlate, Long l, Integer num, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, Boolean bool, String str, String str2, String str3, String str4, Integer num2, VehicleCondition vehicleCondition, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, int i, Object obj) {
        String str12;
        String str13;
        OffsetDateTime offsetDateTime2 = (i & 1) != 0 ? immutableVehicle.productionDate : offsetDateTime;
        ImmutableLicensePlate immutableLicensePlate2 = (i & 2) != 0 ? immutableVehicle.licensePlate : immutableLicensePlate;
        Long l2 = (i & 4) != 0 ? immutableVehicle.mileage : l;
        Integer num3 = (i & 8) != 0 ? immutableVehicle.year : num;
        PointOfImpact pointOfImpact3 = (i & 16) != 0 ? immutableVehicle.primaryPointOfImpact : pointOfImpact;
        PointOfImpact pointOfImpact4 = (i & 32) != 0 ? immutableVehicle.secondaryPointOfImpact : pointOfImpact2;
        Boolean bool2 = (i & 64) != 0 ? immutableVehicle.isDrivable : bool;
        String str14 = (i & 128) != 0 ? immutableVehicle.exteriorColor : str;
        String str15 = (i & 256) != 0 ? immutableVehicle.interiorColor : str2;
        String str16 = (i & 512) != 0 ? immutableVehicle.paintCode : str3;
        String str17 = (i & 1024) != 0 ? immutableVehicle.trimCode : str4;
        Integer num4 = (i & 2048) != 0 ? immutableVehicle.fuelLevel : num2;
        VehicleCondition vehicleCondition2 = (i & 4096) != 0 ? immutableVehicle.condition : vehicleCondition;
        String str18 = (i & 8192) != 0 ? immutableVehicle.makeName : str5;
        OffsetDateTime offsetDateTime3 = offsetDateTime2;
        String str19 = (i & 16384) != 0 ? immutableVehicle.makeCode : str6;
        String str20 = (i & 32768) != 0 ? immutableVehicle.modelName : str7;
        String str21 = (i & 65536) != 0 ? immutableVehicle.bodyStyleName : str8;
        String str22 = (i & 131072) != 0 ? immutableVehicle.vinNumber : str9;
        boolean z2 = (i & 262144) != 0 ? immutableVehicle.isVehicleValid : z;
        String str23 = (i & 524288) != 0 ? immutableVehicle.cccRefID : str10;
        if ((i & 1048576) != 0) {
            str13 = str23;
            str12 = immutableVehicle.typeCode;
        } else {
            str12 = str11;
            str13 = str23;
        }
        return immutableVehicle.copy(offsetDateTime3, immutableLicensePlate2, l2, num3, pointOfImpact3, pointOfImpact4, bool2, str14, str15, str16, str17, num4, vehicleCondition2, str18, str19, str20, str21, str22, z2, str13, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OffsetDateTime getProductionDate() {
        return this.productionDate;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPaintCode() {
        return this.paintCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTrimCode() {
        return this.trimCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getFuelLevel() {
        return this.fuelLevel;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final VehicleCondition getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMakeName() {
        return this.makeName;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMakeCode() {
        return this.makeCode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getVinNumber() {
        return this.vinNumber;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsVehicleValid() {
        return this.isVehicleValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImmutableLicensePlate getLicensePlate() {
        return this.licensePlate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getCccRefID() {
        return this.cccRefID;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getTypeCode() {
        return this.typeCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMileage() {
        return this.mileage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PointOfImpact getPrimaryPointOfImpact() {
        return this.primaryPointOfImpact;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PointOfImpact getSecondaryPointOfImpact() {
        return this.secondaryPointOfImpact;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsDrivable() {
        return this.isDrivable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInteriorColor() {
        return this.interiorColor;
    }

    public final ImmutableVehicle copy(OffsetDateTime productionDate, ImmutableLicensePlate licensePlate, Long mileage, Integer year, PointOfImpact primaryPointOfImpact, PointOfImpact secondaryPointOfImpact, Boolean isDrivable, String exteriorColor, String interiorColor, String paintCode, String trimCode, Integer fuelLevel, VehicleCondition condition, String makeName, String makeCode, String modelName, String bodyStyleName, String vinNumber, boolean isVehicleValid, String cccRefID, String typeCode) {
        return new ImmutableVehicle(productionDate, licensePlate, mileage, year, primaryPointOfImpact, secondaryPointOfImpact, isDrivable, exteriorColor, interiorColor, paintCode, trimCode, fuelLevel, condition, makeName, makeCode, modelName, bodyStyleName, vinNumber, isVehicleValid, cccRefID, typeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImmutableVehicle)) {
            return false;
        }
        ImmutableVehicle immutableVehicle = (ImmutableVehicle) other;
        return Intrinsics.areEqual(this.productionDate, immutableVehicle.productionDate) && Intrinsics.areEqual(this.licensePlate, immutableVehicle.licensePlate) && Intrinsics.areEqual(this.mileage, immutableVehicle.mileage) && Intrinsics.areEqual(this.year, immutableVehicle.year) && this.primaryPointOfImpact == immutableVehicle.primaryPointOfImpact && this.secondaryPointOfImpact == immutableVehicle.secondaryPointOfImpact && Intrinsics.areEqual(this.isDrivable, immutableVehicle.isDrivable) && Intrinsics.areEqual(this.exteriorColor, immutableVehicle.exteriorColor) && Intrinsics.areEqual(this.interiorColor, immutableVehicle.interiorColor) && Intrinsics.areEqual(this.paintCode, immutableVehicle.paintCode) && Intrinsics.areEqual(this.trimCode, immutableVehicle.trimCode) && Intrinsics.areEqual(this.fuelLevel, immutableVehicle.fuelLevel) && this.condition == immutableVehicle.condition && Intrinsics.areEqual(this.makeName, immutableVehicle.makeName) && Intrinsics.areEqual(this.makeCode, immutableVehicle.makeCode) && Intrinsics.areEqual(this.modelName, immutableVehicle.modelName) && Intrinsics.areEqual(this.bodyStyleName, immutableVehicle.bodyStyleName) && Intrinsics.areEqual(this.vinNumber, immutableVehicle.vinNumber) && this.isVehicleValid == immutableVehicle.isVehicleValid && Intrinsics.areEqual(this.cccRefID, immutableVehicle.cccRefID) && Intrinsics.areEqual(this.typeCode, immutableVehicle.typeCode);
    }

    public int hashCode() {
        OffsetDateTime offsetDateTime = this.productionDate;
        int iHashCode = (offsetDateTime == null ? 0 : offsetDateTime.hashCode()) * 31;
        ImmutableLicensePlate immutableLicensePlate = this.licensePlate;
        int iHashCode2 = (iHashCode + (immutableLicensePlate == null ? 0 : immutableLicensePlate.hashCode())) * 31;
        Long l = this.mileage;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.year;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        PointOfImpact pointOfImpact = this.primaryPointOfImpact;
        int iHashCode5 = (iHashCode4 + (pointOfImpact == null ? 0 : pointOfImpact.hashCode())) * 31;
        PointOfImpact pointOfImpact2 = this.secondaryPointOfImpact;
        int iHashCode6 = (iHashCode5 + (pointOfImpact2 == null ? 0 : pointOfImpact2.hashCode())) * 31;
        Boolean bool = this.isDrivable;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.exteriorColor;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.interiorColor;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paintCode;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.trimCode;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.fuelLevel;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        VehicleCondition vehicleCondition = this.condition;
        int iHashCode13 = (iHashCode12 + (vehicleCondition == null ? 0 : vehicleCondition.hashCode())) * 31;
        String str5 = this.makeName;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.makeCode;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.modelName;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bodyStyleName;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vinNumber;
        int iHashCode18 = (((iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.isVehicleValid)) * 31;
        String str10 = this.cccRefID;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.typeCode;
        return iHashCode19 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "ImmutableVehicle(productionDate=" + this.productionDate + ", licensePlate=" + this.licensePlate + ", mileage=" + this.mileage + ", year=" + this.year + ", primaryPointOfImpact=" + this.primaryPointOfImpact + ", secondaryPointOfImpact=" + this.secondaryPointOfImpact + ", isDrivable=" + this.isDrivable + ", exteriorColor=" + this.exteriorColor + ", interiorColor=" + this.interiorColor + ", paintCode=" + this.paintCode + ", trimCode=" + this.trimCode + ", fuelLevel=" + this.fuelLevel + ", condition=" + this.condition + ", makeName=" + this.makeName + ", makeCode=" + this.makeCode + ", modelName=" + this.modelName + ", bodyStyleName=" + this.bodyStyleName + ", vinNumber=" + this.vinNumber + ", isVehicleValid=" + this.isVehicleValid + ", cccRefID=" + this.cccRefID + ", typeCode=" + this.typeCode + ")";
    }

    public ImmutableVehicle(OffsetDateTime offsetDateTime, ImmutableLicensePlate immutableLicensePlate, Long l, Integer num, PointOfImpact pointOfImpact, PointOfImpact pointOfImpact2, Boolean bool, String str, String str2, String str3, String str4, Integer num2, VehicleCondition vehicleCondition, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, String str11) {
        this.productionDate = offsetDateTime;
        this.licensePlate = immutableLicensePlate;
        this.mileage = l;
        this.year = num;
        this.primaryPointOfImpact = pointOfImpact;
        this.secondaryPointOfImpact = pointOfImpact2;
        this.isDrivable = bool;
        this.exteriorColor = str;
        this.interiorColor = str2;
        this.paintCode = str3;
        this.trimCode = str4;
        this.fuelLevel = num2;
        this.condition = vehicleCondition;
        this.makeName = str5;
        this.makeCode = str6;
        this.modelName = str7;
        this.bodyStyleName = str8;
        this.vinNumber = str9;
        this.isVehicleValid = z;
        this.cccRefID = str10;
        this.typeCode = str11;
    }

    public final OffsetDateTime getProductionDate() {
        return this.productionDate;
    }

    public final ImmutableLicensePlate getLicensePlate() {
        return this.licensePlate;
    }

    public final Long getMileage() {
        return this.mileage;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final PointOfImpact getPrimaryPointOfImpact() {
        return this.primaryPointOfImpact;
    }

    public final PointOfImpact getSecondaryPointOfImpact() {
        return this.secondaryPointOfImpact;
    }

    public final Boolean isDrivable() {
        return this.isDrivable;
    }

    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    public final String getInteriorColor() {
        return this.interiorColor;
    }

    public final String getPaintCode() {
        return this.paintCode;
    }

    public final String getTrimCode() {
        return this.trimCode;
    }

    public final Integer getFuelLevel() {
        return this.fuelLevel;
    }

    public final VehicleCondition getCondition() {
        return this.condition;
    }

    public final String getMakeName() {
        return this.makeName;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    public final String getVinNumber() {
        return this.vinNumber;
    }

    public final boolean isVehicleValid() {
        return this.isVehicleValid;
    }

    public final String getCccRefID() {
        return this.cccRefID;
    }

    public final String getTypeCode() {
        return this.typeCode;
    }
}
