package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinDecodeVehicle+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toStandardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "Lcom/cccis/cccone/domainobjects/VinDecodeVehicle;", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VinDecodeVehicle_ExtKt {
    public static final StandardVehicle toStandardVehicle(VinDecodeVehicle vinDecodeVehicle) {
        Intrinsics.checkNotNullParameter(vinDecodeVehicle, "<this>");
        String str = vinDecodeVehicle.cccRefID;
        int i = vinDecodeVehicle.year;
        String str2 = vinDecodeVehicle.makeName;
        String str3 = vinDecodeVehicle.makeCode;
        String str4 = vinDecodeVehicle.modelName;
        String str5 = vinDecodeVehicle.modelNumber;
        String str6 = vinDecodeVehicle.modelCode;
        String str7 = vinDecodeVehicle.bodyStyleName;
        String str8 = vinDecodeVehicle.bodyStyleCode;
        String str9 = vinDecodeVehicle.engineName;
        String str10 = vinDecodeVehicle.engineCode;
        String str11 = vinDecodeVehicle.regionCode;
        String str12 = vinDecodeVehicle.motorChapterID;
        String str13 = vinDecodeVehicle.motorSubID;
        String str14 = vinDecodeVehicle.stdVehOptCod;
        return new StandardVehicle(str, Integer.valueOf(i), str2, str3, str4, str5, str6, str7, str8, str9, str10, vinDecodeVehicle.vehicleType, str11, str12, str13, null, null, null, null, null, null, null, str14, null, null, 29327360, null);
    }
}
