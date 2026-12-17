package com.cccis.cccone.p002domainobjects.vehicle;

import com.cccis.cccone.p002domainobjects.Vehicle;
import kotlin.Metadata;

/* JADX INFO: compiled from: ITrimVehicle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "", "getVehicleMakeCode", "", "setVehicleMakeCode", "", "value", "vehicleDescription", "engineName", "toVehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vin", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITrimVehicle {
    String engineName();

    String getVehicleMakeCode();

    void setVehicleMakeCode(String value);

    Vehicle toVehicle(String vin);

    String vehicleDescription();
}
