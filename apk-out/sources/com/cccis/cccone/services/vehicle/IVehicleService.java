package com.cccis.cccone.services.vehicle;

import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicleResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IVehicleService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/vehicle/IVehicleService;", "", "getStandardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "standardVehicleId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStandardVehicles", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicleResponse;", "vin", "enableBuildSheet", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVehicleService {
    Object getStandardVehicle(String str, Continuation<? super StandardVehicle> continuation);

    Object getStandardVehicles(String str, boolean z, Continuation<? super StandardVehicleResponse> continuation);

    /* JADX INFO: compiled from: IVehicleService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getStandardVehicles$default(IVehicleService iVehicleService, String str, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStandardVehicles");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return iVehicleService.getStandardVehicles(str, z, continuation);
    }
}
