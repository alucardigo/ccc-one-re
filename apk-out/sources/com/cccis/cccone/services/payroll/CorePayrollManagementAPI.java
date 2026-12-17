package com.cccis.cccone.services.payroll;

import com.cccis.cccone.p002domainobjects.payroll.GetMyPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.PayHistoryByROResult;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateLaborPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateLaborPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateOtherPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateOtherPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetLaborPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetOtherPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetPayRequestsResponse;
import com.cccis.cccone.p002domainobjects.payroll.timecard.GetTimecardSessionByIdResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CorePayrollManagementAPI.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJP\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\u00052\b\b\u0001\u0010\u0015\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0016J,\u0010\u0017\u001a\u00020\u00182\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\bJL\u0010\u0019\u001a\u00020\u001a2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u001b\u001a\u00020\u001c2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\fH§@¢\u0006\u0002\u0010\u001eJ@\u0010\u001f\u001a\u00020 2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0015\u001a\u00020\u0005H§@¢\u0006\u0002\u0010!J,\u0010\"\u001a\u00020#2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010$\u001a\u00020%H§@¢\u0006\u0002\u0010&J,\u0010'\u001a\u00020(2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010$\u001a\u00020)H§@¢\u0006\u0002\u0010*¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/payroll/CorePayrollManagementAPI;", "", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "versionNumber", "", "userId", "workerId", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaysheet", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "paysheetId", "", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimecard", "Lcom/cccis/cccone/domainobjects/payroll/timecard/GetTimecardSessionByIdResponse;", "timeCardSessionId", "getPaysheetPayHistoryByRO", "", "Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;", "repairOrderId", "laborAccountId", "(IIJIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayRequests", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetPayRequestsResponse;", "getOtherPayRequestHistory", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetOtherPayRequestHistoryResponse;", "payRequestType", "", "otherPayRequestId", "(IIIJLjava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLaborPayRequestHistory", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetLaborPayRequestHistoryResponse;", "(IIIJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLaborPayRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayResponse;", "request", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;", "(IILcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postOtherPayRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayResponse;", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;", "(IILcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CorePayrollManagementAPI {
    @GET("api/hr-payroll/v{versionNumber}/{userId}/pay-sheets/{workerId}/my-pay")
    Object getEmployeePayrollInfo(@Path("versionNumber") int i, @Path("userId") int i2, @Path("workerId") int i3, Continuation<? super GetMyPayResponse> continuation);

    @GET("api/hr-payroll/v{versionNumber}/{userId}/labor-pay-requests/{workerId}/histories")
    Object getLaborPayRequestHistory(@Path("versionNumber") int i, @Path("userId") int i2, @Path("workerId") int i3, @Query("repairOrderId") long j, @Query("laborAccountId") int i4, Continuation<? super GetLaborPayRequestHistoryResponse> continuation);

    @GET("api/hr-payroll/v{versionNumber}/{userId}/other-pay-requests/{workerId}/histories")
    Object getOtherPayRequestHistory(@Path("versionNumber") int i, @Path("userId") int i2, @Path("workerId") int i3, @Query("paysheetId") long j, @Query("payRequestType") String str, @Query("otherPayRequestId") Long l, Continuation<? super GetOtherPayRequestHistoryResponse> continuation);

    @GET("api/hr-payroll/v{versionNumber}/{userId}/pay-requests/{paysheetId}")
    Object getPayRequests(@Path("versionNumber") int i, @Path("userId") int i2, @Path("paysheetId") int i3, Continuation<? super GetPayRequestsResponse> continuation);

    @GET("api/hr-payroll/v{versionNumber}/{userId}/pay-sheets/{paysheetId}")
    Object getPaysheet(@Path("versionNumber") int i, @Path("userId") int i2, @Path("paysheetId") long j, Continuation<? super GetPaysheetByIdResponse> continuation);

    @GET("api/hr-payroll/v{versionNumber}/{userId}/pay-sheets/{paysheetId}/ro-pay-history")
    Object getPaysheetPayHistoryByRO(@Path("versionNumber") int i, @Path("userId") int i2, @Path("paysheetId") long j, @Query("workerId") int i3, @Query("repairOrderId") int i4, @Query("laborAccountId") int i5, Continuation<? super List<PayHistoryByROResult>> continuation);

    @GET("api/hr-payroll/v{versionNumber}/{userId}/time-cards/{timeCardSessionId}")
    Object getTimecard(@Path("versionNumber") int i, @Path("userId") int i2, @Path("timeCardSessionId") long j, Continuation<? super GetTimecardSessionByIdResponse> continuation);

    @POST("api/hr-payroll/v{versionNumber}/{userId}/labor-pay-requests")
    Object postLaborPayRequest(@Path("versionNumber") int i, @Path("userId") int i2, @Body CreateLaborPayRequest createLaborPayRequest, Continuation<? super CreateLaborPayResponse> continuation);

    @POST("api/hr-payroll/v{versionNumber}/{userId}/other-pay-requests")
    Object postOtherPayRequest(@Path("versionNumber") int i, @Path("userId") int i2, @Body CreateOtherPayRequest createOtherPayRequest, Continuation<? super CreateOtherPayResponse> continuation);

    /* JADX INFO: compiled from: CorePayrollManagementAPI.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getEmployeePayrollInfo$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmployeePayrollInfo");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getEmployeePayrollInfo(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getPaysheet$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, long j, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaysheet");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getPaysheet(i, i2, j, continuation);
    }

    static /* synthetic */ Object getTimecard$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, long j, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTimecard");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getTimecard(i, i2, j, continuation);
    }

    static /* synthetic */ Object getPaysheetPayHistoryByRO$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, long j, int i3, int i4, int i5, Continuation continuation, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaysheetPayHistoryByRO");
        }
        if ((i6 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getPaysheetPayHistoryByRO(i, i2, j, i3, i4, i5, continuation);
    }

    static /* synthetic */ Object getPayRequests$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayRequests");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getPayRequests(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getOtherPayRequestHistory$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, int i3, long j, String str, Long l, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOtherPayRequestHistory");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getOtherPayRequestHistory(i, i2, i3, j, str, l, continuation);
    }

    static /* synthetic */ Object getLaborPayRequestHistory$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, int i3, long j, int i4, Continuation continuation, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLaborPayRequestHistory");
        }
        if ((i5 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.getLaborPayRequestHistory(i, i2, i3, j, i4, continuation);
    }

    static /* synthetic */ Object postLaborPayRequest$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, CreateLaborPayRequest createLaborPayRequest, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postLaborPayRequest");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.postLaborPayRequest(i, i2, createLaborPayRequest, continuation);
    }

    static /* synthetic */ Object postOtherPayRequest$default(CorePayrollManagementAPI corePayrollManagementAPI, int i, int i2, CreateOtherPayRequest createOtherPayRequest, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOtherPayRequest");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return corePayrollManagementAPI.postOtherPayRequest(i, i2, createOtherPayRequest, continuation);
    }
}
