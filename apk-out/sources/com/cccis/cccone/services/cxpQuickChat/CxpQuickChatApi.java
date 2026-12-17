package com.cccis.cccone.services.cxpQuickChat;

import com.cccis.cccone.p002domainobjects.CxpQuickChatResponse;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CxpQuickChatService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J^\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0001\u0010\f\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;", "", "getCxpQuickChatLinkAsync", "Lcom/cccis/cccone/domainobjects/CxpQuickChatResponse;", "versionNumber", "", "carrierCode", "", "claimNumber", "user", HeaderNames.SESSION, RemoteConfigConstants.RequestFieldKey.APP_ID, "sn", "name", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CxpQuickChatApi {
    @GET("api/qc/v{versionNumber}/chat/{carrierCode}/{claimNumber}")
    Object getCxpQuickChatLinkAsync(@Path("versionNumber") int i, @Path("carrierCode") String str, @Path("claimNumber") String str2, @Query("user") String str3, @Query(HeaderNames.SESSION) String str4, @Query(RemoteConfigConstants.RequestFieldKey.APP_ID) int i2, @Query("sn") String str5, @Query("name") String str6, Continuation<? super CxpQuickChatResponse> continuation);

    /* JADX INFO: compiled from: CxpQuickChatService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getCxpQuickChatLinkAsync$default(CxpQuickChatApi cxpQuickChatApi, int i, String str, String str2, String str3, String str4, int i2, String str5, String str6, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCxpQuickChatLinkAsync");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        if ((i3 & 32) != 0) {
            i2 = 5;
        }
        return cxpQuickChatApi.getCxpQuickChatLinkAsync(i, str, str2, str3, str4, i2, str5, str6, continuation);
    }
}
