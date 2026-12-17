package com.cccis.cccone.services.vehicleOption;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IVehicleOptionsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007JJ\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/vehicleOption/IVehicleOptionsService;", "", "getVehicleOptions", "", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionGroup;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelectedOptions", "", "options", "", "packages", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "userId", "", "repairerId", "", "repairFacilityId", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/WorkFile;JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVehicleOptionsService {
    Object getVehicleOptions(Vehicle vehicle, Continuation<? super List<VehicleOptionGroup>> continuation);

    Object saveSelectedOptions(List<String> list, List<String> list2, WorkFile workFile, long j, int i, int i2, Continuation<? super Unit> continuation);
}
