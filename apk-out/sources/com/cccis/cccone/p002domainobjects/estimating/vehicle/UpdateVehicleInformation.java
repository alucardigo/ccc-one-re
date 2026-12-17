package com.cccis.cccone.p002domainobjects.estimating.vehicle;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UpdateVehicleInformation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001BÃ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010*¨\u0006+"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/vehicle/UpdateVehicleInformation;", "", "exteriorColor", "", "exteriorTrim", "fuelIndicatorValue", "", "interiorColor", "exteriorPaintCode", "license", "licenseExpDate", "mileageIn", "mileageOut", "productionDate", RemoteConfigConstants.ResponseFieldKey.STATE, "damage", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleDamageInfo;", "vin", "vinMessage", "vinDecodeError", "", "isVehicleDecodedFromVin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleDamageInfo;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getExteriorColor", "()Ljava/lang/String;", "getExteriorTrim", "getFuelIndicatorValue", "()Ljava/lang/Number;", "getInteriorColor", "getExteriorPaintCode", "getLicense", "getLicenseExpDate", "getMileageIn", "getMileageOut", "getProductionDate", "getState", "getDamage", "()Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleDamageInfo;", "getVin", "getVinMessage", "getVinDecodeError", "()Z", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdateVehicleInformation {
    private final VehicleDamageInfo damage;
    private final String exteriorColor;
    private final String exteriorPaintCode;
    private final String exteriorTrim;
    private final Number fuelIndicatorValue;
    private final String interiorColor;
    private final boolean isVehicleDecodedFromVin;
    private final String license;
    private final String licenseExpDate;
    private final Number mileageIn;
    private final Number mileageOut;
    private final String productionDate;
    private final String state;
    private final String vin;
    private final boolean vinDecodeError;
    private final String vinMessage;

    public UpdateVehicleInformation() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 65535, null);
    }

    public UpdateVehicleInformation(String str, String str2, Number number, String str3, String str4, String str5, String str6, Number number2, Number number3, String str7, String str8, VehicleDamageInfo vehicleDamageInfo, String str9, String str10, boolean z, boolean z2) {
        this.exteriorColor = str;
        this.exteriorTrim = str2;
        this.fuelIndicatorValue = number;
        this.interiorColor = str3;
        this.exteriorPaintCode = str4;
        this.license = str5;
        this.licenseExpDate = str6;
        this.mileageIn = number2;
        this.mileageOut = number3;
        this.productionDate = str7;
        this.state = str8;
        this.damage = vehicleDamageInfo;
        this.vin = str9;
        this.vinMessage = str10;
        this.vinDecodeError = z;
        this.isVehicleDecodedFromVin = z2;
    }

    public /* synthetic */ UpdateVehicleInformation(String str, String str2, Number number, String str3, String str4, String str5, String str6, Number number2, Number number3, String str7, String str8, VehicleDamageInfo vehicleDamageInfo, String str9, String str10, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : number, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : number2, (i & 256) != 0 ? null : number3, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : vehicleDamageInfo, (i & 4096) != 0 ? null : str9, (i & 8192) == 0 ? str10 : null, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? true : z2);
    }

    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    public final String getExteriorTrim() {
        return this.exteriorTrim;
    }

    public final Number getFuelIndicatorValue() {
        return this.fuelIndicatorValue;
    }

    public final String getInteriorColor() {
        return this.interiorColor;
    }

    public final String getExteriorPaintCode() {
        return this.exteriorPaintCode;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getLicenseExpDate() {
        return this.licenseExpDate;
    }

    public final Number getMileageIn() {
        return this.mileageIn;
    }

    public final Number getMileageOut() {
        return this.mileageOut;
    }

    public final String getProductionDate() {
        return this.productionDate;
    }

    public final String getState() {
        return this.state;
    }

    public final VehicleDamageInfo getDamage() {
        return this.damage;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getVinMessage() {
        return this.vinMessage;
    }

    public final boolean getVinDecodeError() {
        return this.vinDecodeError;
    }

    /* JADX INFO: renamed from: isVehicleDecodedFromVin, reason: from getter */
    public final boolean getIsVehicleDecodedFromVin() {
        return this.isVehicleDecodedFromVin;
    }
}
