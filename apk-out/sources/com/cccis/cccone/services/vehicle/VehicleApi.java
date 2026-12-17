package com.cccis.cccone.services.vehicle;

import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicleResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: VehicleApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJJ\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u00072\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0003\u0010\u000e\u001a\u00020\u00072\b\b\u0003\u0010\u000f\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/vehicle/VehicleApi;", "", "getStandardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "versionNumber", "", "standardVehicleId", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStandardVehicles", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicleResponse;", "vin", "buildSheetEnabled", "carrierCode", "claimId", "bsRequestApp", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehicleApi {
    @GET("/api/vehicle/v{versionNumber}/standardvehicles/{standardVehicleId}")
    Object getStandardVehicle(@Path("versionNumber") int i, @Path("standardVehicleId") String str, Continuation<? super StandardVehicle> continuation);

    @GET("/api/vehicle/v{versionNumber}/standardvehicles")
    Object getStandardVehicles(@Path("versionNumber") int i, @Query("vin") String str, @Query("buildSheetsEnabled") String str2, @Query("carrierCode") String str3, @Query("claimId") String str4, @Query("bsRequestApp") String str5, Continuation<? super StandardVehicleResponse> continuation);

    /* JADX INFO: compiled from: VehicleApi.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getStandardVehicle$default(VehicleApi vehicleApi, int i, String str, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStandardVehicle");
        }
        if ((i2 & 1) != 0) {
            i = 3;
        }
        return vehicleApi.getStandardVehicle(i, str, continuation);
    }

    static /* synthetic */ Object getStandardVehicles$default(VehicleApi vehicleApi, int i, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStandardVehicles");
        }
        if ((i2 & 1) != 0) {
            i = 3;
        }
        if ((i2 & 8) != 0) {
            str3 = "C1RF";
        }
        if ((i2 & 16) != 0) {
            str4 = "1";
        }
        if ((i2 & 32) != 0) {
            str5 = "CCCONE_RF_MOB";
        }
        return vehicleApi.getStandardVehicles(i, str, str2, str3, str4, str5, continuation);
    }
}
