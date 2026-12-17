package com.cccis.cccone.services.accounts;

import com.cccis.cccone.p002domainobjects.repairer.GetLaborAccountsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: CoreLaborAccountsAPI.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/accounts/CoreLaborAccountsAPI;", "", "getLaborAccounts", "Lcom/cccis/cccone/domainobjects/repairer/GetLaborAccountsResponse;", "versionNumber", "", "userId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CoreLaborAccountsAPI {
    @GET("api/configuration/v{versionNumber}/{userId}/accounts/labor")
    Object getLaborAccounts(@Path("versionNumber") int i, @Path("userId") int i2, Continuation<? super GetLaborAccountsResponse> continuation);

    /* JADX INFO: compiled from: CoreLaborAccountsAPI.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getLaborAccounts$default(CoreLaborAccountsAPI coreLaborAccountsAPI, int i, int i2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLaborAccounts");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return coreLaborAccountsAPI.getLaborAccounts(i, i2, continuation);
    }
}
