package com.cccis.cccone.p002domainobjects.vehicle;

import com.cccis.cccone.p002domainobjects.Vehicle;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: StandardVehicle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B£\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\n\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0003H\u0016J\b\u0010G\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010*R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b7\u0010%R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b8\u0010%R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b9\u0010%R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010#R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010#R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b?\u0010%R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010A¨\u0006K"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "standardVehicleId", "", "year", "", "makeName", "makeCode", "modelName", "modelNumber", "modelCode", "bodyStyleName", "bodyStyleCode", "engineName", "engineCode", "typeCode", "regionCode", "motorChapterId", "motorSubId", "description", "partMakeFlags", "partModelFlags", "partEngineFlags", "frameSheetList", "", "Lcom/cccis/cccone/domainobjects/vehicle/FrameSheet;", "origin", "optionPackageIds", "optionGroupCode", "cccChapterId", "regionValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "getStandardVehicleId", "()Ljava/lang/String;", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMakeName", "getMakeCode", "setMakeCode", "(Ljava/lang/String;)V", "getModelName", "getModelNumber", "getModelCode", "getBodyStyleName", "getBodyStyleCode", "getEngineName", "getEngineCode", "getTypeCode", "getRegionCode", "getMotorChapterId", "getMotorSubId", "getDescription", "getPartMakeFlags", "getPartModelFlags", "getPartEngineFlags", "getFrameSheetList", "()Ljava/util/List;", "getOrigin", "getOptionPackageIds", "getOptionGroupCode", "getCccChapterId", "getRegionValue", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVehicleMakeCode", "setVehicleMakeCode", "", "value", "vehicleDescription", "toVehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vin", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StandardVehicle implements ITrimVehicle {
    private final String bodyStyleCode;
    private final String bodyStyleName;
    private final Integer cccChapterId;
    private final String description;
    private final String engineCode;
    private final String engineName;
    private final List<FrameSheet> frameSheetList;
    private String makeCode;
    private final String makeName;
    private final String modelCode;
    private final String modelName;
    private final String modelNumber;
    private final String motorChapterId;
    private final String motorSubId;
    private final String optionGroupCode;
    private final List<Integer> optionPackageIds;
    private final String origin;
    private final Integer partEngineFlags;
    private final Integer partMakeFlags;
    private final Integer partModelFlags;
    private final String regionCode;
    private final Long regionValue;
    private final String standardVehicleId;
    private final String typeCode;
    private final Integer year;

    public StandardVehicle(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num2, Integer num3, Integer num4, List<FrameSheet> list, String str16, List<Integer> list2, String str17, Integer num5, Long l) {
        this.standardVehicleId = str;
        this.year = num;
        this.makeName = str2;
        this.makeCode = str3;
        this.modelName = str4;
        this.modelNumber = str5;
        this.modelCode = str6;
        this.bodyStyleName = str7;
        this.bodyStyleCode = str8;
        this.engineName = str9;
        this.engineCode = str10;
        this.typeCode = str11;
        this.regionCode = str12;
        this.motorChapterId = str13;
        this.motorSubId = str14;
        this.description = str15;
        this.partMakeFlags = num2;
        this.partModelFlags = num3;
        this.partEngineFlags = num4;
        this.frameSheetList = list;
        this.origin = str16;
        this.optionPackageIds = list2;
        this.optionGroupCode = str17;
        this.cccChapterId = num5;
        this.regionValue = l;
    }

    public /* synthetic */ StandardVehicle(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num2, Integer num3, Integer num4, List list, String str16, List list2, String str17, Integer num5, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, str2, (i & 8) != 0 ? "" : str3, str4, str5, str6, str7, str8, (i & 512) != 0 ? "" : str9, str10, str11, str12, str13, str14, (32768 & i) != 0 ? null : str15, (65536 & i) != 0 ? null : num2, (131072 & i) != 0 ? null : num3, (262144 & i) != 0 ? null : num4, (524288 & i) != 0 ? null : list, (1048576 & i) != 0 ? null : str16, (2097152 & i) != 0 ? null : list2, str17, (8388608 & i) != 0 ? null : num5, (i & 16777216) != 0 ? null : l);
    }

    public final String getStandardVehicleId() {
        return this.standardVehicleId;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final String getMakeName() {
        return this.makeName;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final void setMakeCode(String str) {
        this.makeCode = str;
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

    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    public final String getBodyStyleCode() {
        return this.bodyStyleCode;
    }

    public final String getEngineName() {
        return this.engineName;
    }

    public final String getEngineCode() {
        return this.engineCode;
    }

    public final String getTypeCode() {
        return this.typeCode;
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

    public final String getDescription() {
        return this.description;
    }

    public final Integer getPartMakeFlags() {
        return this.partMakeFlags;
    }

    public final Integer getPartModelFlags() {
        return this.partModelFlags;
    }

    public final Integer getPartEngineFlags() {
        return this.partEngineFlags;
    }

    public final List<FrameSheet> getFrameSheetList() {
        return this.frameSheetList;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final List<Integer> getOptionPackageIds() {
        return this.optionPackageIds;
    }

    public final String getOptionGroupCode() {
        return this.optionGroupCode;
    }

    public final Integer getCccChapterId() {
        return this.cccChapterId;
    }

    public final Long getRegionValue() {
        return this.regionValue;
    }

    @Override // com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle
    public String getVehicleMakeCode() {
        return this.makeCode;
    }

    @Override // com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle
    public void setVehicleMakeCode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.makeCode = value;
    }

    @Override // com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle
    public String vehicleDescription() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%d %s %s", Arrays.copyOf(new Object[]{this.year, this.makeCode, this.modelName}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle
    public String engineName() {
        String str = this.engineName;
        return str == null ? "" : str;
    }

    @Override // com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle
    public Vehicle toVehicle(String vin) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Vehicle vehicle = new Vehicle();
        vehicle.year = this.year;
        vehicle.bodyStyleCode = this.bodyStyleCode;
        vehicle.bodyStyleName = this.bodyStyleName;
        vehicle.engineCode = this.engineCode;
        vehicle.engineName = this.engineName;
        vehicle.makeCode = this.makeCode;
        vehicle.makeName = this.makeName;
        vehicle.modelCode = this.modelCode;
        vehicle.modelName = this.modelName;
        vehicle.modelNumber = this.modelNumber;
        vehicle.vin = vin;
        vehicle.cccRefID = this.standardVehicleId;
        vehicle.motorChapterID = this.motorChapterId;
        return vehicle;
    }
}
