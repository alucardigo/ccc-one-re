package com.cccis.cccone.services.estimating;

import com.cccis.cccone.p002domainobjects.estimating.vehicle.TryApplyBuildSheetResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: BuildSheetApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/estimating/BuildSheetApi;", "", "tryApplyBuildSheet", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "versionNumber", "", "sessionId", "", "uuid", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BuildSheetApi {
    @POST("/estimating/v{versionNumber}/{sessionId}/vehicles/inspected/apply-buildsheet")
    Object tryApplyBuildSheet(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, Continuation<? super TryApplyBuildSheetResult> continuation);

    /* JADX INFO: compiled from: BuildSheetApi.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object tryApplyBuildSheet$default(BuildSheetApi buildSheetApi, int i, String str, String str2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryApplyBuildSheet");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return buildSheetApi.tryApplyBuildSheet(i, str, str2, continuation);
    }
}
