package com.cccis.cccone.services.repairerSettings;

import com.cccis.cccone.p002domainobjects.jumpstart.GetRepairerSettingResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: CoreRepairerSettingsAPI.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/repairerSettings/CoreRepairerSettingsAPI;", "", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/jumpstart/GetRepairerSettingResponse;", "versionNumber", "", "id", "userId", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CoreRepairerSettingsAPI {
    @GET("api/repairer-setting/v{versionNumber}/{userId}/repairer/{repairerId}")
    Object getEmployeePayrollInfo(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("userId") int i3, Continuation<? super GetRepairerSettingResponse> continuation);

    /* JADX INFO: compiled from: CoreRepairerSettingsAPI.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getEmployeePayrollInfo$default(CoreRepairerSettingsAPI coreRepairerSettingsAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmployeePayrollInfo");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return coreRepairerSettingsAPI.getEmployeePayrollInfo(i, i2, i3, continuation);
    }
}
