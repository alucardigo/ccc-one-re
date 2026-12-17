package com.cccis.cccone.p002domainobjects.estimating.vehicle;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateSelectedVehicle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b#\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018¨\u0006*"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/vehicle/UpdateSelectedVehicle;", "", "vin", "", "standardVehicleId", "typeCode", "year", "", "makeCode", "makeName", "modelName", "modelNumber", "modelCode", "bodyStyleCode", "bodyStyleName", "engineCode", "engineName", "optionGroupCode", "regionCode", "motorChapterId", "motorSubId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVin", "()Ljava/lang/String;", "getStandardVehicleId", "getTypeCode", "getYear", "()Ljava/lang/Number;", "getMakeCode", "getMakeName", "getModelName", "getModelNumber", "getModelCode", "getBodyStyleCode", "getBodyStyleName", "getEngineCode", "getEngineName", "getOptionGroupCode", "getRegionCode", "getMotorChapterId", "getMotorSubId", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdateSelectedVehicle {
    private final String bodyStyleCode;
    private final String bodyStyleName;
    private final String engineCode;
    private final String engineName;
    private final String makeCode;
    private final String makeName;
    private final String modelCode;
    private final String modelName;
    private final String modelNumber;
    private final String motorChapterId;
    private final String motorSubId;
    private final String optionGroupCode;
    private final String regionCode;
    private final String standardVehicleId;
    private final String typeCode;
    private final String vin;
    private final Number year;

    public UpdateSelectedVehicle(String str, String standardVehicleId, String typeCode, Number year, String makeCode, String makeName, String modelName, String str2, String modelCode, String bodyStyleCode, String bodyStyleName, String engineCode, String engineName, String optionGroupCode, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(standardVehicleId, "standardVehicleId");
        Intrinsics.checkNotNullParameter(typeCode, "typeCode");
        Intrinsics.checkNotNullParameter(year, "year");
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        Intrinsics.checkNotNullParameter(makeName, "makeName");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelCode, "modelCode");
        Intrinsics.checkNotNullParameter(bodyStyleCode, "bodyStyleCode");
        Intrinsics.checkNotNullParameter(bodyStyleName, "bodyStyleName");
        Intrinsics.checkNotNullParameter(engineCode, "engineCode");
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(optionGroupCode, "optionGroupCode");
        this.vin = str;
        this.standardVehicleId = standardVehicleId;
        this.typeCode = typeCode;
        this.year = year;
        this.makeCode = makeCode;
        this.makeName = makeName;
        this.modelName = modelName;
        this.modelNumber = str2;
        this.modelCode = modelCode;
        this.bodyStyleCode = bodyStyleCode;
        this.bodyStyleName = bodyStyleName;
        this.engineCode = engineCode;
        this.engineName = engineName;
        this.optionGroupCode = optionGroupCode;
        this.regionCode = str3;
        this.motorChapterId = str4;
        this.motorSubId = str5;
    }

    public /* synthetic */ UpdateSelectedVehicle(String str, String str2, String str3, Number number, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, str3, number, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16);
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getStandardVehicleId() {
        return this.standardVehicleId;
    }

    public final String getTypeCode() {
        return this.typeCode;
    }

    public final Number getYear() {
        return this.year;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final String getMakeName() {
        return this.makeName;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelNumber() {
        return this.modelNumber;
    }

    public final String getModelCode() {
        return this.modelCode;
    }

    public final String getBodyStyleCode() {
        return this.bodyStyleCode;
    }

    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    public final String getEngineCode() {
        return this.engineCode;
    }

    public final String getEngineName() {
        return this.engineName;
    }

    public final String getOptionGroupCode() {
        return this.optionGroupCode;
    }

    public final String getRegionCode() {
        return this.regionCode;
    }

    public final String getMotorChapterId() {
        return this.motorChapterId;
    }

    public final String getMotorSubId() {
        return this.motorSubId;
    }
}
