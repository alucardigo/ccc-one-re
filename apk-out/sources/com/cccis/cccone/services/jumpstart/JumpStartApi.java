package com.cccis.cccone.services.jumpstart;

import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.CentralReviewRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: JumpStartApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J<\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/jumpstart/JumpStartApi;", "", "beginJumpstart", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "versionNumber", "", "sessionId", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDisambiguationQuestions", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "request", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "(ILjava/lang/String;Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateResponse;", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;", "(ILjava/lang/String;Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyCentralReview", "Lretrofit2/Response;", "", "uuid", "Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JumpStartApi {
    @PUT("/estimating/v{versionNumber}/{sessionId}/jumpstart-stp/4-central-review")
    Object applyCentralReview(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, @Body CentralReviewRequest centralReviewRequest, Continuation<? super Response<Unit>> continuation);

    @GET("/estimating/v{versionNumber}/{sessionId}/jumpstart-stp/1-begin")
    Object beginJumpstart(@Path("versionNumber") int i, @Path("sessionId") String str, Continuation<? super JumpStartBeginResponse> continuation);

    @PUT("/estimating/v{versionNumber}/{sessionId}/jumpstart-stp/3-process")
    Object buildEstimate(@Path("versionNumber") int i, @Path("sessionId") String str, @Body BuildEstimateRequest buildEstimateRequest, Continuation<? super BuildEstimateResponse> continuation);

    @PUT("/estimating/v{versionNumber}/{sessionId}/jumpstart-stp/2-continue")
    Object getDisambiguationQuestions(@Path("versionNumber") int i, @Path("sessionId") String str, @Body DisambiguationRequest disambiguationRequest, Continuation<? super DisambiguationResponse> continuation);

    /* JADX INFO: compiled from: JumpStartApi.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object beginJumpstart$default(JumpStartApi jumpStartApi, int i, String str, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: beginJumpstart");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return jumpStartApi.beginJumpstart(i, str, continuation);
    }

    static /* synthetic */ Object getDisambiguationQuestions$default(JumpStartApi jumpStartApi, int i, String str, DisambiguationRequest disambiguationRequest, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDisambiguationQuestions");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return jumpStartApi.getDisambiguationQuestions(i, str, disambiguationRequest, continuation);
    }

    static /* synthetic */ Object buildEstimate$default(JumpStartApi jumpStartApi, int i, String str, BuildEstimateRequest buildEstimateRequest, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildEstimate");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return jumpStartApi.buildEstimate(i, str, buildEstimateRequest, continuation);
    }

    static /* synthetic */ Object applyCentralReview$default(JumpStartApi jumpStartApi, int i, String str, String str2, CentralReviewRequest centralReviewRequest, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyCentralReview");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return jumpStartApi.applyCentralReview(i, str, str2, centralReviewRequest, continuation);
    }
}
