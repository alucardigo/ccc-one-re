package com.cccis.cccone.views.workFile.areas.vehicle;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.Vehicle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleCommon.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\bH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"DEFAULT_VEHICLE_IMAGE", "", "vehicleTypeNameForUPDImage", "", "Lcom/cccis/cccone/domainobjects/Vehicle;", "getVehicleTypeNameForUPDImage", "(Lcom/cccis/cccone/domainobjects/Vehicle;)Ljava/lang/String;", "poiImageResId", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleCommonKt {
    private static final int DEFAULT_VEHICLE_IMAGE = R.drawable.vehicle_car_bw;

    public static final String getVehicleTypeNameForUPDImage(Vehicle vehicle) {
        String str;
        Intrinsics.checkNotNullParameter(vehicle, "<this>");
        String str2 = vehicle.typeCode;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode == 67) {
                str = "C";
            } else {
                if (iHashCode == 80) {
                    if (str2.equals("P")) {
                        return VehicleTypeName.pickup;
                    }
                    return VehicleTypeName.car;
                }
                if (iHashCode != 83) {
                    if (iHashCode == 85) {
                        if (str2.equals("U")) {
                            return VehicleTypeName.suv;
                        }
                        return VehicleTypeName.car;
                    }
                    if (iHashCode == 86 && str2.equals("V")) {
                        return VehicleTypeName.suv;
                    }
                    return VehicleTypeName.car;
                }
                str = "S";
            }
            str2.equals(str);
            return VehicleTypeName.car;
        }
        return VehicleTypeName.car;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        if (r2.equals("S") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        if (r2.equals("C") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005c, code lost:
    
        return com.cccis.cccone.R.drawable.vehicle_car_bw;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int poiImageResId(com.cccis.cccone.views.workFile.models.ImmutableVehicle r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r2 = r2.getTypeCode()
            if (r2 == 0) goto L5d
            int r0 = r2.hashCode()
            r1 = 67
            if (r0 == r1) goto L51
            r1 = 80
            if (r0 == r1) goto L45
            r1 = 83
            if (r0 == r1) goto L3c
            r1 = 85
            if (r0 == r1) goto L30
            r1 = 86
            if (r0 == r1) goto L24
            goto L5d
        L24:
            java.lang.String r0 = "V"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L2d
            goto L5d
        L2d:
            int r2 = com.cccis.cccone.R.drawable.vehicle_van_bw
            return r2
        L30:
            java.lang.String r0 = "U"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L39
            goto L5d
        L39:
            int r2 = com.cccis.cccone.R.drawable.vehicle_suv_bw
            return r2
        L3c:
            java.lang.String r0 = "S"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L5a
            goto L5d
        L45:
            java.lang.String r0 = "P"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L4e
            goto L5d
        L4e:
            int r2 = com.cccis.cccone.R.drawable.vehicle_pickup_bw
            return r2
        L51:
            java.lang.String r0 = "C"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L5a
            goto L5d
        L5a:
            int r2 = com.cccis.cccone.R.drawable.vehicle_car_bw
            return r2
        L5d:
            int r2 = com.cccis.cccone.views.workFile.areas.vehicle.VehicleCommonKt.DEFAULT_VEHICLE_IMAGE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.vehicle.VehicleCommonKt.poiImageResId(com.cccis.cccone.views.workFile.models.ImmutableVehicle):int");
    }
}
